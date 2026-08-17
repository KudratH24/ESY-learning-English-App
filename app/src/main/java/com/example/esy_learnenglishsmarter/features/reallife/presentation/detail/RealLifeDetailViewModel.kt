package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.core.navigation.RealLifeScenarioDetailRoute
import com.example.esy_learnenglishsmarter.core.utils.SoundEffectManager
import com.example.esy_learnenglishsmarter.core.utils.TextToSpeechManager
import com.example.esy_learnenglishsmarter.features.reallife.domain.evaluator.MasteryTestEvaluator
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.MasteryQuestionType
import com.example.esy_learnenglishsmarter.features.reallife.domain.repository.RealLifeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RealLifeDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val realLifeRepository: RealLifeRepository,
    private val userPreferencesRepository: UserPreferencesRepository,
    private val textToSpeechManager: TextToSpeechManager,
    private val soundEffectManager: SoundEffectManager,
    private val masteryTestEvaluator: MasteryTestEvaluator
) : ViewModel() {

    companion object {
        const val FINAL_TEST_PASS_PERCENTAGE = 80
    }

    private val scenarioId: String = try {
        savedStateHandle.toRoute<RealLifeScenarioDetailRoute>().scenarioId
    } catch (e: Exception) {
        savedStateHandle.get<String>("scenarioId") ?: "scenario_restaurant"
    }

    private val _uiState = MutableStateFlow(RealLifeDetailUiState(scenarioId = scenarioId))
    val uiState: StateFlow<RealLifeDetailUiState> = _uiState.asStateFlow()

    init {
        loadScenario()
        observeNativeLanguage()
    }

    private fun observeNativeLanguage() {
        viewModelScope.launch {
            userPreferencesRepository.nativeLanguageCode.collectLatest { langCode ->
                _uiState.update { it.copy(nativeLanguageCode = langCode) }
            }
        }
    }

    private fun loadScenario() {
        viewModelScope.launch {
            realLifeRepository.getScenarioById(scenarioId).collectLatest { domain ->
                if (domain != null) {
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            scenario = domain,
                            rewardXpEarned = domain.content.completionRewardXp
                        )
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false) }
                }
            }
        }
    }

    fun playTts(text: String) {
        textToSpeechManager.speak(text)
    }

    fun goToNextSection() {
        val currentIdx = _uiState.value.currentSectionIndex
        if (currentIdx < 14) {
            _uiState.update { it.copy(currentSectionIndex = currentIdx + 1) }
        }
    }

    fun goToPreviousSection() {
        val currentIdx = _uiState.value.currentSectionIndex
        if (currentIdx > 0) {
            _uiState.update { it.copy(currentSectionIndex = currentIdx - 1) }
        }
    }

    fun selectSection(index: Int) {
        if (index in 0..14) {
            _uiState.update { it.copy(currentSectionIndex = index) }
        }
    }

    fun answerMcq(questionId: String, optionIndex: Int, isCorrect: Boolean) {
        val currentMap = _uiState.value.mcqUserAnswers.toMutableMap()
        currentMap[questionId] = optionIndex
        _uiState.update { it.copy(mcqUserAnswers = currentMap) }

        if (isCorrect) {
            soundEffectManager.playSuccessSound()
        } else {
            soundEffectManager.playFailureSound()
        }
    }

    fun answerFillInBlank(questionId: String, selectedText: String, isCorrect: Boolean) {
        val currentMap = _uiState.value.fillInBlankUserAnswers.toMutableMap()
        currentMap[questionId] = selectedText
        _uiState.update { it.copy(fillInBlankUserAnswers = currentMap) }

        if (isCorrect) {
            soundEffectManager.playSuccessSound()
        } else {
            soundEffectManager.playFailureSound()
        }
    }

    fun answerArrangeSentence(questionId: String, assembledText: String, isCorrect: Boolean) {
        val currentMap = _uiState.value.arrangeSentenceUserAnswers.toMutableMap()
        currentMap[questionId] = assembledText
        _uiState.update { it.copy(arrangeSentenceUserAnswers = currentMap) }

        if (isCorrect) {
            soundEffectManager.playSuccessSound()
        } else {
            soundEffectManager.playFailureSound()
        }
    }

    fun answerRealLifeResponse(exerciseId: String, optionIndex: Int, isCorrect: Boolean) {
        val currentMap = _uiState.value.realLifeResponseUserAnswers.toMutableMap()
        currentMap[exerciseId] = optionIndex
        _uiState.update { it.copy(realLifeResponseUserAnswers = currentMap) }

        if (isCorrect) {
            soundEffectManager.playSuccessSound()
        } else {
            soundEffectManager.playFailureSound()
        }
    }

    fun updateMasteryAnswer(questionId: String, answer: String) {
        val currentMap = _uiState.value.masteryTestAnswers.toMutableMap()
        currentMap[questionId] = answer
        _uiState.update { it.copy(masteryTestAnswers = currentMap) }
    }

    fun submitFinalMasteryTest() {
        val scenario = _uiState.value.scenario ?: return
        val test = scenario.content.finalMasteryTest
        val userAnswers = _uiState.value.masteryTestAnswers

        val resultsMap = mutableMapOf<String, Boolean>()
        var correctCount = 0

        for (question in test.questions) {
            val userAnswer = userAnswers[question.id] ?: ""
            val isCorrect = when (question.type) {
                MasteryQuestionType.OPEN_ENDED_RESPONSE -> {
                    masteryTestEvaluator.evaluateOpenEndedResponse(
                        userInput = userAnswer,
                        expectedAnswer = question.expectedAnswer,
                        acceptedVariants = question.acceptedVariants,
                        requiredKeywords = question.requiredKeywords
                    )
                }
                MasteryQuestionType.MULTIPLE_CHOICE, MasteryQuestionType.SITUATION_RESPONSE -> {
                    val optionIdx = userAnswer.toIntOrNull() ?: -1
                    optionIdx == question.correctOptionIndex
                }
                MasteryQuestionType.FILL_IN_BLANK -> {
                    val optionIdx = userAnswer.toIntOrNull()
                    if (optionIdx != null && optionIdx in question.options.indices) {
                        optionIdx == question.correctOptionIndex
                    } else {
                        masteryTestEvaluator.normalizeText(userAnswer) == masteryTestEvaluator.normalizeText(question.expectedAnswer)
                    }
                }
                MasteryQuestionType.ARRANGE_SENTENCE -> {
                    masteryTestEvaluator.normalizeText(userAnswer) == masteryTestEvaluator.normalizeText(question.expectedAnswer)
                }
                MasteryQuestionType.ERROR_CORRECTION -> {
                    masteryTestEvaluator.evaluateOpenEndedResponse(
                        userInput = userAnswer,
                        expectedAnswer = question.expectedAnswer,
                        acceptedVariants = question.acceptedVariants
                    )
                }
            }

            resultsMap[question.id] = isCorrect
            if (isCorrect) correctCount++
        }

        val totalQuestions = test.questions.size.coerceAtLeast(1)
        val scorePercentage = (correctCount * 100) / totalQuestions
        val passed = scorePercentage >= test.passScorePercentage

        _uiState.update {
            it.copy(
                masteryTestResults = resultsMap,
                masteryTestSubmitted = true,
                masteryTestScorePercentage = scorePercentage,
                masteryTestPassed = passed
            )
        }

        if (passed) {
            viewModelScope.launch {
                realLifeRepository.completeScenario(scenarioId, _uiState.value.rewardXpEarned)
                soundEffectManager.playSuccessSound()
                _uiState.update { it.copy(isCompletedModalOpen = true) }
            }
        } else {
            soundEffectManager.playFailureSound()
            _uiState.update { it.copy(isTestFailureModalOpen = true) }
        }
    }

    fun retryMasteryTest() {
        _uiState.update {
            it.copy(
                masteryTestAnswers = emptyMap(),
                masteryTestResults = emptyMap(),
                masteryTestSubmitted = false,
                masteryTestScorePercentage = 0,
                masteryTestPassed = false,
                isTestFailureModalOpen = false
            )
        }
    }

    fun dismissCompletionModal() {
        _uiState.update { it.copy(isCompletedModalOpen = false) }
    }

    fun dismissFailureModal() {
        _uiState.update { it.copy(isTestFailureModalOpen = false) }
    }
}

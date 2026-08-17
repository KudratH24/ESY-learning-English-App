package com.example.esy_learnenglishsmarter.features.learning.presentation.step

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.data.local.dao.BadgeDao
import com.example.esy_learnenglishsmarter.core.data.local.entity.BadgeEntity
import com.example.esy_learnenglishsmarter.core.domain.model.step.StepLessonContent
import com.example.esy_learnenglishsmarter.core.domain.model.step.StepQuizQuestion
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.core.domain.usecase.UpdateGamificationProgressUseCase
import com.example.esy_learnenglishsmarter.core.utils.TextToSpeechManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json
import javax.inject.Inject

@HiltViewModel
class StepDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val learningRepository: LearningRepository,
    private val userPreferencesRepository: UserPreferencesRepository,
    private val updateGamificationProgressUseCase: UpdateGamificationProgressUseCase,
    private val textToSpeechManager: TextToSpeechManager,
    private val badgeDao: BadgeDao
) : ViewModel() {

    private val stepNumber: Int = checkNotNull(savedStateHandle["stepNumber"])

    private val _uiState = MutableStateFlow(StepDetailUiState(stepNumber = stepNumber))
    val uiState: StateFlow<StepDetailUiState> = _uiState.asStateFlow()

    private val json = Json { ignoreUnknownKeys = true }

    init {
        loadStepDetail()
        observeNativeLanguage()
    }

    private fun observeNativeLanguage() {
        viewModelScope.launch {
            userPreferencesRepository.nativeLanguageCode.collectLatest { langCode ->
                _uiState.update { it.copy(nativeLanguageCode = langCode) }
            }
        }
    }

    private fun loadStepDetail() {
        viewModelScope.launch {
            learningRepository.getStepByNumber(stepNumber).collectLatest { entity ->
                if (entity != null) {
                    val content = try {
                        json.decodeFromString<StepLessonContent>(entity.lessonContentJson)
                    } catch (e: Exception) {
                        null
                    }

                    val questions = try {
                        json.decodeFromString<List<StepQuizQuestion>>(entity.quizQuestionsJson)
                    } catch (e: Exception) {
                        emptyList()
                    }

                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            stepNumber = entity.stepNumber,
                            title = entity.title,
                            description = entity.description,
                            content = content,
                            quizQuestions = questions,
                            isStepCompleted = entity.isCompleted,
                            passScorePercentage = entity.passScorePercentage
                        )
                    }
                }
            }
        }
    }

    fun playAudio(text: String) {
        textToSpeechManager.speak(text)
    }

    fun openQuiz() {
        _uiState.update { it.copy(isQuizOpen = true, quizResult = null) }
    }

    fun closeQuiz() {
        _uiState.update { it.copy(isQuizOpen = false) }
    }

    fun resetQuiz() {
        _uiState.update { it.copy(quizResult = null) }
    }

    fun submitQuiz(userAnswers: Map<Int, Int>) {
        val questions = _uiState.value.quizQuestions
        if (questions.isEmpty()) return

        var correctCount = 0
        questions.forEachIndexed { index, question ->
            val selectedOption = userAnswers[index]
            if (selectedOption == question.correctOptionIndex) {
                correctCount++
            }
        }

        val totalCount = questions.size
        val scorePercentage = ((correctCount.toFloat() / totalCount) * 100).toInt()
        val isPassed = scorePercentage >= _uiState.value.passScorePercentage

        val xpEarned = if (stepNumber % 10 == 0) 100 else 20

        viewModelScope.launch {
            if (isPassed) {
                learningRepository.completeStepAndUnlockNext(stepNumber)
                updateGamificationProgressUseCase("step_$stepNumber", customXp = xpEarned)
                userPreferencesRepository.updateActiveStep(stepNumber + 1)
                userPreferencesRepository.incrementTotalStepsCompleted()

                // Award milestone badge if this is a milestone step (every 10th step)
                if (stepNumber % 10 == 0) {
                    val tier = stepNumber / 10
                    val badgeId = when (tier) {
                        1 -> "bronze_master"
                        2 -> "silver_master"
                        3 -> "gold_master"
                        4 -> "platinum_master"
                        5 -> "diamond_master"
                        else -> "tier_${tier}_master"
                    }
                    val badgeTitle = when (tier) {
                        1 -> "Bronze Master"
                        2 -> "Silver Master"
                        3 -> "Gold Master"
                        4 -> "Platinum Master"
                        5 -> "Diamond Master"
                        else -> "Tier $tier Master"
                    }
                    val badgeEmoji = when (tier) {
                        1 -> "🥉"
                        2 -> "🥈"
                        3 -> "🥇"
                        4 -> "💎"
                        5 -> "👑"
                        else -> "🏆"
                    }
                    badgeDao.insertBadge(
                        BadgeEntity(
                            badgeId = badgeId,
                            title = badgeTitle,
                            description = "Completed Tier $tier (Steps 1-$stepNumber)",
                            emoji = badgeEmoji,
                            tier = tier,
                            milestoneStepNumber = stepNumber,
                            earnedAt = System.currentTimeMillis()
                        )
                    )
                }

                _uiState.update {
                    it.copy(
                        isStepCompleted = true,
                        quizResult = QuizResult(
                            scorePercentage = scorePercentage,
                            isPassed = true,
                            correctCount = correctCount,
                            totalCount = totalCount,
                            xpEarned = xpEarned
                        )
                    )
                }
            } else {
                _uiState.update {
                    it.copy(
                        quizResult = QuizResult(
                            scorePercentage = scorePercentage,
                            isPassed = false,
                            correctCount = correctCount,
                            totalCount = totalCount,
                            xpEarned = 0
                        )
                    )
                }
            }
        }
    }
}

package com.example.esy_learnenglishsmarter.features.learning.presentation.practice

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.domain.model.PracticeQuestion
import com.example.esy_learnenglishsmarter.core.domain.model.PracticeQuestionType
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.core.utils.SoundEffectManager
import com.example.esy_learnenglishsmarter.core.domain.usecase.UpdateGamificationProgressUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PracticeViewModel @Inject constructor(
    private val learningRepository: LearningRepository,
    private val soundEffectManager: SoundEffectManager,
    private val updateGamificationProgressUseCase: UpdateGamificationProgressUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val lessonId: String = savedStateHandle.get<String>("lessonId") ?: "lesson_1"

    private val _uiState = MutableStateFlow<PracticeUiState>(PracticeUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<PracticeEffect>()
    val effect = _effect.receiveAsFlow()

    private var activeQuestions = mutableListOf<PracticeUiModel>()
    private var currentQuestionIndex = 0
    private var correctAnswersCount = 0
    private var wrongAnswersCount = 0

    init {
        viewModelScope.launch {
            learningRepository.getPracticeQuestionsForLesson(lessonId).collectLatest { domainQuestions ->
                if (domainQuestions.isNotEmpty()) {
                    activeQuestions = domainQuestions.mapIndexed { index, pq ->
                        mapDomainToUiModel(pq, index + 1, domainQuestions.size)
                    }.toMutableList()
                } else {
                    activeQuestions = mockQuestions.toMutableList()
                }
                loadQuestion(currentQuestionIndex)
            }
        }
    }

    private fun loadQuestion(index: Int) {
        if (activeQuestions.isEmpty()) return
        if (index < activeQuestions.size) {
            _uiState.value = PracticeUiState.Success(
                data = activeQuestions[index].copy(
                    currentQuestionNumber = index + 1,
                    totalQuestions = activeQuestions.size,
                    remainingQuestionsCount = activeQuestions.size - index - 1,
                    progress = (index + 1).toFloat() / activeQuestions.size
                ),
                isAnswerSelected = false
            )
        }
    }

    fun selectOption(optionId: String) {
        _uiState.update { currentState ->
            if (currentState is PracticeUiState.Success && !currentState.data.showFeedback) {
                val updatedOptions = currentState.data.options.map { option ->
                    if (option.id == optionId) {
                        option.copy(state = OptionState.Selected)
                    } else {
                        option.copy(state = OptionState.Normal)
                    }
                }
                currentState.copy(
                    data = currentState.data.copy(options = updatedOptions),
                    isAnswerSelected = true
                )
            } else {
                currentState
            }
        }
    }

    fun checkAnswer() {
        _uiState.update { currentState ->
            if (currentState is PracticeUiState.Success && currentState.isAnswerSelected && !currentState.data.showFeedback) {
                val selectedOption = currentState.data.options.find { it.state == OptionState.Selected }
                val isCorrect = selectedOption?.id == currentState.data.correctOptionId ||
                        selectedOption?.text?.equals(currentState.data.correctOptionId, ignoreCase = true) == true

                if (isCorrect) {
                    correctAnswersCount++
                    soundEffectManager.playSuccessSound()
                } else {
                    wrongAnswersCount++
                    soundEffectManager.playFailureSound()
                }

                val updatedOptions = currentState.data.options.map { option ->
                    val optionIsCorrect = option.id == currentState.data.correctOptionId ||
                            option.text.equals(currentState.data.correctOptionId, ignoreCase = true)
                    when {
                        optionIsCorrect -> option.copy(state = OptionState.Correct)
                        option.id == selectedOption?.id && !isCorrect -> option.copy(state = OptionState.Wrong)
                        else -> option.copy(state = OptionState.Disabled)
                    }
                }

                currentState.copy(
                    data = currentState.data.copy(
                        options = updatedOptions,
                        showFeedback = true,
                        isCorrect = isCorrect
                    )
                )
            } else {
                currentState
            }
        }
    }

    fun continueToNextQuestion() {
        currentQuestionIndex++
        if (currentQuestionIndex < activeQuestions.size) {
            loadQuestion(currentQuestionIndex)
        } else {
            viewModelScope.launch {
                updateGamificationProgressUseCase(lessonId = lessonId)
                _effect.send(PracticeEffect.PracticeCompleted)
            }
        }
    }

    fun getSessionStats(): PracticeStats {
        val total = activeQuestions.size
        val answered = correctAnswersCount + wrongAnswersCount
        val accuracy = if (answered > 0) (correctAnswersCount * 100) / answered else 0
        return PracticeStats(
            totalQuestions = total,
            answeredQuestions = answered,
            correctAnswers = correctAnswersCount,
            wrongAnswers = wrongAnswersCount,
            accuracyPercentage = accuracy
        )
    }

    fun resetQuestion() {
        currentQuestionIndex = 0
        correctAnswersCount = 0
        wrongAnswersCount = 0
        loadQuestion(0)
    }

    private fun mapDomainToUiModel(
        pq: PracticeQuestion,
        order: Int,
        total: Int
    ): PracticeUiModel {
        val optionIds = listOf("A", "B", "C", "D", "E", "F")
        val correctId = if (pq.options.contains(pq.correctAnswer)) {
            val idx = pq.options.indexOf(pq.correctAnswer)
            if (idx in optionIds.indices) optionIds[idx] else pq.correctAnswer
        } else {
            pq.correctAnswer
        }

        return PracticeUiModel(
            lessonId = pq.lessonId,
            questionId = pq.id,
            type = when (pq.type) {
                PracticeQuestionType.MultipleChoice -> QuestionType.MultipleChoice
                PracticeQuestionType.FillInBlank -> QuestionType.FillInBlank
                PracticeQuestionType.Reorder -> QuestionType.ArrangeWords
            },
            questionText = pq.prompt,
            hintText = pq.explanation,
            options = pq.options.mapIndexed { index, optText ->
                val optId = if (index in optionIds.indices) optionIds[index] else "$index"
                PracticeOptionUiModel(id = optId, text = optText)
            },
            currentQuestionNumber = order,
            totalQuestions = total,
            remainingQuestionsCount = total - order,
            progress = order.toFloat() / total,
            correctOptionId = correctId,
            explanation = pq.explanation
        )
    }

    private val mockQuestions = listOf(
        createMockQuestion(
            id = "q1",
            text = "I ___ to the gym every morning.",
            hint = "Habitual action in the present.",
            options = listOf("go", "goes", "going", "am go"),
            correctId = "A",
            explanation = "Use 'go' with 'I' for habitual actions in the Present Simple.",
            order = 1
        ),
        createMockQuestion(
            id = "q2",
            text = "She ___ English fluently.",
            hint = "Third-person singular subject.",
            options = listOf("speak", "speaks", "speaking", "is speak"),
            correctId = "B",
            explanation = "Add 's' to the verb for third-person singular (He/She/It) in Present Simple.",
            order = 2
        )
    )

    private fun createMockQuestion(
        id: String,
        text: String,
        hint: String,
        options: List<String>,
        correctId: String,
        explanation: String,
        order: Int
    ): PracticeUiModel {
        val optionIds = listOf("A", "B", "C", "D")
        return PracticeUiModel(
            lessonId = "mock_lesson",
            questionId = id,
            type = QuestionType.FillInBlank,
            questionText = text,
            hintText = hint,
            options = options.mapIndexed { index, optText ->
                PracticeOptionUiModel(id = optionIds[index], text = optText)
            },
            currentQuestionNumber = order,
            totalQuestions = 2,
            remainingQuestionsCount = 2 - order,
            progress = order.toFloat() / 2,
            correctOptionId = correctId,
            explanation = explanation
        )
    }
}

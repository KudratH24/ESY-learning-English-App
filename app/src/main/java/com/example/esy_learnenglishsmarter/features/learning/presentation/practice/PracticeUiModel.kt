package com.example.esy_learnenglishsmarter.features.learning.presentation.practice

import com.example.esy_learnenglishsmarter.features.learning.domain.model.LessonType

/**
 * Scalable UI Model for the Practice Screen.
 * Prepared for future scoring, localization, and feedback logic.
 */
data class PracticeUiModel(
    val lessonId: String,
    val questionId: String,
    val type: QuestionType,
    val questionText: String,
    val hintText: String? = null,
    val options: List<PracticeOptionUiModel>,
    val currentQuestionNumber: Int,
    val totalQuestions: Int,
    val remainingQuestionsCount: Int,
    val progress: Float,
    val correctOptionId: String,
    val explanation: String,
    val showFeedback: Boolean = false,
    val isCorrect: Boolean? = null,
    // Prepared for future localization
    val localizedExplanation: String? = null,
    // Navigation metadata
    val nextStep: PracticeNextStep? = null
)

data class PracticeOptionUiModel(
    val id: String,
    val text: String,
    val state: OptionState = OptionState.Normal,
    // Prepared for future feedback
    val feedbackMessage: String? = null
)

enum class QuestionType(val displayName: String) {
    FillInBlank("Fill in the Blank"),
    MultipleChoice("Multiple Choice"),
    Match("Match"),
    ArrangeWords("Arrange Words"),
    ListenAndChoose("Listen and Choose"),
    SpeakResponse("Speak Response"),
    TrueFalse("True or False"),
    ImageChoice("Image Choice")
}

enum class OptionState {
    Normal,
    Selected,
    Correct,
    Wrong,
    Disabled
}

enum class PracticeNextStep {
    Speaking,
    Quiz,
    LessonComplete
}

sealed interface PracticeUiState {
    object Loading : PracticeUiState
    data class Success(
        val data: PracticeUiModel,
        val isAnswerSelected: Boolean = false
    ) : PracticeUiState
    data class Error(val message: String) : PracticeUiState
}

sealed interface PracticeEffect {
    object PracticeCompleted : PracticeEffect
}

/**
 * Statistics for the current practice session.
 */
data class PracticeStats(
    val totalQuestions: Int,
    val answeredQuestions: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val accuracyPercentage: Int
)

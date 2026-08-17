package com.example.esy_learnenglishsmarter.features.learning.presentation.practice

/**
 * UI Model for the Practice Summary Screen.
 */
data class PracticeSummaryUiModel(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val wrongAnswers: Int,
    val accuracyPercentage: Int,
    val performanceTitle: String,
    val performanceMessage: String,
    val strongestSkill: String = "Grammar Basics", // Mock
    val weakSkill: String = "Verb Conjugation", // Mock
    val showCelebrationAnimation: Boolean = false,
    val xpEarned: Int = 20
)

sealed interface PracticeSummaryEffect {
    object NavigateToQuiz : PracticeSummaryEffect
    object PracticeAgain : PracticeSummaryEffect
}

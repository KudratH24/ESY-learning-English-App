package com.example.esy_learnenglishsmarter.features.learning.presentation.step

import com.example.esy_learnenglishsmarter.core.domain.model.step.StepLessonContent
import com.example.esy_learnenglishsmarter.core.domain.model.step.StepQuizQuestion

data class StepDetailUiState(
    val isLoading: Boolean = true,
    val stepNumber: Int = 1,
    val title: String = "",
    val description: String = "",
    val content: StepLessonContent? = null,
    val quizQuestions: List<StepQuizQuestion> = emptyList(),
    val isQuizOpen: Boolean = false,
    val isStepCompleted: Boolean = false,
    val passScorePercentage: Int = 80,
    val nativeLanguageCode: String = "bn",
    val quizResult: QuizResult? = null
)

data class QuizResult(
    val scorePercentage: Int,
    val isPassed: Boolean,
    val correctCount: Int,
    val totalCount: Int,
    val xpEarned: Int = 0
)

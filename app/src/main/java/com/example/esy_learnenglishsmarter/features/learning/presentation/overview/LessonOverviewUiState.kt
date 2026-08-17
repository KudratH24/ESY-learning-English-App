package com.example.esy_learnenglishsmarter.features.learning.presentation.overview

import com.example.esy_learnenglishsmarter.features.learning.domain.model.DifficultyLevel

/**
 * UI model for lesson overview details.
 */
data class LessonOverviewDetails(
    val id: String,
    val title: String,
    val courseName: String,
    val unitName: String,
    val difficulty: DifficultyLevel,
    val durationMinutes: Int,
    val xpReward: Int,
    val vocabularyCount: Int,
    val grammarCount: Int,
    val dialogueCount: Int,
    val practiceCount: Int,
    val quizCount: Int,
    val learningObjectives: List<String>
)

sealed interface LessonOverviewUiState {
    object Loading : LessonOverviewUiState
    data class Success(val lesson: LessonOverviewDetails) : LessonOverviewUiState
    data class Error(val message: String) : LessonOverviewUiState
}

sealed interface LessonOverviewEffect {
    data class NavigateToVocabulary(val lessonId: String) : LessonOverviewEffect
}

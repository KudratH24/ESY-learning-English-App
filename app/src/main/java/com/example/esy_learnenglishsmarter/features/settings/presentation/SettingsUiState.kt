package com.example.esy_learnenglishsmarter.features.settings.presentation

import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.EnglishLevel

data class SettingsUiState(
    val isLoading: Boolean = false,
    val userName: String = "Learner",
    val englishLevel: EnglishLevel = EnglishLevel.BEGINNER,
    val streakCount: Int = 0,
    val totalXp: Int = 0,
    val completedLessonsCount: Int = 0,
    val dailyGoal: DailyGoal = DailyGoal.REGULAR,
    val ttsSpeechRate: Float = 1.0f,
    val ttsPitch: Float = 1.0f,
    val nativeLanguageCode: String = "bn",
    val isDarkTheme: Boolean = true,
    val fontSizeScale: LearningFontSizeScale = LearningFontSizeScale.STANDARD,
    val showClearDataDialog: Boolean = false
)


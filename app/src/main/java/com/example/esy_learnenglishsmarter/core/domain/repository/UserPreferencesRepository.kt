package com.example.esy_learnenglishsmarter.core.domain.repository

import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.EnglishLevel
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.LearningGoal
import kotlinx.coroutines.flow.Flow

/**
 * Repository interface for managing user-specific application settings.
 */
interface UserPreferencesRepository {
    
    val isOnboardingCompleted: Flow<Boolean>
    val dailyGoal: Flow<DailyGoal>
    val englishLevel: Flow<EnglishLevel>
    val isDarkTheme: Flow<Boolean>
    val fontSizeScale: Flow<LearningFontSizeScale>
    val ttsSpeechRate: Flow<Float>
    val ttsPitch: Flow<Float>
    val currentActiveStepNumber: Flow<Int>
    val totalStepsCompleted: Flow<Int>
    val nativeLanguageCode: Flow<String>
    val isNativeLanguageSelected: Flow<Boolean>
    
    suspend fun saveOnboardingData(
        goal: LearningGoal,
        level: EnglishLevel,
        dailyGoal: DailyGoal
    )

    suspend fun updateDailyGoal(dailyGoal: DailyGoal)
    suspend fun updateEnglishLevel(level: EnglishLevel)
    suspend fun updateDarkTheme(isDark: Boolean)
    suspend fun updateFontSizeScale(scale: LearningFontSizeScale)
    suspend fun updateTtsSettings(rate: Float, pitch: Float)
    suspend fun updateActiveStep(stepNumber: Int)
    suspend fun updateNativeLanguageCode(code: String)
    suspend fun incrementTotalStepsCompleted()
    suspend fun clearAllPreferences()
}

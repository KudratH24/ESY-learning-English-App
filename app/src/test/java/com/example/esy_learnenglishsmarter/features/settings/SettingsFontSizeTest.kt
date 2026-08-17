package com.example.esy_learnenglishsmarter.features.settings

import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.EnglishLevel
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.LearningGoal
import com.example.esy_learnenglishsmarter.features.settings.presentation.SettingsUiState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Unit Test Suite for Font Size Scale Settings & Repository State Management.
 */
class SettingsFontSizeTest {

    @Test
    fun test01_settingsUiStateDefaultValues() {
        val defaultState = SettingsUiState()
        assertEquals(LearningFontSizeScale.STANDARD, defaultState.fontSizeScale)
        assertEquals(EnglishLevel.BEGINNER, defaultState.englishLevel)
        assertEquals(DailyGoal.REGULAR, defaultState.dailyGoal)
    }

    @Test
    fun test02_fakeUserPreferencesRepository_updatesFontSizeScale() = runBlocking {
        val fakeRepo = FakeUserPreferencesRepository()

        // Initial default
        assertEquals(LearningFontSizeScale.STANDARD, fakeRepo.fontSizeScale.first())

        // Update to LARGE
        fakeRepo.updateFontSizeScale(LearningFontSizeScale.LARGE)
        assertEquals(LearningFontSizeScale.LARGE, fakeRepo.fontSizeScale.first())

        // Update to EXTRA_LARGE
        fakeRepo.updateFontSizeScale(LearningFontSizeScale.EXTRA_LARGE)
        assertEquals(LearningFontSizeScale.EXTRA_LARGE, fakeRepo.fontSizeScale.first())

        // Update to SMALL
        fakeRepo.updateFontSizeScale(LearningFontSizeScale.SMALL)
        assertEquals(LearningFontSizeScale.SMALL, fakeRepo.fontSizeScale.first())
    }

    private class FakeUserPreferencesRepository : UserPreferencesRepository {
        private val _fontSizeScale = MutableStateFlow(LearningFontSizeScale.STANDARD)
        override val fontSizeScale: Flow<LearningFontSizeScale> = _fontSizeScale.asStateFlow()

        private val _isDarkTheme = MutableStateFlow(false)
        override val isDarkTheme: Flow<Boolean> = _isDarkTheme.asStateFlow()

        private val _dailyGoal = MutableStateFlow(DailyGoal.REGULAR)
        override val dailyGoal: Flow<DailyGoal> = _dailyGoal.asStateFlow()

        private val _englishLevel = MutableStateFlow(EnglishLevel.BEGINNER)
        override val englishLevel: Flow<EnglishLevel> = _englishLevel.asStateFlow()

        private val _nativeLanguageCode = MutableStateFlow("bn")
        override val nativeLanguageCode: Flow<String> = _nativeLanguageCode.asStateFlow()

        private val _isNativeLanguageSelected = MutableStateFlow(true)
        override val isNativeLanguageSelected: Flow<Boolean> = _isNativeLanguageSelected.asStateFlow()

        private val _ttsSpeechRate = MutableStateFlow(1.0f)
        override val ttsSpeechRate: Flow<Float> = _ttsSpeechRate.asStateFlow()

        private val _ttsPitch = MutableStateFlow(1.0f)
        override val ttsPitch: Flow<Float> = _ttsPitch.asStateFlow()

        private val _currentActiveStepNumber = MutableStateFlow(1)
        override val currentActiveStepNumber: Flow<Int> = _currentActiveStepNumber.asStateFlow()

        private val _totalStepsCompleted = MutableStateFlow(0)
        override val totalStepsCompleted: Flow<Int> = _totalStepsCompleted.asStateFlow()

        private val _isOnboardingCompleted = MutableStateFlow(true)
        override val isOnboardingCompleted: Flow<Boolean> = _isOnboardingCompleted.asStateFlow()

        override suspend fun saveOnboardingData(goal: LearningGoal, level: EnglishLevel, dailyGoal: DailyGoal) {
            _englishLevel.value = level
            _dailyGoal.value = dailyGoal
            _isOnboardingCompleted.value = true
        }

        override suspend fun updateDailyGoal(dailyGoal: DailyGoal) {
            _dailyGoal.value = dailyGoal
        }

        override suspend fun updateEnglishLevel(level: EnglishLevel) {
            _englishLevel.value = level
        }

        override suspend fun updateDarkTheme(isDark: Boolean) {
            _isDarkTheme.value = isDark
        }

        override suspend fun updateFontSizeScale(scale: LearningFontSizeScale) {
            _fontSizeScale.value = scale
        }

        override suspend fun updateTtsSettings(rate: Float, pitch: Float) {
            _ttsSpeechRate.value = rate
            _ttsPitch.value = pitch
        }

        override suspend fun updateActiveStep(stepNumber: Int) {
            _currentActiveStepNumber.value = stepNumber
        }

        override suspend fun updateNativeLanguageCode(code: String) {
            _nativeLanguageCode.value = code
        }

        override suspend fun incrementTotalStepsCompleted() {
            _totalStepsCompleted.value += 1
        }

        override suspend fun clearAllPreferences() {
            _fontSizeScale.value = LearningFontSizeScale.STANDARD
        }
    }
}

package com.example.esy_learnenglishsmarter.core.data.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.EnglishLevel
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.LearningGoal
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStoreUserPreferencesRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
) : UserPreferencesRepository {

    private object PreferencesKeys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val LEARNING_GOAL = stringPreferencesKey("learning_goal")
        val ENGLISH_LEVEL = stringPreferencesKey("english_level")
        val DAILY_GOAL = stringPreferencesKey("daily_goal")
        val IS_DARK_THEME = booleanPreferencesKey("is_dark_theme")
        val FONT_SIZE_SCALE = stringPreferencesKey("font_size_scale")
        val TTS_SPEECH_RATE = floatPreferencesKey("tts_speech_rate")
        val TTS_PITCH = floatPreferencesKey("tts_pitch")
        val CURRENT_ACTIVE_STEP_NUMBER = intPreferencesKey("current_active_step_number")
        val TOTAL_STEPS_COMPLETED = intPreferencesKey("total_steps_completed")
        val NATIVE_LANGUAGE_CODE = stringPreferencesKey("native_language_code")
    }

    override val isOnboardingCompleted: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.ONBOARDING_COMPLETED] ?: false
    }

    override val dailyGoal: Flow<DailyGoal> = dataStore.data.map { preferences ->
        val goalStr = preferences[PreferencesKeys.DAILY_GOAL]
        DailyGoal.entries.find { it.name == goalStr } ?: DailyGoal.REGULAR
    }

    override val englishLevel: Flow<EnglishLevel> = dataStore.data.map { preferences ->
        val levelStr = preferences[PreferencesKeys.ENGLISH_LEVEL]
        EnglishLevel.entries.find { it.name == levelStr } ?: EnglishLevel.BEGINNER
    }

    override val isDarkTheme: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.IS_DARK_THEME] ?: true
    }

    override val fontSizeScale: Flow<LearningFontSizeScale> = dataStore.data.map { preferences ->
        val scaleStr = preferences[PreferencesKeys.FONT_SIZE_SCALE]
        LearningFontSizeScale.fromName(scaleStr)
    }

    override val ttsSpeechRate: Flow<Float> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.TTS_SPEECH_RATE] ?: 1.0f
    }

    override val ttsPitch: Flow<Float> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.TTS_PITCH] ?: 1.0f
    }

    override val currentActiveStepNumber: Flow<Int> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.CURRENT_ACTIVE_STEP_NUMBER] ?: 1
    }

    override val totalStepsCompleted: Flow<Int> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.TOTAL_STEPS_COMPLETED] ?: 0
    }

    override val nativeLanguageCode: Flow<String> = dataStore.data.map { preferences ->
        preferences[PreferencesKeys.NATIVE_LANGUAGE_CODE] ?: "bn"
    }

    override val isNativeLanguageSelected: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences.contains(PreferencesKeys.NATIVE_LANGUAGE_CODE)
    }

    override suspend fun saveOnboardingData(
        goal: LearningGoal,
        level: EnglishLevel,
        dailyGoal: DailyGoal
    ) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.ONBOARDING_COMPLETED] = true
            preferences[PreferencesKeys.LEARNING_GOAL] = goal.name
            preferences[PreferencesKeys.ENGLISH_LEVEL] = level.name
            preferences[PreferencesKeys.DAILY_GOAL] = dailyGoal.name
        }
    }

    override suspend fun updateDailyGoal(dailyGoal: DailyGoal) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.DAILY_GOAL] = dailyGoal.name
        }
    }

    override suspend fun updateEnglishLevel(level: EnglishLevel) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.ENGLISH_LEVEL] = level.name
        }
    }

    override suspend fun updateDarkTheme(isDark: Boolean) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.IS_DARK_THEME] = isDark
        }
    }

    override suspend fun updateFontSizeScale(scale: LearningFontSizeScale) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.FONT_SIZE_SCALE] = scale.name
        }
    }

    override suspend fun updateTtsSettings(rate: Float, pitch: Float) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.TTS_SPEECH_RATE] = rate
            preferences[PreferencesKeys.TTS_PITCH] = pitch
        }
    }

    override suspend fun updateActiveStep(stepNumber: Int) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.CURRENT_ACTIVE_STEP_NUMBER] = stepNumber
        }
    }

    override suspend fun updateNativeLanguageCode(code: String) {
        dataStore.edit { preferences ->
            preferences[PreferencesKeys.NATIVE_LANGUAGE_CODE] = code
        }
    }

    override suspend fun incrementTotalStepsCompleted() {
        dataStore.edit { preferences ->
            val current = preferences[PreferencesKeys.TOTAL_STEPS_COMPLETED] ?: 0
            preferences[PreferencesKeys.TOTAL_STEPS_COMPLETED] = current + 1
        }
    }

    override suspend fun clearAllPreferences() {
        dataStore.edit { preferences ->
            preferences.clear()
        }
    }
}

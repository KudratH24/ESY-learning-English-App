package com.example.esy_learnenglishsmarter.features.settings.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.domain.model.UserProgress
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.core.utils.TextToSpeechManager
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.EnglishLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository,
    private val learningRepository: LearningRepository,
    private val textToSpeechManager: TextToSpeechManager
) : ViewModel() {

    private val _showClearDataDialog = MutableStateFlow(false)

    val uiState: StateFlow<SettingsUiState> = combine(
        userPreferencesRepository.englishLevel,
        userPreferencesRepository.dailyGoal,
        userPreferencesRepository.isDarkTheme,
        userPreferencesRepository.fontSizeScale,
        userPreferencesRepository.ttsSpeechRate,
        userPreferencesRepository.ttsPitch,
        userPreferencesRepository.nativeLanguageCode,
        learningRepository.getUserProgress(),
        _showClearDataDialog
    ) { args: Array<Any?> ->
        val level = args[0] as EnglishLevel
        val dailyGoal = args[1] as DailyGoal
        val isDark = args[2] as Boolean
        val fontScale = args[3] as LearningFontSizeScale
        val rate = args[4] as Float
        val pitch = args[5] as Float
        val langCode = args[6] as String
        val progress = args[7] as? UserProgress
        val showDialog = args[8] as Boolean

        SettingsUiState(
            isLoading = false,
            userName = "Learner",
            englishLevel = level,
            streakCount = progress?.streakCount ?: 0,
            totalXp = progress?.totalXp ?: 0,
            completedLessonsCount = progress?.completedLessons?.size ?: 0,
            dailyGoal = dailyGoal,
            ttsSpeechRate = rate,
            ttsPitch = pitch,
            nativeLanguageCode = langCode,
            isDarkTheme = isDark,
            fontSizeScale = fontScale,
            showClearDataDialog = showDialog
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SettingsUiState(isLoading = true)
    )

    fun onFontSizeScaleSelected(scale: LearningFontSizeScale) {
        viewModelScope.launch {
            userPreferencesRepository.updateFontSizeScale(scale)
        }
    }

    fun onNativeLanguageSelected(code: String) {
        viewModelScope.launch {
            userPreferencesRepository.updateNativeLanguageCode(code)
        }
    }

    fun onDailyGoalSelected(goal: DailyGoal) {
        viewModelScope.launch {
            userPreferencesRepository.updateDailyGoal(goal)
        }
    }

    fun onEnglishLevelSelected(level: EnglishLevel) {
        viewModelScope.launch {
            userPreferencesRepository.updateEnglishLevel(level)
        }
    }

    fun onTtsSpeechRateChanged(rate: Float) {
        viewModelScope.launch {
            userPreferencesRepository.updateTtsSettings(rate, uiState.value.ttsPitch)
        }
    }

    fun onTtsPitchChanged(pitch: Float) {
        viewModelScope.launch {
            userPreferencesRepository.updateTtsSettings(uiState.value.ttsSpeechRate, pitch)
        }
    }

    fun onTestSoundClicked() {
        val currentRate = uiState.value.ttsSpeechRate
        val currentPitch = uiState.value.ttsPitch
        textToSpeechManager.speak(
            text = "Welcome to ESY English! This is your customized speech output.",
            pitch = currentPitch,
            speechRate = currentRate
        )
    }

    fun onDarkThemeToggled(isDark: Boolean) {
        viewModelScope.launch {
            userPreferencesRepository.updateDarkTheme(isDark)
        }
    }

    fun onShowClearDataDialog(show: Boolean) {
        _showClearDataDialog.value = show
    }

    fun onConfirmClearData() {
        viewModelScope.launch {
            _showClearDataDialog.value = false
            userPreferencesRepository.clearAllPreferences()
            learningRepository.updateUserProgress(
                UserProgress(
                    id = "default_user",
                    completedLessons = emptyList(),
                    streakCount = 0,
                    totalXp = 0,
                    lastActiveDate = ""
                )
            )
        }
    }
}

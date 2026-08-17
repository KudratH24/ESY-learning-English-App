package com.example.esy_learnenglishsmarter.features.onboarding.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.DailyGoal
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.EnglishLevel
import com.example.esy_learnenglishsmarter.features.onboarding.domain.model.LearningGoal
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState = _uiState.asStateFlow()

    fun updateNativeLanguageCode(code: String) {
        _uiState.update { it.copy(selectedNativeLanguageCode = code) }
    }

    fun saveNativeLanguageAndContinue(onContinue: () -> Unit) {
        val code = _uiState.value.selectedNativeLanguageCode ?: return
        viewModelScope.launch {
            userPreferencesRepository.updateNativeLanguageCode(code)
            onContinue()
        }
    }

    fun updateGoal(goal: LearningGoal) {
        _uiState.update { it.copy(selectedGoal = goal) }
    }

    fun updateLevel(level: EnglishLevel) {
        _uiState.update { it.copy(selectedLevel = level) }
    }

    fun updateDailyGoal(dailyGoal: DailyGoal) {
        _uiState.update { it.copy(selectedDailyGoal = dailyGoal) }
    }

    fun completeOnboarding(onComplete: () -> Unit) {
        val currentState = _uiState.value
        val goal = currentState.selectedGoal
        val level = currentState.selectedLevel
        val dailyGoal = currentState.selectedDailyGoal
        val nativeLangCode = currentState.selectedNativeLanguageCode

        if (goal != null && level != null && dailyGoal != null) {
            viewModelScope.launch {
                if (!nativeLangCode.isNullOrBlank()) {
                    userPreferencesRepository.updateNativeLanguageCode(nativeLangCode)
                }
                userPreferencesRepository.saveOnboardingData(goal, level, dailyGoal)
                onComplete()
            }
        }
    }
}

data class OnboardingUiState(
    val selectedNativeLanguageCode: String? = null,
    val selectedGoal: LearningGoal? = null,
    val selectedLevel: EnglishLevel? = null,
    val selectedDailyGoal: DailyGoal? = null
)

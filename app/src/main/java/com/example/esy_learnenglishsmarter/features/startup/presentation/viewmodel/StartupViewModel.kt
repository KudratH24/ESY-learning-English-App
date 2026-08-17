package com.example.esy_learnenglishsmarter.features.startup.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.core.navigation.RootGraph
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.time.Duration.Companion.seconds

/**
 * StartupViewModel (The Startup Coordinator)
 * Responsible for app initialization and navigation decisions.
 */
@HiltViewModel
class StartupViewModel @Inject constructor(
    private val userPreferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<StartupUiState>(StartupUiState.Idle)
    val uiState = _uiState.asStateFlow()

    init {
        initializeApplication()
    }

    private fun initializeApplication() {
        viewModelScope.launch {
            _uiState.value = StartupUiState.Initializing
            
            // Artificial delay for premium branding visibility
            delay(1.5.seconds)
            
            // Check native language selection & onboarding status from DataStore
            val isNativeLanguageSelected = userPreferencesRepository.isNativeLanguageSelected.first()
            val isOnboardingCompleted = userPreferencesRepository.isOnboardingCompleted.first()

            // Logic to decide destination:
            if (!isNativeLanguageSelected) {
                // First launch: native language NOT saved yet -> Open Native Language Selection
                _uiState.value = StartupUiState.Ready(RootGraph.Onboarding)
            } else if (isOnboardingCompleted) {
                // Returning user with completed onboarding -> Open Main App
                _uiState.value = StartupUiState.Ready(RootGraph.Main)
            } else {
                // User has selected language but hasn't completed onboarding -> Onboarding
                _uiState.value = StartupUiState.Ready(RootGraph.Onboarding)
            }
        }
    }
}

sealed interface StartupUiState {
    object Idle : StartupUiState
    object Initializing : StartupUiState
    data class Ready(val destination: Any) : StartupUiState
}

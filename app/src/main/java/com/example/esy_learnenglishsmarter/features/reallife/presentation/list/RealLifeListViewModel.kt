package com.example.esy_learnenglishsmarter.features.reallife.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.data.local.seeder.DatabaseSeeder
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.features.reallife.domain.repository.RealLifeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RealLifeListViewModel @Inject constructor(
    private val realLifeRepository: RealLifeRepository,
    private val userPreferencesRepository: UserPreferencesRepository,
    private val databaseSeeder: DatabaseSeeder
) : ViewModel() {

    init {
        viewModelScope.launch {
            databaseSeeder.seedIfNeeded()
        }
    }

    val uiState: StateFlow<RealLifeListUiState> = combine(
        realLifeRepository.getAllScenarios(),
        userPreferencesRepository.nativeLanguageCode
    ) { scenarios, langCode ->
        RealLifeListUiState(
            isLoading = false,
            scenarios = scenarios,
            nativeLanguageCode = langCode
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = RealLifeListUiState(isLoading = true)
    )
}

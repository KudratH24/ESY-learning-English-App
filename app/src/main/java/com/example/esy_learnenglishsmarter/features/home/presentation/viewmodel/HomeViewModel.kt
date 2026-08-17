package com.example.esy_learnenglishsmarter.features.home.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.core.data.local.seeder.DatabaseSeeder
import com.example.esy_learnenglishsmarter.core.domain.model.LessonDomain
import com.example.esy_learnenglishsmarter.core.domain.model.UserProgress
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.repository.RealLifeRepository
import com.example.esy_learnenglishsmarter.features.home.presentation.model.RecommendedVideo
import com.example.esy_learnenglishsmarter.features.home.presentation.model.RecommendedVideosList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val learningRepository: LearningRepository,
    private val realLifeRepository: RealLifeRepository,
    private val databaseSeeder: DatabaseSeeder
) : ViewModel() {

    init {
        viewModelScope.launch {
            learningRepository.seedDatabaseIfNeeded()
            databaseSeeder.seedIfNeeded()
        }
    }

    val uiState: StateFlow<HomeUiState> = combine(
        learningRepository.getAllLessons(),
        learningRepository.getUserProgress(),
        realLifeRepository.getAllScenarios()
    ) { lessons, progress, scenarios ->
        HomeUiState(
            isLoading = false,
            userName = "Learner",
            lessons = lessons,
            userProgress = progress,
            realLifeScenarios = scenarios,
            recommendedVideos = RecommendedVideosList
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = HomeUiState(isLoading = true)
    )
}

data class HomeUiState(
    val isLoading: Boolean = false,
    val userName: String = "",
    val lessons: List<LessonDomain> = emptyList(),
    val userProgress: UserProgress? = null,
    val realLifeScenarios: List<RealLifeScenarioDomain> = emptyList(),
    val recommendedVideos: List<RecommendedVideo> = emptyList()
)

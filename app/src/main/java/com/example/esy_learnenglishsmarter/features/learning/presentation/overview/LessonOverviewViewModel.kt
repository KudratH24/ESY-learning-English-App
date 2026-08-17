package com.example.esy_learnenglishsmarter.features.learning.presentation.overview

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esy_learnenglishsmarter.features.learning.domain.model.DifficultyLevel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LessonOverviewViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow<LessonOverviewUiState>(LessonOverviewUiState.Loading)
    val uiState = _uiState.asStateFlow()

    private val _effect = Channel<LessonOverviewEffect>()
    val effect = _effect.receiveAsFlow()

    init {
        loadMockLesson()
    }

    private fun loadMockLesson() {
        _uiState.value = LessonOverviewUiState.Success(
            lesson = LessonOverviewDetails(
                id = "1",
                title = "Introduction to Business English",
                courseName = "Business English Pro",
                unitName = "Unit 1: First Impressions",
                difficulty = DifficultyLevel.INTERMEDIATE,
                durationMinutes = 15,
                xpReward = 150,
                vocabularyCount = 12,
                grammarCount = 2,
                dialogueCount = 1,
                practiceCount = 5,
                quizCount = 1,
                learningObjectives = listOf(
                    "Learn professional greeting etiquette",
                    "Master common business vocabulary",
                    "Understand the use of present perfect in meetings",
                    "Practice formal self-introductions"
                )
            )
        )
    }

    fun onStartLearning() {
        val currentState = _uiState.value
        if (currentState is LessonOverviewUiState.Success) {
            viewModelScope.launch {
                _effect.send(LessonOverviewEffect.NavigateToVocabulary(currentState.lesson.id))
            }
        }
    }
}

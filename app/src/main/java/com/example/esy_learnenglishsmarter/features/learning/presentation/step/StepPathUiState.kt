package com.example.esy_learnenglishsmarter.features.learning.presentation.step

import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity

data class StepPathUiState(
    val isLoading: Boolean = true,
    val steps: List<StepEntity> = emptyList(),
    val activeStepNumber: Int = 1,
    val completedStepsCount: Int = 0
)

package com.example.esy_learnenglishsmarter.features.reallife.presentation.list

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

data class RealLifeListUiState(
    val isLoading: Boolean = true,
    val scenarios: List<RealLifeScenarioDomain> = emptyList(),
    val nativeLanguageCode: String = "bn"
)

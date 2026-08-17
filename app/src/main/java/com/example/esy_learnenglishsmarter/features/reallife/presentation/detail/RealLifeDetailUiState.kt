package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

data class RealLifeDetailUiState(
    val isLoading: Boolean = true,
    val scenarioId: String = "",
    val scenario: RealLifeScenarioDomain? = null,
    val currentSectionIndex: Int = 0,
    val nativeLanguageCode: String = "bn",
    val isCompletedModalOpen: Boolean = false,
    val isTestFailureModalOpen: Boolean = false,
    val rewardXpEarned: Int = 50,
    val mcqUserAnswers: Map<String, Int> = emptyMap(),
    val fillInBlankUserAnswers: Map<String, String> = emptyMap(),
    val arrangeSentenceUserAnswers: Map<String, String> = emptyMap(),
    val realLifeResponseUserAnswers: Map<String, Int> = emptyMap(),
    val masteryTestAnswers: Map<String, String> = emptyMap(),
    val masteryTestResults: Map<String, Boolean> = emptyMap(),
    val masteryTestSubmitted: Boolean = false,
    val masteryTestScorePercentage: Int = 0,
    val masteryTestPassed: Boolean = false
)

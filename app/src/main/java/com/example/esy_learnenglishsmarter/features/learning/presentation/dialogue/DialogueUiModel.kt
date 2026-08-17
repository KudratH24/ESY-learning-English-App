package com.example.esy_learnenglishsmarter.features.learning.presentation.dialogue

import com.example.esy_learnenglishsmarter.features.learning.domain.model.LessonType

/**
 * Scalable UI Model for the Dialogue Screen.
 * Prepared for future localization, audio architecture, and navigation flow.
 */
data class DialogueUiModel(
    val courseId: String,
    val unitId: String,
    val lessonId: String,
    val dialogueId: String,
    val lessonTitle: String,
    val currentStep: Int,
    val totalSteps: Int,
    val progress: Float,
    val lines: List<DialogueLineUiModel>,
    val keyExpressions: List<KeyExpressionUiModel>,
    val learningTips: List<LearningTipUiModel>,
    // Navigation metadata
    val nextLessonType: LessonType? = null
)

data class DialogueLineUiModel(
    val lineId: String,
    val speaker: SpeakerUiModel,
    val text: String,
    // Prepared for future localization
    val translatedText: String? = null,
    // Prepared for future audio architecture
    val audioId: String? = null,
    val audioDurationMillis: Long? = null,
    val playbackAvailable: Boolean = false
)

data class SpeakerUiModel(
    val id: String,
    val name: String,
    val avatarUrl: String? = null,
    val speakerAccent: String? = null // e.g., "US", "UK"
)

data class KeyExpressionUiModel(
    val id: String,
    val expression: String,
    val explanation: String,
    // Prepared for future localization
    val localizedExplanation: String? = null,
    val localizedWordHints: List<String>? = null
)

data class LearningTipUiModel(
    val id: String,
    val tip: String,
    // Prepared for future localization
    val localizedTip: String? = null
)

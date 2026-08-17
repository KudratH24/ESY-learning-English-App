package com.example.esy_learnenglishsmarter.features.learning.presentation.grammar

/**
 * UI Model for the Grammar Screen.
 */
data class GrammarUiModel(
    val lessonId: String,
    val lessonTitle: String,
    val currentTopicIndex: Int,
    val totalTopics: Int,
    val title: String,
    val rule: String,
    val pattern: String,
    val examples: List<GrammarExample>,
    val commonMistakes: List<CommonMistake>,
    val progress: Float
)

data class GrammarExample(
    val sentence: String,
    val translation: String? = null
)

data class CommonMistake(
    val incorrect: String,
    val correct: String,
    val explanation: String? = null
)

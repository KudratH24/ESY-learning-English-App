package com.example.esy_learnenglishsmarter.core.domain.model

/**
 * Core domain models for the learning data layer.
 * Decoupled from Room entities — used by ViewModels and UI.
 */

data class LessonDomain(
    val id: String,
    val title: String,
    val description: String,
    val level: String,
    val unitNumber: Int,
    val totalSteps: Int
)

data class VocabularyItem(
    val id: String,
    val lessonId: String,
    val word: String,
    val ipa: String,
    val meaning: String,
    val exampleSentence: String,
    val audioUrl: String?
)

data class GrammarTopic(
    val id: String,
    val lessonId: String,
    val title: String,
    val rule: String,
    val pattern: String,
    val examples: List<String>,
    val commonMistakes: List<CommonMistake>?
)

data class CommonMistake(
    val incorrect: String,
    val correct: String,
    val explanation: String
)

data class DialogueDomain(
    val id: String,
    val lessonId: String,
    val title: String,
    val lines: List<DialogueLine>,
    val keyExpressions: List<KeyExpression>?
)

data class DialogueLine(
    val speaker: String,
    val text: String
)

data class KeyExpression(
    val expression: String,
    val explanation: String
)

data class PracticeQuestion(
    val id: String,
    val lessonId: String,
    val type: PracticeQuestionType,
    val prompt: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanation: String
)

enum class PracticeQuestionType {
    MultipleChoice,
    FillInBlank,
    Reorder
}

data class UserProgress(
    val id: String = "default_user",
    val completedLessons: List<String>,
    val streakCount: Int,
    val totalXp: Int,
    val lastActiveDate: String
)

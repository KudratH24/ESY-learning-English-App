package com.example.esy_learnenglishsmarter.features.learning.domain.model

data class Lesson(
    val id: String,
    val unitId: String,
    val title: String,
    val description: String,
    val order: Int,
    val durationMinutes: Int,
    val type: LessonType,
    val sections: List<LessonSection> = emptyList(),
)

enum class LessonType {
    VOCABULARY, GRAMMAR, DIALOGUE, QUIZ, PRACTICE
}

sealed class LessonSection {
    data class VocabularySection(val items: List<Vocabulary>) : LessonSection()
    data class GrammarSection(val points: List<GrammarPoint>) : LessonSection()
    data class DialogueSection(val dialogue: Dialogue) : LessonSection()
    data class QuizSection(val quiz: Quiz) : LessonSection()
}

data class Vocabulary(
    val id: String,
    val word: String,
    val meaning: String,
    val example: String,
    val audioUrl: String?
)

data class GrammarPoint(
    val id: String,
    val title: String,
    val explanation: String,
    val examples: List<String>
)

data class Dialogue(
    val id: String,
    val title: String,
    val lines: List<DialogueLine>
)

data class DialogueLine(
    val speaker: String,
    val text: String,
    val audioUrl: String?
)

data class Quiz(
    val id: String,
    val questions: List<QuizQuestion>
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String?
)

data class PracticeSession(
    val id: String,
    val lessonId: String,
    val startTime: Long,
    val endTime: Long?,
    val score: Int?
)

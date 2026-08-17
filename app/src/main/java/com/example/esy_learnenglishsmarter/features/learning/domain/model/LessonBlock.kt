package com.example.esy_learnenglishsmarter.features.learning.domain.model

/**
 * Modular learning blocks that can be combined to form any lesson.
 * Designed to avoid a monolithic hierarchy.
 */
sealed interface LessonBlock {
    val id: String
    val order: Int
    val skillTags: List<SkillTag>

    data class Vocabulary(
        override val id: String,
        override val order: Int,
        val word: String,
        val phonetic: String? = null,
        val audio: ResourceReference.Audio? = null,
        val meaning: LocalizedId,
        val examples: List<ExampleSentence>,
        override val skillTags: List<SkillTag> = listOf(SkillTag.VOCABULARY)
    ) : LessonBlock

    data class Grammar(
        override val id: String,
        override val order: Int,
        val title: LocalizedId,
        val rule: LocalizedId,
        val pattern: String,
        val examples: List<ExampleSentence>,
        val commonMistakes: List<CommonMistakeBlock>? = null,
        override val skillTags: List<SkillTag> = listOf(SkillTag.GRAMMAR)
    ) : LessonBlock

    data class Dialogue(
        override val id: String,
        override val order: Int,
        val participants: List<Participant>,
        val lines: List<DialogueBlockLine>,
        val keyExpressions: List<KeyExpressionBlock>,
        override val skillTags: List<SkillTag> = listOf(SkillTag.CONVERSATION, SkillTag.SPEAKING)
    ) : LessonBlock

    data class Practice(
        override val id: String,
        override val order: Int,
        val question: LocalizedId,
        val prompt: String? = null,
        val options: List<Option>,
        val feedback: LocalizedId? = null,
        override val skillTags: List<SkillTag> = emptyList() // Configurable per question
    ) : LessonBlock
    
    data class Quiz(
        override val id: String,
        override val order: Int,
        val questions: List<Practice>,
        val passingScore: Int = 80,
        override val skillTags: List<SkillTag> = emptyList()
    ) : LessonBlock
}

data class ExampleSentence(
    val english: String,
    val translation: LocalizedId? = null,
    val audio: ResourceReference.Audio? = null
)

data class CommonMistakeBlock(
    val incorrect: String,
    val correct: String,
    val explanation: LocalizedId
)

data class Participant(
    val id: String,
    val name: LocalizedId,
    val avatar: ResourceReference.Image? = null
)

data class DialogueBlockLine(
    val participantId: String,
    val text: String,
    val audio: ResourceReference.Audio? = null
)

data class KeyExpressionBlock(
    val expression: String,
    val explanation: LocalizedId
)

data class Option(
    val id: String,
    val content: String, // Can be text or image URL reference
    val isCorrect: Boolean,
    val type: OptionType = OptionType.TEXT
)

enum class OptionType {
    TEXT, IMAGE, AUDIO
}

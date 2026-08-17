package com.example.esy_learnenglishsmarter.features.learning.domain.model

/**
 * Independent Difficulty levels for learning content.
 */
enum class Difficulty {
    BEGINNER,
    ELEMENTARY,
    INTERMEDIATE,
    UPPER_INTERMEDIATE,
    ADVANCED,
    MASTER
}

/**
 * Specific skill tags focused on spoken English and practical usage.
 */
enum class SkillTag {
    VOCABULARY,
    GRAMMAR,
    PRONUNCIATION,
    LISTENING,
    SPEAKING,
    CONVERSATION,
    PHRASAL_VERBS,
    IDIOMS,
    BUSINESS_ENGLISH,
    TRAVEL_ENGLISH,
    DAILY_LIFE
}

/**
 * Standard CEFR levels for proficiency mapping.
 */
enum class CEFRLevel {
    A1, A2, B1, B2, C1, C2
}

/**
 * Scalable identifier for localized content.
 * decouples content from actual strings, allowing for external providers.
 */
data class LocalizedId(val id: String)

/**
 * Defines a learning objective for a module or lesson.
 */
data class LearningObjective(
    val id: String,
    val description: LocalizedId,
    val skillTag: SkillTag
)

/**
 * Defines prerequisites for starting a lesson or module.
 */
data class LessonPrerequisite(
    val lessonId: String,
    val minScore: Int = 0,
    val requiredSkillTags: List<SkillTag> = emptyList()
)

package com.example.esy_learnenglishsmarter.features.reallife.domain.model

import kotlinx.serialization.Serializable

/**
 * Speaker role in a conversational turn.
 */
@Serializable
enum class SpeakerRole {
    OTHER_PERSON,
    LEARNER
}

/**
 * Difficulty tier for dialogues.
 */
@Serializable
enum class DialogueDifficulty {
    EASY,
    MEDIUM,
    HARD,
    CHALLENGE;

    companion object {
        fun fromString(value: String?): DialogueDifficulty {
            return when (value?.uppercase()?.trim()) {
                "EASY" -> EASY
                "HARD" -> HARD
                "CHALLENGE" -> CHALLENGE
                else -> MEDIUM
            }
        }
    }
}

/**
 * Communicative tone classification for social English learning.
 */
@Serializable
enum class DialogueTone {
    VERY_POLITE,
    POLITE,
    NATURAL,
    FRIENDLY,
    PROFESSIONAL,
    CASUAL,
    DIRECT,
    TOO_DIRECT;

    companion object {
        fun fromString(value: String?): DialogueTone {
            return when (value?.uppercase()?.trim()) {
                "VERY_POLITE", "VERY POLITE" -> VERY_POLITE
                "POLITE" -> POLITE
                "FRIENDLY" -> FRIENDLY
                "PROFESSIONAL" -> PROFESSIONAL
                "CASUAL" -> CASUAL
                "DIRECT" -> DIRECT
                "TOO_DIRECT", "TOO DIRECT" -> TOO_DIRECT
                else -> NATURAL
            }
        }
    }
}

/**
 * Pragmatic / Communicative intent of a turn or response.
 */
@Serializable
enum class CommunicativeIntent {
    GREET,
    ANSWER,
    REQUEST,
    ASK_INFORMATION,
    ACCEPT,
    DECLINE,
    APOLOGIZE,
    THANK,
    CLARIFY,
    CONFIRM,
    CHOOSE,
    RESPOND_TO_PROBLEM,
    MAKE_A_SUGGESTION,
    CLOSE_CONVERSATION;

    companion object {
        fun fromString(value: String?): CommunicativeIntent {
            return try {
                valueOf(value?.uppercase()?.trim() ?: "ANSWER")
            } catch (e: Exception) {
                ANSWER
            }
        }
    }
}

/**
 * Categorization of evaluation result for learner responses.
 */
@Serializable
enum class DialogueEvaluationType {
    BEST_NATURAL,
    GOOD_ACCEPTABLE,
    TOO_DIRECT,
    WRONG_INTENT,
    CONTEXTUALLY_INAPPROPRIATE
}

/**
 * Pragmatic English quality tiers teaching:
 * GRAMMATICALLY CORRECT != ALWAYS SOCIALLY NATURAL
 */
@Serializable
enum class ResponseQualityTier {
    BEST,
    GOOD,
    ACCEPTABLE,
    NEEDS_IMPROVEMENT,
    INCORRECT;

    companion object {
        fun fromEvaluation(evalType: DialogueEvaluationType, tone: DialogueTone): ResponseQualityTier {
            return when (evalType) {
                DialogueEvaluationType.BEST_NATURAL -> BEST
                DialogueEvaluationType.GOOD_ACCEPTABLE -> if (tone == DialogueTone.VERY_POLITE || tone == DialogueTone.NATURAL) GOOD else ACCEPTABLE
                DialogueEvaluationType.TOO_DIRECT -> NEEDS_IMPROVEMENT
                DialogueEvaluationType.WRONG_INTENT -> INCORRECT
                DialogueEvaluationType.CONTEXTUALLY_INAPPROPRIATE -> INCORRECT
            }
        }
    }
}

/**
 * Progressive 4-level hint model for scaffolded conversation learning.
 */
@Serializable
data class ConversationProgressiveHint(
    val level1ReflectIntent: Map<String, String> = emptyMap(),
    val level2Function: Map<String, String> = emptyMap(),
    val level3PhraseStarter: String = "",
    val level4ModelResponse: String = ""
) {
    fun getLevel1(langCode: String): String {
        return level1ReflectIntent[langCode] ?: level1ReflectIntent["bn"] ?: level1ReflectIntent["en"] ?: "Think about what you need to communicate in this situation."
    }

    fun getLevel2(langCode: String): String {
        return level2Function[langCode] ?: level2Function["bn"] ?: level2Function["en"] ?: "Identify the communicative function needed (e.g. polite request or clarification)."
    }
}

/**
 * Adaptive difficulty modifier based on performance patterns.
 */
@Serializable
enum class ConversationAdaptiveModifier {
    STANDARD,
    SUPPORT_CONFIDENCE,
    CHALLENGE_BOOST
}

/**
 * Deterministic conversation mastery rank based on 0-100 score.
 */
@Serializable
enum class ConversationMasteryRank {
    GETTING_STARTED,
    BUILDING_CONFIDENCE,
    STRONG_COMMUNICATOR,
    CONVERSATION_MASTERY,
    REAL_LIFE_COMMUNICATOR;

    companion object {
        fun fromScore(score: Int): ConversationMasteryRank {
            return when {
                score >= 95 -> REAL_LIFE_COMMUNICATOR
                score >= 85 -> CONVERSATION_MASTERY
                score >= 75 -> STRONG_COMMUNICATOR
                score >= 60 -> BUILDING_CONFIDENCE
                else -> GETTING_STARTED
            }
        }
    }
}

/**
 * Real-time metrics for adaptive conversation performance.
 */
@Serializable
data class ConversationAdaptiveMetrics(
    val totalAttempts: Int = 0,
    val firstAttemptSuccesses: Int = 0,
    val naturalResponsesCount: Int = 0,
    val goodResponsesCount: Int = 0,
    val acceptableResponsesCount: Int = 0,
    val needsImprovementCount: Int = 0,
    val tooDirectResponsesCount: Int = 0,
    val wrongIntentResponsesCount: Int = 0,
    val hintsUsedCount: Int = 0,
    val maxHintLevelReached: Int = 0,
    val consecutiveSuccessStreak: Int = 0,
    val consecutiveWeakStreak: Int = 0,
    val adaptiveModifier: ConversationAdaptiveModifier = ConversationAdaptiveModifier.STANDARD,
    val masteryScore: Int = 0,
    val masteryRank: ConversationMasteryRank = ConversationMasteryRank.GETTING_STARTED
)

/**
 * A selectable response option for a learner turn.
 */
@Serializable
data class DialogueResponseOption(
    val id: String,
    val textEn: String,
    val nativeMeaning: Map<String, String> = emptyMap(),
    val intent: CommunicativeIntent = CommunicativeIntent.ANSWER,
    val tone: DialogueTone = DialogueTone.NATURAL,
    val evaluationType: DialogueEvaluationType = DialogueEvaluationType.BEST_NATURAL,
    val qualityTier: ResponseQualityTier = ResponseQualityTier.BEST,
    val isCorrect: Boolean = true,
    val isBestResponse: Boolean = false,
    val explanationEn: String = "",
    val explanationNative: Map<String, String> = emptyMap(),
    val patternReference: String? = null,
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val sentenceBuildingReference: String? = null
) {
    fun getNativeMeaning(langCode: String): String {
        return nativeMeaning[langCode] ?: nativeMeaning["bn"] ?: nativeMeaning["en"] ?: ""
    }

    fun getExplanation(langCode: String): String {
        return explanationNative[langCode] ?: explanationNative["bn"] ?: explanationEn
    }
}

/**
 * A single conversational turn within a dialogue.
 */
@Serializable
data class DialogueTurn(
    val id: String,
    val turnNumber: Int,
    val speakerRole: SpeakerRole,
    val speakerName: String,
    val speakerAvatarEmoji: String = "👤",
    val messageEn: String,
    val nativeMeaning: Map<String, String> = emptyMap(),
    val intent: CommunicativeIntent = CommunicativeIntent.ANSWER,
    val tone: DialogueTone = DialogueTone.NATURAL,
    val audioUrl: String? = null,
    val responseOptions: List<DialogueResponseOption> = emptyList(),
    val patternReference: String? = null,
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val sentenceBuildingReference: String? = null,
    val progressiveHint: ConversationProgressiveHint? = null,
    val explanationEn: String? = null,
    val explanationNative: Map<String, String> = emptyMap()
) {
    val isLearnerTurn: Boolean get() = speakerRole == SpeakerRole.LEARNER

    fun getNativeMeaning(langCode: String): String {
        return nativeMeaning[langCode] ?: nativeMeaning["bn"] ?: nativeMeaning["en"] ?: ""
    }

    fun getExplanation(langCode: String): String {
        return explanationNative[langCode] ?: explanationNative["bn"] ?: explanationEn ?: ""
    }

    fun getBestResponseOption(): DialogueResponseOption? {
        return responseOptions.find { it.isBestResponse } ?: responseOptions.find { it.isCorrect } ?: responseOptions.firstOrNull()
    }
}

/**
 * A complete, multi-turn scenario dialogue.
 */
@Serializable
data class ScenarioDialogue(
    val id: String,
    val scenarioId: String,
    val titleEn: String,
    val titleNative: Map<String, String> = emptyMap(),
    val contextDescriptionEn: String,
    val contextDescriptionNative: Map<String, String> = emptyMap(),
    val communicationGoalEn: String,
    val communicationGoalNative: Map<String, String> = emptyMap(),
    val category: String = "Real-Life Conversation",
    val difficulty: DialogueDifficulty = DialogueDifficulty.MEDIUM,
    val turns: List<DialogueTurn>,
    val patternReferences: List<String> = emptyList(),
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val sentenceBuildingReferences: List<String> = emptyList(),
    val socialContext: String? = null,
    val sortOrder: Int = 1
) {
    val totalTurns: Int get() = turns.size
    val learnerTurnsCount: Int get() = turns.count { it.isLearnerTurn }

    fun getTitle(langCode: String): String {
        return titleNative[langCode] ?: titleNative["bn"] ?: titleEn
    }

    fun getContextDescription(langCode: String): String {
        return contextDescriptionNative[langCode] ?: contextDescriptionNative["bn"] ?: contextDescriptionEn
    }

    fun getCommunicationGoal(langCode: String): String {
        return communicationGoalNative[langCode] ?: communicationGoalNative["bn"] ?: communicationGoalEn
    }
}

package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation

import androidx.compose.ui.graphics.Color
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationAdaptiveModifier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationMasteryRank
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueEvaluationType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTone
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ResponseQualityTier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SpeakerRole

/**
 * Visual configuration tokens and styling rules for Section 07 Conversation Studio (Phase 2).
 */
object ConversationVisualConfig {

    // --- Difficulty Styling ---
    fun getDifficultyLabel(difficulty: DialogueDifficulty): String {
        return when (difficulty) {
            DialogueDifficulty.EASY -> "EASY"
            DialogueDifficulty.MEDIUM -> "MEDIUM"
            DialogueDifficulty.HARD -> "HARD"
            DialogueDifficulty.CHALLENGE -> "CHALLENGE"
        }
    }

    fun getDifficultyIcon(difficulty: DialogueDifficulty): String {
        return when (difficulty) {
            DialogueDifficulty.EASY -> "🟢"
            DialogueDifficulty.MEDIUM -> "🔷"
            DialogueDifficulty.HARD -> "⚡"
            DialogueDifficulty.CHALLENGE -> "👑"
        }
    }

    fun getDifficultyColor(difficulty: DialogueDifficulty): Color {
        return when (difficulty) {
            DialogueDifficulty.EASY -> Color(0xFF10B981) // Emerald
            DialogueDifficulty.MEDIUM -> Color(0xFF0284C7) // Sky
            DialogueDifficulty.HARD -> Color(0xFFD97706) // Amber
            DialogueDifficulty.CHALLENGE -> Color(0xFF7C3AED) // Purple
        }
    }

    fun getDifficultyContainerColor(difficulty: DialogueDifficulty): Color {
        return when (difficulty) {
            DialogueDifficulty.EASY -> Color(0xFFECFDF5)
            DialogueDifficulty.MEDIUM -> Color(0xFFF0F9FF)
            DialogueDifficulty.HARD -> Color(0xFFFFFBEB)
            DialogueDifficulty.CHALLENGE -> Color(0xFFFAF5FF)
        }
    }

    // --- Response Quality Tier Styling ---
    fun getQualityTierLabel(tier: ResponseQualityTier): String {
        return when (tier) {
            ResponseQualityTier.BEST -> "Best Choice"
            ResponseQualityTier.GOOD -> "Good & Polite"
            ResponseQualityTier.ACCEPTABLE -> "Acceptable"
            ResponseQualityTier.NEEDS_IMPROVEMENT -> "Needs Improvement"
            ResponseQualityTier.INCORRECT -> "Wrong Intent"
        }
    }

    fun getQualityTierIcon(tier: ResponseQualityTier): String {
        return when (tier) {
            ResponseQualityTier.BEST -> "🌟"
            ResponseQualityTier.GOOD -> "✨"
            ResponseQualityTier.ACCEPTABLE -> "✓"
            ResponseQualityTier.NEEDS_IMPROVEMENT -> "⚠️"
            ResponseQualityTier.INCORRECT -> "❌"
        }
    }

    fun getQualityTierColor(tier: ResponseQualityTier): Color {
        return when (tier) {
            ResponseQualityTier.BEST -> Color(0xFF059669) // Emerald
            ResponseQualityTier.GOOD -> Color(0xFF0284C7) // Blue
            ResponseQualityTier.ACCEPTABLE -> Color(0xFF4B5563) // Slate
            ResponseQualityTier.NEEDS_IMPROVEMENT -> Color(0xFFEA580C) // Orange
            ResponseQualityTier.INCORRECT -> Color(0xFFDC2626) // Crimson
        }
    }

    fun getQualityTierContainerColor(tier: ResponseQualityTier): Color {
        return when (tier) {
            ResponseQualityTier.BEST -> Color(0xFFECFDF5)
            ResponseQualityTier.GOOD -> Color(0xFFF0F9FF)
            ResponseQualityTier.ACCEPTABLE -> Color(0xFFF3F4F6)
            ResponseQualityTier.NEEDS_IMPROVEMENT -> Color(0xFFFFF7ED)
            ResponseQualityTier.INCORRECT -> Color(0xFFFEF2F2)
        }
    }

    // --- Mastery Rank Styling ---
    fun getMasteryRankIcon(rank: ConversationMasteryRank): String {
        return when (rank) {
            ConversationMasteryRank.GETTING_STARTED -> "🌱"
            ConversationMasteryRank.BUILDING_CONFIDENCE -> "🧩"
            ConversationMasteryRank.STRONG_COMMUNICATOR -> "⚡"
            ConversationMasteryRank.CONVERSATION_MASTERY -> "⭐"
            ConversationMasteryRank.REAL_LIFE_COMMUNICATOR -> "🏆"
        }
    }

    fun getMasteryRankTitle(rank: ConversationMasteryRank): String {
        return when (rank) {
            ConversationMasteryRank.GETTING_STARTED -> "Getting Started"
            ConversationMasteryRank.BUILDING_CONFIDENCE -> "Building Confidence"
            ConversationMasteryRank.STRONG_COMMUNICATOR -> "Strong Communicator"
            ConversationMasteryRank.CONVERSATION_MASTERY -> "Conversation Mastery"
            ConversationMasteryRank.REAL_LIFE_COMMUNICATOR -> "Real-Life Communicator"
        }
    }

    fun getMasteryRankColor(rank: ConversationMasteryRank): Color {
        return when (rank) {
            ConversationMasteryRank.GETTING_STARTED -> Color(0xFF6B7280)
            ConversationMasteryRank.BUILDING_CONFIDENCE -> Color(0xFF0284C7)
            ConversationMasteryRank.STRONG_COMMUNICATOR -> Color(0xFF059669)
            ConversationMasteryRank.CONVERSATION_MASTERY -> Color(0xFF7C3AED)
            ConversationMasteryRank.REAL_LIFE_COMMUNICATOR -> Color(0xFFD97706)
        }
    }

    // --- Adaptive Modifier Styling ---
    fun getAdaptiveModifierIcon(modifier: ConversationAdaptiveModifier): String {
        return when (modifier) {
            ConversationAdaptiveModifier.STANDARD -> "🎯"
            ConversationAdaptiveModifier.SUPPORT_CONFIDENCE -> "🌱"
            ConversationAdaptiveModifier.CHALLENGE_BOOST -> "⚡"
        }
    }

    fun getAdaptiveModifierColor(modifier: ConversationAdaptiveModifier): Color {
        return when (modifier) {
            ConversationAdaptiveModifier.STANDARD -> Color(0xFF0284C7)
            ConversationAdaptiveModifier.SUPPORT_CONFIDENCE -> Color(0xFF10B981)
            ConversationAdaptiveModifier.CHALLENGE_BOOST -> Color(0xFF7C3AED)
        }
    }

    // --- Tone Styling ---
    fun getToneIcon(tone: DialogueTone): String {
        return when (tone) {
            DialogueTone.VERY_POLITE -> "🙏"
            DialogueTone.POLITE -> "✨"
            DialogueTone.NATURAL -> "🌿"
            DialogueTone.FRIENDLY -> "😊"
            DialogueTone.PROFESSIONAL -> "💼"
            DialogueTone.CASUAL -> "💬"
            DialogueTone.DIRECT -> "📍"
            DialogueTone.TOO_DIRECT -> "⚠️"
        }
    }

    fun getToneLabel(tone: DialogueTone): String {
        return when (tone) {
            DialogueTone.VERY_POLITE -> "Very Polite"
            DialogueTone.POLITE -> "Polite"
            DialogueTone.NATURAL -> "Natural"
            DialogueTone.FRIENDLY -> "Friendly"
            DialogueTone.PROFESSIONAL -> "Professional"
            DialogueTone.CASUAL -> "Casual"
            DialogueTone.DIRECT -> "Direct"
            DialogueTone.TOO_DIRECT -> "Too Direct"
        }
    }

    fun getToneColor(tone: DialogueTone): Color {
        return when (tone) {
            DialogueTone.VERY_POLITE -> Color(0xFF059669) // Green
            DialogueTone.POLITE -> Color(0xFF0284C7) // Blue
            DialogueTone.NATURAL -> Color(0xFF10B981) // Emerald
            DialogueTone.FRIENDLY -> Color(0xFF0D9488) // Teal
            DialogueTone.PROFESSIONAL -> Color(0xFF4F46E5) // Indigo
            DialogueTone.CASUAL -> Color(0xFF6B7280) // Gray
            DialogueTone.DIRECT -> Color(0xFFD97706) // Amber
            DialogueTone.TOO_DIRECT -> Color(0xFFEA580C) // Orange/Warning
        }
    }

    fun getToneContainerColor(tone: DialogueTone): Color {
        return when (tone) {
            DialogueTone.VERY_POLITE -> Color(0xFFECFDF5)
            DialogueTone.POLITE -> Color(0xFFF0F9FF)
            DialogueTone.NATURAL -> Color(0xFFECFDF5)
            DialogueTone.FRIENDLY -> Color(0xFFF0FDFA)
            DialogueTone.PROFESSIONAL -> Color(0xFFEEF2FF)
            DialogueTone.CASUAL -> Color(0xFFF3F4F6)
            DialogueTone.DIRECT -> Color(0xFFFFFBEB)
            DialogueTone.TOO_DIRECT -> Color(0xFFFFF7ED)
        }
    }

    // --- Evaluation Type Styling ---
    fun getEvaluationIcon(type: DialogueEvaluationType): String {
        return when (type) {
            DialogueEvaluationType.BEST_NATURAL -> "✓"
            DialogueEvaluationType.GOOD_ACCEPTABLE -> "✓"
            DialogueEvaluationType.TOO_DIRECT -> "⚠️"
            DialogueEvaluationType.WRONG_INTENT -> "💡"
            DialogueEvaluationType.CONTEXTUALLY_INAPPROPRIATE -> "🔎"
        }
    }

    fun getEvaluationColor(type: DialogueEvaluationType): Color {
        return when (type) {
            DialogueEvaluationType.BEST_NATURAL -> Color(0xFF059669)
            DialogueEvaluationType.GOOD_ACCEPTABLE -> Color(0xFF0284C7)
            DialogueEvaluationType.TOO_DIRECT -> Color(0xFFEA580C)
            DialogueEvaluationType.WRONG_INTENT -> Color(0xFF7C3AED)
            DialogueEvaluationType.CONTEXTUALLY_INAPPROPRIATE -> Color(0xFFDC2626)
        }
    }

    fun getEvaluationContainerColor(type: DialogueEvaluationType): Color {
        return when (type) {
            DialogueEvaluationType.BEST_NATURAL -> Color(0xFFECFDF5)
            DialogueEvaluationType.GOOD_ACCEPTABLE -> Color(0xFFF0F9FF)
            DialogueEvaluationType.TOO_DIRECT -> Color(0xFFFFF7ED)
            DialogueEvaluationType.WRONG_INTENT -> Color(0xFFFAF5FF)
            DialogueEvaluationType.CONTEXTUALLY_INAPPROPRIATE -> Color(0xFFFEF2F2)
        }
    }

    // --- Speaker Visuals ---
    fun getSpeakerBadgeColor(role: SpeakerRole): Color {
        return when (role) {
            SpeakerRole.OTHER_PERSON -> Color(0xFF4F46E5) // Indigo
            SpeakerRole.LEARNER -> Color(0xFF059669) // Emerald
        }
    }

    fun getSpeakerBubbleColor(role: SpeakerRole): Color {
        return when (role) {
            SpeakerRole.OTHER_PERSON -> Color(0xFFF8FAFC) // Light Slate
            SpeakerRole.LEARNER -> Color(0xFFF0FDF4) // Light Emerald Tint
        }
    }

    fun getSpeakerBorderColor(role: SpeakerRole): Color {
        return when (role) {
            SpeakerRole.OTHER_PERSON -> Color(0xFFE2E8F0)
            SpeakerRole.LEARNER -> Color(0xFFBBF7D0)
        }
    }

    // --- Scenario Icon Resolver ---
    fun resolveScenarioIcon(scenarioId: String, category: String): String {
        return when {
            scenarioId.contains("restaurant", ignoreCase = true) -> "🍽️"
            scenarioId.contains("airport", ignoreCase = true) && !scenarioId.contains("immigration", ignoreCase = true) -> "✈️"
            scenarioId.contains("hotel", ignoreCase = true) -> "🏨"
            scenarioId.contains("shopping", ignoreCase = true) -> "🛍️"
            scenarioId.contains("doctor", ignoreCase = true) -> "🩺"
            scenarioId.contains("bank", ignoreCase = true) -> "🏦"
            scenarioId.contains("transportation", ignoreCase = true) -> "🚌"
            scenarioId.contains("postoffice", ignoreCase = true) || scenarioId.contains("post", ignoreCase = true) -> "📮"
            scenarioId.contains("workplace", ignoreCase = true) || scenarioId.contains("office", ignoreCase = true) -> "💼"
            scenarioId.contains("trainstation", ignoreCase = true) || scenarioId.contains("train", ignoreCase = true) -> "🚆"
            scenarioId.contains("immigration", ignoreCase = true) || scenarioId.contains("customs", ignoreCase = true) -> "🛂"
            category.contains("dining", ignoreCase = true) -> "🍽️"
            category.contains("travel", ignoreCase = true) -> "✈️"
            category.contains("health", ignoreCase = true) -> "🩺"
            category.contains("finance", ignoreCase = true) -> "🏦"
            else -> "🎭"
        }
    }
}

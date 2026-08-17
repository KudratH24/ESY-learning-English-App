package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

import androidx.compose.ui.graphics.Color

/**
 * Semantic classification for sentence tokens.
 * Provides fine-grained grammatical and contextual categorization.
 */
enum class SentenceSemanticType {
    STRUCTURE,
    SUBJECT,
    VERB,
    OBJECT,
    ARTICLE,
    PREPOSITION,
    TIME,
    PLACE,
    ITEM,
    PERSON,
    QUESTION,
    AUXILIARY,
    ADVERB,
    OTHER
}

/**
 * Visual styling configuration and token helpers for Section 06 Sentence Building.
 * Completely topic-agnostic and data-driven.
 */
object SentenceBuildingVisualConfig {

    /**
     * Resolves visual emoji/icon accent for a token based on semantic type and word content.
     */
    fun resolveTokenEmoji(word: String, semanticType: SentenceSemanticType): String? {
        val lower = word.lowercase().trim().trimEnd('.', '?', '!', ',')
        return when {
            // Contextual word specific overrides
            lower in listOf("i", "me", "my") -> "🧑"
            lower in listOf("we", "us", "our") -> "👥"
            lower in listOf("you", "your") -> "👤"
            lower in listOf("he", "him", "she", "her", "they") -> "👤"
            lower in listOf("could", "would", "can", "may") -> "🙏"
            lower in listOf("please", "thanks", "thank") -> "✨"
            lower in listOf("table", "seat", "booth", "chair") -> "🪑"
            lower in listOf("bill", "check", "receipt", "invoice") -> "🧾"
            lower in listOf("menu", "card", "list") -> "📋"
            lower in listOf("water", "coffee", "tea", "juice", "drink") -> "☕"
            lower in listOf("food", "dish", "meal", "salmon", "pasta", "pizza") -> "🍽️"
            lower in listOf("ticket", "boarding pass", "pass", "passport") -> "🎫"
            lower in listOf("gate", "terminal", "station", "platform", "room") -> "🚪"
            lower in listOf("bag", "luggage", "suitcase", "backpack") -> "🧳"
            lower in listOf("doctor", "appointment", "medicine", "pill") -> "🩺"
            lower in listOf("account", "card", "money", "cash", "deposit") -> "💳"
            lower in listOf("where", "which", "what", "when", "how", "why") -> "❓"
            lower in listOf("here", "there", "near", "window", "corner") -> "📍"
            lower in listOf("now", "today", "tomorrow", "tonight", "later") -> "⏰"

            // Fallback by semantic type
            semanticType == SentenceSemanticType.QUESTION -> "❓"
            semanticType == SentenceSemanticType.AUXILIARY -> "⚡"
            semanticType == SentenceSemanticType.STRUCTURE -> "🧩"
            semanticType == SentenceSemanticType.SUBJECT -> "👤"
            semanticType == SentenceSemanticType.VERB -> "🎯"
            semanticType == SentenceSemanticType.OBJECT || semanticType == SentenceSemanticType.ITEM -> "📦"
            semanticType == SentenceSemanticType.PLACE -> "📍"
            semanticType == SentenceSemanticType.TIME -> "⏰"
            else -> null
        }
    }

    /**
     * Automatic semantic classification heuristic for English tokens.
     */
    fun classifySemanticType(word: String): SentenceSemanticType {
        val clean = word.lowercase().trim().trimEnd('.', '?', '!', ',')
        return when {
            clean in listOf("where", "what", "which", "who", "when", "why", "how") ->
                SentenceSemanticType.QUESTION

            clean in listOf("could", "would", "can", "should", "may", "might", "must", "do", "does", "did", "have to") ->
                SentenceSemanticType.AUXILIARY

            clean in listOf("i", "we", "you", "he", "she", "it", "they") ->
                SentenceSemanticType.SUBJECT

            clean in listOf("please", "kindly", "excuse me", "hello", "hi", "sorry", "thank you", "thanks") ->
                SentenceSemanticType.STRUCTURE

            clean in listOf("a", "an", "the", "some", "any", "this", "that", "these", "those") ->
                SentenceSemanticType.ARTICLE

            clean in listOf("in", "on", "at", "for", "to", "with", "near", "by", "from", "under", "over", "into", "onto") ->
                SentenceSemanticType.PREPOSITION

            clean in listOf("get", "have", "want", "like", "order", "split", "need", "take", "bring", "show", "give", "check", "pay", "book", "reserve", "see", "ask", "go") ->
                SentenceSemanticType.VERB

            clean in listOf("table", "bill", "check", "menu", "water", "coffee", "salad", "salmon", "pasta", "dish", "ticket", "bag", "passport", "seat", "room", "key", "form", "doctor", "account") ->
                SentenceSemanticType.ITEM

            clean in listOf("window", "station", "gate", "terminal", "airport", "hotel", "restaurant", "hospital", "bank", "corner", "counter", "aisle", "here", "there") ->
                SentenceSemanticType.PLACE

            clean in listOf("now", "later", "today", "tonight", "tomorrow", "soon", "early", "late", "minutes", "hours") ->
                SentenceSemanticType.TIME

            clean in listOf("evenly", "quickly", "politely", "directly", "together", "separately", "slowly", "very", "too", "also") ->
                SentenceSemanticType.ADVERB

            clean in listOf("waiter", "server", "agent", "officer", "doctor", "nurse", "manager", "passenger", "driver") ->
                SentenceSemanticType.PERSON

            else -> SentenceSemanticType.OTHER
        }
    }

    /**
     * Resolves scenario icon for the mission hero.
     */
    fun resolveScenarioIcon(scenarioId: String, category: String): String {
        val id = scenarioId.lowercase()
        val cat = category.lowercase()
        return when {
            id.contains("restaurant") -> "🍽️"
            id.contains("airport") -> "✈️"
            id.contains("hotel") -> "🏨"
            id.contains("shopping") || id.contains("store") -> "🛍️"
            id.contains("doctor") || id.contains("hospital") -> "🩺"
            id.contains("bank") -> "🏦"
            id.contains("transport") || id.contains("bus") -> "🚌"
            id.contains("train") || id.contains("station") -> "🚆"
            id.contains("post") -> "📮"
            id.contains("work") -> "💼"
            id.contains("immigration") -> "🛂"
            cat.contains("dining") || cat.contains("food") -> "🍽️"
            cat.contains("hospitality") || cat.contains("hotel") -> "🏨"
            cat.contains("flight") -> "✈️"
            cat.contains("shopping") -> "🛍️"
            cat.contains("health") || cat.contains("medical") -> "🩺"
            cat.contains("finance") -> "🏦"
            cat.contains("transit") || cat.contains("travel") -> "✈️"
            else -> "💬"
        }
    }

    /**
     * Accent tint colors for token semantics.
     */
    fun getSemanticBadgeColor(semanticType: SentenceSemanticType): Color {
        return when (semanticType) {
            SentenceSemanticType.QUESTION -> Color(0xFF8B5CF6) // Purple
            SentenceSemanticType.AUXILIARY -> Color(0xFF0EA5E9) // Sky Blue
            SentenceSemanticType.STRUCTURE -> Color(0xFF10B981) // Emerald
            SentenceSemanticType.SUBJECT -> Color(0xFFF59E0B) // Amber
            SentenceSemanticType.VERB -> Color(0xFFEF4444) // Rose
            SentenceSemanticType.ITEM, SentenceSemanticType.OBJECT -> Color(0xFF6366F1) // Indigo
            SentenceSemanticType.PLACE -> Color(0xFF14B8A6) // Teal
            SentenceSemanticType.TIME -> Color(0xFFF97316) // Orange
            SentenceSemanticType.ARTICLE, SentenceSemanticType.PREPOSITION -> Color(0xFF64748B) // Slate
            SentenceSemanticType.PERSON -> Color(0xFFEC4899) // Pink
            SentenceSemanticType.ADVERB -> Color(0xFF84CC16) // Lime
            SentenceSemanticType.OTHER -> Color(0xFF6B7280) // Gray
        }
    }

    /**
     * Colors for Difficulty badges.
     */
    fun getDifficultyColor(difficulty: SentenceDifficulty): Color {
        return when (difficulty) {
            SentenceDifficulty.EASY -> Color(0xFF10B981) // Emerald Green
            SentenceDifficulty.MEDIUM -> Color(0xFF0EA5E9) // Sky Blue
            SentenceDifficulty.HARD -> Color(0xFFF59E0B) // Amber
            SentenceDifficulty.CHALLENGE -> Color(0xFF8B5CF6) // Purple
        }
    }

    /**
     * Container background colors for Difficulty badges.
     */
    fun getDifficultyContainerColor(difficulty: SentenceDifficulty): Color {
        return when (difficulty) {
            SentenceDifficulty.EASY -> Color(0xFFECFDF5)
            SentenceDifficulty.MEDIUM -> Color(0xFFF0F9FF)
            SentenceDifficulty.HARD -> Color(0xFFFFFBEB)
            SentenceDifficulty.CHALLENGE -> Color(0xFFFAF5FF)
        }
    }

    /**
     * Accessible Icons for Difficulty badges (ensuring difficulty does not depend solely on color).
     */
    fun getDifficultyIcon(difficulty: SentenceDifficulty): String {
        return when (difficulty) {
            SentenceDifficulty.EASY -> "🟢"
            SentenceDifficulty.MEDIUM -> "🔷"
            SentenceDifficulty.HARD -> "⚡"
            SentenceDifficulty.CHALLENGE -> "👑"
        }
    }

    /**
     * Subtle semantic container background color for word chips.
     */
    fun getSemanticContainerColor(semanticType: SentenceSemanticType): Color {
        return when (semanticType) {
            SentenceSemanticType.QUESTION -> Color(0xFFFAF5FF) // Light Purple
            SentenceSemanticType.AUXILIARY -> Color(0xFFF0F9FF) // Light Sky
            SentenceSemanticType.STRUCTURE -> Color(0xFFECFDF5) // Light Emerald
            SentenceSemanticType.SUBJECT -> Color(0xFFFFFBEB) // Light Amber
            SentenceSemanticType.VERB -> Color(0xFFFEF2F2) // Light Rose
            SentenceSemanticType.ITEM, SentenceSemanticType.OBJECT -> Color(0xFFEEF2FF) // Light Indigo
            SentenceSemanticType.PLACE -> Color(0xFFF0FDFA) // Light Teal
            SentenceSemanticType.TIME -> Color(0xFFFFF7ED) // Light Orange
            SentenceSemanticType.ARTICLE, SentenceSemanticType.PREPOSITION -> Color(0xFFF8FAFC) // Light Slate
            SentenceSemanticType.PERSON -> Color(0xFFFDF2F8) // Light Pink
            SentenceSemanticType.ADVERB -> Color(0xFFF7FEE7) // Light Lime
            SentenceSemanticType.OTHER -> Color(0xFFF9FAFB) // Light Gray
        }
    }

    /**
     * Subtle semantic border color for word chips.
     */
    fun getSemanticBorderColor(semanticType: SentenceSemanticType): Color {
        return getSemanticBadgeColor(semanticType).copy(alpha = 0.35f)
    }

    /**
     * Mastery Rank Title derived from score ranges (0-100%).
     */
    fun resolveMasteryRankTitle(score: Int): Pair<String, String> {
        return when {
            score >= 90 -> Pair("🏆", "Sentence Master")
            score >= 75 -> Pair("⭐", "Sentence Mastery")
            score >= 60 -> Pair("⚡", "Strong Builder")
            score >= 40 -> Pair("🧩", "Building Confidence")
            else -> Pair("🌱", "Getting Started")
        }
    }

    /**
     * Mastery Rank Color.
     */
    fun resolveMasteryRankColor(score: Int): Color {
        return when {
            score >= 90 -> Color(0xFF8B5CF6) // Purple
            score >= 75 -> Color(0xFF10B981) // Emerald
            score >= 60 -> Color(0xFF0EA5E9) // Sky Blue
            score >= 40 -> Color(0xFFF59E0B) // Amber
            else -> Color(0xFF6B7280) // Gray
        }
    }

    val transformationColor: Color get() = Color(0xFF6366F1) // Indigo
    val transformationContainerColor: Color get() = Color(0xFFEEF2FF)
}


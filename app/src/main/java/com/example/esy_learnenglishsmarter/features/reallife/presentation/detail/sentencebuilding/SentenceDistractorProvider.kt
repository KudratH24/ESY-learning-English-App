package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent

/**
 * Smart Contextual Distractor Provider for Sentence Building exercises.
 * Generates believable, grammatically plausible distractors derived from
 * explicit exercise metadata, scenario vocabulary, expressions, and category-relevant language.
 * Completely topic-agnostic and data-driven.
 */
object SentenceDistractorProvider {

    fun generateDistractors(
        exerciseId: String,
        targetSentence: String,
        content: RealLifeScenarioContent?,
        scenarioCategory: String = "",
        explicitDistractors: List<String> = emptyList(),
        difficulty: SentenceDifficulty = SentenceDifficulty.MEDIUM,
        distractorModifier: Int = 0,
        countOverride: Int? = null
    ): List<String> {
        val targetTokens = normalizeTokenList(targetSentence)
        val targetSet = targetTokens.map { it.lowercase() }.toSet()

        val finalCount = countOverride ?: (difficulty.defaultDistractorCount + distractorModifier).coerceIn(1, 6)
        val candidates = mutableListOf<String>()

        // 1. Explicit distractors defined in exercise content take highest priority
        explicitDistractors.forEach { dist ->
            val clean = dist.trim().trimEnd('.', '?', '!', ',')
            if (clean.isNotBlank() && !targetSet.contains(clean.lowercase())) {
                candidates.add(clean)
            }
        }

        // 2. Extract candidate words from scenario vocabulary
        content?.essentialVocabulary?.forEach { vocab ->
            val word = vocab.word.trim().trimEnd('.', '?', '!', ',')
            if (word.isNotBlank() && word.length > 1 && !targetSet.contains(word.lowercase())) {
                candidates.add(word)
            }
        }

        // 3. Extract words from useful expressions
        content?.usefulExpressions?.forEach { expr ->
            val exprWords = expr.expression.split(" ", "-", "/")
            exprWords.forEach { w ->
                val clean = w.trim().trimEnd('.', '?', '!', ',')
                if (clean.length > 2 && !targetSet.contains(clean.lowercase())) {
                    candidates.add(clean)
                }
            }
        }

        // 4. Extract words from pattern examples
        content?.sentencePatterns?.forEach { pattern ->
            pattern.examples.forEach { example ->
                val exWords = example.textEn.split(" ")
                exWords.forEach { w ->
                    val clean = w.trim().trimEnd('.', '?', '!', ',')
                    if (clean.length > 2 && !targetSet.contains(clean.lowercase())) {
                        candidates.add(clean)
                    }
                }
            }
        }

        // 5. Category-based fallback plausible distractors
        val categoryPool = getCategoryDistractorPool(scenarioCategory)
        candidates.addAll(categoryPool.filter { !targetSet.contains(it.lowercase()) })

        // 6. Universal structural distractors (plausible function words)
        val universalPool = listOf("would", "could", "can", "please", "we", "I", "the", "a", "with", "for", "here", "to", "have", "some")
        candidates.addAll(universalPool.filter { !targetSet.contains(it.lowercase()) })

        // Deduplicate while preserving consistent order per exercise ID
        val distinctCandidates = candidates.distinctBy { it.lowercase() }
        val seed = exerciseId.hashCode().toLong()
        val random = java.util.Random(seed)

        val shuffled = distinctCandidates.shuffled(random)
        return shuffled.take(finalCount)
    }

    private fun normalizeTokenList(sentence: String): List<String> {
        return sentence
            .replace(",", "")
            .replace(".", "")
            .replace("?", "")
            .replace("!", "")
            .split("\\s+".toRegex())
            .map { it.trim() }
            .filter { it.isNotBlank() }
    }

    private fun getCategoryDistractorPool(category: String): List<String> {
        val cat = category.lowercase()
        return when {
            cat.contains("dining") || cat.contains("food") || cat.contains("restaurant") ->
                listOf("menu", "table", "bill", "order", "water", "reservation", "check", "seat", "salad", "extra", "spoon", "fork", "dessert")

            cat.contains("travel") || cat.contains("flight") || cat.contains("airport") ->
                listOf("ticket", "gate", "passport", "flight", "terminal", "seat", "bag", "boarding", "luggage", "aisle", "customs", "visa")

            cat.contains("hotel") || cat.contains("stay") || cat.contains("hospitality") ->
                listOf("room", "key", "reservation", "breakfast", "check-in", "checkout", "wifi", "night", "desk", "towel", "floor", "service")

            cat.contains("shop") || cat.contains("store") || cat.contains("retail") ->
                listOf("discount", "size", "cash", "card", "price", "receipt", "bag", "color", "return", "fitting", "medium", "large")

            cat.contains("health") || cat.contains("doctor") || cat.contains("medical") ->
                listOf("appointment", "doctor", "medicine", "prescription", "fever", "pain", "test", "nurse", "dose", "tablet", "allergy")

            cat.contains("bank") || cat.contains("finance") ->
                listOf("account", "card", "deposit", "transfer", "balance", "fee", "cash", "statement", "check", "branch", "atm", "pin")

            cat.contains("transit") || cat.contains("train") || cat.contains("station") || cat.contains("transport") ->
                listOf("platform", "ticket", "train", "stop", "station", "schedule", "track", "fare", "bus", "route", "transfer", "express")

            cat.contains("post") || cat.contains("mail") ->
                listOf("stamp", "package", "envelope", "tracking", "postage", "express", "letter", "box", "address", "airmail")

            cat.contains("work") || cat.contains("office") || cat.contains("business") ->
                listOf("meeting", "deadline", "project", "agenda", "presentation", "report", "client", "schedule", "update", "feedback")

            cat.contains("immigration") || cat.contains("customs") || cat.contains("border") ->
                listOf("purpose", "duration", "declaration", "officer", "passport", "visa", "goods", "return", "entry", "stamp")

            else ->
                listOf("here", "now", "please", "help", "information", "time", "service", "today", "want", "like", "need", "could")
        }
    }
}

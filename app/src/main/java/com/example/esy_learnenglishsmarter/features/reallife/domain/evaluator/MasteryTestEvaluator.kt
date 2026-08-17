package com.example.esy_learnenglishsmarter.features.reallife.domain.evaluator

import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.max

@Singleton
class MasteryTestEvaluator @Inject constructor() {

    fun evaluateOpenEndedResponse(
        userInput: String,
        expectedAnswer: String,
        acceptedVariants: List<String>,
        requiredKeywords: List<String> = emptyList()
    ): Boolean {
        val normInput = normalizeText(userInput)
        if (normInput.isBlank()) return false

        val normExpected = normalizeText(expectedAnswer)
        val normVariants = acceptedVariants.map { normalizeText(it) }

        // Check 1: Exact match with normalized expected answer or any accepted variant
        if (normInput == normExpected) return true
        if (normVariants.contains(normInput)) return true

        // Check 2: All required keywords present + high similarity
        if (requiredKeywords.isNotEmpty()) {
            val missingKeyword = requiredKeywords.any { kw ->
                !normInput.contains(normalizeText(kw))
            }
            if (missingKeyword) return false
        }

        // Check 3: Substring / Phrase inclusion or high Levenshtein similarity (> 80%)
        val targetList = listOf(normExpected) + normVariants
        for (target in targetList) {
            if (target.isNotBlank()) {
                if (normInput.contains(target) || target.contains(normInput)) return true
                val similarity = calculateSimilarity(normInput, target)
                if (similarity >= 0.80) return true
            }
        }

        return false
    }

    fun normalizeText(text: String): String {
        return text.lowercase()
            .replace(Regex("[''ʻʼ]"), "'")
            .replace("i'd", "i would")
            .replace("i'll", "i will")
            .replace("i'm", "i am")
            .replace("we'd", "we would")
            .replace("we'll", "we will")
            .replace("we're", "we are")
            .replace("could've", "could have")
            .replace("would've", "would have")
            .replace("don't", "do not")
            .replace("doesn't", "does not")
            .replace("can't", "cannot")
            .replace(Regex("[^a-z0-9\\s]"), "")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    private fun calculateSimilarity(s1: String, s2: String): Double {
        val distance = levenshteinDistance(s1, s2)
        val maxLen = max(s1.length, s2.length)
        if (maxLen == 0) return 1.0
        return 1.0 - (distance.toDouble() / maxLen.toDouble())
    }

    private fun levenshteinDistance(s1: String, s2: String): Int {
        val dp = Array(s1.length + 1) { IntArray(s2.length + 1) }
        for (i in 0..s1.length) dp[i][0] = i
        for (j in 0..s2.length) dp[0][j] = j

        for (i in 1..s1.length) {
            for (j in 1..s2.length) {
                val cost = if (s1[i - 1] == s2[j - 1]) 0 else 1
                dp[i][j] = minOf(
                    dp[i - 1][j] + 1,
                    dp[i][j - 1] + 1,
                    dp[i - 1][j - 1] + cost
                )
            }
        }
        return dp[s1.length][s2.length]
    }
}

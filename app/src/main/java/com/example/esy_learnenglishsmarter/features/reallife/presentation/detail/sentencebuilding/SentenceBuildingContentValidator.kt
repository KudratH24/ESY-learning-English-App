package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SentenceBuildingExercise

/**
 * Diagnostic result of scenario content validation.
 */
data class ScenarioValidationResult(
    val scenarioId: String,
    val totalExercises: Int,
    val isValid: Boolean,
    val errors: List<String> = emptyList(),
    val warnings: List<String> = emptyList()
)

/**
 * Automated Quality & Schema Validator for Sentence Building Exercises.
 * Enforces minimum 20 exercises per scenario, uniqueness, token integrity,
 * linguistic reconstructibility, distractor plausibility, and duplicate detection.
 */
object SentenceBuildingContentValidator {

    const val MINIMUM_REQUIRED_EXERCISES = 20

    fun validateScenario(scenario: RealLifeScenarioDomain): ScenarioValidationResult {
        return validateExercises(
            scenarioId = scenario.id,
            exercises = scenario.content.sentenceBuildingExercises
        )
    }

    fun validateContent(content: RealLifeScenarioContent, scenarioId: String = "unknown"): ScenarioValidationResult {
        return validateExercises(
            scenarioId = scenarioId,
            exercises = content.sentenceBuildingExercises
        )
    }

    fun validateExercises(
        scenarioId: String,
        exercises: List<SentenceBuildingExercise>
    ): ScenarioValidationResult {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()

        // Rule 1: Minimum exercise count enforcement (>= 20)
        if (exercises.size < MINIMUM_REQUIRED_EXERCISES) {
            errors.add(
                "Scenario '$scenarioId' contains only ${exercises.size} sentence-building exercises. Minimum required is $MINIMUM_REQUIRED_EXERCISES."
            )
        }

        // Rule 2: Exercise ID uniqueness and validity
        val seenIds = mutableSetOf<String>()
        val seenTargetSentences = mutableSetOf<String>()

        exercises.forEachIndexed { index, exercise ->
            val exNum = index + 1

            if (exercise.id.isBlank()) {
                errors.add("Exercise #$exNum in '$scenarioId' has a blank ID.")
            } else if (!seenIds.add(exercise.id)) {
                errors.add("Duplicate exercise ID '${exercise.id}' found in scenario '$scenarioId' at exercise #$exNum.")
            }

            // Rule 3: Non-empty prompt & target sentence
            if (exercise.prompt.isBlank()) {
                errors.add("Exercise '${exercise.id}' has a blank prompt.")
            }

            if (exercise.correctSentence.isBlank()) {
                errors.add("Exercise '${exercise.id}' has a blank correctSentence.")
            }

            // Rule 4: Native prompt existence
            if (exercise.nativeHint.isEmpty() && exercise.prompt.isBlank()) {
                errors.add("Exercise '${exercise.id}' has neither a nativeHint nor a valid prompt.")
            }

            // Rule 5: Token reconstructibility
            val targetTokens = SentenceValidator.tokenizeAndNormalize(exercise.correctSentence)
            if (targetTokens.isEmpty()) {
                errors.add("Exercise '${exercise.id}' has an empty normalized target sentence.")
            } else {
                val providedTokens = if (exercise.scrambledChunks.isNotEmpty()) {
                    exercise.scrambledChunks.flatMap { SentenceValidator.tokenizeAndNormalize(it) }
                } else {
                    targetTokens
                }

                val targetFreq = targetTokens.groupingBy { it }.eachCount()
                val providedFreq = providedTokens.groupingBy { it }.eachCount()

                targetFreq.forEach { (token, count) ->
                    val providedCount = providedFreq[token] ?: 0
                    if (providedCount < count) {
                        errors.add(
                            "Exercise '${exercise.id}' cannot construct target sentence. Missing token '$token' (expected $count, provided $providedCount)."
                        )
                    }
                }
            }

            // Rule 6: Distractor validation
            exercise.contextualDistractors.forEach { distractor ->
                if (distractor.isBlank()) {
                    warnings.add("Exercise '${exercise.id}' contains a blank distractor string.")
                }
                val normDist = distractor.trim().lowercase()
                if (targetTokens.contains(normDist)) {
                    warnings.add(
                        "Exercise '${exercise.id}' distractor '$distractor' collides with target sentence token."
                    )
                }
            }

            // Rule 7: Duplicate / Near-duplicate sentence detection
            val normalizedTarget = exercise.correctSentence.trim().lowercase().replace("[^a-z0-9 ]".toRegex(), "")
            if (normalizedTarget.isNotBlank()) {
                if (!seenTargetSentences.add(normalizedTarget)) {
                    errors.add(
                        "Exercise '${exercise.id}' has a duplicate target sentence: \"${exercise.correctSentence}\"."
                    )
                }
            }

            // Rule 8: Transformation consistency
            if (exercise.isTransformation) {
                if (exercise.transformationPrompt.isNullOrBlank() && exercise.prompt.isBlank()) {
                    errors.add("Transformation exercise '${exercise.id}' lacks a transformation prompt.")
                }
            }
        }

        return ScenarioValidationResult(
            scenarioId = scenarioId,
            totalExercises = exercises.size,
            isValid = errors.isEmpty(),
            errors = errors,
            warnings = warnings
        )
    }
}

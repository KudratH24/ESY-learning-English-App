package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation

import com.example.esy_learnenglishsmarter.features.reallife.data.datasource.ConversationDataProvider
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioDialogue

/**
 * Result of validating scenario dialogues.
 */
data class ConversationValidationResult(
    val isValid: Boolean,
    val totalDialogues: Int,
    val errors: List<String>,
    val warnings: List<String>
)

/**
 * Content integrity validator for Section 07 Conversation Studio (Phase 2).
 */
object ConversationContentValidator {

    /**
     * Validates a list of dialogues for a single scenario.
     */
    fun validateDialogues(
        dialogues: List<ScenarioDialogue>,
        scenarioId: String,
        minimumDialoguesRequired: Int = 20
    ): ConversationValidationResult {
        val errors = mutableListOf<String>()
        val warnings = mutableListOf<String>()

        if (dialogues.size < minimumDialoguesRequired) {
            errors.add("Scenario $scenarioId has ${dialogues.size} dialogues, minimum required is $minimumDialoguesRequired.")
        }

        val dialogueIds = mutableSetOf<String>()
        val turnIds = mutableSetOf<String>()

        dialogues.forEachIndexed { dIndex, dialogue ->
            if (dialogue.id.isBlank()) {
                errors.add("Dialogue at index $dIndex has blank ID.")
            } else if (!dialogueIds.add(dialogue.id)) {
                errors.add("Duplicate dialogue ID '${dialogue.id}' found at index $dIndex.")
            }

            if (dialogue.titleEn.isBlank()) {
                errors.add("Dialogue '${dialogue.id}' has blank titleEn.")
            }

            if (dialogue.turns.isEmpty()) {
                errors.add("Dialogue '${dialogue.id}' has no conversational turns.")
            } else if (dialogue.turns.size < 2) {
                errors.add("Dialogue '${dialogue.id}' has fewer than 2 turns (${dialogue.turns.size}).")
            } else if (dialogue.turns.size > 8) {
                warnings.add("Dialogue '${dialogue.id}' has ${dialogue.turns.size} turns (recommended is 3-6 turns).")
            }

            dialogue.turns.forEachIndexed { tIndex, turn ->
                if (turn.id.isBlank()) {
                    errors.add("Turn at index $tIndex in dialogue '${dialogue.id}' has blank ID.")
                } else if (!turnIds.add(turn.id)) {
                    errors.add("Duplicate turn ID '${turn.id}' found in dialogue '${dialogue.id}'.")
                }

                if (turn.messageEn.isBlank()) {
                    errors.add("Turn '${turn.id}' has blank messageEn.")
                }

                if (turn.isLearnerTurn) {
                    if (turn.responseOptions.isEmpty()) {
                        errors.add("Learner turn '${turn.id}' has no response options.")
                    } else {
                        if (turn.responseOptions.size < 2) {
                            warnings.add("Learner turn '${turn.id}' has only ${turn.responseOptions.size} response options.")
                        }

                        val bestOptions = turn.responseOptions.filter { it.isBestResponse }
                        if (bestOptions.isEmpty()) {
                            errors.add("Learner turn '${turn.id}' has no option marked as isBestResponse.")
                        }

                        val optionTexts = mutableSetOf<String>()
                        turn.responseOptions.forEach { opt ->
                            if (opt.textEn.isBlank()) {
                                errors.add("Option '${opt.id}' in turn '${turn.id}' has blank text.")
                            }
                            if (!optionTexts.add(opt.textEn.lowercase().trim())) {
                                errors.add("Duplicate option text '${opt.textEn}' in turn '${turn.id}'.")
                            }

                            // Verify target answer is not accidentally leaked verbatim in learner prompt
                            if (turn.messageEn.isNotBlank() && turn.messageEn.contains(opt.textEn, ignoreCase = true) && opt.isBestResponse && opt.textEn.length > 25) {
                                warnings.add("Target response '${opt.textEn}' might be exposed in learner prompt for turn '${turn.id}'.")
                            }
                        }
                    }
                }
            }
        }

        return ConversationValidationResult(
            isValid = errors.isEmpty(),
            totalDialogues = dialogues.size,
            errors = errors,
            warnings = warnings
        )
    }

    /**
     * Validates all 11 scenarios across the entire content repository.
     */
    fun validateAllScenarios(minimumPerScenario: Int = 20): ConversationValidationResult {
        val scenarioIds = ConversationDataProvider.getAllScenarioIds()
        val allErrors = mutableListOf<String>()
        val allWarnings = mutableListOf<String>()
        var totalDialoguesCount = 0

        scenarioIds.forEach { scenarioId ->
            val dialogues = ConversationDataProvider.getDialoguesForScenario(scenarioId)
            totalDialoguesCount += dialogues.size
            val res = validateDialogues(dialogues, scenarioId, minimumPerScenario)
            allErrors.addAll(res.errors)
            allWarnings.addAll(res.warnings)
        }

        return ConversationValidationResult(
            isValid = allErrors.isEmpty(),
            totalDialogues = totalDialoguesCount,
            errors = allErrors,
            warnings = allWarnings
        )
    }
}

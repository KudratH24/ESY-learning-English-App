package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationAdaptiveMetrics
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationAdaptiveModifier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationMasteryRank
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueEvaluationType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTone
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ResponseQualityTier

/**
 * State of evaluation in the Conversation Studio.
 */
enum class ConversationValidationState {
    IDLE,
    SELECTING,
    EVALUATING,
    FEEDBACK,
    READY_TO_CONTINUE,
    COMPLETED
}

/**
 * Immutable state model for Section 07 Conversation Studio (Phase 2 Adaptive Engine).
 */
data class ConversationState(
    val activeDialogueIndex: Int = 0,
    val activeTurnIndex: Int = 0,
    val selectedOptionId: String? = null,
    val selectedOption: DialogueResponseOptionUiModel? = null,
    val validationState: ConversationValidationState = ConversationValidationState.IDLE,
    val completedTurnIds: Set<String> = emptySet(),
    val completedDialogues: Set<String> = emptySet(),
    val totalAttempts: Int = 0,
    val firstAttemptSuccesses: Int = 0,
    val naturalResponsesCount: Int = 0,
    val veryPoliteResponsesCount: Int = 0,
    val goodResponsesCount: Int = 0,
    val acceptableResponsesCount: Int = 0,
    val needsImprovementCount: Int = 0,
    val tooDirectResponsesCount: Int = 0,
    val wrongIntentResponsesCount: Int = 0,
    val currentHintLevel: Int = 0,
    val hintsUsedCount: Int = 0,
    val maxHintLevelReached: Int = 0,
    val consecutiveSuccessStreak: Int = 0,
    val consecutiveWeakStreak: Int = 0,
    val adaptiveModifier: ConversationAdaptiveModifier = ConversationAdaptiveModifier.STANDARD,
    val turnAttempts: Map<String, Int> = emptyMap(),
    val isCompleted: Boolean = false
) {
    val isOptionSelected: Boolean get() = selectedOptionId != null
    val isFeedbackVisible: Boolean get() = validationState == ConversationValidationState.FEEDBACK || validationState == ConversationValidationState.READY_TO_CONTINUE
    val isTurnCompleted: Boolean get() = validationState == ConversationValidationState.READY_TO_CONTINUE

    val masteryScore: Int get() = calculateDeterministicMasteryScore()
    val masteryRank: ConversationMasteryRank get() = ConversationMasteryRank.fromScore(masteryScore)

    /**
     * Updates selection of a response option.
     */
    fun selectOption(option: DialogueResponseOptionUiModel): ConversationState {
        return copy(
            selectedOptionId = option.id,
            selectedOption = option,
            validationState = ConversationValidationState.SELECTING
        )
    }

    /**
     * Request next progressive hint level (1 to 4).
     */
    fun requestNextHint(): ConversationState {
        val nextLevel = (currentHintLevel + 1).coerceAtMost(4)
        val newMax = maxOf(maxHintLevelReached, nextLevel)
        return copy(
            currentHintLevel = nextLevel,
            hintsUsedCount = hintsUsedCount + 1,
            maxHintLevelReached = newMax
        )
    }

    /**
     * Resets hint level for a new turn.
     */
    fun resetHints(): ConversationState {
        return copy(currentHintLevel = 0)
    }

    /**
     * Checks and evaluates the selected response option (UI Model overload).
     */
    fun evaluateSelection(turnId: String, option: DialogueResponseOptionUiModel): ConversationState {
        val currentTurnAttempts = turnAttempts.getOrDefault(turnId, 0) + 1
        val updatedTurnAttempts = turnAttempts + (turnId to currentTurnAttempts)

        val isFirstTry = currentTurnAttempts == 1
        val isSuccess = option.isCorrect || option.isBestResponse

        val newFirstAttempt = if (isFirstTry && isSuccess) firstAttemptSuccesses + 1 else firstAttemptSuccesses
        val newNatural = if (option.evaluationType == DialogueEvaluationType.BEST_NATURAL) naturalResponsesCount + 1 else naturalResponsesCount
        val newVeryPolite = if (option.tone == DialogueTone.VERY_POLITE) veryPoliteResponsesCount + 1 else veryPoliteResponsesCount
        val newGood = if (option.qualityTier == ResponseQualityTier.GOOD) goodResponsesCount + 1 else goodResponsesCount
        val newAcceptable = if (option.qualityTier == ResponseQualityTier.ACCEPTABLE) acceptableResponsesCount + 1 else acceptableResponsesCount
        val newNeedsImprovement = if (option.qualityTier == ResponseQualityTier.NEEDS_IMPROVEMENT) needsImprovementCount + 1 else needsImprovementCount
        val newTooDirect = if (option.evaluationType == DialogueEvaluationType.TOO_DIRECT) tooDirectResponsesCount + 1 else tooDirectResponsesCount
        val newWrongIntent = if (option.evaluationType == DialogueEvaluationType.WRONG_INTENT) wrongIntentResponsesCount + 1 else wrongIntentResponsesCount

        // Adaptive streak updates
        val newStreak = if (isSuccess && isFirstTry) consecutiveSuccessStreak + 1 else 0
        val newWeakStreak = if (!isSuccess) consecutiveWeakStreak + 1 else 0

        val newModifier = when {
            newStreak >= 3 -> ConversationAdaptiveModifier.CHALLENGE_BOOST
            newWeakStreak >= 2 -> ConversationAdaptiveModifier.SUPPORT_CONFIDENCE
            else -> ConversationAdaptiveModifier.STANDARD
        }

        val newCompletedTurnIds = if (isSuccess) completedTurnIds + turnId else completedTurnIds
        val newValidationState = if (isSuccess) ConversationValidationState.READY_TO_CONTINUE else ConversationValidationState.FEEDBACK

        return copy(
            selectedOptionId = option.id,
            selectedOption = option,
            validationState = newValidationState,
            completedTurnIds = newCompletedTurnIds,
            totalAttempts = totalAttempts + 1,
            firstAttemptSuccesses = newFirstAttempt,
            naturalResponsesCount = newNatural,
            veryPoliteResponsesCount = newVeryPolite,
            goodResponsesCount = newGood,
            acceptableResponsesCount = newAcceptable,
            needsImprovementCount = newNeedsImprovement,
            tooDirectResponsesCount = newTooDirect,
            wrongIntentResponsesCount = newWrongIntent,
            consecutiveSuccessStreak = newStreak,
            consecutiveWeakStreak = newWeakStreak,
            adaptiveModifier = newModifier,
            turnAttempts = updatedTurnAttempts
        )
    }

    /**
     * Domain model overload for evaluation.
     */
    fun evaluateSelection(turnId: String, option: com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueResponseOption): ConversationState {
        val currentTurnAttempts = turnAttempts.getOrDefault(turnId, 0) + 1
        val updatedTurnAttempts = turnAttempts + (turnId to currentTurnAttempts)

        val isFirstTry = currentTurnAttempts == 1
        val isSuccess = option.isCorrect || option.isBestResponse

        val newFirstAttempt = if (isFirstTry && isSuccess) firstAttemptSuccesses + 1 else firstAttemptSuccesses
        val newNatural = if (option.evaluationType == DialogueEvaluationType.BEST_NATURAL) naturalResponsesCount + 1 else naturalResponsesCount
        val newVeryPolite = if (option.tone == DialogueTone.VERY_POLITE) veryPoliteResponsesCount + 1 else veryPoliteResponsesCount
        val newGood = if (option.qualityTier == ResponseQualityTier.GOOD) goodResponsesCount + 1 else goodResponsesCount
        val newAcceptable = if (option.qualityTier == ResponseQualityTier.ACCEPTABLE) acceptableResponsesCount + 1 else acceptableResponsesCount
        val newNeedsImprovement = if (option.qualityTier == ResponseQualityTier.NEEDS_IMPROVEMENT) needsImprovementCount + 1 else needsImprovementCount
        val newTooDirect = if (option.evaluationType == DialogueEvaluationType.TOO_DIRECT) tooDirectResponsesCount + 1 else tooDirectResponsesCount
        val newWrongIntent = if (option.evaluationType == DialogueEvaluationType.WRONG_INTENT) wrongIntentResponsesCount + 1 else wrongIntentResponsesCount

        // Adaptive streak updates
        val newStreak = if (isSuccess && isFirstTry) consecutiveSuccessStreak + 1 else 0
        val newWeakStreak = if (!isSuccess) consecutiveWeakStreak + 1 else 0

        val newModifier = when {
            newStreak >= 3 -> ConversationAdaptiveModifier.CHALLENGE_BOOST
            newWeakStreak >= 2 -> ConversationAdaptiveModifier.SUPPORT_CONFIDENCE
            else -> ConversationAdaptiveModifier.STANDARD
        }

        val newCompletedTurnIds = if (isSuccess) completedTurnIds + turnId else completedTurnIds
        val newValidationState = if (isSuccess) ConversationValidationState.READY_TO_CONTINUE else ConversationValidationState.FEEDBACK

        return copy(
            selectedOptionId = option.id,
            validationState = newValidationState,
            completedTurnIds = newCompletedTurnIds,
            totalAttempts = totalAttempts + 1,
            firstAttemptSuccesses = newFirstAttempt,
            naturalResponsesCount = newNatural,
            veryPoliteResponsesCount = newVeryPolite,
            goodResponsesCount = newGood,
            acceptableResponsesCount = newAcceptable,
            needsImprovementCount = newNeedsImprovement,
            tooDirectResponsesCount = newTooDirect,
            wrongIntentResponsesCount = newWrongIntent,
            consecutiveSuccessStreak = newStreak,
            consecutiveWeakStreak = newWeakStreak,
            adaptiveModifier = newModifier,
            turnAttempts = updatedTurnAttempts
        )
    }

    /**
     * Advances to the next turn or completes the dialogue.
     */
    fun advanceTurn(currentDialogue: ScenarioDialogueUiModel, totalDialoguesCount: Int): ConversationState {
        val totalTurns = currentDialogue.turns.size
        val nextTurnIndex = activeTurnIndex + 1

        return if (nextTurnIndex < totalTurns) {
            copy(
                activeTurnIndex = nextTurnIndex,
                selectedOptionId = null,
                selectedOption = null,
                currentHintLevel = 0,
                validationState = ConversationValidationState.IDLE
            )
        } else {
            // Dialogue completed!
            val updatedCompletedDialogues = completedDialogues + currentDialogue.dialogueId
            val isAllCompleted = updatedCompletedDialogues.size >= totalDialoguesCount

            copy(
                completedDialogues = updatedCompletedDialogues,
                currentHintLevel = 0,
                validationState = ConversationValidationState.COMPLETED,
                isCompleted = isAllCompleted
            )
        }
    }

    /**
     * Switches to a specific dialogue by index.
     */
    fun selectDialogue(index: Int): ConversationState {
        return copy(
            activeDialogueIndex = index,
            activeTurnIndex = 0,
            selectedOptionId = null,
            selectedOption = null,
            currentHintLevel = 0,
            validationState = ConversationValidationState.IDLE
        )
    }

    /**
     * Resets the current dialogue to the first turn.
     */
    fun resetCurrentDialogue(): ConversationState {
        return copy(
            activeTurnIndex = 0,
            selectedOptionId = null,
            selectedOption = null,
            currentHintLevel = 0,
            validationState = ConversationValidationState.IDLE
        )
    }

    /**
     * Deterministic calculation of conversation mastery score (0-100).
     * Formula:
     * - Natural Response Quality (30%)
     * - First-Attempt Accuracy (20%)
     * - Intent Accuracy (15%)
     * - Dialogue Completion (15%)
     * - Tone Awareness (10%)
     * - Hint Independence (10%)
     */
    fun calculateDeterministicMasteryScore(totalDialoguesTarget: Int = 20): Int {
        if (totalAttempts == 0) return 0

        val totalTurnsAttempted = turnAttempts.size.coerceAtLeast(1)

        // 1. Natural Response Quality (30%): (natural + good * 0.8) / totalAttempts
        val naturalRatio = ((naturalResponsesCount * 1.0 + goodResponsesCount * 0.8) / totalAttempts.toDouble()).coerceIn(0.0, 1.0)
        val naturalPart = naturalRatio * 30.0

        // 2. First-Attempt Accuracy (20%): firstAttemptSuccesses / totalTurnsAttempted
        val firstAttemptRatio = (firstAttemptSuccesses.toDouble() / totalTurnsAttempted.toDouble()).coerceIn(0.0, 1.0)
        val firstAttemptPart = firstAttemptRatio * 20.0

        // 3. Intent Accuracy (15%): 1.0 - (wrongIntentResponsesCount / totalAttempts)
        val intentErrorRatio = (wrongIntentResponsesCount.toDouble() / totalAttempts.toDouble()).coerceIn(0.0, 1.0)
        val intentPart = (1.0 - intentErrorRatio) * 15.0

        // 4. Dialogue Completion (15%): completedDialogues / totalDialoguesTarget
        val completionRatio = (completedDialogues.size.toDouble() / totalDialoguesTarget.toDouble().coerceAtLeast(1.0)).coerceIn(0.0, 1.0)
        val completionPart = completionRatio * 15.0

        // 5. Tone Awareness (10%): 1.0 - (tooDirectResponsesCount / totalAttempts)
        val tooDirectRatio = (tooDirectResponsesCount.toDouble() / totalAttempts.toDouble()).coerceIn(0.0, 1.0)
        val tonePart = (1.0 - tooDirectRatio) * 10.0

        // 6. Hint Independence (10%): 1.0 - (hintsUsedCount / (totalTurnsAttempted * 2))
        val hintRatio = (hintsUsedCount.toDouble() / (totalTurnsAttempted * 2.0)).coerceIn(0.0, 1.0)
        val hintIndependencePart = (1.0 - hintRatio) * 10.0

        val totalScore = naturalPart + firstAttemptPart + intentPart + completionPart + tonePart + hintIndependencePart
        return totalScore.toInt().coerceIn(0, 100)
    }

    /**
     * Converts current state to ConversationAdaptiveMetrics.
     */
    fun toAdaptiveMetrics(): ConversationAdaptiveMetrics {
        return ConversationAdaptiveMetrics(
            totalAttempts = totalAttempts,
            firstAttemptSuccesses = firstAttemptSuccesses,
            naturalResponsesCount = naturalResponsesCount,
            goodResponsesCount = goodResponsesCount,
            acceptableResponsesCount = acceptableResponsesCount,
            needsImprovementCount = needsImprovementCount,
            tooDirectResponsesCount = tooDirectResponsesCount,
            wrongIntentResponsesCount = wrongIntentResponsesCount,
            hintsUsedCount = hintsUsedCount,
            maxHintLevelReached = maxHintLevelReached,
            consecutiveSuccessStreak = consecutiveSuccessStreak,
            consecutiveWeakStreak = consecutiveWeakStreak,
            adaptiveModifier = adaptiveModifier,
            masteryScore = masteryScore,
            masteryRank = masteryRank
        )
    }
}

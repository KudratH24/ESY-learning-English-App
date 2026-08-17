package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

/**
 * Reusable Difficulty tiers for Sentence Construction exercises.
 */
enum class SentenceDifficulty {
    EASY,
    MEDIUM,
    HARD,
    CHALLENGE;

    val defaultDistractorCount: Int
        get() = when (this) {
            EASY -> 2
            MEDIUM -> 3
            HARD -> 4
            CHALLENGE -> 5
        }

    val displayName: String
        get() = when (this) {
            EASY -> "Easy"
            MEDIUM -> "Medium"
            HARD -> "Hard"
            CHALLENGE -> "Challenge"
        }

    companion object {
        fun fromString(value: String?): SentenceDifficulty {
            return when (value?.trim()?.uppercase()) {
                "EASY", "BEGINNER" -> EASY
                "HARD", "ADVANCED" -> HARD
                "CHALLENGE", "EXPERT", "MASTERY" -> CHALLENGE
                else -> MEDIUM
            }
        }
    }
}

/**
 * Lifecycle states for an interactive sentence construction exercise.
 */
enum class SentenceBuilderStatus {
    IDLE,
    BUILDING,
    CHECKING,
    CORRECT,
    INCORRECT,
    REVIEWING,
    COMPLETED
}

/**
 * State for a single active sentence construction exercise.
 */
data class SentenceExerciseState(
    val exerciseId: String,
    val selectedTokens: List<SentenceWordToken> = emptyList(),
    val undoHistory: List<List<SentenceWordToken>> = emptyList(),
    val status: SentenceBuilderStatus = SentenceBuilderStatus.IDLE,
    val validationResult: SentenceValidationResult? = null,
    val attemptCount: Int = 0,
    val isFirstAttempt: Boolean = true,
    val hintLevel: Int = 0,
    val hintsUsed: Int = 0,
    val showAnswer: Boolean = false,
    val isAudioPlaying: Boolean = false
) {
    val isAnswerSelected: Boolean get() = selectedTokens.isNotEmpty()
    val isComplete: Boolean get() = status == SentenceBuilderStatus.CORRECT
    val isIncorrect: Boolean get() = status == SentenceBuilderStatus.INCORRECT
}

/**
 * Adaptive metrics tracking learner error tendencies, mastery, and performance.
 * Completely local, deterministic, and topic-agnostic.
 */
data class SentenceAdaptiveMetrics(
    val totalAttempts: Int = 0,
    val firstAttemptSuccesses: Int = 0,
    val hintsUsedCount: Int = 0,
    val wrongOrderErrors: Int = 0,
    val missingWordErrors: Int = 0,
    val extraWordErrors: Int = 0,
    val wrongWordErrors: Int = 0,
    val consecutiveCorrect: Int = 0,
    val consecutiveErrors: Int = 0,
    val adaptiveDistractorModifier: Int = 0,
    val masteryScore: Int = 0
) {
    val firstAttemptAccuracyPercentage: Int
        get() = if (totalAttempts > 0) {
            ((firstAttemptSuccesses.toDouble() / totalAttempts.toDouble()) * 100).toInt().coerceIn(0, 100)
        } else 0

    val primaryErrorTendency: String
        get() = when {
            wrongOrderErrors >= missingWordErrors && wrongOrderErrors >= wrongWordErrors && wrongOrderErrors > 0 -> "WORD_ORDER"
            missingWordErrors >= wrongOrderErrors && missingWordErrors >= wrongWordErrors && missingWordErrors > 0 -> "MISSING_WORDS"
            wrongWordErrors > 0 -> "WORD_CHOICE"
            extraWordErrors > 0 -> "DISTRACTOR_DISCRIMINATION"
            else -> "BALANCED"
        }

    companion object {
        /**
         * Deterministic calculation of mastery score (0-100%).
         * Considers completed count, first-attempt accuracy, hint usage, and error frequency.
         */
        fun calculateMasteryScore(
            completedCount: Int,
            totalExercises: Int,
            firstAttemptSuccesses: Int,
            hintsUsedCount: Int,
            wrongOrderErrors: Int,
            missingWordErrors: Int
        ): Int {
            if (totalExercises <= 0 || completedCount <= 0) return 0

            val completionRatio = completedCount.toDouble() / totalExercises.toDouble()
            val firstAttemptRatio = if (completedCount > 0) {
                firstAttemptSuccesses.toDouble() / completedCount.toDouble()
            } else 0.0

            // Base score from completion and first-attempt accuracy (up to 85 pts)
            var score = (completionRatio * 50.0) + (firstAttemptRatio * 35.0)

            // Bonus for zero hints used (+15 pts) or slight penalty per hint
            val hintPenalty = (hintsUsedCount * 2.0).coerceAtMost(15.0)
            score += (15.0 - hintPenalty)

            // Small error penalty
            val totalErrors = wrongOrderErrors + missingWordErrors
            val errorPenalty = (totalErrors * 0.5).coerceAtMost(10.0)
            score -= errorPenalty

            return score.toInt().coerceIn(0, 100)
        }
    }
}

/**
 * Top-level state managing multi-exercise flow within Section 06.
 * Automatically adapts to any number of exercises (20, 32, 50, 100+).
 */
data class SentencePlaygroundState(
    val currentExerciseIndex: Int = 0,
    val completedExercises: Set<String> = emptySet(),
    val exerciseStates: Map<String, SentenceExerciseState> = emptyMap(),
    val adaptiveMetrics: SentenceAdaptiveMetrics = SentenceAdaptiveMetrics(),
    val isAllCompleted: Boolean = false
) {

    fun getExerciseState(exercise: SentenceBuildingExerciseUiModel): SentenceExerciseState {
        return exerciseStates[exercise.exerciseId] ?: SentenceExerciseState(exerciseId = exercise.exerciseId)
    }

    fun onSelectWord(
        exercise: SentenceBuildingExerciseUiModel,
        token: SentenceWordToken
    ): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        // If already selected, do not duplicate token instance
        if (current.selectedTokens.any { it.id == token.id }) return this

        val newSelected = current.selectedTokens + token
        val newHistory = current.undoHistory + listOf(current.selectedTokens)
        val updated = current.copy(
            selectedTokens = newSelected,
            undoHistory = newHistory,
            status = SentenceBuilderStatus.BUILDING,
            validationResult = null
        )

        return copy(exerciseStates = exerciseStates + (exercise.exerciseId to updated))
    }

    fun onRemoveWord(
        exercise: SentenceBuildingExerciseUiModel,
        token: SentenceWordToken
    ): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        val newSelected = current.selectedTokens.filterNot { it.id == token.id }
        val newHistory = current.undoHistory + listOf(current.selectedTokens)
        val newStatus = if (newSelected.isEmpty()) SentenceBuilderStatus.IDLE else SentenceBuilderStatus.BUILDING
        val updated = current.copy(
            selectedTokens = newSelected,
            undoHistory = newHistory,
            status = newStatus,
            validationResult = null
        )

        return copy(exerciseStates = exerciseStates + (exercise.exerciseId to updated))
    }

    fun onClear(exercise: SentenceBuildingExerciseUiModel): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        if (current.selectedTokens.isEmpty()) return this

        val newHistory = current.undoHistory + listOf(current.selectedTokens)
        val updated = current.copy(
            selectedTokens = emptyList(),
            undoHistory = newHistory,
            status = SentenceBuilderStatus.IDLE,
            validationResult = null
        )

        return copy(exerciseStates = exerciseStates + (exercise.exerciseId to updated))
    }

    fun onUndo(exercise: SentenceBuildingExerciseUiModel): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        if (current.undoHistory.isEmpty()) return this

        val previousTokens = current.undoHistory.last()
        val remainingHistory = current.undoHistory.dropLast(1)
        val newStatus = if (previousTokens.isEmpty()) SentenceBuilderStatus.IDLE else SentenceBuilderStatus.BUILDING

        val updated = current.copy(
            selectedTokens = previousTokens,
            undoHistory = remainingHistory,
            status = newStatus,
            validationResult = null
        )

        return copy(exerciseStates = exerciseStates + (exercise.exerciseId to updated))
    }

    fun onCheck(
        exercise: SentenceBuildingExerciseUiModel,
        langCode: String
    ): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        val words = current.selectedTokens.map { it.text }
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = exercise.targetSentence,
            langCode = langCode
        )

        val newAttempts = current.attemptCount + 1
        val wasFirstAttempt = current.attemptCount == 0
        val newStatus = if (result.isCorrect) SentenceBuilderStatus.CORRECT else SentenceBuilderStatus.INCORRECT
        val newCompleted = if (result.isCorrect) completedExercises + exercise.exerciseId else completedExercises

        val updated = current.copy(
            status = newStatus,
            validationResult = result,
            attemptCount = newAttempts,
            isFirstAttempt = false
        )

        // Update adaptive tracking metrics
        val newFirstSuccesses = if (result.isCorrect && wasFirstAttempt) {
            adaptiveMetrics.firstAttemptSuccesses + 1
        } else adaptiveMetrics.firstAttemptSuccesses

        val newConsecutiveCorrect = if (result.isCorrect) adaptiveMetrics.consecutiveCorrect + 1 else 0
        val newConsecutiveErrors = if (!result.isCorrect) adaptiveMetrics.consecutiveErrors + 1 else 0

        val newWrongOrder = if (result.errorType == ValidationErrorType.WRONG_ORDER) adaptiveMetrics.wrongOrderErrors + 1 else adaptiveMetrics.wrongOrderErrors
        val newMissingWords = if (result.errorType == ValidationErrorType.MISSING_WORDS) adaptiveMetrics.missingWordErrors + 1 else adaptiveMetrics.missingWordErrors
        val newExtraWords = if (result.errorType == ValidationErrorType.EXTRA_WORDS) adaptiveMetrics.extraWordErrors + 1 else adaptiveMetrics.extraWordErrors
        val newWrongWords = if (result.errorType == ValidationErrorType.WRONG_WORD) adaptiveMetrics.wrongWordErrors + 1 else adaptiveMetrics.wrongWordErrors

        // Adaptive distractor delta: scale up slightly if learner has 3+ consecutive correct answers, scale down if struggling
        val adaptiveModifier = when {
            newConsecutiveCorrect >= 3 -> 1
            newConsecutiveErrors >= 2 -> -1
            else -> 0
        }

        val masteryScore = SentenceAdaptiveMetrics.calculateMasteryScore(
            completedCount = newCompleted.size,
            totalExercises = exercise.totalExercises,
            firstAttemptSuccesses = newFirstSuccesses,
            hintsUsedCount = adaptiveMetrics.hintsUsedCount,
            wrongOrderErrors = newWrongOrder,
            missingWordErrors = newMissingWords
        )

        val updatedMetrics = adaptiveMetrics.copy(
            totalAttempts = adaptiveMetrics.totalAttempts + 1,
            firstAttemptSuccesses = newFirstSuccesses,
            wrongOrderErrors = newWrongOrder,
            missingWordErrors = newMissingWords,
            extraWordErrors = newExtraWords,
            wrongWordErrors = newWrongWords,
            consecutiveCorrect = newConsecutiveCorrect,
            consecutiveErrors = newConsecutiveErrors,
            adaptiveDistractorModifier = adaptiveModifier,
            masteryScore = masteryScore
        )

        val allDone = exercise.totalExercises > 0 && newCompleted.size >= exercise.totalExercises
        return copy(
            exerciseStates = exerciseStates + (exercise.exerciseId to updated),
            completedExercises = newCompleted,
            adaptiveMetrics = updatedMetrics,
            isAllCompleted = allDone
        )
    }

    fun onShowHint(exercise: SentenceBuildingExerciseUiModel): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        val nextLevel = (current.hintLevel + 1).coerceAtMost(4)
        val updated = current.copy(
            hintLevel = nextLevel,
            hintsUsed = current.hintsUsed + 1
        )
        val updatedMetrics = adaptiveMetrics.copy(
            hintsUsedCount = adaptiveMetrics.hintsUsedCount + 1
        )
        return copy(
            exerciseStates = exerciseStates + (exercise.exerciseId to updated),
            adaptiveMetrics = updatedMetrics
        )
    }

    fun onShowAnswer(exercise: SentenceBuildingExerciseUiModel): SentencePlaygroundState {
        val current = getExerciseState(exercise)
        val updated = current.copy(showAnswer = true)
        return copy(exerciseStates = exerciseStates + (exercise.exerciseId to updated))
    }

    fun onSetAudioPlaying(
        exerciseId: String,
        isPlaying: Boolean
    ): SentencePlaygroundState {
        val current = exerciseStates[exerciseId] ?: SentenceExerciseState(exerciseId = exerciseId)
        val updated = current.copy(isAudioPlaying = isPlaying)
        return copy(exerciseStates = exerciseStates + (exerciseId to updated))
    }

    fun onNextExercise(totalExercises: Int): SentencePlaygroundState {
        if (currentExerciseIndex < totalExercises - 1) {
            return copy(currentExerciseIndex = currentExerciseIndex + 1)
        }
        return this
    }

    fun onPreviousExercise(): SentencePlaygroundState {
        if (currentExerciseIndex > 0) {
            return copy(currentExerciseIndex = currentExerciseIndex - 1)
        }
        return this
    }

    fun onSelectExercise(index: Int, totalExercises: Int): SentencePlaygroundState {
        if (index in 0 until totalExercises) {
            return copy(currentExerciseIndex = index)
        }
        return this
    }

    fun onReset(exercise: SentenceBuildingExerciseUiModel): SentencePlaygroundState {
        val resetState = SentenceExerciseState(exerciseId = exercise.exerciseId)
        return copy(exerciseStates = exerciseStates + (exercise.exerciseId to resetState))
    }
}

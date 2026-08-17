package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SentenceBuildingExercise

/**
 * Immutable presentation model for a word token in the sentence builder.
 */
data class SentenceWordToken(
    val id: String,
    val text: String,
    val normalizedText: String,
    val originalPosition: Int,
    val isRequired: Boolean,
    val semanticType: SentenceSemanticType,
    val emoji: String? = null,
    val explanation: String? = null,
    val audioUrl: String? = null
)

/**
 * Presentation model for an individual sentence building exercise in Phase 2.
 */
data class SentenceBuildingExerciseUiModel(
    val exerciseId: String,
    val scenarioId: String,
    val promptEn: String,
    val nativePrompt: String,
    val nativePromptSecondary: String? = null,
    val targetSentence: String,
    val hiddenTargetSentence: String,
    val wordTokens: List<SentenceWordToken>,
    val distractorTokens: List<SentenceWordToken>,
    val wordBank: List<SentenceWordToken>,
    val difficulty: SentenceDifficulty = SentenceDifficulty.MEDIUM,
    val difficultyLabel: String = "Medium",
    val semanticContext: String? = null,
    val patternFormula: String? = null,
    val patternExplanationEn: String? = null,
    val patternExplanationNative: String? = null,
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val isTransformation: Boolean = false,
    val transformationPrompt: String? = null,
    val transformationTarget: String? = null,
    val hintLevels: List<String> = emptyList(),
    val contextLabel: String = "",
    val semanticHint: String? = null,
    val explanationEn: String? = null,
    val explanationNative: String? = null,
    val audioUrl: String? = null,
    val exampleEn: String? = null,
    val exerciseIndex: Int = 0,
    val totalExercises: Int = 1
) {
    val hasPatternBridge: Boolean get() = !patternFormula.isNullOrBlank()
    val hasNativePrompt: Boolean get() = nativePrompt.isNotBlank()
    val hasExplanation: Boolean get() = !explanationEn.isNullOrBlank() || !explanationNative.isNullOrBlank()
    val hasVocabularyBridge: Boolean get() = vocabularyReferences.isNotEmpty()
    val hasExpressionBridge: Boolean get() = expressionReferences.isNotEmpty()
    val hasTransformationChallenge: Boolean get() = isTransformation || !transformationPrompt.isNullOrBlank()
}

/**
 * Top-level immutable presentation model for Section 06 Sentence Building.
 * Dynamically supports 20, 30, 50, 100+ exercises per scenario.
 */
data class RealLifeSentenceBuildingUiModel(
    val scenarioId: String,
    val heroTitleEn: String,
    val heroTitleNative: String,
    val heroSubtitleEn: String,
    val heroSubtitleNative: String,
    val scenarioCategory: String,
    val scenarioLocation: String,
    val contextualIcon: String,
    val exercises: List<SentenceBuildingExerciseUiModel>,
    val totalCount: Int,
    val visualConfig: SentenceBuildingVisualConfig = SentenceBuildingVisualConfig,
    val nativeLanguageCode: String = "bn"
) {
    val hasExercises: Boolean get() = exercises.isNotEmpty()

    companion object {

        fun from(
            scenario: RealLifeScenarioDomain,
            langCode: String = "bn"
        ): RealLifeSentenceBuildingUiModel {
            val content = scenario.content
            val (heroTitleEn, heroTitleNative) = SentenceBuildingLocalizationResolver.resolveHeroTitle(langCode)
            val (heroSubEn, heroSubNative) = SentenceBuildingLocalizationResolver.resolveHeroSubtitle(scenario, langCode)
            val contextualIcon = SentenceBuildingVisualConfig.resolveScenarioIcon(scenario.id, scenario.category)

            val rawExercises = content.sentenceBuildingExercises
            val matchingPatterns = content.sentencePatterns

            val exerciseUiModels = if (rawExercises.isNotEmpty()) {
                rawExercises.mapIndexed { index, exercise ->
                    // Resolve pattern matching either by patternReference ID or index mapping
                    val matchedPattern = if (!exercise.patternReference.isNullOrBlank()) {
                        matchingPatterns.find { it.patternFormula.contains(exercise.patternReference, ignoreCase = true) }
                            ?: matchingPatterns.getOrNull(index % matchingPatterns.size.coerceAtLeast(1))
                    } else {
                        matchingPatterns.getOrNull(index % matchingPatterns.size.coerceAtLeast(1))
                    }

                    buildExerciseUiModel(
                        exercise = exercise,
                        scenario = scenario,
                        matchingPattern = matchedPattern,
                        exerciseIndex = index,
                        totalExercises = rawExercises.size,
                        langCode = langCode
                    )
                }
            } else {
                // Graceful fallback: synthesize an exercise from scenario patterns or communication goals
                listOf(synthesizeFallbackExercise(scenario, langCode))
            }

            return RealLifeSentenceBuildingUiModel(
                scenarioId = scenario.id,
                heroTitleEn = heroTitleEn,
                heroTitleNative = heroTitleNative,
                heroSubtitleEn = heroSubEn,
                heroSubtitleNative = heroSubNative,
                scenarioCategory = scenario.category,
                scenarioLocation = scenario.content.situationIntro.location,
                contextualIcon = contextualIcon,
                exercises = exerciseUiModels,
                totalCount = exerciseUiModels.size,
                visualConfig = SentenceBuildingVisualConfig,
                nativeLanguageCode = langCode
            )
        }

        private fun buildExerciseUiModel(
            exercise: SentenceBuildingExercise,
            scenario: RealLifeScenarioDomain,
            matchingPattern: com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioSentencePattern?,
            exerciseIndex: Int,
            totalExercises: Int,
            langCode: String
        ): SentenceBuildingExerciseUiModel {
            val targetSentence = exercise.correctSentence.trim()
            val nativePrompt = SentenceBuildingLocalizationResolver.resolveNativePrompt(exercise, langCode)

            // Resolve difficulty tier: either from explicit field or inferred progression
            val difficulty = if (!exercise.difficulty.isNullOrBlank()) {
                SentenceDifficulty.fromString(exercise.difficulty)
            } else {
                when {
                    exerciseIndex < 5 -> SentenceDifficulty.EASY
                    exerciseIndex < 10 -> SentenceDifficulty.MEDIUM
                    exerciseIndex < 15 -> SentenceDifficulty.MEDIUM
                    exerciseIndex < 18 -> SentenceDifficulty.HARD
                    else -> SentenceDifficulty.CHALLENGE
                }
            }

            val difficultyLabel = SentenceBuildingLocalizationResolver.resolveDifficultyLabel(difficulty, langCode)

            // Tokenize required words (support chunked or word-by-word)
            val rawRequiredWords = if (exercise.scrambledChunks.isNotEmpty()) {
                // If chunks contain spaces, split them into individual words for fine-grained construction
                exercise.scrambledChunks.flatMap { chunk ->
                    chunk.split("\\s+".toRegex()).filter { it.isNotBlank() }
                }
            } else {
                targetSentence.split("\\s+".toRegex()).filter { it.isNotBlank() }
            }

            val requiredTokens = rawRequiredWords.mapIndexed { pos, word ->
                val cleanWord = word.trim()
                val norm = cleanWord.lowercase().trimEnd('.', '?', '!', ',')
                val semanticType = SentenceBuildingVisualConfig.classifySemanticType(cleanWord)
                val emoji = SentenceBuildingVisualConfig.resolveTokenEmoji(cleanWord, semanticType)
                SentenceWordToken(
                    id = "${exercise.id}_req_${pos}_${cleanWord.hashCode()}",
                    text = cleanWord,
                    normalizedText = norm,
                    originalPosition = pos,
                    isRequired = true,
                    semanticType = semanticType,
                    emoji = emoji
                )
            }

            // Generate difficulty-aware contextual distractors
            val distractorStrings = SentenceDistractorProvider.generateDistractors(
                exerciseId = exercise.id,
                targetSentence = targetSentence,
                content = scenario.content,
                scenarioCategory = scenario.category,
                explicitDistractors = exercise.contextualDistractors,
                difficulty = difficulty
            )

            val distractorTokens = distractorStrings.mapIndexed { pos, word ->
                val cleanWord = word.trim()
                val norm = cleanWord.lowercase().trimEnd('.', '?', '!', ',')
                val semanticType = SentenceBuildingVisualConfig.classifySemanticType(cleanWord)
                val emoji = SentenceBuildingVisualConfig.resolveTokenEmoji(cleanWord, semanticType)
                SentenceWordToken(
                    id = "${exercise.id}_dist_${pos}_${cleanWord.hashCode()}",
                    text = cleanWord,
                    normalizedText = norm,
                    originalPosition = 100 + pos,
                    isRequired = false,
                    semanticType = semanticType,
                    emoji = emoji
                )
            }

            // Stably shuffle word bank using exerciseId hash
            val combined = (requiredTokens + distractorTokens)
            val seed = exercise.id.hashCode().toLong()
            val shuffledBank = combined.shuffled(java.util.Random(seed))

            // Create masked hidden target sentence (e.g. "Could ••• ••• ••• •••?")
            val words = targetSentence.split(" ")
            val hiddenTarget = if (words.size > 2) {
                "${words.first()} " + words.drop(1).dropLast(1).joinToString(" ") { "•••" } + " ${words.last()}"
            } else {
                "•••••••••••••••••"
            }

            val explanationNativeText = exercise.explanationNative[langCode]
                ?: exercise.explanationNative["bn"]
                ?: matchingPattern?.usageExplanation

            return SentenceBuildingExerciseUiModel(
                exerciseId = exercise.id,
                scenarioId = scenario.id,
                promptEn = exercise.prompt,
                nativePrompt = nativePrompt,
                targetSentence = targetSentence,
                hiddenTargetSentence = hiddenTarget,
                wordTokens = requiredTokens,
                distractorTokens = distractorTokens,
                wordBank = shuffledBank,
                difficulty = difficulty,
                difficultyLabel = difficultyLabel,
                semanticContext = exercise.semanticContext,
                patternFormula = matchingPattern?.patternFormula ?: exercise.patternReference,
                patternExplanationEn = matchingPattern?.usageExplanation ?: exercise.explanation,
                patternExplanationNative = explanationNativeText,
                vocabularyReferences = exercise.vocabularyReferences,
                expressionReferences = exercise.expressionReferences,
                isTransformation = exercise.isTransformation || !exercise.transformationPrompt.isNullOrBlank(),
                transformationPrompt = exercise.transformationPrompt,
                transformationTarget = exercise.transformationTarget,
                hintLevels = exercise.hintLevels,
                contextLabel = scenario.category,
                semanticHint = exercise.semanticContext,
                explanationEn = exercise.explanation ?: matchingPattern?.usageExplanation,
                explanationNative = explanationNativeText,
                exerciseIndex = exerciseIndex,
                totalExercises = totalExercises
            )
        }

        private fun synthesizeFallbackExercise(
            scenario: RealLifeScenarioDomain,
            langCode: String
        ): SentenceBuildingExerciseUiModel {
            val defaultTarget = "Could I have some assistance, please?"
            val defaultPrompt = "Ask politely for assistance."
            val defaultBnPrompt = "ভদ্রভাবে সাহায্যের জন্য অনুরোধ করুন।"

            val defaultExercise = SentenceBuildingExercise(
                id = "${scenario.id}_fallback_ex",
                prompt = defaultPrompt,
                scrambledChunks = listOf("Could I have", "some assistance,", "please?"),
                correctSentence = defaultTarget,
                nativeHint = mapOf(
                    "bn" to defaultBnPrompt,
                    "hi" to "कृपया सहायता के लिए विनम्रतापूर्वक कहें।",
                    "es" to "Pide ayuda educadamente.",
                    "ar" to "اطلب المساعدة بلباقة من فضلك.",
                    "fr" to "Demandez de l'aide poliment.",
                    "de" to "Bitte höflich um Hilfe."
                ),
                difficulty = "Easy"
            )

            return buildExerciseUiModel(
                exercise = defaultExercise,
                scenario = scenario,
                matchingPattern = scenario.content.sentencePatterns.firstOrNull(),
                exerciseIndex = 0,
                totalExercises = 1,
                langCode = langCode
            )
        }
    }
}

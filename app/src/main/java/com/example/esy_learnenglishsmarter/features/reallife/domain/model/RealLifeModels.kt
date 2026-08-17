package com.example.esy_learnenglishsmarter.features.reallife.domain.model

import kotlinx.serialization.Serializable

@Serializable
data class RealLifeScenarioDomain(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: String,
    val difficulty: String,
    val estimatedMinutes: Int,
    val iconName: String,
    val imageResName: String? = null,
    val sortOrder: Int,
    val prerequisiteScenarioId: String? = null,
    val content: RealLifeScenarioContent,
    val isCompleted: Boolean = false,
    val isUnlocked: Boolean = true
)

@Serializable
data class RealLifeScenarioContent(
    val situationIntro: SituationIntro,
    val whatYouNeedToSay: List<CommunicationGoal>,
    val essentialVocabulary: List<ScenarioVocabularyItem>,
    val usefulExpressions: List<ScenarioExpression>,
    val sentencePatterns: List<ScenarioSentencePattern>,
    val sentenceBuildingExercises: List<SentenceBuildingExercise> = emptyList(),
    val miniDialogues: List<ScenarioMiniDialogue>,
    val listeningSpeakingExercises: List<ListeningSpeakingExercise>,
    val multipleChoiceQuestions: List<ScenarioMcqQuestion>,
    val fillInTheBlankQuestions: List<FillInBlankQuestion>,
    val arrangeSentenceQuestions: List<ArrangeSentenceQuestion>,
    val realLifeResponseExercises: List<RealLifeResponseExercise>,
    val mistakeCorrections: List<ScenarioMistakeCorrection>,
    val reviewSummary: ScenarioReviewSummary,
    val finalMasteryTest: FinalMasteryTest = FinalMasteryTest(),
    val completionRewardXp: Int = 50
)

@Serializable
data class SituationIntro(
    val title: String,
    val location: String,
    val description: String,
    val communicationGoals: List<String>,
    val culturalTips: List<String> = emptyList()
)

@Serializable
data class CommunicationGoal(
    val goalTitle: String,
    val exampleSentences: List<TranslationItem>
)

@Serializable
data class TranslationItem(
    val textEn: String,
    val textBn: String = "",
    val translations: Map<String, String> = emptyMap()
) {
    fun getTranslation(langCode: String = "bn"): String {
        return translations[langCode]
            ?: translations["bn"]
            ?: textBn.ifEmpty { textEn }
    }
}

@Serializable
data class ScenarioVocabularyItem(
    val id: String,
    val word: String,
    val ipa: String,
    val meaning: String,
    val exampleSentence: String,
    val translations: Map<String, String> = emptyMap(),
    val audioUrl: String? = null
) {
    fun getTranslation(langCode: String = "bn"): String {
        return translations[langCode] ?: translations["bn"] ?: meaning
    }
}

@Serializable
data class ScenarioExpression(
    val id: String,
    val expression: String,
    val contextNote: String,
    val politenessLevel: String = "Polite",
    val translations: Map<String, String> = emptyMap()
) {
    fun getTranslation(langCode: String = "bn"): String {
        return translations[langCode] ?: translations["bn"] ?: contextNote
    }
}

@Serializable
data class ScenarioSentencePattern(
    val patternFormula: String,
    val usageExplanation: String,
    val examples: List<TranslationItem>
)

@Serializable
data class SentenceBuildingExercise(
    val id: String,
    val prompt: String,
    val scrambledChunks: List<String>,
    val correctSentence: String,
    val nativeHint: Map<String, String> = emptyMap(),
    val difficulty: String? = null,
    val semanticContext: String? = null,
    val contextualDistractors: List<String> = emptyList(),
    val patternReference: String? = null,
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val explanation: String? = null,
    val explanationNative: Map<String, String> = emptyMap(),
    val hintLevels: List<String> = emptyList(),
    val transformationPrompt: String? = null,
    val transformationTarget: String? = null,
    val isTransformation: Boolean = false
)

@Serializable
data class ScenarioMiniDialogue(
    val dialogueId: String,
    val contextTitle: String,
    val lines: List<DialogueLineItem>
)

@Serializable
data class DialogueLineItem(
    val speaker: String,
    val textEn: String,
    val translations: Map<String, String> = emptyMap(),
    val isUserRole: Boolean = false
) {
    fun getTranslation(langCode: String = "bn"): String {
        return translations[langCode] ?: translations["bn"] ?: ""
    }
}

@Serializable
data class ListeningSpeakingExercise(
    val id: String,
    val instruction: String,
    val targetPhraseEn: String,
    val phoneticHint: String = "",
    val translations: Map<String, String> = emptyMap()
)

@Serializable
data class ScenarioMcqQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String
)

@Serializable
data class FillInBlankQuestion(
    val id: String,
    val sentenceWithBlank: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanation: String
)

@Serializable
data class ArrangeSentenceQuestion(
    val id: String,
    val prompt: String,
    val scrambledTokens: List<String>,
    val correctSentence: String,
    val explanation: String
)

@Serializable
data class RealLifeResponseExercise(
    val id: String,
    val situationPrompt: String,
    val partnerStatement: String,
    val responseOptions: List<String>,
    val correctOptionIndex: Int,
    val feedbackExplanation: String
)

@Serializable
data class ScenarioMistakeCorrection(
    val id: String,
    val incorrectPhrase: String,
    val naturalPhrase: String,
    val explanation: String
)

@Serializable
data class ScenarioReviewSummary(
    val keyTakeaways: List<String>,
    val essentialVocabularyRecap: List<String>,
    val topExpressionsRecap: List<String>
)

@Serializable
enum class MasteryQuestionType {
    OPEN_ENDED_RESPONSE,
    MULTIPLE_CHOICE,
    FILL_IN_BLANK,
    ARRANGE_SENTENCE,
    SITUATION_RESPONSE,
    ERROR_CORRECTION
}

@Serializable
data class MasteryTestQuestion(
    val id: String,
    val type: MasteryQuestionType,
    val situationContext: String = "",
    val partnerStatement: String = "",
    val prompt: String = "",
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int = -1,
    val scrambledTokens: List<String> = emptyList(),
    val expectedAnswer: String = "",
    val acceptedVariants: List<String> = emptyList(),
    val requiredKeywords: List<String> = emptyList(),
    val explanation: String = "",
    val nativeHint: Map<String, String> = emptyMap(),
    val sentenceWithBlank: String = "",
    val correctAnswer: String = ""
)

@Serializable
data class FinalMasteryTest(
    val title: String = "Final Mastery Test",
    val description: String = "Demonstrate that you can use the English learned in this scenario.",
    val passScorePercentage: Int = 80,
    val questions: List<MasteryTestQuestion> = emptyList()
)

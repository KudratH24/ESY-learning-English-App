package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation

import androidx.compose.ui.graphics.Color
import com.example.esy_learnenglishsmarter.features.reallife.data.datasource.ConversationDataProvider
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.CommunicativeIntent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationProgressiveHint
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueEvaluationType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueResponseOption
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTone
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTurn
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ResponseQualityTier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioDialogue
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SpeakerRole

/**
 * Immutable UI model for a speaker bubble in the conversation.
 */
data class ConversationSpeakerUiModel(
    val role: SpeakerRole,
    val name: String,
    val avatarEmoji: String,
    val badgeColor: Color,
    val bubbleColor: Color,
    val borderColor: Color
)

/**
 * Presentation model for an individual selectable response option.
 */
data class DialogueResponseOptionUiModel(
    val id: String,
    val textEn: String,
    val nativeMeaning: String,
    val intent: CommunicativeIntent,
    val tone: DialogueTone,
    val toneLabel: String,
    val toneIcon: String,
    val toneColor: Color,
    val toneContainerColor: Color,
    val evaluationType: DialogueEvaluationType,
    val evaluationIcon: String,
    val evaluationColor: Color,
    val evaluationContainerColor: Color,
    val qualityTier: ResponseQualityTier = ResponseQualityTier.BEST,
    val qualityTierLabel: String = "Best Choice",
    val qualityTierIcon: String = "🌟",
    val isCorrect: Boolean,
    val isBestResponse: Boolean,
    val explanationEn: String,
    val explanationNative: String,
    val patternReference: String? = null,
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val sentenceBuildingReference: String? = null
)

/**
 * Presentation model for a conversational turn.
 */
data class DialogueTurnUiModel(
    val turnId: String,
    val turnNumber: Int,
    val speaker: ConversationSpeakerUiModel,
    val isLearnerTurn: Boolean,
    val messageEn: String,
    val nativePrompt: String,
    val intent: CommunicativeIntent,
    val tone: DialogueTone,
    val audioUrl: String? = null,
    val responseOptions: List<DialogueResponseOptionUiModel> = emptyList(),
    val patternReference: String? = null,
    val vocabularyReferences: List<String> = emptyList(),
    val expressionReferences: List<String> = emptyList(),
    val sentenceBuildingReference: String? = null,
    val progressiveHint: ConversationProgressiveHint? = null,
    val explanationEn: String? = null,
    val explanationNative: String? = null
) {
    val hasPatternBridge: Boolean get() = !patternReference.isNullOrBlank()
    val hasVocabularyBridge: Boolean get() = vocabularyReferences.isNotEmpty()
    val hasExpressionBridge: Boolean get() = expressionReferences.isNotEmpty()
    val hasSentenceBuildingBridge: Boolean get() = !sentenceBuildingReference.isNullOrBlank()
}

/**
 * Presentation model for a complete scenario dialogue.
 */
data class ScenarioDialogueUiModel(
    val dialogueId: String,
    val scenarioId: String,
    val titleEn: String,
    val titleNative: String,
    val contextDescriptionEn: String,
    val contextDescriptionNative: String,
    val communicationGoalEn: String,
    val communicationGoalNative: String,
    val category: String,
    val difficulty: DialogueDifficulty,
    val difficultyLabel: String,
    val difficultyIcon: String,
    val difficultyColor: Color,
    val difficultyContainerColor: Color,
    val turns: List<DialogueTurnUiModel>,
    val patternReferences: List<String>,
    val vocabularyReferences: List<String>,
    val expressionReferences: List<String>,
    val sentenceBuildingReferences: List<String> = emptyList(),
    val dialogueIndex: Int,
    val totalDialogues: Int
) {
    val totalTurns: Int get() = turns.size
    val learnerTurnsCount: Int get() = turns.count { it.isLearnerTurn }
}

/**
 * Top-level immutable presentation model for Section 07 Conversation Studio.
 */
data class RealLifeConversationUiModel(
    val scenarioId: String,
    val stageBadge: String,
    val heroTitleEn: String,
    val heroTitleNative: String,
    val heroSubtitleEn: String,
    val heroSubtitleNative: String,
    val scenarioCategory: String,
    val scenarioLocation: String,
    val contextualIcon: String,
    val dialogues: List<ScenarioDialogueUiModel>,
    val totalCount: Int,
    val nativeLanguageCode: String = "bn"
) {
    val hasDialogues: Boolean get() = dialogues.isNotEmpty()

    companion object {

        fun from(
            scenario: RealLifeScenarioDomain,
            langCode: String = "bn"
        ): RealLifeConversationUiModel {
            val (heroTitleEn, heroTitleNative) = ConversationLocalizationResolver.resolveHeroTitle(langCode)
            val (heroSubEn, heroSubNative) = ConversationLocalizationResolver.resolveHeroSubtitle(scenario, langCode)
            val stageBadge = ConversationLocalizationResolver.resolveStageBadge(langCode)
            val contextualIcon = ConversationVisualConfig.resolveScenarioIcon(scenario.id, scenario.category)

            val rawDialogues = ConversationDataProvider.getDialoguesForScenario(scenario.id)

            val dialogueUiModels = rawDialogues.mapIndexed { index, dialogue ->
                buildDialogueUiModel(
                    dialogue = dialogue,
                    dialogueIndex = index,
                    totalDialogues = rawDialogues.size,
                    langCode = langCode
                )
            }

            return RealLifeConversationUiModel(
                scenarioId = scenario.id,
                stageBadge = stageBadge,
                heroTitleEn = heroTitleEn,
                heroTitleNative = heroTitleNative,
                heroSubtitleEn = heroSubEn,
                heroSubtitleNative = heroSubNative,
                scenarioCategory = scenario.category,
                scenarioLocation = scenario.content.situationIntro.location,
                contextualIcon = contextualIcon,
                dialogues = dialogueUiModels,
                totalCount = dialogueUiModels.size,
                nativeLanguageCode = langCode
            )
        }

        private fun buildDialogueUiModel(
            dialogue: ScenarioDialogue,
            dialogueIndex: Int,
            totalDialogues: Int,
            langCode: String
        ): ScenarioDialogueUiModel {
            val difficultyLabel = ConversationVisualConfig.getDifficultyLabel(dialogue.difficulty)
            val difficultyIcon = ConversationVisualConfig.getDifficultyIcon(dialogue.difficulty)
            val difficultyColor = ConversationVisualConfig.getDifficultyColor(dialogue.difficulty)
            val difficultyContainer = ConversationVisualConfig.getDifficultyContainerColor(dialogue.difficulty)

            val turnsUi = dialogue.turns.map { turn ->
                val speakerUi = ConversationSpeakerUiModel(
                    role = turn.speakerRole,
                    name = turn.speakerName,
                    avatarEmoji = turn.speakerAvatarEmoji,
                    badgeColor = ConversationVisualConfig.getSpeakerBadgeColor(turn.speakerRole),
                    bubbleColor = ConversationVisualConfig.getSpeakerBubbleColor(turn.speakerRole),
                    borderColor = ConversationVisualConfig.getSpeakerBorderColor(turn.speakerRole)
                )

                val optionsUi = turn.responseOptions.map { opt ->
                    val qualityTier = opt.qualityTier
                    DialogueResponseOptionUiModel(
                        id = opt.id,
                        textEn = opt.textEn,
                        nativeMeaning = opt.getNativeMeaning(langCode),
                        intent = opt.intent,
                        tone = opt.tone,
                        toneLabel = ConversationVisualConfig.getToneLabel(opt.tone),
                        toneIcon = ConversationVisualConfig.getToneIcon(opt.tone),
                        toneColor = ConversationVisualConfig.getToneColor(opt.tone),
                        toneContainerColor = ConversationVisualConfig.getToneContainerColor(opt.tone),
                        evaluationType = opt.evaluationType,
                        evaluationIcon = ConversationVisualConfig.getEvaluationIcon(opt.evaluationType),
                        evaluationColor = ConversationVisualConfig.getEvaluationColor(opt.evaluationType),
                        evaluationContainerColor = ConversationVisualConfig.getEvaluationContainerColor(opt.evaluationType),
                        qualityTier = qualityTier,
                        qualityTierLabel = ConversationVisualConfig.getQualityTierLabel(qualityTier),
                        qualityTierIcon = ConversationVisualConfig.getQualityTierIcon(qualityTier),
                        isCorrect = opt.isCorrect,
                        isBestResponse = opt.isBestResponse,
                        explanationEn = opt.explanationEn,
                        explanationNative = opt.getExplanation(langCode),
                        patternReference = opt.patternReference,
                        vocabularyReferences = opt.vocabularyReferences,
                        expressionReferences = opt.expressionReferences,
                        sentenceBuildingReference = opt.sentenceBuildingReference
                    )
                }

                DialogueTurnUiModel(
                    turnId = turn.id,
                    turnNumber = turn.turnNumber,
                    speaker = speakerUi,
                    isLearnerTurn = turn.isLearnerTurn,
                    messageEn = turn.messageEn,
                    nativePrompt = turn.getNativeMeaning(langCode),
                    intent = turn.intent,
                    tone = turn.tone,
                    audioUrl = turn.audioUrl,
                    responseOptions = optionsUi,
                    patternReference = turn.patternReference,
                    vocabularyReferences = turn.vocabularyReferences,
                    expressionReferences = turn.expressionReferences,
                    sentenceBuildingReference = turn.sentenceBuildingReference,
                    progressiveHint = turn.progressiveHint,
                    explanationEn = turn.explanationEn,
                    explanationNative = turn.getExplanation(langCode)
                )
            }

            return ScenarioDialogueUiModel(
                dialogueId = dialogue.id,
                scenarioId = dialogue.scenarioId,
                titleEn = dialogue.titleEn,
                titleNative = dialogue.getTitle(langCode),
                contextDescriptionEn = dialogue.contextDescriptionEn,
                contextDescriptionNative = dialogue.getContextDescription(langCode),
                communicationGoalEn = dialogue.communicationGoalEn,
                communicationGoalNative = dialogue.getCommunicationGoal(langCode),
                category = dialogue.category,
                difficulty = dialogue.difficulty,
                difficultyLabel = difficultyLabel,
                difficultyIcon = difficultyIcon,
                difficultyColor = difficultyColor,
                difficultyContainerColor = difficultyContainer,
                turns = turnsUi,
                patternReferences = dialogue.patternReferences,
                vocabularyReferences = dialogue.vocabularyReferences,
                expressionReferences = dialogue.expressionReferences,
                sentenceBuildingReferences = dialogue.sentenceBuildingReferences,
                dialogueIndex = dialogueIndex,
                totalDialogues = totalDialogues
            )
        }
    }
}

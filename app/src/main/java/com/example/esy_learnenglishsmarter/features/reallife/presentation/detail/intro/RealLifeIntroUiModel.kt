package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Translate
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

data class IntroSkillItem(
    val labelEn: String,
    val labelNative: String = "",
    val emoji: String,
    val icon: ImageVector? = null
) {
    val hasNative: Boolean get() = labelNative.isNotBlank() && !labelNative.equals(labelEn, ignoreCase = true)
}

data class IntroGoalItem(
    val english: String,
    val native: String = "",
    val iconEmoji: String = "✓"
) {
    val hasNative: Boolean get() = native.isNotBlank() && !native.equals(english, ignoreCase = true)
}

/**
 * Clean presentation model for the Reusable Intro Section Engine with
 * integrated bilingual native-language comprehension layer.
 */
data class RealLifeIntroUiModel(
    val scenarioId: String,
    val title: IntroLocalizedText,
    val subtitle: IntroLocalizedText,
    val category: String,
    val location: String,
    val difficulty: String,
    val estimatedMinutes: Int,
    val rewardXp: Int,
    val missionStatement: IntroLocalizedText,
    val situationDescription: IntroLocalizedText,
    val communicationGoals: List<IntroGoalItem>,
    val skills: List<IntroSkillItem>,
    val culturalTips: List<IntroLocalizedText> = emptyList(),
    val visualConfig: IntroVisualConfig,
    val ctaText: String = "Start Scenario 🚀",
    val nativeLanguageCode: String = "bn"
) {
    companion object {
        fun from(
            scenario: RealLifeScenarioDomain,
            nativeLanguageCode: String = "bn"
        ): RealLifeIntroUiModel {
            val content = scenario.content
            val intro = content.situationIntro
            val visualConfig = IntroVisualConfig.resolve(
                iconName = scenario.iconName,
                category = scenario.category,
                location = intro.location
            )

            // Dynamically derive skills with localized labels
            val dynamicSkills = mutableListOf<IntroSkillItem>()
            if (content.miniDialogues.isNotEmpty() || content.listeningSpeakingExercises.isNotEmpty()) {
                dynamicSkills.add(
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Speaking", emoji = "🗣️", icon = Icons.Default.RecordVoiceOver),
                        langCode = nativeLanguageCode
                    )
                )
            }
            if (content.listeningSpeakingExercises.isNotEmpty() || content.miniDialogues.isNotEmpty()) {
                dynamicSkills.add(
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Listening", emoji = "👂", icon = Icons.Default.Hearing),
                        langCode = nativeLanguageCode
                    )
                )
            }
            if (content.usefulExpressions.isNotEmpty()) {
                dynamicSkills.add(
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Expressions", emoji = "💬", icon = Icons.Default.ChatBubble),
                        langCode = nativeLanguageCode
                    )
                )
            }
            if (content.sentenceBuildingExercises.isNotEmpty() || content.sentencePatterns.isNotEmpty()) {
                dynamicSkills.add(
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Sentences", emoji = "🧩", icon = Icons.Default.Extension),
                        langCode = nativeLanguageCode
                    )
                )
            }
            if (content.essentialVocabulary.isNotEmpty()) {
                dynamicSkills.add(
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Vocabulary", emoji = "📖", icon = Icons.Default.Translate),
                        langCode = nativeLanguageCode
                    )
                )
            }

            val finalSkills = if (dynamicSkills.isNotEmpty()) {
                dynamicSkills.take(4)
            } else {
                listOf(
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Speaking", emoji = "🗣️", icon = Icons.Default.RecordVoiceOver),
                        langCode = nativeLanguageCode
                    ),
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Listening", emoji = "👂", icon = Icons.Default.Hearing),
                        langCode = nativeLanguageCode
                    ),
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Expressions", emoji = "💬", icon = Icons.Default.ChatBubble),
                        langCode = nativeLanguageCode
                    ),
                    IntroLocalizationResolver.resolveSkillItem(
                        skill = IntroSkillItem(labelEn = "Sentences", emoji = "🧩", icon = Icons.Default.Extension),
                        langCode = nativeLanguageCode
                    )
                )
            }

            // Map communication goals with native translations
            val rawGoals = if (intro.communicationGoals.isNotEmpty()) {
                intro.communicationGoals
            } else if (content.whatYouNeedToSay.isNotEmpty()) {
                content.whatYouNeedToSay.map { it.goalTitle }
            } else {
                listOf(
                    "Navigate this real-life situation confidently",
                    "Speak and respond naturally with native-like phrasing",
                    "Understand authentic questions and partner statements"
                )
            }

            val mappedGoals = rawGoals.map { goalEn ->
                IntroLocalizationResolver.resolveGoalItem(goalEn, nativeLanguageCode)
            }

            // Resolve localized title, mission, situation description, and cultural tips
            val resolvedTitle = IntroLocalizationResolver.resolveTitle(scenario, nativeLanguageCode)
            val resolvedSubtitle = IntroLocalizedText(english = scenario.subtitle)
            val resolvedMission = IntroLocalizationResolver.resolveMission(scenario, nativeLanguageCode)
            val resolvedSituationDescription = IntroLocalizationResolver.resolveSituationDescription(scenario, nativeLanguageCode)
            val resolvedCulturalTips = intro.culturalTips.map { tipEn ->
                IntroLocalizationResolver.resolveCulturalTip(tipEn, nativeLanguageCode)
            }

            return RealLifeIntroUiModel(
                scenarioId = scenario.id,
                title = resolvedTitle,
                subtitle = resolvedSubtitle,
                category = scenario.category,
                location = intro.location.ifEmpty { scenario.title },
                difficulty = scenario.difficulty,
                estimatedMinutes = scenario.estimatedMinutes,
                rewardXp = content.completionRewardXp,
                missionStatement = resolvedMission,
                situationDescription = resolvedSituationDescription,
                communicationGoals = mappedGoals,
                skills = finalSkills,
                culturalTips = resolvedCulturalTips,
                visualConfig = visualConfig,
                ctaText = "Start Scenario 🚀",
                nativeLanguageCode = nativeLanguageCode
            )
        }
    }
}

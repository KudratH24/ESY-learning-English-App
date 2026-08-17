package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Extension
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Translate
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.IntroLocalizationResolver

data class GoalLocalizedText(
    val english: String,
    val native: String = ""
) {
    val hasNative: Boolean get() = native.isNotBlank() && !native.equals(english, ignoreCase = true)
}

data class GoalTransformation(
    val beforeEn: String,
    val beforeNative: String = "",
    val afterEn: String,
    val afterNative: String = ""
) {
    val hasNativeBefore: Boolean get() = beforeNative.isNotBlank() && !beforeNative.equals(beforeEn, ignoreCase = true)
    val hasNativeAfter: Boolean get() = afterNative.isNotBlank() && !afterNative.equals(afterEn, ignoreCase = true)
}

data class GoalActionNode(
    val stepNumber: Int,
    val titleEn: String,
    val titleNative: String = "",
    val keyPhraseEn: String? = null,
    val keyPhraseNative: String? = null,
    val icon: ImageVector,
    val emoji: String
) {
    val hasNativeTitle: Boolean get() = titleNative.isNotBlank() && !titleNative.equals(titleEn, ignoreCase = true)
    val hasKeyPhrase: Boolean get() = !keyPhraseEn.isNullOrBlank()
    val hasNativeKeyPhrase: Boolean get() = !keyPhraseNative.isNullOrBlank() && !keyPhraseNative.equals(keyPhraseEn, ignoreCase = true)
}

data class GoalDestinationSummary(
    val headline: GoalLocalizedText,
    val capabilities: List<GoalLocalizedText>
)

data class GoalSkillBadge(
    val labelEn: String,
    val labelNative: String = "",
    val emoji: String,
    val icon: ImageVector? = null
) {
    val hasNative: Boolean get() = labelNative.isNotBlank() && !labelNative.equals(labelEn, ignoreCase = true)
}

/**
 * Presentation model for the Reusable Visual Mission Map Engine (Section 02).
 */
data class RealLifeGoalUiModel(
    val scenarioId: String,
    val missionTitle: GoalLocalizedText,
    val missionStatement: GoalLocalizedText,
    val scenarioCategory: String,
    val scenarioLocation: String,
    val transformation: GoalTransformation,
    val actionNodes: List<GoalActionNode>,
    val destination: GoalDestinationSummary,
    val skills: List<GoalSkillBadge>,
    val visualConfig: GoalVisualConfig,
    val estimatedMinutes: Int,
    val rewardXp: Int,
    val nativeLanguageCode: String = "bn"
) {
    companion object {
        fun from(
            scenario: RealLifeScenarioDomain,
            nativeLanguageCode: String = "bn"
        ): RealLifeGoalUiModel {
            val content = scenario.content
            val intro = content.situationIntro
            val visualConfig = GoalVisualConfig.resolve(
                iconName = scenario.iconName,
                category = scenario.category,
                location = intro.location
            )

            // Resolve mission title & statement
            val resolvedTitle = GoalLocalizedText(
                english = "YOUR REAL-LIFE MISSION MAP",
                native = when (nativeLanguageCode) {
                    "bn" -> "বাস্তব জীবনের মিশন ম্যাপ"
                    "hi" -> "वास्तविक जीवन मिशन मानचित्र"
                    "es" -> "Mapa de Misión de la Vida Real"
                    "ar" -> "خريطة مهمة الحياة الواقعية"
                    "fr" -> "Carte de Mission en Situation Réelle"
                    "de" -> "Echtzeit-Missionskarte"
                    else -> ""
                }
            )

            val resolvedIntroMission = IntroLocalizationResolver.resolveMission(scenario, nativeLanguageCode)
            val resolvedMissionStatement = GoalLocalizedText(
                english = resolvedIntroMission.english,
                native = resolvedIntroMission.native
            )

            // Resolve Before -> After transformation
            val transformation = GoalLocalizationResolver.resolveTransformation(scenario, nativeLanguageCode)

            // Resolve action nodes from whatYouNeedToSay or situationIntro.communicationGoals
            val rawWhatToSay = content.whatYouNeedToSay
            val rawIntroGoals = intro.communicationGoals

            val actionNodes = if (rawWhatToSay.isNotEmpty()) {
                rawWhatToSay.mapIndexed { idx, goal ->
                    GoalLocalizationResolver.resolveActionNode(
                        stepNumber = idx + 1,
                        goal = goal,
                        rawFallbackTitle = goal.goalTitle,
                        langCode = nativeLanguageCode
                    )
                }
            } else if (rawIntroGoals.isNotEmpty()) {
                rawIntroGoals.mapIndexed { idx, goalText ->
                    GoalLocalizationResolver.resolveActionNode(
                        stepNumber = idx + 1,
                        goal = null,
                        rawFallbackTitle = goalText,
                        langCode = nativeLanguageCode
                    )
                }
            } else {
                listOf(
                    GoalLocalizationResolver.resolveActionNode(
                        stepNumber = 1,
                        goal = null,
                        rawFallbackTitle = "Start the conversation politely",
                        langCode = nativeLanguageCode
                    ),
                    GoalLocalizationResolver.resolveActionNode(
                        stepNumber = 2,
                        goal = null,
                        rawFallbackTitle = "State your request or questions clearly",
                        langCode = nativeLanguageCode
                    ),
                    GoalLocalizationResolver.resolveActionNode(
                        stepNumber = 3,
                        goal = null,
                        rawFallbackTitle = "Handle responses and complete the interaction",
                        langCode = nativeLanguageCode
                    )
                )
            }

            // Resolve destination summary
            val destination = GoalLocalizationResolver.resolveDestination(scenario, nativeLanguageCode)

            // Dynamically derive skills with localized labels
            val dynamicSkills = mutableListOf<GoalSkillBadge>()
            if (content.miniDialogues.isNotEmpty() || content.listeningSpeakingExercises.isNotEmpty()) {
                dynamicSkills.add(
                    GoalSkillBadge(
                        labelEn = "Speaking",
                        labelNative = when (nativeLanguageCode) {
                            "bn" -> "কথা বলা"
                            "hi" -> "बोलना"
                            "es" -> "Hablar"
                            "ar" -> "التحدث"
                            "fr" -> "Parler"
                            "de" -> "Sprechen"
                            else -> ""
                        },
                        emoji = "🗣️",
                        icon = Icons.Default.RecordVoiceOver
                    )
                )
            }
            if (content.listeningSpeakingExercises.isNotEmpty() || content.miniDialogues.isNotEmpty()) {
                dynamicSkills.add(
                    GoalSkillBadge(
                        labelEn = "Listening",
                        labelNative = when (nativeLanguageCode) {
                            "bn" -> "শোনা ও বোঝা"
                            "hi" -> "सुनना"
                            "es" -> "Escuchar"
                            "ar" -> "الاستماع"
                            "fr" -> "Écouter"
                            "de" -> "Hören"
                            else -> ""
                        },
                        emoji = "👂",
                        icon = Icons.Default.Hearing
                    )
                )
            }
            if (content.usefulExpressions.isNotEmpty()) {
                dynamicSkills.add(
                    GoalSkillBadge(
                        labelEn = "Expressions",
                        labelNative = when (nativeLanguageCode) {
                            "bn" -> "প্রয়োজনীয় বাক্য"
                            "hi" -> "महत्वपूर्ण वाक्य"
                            "es" -> "Expresiones"
                            "ar" -> "عبارات شائعة"
                            "fr" -> "Expressions"
                            "de" -> "Ausdrücke"
                            else -> ""
                        },
                        emoji = "💬",
                        icon = Icons.Default.ChatBubble
                    )
                )
            }
            if (content.sentenceBuildingExercises.isNotEmpty() || content.sentencePatterns.isNotEmpty()) {
                dynamicSkills.add(
                    GoalSkillBadge(
                        labelEn = "Sentences",
                        labelNative = when (nativeLanguageCode) {
                            "bn" -> "বাক্য গঠন"
                            "hi" -> "वाक्य निर्माण"
                            "es" -> "Estructura"
                            "ar" -> "تركيب الجمل"
                            "fr" -> "Structure"
                            "de" -> "Satzbau"
                            else -> ""
                        },
                        emoji = "🧩",
                        icon = Icons.Default.Extension
                    )
                )
            }
            if (content.essentialVocabulary.isNotEmpty()) {
                dynamicSkills.add(
                    GoalSkillBadge(
                        labelEn = "Vocabulary",
                        labelNative = when (nativeLanguageCode) {
                            "bn" -> "শব্দভাণ্ডার"
                            "hi" -> "शब्दावली"
                            "es" -> "Vocabulario"
                            "ar" -> "المفردات"
                            "fr" -> "Vocabulaire"
                            "de" -> "Wortschatz"
                            else -> ""
                        },
                        emoji = "📖",
                        icon = Icons.Default.Translate
                    )
                )
            }

            val finalSkills = if (dynamicSkills.isNotEmpty()) {
                dynamicSkills.take(4)
            } else {
                listOf(
                    GoalSkillBadge(labelEn = "Speaking", labelNative = if (nativeLanguageCode == "bn") "কথা বলা" else "", emoji = "🗣️", icon = Icons.Default.RecordVoiceOver),
                    GoalSkillBadge(labelEn = "Listening", labelNative = if (nativeLanguageCode == "bn") "শোনা" else "", emoji = "👂", icon = Icons.Default.Hearing),
                    GoalSkillBadge(labelEn = "Expressions", labelNative = if (nativeLanguageCode == "bn") "বাক্য" else "", emoji = "💬", icon = Icons.Default.ChatBubble),
                    GoalSkillBadge(labelEn = "Sentences", labelNative = if (nativeLanguageCode == "bn") "বাক্য গঠন" else "", emoji = "🧩", icon = Icons.Default.Extension)
                )
            }

            return RealLifeGoalUiModel(
                scenarioId = scenario.id,
                missionTitle = resolvedTitle,
                missionStatement = resolvedMissionStatement,
                scenarioCategory = scenario.category,
                scenarioLocation = intro.location.ifEmpty { scenario.title },
                transformation = transformation,
                actionNodes = actionNodes,
                destination = destination,
                skills = finalSkills,
                visualConfig = visualConfig,
                estimatedMinutes = scenario.estimatedMinutes,
                rewardXp = content.completionRewardXp,
                nativeLanguageCode = nativeLanguageCode
            )
        }
    }
}

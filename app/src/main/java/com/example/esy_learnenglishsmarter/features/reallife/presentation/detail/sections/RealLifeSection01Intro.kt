package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.button.ESYPrimaryButton
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.IntroGoalItem
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.IntroLocalizedText
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.IntroSkillItem
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.IntroVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.RealLifeIntroUiModel

/**
 * REUSABLE REAL-LIFE INTRO SECTION ENGINE WITH BILINGUAL LEARNING LAYER
 *
 * Core UX Principles:
 * - English = Primary Learning Target (Strong contrast, prominent typography)
 * - Selected Native Language = Immediate Comprehension Anchor (Compact, comfortable readability)
 * - Graceful Fallback: Seamless English-only rendering if translations are unavailable
 *
 * Hierarchy:
 * 1. IntroHeaderSection (Category, Location, English Title + Native Anchor, Subtitle)
 * 2. IntroVisualMetaphor (Photo-free geometric scenario visualization)
 * 3. IntroGoalCard (The Mission: bilingual mission statement, situation context, outcome checklist)
 * 4. IntroSkillsGrid (Compact bilingual skill micro-cards)
 * 5. IntroMetaStrip (XP, Time, Difficulty)
 * 6. IntroCulturalTipCard (Bilingual real-world etiquette / cultural advice)
 * 7. IntroCtaButton (High-tactile Start CTA)
 */
@Composable
fun RealLifeIntroSection(
    uiModel: RealLifeIntroUiModel,
    onStartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall),
        verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)
    ) {
        // 1. CONTEXT HEADER (Bilingual Title & Context)
        IntroHeaderSection(uiModel = uiModel)

        // 2. PHOTO-FREE VISUAL METAPHOR
        IntroVisualMetaphor(visualConfig = uiModel.visualConfig, location = uiModel.location)

        // 3. THE MISSION & REAL-WORLD GOALS (Bilingual Hero Card)
        IntroGoalCard(uiModel = uiModel)

        // 4. SKILLS PRACTICED (Bilingual Micro-Chips)
        IntroSkillsGrid(skills = uiModel.skills)

        // 5. METADATA STRIP (XP, Time, Difficulty)
        IntroMetaStrip(uiModel = uiModel)

        // 6. OPTIONAL CULTURAL / REAL-WORLD PRO-TIP (Bilingual)
        if (uiModel.culturalTips.isNotEmpty()) {
            IntroCulturalTipCard(tips = uiModel.culturalTips)
        }

        Spacer(modifier = Modifier.height(ESYTheme.dimensions.spacingSmall))

        // 7. PRIMARY ACTION CTA
        ESYPrimaryButton(
            onClick = onStartClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            ESYText(
                text = uiModel.ctaText,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

/**
 * Convenience bridge overload for RealLifeScenarioDetailScreen
 */
@Composable
fun SectionSituationIntro(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onStartClick: () -> Unit = {}
) {
    val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode)
    RealLifeIntroSection(
        uiModel = uiModel,
        onStartClick = onStartClick
    )
}

/**
 * Fallback overload if called with only content
 */
@Composable
fun SectionSituationIntro(
    content: RealLifeScenarioContent
) {
    val intro = content.situationIntro
    val dummyDomain = RealLifeScenarioDomain(
        id = "scenario_intro",
        title = intro.title,
        subtitle = intro.description.take(100),
        category = "Real-Life English",
        difficulty = "All Levels",
        estimatedMinutes = 20,
        iconName = "place",
        sortOrder = 1,
        content = content
    )
    val uiModel = RealLifeIntroUiModel.from(dummyDomain)
    RealLifeIntroSection(
        uiModel = uiModel,
        onStartClick = {}
    )
}

// -----------------------------------------------------------------------------
// 1. INTRO HEADER SECTION (Bilingual Title & Metadata)
// -----------------------------------------------------------------------------
@Composable
private fun IntroHeaderSection(
    uiModel: RealLifeIntroUiModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ESYBadge(
                text = uiModel.category.uppercase(),
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Place,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(14.dp)
                )
                ESYText(
                    text = uiModel.location,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // English Title (Primary Target Language)
        ESYText(
            text = uiModel.title.english,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Native Comprehension Anchor (if translation is available)
        if (uiModel.title.hasNative) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primary)
                    )
                    ESYText(
                        text = uiModel.title.native,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }

        // Subtitle (English Target Context)
        if (uiModel.subtitle.english.isNotBlank()) {
            ESYText(
                text = uiModel.subtitle.english,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                lineHeight = 20.sp
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 2. VISUAL METAPHOR (Photo-Free Geometric Scene)
// -----------------------------------------------------------------------------
@Composable
private fun IntroVisualMetaphor(
    visualConfig: IntroVisualConfig,
    location: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(130.dp),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, visualConfig.gradientColors.first().copy(alpha = 0.35f)),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            visualConfig.gradientColors.first().copy(alpha = 0.15f),
                            visualConfig.gradientColors.last().copy(alpha = 0.08f),
                            Color.Transparent
                        )
                    )
                )
                .padding(16.dp)
        ) {
            // Contextual Emojis floating in background
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(end = 8.dp, top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                visualConfig.accentEmojis.forEach { emoji ->
                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f))
                            .border(0.5.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f), CircleShape)
                            .padding(6.dp)
                    ) {
                        ESYText(
                            text = emoji,
                            style = MaterialTheme.typography.titleSmall
                        )
                    }
                }
            }

            // Left Hero Icon & Venue Tag
            Row(
                modifier = Modifier.align(Alignment.CenterStart),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Primary Hero Icon Shield
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.linearGradient(
                                colors = visualConfig.gradientColors
                            )
                        )
                        .padding(1.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(RoundedCornerShape(17.dp))
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        visualConfig.gradientColors.first(),
                                        visualConfig.gradientColors.last()
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = visualConfig.primaryIcon,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(34.dp)
                        )
                    }
                }

                // Venue Context Info
                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ESYText(
                            text = visualConfig.primaryEmoji,
                            style = MaterialTheme.typography.titleMedium
                        )
                        ESYText(
                            text = visualConfig.venueLabel,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    ESYText(
                        text = "Authentic English immersion environment",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 3. THE MISSION & GOAL CARD (Bilingual Learning Hero Card)
// -----------------------------------------------------------------------------
@Composable
private fun IntroGoalCard(
    uiModel: RealLifeIntroUiModel,
    modifier: Modifier = Modifier
) {
    ESYCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Row: Mission Title
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    ESYText(text = "🎯", style = MaterialTheme.typography.bodyMedium)
                }

                Column {
                    ESYText(
                        text = "YOUR REAL-LIFE MISSION",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    ESYText(
                        text = "What you will be able to do in English:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Mission Statement Box (English + Native Comprehension)
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // English Mission (Target)
                    ESYText(
                        text = uiModel.missionStatement.english,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 20.sp
                    )

                    // Native Mission (Comprehension Anchor)
                    if (uiModel.missionStatement.hasNative) {
                        ESYText(
                            text = uiModel.missionStatement.native,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary,
                            lineHeight = 20.sp
                        )
                    }
                }
            }

            // Situation Description Context (if available)
            if (uiModel.situationDescription.english.isNotBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(12.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        ESYText(
                            text = uiModel.situationDescription.english,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 19.sp
                        )

                        if (uiModel.situationDescription.hasNative) {
                            HorizontalDivider(
                                modifier = Modifier.padding(vertical = 2.dp),
                                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f)
                            )
                            ESYText(
                                text = uiModel.situationDescription.native,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 19.sp
                            )
                        }
                    }
                }
            }

            // Section Subheader: Outcomes Checklist
            ESYText(
                text = "YOU'LL LEARN TO",
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Structured Outcome Checklist (Bilingual)
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                uiModel.communicationGoals.forEach { goal ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(13.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            // English Goal (Primary Target)
                            ESYText(
                                text = goal.english,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 20.sp
                            )

                            // Native Goal Translation (Comprehension Anchor)
                            if (goal.hasNative) {
                                ESYText(
                                    text = goal.native,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.primary,
                                    lineHeight = 18.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 4. SKILLS GRID (Bilingual Tactile Micro-Cards)
// -----------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IntroSkillsGrid(
    skills: List<IntroSkillItem>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ESYText(
            text = "SKILLS YOU WILL PRACTICE",
            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            skills.forEach { skill ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ESYText(
                            text = skill.emoji,
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Column(
                            verticalArrangement = Arrangement.spacedBy(1.dp)
                        ) {
                            ESYText(
                                text = skill.labelEn,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (skill.hasNative) {
                                ESYText(
                                    text = skill.labelNative,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Normal
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 5. METADATA STRIP (XP, Time, Difficulty)
// -----------------------------------------------------------------------------
@Composable
private fun IntroMetaStrip(
    uiModel: RealLifeIntroUiModel,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // XP Reward Pill
        MetaPill(
            icon = Icons.Default.Bolt,
            iconColor = Color(0xFFFFB300),
            title = "+${uiModel.rewardXp} XP",
            modifier = Modifier.weight(1f)
        )

        // Estimated Time Pill
        MetaPill(
            icon = Icons.Default.Timer,
            iconColor = Color(0xFF29B6F6),
            title = "${uiModel.estimatedMinutes} min",
            modifier = Modifier.weight(1f)
        )

        // Difficulty Level Pill
        MetaPill(
            icon = Icons.Default.Place,
            iconColor = Color(0xFF66BB6A),
            title = uiModel.difficulty.split("/").first().trim(),
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun MetaPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    title: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = iconColor,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            ESYText(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 6. CULTURAL / REAL-WORLD PRO-TIP CARD (Bilingual)
// -----------------------------------------------------------------------------
@Composable
private fun IntroCulturalTipCard(
    tips: List<IntroLocalizedText>,
    modifier: Modifier = Modifier
) {
    val tip = tips.firstOrNull() ?: return

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFB300).copy(alpha = 0.08f)
        ),
        border = BorderStroke(0.8.dp, Color(0xFFFFB300).copy(alpha = 0.3f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = null,
                    tint = Color(0xFFFFB300),
                    modifier = Modifier.size(18.dp)
                )
                ESYText(
                    text = "REAL-WORLD ETIQUETTE TIP",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFFFB300)
                )
            }

            // English Tip (Target)
            ESYText(
                text = tip.english,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                lineHeight = 18.sp
            )

            // Native Tip (Comprehension Anchor)
            if (tip.hasNative) {
                ESYText(
                    text = tip.native,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                    lineHeight = 18.sp
                )
            }
        }
    }
}

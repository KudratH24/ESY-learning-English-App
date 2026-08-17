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
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.TrendingFlat
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.GoalActionNode
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.GoalDestinationSummary
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.GoalSkillBadge
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.GoalTransformation
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.GoalVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.RealLifeGoalUiModel

/**
 * REUSABLE REAL-LIFE GOAL / MISSION MAP ENGINE (Section 02)
 *
 * Core Concept: VISUALIZE THE LEARNING JOURNEY (Not just decorative cards)
 *
 * Structure:
 * 1. GoalMissionHero (Target Situation, Visual Landmark & Bilingual Mission Statement)
 * 2. GoalTransformationCard (Before -> After Learner Transformation)
 * 3. GoalActionJourneyMap (Connected Timeline Roadmap of Action Milestones with Key Phrases & Audio)
 * 4. GoalDestinationCard (Milestone Destination & Capabilities unlocked)
 * 5. GoalSkillsSummary (Compact skill badge grid)
 */
@Composable
fun RealLifeGoalSection(
    uiModel: RealLifeGoalUiModel,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall),
        verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingMedium)
    ) {
        // 1. MISSION HERO & CONTEXT ANCHOR
        GoalMissionHero(uiModel = uiModel)

        // 2. LEARNER TRANSFORMATION (Before -> After)
        GoalTransformationCard(transformation = uiModel.transformation)

        // 3. MAIN VISUAL FEATURE: CONNECTED ACTION JOURNEY MAP
        GoalActionJourneyMap(
            actionNodes = uiModel.actionNodes,
            visualConfig = uiModel.visualConfig,
            onPlayTts = onPlayTts
        )

        // 4. DESTINATION & MASTERY SHOWCASE
        GoalDestinationCard(destination = uiModel.destination)

        // 5. SKILLS RECAP
        if (uiModel.skills.isNotEmpty()) {
            GoalSkillsSummary(skills = uiModel.skills)
        }
    }
}

/**
 * Convenience entry point for RealLifeScenarioDetailScreen
 */
@Composable
fun SectionGoal(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val uiModel = RealLifeGoalUiModel.from(scenario, nativeLanguageCode)
    RealLifeGoalSection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

/**
 * Fallback overload if only content is provided
 */
@Composable
fun SectionWhatYouNeedToSay(
    content: RealLifeScenarioContent,
    langCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val intro = content.situationIntro
    val dummyDomain = RealLifeScenarioDomain(
        id = "scenario_goal",
        title = intro.title,
        subtitle = intro.description.take(100),
        category = "Real-Life Practice",
        difficulty = "All Levels",
        estimatedMinutes = 20,
        iconName = "place",
        sortOrder = 2,
        content = content
    )
    val uiModel = RealLifeGoalUiModel.from(dummyDomain, langCode)
    RealLifeGoalSection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

// -----------------------------------------------------------------------------
// 1. GOAL MISSION HERO
// -----------------------------------------------------------------------------
@Composable
private fun GoalMissionHero(
    uiModel: RealLifeGoalUiModel,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ESYBadge(
                text = "STAGE 02 • MISSION MAP",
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
                    text = uiModel.scenarioLocation,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        // Mission Title
        ESYText(
            text = uiModel.missionTitle.english,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        if (uiModel.missionTitle.hasNative) {
            ESYText(
                text = uiModel.missionTitle.native,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Mission Statement Banner
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer
            ),
            border = BorderStroke(1.dp, uiModel.visualConfig.gradientColors.first().copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(
                            Brush.linearGradient(uiModel.visualConfig.gradientColors)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = uiModel.visualConfig.primaryIcon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    ESYText(
                        text = uiModel.missionStatement.english,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 20.sp
                    )

                    if (uiModel.missionStatement.hasNative) {
                        ESYText(
                            text = uiModel.missionStatement.native,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.primary,
                            lineHeight = 18.sp
                        )
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 2. LEARNER TRANSFORMATION CARD (Before -> After)
// -----------------------------------------------------------------------------
@Composable
private fun GoalTransformationCard(
    transformation: GoalTransformation,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
        ),
        border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ESYText(text = "⚡", style = MaterialTheme.typography.bodyMedium)
                ESYText(
                    text = "YOUR REAL-WORLD TRANSFORMATION",
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // BEFORE Box
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFFEF5350).copy(alpha = 0.08f),
                    border = BorderStroke(0.8.dp, Color(0xFFEF5350).copy(alpha = 0.25f))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(text = "😕", style = MaterialTheme.typography.bodySmall)
                            ESYText(
                                text = "BEFORE",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFE53935)
                            )
                        }

                        ESYText(
                            text = transformation.beforeEn,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 17.sp
                        )

                        if (transformation.hasNativeBefore) {
                            ESYText(
                                text = transformation.beforeNative,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }

                // Center Transition Arrow
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Transformation",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                }

                // AFTER Box
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF43A047).copy(alpha = 0.08f),
                    border = BorderStroke(0.8.dp, Color(0xFF43A047).copy(alpha = 0.25f))
                ) {
                    Column(
                        modifier = Modifier.padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(text = "😎", style = MaterialTheme.typography.bodySmall)
                            ESYText(
                                text = "AFTER",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )
                        }

                        ESYText(
                            text = transformation.afterEn,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            lineHeight = 17.sp
                        )

                        if (transformation.hasNativeAfter) {
                            ESYText(
                                text = transformation.afterNative,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF2E7D32),
                                lineHeight = 15.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 3. CONNECTED ACTION JOURNEY MAP (Main Feature)
// -----------------------------------------------------------------------------
@Composable
private fun GoalActionJourneyMap(
    actionNodes: List<GoalActionNode>,
    visualConfig: GoalVisualConfig,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    ESYCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surfaceContainer
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Explore,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    ESYText(
                        text = "ACTION ROADMAP",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                ESYBadge(
                    text = "${actionNodes.size} ACTIONS TO MASTER",
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Timeline Items
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                actionNodes.forEachIndexed { index, node ->
                    ActionNodeTimelineItem(
                        node = node,
                        isLast = index == actionNodes.lastIndex,
                        pathColor = visualConfig.nodeLineColor,
                        onPlayTts = onPlayTts
                    )
                }
            }
        }
    }
}

@Composable
private fun ActionNodeTimelineItem(
    node: GoalActionNode,
    isLast: Boolean,
    pathColor: Color,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        // Left Column: Node Badge & Vertical Timeline Connector Line
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.width(36.dp)
        ) {
            // Numbered Step Badge
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
                    .border(1.5.dp, MaterialTheme.colorScheme.surface, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                ESYText(
                    text = "${node.stepNumber}",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            // Vertical Connecting Path
            if (!isLast) {
                Box(
                    modifier = Modifier
                        .width(2.dp)
                        .fillMaxHeight()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    pathColor.copy(alpha = 0.6f),
                                    pathColor.copy(alpha = 0.25f)
                                )
                            )
                        )
                )
            }
        }

        Spacer(modifier = Modifier.width(10.dp))

        // Right Column: Action Card Content
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(bottom = if (isLast) 0.dp else 16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(0.7.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Action Title Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        ESYText(
                            text = node.emoji,
                            style = MaterialTheme.typography.titleMedium
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            ESYText(
                                text = node.titleEn,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 19.sp
                            )

                            if (node.hasNativeTitle) {
                                ESYText(
                                    text = node.titleNative,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.primary,
                                    lineHeight = 17.sp
                                )
                            }
                        }
                    }

                    // Key Phrase & Pronunciation Audio Box (if phrase is available)
                    if (node.hasKeyPhrase && !node.keyPhraseEn.isNullOrBlank()) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    ESYText(
                                        text = "“${node.keyPhraseEn}”",
                                        style = MaterialTheme.typography.bodySmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        lineHeight = 18.sp
                                    )

                                    if (node.hasNativeKeyPhrase && !node.keyPhraseNative.isNullOrBlank()) {
                                        ESYText(
                                            text = node.keyPhraseNative,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            lineHeight = 15.sp
                                        )
                                    }
                                }

                                IconButton(
                                    onClick = { onPlayTts(node.keyPhraseEn) },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Listen to pronunciation",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 4. DESTINATION & MASTERY SHOWCASE
// -----------------------------------------------------------------------------
@Composable
private fun GoalDestinationCard(
    destination: GoalDestinationSummary,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF2E7D32).copy(alpha = 0.08f)
        ),
        border = BorderStroke(0.8.dp, Color(0xFF2E7D32).copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF2E7D32).copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.EmojiEvents,
                        contentDescription = null,
                        tint = Color(0xFF2E7D32),
                        modifier = Modifier.size(16.dp)
                    )
                }

                Column {
                    ESYText(
                        text = "DESTINATION CAPABILITY",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF2E7D32)
                    )
                    ESYText(
                        text = destination.headline.english,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            if (destination.headline.hasNative) {
                ESYText(
                    text = destination.headline.native,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF2E7D32),
                    lineHeight = 16.sp
                )
            }

            HorizontalDivider(
                color = Color(0xFF2E7D32).copy(alpha = 0.15f),
                thickness = 0.6.dp
            )

            // Capabilities Checklist
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                destination.capabilities.forEach { capability ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp)
                                .clip(CircleShape)
                                .background(Color(0xFF2E7D32).copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = Color(0xFF2E7D32),
                                modifier = Modifier.size(12.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(1.dp)
                        ) {
                            ESYText(
                                text = capability.english,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                lineHeight = 18.sp
                            )

                            if (capability.hasNative) {
                                ESYText(
                                    text = capability.native,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFF2E7D32),
                                    lineHeight = 15.sp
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
// 5. SKILLS RECAP
// -----------------------------------------------------------------------------
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GoalSkillsSummary(
    skills: List<GoalSkillBadge>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ESYText(
            text = "SKILLS APPLIED IN THIS MISSION",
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
                    border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ESYText(text = skill.emoji, style = MaterialTheme.typography.bodyMedium)
                        Column {
                            ESYText(
                                text = skill.labelEn,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (skill.hasNative) {
                                ESYText(
                                    text = skill.labelNative,
                                    style = ESYTheme.learningTypography.caption,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

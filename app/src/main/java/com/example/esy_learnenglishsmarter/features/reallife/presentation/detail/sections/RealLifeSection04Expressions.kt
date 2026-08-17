package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ExpandableLearningDetail
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.LearningVisualCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.chip.ESYBadge
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.HorizontalLearningRail
import com.example.esy_learnenglishsmarter.core.designsystem.component.layout.LazyHorizontalLearningRail
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions.ExpressionCategoryTabUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions.ExpressionItemUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions.RealLifeExpressionUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens

/**
 * REUSABLE REAL-LIFE EXPRESSIONS STUDIO ENGINE (Section 04)
 *
 * Core Concept: SITUATION -> INTENTION -> NATURAL EXPRESSION -> NATIVE COMPREHENSION -> TONE -> AUDIO
 *
 * Structure:
 * 1. ExpressionsHeroSection (Studio Context & Bilingual Orientation)
 * 2. ExpressionsDialogueTrailTracker (Interactive Conversational Discovery Trail)
 * 3. ExpressionsCategoryFilterBar (Horizontal Category Learning Rail)
 * 4. ExpressionLearningCardsRail (Tactile Expression Learning Visual Cards with Tone & Intention)
 * 5. ExpressionsCrossSectionBridge (Visual Progression Anchor)
 */
@Composable
fun RealLifeExpressionsSection(
    uiModel: RealLifeExpressionUiModel,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryKey by remember { mutableStateOf("ALL") }
    var searchQuery by remember { mutableStateOf("") }
    var discoveredExpressionsSet by remember { mutableStateOf(setOf<String>()) }

    // Filter expressions dynamically based on category and search query
    val filteredExpressions = remember(selectedCategoryKey, searchQuery, uiModel.expressions) {
        uiModel.expressions.filter { expr ->
            val matchesCategory = (selectedCategoryKey == "ALL" || expr.categoryKey.equals(selectedCategoryKey, ignoreCase = true))
            val matchesSearch = searchQuery.isBlank() ||
                expr.expressionEn.contains(searchQuery, ignoreCase = true) ||
                expr.expressionNative.contains(searchQuery, ignoreCase = true) ||
                expr.intentEn.contains(searchQuery, ignoreCase = true) ||
                expr.contextNote.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall),
        verticalArrangement = Arrangement.spacedBy(RealLifeVisualTokens.Dimensions.verticalSectionSpacing)
    ) {
        // 1. EXPRESSIONS STUDIO HERO
        ExpressionsHeroSection(uiModel = uiModel)

        // 2. CONVERSATIONAL DISCOVERY TRAIL TRACKER
        ExpressionsDialogueTrailTracker(
            totalCount = uiModel.totalCount,
            discoveredCount = discoveredExpressionsSet.size
        )

        // 3. CATEGORY & SEARCH NAVIGATION (Horizontal Rail for 180dp+ category cards)
        ExpressionsCategoryFilterBar(
            categories = uiModel.categories,
            selectedCategoryKey = selectedCategoryKey,
            onSelectCategory = { selectedCategoryKey = it },
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            isSearchRecommended = uiModel.isSearchRecommended
        )

        // 4. INTERACTIVE EXPRESSION LEARNING OBJECTS
        if (filteredExpressions.isEmpty()) {
            EmptyExpressionSearchState(searchQuery = searchQuery)
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(RealLifeVisualTokens.Dimensions.visualItemSpacingSmall)
            ) {
                // Learning Section Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ESYText(text = "💬", style = ESYTheme.learningTypography.body)
                    ESYText(
                        text = "PRACTICE EXPRESSIONS",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Vertical-First Learning Stack for expressions
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    filteredExpressions.forEach { expr ->
                        val isDiscovered = discoveredExpressionsSet.contains(expr.id)
                        ExpressionLearningCard(
                            expr = expr,
                            nativeLanguageCode = uiModel.nativeLanguageCode,
                            isDiscovered = isDiscovered,
                            onToggleDiscovered = {
                                discoveredExpressionsSet = if (isDiscovered) {
                                    discoveredExpressionsSet - expr.id
                                } else {
                                    discoveredExpressionsSet + expr.id
                                }
                            },
                            onPlayTts = onPlayTts
                        )
                    }
                }
            }
        }

        // 5. CROSS-SECTION LEARNING BRIDGE
        ExpressionsCrossSectionBridge()
    }
}

/**
 * Standard integration entry point for RealLifeScenarioDetailScreen
 */
@Composable
fun SectionExpressions(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val uiModel = RealLifeExpressionUiModel.from(scenario, nativeLanguageCode)
    RealLifeExpressionsSection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

@Composable
fun SectionExpressions(
    content: RealLifeScenarioContent,
    langCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val intro = content.situationIntro
    val dummyDomain = RealLifeScenarioDomain(
        id = "scenario_expressions",
        title = intro.title,
        subtitle = intro.description.take(100),
        category = "Real-Life Practice",
        difficulty = "All Levels",
        estimatedMinutes = 20,
        iconName = "chat",
        sortOrder = 4,
        content = content
    )
    val uiModel = RealLifeExpressionUiModel.from(dummyDomain, langCode)
    RealLifeExpressionsSection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

/**
 * Overloads for SectionUsefulExpressions
 */
@Composable
fun SectionUsefulExpressions(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    SectionExpressions(scenario = scenario, nativeLanguageCode = nativeLanguageCode, onPlayTts = onPlayTts)
}

@Composable
fun SectionUsefulExpressions(
    content: RealLifeScenarioContent,
    langCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    SectionExpressions(content = content, langCode = langCode, onPlayTts = onPlayTts)
}

// -----------------------------------------------------------------------------
// 1. EXPRESSIONS HERO SECTION
// -----------------------------------------------------------------------------
@Composable
private fun ExpressionsHeroSection(
    uiModel: RealLifeExpressionUiModel,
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
                text = "STAGE 04 • EXPRESSIONS STUDIO",
                containerColor = MaterialTheme.colorScheme.primaryContainer,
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
                    style = ESYTheme.learningTypography.caption,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        ESYText(
            text = uiModel.heroTitleEn,
            style = ESYTheme.learningTypography.sectionTitle,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        if (uiModel.hasNativeHeroTitle) {
            val isArabic = uiModel.nativeLanguageCode == "ar"
            CompositionLocalProvider(
                LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
            ) {
                ESYText(
                    text = uiModel.heroTitleNative,
                    style = ESYTheme.learningTypography.explanation,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.standardCardCornerRadius),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer
            ),
            border = BorderStroke(1.dp, uiModel.visualConfig.studioThemeColor.copy(alpha = 0.3f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(RealLifeVisualTokens.Dimensions.cardPaddingStandard),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Brush.linearGradient(uiModel.visualConfig.gradientColors)),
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
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ESYText(
                        text = uiModel.heroSubtitleEn,
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (uiModel.hasNativeHeroSubtitle) {
                        val isArabic = uiModel.nativeLanguageCode == "ar"
                        CompositionLocalProvider(
                            LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                        ) {
                            ESYText(
                                text = uiModel.heroSubtitleNative,
                                style = ESYTheme.learningTypography.explanation,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 2. CONVERSATIONAL DISCOVERY TRAIL TRACKER (Spacious & Breathable)
// -----------------------------------------------------------------------------
@Composable
private fun ExpressionsDialogueTrailTracker(
    totalCount: Int,
    discoveredCount: Int,
    modifier: Modifier = Modifier
) {
    if (totalCount <= 0) return

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerHigh,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ESYText(text = "💬", style = ESYTheme.learningTypography.body)
                    ESYText(
                        text = "CONVERSATION TRAIL",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                ESYText(
                    text = "$discoveredCount of $totalCount explored",
                    style = ESYTheme.learningTypography.label,
                    fontWeight = FontWeight.Bold,
                    color = if (discoveredCount == totalCount && totalCount > 0) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary
                )
            }

            // Segmented Dialogue Trail Dots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val clampedCount = minOf(totalCount, 16)
                for (i in 0 until clampedCount) {
                    val isSegmentFilled = i < discoveredCount
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(
                                if (isSegmentFilled) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.surfaceContainerHighest
                            )
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 3. CATEGORY & SEARCH NAVIGATION BAR (Strictly Single-Line Categories)
// -----------------------------------------------------------------------------
@Composable
private fun ExpressionsCategoryFilterBar(
    categories: List<ExpressionCategoryTabUiModel>,
    selectedCategoryKey: String,
    onSelectCategory: (String) -> Unit,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    isSearchRecommended: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = {
                ESYText(
                    text = "Search expression, meaning, or intent...",
                    style = ESYTheme.learningTypography.body,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            },
            trailingIcon = {
                if (searchQuery.isNotBlank()) {
                    IconButton(onClick = { onSearchQueryChange("") }) {
                        Icon(
                            imageVector = Icons.Default.Clear,
                            contentDescription = "Clear search",
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
            )
        )

        // Horizontal Category Learning Rail with Strictly 1-Line Chips
        if (categories.size > 1) {
            HorizontalLearningRail(
                itemSpacing = 8.dp,
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 2.dp)
            ) {
                categories.forEach { cat ->
                    val isSelected = cat.key.equals(selectedCategoryKey, ignoreCase = true)
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                        border = BorderStroke(
                            1.dp,
                            if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
                        ),
                        modifier = Modifier
                            .height(42.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { onSelectCategory(cat.key) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ESYText(text = cat.emoji, style = ESYTheme.learningTypography.caption)
                            ESYText(
                                text = cat.titleEn,
                                style = ESYTheme.learningTypography.label,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                maxLines = 1,
                                softWrap = false,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 4. EXPRESSION LEARNING CARD (Contextual Learning Object)
// -----------------------------------------------------------------------------
@Composable
private fun ExpressionLearningCard(
    expr: ExpressionItemUiModel,
    nativeLanguageCode: String,
    isDiscovered: Boolean,
    onToggleDiscovered: () -> Unit,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val isArabic = nativeLanguageCode == "ar"

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.largeCardCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        border = BorderStroke(
            1.dp,
            if (isDiscovered) Color(0xFF2E7D32).copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(RealLifeVisualTokens.Dimensions.cardPaddingStandard),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top Bar: Intention Visual + Tone Badge + Category Tag + Discovery Check Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = expr.intentEmoji,
                            style = MaterialTheme.typography.titleSmall
                        )
                    }

                    // Semantic Tone Badge
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = expr.toneVisual.containerColor
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(
                                text = expr.toneVisual.emoji,
                                style = ESYTheme.learningTypography.metadata
                            )
                            ESYText(
                                text = expr.toneVisual.label,
                                style = ESYTheme.learningTypography.metadata,
                                fontWeight = FontWeight.Bold,
                                color = expr.toneVisual.contentColor
                            )
                        }
                    }

                    // Category Tag
                    ESYBadge(
                        text = expr.categoryTitleEn,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Discovered Checkmark Toggle (48dp touch target)
                Surface(
                    shape = CircleShape,
                    color = if (isDiscovered) Color(0xFF2E7D32).copy(alpha = 0.15f) else MaterialTheme.colorScheme.surfaceContainerHigh,
                    modifier = Modifier
                        .size(RealLifeVisualTokens.Dimensions.minTouchTargetSize)
                        .clip(CircleShape)
                        .clickable(onClick = onToggleDiscovered)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (isDiscovered) Icons.Default.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = "Mark expression as explored",
                            tint = if (isDiscovered) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            // Intention Visual Block: "YOUR INTENTION"
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ESYText(text = "🎯", style = ESYTheme.learningTypography.metadata)
                        ESYText(
                            text = "YOUR INTENTION",
                            style = ESYTheme.learningTypography.metadata,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    ESYText(
                        text = expr.intentEn,
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (expr.hasNativeIntent) {
                        CompositionLocalProvider(
                            LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                        ) {
                            ESYText(
                                text = expr.intentNative,
                                style = ESYTheme.learningTypography.explanation,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                            )
                        }
                    }
                }
            }

            // Primary Speech Bubble: Natural English Expression + Native Translation Anchor
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(text = "💬", style = ESYTheme.learningTypography.metadata)
                            ESYText(
                                text = "SAY IT LIKE THIS",
                                style = ESYTheme.learningTypography.metadata,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        // Pronounce Button
                        IconButton(
                            onClick = { onPlayTts(expr.expressionEn) },
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                contentDescription = "Listen to expression",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    // Dominant English Expression (ExtraBold, 100% Opacity)
                    ESYText(
                        text = "“${expr.expressionEn}”",
                        style = ESYTheme.learningTypography.expression,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (expr.hasNativeExpression) {
                        CompositionLocalProvider(
                            LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                        ) {
                            ESYText(
                                text = expr.expressionNative,
                                style = ESYTheme.learningTypography.explanation,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                            )
                        }
                    }
                }
            }

            // Context Notes / Cultural Tips (Progressive Disclosure)
            if (expr.contextNote.isNotBlank()) {
                ExpandableLearningDetail(
                    title = "💡 Context & Nuance",
                    initiallyExpanded = false
                ) {
                    ESYText(
                        text = expr.contextNote,
                        style = ESYTheme.learningTypography.explanation,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Word Pronunciation Action Strip (Tactile >= 48dp)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(RealLifeVisualTokens.Dimensions.minTouchTargetSize)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onPlayTts(expr.expressionEn) },
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = "Listen to expression",
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    ESYText(
                        text = "Listen & Repeat",
                        style = ESYTheme.learningTypography.label,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 5. CROSS-SECTION LEARNING BRIDGE
// -----------------------------------------------------------------------------
@Composable
private fun ExpressionsCrossSectionBridge(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.standardCardCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(RealLifeVisualTokens.Dimensions.cardPaddingStandard),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                ESYText(text = "🚀", style = ESYTheme.learningTypography.body)
                ESYText(
                    text = "NEXT IN YOUR REAL-LIFE JOURNEY",
                    style = ESYTheme.learningTypography.metadata,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            // Progression Steps
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ESYBadge(
                    text = "💬 04 Expressions",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                ESYBadge(
                    text = "🧩 05 Patterns",
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                ESYBadge(
                    text = "🛠️ 06 Build",
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun EmptyExpressionSearchState(searchQuery: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            ESYText(text = "🔍", style = ESYTheme.learningTypography.sectionTitle)
            ESYText(
                text = "No expressions matching \"$searchQuery\"",
                style = ESYTheme.learningTypography.body,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            ESYText(
                text = "Try searching with a different keyword or choose another category.",
                style = ESYTheme.learningTypography.explanation,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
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
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternAnatomyChunkUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternCategoryTabUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternItemUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternSegment
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.PatternVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.RealLifePatternUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain

/**
 * Section 05 — Sentence Pattern Lab (Benchmark).
 */
@Composable
fun SectionPatterns(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit
) {
    val uiModel = remember(scenario.id, nativeLanguageCode) {
        RealLifePatternUiModel.from(scenario, nativeLanguageCode)
    }
    RealLifePatternsSection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

/**
 * REUSABLE SENTENCE PATTERN LAB ENGINE (Section 05 Benchmark).
 *
 * Core Principle:
 * "NEVER SHRINK TO FIT. PRESERVE VISUAL STANDARD. WHEN CONTENT GROWS, SCROLL."
 *
 * Architecture:
 * 1. PatternLabHeroSection (Section Context & Bilingual Orientation)
 * 2. PatternStructureProgressTracker (Visual Mastery Progress)
 * 3. PatternCategoryFilterBar (Semantic Category Chips & Scalable Search)
 * 4. PatternLearningCardsList:
 *    - Intent Card ("What do you want to say?")
 *    - Complete Primary Sentence (with interactive Anatomy highlight)
 *    - Sentence Anatomy Visual Rail (HorizontalLearningRail + Large tactile cards)
 *    - Formula Segments Rail
 *    - Change the Slot Variations
 *    - One Pattern -> Many Sentences
 *    - Expandable "Why This Pattern Works" Micro-Notes
 * 5. PatternRememberTakeawayCard (Core Learning Anchor)
 */
@Composable
fun RealLifePatternsSection(
    uiModel: RealLifePatternUiModel,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryKey by remember { mutableStateOf("ALL") }
    var searchQuery by remember { mutableStateOf("") }
    var exploredPatternsSet by remember { mutableStateOf(setOf<String>()) }

    val filteredPatterns = remember(selectedCategoryKey, searchQuery, uiModel.patterns) {
        uiModel.patterns.filter { pat ->
            val matchesCategory = (selectedCategoryKey == "ALL" || pat.categoryKey.equals(selectedCategoryKey, ignoreCase = true))
            val matchesSearch = searchQuery.isBlank() ||
                pat.formula.contains(searchQuery, ignoreCase = true) ||
                pat.primarySentenceEn.contains(searchQuery, ignoreCase = true) ||
                pat.primarySentenceNative.contains(searchQuery, ignoreCase = true) ||
                pat.explanationEn.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall),
        verticalArrangement = Arrangement.spacedBy(RealLifeVisualTokens.Dimensions.verticalSectionSpacing)
    ) {
        // 1. PATTERN LAB HERO
        PatternLabHeroSection(uiModel = uiModel)

        // 2. BUILDING BLOCK PROGRESS TRACKER
        PatternStructureProgressTracker(
            totalCount = uiModel.totalCount,
            exploredCount = exploredPatternsSet.size
        )

        // 3. CATEGORY & SEARCH NAVIGATION BAR
        PatternCategoryFilterBar(
            categories = uiModel.categories,
            selectedCategoryKey = selectedCategoryKey,
            onSelectCategory = { selectedCategoryKey = it },
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            isSearchRecommended = uiModel.isSearchRecommended
        )

        // 4. INTERACTIVE PATTERN LAB CARDS (WITH SENTENCE ANATOMY RAIL)
        if (filteredPatterns.isEmpty()) {
            EmptyPatternSearchState(searchQuery = searchQuery)
        } else {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(RealLifeVisualTokens.Dimensions.verticalSectionSpacing)
            ) {
                filteredPatterns.forEach { pattern ->
                    val isExplored = exploredPatternsSet.contains(pattern.id)
                    PatternLearningCard(
                        pattern = pattern,
                        isExplored = isExplored,
                        nativeLanguageCode = uiModel.nativeLanguageCode,
                        onToggleExplored = {
                            exploredPatternsSet = if (isExplored) {
                                exploredPatternsSet - pattern.id
                            } else {
                                exploredPatternsSet + pattern.id
                            }
                        },
                        onPlayTts = onPlayTts
                    )
                }
            }
        }

        // 5. REMEMBER THE PATTERN TAKEAWAY
        PatternRememberTakeawayCard(
            takeawayEn = uiModel.rememberTakeawayEn,
            takeawayNative = uiModel.rememberTakeawayNative,
            hasNativeTakeaway = uiModel.hasNativeTakeaway
        )
    }
}

// -----------------------------------------------------------------------------
// 1. HERO SECTION
// -----------------------------------------------------------------------------
@Composable
private fun PatternLabHeroSection(
    uiModel: RealLifePatternUiModel,
    modifier: Modifier = Modifier
) {
    ESYCard(modifier = modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = uiModel.visualConfig.primaryEmoji,
                            style = ESYTheme.learningTypography.sectionTitle
                        )
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        ESYText(
                            text = "SECTION 05 • PATTERN LAB",
                            style = ESYTheme.learningTypography.metadata,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        ESYText(
                            text = uiModel.heroTitleEn,
                            style = ESYTheme.learningTypography.sectionTitle,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (uiModel.hasNativeHeroTitle) {
                            ESYText(
                                text = uiModel.heroTitleNative,
                                style = ESYTheme.learningTypography.explanation,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            if (uiModel.hasNativeHeroSubtitle) {
                Spacer(modifier = Modifier.height(2.dp))
                ESYText(
                    text = uiModel.heroSubtitleNative,
                    style = ESYTheme.learningTypography.explanation,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 2. STRUCTURE PROGRESS TRACKER
// -----------------------------------------------------------------------------
@Composable
private fun PatternStructureProgressTracker(
    totalCount: Int,
    exploredCount: Int,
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
                    ESYText(text = "🧩", style = ESYTheme.learningTypography.body)
                    ESYText(
                        text = "PATTERN LAB MASTERY",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                ESYText(
                    text = "$exploredCount of $totalCount explored",
                    style = ESYTheme.learningTypography.label,
                    fontWeight = FontWeight.Bold,
                    color = if (exploredCount == totalCount && totalCount > 0) RealLifeVisualTokens.Colors.successGreen else MaterialTheme.colorScheme.primary
                )
            }

            // Segmented Progress Blocks
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val clampedCount = minOf(totalCount, 16)
                for (i in 0 until clampedCount) {
                    val isSegmentFilled = i < exploredCount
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
// 3. CATEGORY & SEARCH NAVIGATION BAR (Strictly Single-Line)
// -----------------------------------------------------------------------------
@Composable
private fun PatternCategoryFilterBar(
    categories: List<PatternCategoryTabUiModel>,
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
                    text = "Search pattern formula or sentence...",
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

        // Strictly Single-Line Category Rail
        if (categories.size > 1) {
            HorizontalLearningRail(
                itemSpacing = 8.dp,
                contentPadding = PaddingValues(horizontal = 2.dp)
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
// 4. PATTERN LEARNING CARD (5-Level Clear Visual Hierarchy)
// -----------------------------------------------------------------------------
@Composable
private fun PatternLearningCard(
    pattern: PatternItemUiModel,
    isExplored: Boolean,
    nativeLanguageCode: String,
    onToggleExplored: () -> Unit,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedAnatomyIndex by remember { mutableIntStateOf(-1) }
    val isArabic = nativeLanguageCode == "ar"

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.largeCardCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceContainer
        ),
        border = BorderStroke(
            1.dp,
            if (isExplored) RealLifeVisualTokens.Colors.successGreen.copy(alpha = 0.4f)
            else MaterialTheme.colorScheme.outline.copy(alpha = 0.18f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(RealLifeVisualTokens.Dimensions.cardPaddingStandard),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Bar: Category + Checkmark
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = pattern.slotVisualEmoji,
                            style = ESYTheme.learningTypography.caption
                        )
                    }

                    ESYBadge(
                        text = pattern.categoryTitleEn,
                        containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                        contentColor = MaterialTheme.colorScheme.primary
                    )
                }

                IconButton(
                    onClick = onToggleExplored,
                    modifier = Modifier.size(36.dp)
                ) {
                    Icon(
                        imageVector = if (isExplored) Icons.Default.CheckCircle else Icons.Outlined.CheckCircle,
                        contentDescription = "Mark as explored",
                        tint = if (isExplored) RealLifeVisualTokens.Colors.successGreen else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            // LEVEL 1: PATTERN FORMULA HEADER (Visually Dominant)
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ESYText(text = "🧩", style = ESYTheme.learningTypography.metadata)
                        ESYText(
                            text = "PATTERN FORMULA",
                            style = ESYTheme.learningTypography.metadata,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    ESYText(
                        text = pattern.formula,
                        style = ESYTheme.learningTypography.dominantSentence,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // LEVEL 2: WHAT IT MEANS / WHEN TO USE
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        ESYText(text = "🎯", style = ESYTheme.learningTypography.metadata)
                        ESYText(
                            text = "WHEN TO USE",
                            style = ESYTheme.learningTypography.metadata,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    ESYText(
                        text = pattern.intentEn,
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (pattern.hasNativeIntent) {
                        CompositionLocalProvider(
                            LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                        ) {
                            ESYText(
                                text = pattern.intentNative,
                                style = ESYTheme.learningTypography.explanation,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                            )
                        }
                    }
                }
            }

            // LEVEL 3: EXAMPLE SENTENCE (With Pronunciation & Tap-to-Highlight)
            val selectedChunk = pattern.anatomyChunks.getOrNull(selectedAnatomyIndex)
            val highlightRange = if (selectedChunk != null) pattern.findHighlightRange(selectedChunk) else null

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(
                    1.dp,
                    if (selectedAnatomyIndex >= 0) RealLifeVisualTokens.Colors.activeBorderColor
                    else MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(text = "💬", style = ESYTheme.learningTypography.metadata)
                            ESYText(
                                text = "EXAMPLE IN REAL LIFE",
                                style = ESYTheme.learningTypography.metadata,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        val annotatedSentence = buildAnnotatedSentence(
                            fullSentence = pattern.primarySentenceEn,
                            highlightRange = highlightRange,
                            highlightColor = MaterialTheme.colorScheme.primary
                        )

                        ESYText(
                            text = "“${annotatedSentence.text}”",
                            style = ESYTheme.learningTypography.targetEnglish,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (pattern.hasNativeSentence) {
                            CompositionLocalProvider(
                                LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                            ) {
                                ESYText(
                                    text = pattern.primarySentenceNative,
                                    style = ESYTheme.learningTypography.explanation,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.primary,
                                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                                )
                            }
                        }
                    }

                    IconButton(
                        onClick = { onPlayTts(pattern.primarySentenceEn) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                            contentDescription = "Listen to sentence",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }

            // LEVEL 4: 🔍 SENTENCE ANATOMY (Components & Roles Breakdown)
            if (pattern.hasAnatomy) {
                SentenceAnatomyVisualRail(
                    pattern = pattern,
                    selectedIndex = selectedAnatomyIndex,
                    nativeLanguageCode = nativeLanguageCode,
                    onSelectChunk = { index ->
                        selectedAnatomyIndex = if (selectedAnatomyIndex == index) -1 else index
                    }
                )
            }

            // LEVEL 5: INTERACTION & PRACTICE (Formula + Slot Swap + Variations)
            // 5a. The Reusable Formula (Building Blocks)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ESYText(text = "🧩", style = ESYTheme.learningTypography.metadata)
                    ESYText(
                        text = "THE REUSABLE FORMULA",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Formula Segments Flow Rail
                HorizontalLearningRail(
                    modifier = Modifier.fillMaxWidth(),
                    itemSpacing = 8.dp,
                    contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp)
                ) {
                    pattern.segments.forEach { segment ->
                        FormulaSegmentBadge(segment = segment)
                    }
                }
            }

            // 5b. 🔄 CHANGE THE SLOT (Slot Swap Variations)
            if (pattern.slotReplacements.isNotEmpty()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.15f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(text = "🔄", style = ESYTheme.learningTypography.metadata)
                            ESYText(
                                text = "SWAP THE SLOT WITH REAL-LIFE OPTIONS",
                                style = ESYTheme.learningTypography.metadata,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        HorizontalLearningRail(
                            itemSpacing = 8.dp,
                            contentPadding = PaddingValues(horizontal = 0.dp, vertical = 2.dp)
                        ) {
                            pattern.slotReplacements.forEach { replacement ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerHigh,
                                    border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        ESYText(text = replacement.emoji, style = ESYTheme.learningTypography.caption)
                                        ESYText(
                                            text = replacement.label,
                                            style = ESYTheme.learningTypography.label,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 5c. 🌎 ONE PATTERN -> MANY SENTENCES (Variations)
            if (pattern.hasMultipleVariations) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.12f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            ESYText(text = "✨", style = ESYTheme.learningTypography.metadata)
                            ESYText(
                                text = "ONE PATTERN → MANY SENTENCES",
                                style = ESYTheme.learningTypography.metadata,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        pattern.variations.forEach { variation ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    ESYText(
                                        text = "• ${variation.textEn}",
                                        style = ESYTheme.learningTypography.body,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (variation.hasNativeText) {
                                        CompositionLocalProvider(
                                            LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                                        ) {
                                            ESYText(
                                                text = "   ${variation.textNative}",
                                                style = ESYTheme.learningTypography.explanation,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                                            )
                                        }
                                    }
                                }

                                IconButton(
                                    onClick = { onPlayTts(variation.textEn) },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                        contentDescription = "Listen to variation",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5d. 🧠 WHY THIS PATTERN WORKS (Progressive Disclosure Micro-Card)
            if (pattern.hasWhyItWorks) {
                ExpandableLearningDetail(
                    title = "WHY THIS PATTERN WORKS",
                    icon = Icons.Default.Psychology,
                    initiallyExpanded = false
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        ESYText(
                            text = pattern.whyItWorksEn,
                            style = ESYTheme.learningTypography.body,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (pattern.hasNativeWhyItWorks) {
                            CompositionLocalProvider(
                                LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                            ) {
                                ESYText(
                                    text = pattern.whyItWorksNative,
                                    style = ESYTheme.learningTypography.explanation,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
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
// 5. SENTENCE ANATOMY VISUAL RAIL (BENCHMARK IMPLEMENTATION)
// -----------------------------------------------------------------------------
@Composable
private fun SentenceAnatomyVisualRail(
    pattern: PatternItemUiModel,
    selectedIndex: Int,
    nativeLanguageCode: String,
    onSelectChunk: (Int) -> Unit
) {
    val (headerEn, headerNative) = PatternLocalizationResolver.resolveAnatomyHeader(nativeLanguageCode)
    val helperText = PatternLocalizationResolver.resolveAnatomyInstruction(nativeLanguageCode)

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Header Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ESYText(text = "🔍", style = ESYTheme.learningTypography.metadata)
                    Column {
                        ESYText(
                            text = headerEn,
                            style = ESYTheme.learningTypography.metadata,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        if (headerNative.isNotBlank() && headerNative != headerEn) {
                            ESYText(
                                text = headerNative,
                                style = ESYTheme.learningTypography.caption,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                ESYBadge(
                    text = "${pattern.anatomyChunks.size} PARTS",
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            }

            // Helper hint
            ESYText(
                text = helperText,
                style = ESYTheme.learningTypography.caption,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 14.dp)
            )

            // Vertical Learning Stack for Sentence Anatomy Cards (Preserving Tap Highlight)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pattern.anatomyChunks.forEachIndexed { index, chunk ->
                    val isSelected = index == selectedIndex
                    SentenceAnatomyCard(
                        chunk = chunk,
                        isSelected = isSelected,
                        nativeLanguageCode = nativeLanguageCode,
                        onClick = { onSelectChunk(index) },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
private fun SentenceAnatomyCard(
    chunk: PatternAnatomyChunkUiModel,
    isSelected: Boolean,
    nativeLanguageCode: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isArabic = nativeLanguageCode == "ar"
    val (iconEmoji, roleColor, containerBg) = PatternVisualConfig.resolveAnatomyRoleVisual(
        chunk.roleEn,
        chunk.isFixed
    )

    LearningVisualCard(
        isSelected = isSelected,
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        minWidth = 0.dp,
        containerColor = if (isSelected) containerBg else MaterialTheme.colorScheme.surfaceContainerHigh,
        activeBorderColor = roleColor,
        inactiveBorderColor = if (chunk.isFixed) MaterialTheme.colorScheme.outline.copy(alpha = 0.2f) else roleColor.copy(alpha = 0.4f),
        contentPadding = 14.dp,
        contentDescription = "Anatomy part: ${chunk.text}, role: ${chunk.roleEn}"
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Role Badge Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ESYText(
                        text = iconEmoji,
                        style = ESYTheme.learningTypography.metadata
                    )
                    ESYText(
                        text = if (chunk.isFixed) "FIXED FRAME" else "SLOT",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = roleColor
                    )
                }

                if (isSelected) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = "Active",
                        tint = roleColor,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Target English Chunk (Large, dominant, high-contrast)
            ESYText(
                text = chunk.text,
                style = ESYTheme.learningTypography.targetEnglish,
                fontWeight = FontWeight.ExtraBold,
                color = if (isSelected) roleColor else MaterialTheme.colorScheme.onSurface
            )

            // Semantic Role Title (English)
            ESYText(
                text = chunk.roleEn,
                style = ESYTheme.learningTypography.label,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Native Role Support (Arabic RTL safe)
            if (chunk.hasNativeRole) {
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    ESYText(
                        text = chunk.roleNative,
                        style = ESYTheme.learningTypography.caption,
                        color = roleColor,
                        textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                    )
                }
            }

            // Native Explanation note
            if (chunk.hasNativeExplanation) {
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    ESYText(
                        text = chunk.explanationNative,
                        style = ESYTheme.learningTypography.explanation,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 6. FORMULA SEGMENT BADGE
// -----------------------------------------------------------------------------
@Composable
private fun FormulaSegmentBadge(segment: PatternSegment) {
    if (segment.isFixed) {
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
            border = BorderStroke(0.8.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.2f))
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                ESYText(
                    text = segment.text,
                    style = ESYTheme.learningTypography.body,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                ESYText(
                    text = "FIXED",
                    style = ESYTheme.learningTypography.metadata,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            }
        }
    } else {
        // Variable Changeable Slot
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (segment.slotEmoji != null) {
                        ESYText(text = segment.slotEmoji, style = ESYTheme.learningTypography.caption)
                    }
                    ESYText(
                        text = segment.text,
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                ESYText(
                    text = "CHANGEABLE SLOT",
                    style = ESYTheme.learningTypography.metadata,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

// -----------------------------------------------------------------------------
// 7. REMEMBER THE PATTERN TAKEAWAY CARD
// -----------------------------------------------------------------------------
@Composable
private fun PatternRememberTakeawayCard(
    takeawayEn: String,
    takeawayNative: String,
    hasNativeTakeaway: Boolean,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(RealLifeVisualTokens.Dimensions.standardCardCornerRadius),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.3f))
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
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(22.dp)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                ESYText(
                    text = "💡 REMEMBER THE PATTERN",
                    style = ESYTheme.learningTypography.metadata,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                ESYText(
                    text = takeawayEn,
                    style = ESYTheme.learningTypography.body,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (hasNativeTakeaway) {
                    ESYText(
                        text = takeawayNative,
                        style = ESYTheme.learningTypography.explanation,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyPatternSearchState(searchQuery: String) {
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
                text = "No patterns matching \"$searchQuery\"",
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

private fun buildAnnotatedSentence(
    fullSentence: String,
    highlightRange: IntRange?,
    highlightColor: Color
): AnnotatedString {
    return buildAnnotatedString {
        append(fullSentence)
        if (highlightRange != null && highlightRange.first >= 0 && highlightRange.last < fullSentence.length) {
            addStyle(
                style = SpanStyle(
                    color = highlightColor,
                    fontWeight = FontWeight.ExtraBold
                ),
                start = highlightRange.first,
                end = highlightRange.last + 1
            )
        }
    }
}

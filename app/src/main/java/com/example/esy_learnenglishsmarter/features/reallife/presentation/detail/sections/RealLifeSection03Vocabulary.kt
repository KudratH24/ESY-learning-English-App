package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sections

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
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
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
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
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.RealLifeVocabularyUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.VocabularyCategoryTabUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.VocabularyWordUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens

/**
 * REUSABLE CONTEXTUAL VOCABULARY PLAYGROUND ENGINE (Section 03)
 *
 * Core Concept: VISUAL DISCOVERY & REAL-LIFE CONTEXT (Not flat list compression)
 *
 * Structure:
 * 1. VocabularyHeroSection (Discovery Context & Bilingual Orientation)
 * 2. VocabularyDiscoveryProgressTracker (Interactive Learned/Discovered Progress)
 * 3. VocabularyCategoryFilterBar (Horizontal Category Learning Rail)
 * 4. VocabularyLearningCardsRail / List (Tactile Learning Visual Cards with Highlighting & Audio)
 * 5. VocabularyCrossSectionBridge (Visual Progression Anchor)
 */
@Composable
fun RealLifeVocabularySection(
    uiModel: RealLifeVocabularyUiModel,
    onPlayTts: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategoryKey by remember { mutableStateOf("ALL") }
    var searchQuery by remember { mutableStateOf("") }
    var discoveredWordsSet by remember { mutableStateOf(setOf<String>()) }

    // Filter words dynamically based on category and search query
    val filteredWords = remember(selectedCategoryKey, searchQuery, uiModel.words) {
        uiModel.words.filter { word ->
            val matchesCategory = (selectedCategoryKey == "ALL" || word.categoryKey.equals(selectedCategoryKey, ignoreCase = true))
            val matchesSearch = searchQuery.isBlank() ||
                word.word.contains(searchQuery, ignoreCase = true) ||
                word.meaningEn.contains(searchQuery, ignoreCase = true) ||
                word.meaningNative.contains(searchQuery, ignoreCase = true)
            matchesCategory && matchesSearch
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = ESYTheme.dimensions.spacingSmall),
        verticalArrangement = Arrangement.spacedBy(RealLifeVisualTokens.Dimensions.verticalSectionSpacing)
    ) {
        // 1. DISCOVERY HERO
        VocabularyHeroSection(uiModel = uiModel)

        // 2. DISCOVERY PROGRESS TRACKER
        VocabularyDiscoveryProgressTracker(
            totalWords = uiModel.totalWordCount,
            discoveredCount = discoveredWordsSet.size
        )

        // 3. CATEGORY & SEARCH NAVIGATION (Horizontal Rail for 180dp+ category cards)
        VocabularyCategoryFilterBar(
            categories = uiModel.categories,
            selectedCategoryKey = selectedCategoryKey,
            onSelectCategory = { selectedCategoryKey = it },
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            isSearchRecommended = uiModel.isSearchRecommended
        )

        // 4. INTERACTIVE VOCABULARY LEARNING OBJECTS
        if (filteredWords.isEmpty()) {
            EmptySearchState(searchQuery = searchQuery)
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
                    ESYText(text = "📚", style = ESYTheme.learningTypography.body)
                    ESYText(
                        text = "EXPLORE WORDS",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Vertical-First Learning Stack for vocabulary words
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    filteredWords.forEach { word ->
                        val isDiscovered = discoveredWordsSet.contains(word.id)
                        VocabularyLearningCard(
                            word = word,
                            nativeLanguageCode = uiModel.nativeLanguageCode,
                            isDiscovered = isDiscovered,
                            onToggleDiscovered = {
                                discoveredWordsSet = if (isDiscovered) {
                                    discoveredWordsSet - word.id
                                } else {
                                    discoveredWordsSet + word.id
                                }
                            },
                            onPlayTts = onPlayTts
                        )
                    }
                }
            }
        }

        // 5. CROSS-SECTION LEARNING BRIDGE
        VocabularyCrossSectionBridge()
    }
}

/**
 * Standard integration entry point for RealLifeScenarioDetailScreen
 */
@Composable
fun SectionVocabulary(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val uiModel = RealLifeVocabularyUiModel.from(scenario, nativeLanguageCode)
    RealLifeVocabularySection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

@Composable
fun SectionVocabulary(
    content: RealLifeScenarioContent,
    langCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    SectionEssentialVocabulary(content = content, langCode = langCode, onPlayTts = onPlayTts)
}

/**
 * Overloads for SectionEssentialVocabulary
 */
@Composable
fun SectionEssentialVocabulary(
    scenario: RealLifeScenarioDomain,
    nativeLanguageCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    SectionVocabulary(scenario = scenario, nativeLanguageCode = nativeLanguageCode, onPlayTts = onPlayTts)
}

@Composable
fun SectionEssentialVocabulary(
    content: RealLifeScenarioContent,
    langCode: String = "bn",
    onPlayTts: (String) -> Unit = {}
) {
    val intro = content.situationIntro
    val dummyDomain = RealLifeScenarioDomain(
        id = "scenario_vocab",
        title = intro.title,
        subtitle = intro.description.take(100),
        category = "Real-Life Practice",
        difficulty = "All Levels",
        estimatedMinutes = 20,
        iconName = "place",
        sortOrder = 3,
        content = content
    )
    val uiModel = RealLifeVocabularyUiModel.from(dummyDomain, langCode)
    RealLifeVocabularySection(
        uiModel = uiModel,
        onPlayTts = onPlayTts
    )
}

// -----------------------------------------------------------------------------
// 1. VOCABULARY HERO SECTION
// -----------------------------------------------------------------------------
@Composable
private fun VocabularyHeroSection(
    uiModel: RealLifeVocabularyUiModel,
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
                text = "STAGE 03 • VOCABULARY PLAYGROUND",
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
            border = BorderStroke(1.dp, uiModel.visualConfig.discoveryThemeColor.copy(alpha = 0.3f))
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
// 2. DISCOVERY PROGRESS TRACKER (Spacious, Breathable & Premium)
// -----------------------------------------------------------------------------
@Composable
private fun VocabularyDiscoveryProgressTracker(
    totalWords: Int,
    discoveredCount: Int,
    modifier: Modifier = Modifier
) {
    if (totalWords <= 0) return

    val progress = (discoveredCount.toFloat() / totalWords.toFloat()).coerceIn(0f, 1f)
    val percentage = (progress * 100).toInt()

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
                    ESYText(text = "🎯", style = ESYTheme.learningTypography.body)
                    ESYText(
                        text = "DISCOVERY PROGRESS",
                        style = ESYTheme.learningTypography.metadata,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                ESYText(
                    text = "$discoveredCount / $totalWords words ($percentage%)",
                    style = ESYTheme.learningTypography.label,
                    fontWeight = FontWeight.Bold,
                    color = if (percentage == 100) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary
                )
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = if (percentage == 100) Color(0xFF2E7D32) else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                strokeCap = StrokeCap.Round
            )
        }
    }
}

// -----------------------------------------------------------------------------
// 3. CATEGORY & SEARCH NAVIGATION BAR (Strict Single-Line Categories & Bilingual Search)
// -----------------------------------------------------------------------------
@Composable
private fun VocabularyCategoryFilterBar(
    categories: List<VocabularyCategoryTabUiModel>,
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
        // Bilingual Search Bar (English <-> Native)
        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            placeholder = {
                ESYText(
                    text = "Search English word or native meaning...",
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

        // Single-Line Category Selector (Strictly 1 line, Horizontal Scrollable)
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
// 4. VOCABULARY LEARNING CARD (Tactile Learning Visual Object)
// -----------------------------------------------------------------------------
@Composable
private fun VocabularyLearningCard(
    word: VocabularyWordUiModel,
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
            // Header Row: Visual Emoji Badge + Category Tag + Discovery Check Button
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
                            .size(38.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                        contentAlignment = Alignment.Center
                    ) {
                        ESYText(
                            text = word.emoji,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    ESYBadge(
                        text = word.categoryTitleEn,
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                        contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                // Discovery checkmark toggle (48dp touch target)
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
                            contentDescription = "Mark word as discovered",
                            tint = if (isDiscovered) Color(0xFF2E7D32) else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }

            // Target English Word (Large, Extra Bold, 100% Opacity)
            ESYText(
                text = word.word,
                style = ESYTheme.learningTypography.vocabularyWord,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            // IPA Pronunciation Badge
            if (word.hasIpa) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ESYText(text = "🗣️", style = ESYTheme.learningTypography.metadata)
                        ESYText(
                            text = word.ipa,
                            style = ESYTheme.learningTypography.caption,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // Meaning Box: English + Native Comprehension Anchor
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh,
                border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.15f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ESYText(
                        text = word.meaningEn,
                        style = ESYTheme.learningTypography.body,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (word.hasNativeMeaning) {
                        CompositionLocalProvider(
                            LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                        ) {
                            ESYText(
                                text = word.meaningNative,
                                style = ESYTheme.learningTypography.explanation,
                                fontWeight = FontWeight.Medium,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                            )
                        }
                    }
                }
            }

            // Real-Life Example Sentence Card with Target Word Highlight
            if (word.hasExample && !word.exampleEn.isNullOrBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f))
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
                                ESYText(text = "💡", style = ESYTheme.learningTypography.metadata)
                                ESYText(
                                    text = "REAL-LIFE EXECUTION",
                                    style = ESYTheme.learningTypography.metadata,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            // Play Example Audio
                            IconButton(
                                onClick = { onPlayTts(word.exampleEn) },
                                modifier = Modifier.size(28.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Listen to example sentence",
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        // English Example Sentence with Highlighted Target Word
                        val highlightRange = word.findWordHighlightRange()
                        val annotatedExample = buildAnnotatedString {
                            val exampleText = word.exampleEn
                            if (highlightRange != null && highlightRange.first >= 0 && highlightRange.last < exampleText.length) {
                                append(exampleText.substring(0, highlightRange.first))
                                withStyle(
                                    SpanStyle(
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.ExtraBold
                                    )
                                ) {
                                    append(exampleText.substring(highlightRange.first, highlightRange.last + 1))
                                }
                                append(exampleText.substring(highlightRange.last + 1))
                            } else {
                                append(exampleText)
                            }
                        }

                        ESYText(
                            text = annotatedExample.text,
                            style = ESYTheme.learningTypography.targetEnglish,
                            fontWeight = FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        if (word.hasNativeExample && !word.exampleNative.isNullOrBlank()) {
                            CompositionLocalProvider(
                                LocalLayoutDirection provides if (isArabic) LayoutDirection.Rtl else LayoutDirection.Ltr
                            ) {
                                ESYText(
                                    text = word.exampleNative,
                                    style = ESYTheme.learningTypography.explanation,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = if (isArabic) TextAlign.Right else TextAlign.Left
                                )
                            }
                        }
                    }
                }
            }

            // Word Pronunciation Action Strip (Tactile >= 48dp)
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(RealLifeVisualTokens.Dimensions.minTouchTargetSize)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onPlayTts(word.word) },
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
                        contentDescription = "Listen to pronunciation",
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
private fun VocabularyCrossSectionBridge(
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
                    text = "📚 03 Vocab",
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
                    text = "💬 04 Expressions",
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
                    text = "🧩 05 Patterns",
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun EmptySearchState(searchQuery: String) {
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
                text = "No words matching \"$searchQuery\"",
                style = ESYTheme.learningTypography.body,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            ESYText(
                text = "Try searching with another keyword or pick another category.",
                style = ESYTheme.learningTypography.explanation,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

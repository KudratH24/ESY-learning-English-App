package com.example.esy_learnenglishsmarter.features.reallife.presentation.theme

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypographyRole

/**
 * Global Real-Life English Visual UX Tokens.
 *
 * Core Principle:
 * "VERTICAL-FIRST. NEVER SHRINK TO FIT. PRESERVE LARGE, READABLE TYPOGRAPHY. WHEN CONTENT GROWS, SCROLL."
 *
 * Reusable across Sections 01–15 and all future extensions (Sections 16+).
 */
object RealLifeVisualTokens {

    // -------------------------------------------------------------------------
    // 1. TYPOGRAPHY HIERARCHY & MINIMUM READABLE SIZES
    // -------------------------------------------------------------------------
    object Typography {
        val minReadableMetadataSize: TextUnit = LearningTypographyRole.METADATA.minSize
        val minReadableLabelSize: TextUnit = LearningTypographyRole.LABEL.minSize
        val minReadableBodySize: TextUnit = LearningTypographyRole.BODY.minSize
        val standardEnglishTargetSize: TextUnit = LearningTypographyRole.TARGET_ENGLISH.baseSize
        val dominantEnglishTargetSize: TextUnit = LearningTypographyRole.DOMINANT_SENTENCE.baseSize
        val sectionHeroTitleSize: TextUnit = LearningTypographyRole.SECTION_TITLE.baseSize
        val maxBadgeFontSize: TextUnit = 12.sp

        val standardLineHeightMultiplier: Float = 1.35f
    }

    // -------------------------------------------------------------------------
    // 2. CARD SIZING & TOUCH TARGET DIMENSIONS
    // -------------------------------------------------------------------------
    object Dimensions {
        val minCardWidth: Dp = 180.dp
        val standardCardWidth: Dp = 240.dp
        val expandedCardWidth: Dp = 300.dp
        val fullBleedRailCardWidth: Dp = 320.dp

        val minTouchTargetSize: Dp = 48.dp
        val standardCardCornerRadius: Dp = 16.dp
        val largeCardCornerRadius: Dp = 20.dp
        val smallChipCornerRadius: Dp = 10.dp

        val cardPaddingSmall: Dp = 12.dp
        val cardPaddingStandard: Dp = 16.dp
        val cardPaddingGenerous: Dp = 20.dp

        val railItemSpacing: Dp = 12.dp
        val railPeekPadding: Dp = 28.dp
        val railContentPaddingHorizontal: Dp = 16.dp

        val verticalSectionSpacing: Dp = 16.dp
        val visualItemSpacingSmall: Dp = 8.dp
    }

    // -------------------------------------------------------------------------
    // 3. HIGH-CONTRAST VISUAL STATE TOKENS
    // -------------------------------------------------------------------------
    object Colors {
        val activeBorderColor: Color = Color(0xFF3B82F6) // Primary Indigo-Blue
        val activeContainerColor: Color = Color(0xFFEFF6FF)
        val activeHighlightColor: Color = Color(0xFFDBEAFE)

        val successGreen: Color = Color(0xFF10B981)
        val successContainer: Color = Color(0xFFECFDF5)

        val amberAttention: Color = Color(0xFFF59E0B)
        val amberContainer: Color = Color(0xFFFFFBEB)

        val purpleAccent: Color = Color(0xFF8B5CF6)
        val purpleContainer: Color = Color(0xFFF5F3FF)

        val neutralBorder: Color = Color(0xFFE2E8F0)
        val highContrastTextPrimary: Color = Color(0xFF0F172A)
        val highContrastTextSecondary: Color = Color(0xFF334155)
        val highContrastTextTertiary: Color = Color(0xFF64748B)
    }

    // -------------------------------------------------------------------------
    // 4. ANIMATION SPECIFICATIONS
    // -------------------------------------------------------------------------
    object Animation {
        val selectionSpring: AnimationSpec<Float> = spring(
            dampingRatio = 0.75f,
            stiffness = 300f
        )
        val cardTransitionTween: AnimationSpec<Float> = tween(
            durationMillis = 240,
            easing = FastOutSlowInEasing
        )
        val highlightFadeTween: AnimationSpec<Float> = tween(
            durationMillis = 180,
            easing = FastOutSlowInEasing
        )
    }

    // -------------------------------------------------------------------------
    // 5. OVERFLOW DECISION HIERARCHY (VERTICAL-FIRST)
    // -------------------------------------------------------------------------
    enum class OverflowStrategy {
        FIT_NATURALLY,
        VERTICAL_LEARNING_SURFACE,
        PROGRESSIVE_DISCLOSURE,
        HORIZONTAL_INTERACTION,
        SPLIT_STEPS
    }

    /**
     * Determines the optimal overflow strategy with a strict vertical-first priority.
     * Primary learning content always stacks vertically; horizontal interaction is reserved
     * for secondary selector controls (filter chips, category tabs, sequence tokens).
     */
    fun resolveOverflowStrategy(
        itemCount: Int,
        isCategoryFilterOrSequenceControl: Boolean,
        isExplanationLengthy: Boolean
    ): OverflowStrategy {
        return when {
            isExplanationLengthy -> OverflowStrategy.PROGRESSIVE_DISCLOSURE
            isCategoryFilterOrSequenceControl -> OverflowStrategy.HORIZONTAL_INTERACTION
            itemCount > 2 -> OverflowStrategy.VERTICAL_LEARNING_SURFACE
            else -> OverflowStrategy.FIT_NATURALLY
        }
    }
}


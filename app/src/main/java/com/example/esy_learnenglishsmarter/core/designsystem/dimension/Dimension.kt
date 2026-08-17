package com.example.esy_learnenglishsmarter.core.designsystem.dimension

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * ESY Spacing & Dimensions
 * No magic numbers in the UI. All DP values should come from here.
 * Based on an 8dp grid.
 */
data class ESYDimensions(
    val spacingNone: Dp = 0.dp,
    val spacingExtraSmall: Dp = 4.dp,
    val spacingSmall: Dp = 8.dp,
    val spacingMedium: Dp = 16.dp,
    val spacingLarge: Dp = 24.dp,
    val spacingExtraLarge: Dp = 32.dp,
    val spacingHuge: Dp = 48.dp,
    
    val screenPadding: Dp = 16.dp,
    val cardElevation: Dp = 2.dp,
    val buttonHeight: Dp = 48.dp,
    val iconSizeSmall: Dp = 18.dp,
    val iconSizeMedium: Dp = 24.dp,
    val iconSizeLarge: Dp = 32.dp,

    // Elevation levels for depth hierarchy
    val elevationLevel1: Dp = 1.dp,
    val elevationLevel2: Dp = 2.dp,
    val elevationLevel3: Dp = 4.dp,
    val elevationLevel4: Dp = 6.dp
)

val LocalESYDimensions = staticCompositionLocalOf {
    ESYDimensions()
}

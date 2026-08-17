package com.example.esy_learnenglishsmarter.core.designsystem.color

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Extended color scheme for brand-specific colors not in M3
 */
data class ESYColors(
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color,
    val info: Color,
    val onInfo: Color
)

val LightESYColorScheme = lightColorScheme(
    primary = Blue40,
    onPrimary = Color.White,
    primaryContainer = Blue90,
    onPrimaryContainer = Blue10,
    secondary = Blue40,
    onSecondary = Color.White,
    secondaryContainer = Blue90,
    onSecondaryContainer = Blue10,
    error = Red40,
    onError = Color.White,
    background = Grey99,
    onBackground = Grey10,
    surface = Grey99,
    onSurface = Grey10,
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF6F9FB),
    surfaceContainer = Color(0xFFF0F4F7),
    surfaceContainerHigh = Color(0xFFEAEFF2),
    surfaceContainerHighest = Color(0xFFE2E7EA),
    outline = Blue40,
    outlineVariant = Grey90
)

val DarkESYColorScheme = darkColorScheme(
    primary = Color(0xFF3897F0), // Elegant Premium Blue
    onPrimary = Color.Black,
    primaryContainer = Color(0xFF003566),
    onPrimaryContainer = Color(0xFFB1ECFF),
    secondary = Color(0xFF3897F0),
    onSecondary = Color.Black,
    secondaryContainer = Color(0xFF003566),
    onSecondaryContainer = Color(0xFFB1ECFF),
    error = Color(0xFFFF4D4D),
    onError = Color.Black,
    background = Color(0xFF070B14), // Deep Dark Blue-Black Background
    onBackground = Color(0xFFE1E3E3),
    surface = Color(0xFF070B14),
    onSurface = Color(0xFFE1E3E3),
    surfaceContainerLowest = Color(0xFF0C0C0D),
    surfaceContainerLow = Color(0xFF181721), // Deeper inset surface
    surfaceContainer = Color(0xFF1F1E2E), // FIXED: Premium Card Surface (#1F1E2E)
    surfaceContainerHigh = Color(0xFF28273A),
    surfaceContainerHighest = Color(0xFF323146),
    outline = Color(0xFF2D2D35), // Subtle edge definition
    outlineVariant = Color(0xFF35353C)
)

val LightESYExtendedColors = ESYColors(
    success = Green40,
    onSuccess = Color.White,
    warning = Yellow40,
    onWarning = Color.White,
    info = Blue40,
    onInfo = Color.White
)

val DarkESYExtendedColors = ESYColors(
    success = Green80,
    onSuccess = Grey10,
    warning = Yellow80,
    onWarning = Grey10,
    info = Blue80,
    onInfo = Blue20
)

val LocalESYExtendedColors = staticCompositionLocalOf {
    LightESYExtendedColors
}

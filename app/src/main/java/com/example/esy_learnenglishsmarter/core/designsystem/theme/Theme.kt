package com.example.esy_learnenglishsmarter.core.designsystem.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.esy_learnenglishsmarter.core.designsystem.color.DarkESYColorScheme
import com.example.esy_learnenglishsmarter.core.designsystem.color.DarkESYExtendedColors
import com.example.esy_learnenglishsmarter.core.designsystem.color.LightESYColorScheme
import com.example.esy_learnenglishsmarter.core.designsystem.color.LightESYExtendedColors
import com.example.esy_learnenglishsmarter.core.designsystem.color.LocalESYExtendedColors
import com.example.esy_learnenglishsmarter.core.designsystem.dimension.ESYDimensions
import com.example.esy_learnenglishsmarter.core.designsystem.dimension.LocalESYDimensions
import com.example.esy_learnenglishsmarter.core.designsystem.shape.ESYShapes
import com.example.esy_learnenglishsmarter.core.designsystem.typography.ESYTypography
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypography
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LocalFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LocalLearningTypography

@Composable
fun ESYLearnEnglishSmarterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    fontSizeScale: LearningFontSizeScale = LearningFontSizeScale.STANDARD,
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false, // Disabled by default to maintain brand consistency
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkESYColorScheme
        else -> LightESYColorScheme
    }

    val extendedColors = if (darkTheme) DarkESYExtendedColors else LightESYExtendedColors
    val dimensions = ESYDimensions()
    val learningTypography = LearningTypography(scale = fontSizeScale)

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = android.graphics.Color.TRANSPARENT
            window.navigationBarColor = android.graphics.Color.TRANSPARENT
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !darkTheme
            insetsController.isAppearanceLightNavigationBars = !darkTheme
        }
    }

    CompositionLocalProvider(
        LocalESYExtendedColors provides extendedColors,
        LocalESYDimensions provides dimensions,
        LocalFontSizeScale provides fontSizeScale,
        LocalLearningTypography provides learningTypography
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ESYTypography,
            shapes = ESYShapes,
            content = content
        )
    }
}

/**
 * Convenience object for accessing custom design tokens
 */
object ESYTheme {
    val colors: com.example.esy_learnenglishsmarter.core.designsystem.color.ESYColors
        @Composable
        get() = LocalESYExtendedColors.current

    val dimensions: com.example.esy_learnenglishsmarter.core.designsystem.dimension.ESYDimensions
        @Composable
        get() = LocalESYDimensions.current

    val learningTypography: LearningTypography
        @Composable
        get() = LocalLearningTypography.current

    val fontSizeScale: LearningFontSizeScale
        @Composable
        get() = LocalFontSizeScale.current
}


package com.example.esy_learnenglishsmarter.core.designsystem.shape

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * ESY Shape System
 * Standardizes corner radius across the app for a premium hierarchy.
 */
val ESYShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp), // Badges, tiny elements
    small = RoundedCornerShape(8.dp),      // Chips, Small buttons
    medium = RoundedCornerShape(12.dp),    // Standard buttons, small cards
    large = RoundedCornerShape(16.dp),     // Main dashboard cards
    extraLarge = RoundedCornerShape(24.dp) // Dialogs, Bottom sheets
)

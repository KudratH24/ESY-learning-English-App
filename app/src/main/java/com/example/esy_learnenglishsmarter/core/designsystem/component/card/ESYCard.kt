package com.example.esy_learnenglishsmarter.core.designsystem.component.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme

/**
 * ESY Card Refinement: Premium Floating Surface
 * Implements a high-end visual depth using soft black shadows and a tiered surface hierarchy.
 */
@Composable
fun ESYCard(
    modifier: Modifier = Modifier,
    containerColor: Color = MaterialTheme.colorScheme.surfaceContainer,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = containerColor
        ),
        // Extremely subtle border for high-end definition
        border = BorderStroke(
            width = 0.5.dp,
            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp, // Higher physical elevation for soft shadow
            pressedElevation = 2.dp,
            hoveredElevation = 8.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(ESYTheme.dimensions.spacingMedium),
            content = content
        )
    }
}

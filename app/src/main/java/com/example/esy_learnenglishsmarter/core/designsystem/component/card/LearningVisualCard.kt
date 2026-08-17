package com.example.esy_learnenglishsmarter.core.designsystem.component.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens

/**
 * Reusable Large Visual Learning Card.
 *
 * Designed for tactile, visual-first language learning objects (e.g. Sentence Anatomy,
 * Pattern Cards, Response Cards, Vocabulary Nodes).
 *
 * Enforces minimum width and comfortable padding so content never shrinks to fit.
 */
@Composable
fun LearningVisualCard(
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    onClick: (() -> Unit)? = null,
    minWidth: Dp = RealLifeVisualTokens.Dimensions.minCardWidth,
    cornerRadius: Dp = RealLifeVisualTokens.Dimensions.standardCardCornerRadius,
    containerColor: Color = if (isSelected) RealLifeVisualTokens.Colors.activeContainerColor else MaterialTheme.colorScheme.surfaceContainer,
    activeBorderColor: Color = RealLifeVisualTokens.Colors.activeBorderColor,
    inactiveBorderColor: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.15f),
    contentPadding: Dp = RealLifeVisualTokens.Dimensions.cardPaddingStandard,
    contentDescription: String? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)

    val clickableModifier = if (onClick != null) {
        Modifier
            .clip(shape)
            .clickable(onClick = onClick)
            .semantics {
                if (contentDescription != null) {
                    this.role = Role.Button
                }
                this.selected = isSelected
            }
    } else {
        Modifier
    }

    Surface(
        modifier = modifier
            .defaultMinSize(
                minWidth = minWidth,
                minHeight = RealLifeVisualTokens.Dimensions.minTouchTargetSize
            )
            .then(clickableModifier),
        shape = shape,
        color = containerColor,
        border = BorderStroke(
            width = if (isSelected) 2.dp else 0.8.dp,
            color = if (isSelected) activeBorderColor else inactiveBorderColor
        ),
        shadowElevation = if (isSelected) 4.dp else 1.dp
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content
        )
    }
}

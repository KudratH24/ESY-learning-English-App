package com.example.esy_learnenglishsmarter.core.designsystem.component.layout

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens

/**
 * Reusable Vertical Learning Surface.
 *
 * Implements standard vertical scroll management for sequential educational content.
 * Guarantees that items never compress their vertical padding or typography.
 */
@Composable
fun VerticalLearningSurface(
    modifier: Modifier = Modifier,
    isScrollable: Boolean = true,
    verticalSpacing: Dp = RealLifeVisualTokens.Dimensions.verticalSectionSpacing,
    contentPadding: PaddingValues = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
    content: @Composable ColumnScope.() -> Unit
) {
    if (isScrollable) {
        val scrollState = rememberScrollState()
        Column(
            modifier = modifier
                .fillMaxWidth()
                .verticalScroll(scrollState)
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(verticalSpacing),
            content = content
        )
    } else {
        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(contentPadding),
            verticalArrangement = Arrangement.spacedBy(verticalSpacing),
            content = content
        )
    }
}

package com.example.esy_learnenglishsmarter.core.designsystem.component.layout

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens

/**
 * Reusable Horizontal Learning Rail.
 *
 * Implements the "Never Shrink to Fit" principle by providing a smooth horizontal
 * scrolling container for multiple peer learning objects.
 *
 * Cards maintain their defined minimum visual width and typography scale, while
 * the end of the rail provides a subtle visual peek of upcoming content.
 */
@Composable
fun HorizontalLearningRail(
    modifier: Modifier = Modifier,
    itemSpacing: Dp = RealLifeVisualTokens.Dimensions.railItemSpacing,
    contentPadding: PaddingValues = PaddingValues(
        start = RealLifeVisualTokens.Dimensions.railContentPaddingHorizontal,
        end = RealLifeVisualTokens.Dimensions.railPeekPadding,
        top = 4.dp,
        bottom = 8.dp
    ),
    content: @Composable () -> Unit
) {
    val scrollState = rememberScrollState()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(scrollState)
            .padding(contentPadding),
        horizontalArrangement = Arrangement.spacedBy(itemSpacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        content()
    }
}

/**
 * Lazy variant of HorizontalLearningRail for dynamic collections.
 */
@Composable
fun <T> LazyHorizontalLearningRail(
    items: List<T>,
    modifier: Modifier = Modifier,
    itemSpacing: Dp = RealLifeVisualTokens.Dimensions.railItemSpacing,
    contentPadding: PaddingValues = PaddingValues(
        start = RealLifeVisualTokens.Dimensions.railContentPaddingHorizontal,
        end = RealLifeVisualTokens.Dimensions.railPeekPadding,
        top = 4.dp,
        bottom = 8.dp
    ),
    key: ((T) -> Any)? = null,
    itemContent: @Composable (T) -> Unit
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = contentPadding,
        horizontalArrangement = Arrangement.spacedBy(itemSpacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (key != null) {
            items(items, key = key) { item ->
                itemContent(item)
            }
        } else {
            items(items) { item ->
                itemContent(item)
            }
        }
    }
}

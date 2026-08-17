package com.example.esy_learnenglishsmarter.features.home.presentation.component

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Headset
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.esy_learnenglishsmarter.core.designsystem.component.card.ESYCard
import com.example.esy_learnenglishsmarter.core.designsystem.component.text.ESYText
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYLearnEnglishSmarterTheme
import com.example.esy_learnenglishsmarter.core.designsystem.theme.ESYTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun QuickPracticeSection(
    modifier: Modifier = Modifier,
    onPracticeClick: (String) -> Unit = {}
) {
    Column(modifier = modifier.fillMaxWidth()) {
        ESYText(
            text = "Quick Practice",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = ESYTheme.dimensions.spacingSmall)
        )

        FlowRow(
            maxItemsInEachRow = 2,
            horizontalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall),
            verticalArrangement = Arrangement.spacedBy(ESYTheme.dimensions.spacingSmall),
            modifier = Modifier.fillMaxWidth()
        ) {
            PracticeType.entries.forEach { practiceType ->
                QuickPracticeCard(
                    title = practiceType.title,
                    icon = practiceType.icon,
                    onClick = { onPracticeClick(practiceType.title) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun QuickPracticeCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.96f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "PressedScale"
    )

    ESYCard(
        modifier = modifier
            .scale(scale)
            .semantics {
                role = Role.Button
                contentDescription = "Practice $title"
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(ESYTheme.dimensions.iconSizeSmall)
                )
            }
            
            Spacer(modifier = Modifier.width(ESYTheme.dimensions.spacingSmall))
            
            ESYText(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

private enum class PracticeType(val title: String, val icon: ImageVector) {
    Speaking("Speaking", Icons.Rounded.Mic),
    Listening("Listening", Icons.Rounded.Headset),
    Vocabulary("Vocabulary", Icons.Rounded.Translate),
    Grammar("Grammar", Icons.Rounded.Rule)
}

@Preview(showBackground = true)
@Composable
private fun QuickPracticeSectionPreview() {
    ESYLearnEnglishSmarterTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            QuickPracticeSection()
        }
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun QuickPracticeSectionDarkPreview() {
    ESYLearnEnglishSmarterTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            QuickPracticeSection()
        }
    }
}

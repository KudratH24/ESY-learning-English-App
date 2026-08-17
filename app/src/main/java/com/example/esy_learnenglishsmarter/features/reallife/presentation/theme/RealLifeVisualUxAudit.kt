package com.example.esy_learnenglishsmarter.features.reallife.presentation.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypographyRole

/**
 * GLOBAL VISUAL UX AUDIT & MIGRATION ENGINE.
 *
 * Enforces the "Never Shrink to Fit" design contract across Real-Life English sections:
 * 1. Typography Thresholds (Metadata >= 12sp, Body >= 15sp, Target >= 18sp)
 * 2. Card Dimensions (Min 180dp, Standard 240dp, Touch Target >= 48dp)
 * 3. Learning Text Contrast (Strictly 100% text opacity on primary words; no faded text hacks)
 * 4. Overflow Strategy Resolution (Horizontal rail, vertical surface, progressive disclosure)
 * 5. Structural Layout Density (Limits on un-scrolled peer items & excessive nesting)
 */

enum class VisualAuditSeverity {
    INFO,
    WARNING,
    ERROR
}

enum class VisualAuditIssue {
    SMALL_TYPOGRAPHY,
    UNDERSIZED_CARD,
    LOW_CONTRAST_TEXT,
    EXCESSIVE_NESTING,
    CONTENT_OVERFLOW,
    MISSING_HORIZONTAL_SCROLL,
    MISSING_PROGRESSIVE_DISCLOSURE,
    DENSE_LAYOUT,
    SMALL_TOUCH_TARGET
}

data class VisualAuditFinding(
    val issue: VisualAuditIssue,
    val severity: VisualAuditSeverity,
    val componentName: String,
    val description: String,
    val recommendation: String
)

data class VisualAuditResult(
    val sectionId: String,
    val sectionName: String,
    val findings: List<VisualAuditFinding> = emptyList(),
    val isCompliant: Boolean = findings.none { it.severity == VisualAuditSeverity.ERROR },
    val score: Int = calculateComplianceScore(findings)
) {
    companion object {
        private fun calculateComplianceScore(findings: List<VisualAuditFinding>): Int {
            if (findings.isEmpty()) return 100
            var deductions = 0
            for (f in findings) {
                deductions += when (f.severity) {
                    VisualAuditSeverity.ERROR -> 25
                    VisualAuditSeverity.WARNING -> 10
                    VisualAuditSeverity.INFO -> 2
                }
            }
            return (100 - deductions).coerceAtLeast(0)
        }
    }
}

// -----------------------------------------------------------------------------
// REUSABLE MIGRATION RESOLVERS
// -----------------------------------------------------------------------------

/**
 * Resolves optimal container overflow strategy with a vertical-first policy.
 */
object VisualContentOverflowResolver {
    fun resolve(
        itemCount: Int,
        isCategoryFilterOrSequenceControl: Boolean,
        isExplanationLengthy: Boolean,
        estimatedTotalWidthDp: Dp = 0.dp,
        availableViewportWidthDp: Dp = 360.dp
    ): RealLifeVisualTokens.OverflowStrategy {
        if (isExplanationLengthy) {
            return RealLifeVisualTokens.OverflowStrategy.PROGRESSIVE_DISCLOSURE
        }
        if (isCategoryFilterOrSequenceControl) {
            return RealLifeVisualTokens.OverflowStrategy.HORIZONTAL_INTERACTION
        }
        if (itemCount > 2) {
            return RealLifeVisualTokens.OverflowStrategy.VERTICAL_LEARNING_SURFACE
        }
        return RealLifeVisualTokens.OverflowStrategy.FIT_NATURALLY
    }
}

/**
 * Resolves standard card dimensions and touch targets.
 */
object LearningCardSizeResolver {
    fun resolveWidth(
        isPeerHorizontalItem: Boolean,
        isExpandedCard: Boolean = false
    ): Dp {
        return when {
            isExpandedCard -> RealLifeVisualTokens.Dimensions.expandedCardWidth
            isPeerHorizontalItem -> RealLifeVisualTokens.Dimensions.standardCardWidth
            else -> RealLifeVisualTokens.Dimensions.minCardWidth
        }
    }

    fun resolveTouchTarget(contentHeight: Dp): Dp {
        return maxOf(contentHeight, RealLifeVisualTokens.Dimensions.minTouchTargetSize)
    }

    fun resolvePadding(): Dp = RealLifeVisualTokens.Dimensions.cardPaddingStandard
}

/**
 * Resolves standard typography scale to guarantee readability across all scales.
 */
object LearningTypographyResolver {
    fun resolveTextSize(
        role: LearningTypographyRole,
        scale: LearningFontSizeScale = LearningFontSizeScale.STANDARD
    ): TextUnit {
        return role.resolveSize(scale)
    }

    fun resolveTextSize(role: TypographyRole): TextUnit {
        return when (role) {
            TypographyRole.METADATA -> LearningTypographyRole.METADATA.baseSize
            TypographyRole.LABEL -> LearningTypographyRole.LABEL.baseSize
            TypographyRole.BODY -> LearningTypographyRole.BODY.baseSize
            TypographyRole.ENGLISH_TARGET -> LearningTypographyRole.TARGET_ENGLISH.baseSize
            TypographyRole.DOMINANT_SENTENCE -> LearningTypographyRole.DOMINANT_SENTENCE.baseSize
        }
    }

    enum class TypographyRole {
        METADATA,
        LABEL,
        BODY,
        ENGLISH_TARGET,
        DOMINANT_SENTENCE
    }
}

/**
 * Resolves high-contrast colors and guarantees text opacity is 100%.
 */
object LearningContrastResolver {
    /**
     * Ensures learning text color maintains 100% opacity (alpha = 1.0f).
     * State is communicated via border/surface, never via unreadable faded text.
     */
    fun resolveLearningTextColor(
        baseColor: Color,
        isUsedOrDisabled: Boolean,
        highContrastDarkColor: Color = RealLifeVisualTokens.Colors.highContrastTextPrimary
    ): Color {
        // Disabled/used text must remain 100% opacity for full readability
        return if (isUsedOrDisabled) {
            baseColor.copy(alpha = 1.0f)
        } else {
            highContrastDarkColor.copy(alpha = 1.0f)
        }
    }

    /**
     * Checks if a color configuration complies with high-contrast rules.
     */
    fun isContrastCompliant(color: Color, isPrimaryLearningText: Boolean): Boolean {
        if (isPrimaryLearningText && color.alpha < 0.85f) {
            return false
        }
        return true
    }
}

// -----------------------------------------------------------------------------
// AUDIT ENGINE
// -----------------------------------------------------------------------------

object RealLifeVisualUxAudit {

    fun auditTypography(
        textSize: TextUnit,
        role: LearningTypographyResolver.TypographyRole,
        componentName: String
    ): VisualAuditFinding? {
        val minRequired = LearningTypographyResolver.resolveTextSize(role)
        if (textSize.value < minRequired.value) {
            return VisualAuditFinding(
                issue = VisualAuditIssue.SMALL_TYPOGRAPHY,
                severity = VisualAuditSeverity.ERROR,
                componentName = componentName,
                description = "Text size ${textSize.value}sp is below required minimum ${minRequired.value}sp for role $role.",
                recommendation = "Increase text size to at least ${minRequired.value}sp. Never shrink text to fit viewport."
            )
        }
        return null
    }

    fun auditCardDimensions(
        width: Dp,
        componentName: String,
        isPeerHorizontalItem: Boolean = true
    ): VisualAuditFinding? {
        val minRequired = if (isPeerHorizontalItem) RealLifeVisualTokens.Dimensions.minCardWidth else 120.dp
        if (width < minRequired) {
            return VisualAuditFinding(
                issue = VisualAuditIssue.UNDERSIZED_CARD,
                severity = VisualAuditSeverity.ERROR,
                componentName = componentName,
                description = "Card width ${width.value}dp is below minimum ${minRequired.value}dp.",
                recommendation = "Increase card width to at least ${minRequired.value}dp and use HorizontalLearningRail."
            )
        }
        return null
    }

    fun auditTouchTarget(
        size: Dp,
        componentName: String
    ): VisualAuditFinding? {
        if (size < RealLifeVisualTokens.Dimensions.minTouchTargetSize) {
            return VisualAuditFinding(
                issue = VisualAuditIssue.SMALL_TOUCH_TARGET,
                severity = VisualAuditSeverity.ERROR,
                componentName = componentName,
                description = "Touch target size ${size.value}dp is below minimum 48dp.",
                recommendation = "Ensure interactive target has at least 48dp touch area."
            )
        }
        return null
    }

    fun auditTextContrast(
        color: Color,
        isPrimaryLearningText: Boolean,
        componentName: String
    ): VisualAuditFinding? {
        if (!LearningContrastResolver.isContrastCompliant(color, isPrimaryLearningText)) {
            return VisualAuditFinding(
                issue = VisualAuditIssue.LOW_CONTRAST_TEXT,
                severity = VisualAuditSeverity.ERROR,
                componentName = componentName,
                description = "Primary learning text has opacity ${color.alpha}, which makes it faded and unreadable.",
                recommendation = "Use 100% text opacity (alpha = 1.0f). Communicate used/disabled state through surface and border."
            )
        }
        return null
    }

    fun auditDensity(
        peerItemCount: Int,
        usesHorizontalRail: Boolean,
        componentName: String
    ): VisualAuditFinding? {
        if (peerItemCount > 3 && !usesHorizontalRail) {
            return VisualAuditFinding(
                issue = VisualAuditIssue.MISSING_HORIZONTAL_SCROLL,
                severity = VisualAuditSeverity.WARNING,
                componentName = componentName,
                description = "Component contains $peerItemCount peer items without a HorizontalLearningRail.",
                recommendation = "Wrap items in HorizontalLearningRail to prevent cramped nested chips."
            )
        }
        return null
    }

    fun auditExplanationLength(
        charCount: Int,
        isExpandable: Boolean,
        componentName: String
    ): VisualAuditFinding? {
        if (charCount > 120 && !isExpandable) {
            return VisualAuditFinding(
                issue = VisualAuditIssue.MISSING_PROGRESSIVE_DISCLOSURE,
                severity = VisualAuditSeverity.INFO,
                componentName = componentName,
                description = "Long explanation ($charCount characters) is permanently expanded, increasing vertical clutter.",
                recommendation = "Move secondary explanation into ExpandableLearningDetail."
            )
        }
        return null
    }

    /**
     * Runs full deterministic visual audit for a section.
     */
    fun performSectionAudit(
        sectionId: String,
        sectionName: String,
        findings: List<VisualAuditFinding>
    ): VisualAuditResult {
        return VisualAuditResult(
            sectionId = sectionId,
            sectionName = sectionName,
            findings = findings
        )
    }
}

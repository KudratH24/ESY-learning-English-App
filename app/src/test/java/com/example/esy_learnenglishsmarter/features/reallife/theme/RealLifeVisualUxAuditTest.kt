package com.example.esy_learnenglishsmarter.features.reallife.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.LearningCardSizeResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.LearningContrastResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.LearningTypographyResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualUxAudit
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.VisualAuditFinding
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.VisualAuditIssue
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.VisualAuditSeverity
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.VisualContentOverflowResolver
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit & Architecture Verification Test Suite for Visual UX Audit & Migration Resolvers.
 */
class RealLifeVisualUxAuditTest {

    @Test
    fun test01_typographyAuditDetectsSmallText() {
        // Violating metadata (10sp < 12sp)
        val findingMeta = RealLifeVisualUxAudit.auditTypography(
            textSize = 10.sp,
            role = LearningTypographyResolver.TypographyRole.METADATA,
            componentName = "TestMetaComponent"
        )
        assertNotNull(findingMeta)
        assertEquals(VisualAuditIssue.SMALL_TYPOGRAPHY, findingMeta!!.issue)
        assertEquals(VisualAuditSeverity.ERROR, findingMeta.severity)

        // Compliant metadata (12sp >= 12sp)
        val validMeta = RealLifeVisualUxAudit.auditTypography(
            textSize = 12.sp,
            role = LearningTypographyResolver.TypographyRole.METADATA,
            componentName = "TestMetaComponent"
        )
        assertNull(validMeta)

        // Violating English target sentence (14sp < 18sp)
        val findingTarget = RealLifeVisualUxAudit.auditTypography(
            textSize = 14.sp,
            role = LearningTypographyResolver.TypographyRole.ENGLISH_TARGET,
            componentName = "TestTargetComponent"
        )
        assertNotNull(findingTarget)
        assertEquals(VisualAuditIssue.SMALL_TYPOGRAPHY, findingTarget!!.issue)
    }

    @Test
    fun test02_cardDimensionsAndTouchTargetAudit() {
        // Violating card width (140dp < 180dp)
        val findingCard = RealLifeVisualUxAudit.auditCardDimensions(
            width = 140.dp,
            componentName = "TestCardComponent",
            isPeerHorizontalItem = true
        )
        assertNotNull(findingCard)
        assertEquals(VisualAuditIssue.UNDERSIZED_CARD, findingCard!!.issue)

        // Compliant card width (240dp)
        val validCard = RealLifeVisualUxAudit.auditCardDimensions(
            width = 240.dp,
            componentName = "TestCardComponent",
            isPeerHorizontalItem = true
        )
        assertNull(validCard)

        // Violating touch target (32dp < 48dp)
        val findingTouch = RealLifeVisualUxAudit.auditTouchTarget(
            size = 32.dp,
            componentName = "TestButton"
        )
        assertNotNull(findingTouch)
        assertEquals(VisualAuditIssue.SMALL_TOUCH_TARGET, findingTouch!!.issue)

        // Compliant touch target (48dp)
        val validTouch = RealLifeVisualUxAudit.auditTouchTarget(
            size = 48.dp,
            componentName = "TestButton"
        )
        assertNull(validTouch)
    }

    @Test
    fun test03_textContrastAuditAnd100PercentOpacityGuarantee() {
        // Faded low-opacity text (alpha = 0.35f) -> MUST FAIL AUDIT
        val fadedColor = Color.Black.copy(alpha = 0.35f)
        val findingContrast = RealLifeVisualUxAudit.auditTextContrast(
            color = fadedColor,
            isPrimaryLearningText = true,
            componentName = "WordBankToken"
        )
        assertNotNull(findingContrast)
        assertEquals(VisualAuditIssue.LOW_CONTRAST_TEXT, findingContrast!!.issue)
        assertEquals(VisualAuditSeverity.ERROR, findingContrast.severity)

        // 100% opacity text (alpha = 1.0f) -> MUST PASS AUDIT
        val fullOpacityColor = Color.Black.copy(alpha = 1.0f)
        val validContrast = RealLifeVisualUxAudit.auditTextContrast(
            color = fullOpacityColor,
            isPrimaryLearningText = true,
            componentName = "WordBankToken"
        )
        assertNull(validContrast)

        // Verify LearningContrastResolver guarantees 100% opacity for used words
        val resolvedUsedColor = LearningContrastResolver.resolveLearningTextColor(
            baseColor = Color(0xFF6B7280),
            isUsedOrDisabled = true
        )
        assertEquals(1.0f, resolvedUsedColor.alpha, 0.01f)

        val resolvedActiveColor = LearningContrastResolver.resolveLearningTextColor(
            baseColor = Color(0xFF111827),
            isUsedOrDisabled = false
        )
        assertEquals(1.0f, resolvedActiveColor.alpha, 0.01f)
    }

    @Test
    fun test04_densityAndProgressiveDisclosureAudit() {
        // 5 peer items without rail -> triggers MISSING_HORIZONTAL_SCROLL
        val findingDensity = RealLifeVisualUxAudit.auditDensity(
            peerItemCount = 5,
            usesHorizontalRail = false,
            componentName = "AnatomyGrid"
        )
        assertNotNull(findingDensity)
        assertEquals(VisualAuditIssue.MISSING_HORIZONTAL_SCROLL, findingDensity!!.issue)

        // 5 peer items with rail -> PASS
        val validDensity = RealLifeVisualUxAudit.auditDensity(
            peerItemCount = 5,
            usesHorizontalRail = true,
            componentName = "AnatomyGrid"
        )
        assertNull(validDensity)

        // Long explanation without expandable detail -> triggers MISSING_PROGRESSIVE_DISCLOSURE
        val findingExplanation = RealLifeVisualUxAudit.auditExplanationLength(
            charCount = 180,
            isExpandable = false,
            componentName = "GrammarExplanation"
        )
        assertNotNull(findingExplanation)
        assertEquals(VisualAuditIssue.MISSING_PROGRESSIVE_DISCLOSURE, findingExplanation!!.issue)
    }

    @Test
    fun test05_overflowResolverScenarios() {
        // Scenario A: Lengthy explanation -> PROGRESSIVE_DISCLOSURE
        assertEquals(
            RealLifeVisualTokens.OverflowStrategy.PROGRESSIVE_DISCLOSURE,
            VisualContentOverflowResolver.resolve(
                itemCount = 1,
                isCategoryFilterOrSequenceControl = false,
                isExplanationLengthy = true
            )
        )

        // Scenario B: Category filter or sequence tokens -> HORIZONTAL_INTERACTION
        assertEquals(
            RealLifeVisualTokens.OverflowStrategy.HORIZONTAL_INTERACTION,
            VisualContentOverflowResolver.resolve(
                itemCount = 4,
                isCategoryFilterOrSequenceControl = true,
                isExplanationLengthy = false
            )
        )

        // Scenario C: 8 sequential vocabulary or expression cards -> VERTICAL_LEARNING_SURFACE
        assertEquals(
            RealLifeVisualTokens.OverflowStrategy.VERTICAL_LEARNING_SURFACE,
            VisualContentOverflowResolver.resolve(
                itemCount = 8,
                isCategoryFilterOrSequenceControl = false,
                isExplanationLengthy = false
            )
        )
    }

    @Test
    fun test06_learningCardSizeResolver() {
        assertEquals(RealLifeVisualTokens.Dimensions.standardCardWidth, LearningCardSizeResolver.resolveWidth(isPeerHorizontalItem = true))
        assertEquals(RealLifeVisualTokens.Dimensions.expandedCardWidth, LearningCardSizeResolver.resolveWidth(isPeerHorizontalItem = false, isExpandedCard = true))
        assertEquals(RealLifeVisualTokens.Dimensions.minCardWidth, LearningCardSizeResolver.resolveWidth(isPeerHorizontalItem = false, isExpandedCard = false))

        // Touch target resolver ensures >= 48dp
        assertEquals(48.dp, LearningCardSizeResolver.resolveTouchTarget(28.dp))
        assertEquals(56.dp, LearningCardSizeResolver.resolveTouchTarget(56.dp))
    }

    @Test
    fun test07_futureSection16ComplianceVerification() {
        // Simulate a future Section 16 that follows all visual guidelines
        val compliantResult = RealLifeVisualUxAudit.performSectionAudit(
            sectionId = "section_16",
            sectionName = "Cultural Nuances & Idiomatic Mastery",
            findings = emptyList()
        )
        assertTrue(compliantResult.isCompliant)
        assertEquals(100, compliantResult.score)

        // Simulate a non-compliant section with 1 error
        val nonCompliantResult = RealLifeVisualUxAudit.performSectionAudit(
            sectionId = "section_non_compliant",
            sectionName = "Legacy Section",
            findings = listOf(
                RealLifeVisualUxAudit.auditTypography(
                    textSize = 10.sp,
                    role = LearningTypographyResolver.TypographyRole.ENGLISH_TARGET,
                    componentName = "SentenceCard"
                )!!
            )
        )
        assertFalse(nonCompliantResult.isCompliant)
        assertEquals(75, nonCompliantResult.score)
    }
}

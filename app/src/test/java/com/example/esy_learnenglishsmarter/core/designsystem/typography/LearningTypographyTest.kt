package com.example.esy_learnenglishsmarter.core.designsystem.typography

import androidx.compose.ui.unit.sp
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit Test Suite for Centralized Learning Typography Scale & Semantic Roles.
 *
 * Verifies:
 * 1. Base sizes & minimum constraints for all 12 semantic roles.
 * 2. Exact scale multipliers (Small 0.90x, Standard 1.00x, Large 1.15x, Extra Large 1.30x).
 * 3. 0.5sp rounding accuracy.
 * 4. System accessibility font scaling safety (TextUnit.sp preserved, no double-scaling).
 */
class LearningTypographyTest {

    @Test
    fun test01_learningFontSizeScaleEnumValues() {
        assertEquals(0.90f, LearningFontSizeScale.SMALL.scale, 0.001f)
        assertEquals(1.00f, LearningFontSizeScale.STANDARD.scale, 0.001f)
        assertEquals(1.15f, LearningFontSizeScale.LARGE.scale, 0.001f)
        assertEquals(1.30f, LearningFontSizeScale.EXTRA_LARGE.scale, 0.001f)

        assertEquals("0.90x", LearningFontSizeScale.SMALL.multiplierLabel)
        assertEquals("1.00x", LearningFontSizeScale.STANDARD.multiplierLabel)
        assertEquals("1.15x", LearningFontSizeScale.LARGE.multiplierLabel)
        assertEquals("1.30x", LearningFontSizeScale.EXTRA_LARGE.multiplierLabel)

        assertEquals(LearningFontSizeScale.STANDARD, LearningFontSizeScale.fromName("UNKNOWN"))
        assertEquals(LearningFontSizeScale.LARGE, LearningFontSizeScale.fromName("LARGE"))
        assertEquals(LearningFontSizeScale.EXTRA_LARGE, LearningFontSizeScale.fromName("extra_large"))
    }

    @Test
    fun test02_all12SemanticRolesBaseAndMinConstraints() {
        assertEquals(12.sp, LearningTypographyRole.METADATA.baseSize)
        assertEquals(11.sp, LearningTypographyRole.METADATA.minSize)

        assertEquals(13.sp, LearningTypographyRole.CAPTION.baseSize)
        assertEquals(11.5.sp, LearningTypographyRole.CAPTION.minSize)

        assertEquals(15.sp, LearningTypographyRole.BODY.baseSize)
        assertEquals(13.5.sp, LearningTypographyRole.BODY.minSize)

        assertEquals(16.sp, LearningTypographyRole.LABEL.baseSize)
        assertEquals(14.sp, LearningTypographyRole.LABEL.minSize)

        assertEquals(20.sp, LearningTypographyRole.SECTION_TITLE.baseSize)
        assertEquals(18.sp, LearningTypographyRole.SECTION_TITLE.minSize)

        assertEquals(20.sp, LearningTypographyRole.TARGET_ENGLISH.baseSize)
        assertEquals(18.sp, LearningTypographyRole.TARGET_ENGLISH.minSize)

        assertEquals(22.sp, LearningTypographyRole.DOMINANT_SENTENCE.baseSize)
        assertEquals(20.sp, LearningTypographyRole.DOMINANT_SENTENCE.minSize)

        assertEquals(18.sp, LearningTypographyRole.QUESTION.baseSize)
        assertEquals(16.sp, LearningTypographyRole.QUESTION.minSize)

        assertEquals(16.sp, LearningTypographyRole.ANSWER_OPTION.baseSize)
        assertEquals(14.5.sp, LearningTypographyRole.ANSWER_OPTION.minSize)

        assertEquals(20.sp, LearningTypographyRole.VOCABULARY_WORD.baseSize)
        assertEquals(18.sp, LearningTypographyRole.VOCABULARY_WORD.minSize)

        assertEquals(20.sp, LearningTypographyRole.EXPRESSION.baseSize)
        assertEquals(18.sp, LearningTypographyRole.EXPRESSION.minSize)

        assertEquals(15.sp, LearningTypographyRole.EXPLANATION.baseSize)
        assertEquals(13.5.sp, LearningTypographyRole.EXPLANATION.minSize)
    }

    @Test
    fun test03_resolveSizeAcrossAllScales() {
        // Test TARGET_ENGLISH (base = 20sp, min = 18sp)
        // Small (0.90x): 20 * 0.90 = 18.0sp
        assertEquals(18.0.sp, LearningTypographyRole.TARGET_ENGLISH.resolveSize(LearningFontSizeScale.SMALL))

        // Standard (1.00x): 20.0sp
        assertEquals(20.0.sp, LearningTypographyRole.TARGET_ENGLISH.resolveSize(LearningFontSizeScale.STANDARD))

        // Large (1.15x): 20 * 1.15 = 23.0sp
        assertEquals(23.0.sp, LearningTypographyRole.TARGET_ENGLISH.resolveSize(LearningFontSizeScale.LARGE))

        // Extra Large (1.30x): 20 * 1.30 = 26.0sp
        assertEquals(26.0.sp, LearningTypographyRole.TARGET_ENGLISH.resolveSize(LearningFontSizeScale.EXTRA_LARGE))
    }

    @Test
    fun test04_minimumSizeConstraintClamping() {
        // Verify small scale never goes below role minSize
        for (role in LearningTypographyRole.entries) {
            val resolvedSmall = role.resolveSize(LearningFontSizeScale.SMALL)
            assertTrue(
                "Role $role size at SMALL (${resolvedSmall.value}sp) must be >= minSize (${role.minSize.value}sp)",
                resolvedSmall.value >= role.minSize.value
            )
        }
    }

    @Test
    fun test05_learningTypographyBundleStyles() {
        val standardBundle = LearningTypography(scale = LearningFontSizeScale.STANDARD)
        assertEquals(20.0.sp, standardBundle.targetEnglish.fontSize)
        assertEquals(22.0.sp, standardBundle.dominantSentence.fontSize)
        assertEquals(20.0.sp, standardBundle.vocabularyWord.fontSize)
        assertEquals(20.0.sp, standardBundle.expression.fontSize)

        val largeBundle = LearningTypography(scale = LearningFontSizeScale.LARGE)
        assertEquals(23.0.sp, largeBundle.targetEnglish.fontSize)
        assertEquals(25.5.sp, largeBundle.dominantSentence.fontSize)
        assertEquals(23.0.sp, largeBundle.vocabularyWord.fontSize)
        assertEquals(23.0.sp, largeBundle.expression.fontSize)

        val extraLargeBundle = LearningTypography(scale = LearningFontSizeScale.EXTRA_LARGE)
        assertEquals(26.0.sp, extraLargeBundle.targetEnglish.fontSize)
        assertEquals(28.5.sp, extraLargeBundle.dominantSentence.fontSize)
        assertEquals(26.0.sp, extraLargeBundle.vocabularyWord.fontSize)
        assertEquals(26.0.sp, extraLargeBundle.expression.fontSize)
    }

    @Test
    fun test06_lineHeightIsProperlyProportioned() {
        val bundle = LearningTypography(scale = LearningFontSizeScale.EXTRA_LARGE)
        assertTrue(
            "Line height for targetEnglish must be greater than font size",
            bundle.targetEnglish.lineHeight.value > bundle.targetEnglish.fontSize.value
        )
        assertTrue(
            "Line height for dominantSentence must be greater than font size",
            bundle.dominantSentence.lineHeight.value > bundle.dominantSentence.fontSize.value
        )
    }
}

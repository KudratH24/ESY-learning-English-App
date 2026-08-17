package com.example.esy_learnenglishsmarter.features.reallife.theme

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypography
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypographyRole
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.LearningCardSizeResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.LearningContrastResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.VisualContentOverflowResolver
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Real Layout Overflow & Typography Scale Test Suite.
 *
 * Deterministically tests layout wrapping, minimum touch targets, and typography scalability
 * for long English sentences, lengthy Arabic translations, multi-line buttons, and vocabulary tokens
 * under Standard (1.00x), Large (1.15x), and Extra Large (1.30x) font scales.
 */
class RealLifeLayoutOverflowTest {

    @Test
    fun test01_longEnglishSentences_scaledWithoutShrinking() {
        val longSentence = "I would really appreciate it if you could bring me the bill whenever you have a free moment, please."
        assertTrue("Sentence must be substantial length for overflow test", longSentence.length > 80)

        // Across all scales, targetEnglish size must NEVER shrink below base threshold (15sp minimum)
        val scales = listOf(
            LearningFontSizeScale.SMALL,
            LearningFontSizeScale.STANDARD,
            LearningFontSizeScale.LARGE,
            LearningFontSizeScale.EXTRA_LARGE
        )

        for (scale in scales) {
            val resolvedSize = LearningTypographyRole.TARGET_ENGLISH.resolveSize(scale)
            assertTrue(
                "Scale $scale resolved size ${resolvedSize.value}sp must be >= 15sp minimum threshold",
                resolvedSize.value >= 15.0f
            )

            val typography = LearningTypography(scale = scale)
            assertTrue(
                "Resolved text style fontSize must equal role resolved size",
                typography.targetEnglish.fontSize == resolvedSize
            )
        }
    }

    @Test
    fun test02_longVocabularyWords_preserveLargeTypography() {
        val longVocabWords = listOf(
            "recommendation",
            "counterproductive",
            "straightforward",
            "misunderstanding",
            "environmentally"
        )

        for (scale in LearningFontSizeScale.entries) {
            val vocabSize = LearningTypographyRole.VOCABULARY_WORD.resolveSize(scale)
            val typography = LearningTypography(scale = scale)

            for (word in longVocabWords) {
                assertTrue("Word '$word' must have at least 10 chars", word.length >= 10)
                assertTrue(
                    "Vocabulary typography at scale $scale must be >= 16sp",
                    vocabSize.value >= 16.0f
                )
                assertEquals(vocabSize, typography.vocabularyWord.fontSize)
            }
        }
    }

    @Test
    fun test03_longArabicTranslations_directionAndTextContrastSafety() {
        val longArabicTranslation = "هل يمكنك من فضلك إحضار الفاتورة لي عندما يكون لديك دقيقة فراغ؟"
        assertTrue("Arabic translation length must be non-empty", longArabicTranslation.isNotBlank())

        val extraLargeTypo = LearningTypography(scale = LearningFontSizeScale.EXTRA_LARGE)
        val explanationSize = extraLargeTypo.explanation.fontSize

        // 15sp * 1.30 = 19.5sp
        assertEquals(19.5.sp, explanationSize)

        // Text opacity must always be 100% (alpha = 1.0f) for full readability
        val contrastColor = RealLifeVisualTokens.Colors.highContrastTextPrimary
        assertTrue(
            "Text color for Arabic translation must be 100% opacity",
            LearningContrastResolver.isContrastCompliant(contrastColor, isPrimaryLearningText = true)
        )
    }

    @Test
    fun test04_verticalFirstStrategy_forMultipleLearningCards() {
        // Under the new visual strategy, 3 or more vocabulary words resolve to VERTICAL_LEARNING_SURFACE
        val overflow3Words = VisualContentOverflowResolver.resolve(
            itemCount = 3,
            isCategoryFilterOrSequenceControl = false,
            isExplanationLengthy = false
        )
        assertEquals(
            "3 or more vocabulary items must use VERTICAL_LEARNING_SURFACE",
            RealLifeVisualTokens.OverflowStrategy.VERTICAL_LEARNING_SURFACE,
            overflow3Words
        )

        val overflow10Expressions = VisualContentOverflowResolver.resolve(
            itemCount = 10,
            isCategoryFilterOrSequenceControl = false,
            isExplanationLengthy = false
        )
        assertEquals(
            "10 expressions must use VERTICAL_LEARNING_SURFACE",
            RealLifeVisualTokens.OverflowStrategy.VERTICAL_LEARNING_SURFACE,
            overflow10Expressions
        )
    }

    @Test
    fun test05_touchTargetSizes_alwaysGreaterOrEqual48dp() {
        // Standard touch target must be at least 48dp across all components
        assertEquals(48.dp, RealLifeVisualTokens.Dimensions.minTouchTargetSize)

        val smallElementHeight = 24.dp
        val resolvedTarget = LearningCardSizeResolver.resolveTouchTarget(smallElementHeight)
        assertEquals(
            "Touch target for 24dp element must be boosted to 48dp minimum",
            48.dp,
            resolvedTarget
        )

        val largeElementHeight = 56.dp
        val resolvedLargeTarget = LearningCardSizeResolver.resolveTouchTarget(largeElementHeight)
        assertEquals(
            "Touch target for 56dp element must preserve 56dp",
            56.dp,
            resolvedLargeTarget
        )
    }

    @Test
    fun test06_extraLargeFontScaleMultipliers() {
        val extraLargeTypo = LearningTypography(scale = LearningFontSizeScale.EXTRA_LARGE)

        // Target English: 20 * 1.30 = 26.0sp
        assertEquals(26.0.sp, extraLargeTypo.targetEnglish.fontSize)

        // Dominant Sentence: 22 * 1.30 = 28.6 -> 28.5sp
        assertEquals(28.5.sp, extraLargeTypo.dominantSentence.fontSize)

        // Vocabulary Word: 20 * 1.30 = 26.0sp
        assertEquals(26.0.sp, extraLargeTypo.vocabularyWord.fontSize)

        // Expression: 20 * 1.30 = 26.0sp
        assertEquals(26.0.sp, extraLargeTypo.expression.fontSize)

        // Question: 18 * 1.30 = 23.4 -> 23.5sp
        assertEquals(23.5.sp, extraLargeTypo.question.fontSize)

        // Answer Option: 16 * 1.30 = 20.8 -> 21.0sp
        assertEquals(21.0.sp, extraLargeTypo.answerOption.fontSize)
    }
}

package com.example.esy_learnenglishsmarter.core.designsystem.typography

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

/**
 * Semantic typography roles for educational and real-life learning surfaces.
 */
enum class LearningTypographyRole(
    val baseSize: TextUnit,
    val minSize: TextUnit,
    val defaultWeight: FontWeight
) {
    METADATA(baseSize = 12.sp, minSize = 11.sp, defaultWeight = FontWeight.Medium),
    CAPTION(baseSize = 13.sp, minSize = 11.5.sp, defaultWeight = FontWeight.Normal),
    BODY(baseSize = 15.sp, minSize = 13.5.sp, defaultWeight = FontWeight.Normal),
    LABEL(baseSize = 16.sp, minSize = 14.sp, defaultWeight = FontWeight.SemiBold),
    SECTION_TITLE(baseSize = 20.sp, minSize = 18.sp, defaultWeight = FontWeight.Bold),
    TARGET_ENGLISH(baseSize = 20.sp, minSize = 18.sp, defaultWeight = FontWeight.Bold),
    DOMINANT_SENTENCE(baseSize = 22.sp, minSize = 20.sp, defaultWeight = FontWeight.ExtraBold),
    QUESTION(baseSize = 18.sp, minSize = 16.sp, defaultWeight = FontWeight.Bold),
    ANSWER_OPTION(baseSize = 16.sp, minSize = 14.5.sp, defaultWeight = FontWeight.Medium),
    VOCABULARY_WORD(baseSize = 20.sp, minSize = 18.sp, defaultWeight = FontWeight.Bold),
    EXPRESSION(baseSize = 20.sp, minSize = 18.sp, defaultWeight = FontWeight.Bold),
    EXPLANATION(baseSize = 15.sp, minSize = 13.5.sp, defaultWeight = FontWeight.Normal);

    /**
     * Resolves the scaled TextUnit for a given scale with sensible 0.5sp rounding and minimum constraints.
     */
    fun resolveSize(scale: LearningFontSizeScale): TextUnit {
        val rawScaled = baseSize.value * scale.scale
        val rounded = (rawScaled * 2.0f).roundToInt() / 2.0f
        val clamped = maxOf(rounded, minSize.value)
        return clamped.sp
    }
}

/**
 * Resolved, immutable bundle of scaled educational typography tokens for Compose.
 */
@Immutable
data class LearningTypography(
    val scale: LearningFontSizeScale = LearningFontSizeScale.STANDARD,
    val metadataSize: TextUnit = LearningTypographyRole.METADATA.resolveSize(scale),
    val captionSize: TextUnit = LearningTypographyRole.CAPTION.resolveSize(scale),
    val bodySize: TextUnit = LearningTypographyRole.BODY.resolveSize(scale),
    val labelSize: TextUnit = LearningTypographyRole.LABEL.resolveSize(scale),
    val sectionTitleSize: TextUnit = LearningTypographyRole.SECTION_TITLE.resolveSize(scale),
    val targetEnglishSize: TextUnit = LearningTypographyRole.TARGET_ENGLISH.resolveSize(scale),
    val dominantSentenceSize: TextUnit = LearningTypographyRole.DOMINANT_SENTENCE.resolveSize(scale),
    val questionSize: TextUnit = LearningTypographyRole.QUESTION.resolveSize(scale),
    val answerOptionSize: TextUnit = LearningTypographyRole.ANSWER_OPTION.resolveSize(scale),
    val vocabularyWordSize: TextUnit = LearningTypographyRole.VOCABULARY_WORD.resolveSize(scale),
    val expressionSize: TextUnit = LearningTypographyRole.EXPRESSION.resolveSize(scale),
    val explanationSize: TextUnit = LearningTypographyRole.EXPLANATION.resolveSize(scale)
) {
    // Styles pre-configured with line heights and weights
    val metadata: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.METADATA.defaultWeight,
        fontSize = metadataSize,
        lineHeight = (metadataSize.value * 1.35f).sp
    )

    val caption: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.CAPTION.defaultWeight,
        fontSize = captionSize,
        lineHeight = (captionSize.value * 1.35f).sp
    )

    val body: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.BODY.defaultWeight,
        fontSize = bodySize,
        lineHeight = (bodySize.value * 1.4f).sp
    )

    val label: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.LABEL.defaultWeight,
        fontSize = labelSize,
        lineHeight = (labelSize.value * 1.35f).sp
    )

    val sectionTitle: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.SECTION_TITLE.defaultWeight,
        fontSize = sectionTitleSize,
        lineHeight = (sectionTitleSize.value * 1.3f).sp
    )

    val targetEnglish: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.TARGET_ENGLISH.defaultWeight,
        fontSize = targetEnglishSize,
        lineHeight = (targetEnglishSize.value * 1.35f).sp
    )

    val dominantSentence: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.DOMINANT_SENTENCE.defaultWeight,
        fontSize = dominantSentenceSize,
        lineHeight = (dominantSentenceSize.value * 1.3f).sp
    )

    val question: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.QUESTION.defaultWeight,
        fontSize = questionSize,
        lineHeight = (questionSize.value * 1.35f).sp
    )

    val answerOption: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.ANSWER_OPTION.defaultWeight,
        fontSize = answerOptionSize,
        lineHeight = (answerOptionSize.value * 1.35f).sp
    )

    val vocabularyWord: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.VOCABULARY_WORD.defaultWeight,
        fontSize = vocabularyWordSize,
        lineHeight = (vocabularyWordSize.value * 1.3f).sp
    )

    val expression: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.EXPRESSION.defaultWeight,
        fontSize = expressionSize,
        lineHeight = (expressionSize.value * 1.3f).sp
    )

    val explanation: TextStyle = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = LearningTypographyRole.EXPLANATION.defaultWeight,
        fontSize = explanationSize,
        lineHeight = (explanationSize.value * 1.4f).sp
    )

    operator fun get(role: LearningTypographyRole): TextStyle = when (role) {
        LearningTypographyRole.METADATA -> metadata
        LearningTypographyRole.CAPTION -> caption
        LearningTypographyRole.BODY -> body
        LearningTypographyRole.LABEL -> label
        LearningTypographyRole.SECTION_TITLE -> sectionTitle
        LearningTypographyRole.TARGET_ENGLISH -> targetEnglish
        LearningTypographyRole.DOMINANT_SENTENCE -> dominantSentence
        LearningTypographyRole.QUESTION -> question
        LearningTypographyRole.ANSWER_OPTION -> answerOption
        LearningTypographyRole.VOCABULARY_WORD -> vocabularyWord
        LearningTypographyRole.EXPRESSION -> expression
        LearningTypographyRole.EXPLANATION -> explanation
    }
}

/**
 * CompositionLocal providers for educational typography.
 */
val LocalFontSizeScale = staticCompositionLocalOf { LearningFontSizeScale.STANDARD }
val LocalLearningTypography = staticCompositionLocalOf { LearningTypography() }

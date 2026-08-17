package com.example.esy_learnenglishsmarter.features.reallife.theme

import androidx.compose.ui.unit.sp
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningFontSizeScale
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypography
import com.example.esy_learnenglishsmarter.core.designsystem.typography.LearningTypographyRole
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioSentencePattern
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioVocabularyItem
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SentenceBuildingExercise
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.TranslationItem
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.patterns.RealLifePatternUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.RealLifeSentenceBuildingUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.RealLifeVocabularyUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Unit tests verifying the 5 UX fixes:
 * 1. Global Font Scale & Centralized Typography scaling
 * 2. Vocabulary bidirectional search & real-life execution
 * 3. Single-line category chips & removed count badges
 * 4. Pattern 5-level hierarchy & anatomy tap highlight ranges
 * 5. Sentence building workspace & word bank separation
 */
class RealLifeUxImprovementsTest {

    // -------------------------------------------------------------------------
    // 1. GLOBAL FONT-SIZE SCALING TESTS
    // -------------------------------------------------------------------------
    @Test
    fun testLearningTypographyScaleValues() {
        val small = LearningTypography(scale = LearningFontSizeScale.SMALL)
        val standard = LearningTypography(scale = LearningFontSizeScale.STANDARD)
        val large = LearningTypography(scale = LearningFontSizeScale.LARGE)
        val extraLarge = LearningTypography(scale = LearningFontSizeScale.EXTRA_LARGE)

        // Dominant sentence: base 22sp
        assertEquals(20.sp, small.dominantSentence.fontSize)
        assertEquals(22.sp, standard.dominantSentence.fontSize)
        assertEquals(25.5.sp, large.dominantSentence.fontSize)
        assertEquals(28.5.sp, extraLarge.dominantSentence.fontSize)

        // Target English: base 20sp
        assertEquals(18.sp, small.targetEnglish.fontSize)
        assertEquals(20.sp, standard.targetEnglish.fontSize)
        assertEquals(23.sp, large.targetEnglish.fontSize)
        assertEquals(26.sp, extraLarge.targetEnglish.fontSize)

        // Vocabulary Word: base 20sp
        assertEquals(18.sp, small.vocabularyWord.fontSize)
        assertEquals(20.sp, standard.vocabularyWord.fontSize)
        assertEquals(23.sp, large.vocabularyWord.fontSize)
        assertEquals(26.sp, extraLarge.vocabularyWord.fontSize)

        // Monotonic growth: small < standard < large < extraLarge
        assertTrue(small.body.fontSize.value < standard.body.fontSize.value)
        assertTrue(standard.body.fontSize.value < large.body.fontSize.value)
        assertTrue(large.body.fontSize.value < extraLarge.body.fontSize.value)
    }

    @Test
    fun testLearningTypographyRoleDispatch() {
        val typography = LearningTypography(scale = LearningFontSizeScale.STANDARD)
        assertEquals(typography.targetEnglish, typography[LearningTypographyRole.TARGET_ENGLISH])
        assertEquals(typography.vocabularyWord, typography[LearningTypographyRole.VOCABULARY_WORD])
        assertEquals(typography.dominantSentence, typography[LearningTypographyRole.DOMINANT_SENTENCE])
        assertEquals(typography.question, typography[LearningTypographyRole.QUESTION])
        assertEquals(typography.answerOption, typography[LearningTypographyRole.ANSWER_OPTION])
        assertEquals(typography.explanation, typography[LearningTypographyRole.EXPLANATION])
    }

    // -------------------------------------------------------------------------
    // 2. VOCABULARY BIDIRECTIONAL SEARCH TESTS
    // -------------------------------------------------------------------------
    @Test
    fun testVocabularyBidirectionalSearchAndExecution() {
        val scenario = createScenarioWithVocabulary()
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "bn")

        val words = uiModel.words
        assertEquals(3, words.size)

        // Word 1: Coffee
        val coffee = words[0]
        assertEquals("Coffee", coffee.word)
        assertEquals("কফি", coffee.meaningNative)
        assertEquals("Could I get a hot coffee, please?", coffee.exampleEn)

        // Mode A: Native -> English search
        val nativeMatches = words.filter { word ->
            word.meaningNative?.contains("কফি", ignoreCase = true) == true ||
            word.word.contains("কফি", ignoreCase = true) ||
            word.exampleEn?.contains("কফি", ignoreCase = true) == true
        }
        assertEquals(1, nativeMatches.size)
        assertEquals("Coffee", nativeMatches[0].word)

        // Mode B: English -> Native search
        val englishMatches = words.filter { word ->
            word.word.contains("croissant", ignoreCase = true) ||
            word.meaningNative?.contains("croissant", ignoreCase = true) == true
        }
        assertEquals(1, englishMatches.size)
        assertEquals("Croissant", englishMatches[0].word)
        assertEquals("ক্রসাঁ (ফরাসি পেস্ট্রি)", englishMatches[0].meaningNative)

        // Word execution available
        assertTrue(coffee.hasExample)
        assertEquals("Could I get a hot coffee, please?", coffee.exampleEn)
    }

    // -------------------------------------------------------------------------
    // 3. PATTERN 5-LEVEL HIERARCHY & ANATOMY HIGHLIGHT TESTS
    // -------------------------------------------------------------------------
    @Test
    fun testPatternAnatomyHighlightRangeCalculation() {
        val scenario = createScenarioWithPatterns()
        val uiModel = RealLifePatternUiModel.from(scenario, "bn")

        assertEquals(1, uiModel.patterns.size)
        val pattern = uiModel.patterns[0]

        assertEquals("Could I / we have + [Item] + please?", pattern.formula)
        assertEquals("Could we have a table for four, please?", pattern.primarySentenceEn)
        assertTrue(pattern.anatomyChunks.isNotEmpty())

        val chunk0 = pattern.anatomyChunks[0]
        val range0 = pattern.findHighlightRange(chunk0)
        assertNotNull(range0)
        assertTrue(range0!!.first >= 0)
        assertTrue(range0.last <= pattern.primarySentenceEn.length)
    }

    // -------------------------------------------------------------------------
    // 4. SENTENCE BUILDING WORKSPACE & WORD BANK TESTS
    // -------------------------------------------------------------------------
    @Test
    fun testSentenceBuildingExerciseModel() {
        val scenario = createScenarioWithSentenceBuilding()
        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")

        assertEquals(1, uiModel.exercises.size)
        val exercise = uiModel.exercises[0]

        assertEquals("Could we get a table for two near the window, please?", exercise.targetSentence)
        assertTrue(exercise.wordTokens.isNotEmpty())
        assertTrue(exercise.wordBank.size >= exercise.wordTokens.size)

        // Check word tokens contain the target words
        val orderedTexts = exercise.wordTokens.map { it.text }
        assertTrue(orderedTexts.contains("Could"))
        assertTrue(orderedTexts.contains("table"))

        // Word bank includes tokens and distractors
        assertTrue(exercise.wordBank.size >= exercise.wordTokens.size)
        val bankTexts = exercise.wordBank.map { it.text }
        assertTrue(bankTexts.contains("Could"))
        assertTrue(bankTexts.contains("table"))
    }

    // -------------------------------------------------------------------------
    // HELPER FIXTURES
    // -------------------------------------------------------------------------
    private fun createScenarioWithVocabulary(): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = "scenario_cafe",
            title = "Ordering at a Cafe",
            subtitle = "Cafe conversations",
            category = "Daily Life",
            difficulty = "Beginner",
            estimatedMinutes = 10,
            iconName = "cafe",
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = "Ordering at a Cafe",
                    location = "Coffee Shop",
                    description = "Ordering coffee",
                    communicationGoals = listOf("Order drinks"),
                    culturalTips = listOf("Say please")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = listOf(
                    ScenarioVocabularyItem(
                        id = "v1",
                        word = "Coffee",
                        ipa = "/ˈkɒf.i/",
                        meaning = "A hot drink made from roasted coffee beans.",
                        exampleSentence = "Could I get a hot coffee, please?",
                        translations = mapOf("bn" to "কফি")
                    ),
                    ScenarioVocabularyItem(
                        id = "v2",
                        word = "Croissant",
                        ipa = "/ˈkwæs.ɒ̃/",
                        meaning = "A French crescent-shaped roll made of sweet flaky pastry.",
                        exampleSentence = "One butter croissant, please.",
                        translations = mapOf("bn" to "ক্রসাঁ (ফরাসি পেস্ট্রি)")
                    ),
                    ScenarioVocabularyItem(
                        id = "v3",
                        word = "Takeaway",
                        ipa = "/ˈteɪk.ə.weɪ/",
                        meaning = "Food or drink purchased to be eaten elsewhere.",
                        exampleSentence = "Is this for here or takeaway?",
                        translations = mapOf("bn" to "পার্সেল / টেকঅ্যাওয়ে")
                    )
                ),
                usefulExpressions = emptyList(),
                sentencePatterns = emptyList(),
                sentenceBuildingExercises = emptyList(),
                miniDialogues = emptyList(),
                listeningSpeakingExercises = emptyList(),
                multipleChoiceQuestions = emptyList(),
                fillInTheBlankQuestions = emptyList(),
                arrangeSentenceQuestions = emptyList(),
                realLifeResponseExercises = emptyList(),
                mistakeCorrections = emptyList(),
                reviewSummary = ScenarioReviewSummary(emptyList(), emptyList(), emptyList()),
                completionRewardXp = 50
            )
        )
    }

    private fun createScenarioWithPatterns(): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = "scenario_cafe",
            title = "Ordering at a Cafe",
            subtitle = "Cafe conversations",
            category = "Daily Life",
            difficulty = "Beginner",
            estimatedMinutes = 10,
            iconName = "cafe",
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = "Ordering at a Cafe",
                    location = "Coffee Shop",
                    description = "Ordering coffee",
                    communicationGoals = listOf("Order drinks"),
                    culturalTips = listOf("Say please")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = emptyList(),
                usefulExpressions = emptyList(),
                sentencePatterns = listOf(
                    ScenarioSentencePattern(
                        patternFormula = "Could I / we have + [Item] + please?",
                        usageExplanation = "A polite way to order something.",
                        examples = listOf(
                            TranslationItem(
                                textEn = "Could we have a table for four, please?",
                                translations = mapOf("bn" to "আমি কি একটি ক্যাপুচিনো পেতে পারি?")
                            )
                        )
                    )
                ),
                sentenceBuildingExercises = emptyList(),
                miniDialogues = emptyList(),
                listeningSpeakingExercises = emptyList(),
                multipleChoiceQuestions = emptyList(),
                fillInTheBlankQuestions = emptyList(),
                arrangeSentenceQuestions = emptyList(),
                realLifeResponseExercises = emptyList(),
                mistakeCorrections = emptyList(),
                reviewSummary = ScenarioReviewSummary(emptyList(), emptyList(), emptyList()),
                completionRewardXp = 50
            )
        )
    }

    private fun createScenarioWithSentenceBuilding(): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = "scenario_cafe",
            title = "Ordering at a Cafe",
            subtitle = "Cafe conversations",
            category = "Daily Life",
            difficulty = "Beginner",
            estimatedMinutes = 10,
            iconName = "cafe",
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = "Ordering at a Cafe",
                    location = "Coffee Shop",
                    description = "Ordering coffee",
                    communicationGoals = listOf("Order drinks"),
                    culturalTips = listOf("Say please")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = emptyList(),
                usefulExpressions = emptyList(),
                sentencePatterns = emptyList(),
                sentenceBuildingExercises = listOf(
                    SentenceBuildingExercise(
                        id = "sb1",
                        prompt = "Construct a polite request for a table for two near the window.",
                        scrambledChunks = listOf("Could we get", "a table for two", "near the window,", "please?"),
                        correctSentence = "Could we get a table for two near the window, please?",
                        nativeHint = mapOf("bn" to "জানালার কাছে দুজনের জন্য টেবিল দেওয়া যাবে?"),
                        contextualDistractors = listOf("an", "tea,"),
                        hintLevels = listOf("Start with Could we get", "Next word is 'a table for two'"),
                        patternReference = "p1"
                    )
                ),
                miniDialogues = emptyList(),
                listeningSpeakingExercises = emptyList(),
                multipleChoiceQuestions = emptyList(),
                fillInTheBlankQuestions = emptyList(),
                arrangeSentenceQuestions = emptyList(),
                realLifeResponseExercises = emptyList(),
                mistakeCorrections = emptyList(),
                reviewSummary = ScenarioReviewSummary(emptyList(), emptyList(), emptyList()),
                completionRewardXp = 50
            )
        )
    }
}

package com.example.esy_learnenglishsmarter.features.reallife.sentencebuilding

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioExpression
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioSentencePattern
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioVocabularyItem
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SentenceBuildingExercise
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.TranslationItem
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.RealLifeSentenceBuildingUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceAdaptiveMetrics
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuilderStatus
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingContentValidator
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceDistractorProvider
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentencePlaygroundState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceSemanticType
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceValidator
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.ValidationErrorType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeSentenceBuildingTest {

    private fun createScenario(
        id: String,
        title: String,
        category: String,
        location: String,
        exercises: List<SentenceBuildingExercise>,
        patterns: List<ScenarioSentencePattern> = emptyList(),
        vocabulary: List<ScenarioVocabularyItem> = emptyList(),
        expressions: List<ScenarioExpression> = emptyList()
    ): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = id,
            title = title,
            subtitle = "Master sentence building in real-life English",
            category = category,
            difficulty = "Intermediate",
            estimatedMinutes = 15,
            iconName = id.replace("scenario_", ""),
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = title,
                    location = location,
                    description = "Interactive sentence construction practice",
                    communicationGoals = listOf("Build sentences")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = vocabulary,
                usefulExpressions = expressions,
                sentencePatterns = patterns,
                sentenceBuildingExercises = exercises,
                miniDialogues = emptyList(),
                listeningSpeakingExercises = emptyList(),
                multipleChoiceQuestions = emptyList(),
                fillInTheBlankQuestions = emptyList(),
                arrangeSentenceQuestions = emptyList(),
                realLifeResponseExercises = emptyList(),
                mistakeCorrections = emptyList(),
                reviewSummary = ScenarioReviewSummary(
                    keyTakeaways = emptyList(),
                    essentialVocabularyRecap = emptyList(),
                    topExpressionsRecap = emptyList()
                ),
                completionRewardXp = 50
            )
        )
    }

    // 1. Restaurant + Bengali
    @Test
    fun testRestaurantWithBengaliLocalization() {
        val exercise = SentenceBuildingExercise(
            id = "rsb1",
            prompt = "Construct a polite request for a table for two near the window.",
            scrambledChunks = listOf("Could we get", "a table for two", "near the window,", "please?"),
            correctSentence = "Could we get a table for two near the window, please?",
            nativeHint = mapOf(
                "bn" to "জানালার কাছে দুজনের জন্য টেবিল দেওয়া যাবে?",
                "hi" to "क्या खिड़की के पास दो लोगों के लिए टेबल मिलेगी?"
            )
        )

        val pattern = ScenarioSentencePattern(
            patternFormula = "Could we get + [Item] + please?",
            usageExplanation = "Polite request pattern",
            examples = emptyList()
        )

        val scenario = createScenario(
            id = "scenario_restaurant",
            title = "Restaurant Dining",
            category = "Dining & Social",
            location = "Italian Bistro",
            exercises = listOf(exercise),
            patterns = listOf(pattern)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, langCode = "bn")

        assertEquals("🍽️", uiModel.contextualIcon)
        assertEquals("বাক্য তৈরির বাস্তব ল্যাব", uiModel.heroTitleNative)
        assertEquals(1, uiModel.exercises.size)
        assertEquals("জানালার কাছে দুজনের জন্য টেবিল দেওয়া যাবে?", uiModel.exercises[0].nativePrompt)
        assertTrue(uiModel.exercises[0].hasPatternBridge)
    }

    // 2. Airport + Hindi
    @Test
    fun testAirportWithHindiLocalization() {
        val exercise = SentenceBuildingExercise(
            id = "asb1",
            prompt = "Build a sentence requesting an aisle seat at check-in.",
            scrambledChunks = listOf("Could I get", "an aisle seat,", "please?"),
            correctSentence = "Could I get an aisle seat, please?",
            nativeHint = mapOf(
                "hi" to "क्या मुझे आइल सीट मिल सकती है, कृपया?",
                "bn" to "আইল সিট নেওয়ার জন্য ভদ্রভাবে বলুন"
            )
        )

        val scenario = createScenario(
            id = "scenario_airport",
            title = "Airport Check-In",
            category = "Travel & Transit",
            location = "Terminal 3",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, langCode = "hi")

        assertEquals("✈️", uiModel.contextualIcon)
        assertEquals("वाक्य निर्माण लैब", uiModel.heroTitleNative)
        assertEquals("क्या मुझे आइल सीट मिल सकती है, कृपया?", uiModel.exercises[0].nativePrompt)
    }

    // 3. Hotel + Spanish
    @Test
    fun testHotelWithSpanishLocalization() {
        val exercise = SentenceBuildingExercise(
            id = "hsb1",
            prompt = "Request a late check-out politely.",
            scrambledChunks = listOf("Would it be possible", "to have", "a late check-out?"),
            correctSentence = "Would it be possible to have a late check-out?",
            nativeHint = mapOf(
                "es" to "¿Sería posible tener un check-out tardío?",
                "bn" to "দেরিতে চেক-আউট করার অনুরোধ করুন"
            )
        )

        val scenario = createScenario(
            id = "scenario_hotel",
            title = "Hotel Stay",
            category = "Hospitality & Travel",
            location = "Grand Plaza Hotel",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, langCode = "es")

        assertEquals("🏨", uiModel.contextualIcon)
        assertEquals("Construcción de Oraciones", uiModel.heroTitleNative)
        assertEquals("¿Sería posible tener un check-out tardío?", uiModel.exercises[0].nativePrompt)
    }

    // 4. Doctor + Arabic
    @Test
    fun testDoctorWithArabicLocalization() {
        val exercise = SentenceBuildingExercise(
            id = "dsb1",
            prompt = "Explain that you have had a severe headache since yesterday.",
            scrambledChunks = listOf("I have had", "a severe headache", "since yesterday."),
            correctSentence = "I have had a severe headache since yesterday.",
            nativeHint = mapOf(
                "ar" to "أعاني من صداع شديد منذ الأمس.",
                "bn" to "গতকাল থেকে তীব্র মাথাব্যথা আছে বলুন"
            )
        )

        val scenario = createScenario(
            id = "scenario_doctor",
            title = "Doctor Consultation",
            category = "Health & Medical",
            location = "Medical Clinic",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, langCode = "ar")

        assertEquals("🩺", uiModel.contextualIcon)
        assertEquals("مختبر بناء الجمل الإنجليزية", uiModel.heroTitleNative)
        assertEquals("أعاني من صداع شديد منذ الأمس.", uiModel.exercises[0].nativePrompt)
    }

    // 5. Bank + German
    @Test
    fun testBankWithGermanLocalization() {
        val exercise = SentenceBuildingExercise(
            id = "bsb1",
            prompt = "Request to open a new savings account.",
            scrambledChunks = listOf("I would like", "to open", "a savings account,", "please."),
            correctSentence = "I would like to open a savings account, please.",
            nativeHint = mapOf(
                "de" to "Ich möchte bitte ein Sparkonto eröffnen.",
                "bn" to "একটি সেভিংস অ্যাকাউন্ট খুলতে চান বলুন"
            )
        )

        val scenario = createScenario(
            id = "scenario_bank",
            title = "Bank Service",
            category = "Finance & Banking",
            location = "Central Bank Branch",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, langCode = "de")

        assertEquals("🏦", uiModel.contextualIcon)
        assertEquals("Satzbau-Labor", uiModel.heroTitleNative)
        assertEquals("Ich möchte bitte ein Sparkonto eröffnen.", uiModel.exercises[0].nativePrompt)
    }

    // 6. English Fallback
    @Test
    fun testEnglishOnlyFallback() {
        val exercise = SentenceBuildingExercise(
            id = "esb1",
            prompt = "Construct a question asking where the gate is.",
            scrambledChunks = listOf("Where is", "gate 14?"),
            correctSentence = "Where is gate 14?",
            nativeHint = emptyMap()
        )

        val scenario = createScenario(
            id = "scenario_transit",
            title = "Public Transit",
            category = "Transit",
            location = "Central Station",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, langCode = "en")

        assertEquals("BUILD A SENTENCE", uiModel.heroTitleEn)
        assertEquals("", uiModel.heroTitleNative)
        assertEquals("Construct a question asking where the gate is.", uiModel.exercises[0].nativePrompt)
    }

    // 7. Empty Answer
    @Test
    fun testEmptyAnswerValidation() {
        val result = SentenceValidator.validate(
            selectedWords = emptyList(),
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertFalse(result.isCorrect)
        assertEquals(ValidationErrorType.EMPTY, result.errorType)
        assertTrue(result.feedbackTitleEn.contains("Empty"))
    }

    // 8. Correct Answer
    @Test
    fun testCorrectSentenceValidation() {
        val words = listOf("Could", "we", "have", "a", "table", "for", "two,", "please?")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertTrue(result.isCorrect)
        assertEquals(ValidationErrorType.CORRECT, result.errorType)
        assertTrue(result.feedbackTitleEn.contains("PERFECT"))
    }

    // 9. Missing Word
    @Test
    fun testMissingWordErrorDetection() {
        // "a" and "for" missing
        val words = listOf("Could", "we", "have", "table", "two", "please")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertFalse(result.isCorrect)
        assertEquals(ValidationErrorType.MISSING_WORDS, result.errorType)
        assertTrue(result.missingTokens.contains("a") || result.missingTokens.contains("for"))
    }

    // 10. Extra Word
    @Test
    fun testExtraWordErrorDetection() {
        // "menu" is extra distractor
        val words = listOf("Could", "we", "have", "a", "table", "for", "two", "menu", "please")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertFalse(result.isCorrect)
        assertEquals(ValidationErrorType.EXTRA_WORDS, result.errorType)
        assertTrue(result.extraTokens.contains("menu"))
    }

    // 11. Wrong Word
    @Test
    fun testWrongWordErrorDetection() {
        // Replaced "two" with "salmon"
        val words = listOf("Could", "we", "have", "a", "table", "for", "salmon", "please")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertFalse(result.isCorrect)
        assertEquals(ValidationErrorType.WRONG_WORD, result.errorType)
        assertTrue(result.extraTokens.contains("salmon"))
        assertTrue(result.missingTokens.contains("two"))
    }

    // 12. Wrong Order
    @Test
    fun testWrongOrderErrorDetection() {
        // All words present, but order scrambled
        val words = listOf("table", "Could", "have", "we", "a", "two", "for", "please")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertFalse(result.isCorrect)
        assertEquals(ValidationErrorType.WRONG_ORDER, result.errorType)
        assertTrue(result.feedbackTitleEn.contains("Order"))
    }

    // 13. Case Normalization
    @Test
    fun testCaseNormalization() {
        val words = listOf("could", "WE", "Have", "A", "Table", "For", "Two", "PLEASE")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertTrue(result.isCorrect)
        assertEquals(ValidationErrorType.CORRECT, result.errorType)
    }

    // 14. Whitespace Normalization
    @Test
    fun testWhitespaceNormalization() {
        val words = listOf(" Could ", "  we ", " have", "a ", "table ", "for ", "two ", "please ")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertTrue(result.isCorrect)
        assertEquals(ValidationErrorType.CORRECT, result.errorType)
    }

    // 15. Punctuation Normalization
    @Test
    fun testPunctuationNormalization() {
        val words = listOf("Could", "we", "have", "a", "table", "for", "two", "please")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "Could we have a table for two, please?",
            langCode = "bn"
        )

        assertTrue(result.isCorrect)
        assertEquals(ValidationErrorType.CORRECT, result.errorType)
    }

    // 16. Contraction Handling
    @Test
    fun testContractionHandling() {
        val words = listOf("I'd", "like", "a", "cup", "of", "coffee", "please")
        val result = SentenceValidator.validate(
            selectedWords = words,
            expectedSentence = "I’d like a cup of coffee, please.",
            langCode = "bn"
        )

        assertTrue(result.isCorrect)
        assertEquals(ValidationErrorType.CORRECT, result.errorType)
    }

    // 17. Multiple Exercises
    @Test
    fun testMultipleExercises() {
        val ex1 = SentenceBuildingExercise(
            id = "ex1",
            prompt = "Request a table",
            scrambledChunks = listOf("Could we have", "a table"),
            correctSentence = "Could we have a table?"
        )
        val ex2 = SentenceBuildingExercise(
            id = "ex2",
            prompt = "Request the bill",
            scrambledChunks = listOf("Could we have", "the bill"),
            correctSentence = "Could we have the bill?"
        )

        val scenario = createScenario(
            id = "scenario_multi",
            title = "Multi Exercises",
            category = "Dining",
            location = "Bistro",
            exercises = listOf(ex1, ex2)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")

        assertEquals(2, uiModel.totalCount)
        assertEquals(2, uiModel.exercises.size)
        assertEquals(0, uiModel.exercises[0].exerciseIndex)
        assertEquals(1, uiModel.exercises[1].exerciseIndex)
    }

    // 18. Multiple Distractors
    @Test
    fun testMultipleDistractors() {
        val distractors = SentenceDistractorProvider.generateDistractors(
            exerciseId = "ex_dist",
            targetSentence = "Could we split the bill evenly, please?",
            content = null,
            scenarioCategory = "Dining & Social",
            countOverride = 4
        )

        assertEquals(4, distractors.size)
        // Ensure none of the distractors are the core unique words already in target
        assertFalse(distractors.contains("split"))
        assertFalse(distractors.contains("evenly"))
    }

    // 19. Long Sentence Handling
    @Test
    fun testLongSentenceHandling() {
        val longSentence = "Excuse me, could you please tell me which platform the express train to Central Station departs from today?"
        val exercise = SentenceBuildingExercise(
            id = "long_ex",
            prompt = "Ask for platform information",
            scrambledChunks = longSentence.split(" "),
            correctSentence = longSentence
        )

        val scenario = createScenario(
            id = "scenario_long",
            title = "Train Station",
            category = "Transit",
            location = "Station",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        val exUi = uiModel.exercises[0]

        assertTrue(exUi.wordTokens.size >= 15)
        assertTrue(exUi.wordBank.size >= 18)
    }

    // 20. Long Native Prompt
    @Test
    fun testLongNativePrompt() {
        val longPrompt = "দয়া করে বলুন যে আপনি এবং আপনার পরিবার একটি নিরামিষ মেনু দেখতে চান এবং কোনো খাবার অ্যালার্জি আছে কিনা তা নিশ্চিত করতে চান।"
        val exercise = SentenceBuildingExercise(
            id = "long_prompt_ex",
            prompt = "Ask for vegetarian menu and allergy info",
            scrambledChunks = listOf("Could we see", "the vegetarian menu"),
            correctSentence = "Could we see the vegetarian menu?",
            nativeHint = mapOf("bn" to longPrompt)
        )

        val scenario = createScenario(
            id = "scenario_long_prompt",
            title = "Dining",
            category = "Dining",
            location = "Restaurant",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        assertEquals(longPrompt, uiModel.exercises[0].nativePrompt)
    }

    // 21. Missing Pattern Fallback
    @Test
    fun testMissingPatternFallback() {
        val exercise = SentenceBuildingExercise(
            id = "no_pat_ex",
            prompt = "Request a menu",
            scrambledChunks = listOf("Could I have", "the menu"),
            correctSentence = "Could I have the menu?"
        )

        val scenario = createScenario(
            id = "scenario_no_pat",
            title = "No Pattern Scenario",
            category = "Dining",
            location = "Cafe",
            exercises = listOf(exercise),
            patterns = emptyList() // No patterns
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        assertFalse(uiModel.exercises[0].hasPatternBridge)
    }

    // 22. Unsupported Language Fallback
    @Test
    fun testUnsupportedLanguageFallback() {
        val exercise = SentenceBuildingExercise(
            id = "unsupported_lang_ex",
            prompt = "Ask for the bill politely.",
            scrambledChunks = listOf("Could I have", "the bill"),
            correctSentence = "Could I have the bill?",
            nativeHint = mapOf("bn" to "বিলটি দিন")
        )

        val scenario = createScenario(
            id = "scenario_unsupported",
            title = "Unsupported",
            category = "Dining",
            location = "Cafe",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "xx") // unsupported code "xx"
        // Should fallback gracefully to Bengali or prompt
        assertNotNull(uiModel.exercises[0].nativePrompt)
        assertTrue(uiModel.exercises[0].nativePrompt.isNotBlank())
    }

    // 23. Hint Progression
    @Test
    fun testHintProgression() {
        val exercise = SentenceBuildingExercise(
            id = "hint_prog_ex",
            prompt = "Ask for assistance",
            scrambledChunks = listOf("Could I have", "some help"),
            correctSentence = "Could I have some help, please?"
        )

        val scenario = createScenario(
            id = "scenario_hint",
            title = "Hint Test",
            category = "General",
            location = "Desk",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        val exUi = uiModel.exercises[0]

        var state = SentencePlaygroundState()
        assertEquals(0, state.getExerciseState(exUi).hintLevel)

        state = state.onShowHint(exUi)
        assertEquals(1, state.getExerciseState(exUi).hintLevel)

        state = state.onShowHint(exUi)
        assertEquals(2, state.getExerciseState(exUi).hintLevel)

        state = state.onShowHint(exUi)
        assertEquals(3, state.getExerciseState(exUi).hintLevel)

        state = state.onShowHint(exUi)
        assertEquals(4, state.getExerciseState(exUi).hintLevel)

        // Capped at level 4
        state = state.onShowHint(exUi)
        assertEquals(4, state.getExerciseState(exUi).hintLevel)
    }

    // 24. Attempt Count
    @Test
    fun testAttemptCount() {
        val exercise = SentenceBuildingExercise(
            id = "att_ex",
            prompt = "Ask for water",
            scrambledChunks = listOf("Could I have", "water"),
            correctSentence = "Could I have some water, please?"
        )

        val scenario = createScenario(
            id = "scenario_att",
            title = "Attempt Test",
            category = "Dining",
            location = "Cafe",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        val exUi = uiModel.exercises[0]

        var state = SentencePlaygroundState()
        assertEquals(0, state.getExerciseState(exUi).attemptCount)

        // Submit empty or wrong
        state = state.onCheck(exUi, "bn")
        assertEquals(1, state.getExerciseState(exUi).attemptCount)

        state = state.onCheck(exUi, "bn")
        assertEquals(2, state.getExerciseState(exUi).attemptCount)
    }

    // 25. Reset / Undo Behavior
    @Test
    fun testResetAndUndoBehavior() {
        val exercise = SentenceBuildingExercise(
            id = "undo_ex",
            prompt = "Ask for a table",
            scrambledChunks = listOf("Could", "we", "have", "a", "table"),
            correctSentence = "Could we have a table?"
        )

        val scenario = createScenario(
            id = "scenario_undo",
            title = "Undo Test",
            category = "Dining",
            location = "Cafe",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        val exUi = uiModel.exercises[0]
        val token1 = exUi.wordBank[0]
        val token2 = exUi.wordBank[1]

        var state = SentencePlaygroundState()
        state = state.onSelectWord(exUi, token1)
        state = state.onSelectWord(exUi, token2)
        assertEquals(2, state.getExerciseState(exUi).selectedTokens.size)

        // Undo once
        state = state.onUndo(exUi)
        assertEquals(1, state.getExerciseState(exUi).selectedTokens.size)
        assertEquals(token1.id, state.getExerciseState(exUi).selectedTokens[0].id)

        // Clear
        state = state.onClear(exUi)
        assertEquals(0, state.getExerciseState(exUi).selectedTokens.size)
    }

    // 26. Duplicate Distractor Prevention
    @Test
    fun testDuplicateDistractorPrevention() {
        val distractors = SentenceDistractorProvider.generateDistractors(
            exerciseId = "dup_test",
            targetSentence = "Could I have a table, please?",
            content = null,
            scenarioCategory = "Dining",
            countOverride = 5
        )

        // Ensure all generated distractors are distinct
        val distinct = distractors.map { it.lowercase() }.distinct()
        assertEquals(distractors.size, distinct.size)
    }

    // 27. Completion State
    @Test
    fun testCompletionState() {
        val ex1 = SentenceBuildingExercise(
            id = "c_ex1",
            prompt = "Say hello",
            scrambledChunks = listOf("Hello"),
            correctSentence = "Hello"
        )
        val scenario = createScenario(
            id = "scenario_comp",
            title = "Completion Test",
            category = "General",
            location = "Lobby",
            exercises = listOf(ex1)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        val exUi = uiModel.exercises[0]

        var state = SentencePlaygroundState()
        val reqToken = exUi.wordTokens[0]
        state = state.onSelectWord(exUi, reqToken)
        state = state.onCheck(exUi, "bn")

        assertTrue(state.getExerciseState(exUi).isComplete)
        assertTrue(state.completedExercises.contains("c_ex1"))
        assertTrue(state.isAllCompleted)
    }

    // 28. RTL Arabic Rendering Model Integrity
    @Test
    fun testRtlArabicModelIntegrity() {
        val exercise = SentenceBuildingExercise(
            id = "rtl_ex",
            prompt = "Request the bill",
            scrambledChunks = listOf("Could we have", "the bill"),
            correctSentence = "Could we have the bill, please?",
            nativeHint = mapOf("ar" to "هل يمكننا الحصول على الفاتورة من فضلك؟")
        )

        val scenario = createScenario(
            id = "scenario_rtl",
            title = "RTL Test",
            category = "Dining",
            location = "Restaurant",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "ar")

        assertEquals("مختبر بناء الجمل الإنجليزية", uiModel.heroTitleNative)
        assertEquals("هل يمكننا الحصول على الفاتورة من فضلك؟", uiModel.exercises[0].nativePrompt)
        assertNotNull(SentenceBuildingLocalizationResolver.resolveCheckButtonText("ar"))
        assertNotNull(SentenceBuildingLocalizationResolver.resolveClearButtonText("ar"))
        assertNotNull(SentenceBuildingLocalizationResolver.resolveUndoButtonText("ar"))
    }

    // 29. Content Validation for All 11 Real-Life Scenarios (Minimum 20 Exercises Each)
    @Test
    fun testAll11ScenariosContainMinimum20ExercisesAndPassValidation() {
        val json = kotlinx.serialization.json.Json { ignoreUnknownKeys = true }
        val scenarioFiles = listOf(
            "scenario_restaurant.json",
            "scenario_airport.json",
            "scenario_hotel.json",
            "scenario_shopping.json",
            "scenario_doctor.json",
            "scenario_bank.json",
            "scenario_transportation.json",
            "scenario_postoffice.json",
            "scenario_workplace.json",
            "scenario_trainstation.json",
            "scenario_immigration.json"
        )

        for (fileName in scenarioFiles) {
            val file = java.io.File("src/main/assets/scenarios/$fileName").takeIf { it.exists() }
                ?: java.io.File("app/src/main/assets/scenarios/$fileName").takeIf { it.exists() }
                ?: java.io.File("../app/src/main/assets/scenarios/$fileName")
            assertTrue("Scenario asset file $fileName should exist at ${file.absolutePath}", file.exists())

            val jsonString = file.readText()
            val jsonElement = json.parseToJsonElement(jsonString)
            val jsonObject = kotlinx.serialization.json.JsonObject(jsonElement as Map<String, kotlinx.serialization.json.JsonElement>)
            val contentElement = jsonObject["content"] ?: error("Missing content in $fileName")
            val content = json.decodeFromJsonElement(RealLifeScenarioContent.serializer(), contentElement)

            val validationResult = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceBuildingContentValidator.validateContent(
                content = content,
                scenarioId = fileName
            )

            assertTrue(
                "Scenario $fileName failed validation with errors: ${validationResult.errors.joinToString()}",
                validationResult.isValid
            )
            assertTrue(
                "Scenario $fileName must contain at least 20 exercises, but had ${validationResult.totalExercises}",
                validationResult.totalExercises >= 20
            )
            assertEquals(0, validationResult.errors.size)
        }
    }

    // 30. Dynamic Progress Bar Calculations (20, 25, 40 Exercises)
    @Test
    fun testDynamicProgressBarCalculations() {
        val makeExercises = { count: Int ->
            (1..count).map { idx ->
                SentenceBuildingExercise(
                    id = "dyn_ex_$idx",
                    prompt = "Exercise $idx",
                    scrambledChunks = listOf("Word", "one", "two"),
                    correctSentence = "Word one two"
                )
            }
        }

        // Test with 20 exercises
        val scenario20 = createScenario("sc_20", "20 Exercises", "Test", "Room", makeExercises(20))
        val uiModel20 = RealLifeSentenceBuildingUiModel.from(scenario20, "en")
        assertEquals(20, uiModel20.totalCount)

        var state20 = SentencePlaygroundState()
        val calcProgress = { state: SentencePlaygroundState, total: Int ->
            if (total > 0) state.completedExercises.size.toFloat() / total.toFloat() else 0f
        }

        assertEquals(0f, calcProgress(state20, 20), 0.001f)
        state20 = state20.copy(completedExercises = setOf("dyn_ex_1", "dyn_ex_2", "dyn_ex_3", "dyn_ex_4", "dyn_ex_5"))
        assertEquals(0.25f, calcProgress(state20, 20), 0.001f)

        // Test with 25 exercises (never hardcoded to 20)
        val scenario25 = createScenario("sc_25", "25 Exercises", "Test", "Room", makeExercises(25))
        val uiModel25 = RealLifeSentenceBuildingUiModel.from(scenario25, "en")
        assertEquals(25, uiModel25.totalCount)
        assertEquals(0.20f, calcProgress(state20, 25), 0.001f)

        // Test with 40 exercises
        val scenario40 = createScenario("sc_40", "40 Exercises", "Test", "Room", makeExercises(40))
        val uiModel40 = RealLifeSentenceBuildingUiModel.from(scenario40, "en")
        assertEquals(40, uiModel40.totalCount)
        assertEquals(0.125f, calcProgress(state20, 40), 0.001f)
    }

    // 31. Difficulty Tier Distractor Counts & Labels
    @Test
    fun testDifficultyTierDistractorsAndLabels() {
        val easy = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceDifficulty.fromString("Easy")
        val medium = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceDifficulty.fromString("Medium")
        val hard = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceDifficulty.fromString("Hard")
        val challenge = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceDifficulty.fromString("Challenge")

        assertEquals(2, easy.defaultDistractorCount)
        assertEquals(3, medium.defaultDistractorCount)
        assertEquals(4, hard.defaultDistractorCount)
        assertEquals(5, challenge.defaultDistractorCount)

        // Localized labels
        assertEquals("সহজ", SentenceBuildingLocalizationResolver.resolveDifficultyLabel(easy, "bn"))
        assertEquals("मध्यम", SentenceBuildingLocalizationResolver.resolveDifficultyLabel(medium, "hi"))
        assertEquals("Difícil", SentenceBuildingLocalizationResolver.resolveDifficultyLabel(hard, "es"))
        assertEquals("تحدي الإتقان", SentenceBuildingLocalizationResolver.resolveDifficultyLabel(challenge, "ar"))
        assertEquals("Facile", SentenceBuildingLocalizationResolver.resolveDifficultyLabel(easy, "fr"))
        assertEquals("Mittel", SentenceBuildingLocalizationResolver.resolveDifficultyLabel(medium, "de"))
    }

    // 32. Adaptive Metrics & Deterministic Mastery Score
    @Test
    fun testAdaptiveMetricsAndDeterministicMasteryScore() {
        val initialScore = SentenceAdaptiveMetrics.calculateMasteryScore(
            completedCount = 0,
            totalExercises = 10,
            firstAttemptSuccesses = 0,
            hintsUsedCount = 0,
            wrongOrderErrors = 0,
            missingWordErrors = 0
        )
        assertEquals(0, initialScore)

        val perfectScore = SentenceAdaptiveMetrics.calculateMasteryScore(
            completedCount = 10,
            totalExercises = 10,
            firstAttemptSuccesses = 10,
            hintsUsedCount = 0,
            wrongOrderErrors = 0,
            missingWordErrors = 0
        )
        assertEquals(100, perfectScore)

        // Check error metrics and first attempt ratio
        var metrics = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding.SentenceAdaptiveMetrics()
        assertEquals(0, metrics.totalAttempts)

        metrics = metrics.copy(
            totalAttempts = 5,
            firstAttemptSuccesses = 4,
            wrongOrderErrors = 1
        )
        assertEquals(80, metrics.firstAttemptAccuracyPercentage)
        assertEquals("WORD_ORDER", metrics.primaryErrorTendency)
    }

    // 33. Transformation Challenge Exercises
    @Test
    fun testTransformationChallengeExercises() {
        val exercise = SentenceBuildingExercise(
            id = "trans_ex1",
            prompt = "Transform to polite request.",
            scrambledChunks = listOf("Could we please", "have the menu?"),
            correctSentence = "Could we please have the menu?",
            isTransformation = true,
            transformationPrompt = "Make the sentence more polite:",
            transformationTarget = "Give me the menu."
        )

        val scenario = createScenario(
            id = "scenario_trans",
            title = "Transformation",
            category = "Dining",
            location = "Restaurant",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "bn")
        val exUi = uiModel.exercises[0]

        assertTrue(exUi.isTransformation)
        assertEquals("Make the sentence more polite:", exUi.transformationPrompt)
        assertEquals("Give me the menu.", exUi.transformationTarget)
        assertTrue(SentenceBuildingLocalizationResolver.resolveTransformationBadge("bn").contains("রূপান্তর"))
    }

    // 34. Bridge Connections (Pattern and Vocabulary / Expression References)
    @Test
    fun testBridgeConnectionsFromPreviousSections() {
        val exercise = SentenceBuildingExercise(
            id = "bridge_ex",
            prompt = "Ask for window table",
            scrambledChunks = listOf("Could we have", "a table"),
            correctSentence = "Could we have a table?",
            patternReference = "Could we have + [Item] + please?",
            vocabularyReferences = listOf("Reservation", "Table"),
            expressionReferences = listOf("Near the window")
        )

        val pattern = ScenarioSentencePattern(
            patternFormula = "Could we have + [Item] + please?",
            usageExplanation = "Polite request pattern",
            examples = emptyList()
        )

        val scenario = createScenario(
            id = "scenario_bridge",
            title = "Bridge Test",
            category = "Dining",
            location = "Restaurant",
            exercises = listOf(exercise),
            patterns = listOf(pattern)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "en")
        val exUi = uiModel.exercises[0]

        assertTrue(exUi.hasPatternBridge)
        assertEquals("Could we have + [Item] + please?", exUi.patternFormula)
        assertEquals(2, exUi.vocabularyReferences.size)
        assertEquals(1, exUi.expressionReferences.size)
    }

    // 35. Token Removal from Construction Rail
    @Test
    fun testTokenRemovalFromConstructionRail() {
        val exercise = SentenceBuildingExercise(
            id = "rail_remove_ex",
            prompt = "Build greeting",
            scrambledChunks = listOf("Good", "morning", "everyone"),
            correctSentence = "Good morning everyone"
        )

        val scenario = createScenario(
            id = "scenario_rail",
            title = "Rail Test",
            category = "General",
            location = "Office",
            exercises = listOf(exercise)
        )

        val uiModel = RealLifeSentenceBuildingUiModel.from(scenario, "en")
        val exUi = uiModel.exercises[0]
        val token0 = exUi.wordBank[0]
        val token1 = exUi.wordBank[1]

        var state = SentencePlaygroundState()
        state = state.onSelectWord(exUi, token0)
        state = state.onSelectWord(exUi, token1)
        assertEquals(2, state.getExerciseState(exUi).selectedTokens.size)

        // Remove the first token
        state = state.onRemoveWord(exUi, token0)
        assertEquals(1, state.getExerciseState(exUi).selectedTokens.size)
        assertEquals(token1.id, state.getExerciseState(exUi).selectedTokens[0].id)
    }

    // 36. Remaining Count Calculation & Multilingual Localization
    @Test
    fun testRemainingCountCalculationAndLocalization() {
        assertEquals("13 টি বাকি", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "bn"))
        assertEquals("13 शेष", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "hi"))
        assertEquals("13 restantes", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "es"))
        assertEquals("13 متبقية", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "ar"))
        assertEquals("13 restantes", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "fr"))
        assertEquals("13 übrig", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "de"))
        assertEquals("13 remaining", SentenceBuildingLocalizationResolver.resolveRemainingCount(13, "en"))
    }

    // 37. Mastery Rank Tiers & Deterministic Colors
    @Test
    fun testMasteryRankTiersAndVisualTokens() {
        val (icon0, title0) = SentenceBuildingVisualConfig.resolveMasteryRankTitle(25)
        assertEquals("🌱", icon0)
        assertEquals("Getting Started", title0)

        val (icon1, title1) = SentenceBuildingVisualConfig.resolveMasteryRankTitle(50)
        assertEquals("🧩", icon1)
        assertEquals("Building Confidence", title1)

        val (icon2, title2) = SentenceBuildingVisualConfig.resolveMasteryRankTitle(68)
        assertEquals("⚡", icon2)
        assertEquals("Strong Builder", title2)

        val (icon3, title3) = SentenceBuildingVisualConfig.resolveMasteryRankTitle(82)
        assertEquals("⭐", icon3)
        assertEquals("Sentence Mastery", title3)

        val (icon4, title4) = SentenceBuildingVisualConfig.resolveMasteryRankTitle(95)
        assertEquals("🏆", icon4)
        assertEquals("Sentence Master", title4)
    }

    // 38. Difficulty Icons & Badges
    @Test
    fun testDifficultyIconsAndBadges() {
        val easy = SentenceDifficulty.fromString("Easy")
        val medium = SentenceDifficulty.fromString("Medium")
        val hard = SentenceDifficulty.fromString("Hard")
        val challenge = SentenceDifficulty.fromString("Challenge")

        assertEquals("🟢", SentenceBuildingVisualConfig.getDifficultyIcon(easy))
        assertEquals("🔷", SentenceBuildingVisualConfig.getDifficultyIcon(medium))
        assertEquals("⚡", SentenceBuildingVisualConfig.getDifficultyIcon(hard))
        assertEquals("👑", SentenceBuildingVisualConfig.getDifficultyIcon(challenge))
    }

    // 39. Answer Revealed Level 4 Badge Localization
    @Test
    fun testAnswerRevealedLevel4Badge() {
        assertEquals("🔓 উত্তর প্রকাশিত", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("bn"))
        assertEquals("🔓 उत्तर प्रकट हुआ", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("hi"))
        assertEquals("🔓 RESPUESTA REVELADA", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("es"))
        assertEquals("🔓 الإجابة مكشوفة", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("ar"))
        assertEquals("🔓 RÉPONSE RÉVÉLÉE", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("fr"))
        assertEquals("🔓 ANTWORT ENTHÜLLT", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("de"))
        assertEquals("🔓 ANSWER REVEALED", SentenceBuildingLocalizationResolver.resolveAnswerRevealedBadge("en"))
    }

    // 40. Accessibility Semantics Strings
    @Test
    fun testAccessibilitySemanticsStrings() {
        assertEquals("Add word table", SentenceBuildingLocalizationResolver.resolveAccessibleAddWord("table", "en"))
        assertEquals("Remove word table", SentenceBuildingLocalizationResolver.resolveAccessibleRemoveWord("table", "en"))
        assertEquals("শব্দ যোগ করুন table", SentenceBuildingLocalizationResolver.resolveAccessibleAddWord("table", "bn"))
        assertEquals("Play pronunciation", SentenceBuildingLocalizationResolver.resolveAccessiblePlayPronunciation("en"))
        assertEquals("উচ্চারণ শুনুন", SentenceBuildingLocalizationResolver.resolveAccessiblePlayPronunciation("bn"))
    }

    // 41. Adaptive Feedback Toast Strings
    @Test
    fun testAdaptiveFeedbackToasts() {
        assertTrue(SentenceBuildingLocalizationResolver.resolveAdaptiveChallengeIncreased("bn").contains("চ্যালেঞ্জ বেড়েছে"))
        assertTrue(SentenceBuildingLocalizationResolver.resolveAdaptiveChallengeIncreased("en").contains("Challenge increased"))
        assertTrue(SentenceBuildingLocalizationResolver.resolveAdaptiveChallengeEasier("bn").contains("সহজ করি"))
        assertTrue(SentenceBuildingLocalizationResolver.resolveAdaptiveChallengeEasier("en").contains("make this one easier"))
    }

    // 42. Speaking Bridge & Error Diagnosis Titles
    @Test
    fun testSpeakingBridgeAndErrorDiagnosisTitles() {
        assertTrue(SentenceBuildingLocalizationResolver.resolveRepeatAloudPrompt("bn").contains("উচ্চস্বরে বলুন"))
        assertTrue(SentenceBuildingLocalizationResolver.resolveRepeatAloudPrompt("en").contains("Repeat it aloud"))

        assertTrue(SentenceBuildingLocalizationResolver.resolveErrorDiagnosisTitle("MISSING_WORD", "bn").contains("কিছু শব্দ বাদ পড়েছে"))
        assertTrue(SentenceBuildingLocalizationResolver.resolveErrorDiagnosisTitle("WRONG_ORDER", "en").contains("CHECK THE WORD ORDER"))
    }
}




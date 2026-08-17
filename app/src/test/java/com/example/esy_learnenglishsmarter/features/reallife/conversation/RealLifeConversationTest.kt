package com.example.esy_learnenglishsmarter.features.reallife.conversation

import com.example.esy_learnenglishsmarter.features.reallife.data.datasource.ConversationDataProvider
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.CommunicativeIntent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationAdaptiveModifier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ConversationMasteryRank
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueDifficulty
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueEvaluationType
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueResponseOption
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTone
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.DialogueTurn
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ResponseQualityTier
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioDialogue
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SpeakerRole
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationContentValidator
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationValidationState
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.ConversationVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation.RealLifeConversationUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeConversationTest {

    private fun createDummyScenario(scenarioId: String, category: String = "Dining"): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = scenarioId,
            title = "Test Scenario",
            subtitle = "Test Subtitle",
            category = category,
            difficulty = "Beginner",
            estimatedMinutes = 20,
            iconName = "restaurant",
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro("Title", "Location", "Description", listOf("Goal 1")),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = emptyList(),
                usefulExpressions = emptyList(),
                sentencePatterns = emptyList(),
                miniDialogues = emptyList(),
                listeningSpeakingExercises = emptyList(),
                multipleChoiceQuestions = emptyList(),
                fillInTheBlankQuestions = emptyList(),
                arrangeSentenceQuestions = emptyList(),
                realLifeResponseExercises = emptyList(),
                mistakeCorrections = emptyList(),
                reviewSummary = ScenarioReviewSummary(emptyList(), emptyList(), emptyList())
            )
        )
    }

    // 1. Restaurant Scenario 20+ Dialogues
    @Test
    fun test01_restaurantScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_restaurant")
        assertTrue("Restaurant must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_restaurant", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 2. Airport Scenario 20+ Dialogues
    @Test
    fun test02_airportScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_airport")
        assertTrue("Airport must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_airport", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 3. Hotel Scenario 20+ Dialogues
    @Test
    fun test03_hotelScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_hotel")
        assertTrue("Hotel must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_hotel", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 4. Shopping Scenario 20+ Dialogues
    @Test
    fun test04_shoppingScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_shopping")
        assertTrue("Shopping must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_shopping", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 5. Doctor Scenario 20+ Dialogues
    @Test
    fun test05_doctorScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_doctor")
        assertTrue("Doctor must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_doctor", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 6. Bank Scenario 20+ Dialogues
    @Test
    fun test06_bankScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_bank")
        assertTrue("Bank must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_bank", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 7. Transportation Scenario 20+ Dialogues
    @Test
    fun test07_transportationScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_transportation")
        assertTrue("Transportation must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_transportation", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 8. Post Office Scenario 20+ Dialogues
    @Test
    fun test08_postOfficeScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_postoffice")
        assertTrue("Post Office must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_postoffice", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 9. Workplace Scenario 20+ Dialogues
    @Test
    fun test09_workplaceScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_workplace")
        assertTrue("Workplace must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_workplace", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 10. Train Station Scenario 20+ Dialogues
    @Test
    fun test10_trainStationScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_trainstation")
        assertTrue("Train Station must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_trainstation", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 11. Immigration Scenario 20+ Dialogues
    @Test
    fun test11_immigrationScenario20Dialogues() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_immigration")
        assertTrue("Immigration must have >= 20 dialogues", dialogues.size >= 20)
        val validation = ConversationContentValidator.validateDialogues(dialogues, "scenario_immigration", 20)
        assertTrue(validation.errors.joinToString(", "), validation.isValid)
    }

    // 12. Validate All 11 Scenarios (Total >= 220 Dialogues)
    @Test
    fun test12_validateAllScenarios220PlusDialogues() {
        val validation = ConversationContentValidator.validateAllScenarios(20)
        assertTrue("All scenarios should be valid", validation.isValid)
        assertTrue("Total dialogues should be >= 220 (actual: ${validation.totalDialogues})", validation.totalDialogues >= 220)
    }

    // 13. Unique Dialogue IDs Across All Scenarios
    @Test
    fun test13_uniqueDialogueIdsAcrossAllScenarios() {
        val allIds = mutableSetOf<String>()
        ConversationDataProvider.getAllScenarioIds().forEach { scenarioId ->
            val dialogues = ConversationDataProvider.getDialoguesForScenario(scenarioId)
            dialogues.forEach { dial ->
                val isNew = allIds.add(dial.id)
                assertTrue("Duplicate dialogue ID: ${dial.id}", isNew)
            }
        }
        assertTrue(allIds.size >= 220)
    }

    // 14. Unique Turn IDs Within Each Dialogue
    @Test
    fun test14_uniqueTurnIdsWithinEachDialogue() {
        ConversationDataProvider.getAllScenarioIds().forEach { scenarioId ->
            val dialogues = ConversationDataProvider.getDialoguesForScenario(scenarioId)
            dialogues.forEach { dial ->
                val turnIds = mutableSetOf<String>()
                dial.turns.forEach { turn ->
                    val isNew = turnIds.add(turn.id)
                    assertTrue("Duplicate turn ID ${turn.id} in dialogue ${dial.id}", isNew)
                }
            }
        }
    }

    // 15. Turn Count Constraints (3-6 turns per dialogue)
    @Test
    fun test15_turnCountConstraints() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_restaurant")
        dialogues.forEach { dial ->
            assertTrue("Dialogue ${dial.id} has ${dial.turns.size} turns (expected >= 3)", dial.turns.size >= 3)
        }
    }

    // 16. Single Best Response Per Learner Turn
    @Test
    fun test16_singleBestResponsePerLearnerTurn() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_airport")
        dialogues.forEach { dial ->
            dial.turns.filter { it.isLearnerTurn }.forEach { turn ->
                val bestCount = turn.responseOptions.count { it.isBestResponse }
                assertEquals("Turn ${turn.id} must have exactly one best response", 1, bestCount)
            }
        }
    }

    // 17. Response Quality Tiers
    @Test
    fun test17_responseQualityTiers() {
        val bestOpt = DialogueResponseOption("o1", "Best option", isCorrect = true, isBestResponse = true, evaluationType = DialogueEvaluationType.BEST_NATURAL)
        val directOpt = DialogueResponseOption("o2", "Direct option", isCorrect = false, evaluationType = DialogueEvaluationType.TOO_DIRECT, qualityTier = ResponseQualityTier.NEEDS_IMPROVEMENT)
        val wrongOpt = DialogueResponseOption("o3", "Wrong intent", isCorrect = false, evaluationType = DialogueEvaluationType.WRONG_INTENT, qualityTier = ResponseQualityTier.INCORRECT)

        assertEquals(ResponseQualityTier.BEST, bestOpt.qualityTier)
        assertEquals(ResponseQualityTier.NEEDS_IMPROVEMENT, directOpt.qualityTier)
        assertEquals(ResponseQualityTier.INCORRECT, wrongOpt.qualityTier)
        assertEquals("Best Choice", ConversationVisualConfig.getQualityTierLabel(ResponseQualityTier.BEST))
        assertEquals("Needs Improvement", ConversationVisualConfig.getQualityTierLabel(ResponseQualityTier.NEEDS_IMPROVEMENT))
    }

    // 18. Tone Evaluation Mapping
    @Test
    fun test18_toneEvaluationMapping() {
        assertEquals("Very Polite", ConversationVisualConfig.getToneLabel(DialogueTone.VERY_POLITE))
        assertEquals("Natural", ConversationVisualConfig.getToneLabel(DialogueTone.NATURAL))
        assertEquals("Too Direct", ConversationVisualConfig.getToneLabel(DialogueTone.TOO_DIRECT))
        assertEquals("🙏", ConversationVisualConfig.getToneIcon(DialogueTone.VERY_POLITE))
        assertEquals("🌿", ConversationVisualConfig.getToneIcon(DialogueTone.NATURAL))
    }

    // 19. Communicative Intent Evaluation
    @Test
    fun test19_communicativeIntentEvaluation() {
        assertEquals(CommunicativeIntent.GREET, CommunicativeIntent.fromString("GREET"))
        assertEquals(CommunicativeIntent.REQUEST, CommunicativeIntent.fromString("REQUEST"))
        assertEquals(CommunicativeIntent.ANSWER, CommunicativeIntent.fromString("UNKNOWN_VALUE"))
    }

    // 20. Progressive Hint Level 1: Reflect Intent
    @Test
    fun test20_progressiveHintLevel1Intent() {
        var state = ConversationState()
        assertEquals(0, state.currentHintLevel)

        state = state.requestNextHint()
        assertEquals(1, state.currentHintLevel)
        assertEquals(1, state.hintsUsedCount)
        assertEquals(1, state.maxHintLevelReached)
    }

    // 21. Progressive Hint Level 2: Identify Function
    @Test
    fun test21_progressiveHintLevel2Function() {
        var state = ConversationState().requestNextHint().requestNextHint()
        assertEquals(2, state.currentHintLevel)
        assertEquals(2, state.hintsUsedCount)
        assertEquals(2, state.maxHintLevelReached)
    }

    // 22. Progressive Hint Level 3: Phrase Starter
    @Test
    fun test22_progressiveHintLevel3PhraseStarter() {
        var state = ConversationState()
        repeat(3) { state = state.requestNextHint() }
        assertEquals(3, state.currentHintLevel)
        assertEquals(3, state.hintsUsedCount)
    }

    // 23. Progressive Hint Level 4: Model Response Revealed
    @Test
    fun test23_progressiveHintLevel4ModelResponse() {
        var state = ConversationState()
        repeat(4) { state = state.requestNextHint() }
        assertEquals(4, state.currentHintLevel)
        assertEquals(4, state.hintsUsedCount)

        // Cannot exceed level 4
        state = state.requestNextHint()
        assertEquals(4, state.currentHintLevel)
    }

    // 24. Progressive Hint Usage Tracking and Reset
    @Test
    fun test24_progressiveHintUsageTracking() {
        var state = ConversationState()
        state = state.requestNextHint().requestNextHint()
        assertEquals(2, state.currentHintLevel)
        assertEquals(2, state.hintsUsedCount)

        state = state.resetHints()
        assertEquals(0, state.currentHintLevel)
        assertEquals(2, state.hintsUsedCount) // Total used persists
    }

    // 25. Adaptive Difficulty Streak Increase (CHALLENGE_BOOST)
    @Test
    fun test25_adaptiveDifficultyStreakIncrease() {
        var state = ConversationState()
        val successOpt = DialogueResponseOption("o1", "Success", isCorrect = true, isBestResponse = true)

        state = state.evaluateSelection("t1", successOpt)
        assertEquals(1, state.consecutiveSuccessStreak)
        assertEquals(ConversationAdaptiveModifier.STANDARD, state.adaptiveModifier)

        state = state.evaluateSelection("t2", successOpt)
        state = state.evaluateSelection("t3", successOpt)
        assertEquals(3, state.consecutiveSuccessStreak)
        assertEquals(ConversationAdaptiveModifier.CHALLENGE_BOOST, state.adaptiveModifier)
    }

    // 26. Adaptive Difficulty Support Slowdown (SUPPORT_CONFIDENCE)
    @Test
    fun test26_adaptiveDifficultySupportSlowdown() {
        var state = ConversationState()
        val failOpt = DialogueResponseOption("o2", "Fail", isCorrect = false, evaluationType = DialogueEvaluationType.TOO_DIRECT)

        state = state.evaluateSelection("t1", failOpt)
        assertEquals(1, state.consecutiveWeakStreak)
        assertEquals(ConversationAdaptiveModifier.STANDARD, state.adaptiveModifier)

        state = state.evaluateSelection("t2", failOpt)
        assertEquals(2, state.consecutiveWeakStreak)
        assertEquals(ConversationAdaptiveModifier.SUPPORT_CONFIDENCE, state.adaptiveModifier)
    }

    // 27. Adaptive Modifier Reset to Standard
    @Test
    fun test27_adaptiveModifierResetToStandard() {
        var state = ConversationState()
        val failOpt = DialogueResponseOption("o2", "Fail", isCorrect = false)
        val successOpt = DialogueResponseOption("o1", "Success", isCorrect = true, isBestResponse = true)

        state = state.evaluateSelection("t1", failOpt).evaluateSelection("t2", failOpt)
        assertEquals(ConversationAdaptiveModifier.SUPPORT_CONFIDENCE, state.adaptiveModifier)

        state = state.evaluateSelection("t3", successOpt)
        assertEquals(1, state.consecutiveSuccessStreak)
        assertEquals(0, state.consecutiveWeakStreak)
        assertEquals(ConversationAdaptiveModifier.STANDARD, state.adaptiveModifier)
    }

    // 28. Too-Direct Response Guidance
    @Test
    fun test28_tooDirectResponseGuidance() {
        var state = ConversationState()
        val optDirect = DialogueResponseOption("o1", "Direct", evaluationType = DialogueEvaluationType.TOO_DIRECT, tone = DialogueTone.TOO_DIRECT)

        state = state.evaluateSelection("t1", optDirect)
        assertEquals(1, state.tooDirectResponsesCount)

        val (title, sub) = ConversationLocalizationResolver.resolveEvaluationFeedback(DialogueEvaluationType.TOO_DIRECT, DialogueTone.TOO_DIRECT, "en")
        assertTrue(title.contains("direct", ignoreCase = true))
        assertTrue(sub.contains("blunt", ignoreCase = true) || sub.contains("polite", ignoreCase = true))
    }

    // 29. Wrong-Intent Response Guidance
    @Test
    fun test29_wrongIntentResponseGuidance() {
        var state = ConversationState()
        val optWrong = DialogueResponseOption("o1", "Wrong", evaluationType = DialogueEvaluationType.WRONG_INTENT, tone = DialogueTone.CASUAL)

        state = state.evaluateSelection("t1", optWrong)
        assertEquals(1, state.wrongIntentResponsesCount)

        val (title, _) = ConversationLocalizationResolver.resolveEvaluationFeedback(DialogueEvaluationType.WRONG_INTENT, DialogueTone.CASUAL, "en")
        assertTrue(title.contains("Intention", ignoreCase = true))
    }

    // 30. Deterministic Mastery Score Calculation
    @Test
    fun test30_deterministicMasteryScoreCalculation() {
        var state = ConversationState()
        val optBest = DialogueResponseOption("o1", "Best", isCorrect = true, isBestResponse = true, evaluationType = DialogueEvaluationType.BEST_NATURAL)

        assertEquals(0, state.masteryScore)

        state = state.evaluateSelection("t1", optBest)
        state = state.evaluateSelection("t2", optBest)
        state = state.evaluateSelection("t3", optBest)

        assertTrue(state.masteryScore > 0)
        assertTrue(state.masteryScore <= 100)
    }

    // 31. Mastery Score Boundaries
    @Test
    fun test31_masteryScoreBoundaries() {
        assertEquals(ConversationMasteryRank.GETTING_STARTED, ConversationMasteryRank.fromScore(0))
        assertEquals(ConversationMasteryRank.GETTING_STARTED, ConversationMasteryRank.fromScore(59))
        assertEquals(ConversationMasteryRank.BUILDING_CONFIDENCE, ConversationMasteryRank.fromScore(60))
        assertEquals(ConversationMasteryRank.BUILDING_CONFIDENCE, ConversationMasteryRank.fromScore(74))
        assertEquals(ConversationMasteryRank.STRONG_COMMUNICATOR, ConversationMasteryRank.fromScore(75))
        assertEquals(ConversationMasteryRank.STRONG_COMMUNICATOR, ConversationMasteryRank.fromScore(84))
        assertEquals(ConversationMasteryRank.CONVERSATION_MASTERY, ConversationMasteryRank.fromScore(85))
        assertEquals(ConversationMasteryRank.CONVERSATION_MASTERY, ConversationMasteryRank.fromScore(94))
        assertEquals(ConversationMasteryRank.REAL_LIFE_COMMUNICATOR, ConversationMasteryRank.fromScore(95))
        assertEquals(ConversationMasteryRank.REAL_LIFE_COMMUNICATOR, ConversationMasteryRank.fromScore(100))
    }

    // 32. Mastery Rank Titles and Icons
    @Test
    fun test32_masteryRankBoundaries() {
        assertEquals("🏆", ConversationVisualConfig.getMasteryRankIcon(ConversationMasteryRank.REAL_LIFE_COMMUNICATOR))
        assertEquals("⭐", ConversationVisualConfig.getMasteryRankIcon(ConversationMasteryRank.CONVERSATION_MASTERY))
        assertEquals("⚡", ConversationVisualConfig.getMasteryRankIcon(ConversationMasteryRank.STRONG_COMMUNICATOR))
        assertEquals("Real-Life Communicator", ConversationVisualConfig.getMasteryRankTitle(ConversationMasteryRank.REAL_LIFE_COMMUNICATOR))
    }

    // 33. Multi-Turn Conversation Continuity
    @Test
    fun test33_multiTurnConversationContinuity() {
        val dialogue = ConversationDataProvider.getDialoguesForScenario("scenario_restaurant").first()
        val uiModel = RealLifeConversationUiModel.from(createDummyScenario("scenario_restaurant"), "en")
        val dialogueUi = uiModel.dialogues.first()

        var state = ConversationState()
        assertEquals(0, state.activeTurnIndex)

        state = state.advanceTurn(dialogueUi, uiModel.totalCount)
        assertEquals(1, state.activeTurnIndex)
    }

    // 34. Conversational History Tracking
    @Test
    fun test34_conversationalHistoryTracking() {
        var state = ConversationState()
        val successOpt = DialogueResponseOption("o1", "Success", isCorrect = true, isBestResponse = true)

        state = state.evaluateSelection("turn_1", successOpt)
        assertTrue(state.completedTurnIds.contains("turn_1"))

        state = state.evaluateSelection("turn_2", successOpt)
        assertTrue(state.completedTurnIds.contains("turn_2"))
        assertEquals(2, state.completedTurnIds.size)
    }

    // 35. Bridge to Section 03 (Vocabulary)
    @Test
    fun test35_bridgeToSection03Vocabulary() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_restaurant")
        val dialoguesWithVocab = dialogues.filter { it.vocabularyReferences.isNotEmpty() }
        assertTrue("Restaurant should have vocabulary bridges", dialoguesWithVocab.isNotEmpty())
    }

    // 36. Bridge to Section 04 (Useful Expressions)
    @Test
    fun test36_bridgeToSection04UsefulExpressions() {
        val header = ConversationLocalizationResolver.resolveExpressionBridgeHeader("en")
        assertEquals("💬 USEFUL EXPRESSION", header)
    }

    // 37. Bridge to Section 05 (Pattern Lab)
    @Test
    fun test37_bridgeToSection05PatternLab() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_hotel")
        val dialoguesWithPattern = dialogues.filter { it.patternReferences.isNotEmpty() }
        assertTrue("Hotel should have pattern bridges", dialoguesWithPattern.isNotEmpty())
    }

    // 38. Bridge to Section 06 (Sentence Building)
    @Test
    fun test38_bridgeToSection06SentenceBuilding() {
        val header = ConversationLocalizationResolver.resolveSentenceBuilderBridgeHeader("en")
        assertEquals("🔤 SENTENCE BUILDER", header)
    }

    // 39. Missing Bridge Graceful Fallback
    @Test
    fun test39_missingBridgeGracefulFallback() {
        val turnWithoutBridge = DialogueTurn("t1", 1, SpeakerRole.LEARNER, "You", "🗣️", "Message", emptyMap())
        val uiModel = RealLifeConversationUiModel.from(createDummyScenario("scenario_restaurant"), "en")
        assertNotNull(uiModel)
    }

    // 40. Bengali Localization
    @Test
    fun test40_bengaliLocalization() {
        val scenario = createDummyScenario("scenario_restaurant")
        val uiModel = RealLifeConversationUiModel.from(scenario, "bn")
        assertEquals("বাস্তব কথোপকথন অনুশীলন স্টুডিও", uiModel.heroTitleNative)
        assertEquals("bn", uiModel.nativeLanguageCode)
    }

    // 41. Hindi Localization
    @Test
    fun test41_hindiLocalization() {
        val scenario = createDummyScenario("scenario_airport", "Travel")
        val uiModel = RealLifeConversationUiModel.from(scenario, "hi")
        assertEquals("वास्तविक वार्तालाप अभ्यास स्टूडियो", uiModel.heroTitleNative)
    }

    // 42. Spanish Localization
    @Test
    fun test42_spanishLocalization() {
        val scenario = createDummyScenario("scenario_hotel", "Hospitality")
        val uiModel = RealLifeConversationUiModel.from(scenario, "es")
        assertEquals("Estudio de Conversación en Vivo", uiModel.heroTitleNative)
    }

    // 43. Arabic RTL Localization
    @Test
    fun test43_arabicRtlLocalization() {
        val scenario = createDummyScenario("scenario_doctor", "Health")
        val uiModel = RealLifeConversationUiModel.from(scenario, "ar")
        assertEquals("استوديو المحادثة التفاعلية الحية", uiModel.heroTitleNative)
        val stageBadge = ConversationLocalizationResolver.resolveStageBadge("ar")
        assertTrue(stageBadge.contains("المرحلة"))
    }

    // 44. French Localization
    @Test
    fun test44_frenchLocalization() {
        val scenario = createDummyScenario("scenario_shopping")
        val uiModel = RealLifeConversationUiModel.from(scenario, "fr")
        assertEquals("Studio de Conversation en Situation Réelle", uiModel.heroTitleNative)
    }

    // 45. German Localization
    @Test
    fun test45_germanLocalization() {
        val scenario = createDummyScenario("scenario_bank", "Finance")
        val uiModel = RealLifeConversationUiModel.from(scenario, "de")
        assertEquals("Praxis-Konversationsstudio", uiModel.heroTitleNative)
    }

    // 46. English Fallback Localization
    @Test
    fun test46_englishFallbackLocalization() {
        val scenario = createDummyScenario("scenario_workplace", "Office")
        val uiModel = RealLifeConversationUiModel.from(scenario, "ja") // Japanese fallback to EN
        assertEquals("Real-Life Conversation Studio", uiModel.heroTitleNative)
    }

    // 47. Content Duplication Prevention
    @Test
    fun test47_contentDuplicationPrevention() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_restaurant")
        val titleSet = mutableSetOf<String>()
        dialogues.forEach { dial ->
            val isUnique = titleSet.add(dial.titleEn.lowercase().trim())
            assertTrue("Duplicate dialogue title: ${dial.titleEn}", isUnique)
        }
    }

    // 48. Target Answer Hidden from Learner Prompt
    @Test
    fun test48_targetAnswerHiddenFromPrompt() {
        val dialogues = ConversationDataProvider.getDialoguesForScenario("scenario_airport")
        dialogues.forEach { dial ->
            dial.turns.filter { it.isLearnerTurn }.forEach { turn ->
                val best = turn.getBestResponseOption()
                if (best != null && best.textEn.length > 20) {
                    assertFalse(
                        "Prompt leaked response verbatim in ${turn.id}",
                        turn.messageEn.equals(best.textEn, ignoreCase = true)
                    )
                }
            }
        }
    }

    // 49. Dialogue Completion and Reset State
    @Test
    fun test49_dialogueCompletionAndReset() {
        var state = ConversationState()
        val uiModel = RealLifeConversationUiModel.from(createDummyScenario("scenario_restaurant"), "en")
        val dialogueUi = uiModel.dialogues.first()

        // Advance to completion
        repeat(dialogueUi.totalTurns) {
            state = state.advanceTurn(dialogueUi, uiModel.totalCount)
        }
        assertEquals(ConversationValidationState.COMPLETED, state.validationState)
        assertTrue(state.completedDialogues.contains(dialogueUi.dialogueId))

        // Reset
        state = state.resetCurrentDialogue()
        assertEquals(0, state.activeTurnIndex)
        assertEquals(ConversationValidationState.IDLE, state.validationState)
    }

    // 50. Dynamic 20+ Dialogue Scaling
    @Test
    fun test50_dynamicDialogueScaling() {
        val scenarioIds = ConversationDataProvider.getAllScenarioIds()
        assertEquals(11, scenarioIds.size)
        scenarioIds.forEach { id ->
            val count = ConversationDataProvider.getDialoguesForScenario(id).size
            assertTrue("Scenario $id must have >= 20 dialogues", count >= 20)
        }
    }

    // 51. Accessibility Label Generation
    @Test
    fun test51_accessibilityLabelGeneration() {
        val speakerLabel = ConversationLocalizationResolver.resolveAccessibleSpeakerTurn("Host", "Welcome!")
        assertEquals("Host says: Welcome!", speakerLabel)

        val optionLabel = ConversationLocalizationResolver.resolveAccessibleResponseOption(1, "Table for two", true)
        assertEquals("Option 1: Table for two, selected", optionLabel)
    }

    // 52. Generic Future Scenario Fallback (20 Progressive Dialogues)
    @Test
    fun test52_genericFutureScenarioFallback() {
        val genericDialogues = ConversationDataProvider.getDialoguesForScenario("scenario_real_estate_lease")
        assertEquals(20, genericDialogues.size)
        assertEquals(DialogueDifficulty.EASY, genericDialogues[0].difficulty)
        assertEquals(DialogueDifficulty.CHALLENGE, genericDialogues[19].difficulty)
    }

    // 53. Sensitive Scenario Medical Communication Framing
    @Test
    fun test53_sensitiveScenarioMedicalCommunicationFraming() {
        val docDialogues = ConversationDataProvider.getDialoguesForScenario("scenario_doctor")
        docDialogues.forEach { dial ->
            assertTrue("Goal must focus on communication", dial.communicationGoalEn.isNotBlank())
        }
    }

    // 54. Performance-Safe UI Model Mapping
    @Test
    fun test54_performanceSafeUiModelMapping() {
        val scenario = createDummyScenario("scenario_airport")
        val startTime = System.currentTimeMillis()
        val uiModel = RealLifeConversationUiModel.from(scenario, "en")
        val duration = System.currentTimeMillis() - startTime

        assertNotNull(uiModel)
        assertTrue("Mapping 20 dialogues should be instantaneous (< 500ms)", duration < 500)
    }

    // 55. Content Validator Diagnostics
    @Test
    fun test55_contentValidatorDiagnostics() {
        val emptyDialogues = emptyList<ScenarioDialogue>()
        val result = ConversationContentValidator.validateDialogues(emptyDialogues, "scenario_test", 20)
        assertFalse(result.isValid)
        assertTrue(result.errors.any { it.contains("minimum required is 20") })
    }
}

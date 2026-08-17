package com.example.esy_learnenglishsmarter.features.reallife.intro

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.IntroLocalizationResolver
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.intro.RealLifeIntroUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeIntroBilingualTest {

    private fun createSampleScenario(
        id: String = "scenario_restaurant",
        title: String = "How to Speak English at a Restaurant",
        category: String = "Dining & Socializing"
    ): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = id,
            title = title,
            subtitle = "Master seating, ordering, and payment in English.",
            category = category,
            difficulty = "Beginner",
            estimatedMinutes = 20,
            iconName = "restaurant",
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = title,
                    location = "Restaurant / Bistro",
                    description = "Comprehensive guide for ordering meals, requesting tables, and paying bills in English.",
                    communicationGoals = listOf(
                        "Request seating, check reservation status, and ask for specific table locations",
                        "Inquire about menu items, daily specials, chef recommendations, and ingredients",
                        "Order appetizers, main courses, desserts, and beverages with proper modal phrasing",
                        "Request the bill, ask about payment methods, split the check, calculate tips, and request receipts"
                    ),
                    culturalTips = listOf(
                        "Use polite modal phrasing: 'Could I have...' or 'I'd like...' instead of direct commands like 'Bring me...'",
                        "Say 'Excuse me' to politely grab a server's attention rather than calling out loudly or snapping fingers."
                    )
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = emptyList(),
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
                reviewSummary = com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary(
                    keyTakeaways = emptyList(),
                    essentialVocabularyRecap = emptyList(),
                    topExpressionsRecap = emptyList()
                ),
                completionRewardXp = 50
            )
        )
    }

    @Test
    fun test1_restaurantWithBengali() {
        val scenario = createSampleScenario("scenario_restaurant")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "bn")

        assertEquals("How to Speak English at a Restaurant", uiModel.title.english)
        assertTrue(uiModel.title.hasNative)
        assertTrue(uiModel.title.native.contains("রেস্টুরেন্টে"))

        assertTrue(uiModel.missionStatement.hasNative)
        assertTrue(uiModel.missionStatement.native.contains("রেস্টুরেন্টে"))

        val tableGoal = uiModel.communicationGoals.first()
        assertTrue(tableGoal.hasNative)
        assertTrue(tableGoal.native.contains("টেবিল"))

        val tip = uiModel.culturalTips.first()
        assertTrue(tip.hasNative)
        assertTrue(tip.native.contains("Could I have"))
    }

    @Test
    fun test2_restaurantWithHindi() {
        val scenario = createSampleScenario("scenario_restaurant")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "hi")

        assertEquals("How to Speak English at a Restaurant", uiModel.title.english)
        assertTrue(uiModel.title.hasNative)
        assertTrue(uiModel.title.native.contains("रेस्तरां"))

        assertTrue(uiModel.missionStatement.hasNative)
        assertTrue(uiModel.missionStatement.native.contains("रेस्तरां"))

        val tableGoal = uiModel.communicationGoals.first()
        assertTrue(tableGoal.hasNative)
        assertTrue(tableGoal.native.contains("टेबल"))
    }

    @Test
    fun test3_airportWithBengali() {
        val scenario = createSampleScenario("scenario_airport", "How to Speak English at the Airport", "Travel & Transport")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "bn")

        assertEquals("How to Speak English at the Airport", uiModel.title.english)
        assertTrue(uiModel.title.hasNative)
        assertTrue(uiModel.title.native.contains("বিমানবন্দরে"))

        assertTrue(uiModel.missionStatement.hasNative)
        assertTrue(uiModel.missionStatement.native.contains("বিমানবন্দরের"))
    }

    @Test
    fun test4_hotelWithSpanish() {
        val scenario = createSampleScenario("scenario_hotel", "How to Speak English at a Hotel", "Travel & Accommodation")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "es")

        assertEquals("How to Speak English at a Hotel", uiModel.title.english)
        assertTrue(uiModel.title.hasNative)
        assertTrue(uiModel.title.native.contains("hotel", ignoreCase = true))

        assertTrue(uiModel.missionStatement.hasNative)
        assertTrue(uiModel.missionStatement.native.contains("check-in", ignoreCase = true))
    }

    @Test
    fun test5_doctorWithArabic() {
        val scenario = createSampleScenario("scenario_doctor", "How to Speak English at the Doctor's", "Health & Medical")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "ar")

        assertEquals("How to Speak English at the Doctor's", uiModel.title.english)
        assertTrue(uiModel.title.hasNative)
        assertTrue(uiModel.title.native.isNotBlank())

        assertTrue(uiModel.missionStatement.hasNative)
        assertTrue(uiModel.missionStatement.native.isNotBlank())
    }

    @Test
    fun test6_missingNativeTranslationFallback() {
        // Unknown language code fallback
        val scenario = createSampleScenario("scenario_restaurant")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "unknown_lang")

        assertEquals("How to Speak English at a Restaurant", uiModel.title.english)
        assertFalse("Native should not be flagged as present when translation is absent", uiModel.title.hasNative)
        assertEquals("", uiModel.title.native)

        assertFalse(uiModel.missionStatement.hasNative)
        assertFalse(uiModel.situationDescription.hasNative)
    }

    @Test
    fun test7_englishLanguageSelectionFallback() {
        // When English is selected as native language
        val scenario = createSampleScenario("scenario_restaurant")
        val uiModel = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "en")

        assertEquals("How to Speak English at a Restaurant", uiModel.title.english)
        assertFalse(uiModel.title.hasNative)
        assertFalse(uiModel.missionStatement.hasNative)
    }

    @Test
    fun test8_skillsLocalization() {
        val scenario = createSampleScenario("scenario_restaurant")
        val uiModelBn = RealLifeIntroUiModel.from(scenario, nativeLanguageCode = "bn")

        val speakingSkill = uiModelBn.skills.find { it.labelEn.equals("Speaking", ignoreCase = true) }
        assertNotNull(speakingSkill)
        assertTrue(speakingSkill!!.hasNative)
        assertEquals("কথা বলা", speakingSkill.labelNative)

        val listeningSkill = uiModelBn.skills.find { it.labelEn.equals("Listening", ignoreCase = true) }
        assertNotNull(listeningSkill)
        assertTrue(listeningSkill!!.hasNative)
        assertEquals("শোনা ও বোঝা", listeningSkill.labelNative)
    }
}

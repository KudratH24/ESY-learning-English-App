package com.example.esy_learnenglishsmarter.features.reallife.goal

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.CommunicationGoal
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioMistakeCorrection
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.TranslationItem
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.GoalVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.goal.RealLifeGoalUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeGoalBilingualTest {

    private fun createTestScenario(
        id: String = "scenario_restaurant",
        title: String = "How to Speak English at a Restaurant",
        category: String = "Dining & Social",
        location: String = "Cozy Italian Bistro",
        actionGoals: List<CommunicationGoal> = listOf(
            CommunicationGoal(
                goalTitle = "1. Arrival & Seating Requests",
                exampleSentences = listOf(
                    TranslationItem(
                        textEn = "Good evening. Table for two, please.",
                        textBn = "শুভ সন্ধ্যা। দুজনের জন্য একটি টেবিল চাই।",
                        translations = mapOf(
                            "bn" to "শুভ সন্ধ্যা। দুজনের জন্য একটি টেবিল চাই।",
                            "hi" to "शुभ संध्या। दो लोगों के लिए एक टेबल चाहिए।",
                            "es" to "Buenas noches. Mesa para dos, por favor.",
                            "ar" to "مساء الخير. طاولة لشخصين من فضلك.",
                            "fr" to "Bonsoir. Une table pour deux, s'il vous plaît.",
                            "de" to "Guten Abend. Einen Tisch für zwei, bitte."
                        )
                    )
                )
            ),
            CommunicationGoal(
                goalTitle = "2. Menu Questions & Dietary Needs",
                exampleSentences = listOf(
                    TranslationItem(
                        textEn = "Could you tell me what ingredients are in this dish?",
                        textBn = "এই খাবারে কী কী উপকরণ আছে বলবেন কি?",
                        translations = mapOf(
                            "bn" to "এই খাবারে কী কী উপকরণ আছে বলবেন কি?",
                            "hi" to "क्या आप बता सकते हैं कि इस व्यंजन में कौन सी सामग्री है?",
                            "es" to "¿Podría decirme qué ingredientes tiene este plato?",
                            "ar" to "هل يمكنك إخباري بمكونات هذا الطبق؟",
                            "fr" to "Pourriez-vous me dire quels sont les ingrédients de ce plat?",
                            "de" to "Könnten Sie mir sagen, welche Zutaten in diesem Gericht enthalten sind?"
                        )
                    )
                )
            ),
            CommunicationGoal(
                goalTitle = "3. Ordering Food & Drinks",
                exampleSentences = listOf(
                    TranslationItem(
                        textEn = "I'd like the grilled salmon with vegetables.",
                        textBn = "আমি গ্রিল করা স্যামন আর সবজি নিতে চাই।",
                        translations = mapOf(
                            "bn" to "আমি গ্রিল করা স্যামন আর সবজি নিতে চাই।"
                        )
                    )
                )
            ),
            CommunicationGoal(
                goalTitle = "4. Requesting Bill & Payment",
                exampleSentences = listOf(
                    TranslationItem(
                        textEn = "Could we have the check, please?",
                        textBn = "বিলটা দেওয়া যাবে কি?",
                        translations = mapOf(
                            "bn" to "বিলটা দেওয়া যাবে কি?"
                        )
                    )
                )
            )
        )
    ): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = id,
            title = title,
            subtitle = "Master dining English conversations",
            category = category,
            difficulty = "Intermediate",
            estimatedMinutes = 20,
            iconName = id.replace("scenario_", ""),
            sortOrder = 1,
            content = RealLifeScenarioContent(
                situationIntro = SituationIntro(
                    title = title,
                    location = location,
                    description = "You are dining out at a restaurant.",
                    communicationGoals = listOf(
                        "Ask for a table & check reservations",
                        "Order food & drinks clearly",
                        "Ask questions about the menu",
                        "Handle the bill & tip politely"
                    ),
                    culturalTips = listOf("Tipping 15-20% is customary.")
                ),
                whatYouNeedToSay = actionGoals,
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
                reviewSummary = ScenarioReviewSummary(
                    keyTakeaways = emptyList(),
                    essentialVocabularyRecap = emptyList(),
                    topExpressionsRecap = emptyList()
                ),
                completionRewardXp = 50
            )
        )
    }

    @Test
    fun testRestaurantBengaliGoalMapping() {
        val scenario = createTestScenario(id = "scenario_restaurant")
        val uiModel = RealLifeGoalUiModel.from(scenario, "bn")

        // 1. Mission Header
        assertEquals("YOUR REAL-LIFE MISSION MAP", uiModel.missionTitle.english)
        assertEquals("বাস্তব জীবনের মিশন ম্যাপ", uiModel.missionTitle.native)
        assertTrue(uiModel.missionTitle.hasNative)

        // 2. Transformation
        assertTrue(uiModel.transformation.hasNativeBefore)
        assertTrue(uiModel.transformation.hasNativeAfter)
        assertTrue(uiModel.transformation.beforeNative.contains("রেস্টুরেন্টে"))
        assertTrue(uiModel.transformation.afterNative.contains("আত্মবিশ্বাসী"))

        // 3. Action Nodes
        assertEquals(4, uiModel.actionNodes.size)
        val node1 = uiModel.actionNodes[0]
        assertEquals(1, node1.stepNumber)
        assertEquals("Arrival & Seating Requests", node1.titleEn)
        assertEquals("পৌঁছানো ও টেবিল চাওয়া", node1.titleNative)
        assertTrue(node1.hasNativeTitle)
        assertEquals("Good evening. Table for two, please.", node1.keyPhraseEn)
        assertEquals("শুভ সন্ধ্যা। দুজনের জন্য একটি টেবিল চাই।", node1.keyPhraseNative)
        assertTrue(node1.hasNativeKeyPhrase)
        assertEquals("🪑", node1.emoji)

        // 4. Destination
        assertTrue(uiModel.destination.headline.hasNative)
        assertEquals(4, uiModel.destination.capabilities.size)
        assertTrue(uiModel.destination.capabilities[0].hasNative)
    }

    @Test
    fun testAirportHindiGoalMapping() {
        val scenario = createTestScenario(
            id = "scenario_airport",
            title = "How to Speak English at an Airport",
            category = "Travel & Flight",
            location = "International Terminal"
        )
        val uiModel = RealLifeGoalUiModel.from(scenario, "hi")

        assertEquals("वास्तविक जीवन मिशन मानचित्र", uiModel.missionTitle.native)
        assertTrue(uiModel.transformation.beforeNative.contains("सामान"))
        assertTrue(uiModel.transformation.afterNative.contains("सुरक्षा"))
        assertEquals("✈️", uiModel.visualConfig.primaryEmoji)
    }

    @Test
    fun testHotelSpanishGoalMapping() {
        val scenario = createTestScenario(
            id = "scenario_hotel",
            title = "How to Speak English at a Hotel",
            category = "Hospitality",
            location = "Downtown Hotel"
        )
        val uiModel = RealLifeGoalUiModel.from(scenario, "es")

        assertEquals("Mapa de Misión de la Vida Real", uiModel.missionTitle.native)
        assertTrue(uiModel.transformation.beforeNative.contains("reserva"))
        assertTrue(uiModel.transformation.afterNative.contains("check-in"))
        assertEquals("🏨", uiModel.visualConfig.primaryEmoji)
    }

    @Test
    fun testDoctorArabicGoalMapping() {
        val scenario = createTestScenario(
            id = "scenario_doctor",
            title = "How to Speak English at a Doctor's Clinic",
            category = "Healthcare",
            location = "Medical Center"
        )
        val uiModel = RealLifeGoalUiModel.from(scenario, "ar")

        assertEquals("خريطة مهمة الحياة الواقعية", uiModel.missionTitle.native)
        assertTrue(uiModel.transformation.beforeNative.contains("الألم"))
        assertEquals("🩺", uiModel.visualConfig.primaryEmoji)
    }

    @Test
    fun testBankGermanGoalMapping() {
        val scenario = createTestScenario(
            id = "scenario_bank",
            title = "How to Speak English at a Bank",
            category = "Finance",
            location = "City Bank Branch"
        )
        val uiModel = RealLifeGoalUiModel.from(scenario, "de")

        assertEquals("Echtzeit-Missionskarte", uiModel.missionTitle.native)
        assertTrue(uiModel.transformation.beforeNative.contains("Finanzbegriffen"))
        assertEquals("🏦", uiModel.visualConfig.primaryEmoji)
    }

    @Test
    fun testEnglishOnlyFallback() {
        val scenario = createTestScenario()
        val uiModel = RealLifeGoalUiModel.from(scenario, "en")

        assertFalse(uiModel.missionTitle.hasNative)
        assertFalse(uiModel.transformation.hasNativeBefore)
        assertFalse(uiModel.transformation.hasNativeAfter)
        assertFalse(uiModel.destination.headline.hasNative)
    }

    @Test
    fun testDynamicNodeCounts() {
        // 2 Actions Case
        val twoActionScenario = createTestScenario(
            actionGoals = listOf(
                CommunicationGoal(goalTitle = "1. Ask for Help", exampleSentences = emptyList()),
                CommunicationGoal(goalTitle = "2. Say Thank You", exampleSentences = emptyList())
            )
        )
        val uiModelTwo = RealLifeGoalUiModel.from(twoActionScenario, "bn")
        assertEquals(2, uiModelTwo.actionNodes.size)
        assertEquals(1, uiModelTwo.actionNodes[0].stepNumber)
        assertEquals(2, uiModelTwo.actionNodes[1].stepNumber)

        // 7 Actions Case
        val sevenActionScenario = createTestScenario(
            actionGoals = (1..7).map {
                CommunicationGoal(goalTitle = "$it. Action Step $it", exampleSentences = emptyList())
            }
        )
        val uiModelSeven = RealLifeGoalUiModel.from(sevenActionScenario, "bn")
        assertEquals(7, uiModelSeven.actionNodes.size)
        assertEquals(7, uiModelSeven.actionNodes[6].stepNumber)
    }

    @Test
    fun testVisualConfigFallback() {
        val unknownConfig = GoalVisualConfig.resolve(
            iconName = "unknown_custom_topic_123",
            category = "Unknown Category",
            location = "Custom Location"
        )
        assertNotNull(unknownConfig)
        assertEquals("🎯", unknownConfig.primaryEmoji)
        assertEquals("Real-Life Practice Journey", unknownConfig.missionLabel)
    }
}

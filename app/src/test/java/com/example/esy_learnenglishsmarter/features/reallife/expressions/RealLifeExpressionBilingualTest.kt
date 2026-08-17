package com.example.esy_learnenglishsmarter.features.reallife.expressions

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioExpression
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions.ExpressionVisualConfig
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.expressions.RealLifeExpressionUiModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeExpressionBilingualTest {

    private fun createTestScenario(
        id: String = "scenario_restaurant",
        title: String = "How to Speak English at a Restaurant",
        category: String = "Dining & Social",
        location: String = "Cozy Italian Bistro",
        expressions: List<ScenarioExpression> = listOf(
            ScenarioExpression(
                id = "re1",
                expression = "Could we get a table by the window, please?",
                contextNote = "Polite seating preference request upon arrival.",
                politenessLevel = "Very Polite",
                translations = mapOf(
                    "bn" to "জানালার পাশে কি একটি টেবিল দেওয়া যাবে?",
                    "hi" to "क्या खिड़की के पास टेबल मिल सकती है?",
                    "es" to "¿Podríamos tener una mesa junto a la ventana, por favor?",
                    "ar" to "هل يمكننا الحصول على طاولة بجانب النافذة، من فضلك؟",
                    "fr" to "Pourrions-nous avoir une table près de la fenêtre, s'il vous plaît ?",
                    "de" to "Könnten wir bitte einen Tisch am Fenster haben?"
                )
            ),
            ScenarioExpression(
                id = "re2",
                expression = "What do you recommend for the main course?",
                contextNote = "Asking server for dish recommendation.",
                politenessLevel = "Natural / Friendly",
                translations = mapOf(
                    "bn" to "মূল খাবারের জন্য আপনার পছন্দ কোনটি?",
                    "hi" to "मुख्य व्यंजन के लिए आपकी क्या सलाह है?",
                    "es" to "¿Qué recomienda como plato principal?",
                    "ar" to "بماذا توصي للطبق الرئيسي؟",
                    "fr" to "Que recommandez-vous comme plat principal ?",
                    "de" to "Was empfehlen Sie als Hauptspeise?"
                )
            ),
            ScenarioExpression(
                id = "re3",
                expression = "Could I get this without onions, please?",
                contextNote = "Custom ingredient exclusion request.",
                politenessLevel = "Polite",
                translations = mapOf(
                    "bn" to "এটা কি পেঁয়াজ ছাড়া তৈরি করা যাবে?",
                    "hi" to "क्या यह बिना प्याज के मिल सकता है?",
                    "es" to "¿Podría pedir esto sin cebolla, por favor?",
                    "ar" to "هل يمكنني الحصول على هذا بدون بصل، من فضلك؟",
                    "fr" to "Puis-je avoir cela sans oignons, s'il vous plaît ?",
                    "de" to "Kann ich das bitte ohne Zwiebeln bekommen?"
                )
            ),
            ScenarioExpression(
                id = "re4",
                expression = "Could we have the bill, please?",
                contextNote = "Standard polite request for payment total.",
                politenessLevel = "Very Polite",
                translations = mapOf(
                    "bn" to "বিলটা দেওয়া যাবে, দয়া করে?",
                    "hi" to "क्या हमें बिल मिल सकता है, कृपया?",
                    "es" to "¿Nos da la cuenta, por favor?",
                    "ar" to "هل يمكننا الحصول على الفاتورة، من فضلك؟",
                    "fr" to "L'addition, s'il vous plaît.",
                    "de" to "Können wir bitte die Rechnung haben?"
                )
            )
        )
    ): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = id,
            title = title,
            subtitle = "Master dining expressions in English",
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
                    communicationGoals = listOf("Order politely"),
                    culturalTips = listOf("Tipping is customary.")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = emptyList(),
                usefulExpressions = expressions,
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
    fun testRestaurantBengaliExpressionsMapping() {
        val scenario = createTestScenario()
        val uiModel = RealLifeExpressionUiModel.from(scenario, "bn")

        // 1. Hero bilingual assertions
        assertEquals("SAY IT NATURALLY", uiModel.heroTitleEn)
        assertEquals("স্বাভাবিকভাবে ইংরেজিতে কথা বলুন", uiModel.heroTitleNative)
        assertTrue(uiModel.hasNativeHeroTitle)

        // 2. Count assertions
        assertEquals(4, uiModel.totalCount)
        assertEquals(4, uiModel.expressions.size)

        // 3. Expression 1 (Seating) assertions
        val seating = uiModel.expressions[0]
        assertEquals("Could we get a table by the window, please?", seating.expressionEn)
        assertEquals("জানালার পাশে কি একটি টেবিল দেওয়া যাবে?", seating.expressionNative)
        assertTrue(seating.hasNativeExpression)
        assertEquals("Very Polite", seating.politenessLevel)
        assertEquals("অত্যন্ত বিনয়ী", seating.toneLabelNative)
        assertEquals("🙏", seating.toneVisual.emoji)
        assertTrue(seating.hasNativeIntent)
        assertEquals("Arrival & Seating", seating.categoryKey)

        // 4. Expression 4 (Bill) assertions
        val bill = uiModel.expressions[3]
        assertEquals("Could we have the bill, please?", bill.expressionEn)
        assertEquals("বিলটা দেওয়া যাবে, দয়া করে?", bill.expressionNative)
        assertEquals("Bill & Payment", bill.categoryKey)

        // 5. Category Tabs assertions
        assertTrue(uiModel.categories.isNotEmpty())
        assertEquals("ALL", uiModel.categories[0].key)
        assertEquals(4, uiModel.categories[0].count)
    }

    @Test
    fun testAirportHindiExpressionsMapping() {
        val scenario = createTestScenario(
            id = "scenario_airport",
            title = "How to Speak English at an Airport",
            category = "Travel & Flight",
            location = "Terminal 3",
            expressions = listOf(
                ScenarioExpression(
                    id = "ae1",
                    expression = "Which gate does the flight to London depart from?",
                    contextNote = "Asking airport staff for gate information.",
                    politenessLevel = "Polite",
                    translations = mapOf("hi" to "लंदन जाने वाली फ्लाइट किस गेट से जाएगी?")
                )
            )
        )
        val uiModel = RealLifeExpressionUiModel.from(scenario, "hi")

        assertEquals("स्वाभाविक रूप से अंग्रेजी बोलें", uiModel.heroTitleNative)
        assertEquals("✈️", uiModel.visualConfig.primaryEmoji)
        assertEquals("लंदन जाने वाली फ्लाइट किस गेट से जाएगी?", uiModel.expressions[0].expressionNative)
        assertEquals("विनम्र", uiModel.expressions[0].toneLabelNative)
    }

    @Test
    fun testHotelSpanishExpressionsMapping() {
        val scenario = createTestScenario(
            id = "scenario_hotel",
            title = "How to Speak English at a Hotel",
            category = "Hospitality",
            location = "Grand Palace Hotel",
            expressions = listOf(
                ScenarioExpression(
                    id = "he1",
                    expression = "Could I request a late check-out tomorrow?",
                    contextNote = "Polite check-out extension request.",
                    politenessLevel = "Very Polite",
                    translations = mapOf("es" to "¿Podría solicitar una salida tardía mañana?")
                )
            )
        )
        val uiModel = RealLifeExpressionUiModel.from(scenario, "es")

        assertEquals("Exprésate Naturalmente en Inglés", uiModel.heroTitleNative)
        assertEquals("🏨", uiModel.visualConfig.primaryEmoji)
        assertEquals("¿Podría solicitar una salida tardía mañana?", uiModel.expressions[0].expressionNative)
        assertEquals("Muy Cortés", uiModel.expressions[0].toneLabelNative)
    }

    @Test
    fun testDoctorArabicExpressionsMapping() {
        val scenario = createTestScenario(
            id = "scenario_doctor",
            title = "How to Speak English at a Doctor's Clinic",
            category = "Healthcare",
            location = "Central Clinic",
            expressions = listOf(
                ScenarioExpression(
                    id = "de1",
                    expression = "I have had a severe sore throat and fever for two days.",
                    contextNote = "Describing symptoms clearly to doctor.",
                    politenessLevel = "Professional",
                    translations = mapOf("ar" to "أعاني من التهاب شديد في الحلق وحمى منذ يومين.")
                )
            )
        )
        val uiModel = RealLifeExpressionUiModel.from(scenario, "ar")

        assertEquals("تحدث الإنجليزية بشكل طبيعي", uiModel.heroTitleNative)
        assertEquals("🩺", uiModel.visualConfig.primaryEmoji)
        assertEquals("أعاني من التهاب شديد في الحلق وحمى منذ يومين.", uiModel.expressions[0].expressionNative)
        assertEquals("مهني واحترافي", uiModel.expressions[0].toneLabelNative)
    }

    @Test
    fun testBankGermanExpressionsMapping() {
        val scenario = createTestScenario(
            id = "scenario_bank",
            title = "How to Speak English at a Bank",
            category = "Finance",
            location = "Financial District",
            expressions = listOf(
                ScenarioExpression(
                    id = "be1",
                    expression = "I would like to open a checking account, please.",
                    contextNote = "Inquiring about opening new bank account.",
                    politenessLevel = "Polite",
                    translations = mapOf("de" to "Ich möchte bitte ein Girokonto eröffnen.")
                )
            )
        )
        val uiModel = RealLifeExpressionUiModel.from(scenario, "de")

        assertEquals("Natürlich Englisch Sprechen", uiModel.heroTitleNative)
        assertEquals("🏦", uiModel.visualConfig.primaryEmoji)
        assertEquals("Ich möchte bitte ein Girokonto eröffnen.", uiModel.expressions[0].expressionNative)
        assertEquals("Höflich", uiModel.expressions[0].toneLabelNative)
    }

    @Test
    fun testEnglishOnlyFallback() {
        val scenario = createTestScenario()
        val uiModel = RealLifeExpressionUiModel.from(scenario, "en")

        assertFalse(uiModel.hasNativeHeroTitle)
        assertFalse(uiModel.hasNativeHeroSubtitle)
    }

    @Test
    fun testMissingNativeTranslationGracefulFallback() {
        val scenario = createTestScenario(
            expressions = listOf(
                ScenarioExpression(
                    id = "no_trans",
                    expression = "Excuse me, where is the elevator?",
                    contextNote = "Asking for directions inside building.",
                    politenessLevel = "Polite",
                    translations = emptyMap()
                )
            )
        )
        val uiModel = RealLifeExpressionUiModel.from(scenario, "fr")
        val item = uiModel.expressions[0]

        // Should gracefully fall back to contextNote
        assertEquals("Asking for directions inside building.", item.expressionNative)
    }

    @Test
    fun testToneVisualResolutions() {
        assertEquals("🙏", ExpressionVisualConfig.resolveTone("Very Polite").emoji)
        assertEquals("✨", ExpressionVisualConfig.resolveTone("Polite").emoji)
        assertEquals("😊", ExpressionVisualConfig.resolveTone("Natural / Friendly").emoji)
        assertEquals("💼", ExpressionVisualConfig.resolveTone("Professional").emoji)
        assertEquals("💬", ExpressionVisualConfig.resolveTone("Casual").emoji)
        assertEquals("⚡", ExpressionVisualConfig.resolveTone("Direct").emoji)
        assertEquals("🤝", ExpressionVisualConfig.resolveTone("Custom Level").emoji)
    }

    @Test
    fun testScalabilityThreshold() {
        // Small dataset (4 expressions) -> Search not strictly recommended
        val smallScenario = createTestScenario()
        val smallUi = RealLifeExpressionUiModel.from(smallScenario, "bn")
        assertFalse(smallUi.isSearchRecommended)

        // Large dataset (12 expressions) -> Search recommended
        val largeList = (1..12).map {
            ScenarioExpression(
                id = "expr_$it",
                expression = "Expression item number $it",
                contextNote = "Context note for item $it",
                politenessLevel = "Polite"
            )
        }
        val largeScenario = createTestScenario(expressions = largeList)
        val largeUi = RealLifeExpressionUiModel.from(largeScenario, "bn")
        assertTrue(largeUi.isSearchRecommended)
        assertEquals(12, largeUi.totalCount)
    }

    @Test
    fun testVisualConfigFallback() {
        val unknownConfig = ExpressionVisualConfig.resolve(
            iconName = "unknown_icon_abc",
            category = "Custom Category",
            location = "Somewhere Unknown"
        )
        assertNotNull(unknownConfig)
        assertEquals("💬", unknownConfig.primaryEmoji)
    }

    @Test
    fun testVisualUxContractCompliance() {
        val scenario = createTestScenario()
        val uiModel = RealLifeExpressionUiModel.from(scenario, "bn")

        // 1. Verify expressions collection exists and is not empty
        assertTrue(uiModel.expressions.isNotEmpty())

        // 2. Verify all expressions have intent, toneVisual, and 100% full text
        uiModel.expressions.forEach { expr ->
            assertTrue(expr.expressionEn.isNotBlank())
            assertTrue(expr.intentEn.isNotBlank())
            assertNotNull(expr.toneVisual)
            assertTrue(expr.toneVisual.label.isNotBlank())
            assertTrue(expr.toneVisual.emoji.isNotBlank())
        }

        // 3. Verify category tabs contain All Expressions and specific categories
        assertTrue(uiModel.categories.size >= 2)
        assertEquals("ALL", uiModel.categories[0].key)
    }

    @Test
    fun testArabicRtlDirectionalIntegrity() {
        val scenario = createTestScenario()
        val arabicUi = RealLifeExpressionUiModel.from(scenario, "ar")

        assertEquals("ar", arabicUi.nativeLanguageCode)
        assertTrue(arabicUi.hasNativeHeroTitle)
        assertEquals("هل يمكننا الحصول على طاولة بجانب النافذة، من فضلك؟", arabicUi.expressions[0].expressionNative)

        // Verify English expression remains intact LTR content
        assertEquals("Could we get a table by the window, please?", arabicUi.expressions[0].expressionEn)
    }
}

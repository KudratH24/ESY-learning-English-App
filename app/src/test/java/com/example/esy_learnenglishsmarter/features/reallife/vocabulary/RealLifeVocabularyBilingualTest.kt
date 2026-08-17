package com.example.esy_learnenglishsmarter.features.reallife.vocabulary

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioContent
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.RealLifeScenarioDomain
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioReviewSummary
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioVocabularyItem
import com.example.esy_learnenglishsmarter.features.reallife.domain.model.SituationIntro
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.RealLifeVocabularyUiModel
import com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.VocabularyVisualConfig
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeVocabularyBilingualTest {

    private fun createTestScenario(
        id: String = "scenario_restaurant",
        title: String = "How to Speak English at a Restaurant",
        category: String = "Dining & Social",
        location: String = "Cozy Italian Bistro",
        vocabItems: List<ScenarioVocabularyItem> = listOf(
            ScenarioVocabularyItem(
                id = "rv1",
                word = "Reservation",
                ipa = "/ˌrez.əˈveɪ.ʃən/",
                meaning = "An arrangement to have a table kept for you in advance.",
                exampleSentence = "I made a reservation for four people at 8:00 PM.",
                translations = mapOf(
                    "bn" to "অগ্রিম বুকিং (রিজার্ভেশন)",
                    "hi" to "आरक्षण (रिजर्वेशन)",
                    "es" to "Reserva",
                    "ar" to "حجز",
                    "fr" to "Réservation",
                    "de" to "Reservierung"
                )
            ),
            ScenarioVocabularyItem(
                id = "rv2",
                word = "Appetizer",
                ipa = "/ˈæp.ə.taɪ.zər/",
                meaning = "A small portion of food served before the main meal.",
                exampleSentence = "We ordered garlic bread as an appetizer.",
                translations = mapOf(
                    "bn" to "মূল খাবারের আগের হালকা খাবার (স্টার্টার)",
                    "hi" to "स्टार्टर / शुरुआती व्यंजन",
                    "es" to "Aperitivo / Entrada",
                    "ar" to "مقبلات",
                    "fr" to "Entrée",
                    "de" to "Vorspeise"
                )
            ),
            ScenarioVocabularyItem(
                id = "rv3",
                word = "Beverage",
                ipa = "/ˈbev.ər.ɪdʒ/",
                meaning = "Any drink other than water.",
                exampleSentence = "Would you like a hot beverage?",
                translations = mapOf(
                    "bn" to "পানীয়",
                    "hi" to "पेय पदार्थ",
                    "es" to "Bebida",
                    "ar" to "مشروب",
                    "fr" to "Boisson",
                    "de" to "Getränk"
                )
            ),
            ScenarioVocabularyItem(
                id = "rv4",
                word = "Bill / Check",
                ipa = "/bɪl/",
                meaning = "A printed statement of money owed for the meal.",
                exampleSentence = "Could we have the bill, please?",
                translations = mapOf(
                    "bn" to "খাবারের বিল",
                    "hi" to "बिल",
                    "es" to "Cuenta",
                    "ar" to "فاتورة الحساب",
                    "fr" to "Addition",
                    "de" to "Rechnung"
                )
            )
        )
    ): RealLifeScenarioDomain {
        return RealLifeScenarioDomain(
            id = id,
            title = title,
            subtitle = "Master dining vocabulary in English",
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
                    communicationGoals = listOf("Learn dining terms"),
                    culturalTips = listOf("Tipping is customary.")
                ),
                whatYouNeedToSay = emptyList(),
                essentialVocabulary = vocabItems,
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
    fun testRestaurantBengaliVocabularyMapping() {
        val scenario = createTestScenario(id = "scenario_restaurant")
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "bn")

        // 1. Hero bilingual assertions
        assertEquals("DISCOVER KEY REAL-LIFE WORDS", uiModel.heroTitleEn)
        assertEquals("বাস্তব জীবনের প্রয়োজনীয় শব্দভাণ্ডার", uiModel.heroTitleNative)
        assertTrue(uiModel.hasNativeHeroTitle)

        // 2. Word count assertions
        assertEquals(4, uiModel.totalWordCount)
        assertEquals(4, uiModel.words.size)

        // 3. Word 1 (Reservation) assertions
        val reservation = uiModel.words[0]
        assertEquals("Reservation", reservation.word)
        assertEquals("/ˌrez.əˈveɪ.ʃən/", reservation.ipa)
        assertEquals("অগ্রিম বুকিং (রিজার্ভেশন)", reservation.meaningNative)
        assertTrue(reservation.hasNativeMeaning)
        assertEquals("🪑", reservation.emoji)
        assertTrue(reservation.hasExample)
        assertEquals("I made a reservation for four people at 8:00 PM.", reservation.exampleEn)

        // 4. Word 4 (Bill / Check) assertions
        val bill = uiModel.words[3]
        assertEquals("Bill / Check", bill.word)
        assertEquals("খাবারের বিল", bill.meaningNative)
        assertEquals("🧾", bill.emoji)
        assertEquals("Payment & Bill", bill.categoryKey)

        // 5. Category Tabs assertions
        assertTrue(uiModel.categories.isNotEmpty())
        assertEquals("ALL", uiModel.categories[0].key)
        assertEquals(4, uiModel.categories[0].count)
    }

    @Test
    fun testAirportHindiVocabularyMapping() {
        val scenario = createTestScenario(
            id = "scenario_airport",
            title = "How to Speak English at an Airport",
            category = "Travel & Flight",
            location = "Terminal 3",
            vocabItems = listOf(
                ScenarioVocabularyItem(
                    id = "av1",
                    word = "Boarding Pass",
                    ipa = "/ˈbɔː.dɪŋ ˌpɑːs/",
                    meaning = "A document provided to a passenger that gives access to the aircraft.",
                    exampleSentence = "Please have your passport and boarding pass ready.",
                    translations = mapOf("hi" to "बोर्डिंग पास (यात्रा अनुमति पत्र)")
                )
            )
        )
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "hi")

        assertEquals("वास्तविक जीवन की आवश्यक शब्दावली", uiModel.heroTitleNative)
        assertEquals("✈️", uiModel.visualConfig.primaryEmoji)
        assertEquals("Boarding Pass", uiModel.words[0].word)
        assertEquals("बोर्डिंग पास (यात्रा अनुमति पत्र)", uiModel.words[0].meaningNative)
        assertEquals("🎫", uiModel.words[0].emoji)
    }

    @Test
    fun testHotelSpanishVocabularyMapping() {
        val scenario = createTestScenario(
            id = "scenario_hotel",
            title = "How to Speak English at a Hotel",
            category = "Hospitality",
            location = "Grand Palace Hotel",
            vocabItems = listOf(
                ScenarioVocabularyItem(
                    id = "hv1",
                    word = "Check-in",
                    ipa = "/ˈtʃek.ɪn/",
                    meaning = "The process of arriving and registering at a hotel.",
                    exampleSentence = "What time is check-in?",
                    translations = mapOf("es" to "Registro de llegada")
                )
            )
        )
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "es")

        assertEquals("Descubre el Vocabulario Clave", uiModel.heroTitleNative)
        assertEquals("🏨", uiModel.visualConfig.primaryEmoji)
        assertEquals("Registro de llegada", uiModel.words[0].meaningNative)
    }

    @Test
    fun testDoctorArabicVocabularyMapping() {
        val scenario = createTestScenario(
            id = "scenario_doctor",
            title = "How to Speak English at a Doctor's Clinic",
            category = "Healthcare",
            location = "Central Clinic",
            vocabItems = listOf(
                ScenarioVocabularyItem(
                    id = "dv1",
                    word = "Prescription",
                    ipa = "/prɪˈskrɪp.ʃən/",
                    meaning = "A doctor's written instruction for medicine.",
                    exampleSentence = "The doctor gave me a prescription for antibiotics.",
                    translations = mapOf("ar" to "وصفة طبية (روشتة)")
                )
            )
        )
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "ar")

        assertEquals("اكتشف المفردات الأساسية للحياة الواقعية", uiModel.heroTitleNative)
        assertEquals("🩺", uiModel.visualConfig.primaryEmoji)
        assertEquals("وصفة طبية (روشتة)", uiModel.words[0].meaningNative)
        assertEquals("💊", uiModel.words[0].emoji)
    }

    @Test
    fun testBankGermanVocabularyMapping() {
        val scenario = createTestScenario(
            id = "scenario_bank",
            title = "How to Speak English at a Bank",
            category = "Finance",
            location = "Financial District",
            vocabItems = listOf(
                ScenarioVocabularyItem(
                    id = "bv1",
                    word = "Account Balance",
                    ipa = "/əˈkaʊnt ˌbæl.əns/",
                    meaning = "The amount of money in a financial repository.",
                    exampleSentence = "Can you check my account balance?",
                    translations = mapOf("de" to "Kontostand")
                )
            )
        )
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "de")

        assertEquals("Wichtigen Wortschatz Entdecken", uiModel.heroTitleNative)
        assertEquals("🏦", uiModel.visualConfig.primaryEmoji)
        assertEquals("Kontostand", uiModel.words[0].meaningNative)
    }

    @Test
    fun testEnglishOnlyFallback() {
        val scenario = createTestScenario()
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "en")

        assertFalse(uiModel.hasNativeHeroTitle)
        assertFalse(uiModel.hasNativeHeroSubtitle)
    }

    @Test
    fun testScalabilityWordCountThresholds() {
        // Small dataset (4 words) -> Search not strictly recommended
        val smallScenario = createTestScenario()
        val smallUi = RealLifeVocabularyUiModel.from(smallScenario, "bn")
        assertFalse(smallUi.isSearchRecommended)

        // Large dataset (15 words) -> Search recommended
        val largeWords = (1..15).map {
            ScenarioVocabularyItem(
                id = "word_$it",
                word = "Term $it",
                ipa = "/tɜːm/",
                meaning = "Definition of term $it",
                exampleSentence = "Example of term $it"
            )
        }
        val largeScenario = createTestScenario(vocabItems = largeWords)
        val largeUi = RealLifeVocabularyUiModel.from(largeScenario, "bn")
        assertTrue(largeUi.isSearchRecommended)
        assertEquals(15, largeUi.totalWordCount)
    }

    @Test
    fun testIncompleteDataGracefulDegradation() {
        val incompleteScenario = createTestScenario(
            vocabItems = listOf(
                ScenarioVocabularyItem(
                    id = "inc1",
                    word = "MinimalWord",
                    ipa = "",
                    meaning = "Only english meaning available",
                    exampleSentence = "",
                    translations = emptyMap()
                )
            )
        )
        val uiModel = RealLifeVocabularyUiModel.from(incompleteScenario, "bn")
        val word = uiModel.words[0]

        assertEquals("MinimalWord", word.word)
        assertFalse(word.hasIpa)
        assertFalse(word.hasExample)
        assertEquals("Only english meaning available", word.meaningEn)
    }

    @Test
    fun testVocabularyVisualConfigFallback() {
        val unknownConfig = VocabularyVisualConfig.resolve(
            iconName = "unknown_scenario_xyz",
            category = "Custom Category",
            location = "Unknown Venue"
        )
        assertNotNull(unknownConfig)
        assertEquals("📖", unknownConfig.primaryEmoji)
    }

    @Test
    fun testWordHighlightRangeCalculation() {
        val word = com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.vocabulary.VocabularyWordUiModel(
            id = "w1",
            word = "Reservation",
            ipa = "/ˌrez.əˈveɪ.ʃən/",
            meaningEn = "An advance booking.",
            exampleEn = "I made a reservation for four people at 8:00 PM.",
            categoryKey = "Dining",
            categoryTitleEn = "Dining",
            icon = VocabularyVisualConfig.resolveWordVisual("Reservation").first,
            emoji = "🪑"
        )
        val range = word.findWordHighlightRange()
        assertNotNull(range)
        assertEquals(9, range!!.first)
        assertEquals(19, range.last) // "reservation".length = 11, from idx 9 to 19 inclusive
        assertEquals("reservation", word.exampleEn!!.substring(range.first, range.last + 1).lowercase())
    }

    @Test
    fun testVisualUxContractCompliance() {
        val scenario = createTestScenario()
        val uiModel = RealLifeVocabularyUiModel.from(scenario, "bn")

        // 1. Verify words collection exists and is not empty
        assertTrue(uiModel.words.isNotEmpty())

        // 2. Verify all words have valid categories and 100% full text
        uiModel.words.forEach { word ->
            assertTrue(word.word.isNotBlank())
            assertTrue(word.meaningEn.isNotBlank())
            assertNotNull(word.categoryKey)
        }

        // 3. Verify category tabs contain All Words and specific categories
        assertTrue(uiModel.categories.size >= 2)
        assertEquals("ALL", uiModel.categories[0].key)
    }

    @Test
    fun testArabicRtlDirectionalIntegrity() {
        val scenario = createTestScenario()
        val arabicUi = RealLifeVocabularyUiModel.from(scenario, "ar")

        assertEquals("ar", arabicUi.nativeLanguageCode)
        assertTrue(arabicUi.hasNativeHeroTitle)
        assertEquals("حجز", arabicUi.words[0].meaningNative)

        // Verify English sentence remains intact LTR content
        assertEquals("I made a reservation for four people at 8:00 PM.", arabicUi.words[0].exampleEn)
    }
}

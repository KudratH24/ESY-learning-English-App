package com.example.esy_learnenglishsmarter.features.reallife.mcq

import com.example.esy_learnenglishsmarter.features.reallife.domain.model.ScenarioMcqQuestion
import com.example.esy_learnenglishsmarter.features.reallife.presentation.theme.RealLifeVisualTokens
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RealLifeMcqTest {

    private fun createSampleQuestions(): List<ScenarioMcqQuestion> {
        return listOf(
            ScenarioMcqQuestion(
                id = "mcq1",
                prompt = "The waiter asks: 'Are you ready to order?' What is the most natural polite response?",
                options = listOf(
                    "Give me food now.",
                    "Yes, we'd like to start with the soup, please.",
                    "I want to eat everything.",
                    "No order yet."
                ),
                correctOptionIndex = 1,
                explanation = "'Yes, we'd like to start with...' is polite and standard for ordering food in English."
            ),
            ScenarioMcqQuestion(
                id = "mcq2",
                prompt = "How do you politely ask for the check at the end of the meal?",
                options = listOf(
                    "Could we get the check, please?",
                    "Money take please.",
                    "Give bill now.",
                    "I am done paying."
                ),
                correctOptionIndex = 0,
                explanation = "'Could we get the check, please?' is the standard natural way to request the bill."
            )
        )
    }

    @Test
    fun testMcqDataIntegrity() {
        val questions = createSampleQuestions()
        assertEquals(2, questions.size)

        questions.forEach { q ->
            assertTrue("Question ID must not be blank", q.id.isNotBlank())
            assertTrue("Prompt must not be blank", q.prompt.isNotBlank())
            assertTrue("Options list must have at least 2 choices", q.options.size >= 2)
            assertTrue(
                "Correct option index must be in range 0 until ${q.options.size}",
                q.correctOptionIndex in 0 until q.options.size
            )
            assertTrue("Explanation must not be blank", q.explanation.isNotBlank())
        }
    }

    @Test
    fun testAnswerEvaluation() {
        val questions = createSampleQuestions()

        val q1 = questions[0]
        assertEquals(1, q1.correctOptionIndex)
        assertTrue(1 == q1.correctOptionIndex)
        assertFalse(0 == q1.correctOptionIndex)
        assertFalse(2 == q1.correctOptionIndex)
        assertFalse(3 == q1.correctOptionIndex)

        val q2 = questions[1]
        assertEquals(0, q2.correctOptionIndex)
        assertTrue(0 == q2.correctOptionIndex)
        assertFalse(1 == q2.correctOptionIndex)
    }

    @Test
    fun testVisualUxDimensionsAndTouchTargets() {
        assertTrue(
            "Minimum touch target must be at least 48dp",
            RealLifeVisualTokens.Dimensions.minTouchTargetSize.value >= 48f
        )
        assertTrue(
            "Standard card corner radius must be >= 12dp",
            RealLifeVisualTokens.Dimensions.standardCardCornerRadius.value >= 12f
        )
    }

    @Test
    fun testScoreAndAccuracyCalculation() {
        val questions = createSampleQuestions()
        val total = questions.size

        // 0 correct out of 2 -> 0%
        var correct = 0
        var percentage = (correct * 100) / total
        assertEquals(0, percentage)

        // 1 correct out of 2 -> 50%
        correct = 1
        percentage = (correct * 100) / total
        assertEquals(50, percentage)

        // 2 correct out of 2 -> 100%
        correct = 2
        percentage = (correct * 100) / total
        assertEquals(100, percentage)
    }
}

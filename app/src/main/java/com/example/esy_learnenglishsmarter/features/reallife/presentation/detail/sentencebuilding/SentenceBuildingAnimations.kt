package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.sentencebuilding

import androidx.compose.animation.core.AnimationSpec
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween

/**
 * Production-grade, lightweight, Compose-friendly animation specifications
 * for the Sentence Construction Playground.
 * Respects performance and provides calm, tactile micro-interactions.
 */
object SentenceBuildingAnimations {

    /**
     * Soft spring entrance when a word is tapped from the bank into the rail.
     */
    val wordEntranceSpring = spring<Float>(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessLow
    )

    /**
     * Quick, clean fade/scale when a word is removed from the rail.
     */
    val wordRemovalSpec: AnimationSpec<Float> = tween(
        durationMillis = 180,
        easing = FastOutLinearInEasing
    )

    /**
     * Smooth interpolation for the linear exercise progress bar.
     */
    val progressTween: AnimationSpec<Float> = tween(
        durationMillis = 400,
        easing = FastOutSlowInEasing
    )

    /**
     * Gentle expandable container transition for diagnostic error and hint cards.
     */
    val cardExpansionSpec: AnimationSpec<Int> = tween(
        durationMillis = 280,
        easing = LinearOutSlowInEasing
    )

    /**
     * Restrained celebratory scale pulse for perfect sentence construction.
     */
    val successScaleTween: AnimationSpec<Float> = tween(
        durationMillis = 350,
        easing = FastOutSlowInEasing
    )

    /**
     * Radial sweep animation for the mastery score arc/circle.
     */
    val masterySweepTween: AnimationSpec<Float> = tween(
        durationMillis = 900,
        easing = FastOutSlowInEasing
    )

    /**
     * Subtle alpha transition when adaptive difficulty adjustments are indicated.
     */
    val adaptiveFeedbackTween: AnimationSpec<Float> = tween(
        durationMillis = 300,
        easing = LinearOutSlowInEasing
    )
}

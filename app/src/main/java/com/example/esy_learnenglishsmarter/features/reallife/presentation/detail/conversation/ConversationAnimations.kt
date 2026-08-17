package com.example.esy_learnenglishsmarter.features.reallife.presentation.detail.conversation

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween

/**
 * Centralized Compose animation specifications for Section 07 Conversation Studio.
 */
object ConversationAnimations {

    /**
     * Tactile spring for conversational turn entrance and speech bubbles.
     */
    val bubbleEntranceSpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioMediumBouncy,
        stiffness = Spring.StiffnessLow
    )

    /**
     * Tactile spring for selectable response option cards.
     */
    val responseCardSpring: SpringSpec<Float> = spring(
        dampingRatio = Spring.DampingRatioLowBouncy,
        stiffness = Spring.StiffnessMedium
    )

    /**
     * Smooth tween for progress bars and turn progression indicators.
     */
    val progressTween: TweenSpec<Float> = tween(
        durationMillis = 400,
        easing = FastOutSlowInEasing
    )

    /**
     * Card expansion tween for feedback, tone explanations, and bridges.
     */
    val feedbackExpansionSpec: TweenSpec<Float> = tween(
        durationMillis = 350,
        easing = LinearOutSlowInEasing
    )

    /**
     * Pop/Scale animation for celebration badges and conversation completion.
     */
    val celebrationScaleTween: TweenSpec<Float> = tween(
        durationMillis = 500,
        easing = FastOutSlowInEasing
    )

    /**
     * Subtle pulse animation for speaking/listening audio prompts.
     */
    val audioPulseTween: TweenSpec<Float> = tween(
        durationMillis = 300,
        easing = FastOutSlowInEasing
    )
}

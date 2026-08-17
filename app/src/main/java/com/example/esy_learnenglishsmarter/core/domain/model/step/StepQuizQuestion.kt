package com.example.esy_learnenglishsmarter.core.domain.model.step

import kotlinx.serialization.Serializable

@Serializable
data class StepQuizQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctOptionIndex: Int,
    val explanation: String
)

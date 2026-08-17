package com.example.esy_learnenglishsmarter.core.domain.model.step

import kotlinx.serialization.Serializable

@Serializable
data class LessonSection(
    val title: String,
    val explanation: String,
    val formula: String? = null,
    val examples: List<LessonExample> = emptyList()
)

package com.example.esy_learnenglishsmarter.core.domain.model.step

import kotlinx.serialization.Serializable

@Serializable
data class StepLessonContent(
    val sections: List<LessonSection> = emptyList(),
    val audioPhrases: List<String> = emptyList()
)

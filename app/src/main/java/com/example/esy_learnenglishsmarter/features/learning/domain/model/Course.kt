package com.example.esy_learnenglishsmarter.features.learning.domain.model

data class Course(
    val id: String,
    val title: String,
    val description: String,
    val thumbnailUrl: String?,
    val totalUnits: Int,
    val difficulty: DifficultyLevel
)

enum class DifficultyLevel {
    BEGINNER, INTERMEDIATE, ADVANCED
}

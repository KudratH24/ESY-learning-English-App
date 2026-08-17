package com.example.esy_learnenglishsmarter.features.learning.domain.model

data class Unit(
    val id: String,
    val courseId: String,
    val title: String,
    val order: Int,
    val lessons: List<Lesson> = emptyList(),
)

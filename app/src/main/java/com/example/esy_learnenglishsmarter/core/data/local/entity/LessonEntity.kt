package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey val id: String,
    val title: String,
    val description: String,
    val level: String,
    val unitNumber: Int,
    val totalSteps: Int
)

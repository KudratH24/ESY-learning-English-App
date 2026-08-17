package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "step_table")
data class StepEntity(
    @PrimaryKey
    val stepNumber: Int,
    val title: String,
    val category: String,
    val description: String,
    val lessonContentJson: String,
    val quizQuestionsJson: String,
    val passScorePercentage: Int = 80,
    val isUnlocked: Boolean = false,
    val isCompleted: Boolean = false
)

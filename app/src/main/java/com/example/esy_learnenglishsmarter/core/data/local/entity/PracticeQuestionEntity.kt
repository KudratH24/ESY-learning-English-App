package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "practice_questions",
    foreignKeys = [
        ForeignKey(
            entity = LessonEntity::class,
            parentColumns = ["id"],
            childColumns = ["lessonId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("lessonId")]
)
data class PracticeQuestionEntity(
    @PrimaryKey val id: String,
    val lessonId: String,
    val type: String,
    val prompt: String,
    val optionsJson: String,
    val correctAnswer: String,
    val explanation: String
)

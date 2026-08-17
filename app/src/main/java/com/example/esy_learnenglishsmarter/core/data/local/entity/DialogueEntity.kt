package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "dialogues",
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
data class DialogueEntity(
    @PrimaryKey val id: String,
    val lessonId: String,
    val title: String,
    val linesJson: String,
    val keyExpressionsJson: String?
)

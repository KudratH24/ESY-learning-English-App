package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "grammar",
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
data class GrammarEntity(
    @PrimaryKey val id: String,
    val lessonId: String,
    val title: String,
    val rule: String,
    val pattern: String,
    val examplesJson: String,
    val commonMistakesJson: String?
)

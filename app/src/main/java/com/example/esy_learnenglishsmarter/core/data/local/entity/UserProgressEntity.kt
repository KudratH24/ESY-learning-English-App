package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgressEntity(
    @PrimaryKey val id: String = "default_user",
    val completedLessonsJson: String,
    val streakCount: Int,
    val totalXp: Int,
    val lastActiveDate: String
)

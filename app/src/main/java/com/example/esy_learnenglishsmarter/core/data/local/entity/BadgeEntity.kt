package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "badge_table")
data class BadgeEntity(
    @PrimaryKey
    val badgeId: String,
    val title: String,
    val description: String,
    val emoji: String,
    val tier: Int,
    val milestoneStepNumber: Int,
    val earnedAt: Long = 0L
)

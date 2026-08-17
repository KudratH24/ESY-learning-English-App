package com.example.esy_learnenglishsmarter.core.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "real_life_scenarios")
data class RealLifeScenarioEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val subtitle: String,
    val category: String,
    val difficulty: String,
    val estimatedMinutes: Int,
    val iconName: String,
    val imageResName: String? = null,
    val sortOrder: Int,
    val prerequisiteScenarioId: String? = null,
    val contentJson: String,
    val isCompleted: Boolean = false,
    val isUnlocked: Boolean = true
)

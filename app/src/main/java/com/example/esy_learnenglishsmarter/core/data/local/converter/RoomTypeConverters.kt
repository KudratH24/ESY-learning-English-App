package com.example.esy_learnenglishsmarter.core.data.local.converter

import androidx.room.TypeConverter
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

/**
 * Room Type Converters for JSON ↔ List<String> transformations.
 * Uses kotlinx.serialization for safe, consistent parsing.
 */
class RoomTypeConverters {

    private val json = Json { ignoreUnknownKeys = true }

    @TypeConverter
    fun stringListToJson(value: List<String>): String {
        return json.encodeToString(value)
    }

    @TypeConverter
    fun jsonToStringList(value: String): List<String> {
        return try {
            json.decodeFromString<List<String>>(value)
        } catch (e: Exception) {
            emptyList()
        }
    }
}

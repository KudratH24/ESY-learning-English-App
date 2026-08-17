package com.example.esy_learnenglishsmarter.core.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.esy_learnenglishsmarter.core.data.local.entity.DialogueEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DialogueDao {

    @Query("SELECT * FROM dialogues WHERE lessonId = :lessonId")
    fun getDialoguesByLessonId(lessonId: String): Flow<List<DialogueEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDialogues(items: List<DialogueEntity>)
}

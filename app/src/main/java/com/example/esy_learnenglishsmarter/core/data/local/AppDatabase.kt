package com.example.esy_learnenglishsmarter.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.esy_learnenglishsmarter.core.data.local.converter.RoomTypeConverters
import com.example.esy_learnenglishsmarter.core.data.local.dao.BadgeDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.DialogueDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.GrammarDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.LessonDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.PracticeDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.RealLifeScenarioDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.StepDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.UserProgressDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.VocabularyDao
import com.example.esy_learnenglishsmarter.core.data.local.entity.BadgeEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.DialogueEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.GrammarEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.LessonEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.PracticeQuestionEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.RealLifeScenarioEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.StepEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.UserProgressEntity
import com.example.esy_learnenglishsmarter.core.data.local.entity.VocabularyEntity

@Database(
    entities = [
        LessonEntity::class,
        VocabularyEntity::class,
        GrammarEntity::class,
        DialogueEntity::class,
        PracticeQuestionEntity::class,
        UserProgressEntity::class,
        StepEntity::class,
        BadgeEntity::class,
        RealLifeScenarioEntity::class
    ],
    version = 5,
    exportSchema = false
)
@TypeConverters(RoomTypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun lessonDao(): LessonDao
    abstract fun vocabularyDao(): VocabularyDao
    abstract fun grammarDao(): GrammarDao
    abstract fun dialogueDao(): DialogueDao
    abstract fun practiceDao(): PracticeDao
    abstract fun userProgressDao(): UserProgressDao
    abstract fun stepDao(): StepDao
    abstract fun badgeDao(): BadgeDao
    abstract fun realLifeScenarioDao(): RealLifeScenarioDao
}

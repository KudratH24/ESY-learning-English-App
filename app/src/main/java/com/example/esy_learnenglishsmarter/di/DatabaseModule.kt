package com.example.esy_learnenglishsmarter.di

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.esy_learnenglishsmarter.core.data.local.AppDatabase
import com.example.esy_learnenglishsmarter.core.data.local.dao.BadgeDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.DialogueDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.GrammarDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.LessonDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.PracticeDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.RealLifeScenarioDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.StepDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.UserProgressDao
import com.example.esy_learnenglishsmarter.core.data.local.dao.VocabularyDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private val MIGRATION_4_5 = object : Migration(4, 5) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL("ALTER TABLE real_life_scenarios ADD COLUMN imageResName TEXT DEFAULT NULL")
            db.execSQL("ALTER TABLE real_life_scenarios ADD COLUMN prerequisiteScenarioId TEXT DEFAULT NULL")
        }
    }

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "esy_learning_database.db"
        )
        .addMigrations(MIGRATION_4_5)
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideLessonDao(db: AppDatabase): LessonDao = db.lessonDao()

    @Provides
    fun provideVocabularyDao(db: AppDatabase): VocabularyDao = db.vocabularyDao()

    @Provides
    fun provideGrammarDao(db: AppDatabase): GrammarDao = db.grammarDao()

    @Provides
    fun provideDialogueDao(db: AppDatabase): DialogueDao = db.dialogueDao()

    @Provides
    fun providePracticeDao(db: AppDatabase): PracticeDao = db.practiceDao()

    @Provides
    fun provideUserProgressDao(db: AppDatabase): UserProgressDao = db.userProgressDao()

    @Provides
    fun provideStepDao(db: AppDatabase): StepDao = db.stepDao()

    @Provides
    fun provideBadgeDao(db: AppDatabase): BadgeDao = db.badgeDao()

    @Provides
    fun provideRealLifeScenarioDao(db: AppDatabase): RealLifeScenarioDao = db.realLifeScenarioDao()
}

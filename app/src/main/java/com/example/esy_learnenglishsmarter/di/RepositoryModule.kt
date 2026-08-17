package com.example.esy_learnenglishsmarter.di

import com.example.esy_learnenglishsmarter.core.data.repository.DataStoreUserPreferencesRepository
import com.example.esy_learnenglishsmarter.core.data.repository.LearningRepositoryImpl
import com.example.esy_learnenglishsmarter.core.domain.repository.LearningRepository
import com.example.esy_learnenglishsmarter.core.domain.repository.UserPreferencesRepository
import com.example.esy_learnenglishsmarter.features.reallife.data.repository.RealLifeRepositoryImpl
import com.example.esy_learnenglishsmarter.features.reallife.domain.repository.RealLifeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserPreferencesRepository(
        dataStoreUserPreferencesRepository: DataStoreUserPreferencesRepository
    ): UserPreferencesRepository

    @Binds
    @Singleton
    abstract fun bindLearningRepository(
        learningRepositoryImpl: LearningRepositoryImpl
    ): LearningRepository

    @Binds
    @Singleton
    abstract fun bindRealLifeRepository(
        realLifeRepositoryImpl: RealLifeRepositoryImpl
    ): RealLifeRepository
}


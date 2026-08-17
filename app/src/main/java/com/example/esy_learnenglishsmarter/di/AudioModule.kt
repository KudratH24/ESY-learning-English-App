package com.example.esy_learnenglishsmarter.di

import android.content.Context
import com.example.esy_learnenglishsmarter.core.utils.SoundEffectManager
import com.example.esy_learnenglishsmarter.core.utils.TextToSpeechManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AudioModule {

    @Provides
    @Singleton
    fun provideTextToSpeechManager(
        @ApplicationContext context: Context
    ): TextToSpeechManager {
        return TextToSpeechManager(context)
    }

    @Provides
    @Singleton
    fun provideSoundEffectManager(): SoundEffectManager {
        return SoundEffectManager()
    }
}

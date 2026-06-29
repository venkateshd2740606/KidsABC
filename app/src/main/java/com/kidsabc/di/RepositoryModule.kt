package com.kidsabc.di

import com.kidsabc.data.repository.ChallengeRepositoryImpl
import com.kidsabc.data.repository.GameRepositoryImpl
import com.kidsabc.data.repository.PreferencesRepositoryImpl
import com.kidsabc.data.repository.ProgressionRepositoryImpl
import com.kidsabc.domain.repository.ChallengeRepository
import com.kidsabc.domain.repository.GameRepository
import com.kidsabc.domain.repository.PreferencesRepository
import com.kidsabc.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}

package com.kidsabc.di

import android.content.Context
import androidx.room.Room
import com.kidsabc.data.local.database.KidsABCDatabase
import com.kidsabc.data.local.database.dao.AchievementDao
import com.kidsabc.data.local.database.dao.ChallengeDao
import com.kidsabc.data.local.database.dao.EconomyDao
import com.kidsabc.data.local.database.dao.GameDao
import com.kidsabc.data.local.database.dao.ProfileDao
import com.kidsabc.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsABCDatabase =
        Room.databaseBuilder(context, KidsABCDatabase::class.java, "kidsabc.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsABCDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsABCDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsABCDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsABCDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsABCDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsABCDatabase): ProfileDao = db.profileDao()
}

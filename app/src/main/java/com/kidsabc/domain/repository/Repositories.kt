package com.kidsabc.domain.repository

import com.kidsabc.domain.model.Achievement
import com.kidsabc.domain.model.ChallengeRecord
import com.kidsabc.domain.model.ChallengeType
import com.kidsabc.domain.model.KidsABCGame
import com.kidsabc.domain.model.KidsABCLevel
import com.kidsabc.domain.model.Difficulty
import com.kidsabc.domain.model.EconomyState
import com.kidsabc.domain.model.PuzzleProfile
import com.kidsabc.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsABCGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsABCGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsABCGame?
    suspend fun createEndlessGame(wave: Int): KidsABCGame
    suspend fun saveGame(game: KidsABCGame): Long
    suspend fun getGame(gameId: Long): KidsABCGame?
    suspend fun getInProgressGame(): KidsABCGame?
    fun observeInProgressGame(): Flow<KidsABCGame?>
    suspend fun completeGame(game: KidsABCGame): KidsABCGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsABCLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsABCGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsABCGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsABCGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidsabc.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidsabc.domain.model.UserPreferences) -> com.kidsabc.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}

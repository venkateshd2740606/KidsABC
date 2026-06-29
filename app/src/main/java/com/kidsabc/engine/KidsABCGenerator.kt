package com.kidsabc.engine

import com.kidsabc.domain.model.AlphabetEntry
import com.kidsabc.domain.model.Difficulty
import com.kidsabc.domain.model.GenerationProfile
import com.kidsabc.domain.model.KidsABCLevel
import kotlin.random.Random

object KidsABCGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): KidsABCLevel {
        val letterIndex = resolveLetterIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, letterIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): KidsABCLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Kids ABC Level\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        letterIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false
    ): KidsABCLevel {
        val entry = AlphabetBank.byIndex(letterIndex)
        val random = Random(seed)
        val quiz = buildQuiz(entry, random)
        return KidsABCLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            letterIndex = letterIndex,
            entry = entry,
            quizOptions = quiz.options,
            quizCorrectIndex = quiz.correctIndex,
            quizPrompt = entry.quizPrompt(com.kidsabc.domain.model.LearningLanguage.ENGLISH),
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    fun buildQuiz(entry: AlphabetEntry, random: Random): QuizBuild {
        val distractors = entry.quizDistractors
            .filter { !it.equals(entry.letter, ignoreCase = true) }
            .distinct()
            .take(3)
        val options = (listOf(entry.letter) + distractors).take(KidsABCLevel.OPTIONS_PER_QUIZ)
        val shuffledIndices = options.indices.shuffled(random)
        val shuffledOptions = shuffledIndices.map { options[it] }
        val correctIndex = shuffledOptions.indexOfFirst { it.equals(entry.letter, ignoreCase = true) }
        return QuizBuild(shuffledOptions, correctIndex.coerceAtLeast(0))
    }

    private fun resolveLetterIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % AlphabetBank.all.size
        return (base + profile.letterOffsetModifier).coerceIn(0, AlphabetBank.all.lastIndex)
    }

    data class QuizBuild(val options: List<Char>, val correctIndex: Int)
}

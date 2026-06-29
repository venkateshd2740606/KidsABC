package com.kidsabc.engine

import com.kidsabc.domain.model.Difficulty
import com.kidsabc.domain.model.GameStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KidsABCEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsABCEngine.validateLevel(level))
    }

    @Test
    fun nextStep_advancesFromLearnToTrace() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsABCEngine.createInitialGame(level)
        assertEquals(0, game.currentStepIndex)
        game = KidsABCEngine.nextStep(game)
        assertEquals(1, game.currentStepIndex)
    }

    @Test
    fun completeTrace_allowsNextStep() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsABCEngine.createInitialGame(level)
        game = KidsABCEngine.nextStep(game)
        game = KidsABCEngine.completeTrace(game)
        assertTrue(game.traceCompleted)
        assertTrue(KidsABCEngine.canNextStep(game))
    }

    @Test
    fun selectQuizAnswer_correctCompletesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsABCEngine.createInitialGame(level)
        game = KidsABCEngine.nextStep(game)
        game = KidsABCEngine.completeTrace(game)
        game = KidsABCEngine.nextStep(game)
        game = KidsABCEngine.selectQuizAnswer(game, level.quizCorrectIndex)
        assertTrue(game.isCompleted)
        assertEquals(1, game.score)
    }

    @Test
    fun addTracePoint_autoCompletesWhenEnoughPointsNearOutline() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsABCEngine.createInitialGame(level)
        game = KidsABCEngine.nextStep(game)
        repeat(KidsABCEngine.TRACE_MIN_POINTS) {
            game = KidsABCEngine.addTracePoint(game, 0.5f, 0.5f)
        }
        assertTrue(game.traceCompleted)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = KidsABCGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsABCEngine.validateLevel(level))
    }

    @Test
    fun generator_sameSeed_producesSameQuizOptions() {
        val a = KidsABCGenerator.generate(999L, 5, Difficulty.MEDIUM)
        val b = KidsABCGenerator.generate(999L, 5, Difficulty.MEDIUM)
        assertEquals(a.quizOptions, b.quizOptions)
        assertEquals(a.letterIndex, b.letterIndex)
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsABCEngine.createInitialGame(level)
        game = KidsABCEngine.nextStep(game)
        game = KidsABCEngine.completeTrace(game)
        game = KidsABCEngine.nextStep(game)
        assertTrue(KidsABCEngine.canApplyHint(game))
        val hinted = KidsABCEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.quizCorrectIndex))
    }
}

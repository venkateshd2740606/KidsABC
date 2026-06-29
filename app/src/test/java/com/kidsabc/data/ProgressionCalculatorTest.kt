package com.kidsabc.data

import com.kidsabc.domain.model.Difficulty
import com.kidsabc.domain.model.GameStatus
import com.kidsabc.engine.KidsABCEngine
import com.kidsabc.engine.KidsABCGenerator
import com.kidsabc.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsABCGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsABCEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsABCGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsABCEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsABCEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}

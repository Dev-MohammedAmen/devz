package com.mohamed.devz.profile

import com.mohamed.devz.R
import com.mohamed.devz.feature.profile.presentation.view_profile.util.TierCount
import com.mohamed.devz.feature.profile.presentation.view_profile.util.TierLevel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TierLevelTest {

    @Test
    fun `progress is measured inside the current tier`() {
        val level = TierLevel(points = 450)

        assertEquals(2, level.index)
        assertEquals(0.5f, level.progress, 0.001f)
        assertEquals(150, level.pointsToNext)
        assertEquals(R.string.gamif_tier_expert, level.nextNameRes)
    }

    @Test
    fun `reaching a threshold starts the next tier from zero`() {
        val level = TierLevel(points = 300)

        assertEquals(2, level.index)
        assertEquals(0f, level.progress, 0f)
    }

    @Test
    fun `the last tier is full and has nothing after it`() {
        val level = TierLevel(points = 9_000)

        assertTrue(level.isMax)
        assertEquals(TierCount - 1, level.index)
        assertEquals(1f, level.progress, 0f)
        assertEquals(0, level.pointsToNext)
        assertNull(level.nextNameRes)
    }

    @Test
    fun `negative points stay on the first tier`() {
        val level = TierLevel(points = -5)

        assertEquals(0, level.index)
        assertFalse(level.isMax)
        assertEquals(0f, level.progress, 0f)
        assertEquals(100, level.pointsToNext)
    }
}

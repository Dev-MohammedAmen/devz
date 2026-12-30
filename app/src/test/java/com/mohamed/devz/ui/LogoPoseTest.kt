package com.mohamed.devz.ui

import com.mohamed.devz.ui.components.LogoPose
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LogoPoseTest {

    @Test
    fun `intro starts empty and ends on the resting logo`() {
        val start = LogoPose.intro(0f)
        assertEquals(0f, start.trimEnd, 0f)
        assertEquals(0f, start.cursor, 0f)

        val end = LogoPose.intro(1f)
        assertEquals(LogoPose.Rest.trimStart, end.trimStart, 0.001f)
        assertEquals(LogoPose.Rest.trimEnd, end.trimEnd, 0.001f)
        assertEquals(LogoPose.Rest.morph, end.morph, 0.001f)
        assertEquals(LogoPose.Rest.cursor, end.cursor, 0.001f)
    }

    @Test
    fun `intro shows the whole prompt before it becomes a letter`() {
        val prompt = LogoPose.intro(0.55f)
        assertEquals(1f, prompt.trimEnd, 0.001f)
        assertEquals(0f, prompt.morph, 0.001f)
        assertEquals(1f, prompt.cursor, 0f)
    }

    @Test
    fun `loader has no visible stroke where the loop restarts`() {
        val first = LogoPose.loading(0f)
        val last = LogoPose.loading(1f)
        assertEquals(0f, first.trimEnd - first.trimStart, 0.001f)
        assertEquals(0f, last.trimEnd - last.trimStart, 0.001f)
        assertTrue((0..100).all { LogoPose.loading(it / 100f).run { trimEnd >= trimStart } })
    }

    @Test
    fun `waiting loop picks up from the complete letter`() {
        val pose = LogoPose.loadingAfterIntro(0f)
        assertEquals(0f, pose.trimStart, 0.001f)
        assertEquals(1f, pose.trimEnd, 0.001f)
        assertEquals(1f, pose.morph, 0.001f)
    }
}

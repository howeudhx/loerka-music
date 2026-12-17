package com.music.bitchord

import com.music.bitchord.init.InitPlan
import com.music.bitchord.init.InitReason
import com.music.bitchord.init.InitTaskId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The scenarios the setup screen has to tell apart: a first install, an
 * update, a launch with nothing to do, a run that was killed halfway, and a
 * build whose preparation changed without the version moving.
 */
class InitPlanTest {

    private fun reason(
        installed: Int = 99,
        completed: Int = 99,
        completedFormat: Int = 1,
        format: Int = 1,
        started: Int = 0,
    ) = InitPlan.reason(
        installedCode = installed,
        completedCode = completed,
        completedFormat = completedFormat,
        formatVersion = format,
        startedCode = started,
    )

    @Test
    fun `a fresh install prepares everything`() {
        assertEquals(InitReason.FRESH_INSTALL, reason(completed = 0, completedFormat = 0))
        assertEquals(InitTaskId.entries.toList(), InitPlan.tasksFor(InitReason.FRESH_INSTALL))
    }

    @Test
    fun `an update re-reads the library but leaves settings alone`() {
        val tasks = InitPlan.tasksFor(InitReason.APP_UPDATE)
        assertEquals(InitReason.APP_UPDATE, reason(completed = 98))
        assertTrue(tasks.contains(InitTaskId.LIBRARY))
        assertTrue(tasks.contains(InitTaskId.VERSION))
        assertFalse(tasks.contains(InitTaskId.CONFIG))
    }

    @Test
    fun `an up to date install has nothing to do`() {
        assertEquals(InitReason.NONE, reason())
        assertTrue(InitPlan.tasksFor(InitReason.NONE).isEmpty())
    }

    @Test
    fun `a new preparation format reruns even at the same version`() {
        assertEquals(InitReason.APP_UPDATE, reason(completedFormat = 0, format = 2))
    }

    @Test
    fun `an interrupted run on this version is resumed, not restarted`() {
        assertEquals(InitReason.INCOMPLETE, reason(completed = 98, started = 99))
        assertEquals(InitTaskId.entries.toList(), InitPlan.tasksFor(InitReason.INCOMPLETE))
    }

    @Test
    fun `a stale run marker next to a finished install is nothing to do`() {
        assertEquals(InitReason.NONE, reason(completed = 99, started = 99))
    }

    @Test
    fun `a downgrade prepares again`() {
        assertEquals(InitReason.FRESH_INSTALL, reason(installed = 99, completed = 100))
    }

    @Test
    fun `every task carries enough weight for the bar to move`() {
        val total = InitTaskId.entries.sumOf { it.weight }
        assertTrue(total > 0)
        InitTaskId.entries.forEach { assertTrue(it.weight in 1..8) }
    }

    @Test
    fun `task keys are unique so a saved result cannot land on another task`() {
        val keys = InitTaskId.entries.map { it.key }
        assertEquals(keys.size, keys.toSet().size)
    }
}

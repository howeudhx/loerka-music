package com.music.bitchord

import com.music.bitchord.ui.perf.DetailLevel
import com.music.bitchord.ui.perf.savingLevel
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The saving mode has two owners — the listener's switch and the heat or
 * low-battery episode — and both have to land the app on the same level.
 */
class ThermalSavingModeTest {

    @Test
    fun `with no saving mode the watch's own level stands`() {
        assertEquals(DetailLevel.Full, savingLevel(false, false, DetailLevel.Full))
        assertEquals(DetailLevel.Reduced, savingLevel(false, false, DetailLevel.Reduced))
        assertEquals(DetailLevel.Minimal, savingLevel(false, false, DetailLevel.Minimal))
    }

    @Test
    fun `the heat episode alone takes the app to the switch's level`() {
        assertEquals(DetailLevel.Minimal, savingLevel(lowPerformance = false, thermalMode = true, requested = DetailLevel.Full))
        assertEquals(DetailLevel.Minimal, savingLevel(lowPerformance = false, thermalMode = true, requested = DetailLevel.Reduced))
    }

    @Test
    fun `the listener's switch takes it there on its own`() {
        assertEquals(DetailLevel.Minimal, savingLevel(lowPerformance = true, thermalMode = false, requested = DetailLevel.Full))
    }

    @Test
    fun `both owners together are still the one level`() {
        assertEquals(DetailLevel.Minimal, savingLevel(lowPerformance = true, thermalMode = true, requested = DetailLevel.Full))
    }
}

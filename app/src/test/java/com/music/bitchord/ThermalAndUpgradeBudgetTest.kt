package com.music.bitchord

import com.music.bitchord.data.NerdStats
import com.music.bitchord.playback.smart.ANALYSIS_PAUSE_THERMAL_STATUS
import com.music.bitchord.playback.smart.thermalAllowsAnalysis
import com.music.bitchord.ui.perf.LOW_POWER_REFRESH_RATE_CAP
import com.music.bitchord.ui.perf.RefreshRequest
import com.music.bitchord.ui.perf.refreshRequestFor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * The two halves of "the phone stays smooth and the badge never hangs": what
 * the window asks the panel for, and what the background analysis does instead
 * of asking the panel for less.
 *
 * These are budgets, so they are pinned here rather than described in a
 * comment: a change that hands the refresh rate back to the platform, or that
 * lets a stalled upgrade keep its badge forever, fails this file.
 */
class ThermalAndUpgradeBudgetTest {

    private val panelRates = listOf(60, 90, 120)

    @Test
    fun `nothing turned on asks for the panel's fastest mode`() {
        val request = refreshRequestFor(
            highPerformance = false,
            preferredRate = 90,
            lowPerformance = false,
            batterySaver = false,
            supportedRates = panelRates,
        )
        // A request of 0 is not "the fastest": it is the platform's own power
        // policy, whose first answer on a warm phone is 60Hz on a 120Hz panel.
        assertEquals(120, request.hertz)
        assertFalse(request.powerSavingsBalanced)
    }

    @Test
    fun `battery saver leaves the request to the platform`() {
        val request = refreshRequestFor(
            highPerformance = true,
            preferredRate = 120,
            lowPerformance = false,
            batterySaver = true,
            supportedRates = panelRates,
        )
        assertEquals(RefreshRequest.Default, request)
    }

    @Test
    fun `low performance asks for no more than the cap`() {
        val request = refreshRequestFor(
            highPerformance = false,
            preferredRate = 120,
            lowPerformance = true,
            batterySaver = false,
            supportedRates = panelRates,
        )
        assertEquals(LOW_POWER_REFRESH_RATE_CAP, request.hertz)
        assertFalse(request.powerSavingsBalanced)
    }

    @Test
    fun `analysis runs cold and steps off at moderate`() {
        assertTrue(thermalAllowsAnalysis(0))
        assertTrue(thermalAllowsAnalysis(1))
        assertFalse(thermalAllowsAnalysis(ANALYSIS_PAUSE_THERMAL_STATUS))
        // Everything hotter than the line is also off it: SEVERE, CRITICAL,
        // EMERGENCY, SHUTDOWN.
        for (status in (ANALYSIS_PAUSE_THERMAL_STATUS + 1)..6) {
            assertFalse("thermal status $status", thermalAllowsAnalysis(status))
        }
    }

    @Test
    fun `a badge whose lookup never reports still comes down`() {
        val track = "budget-test-never-reports"
        NerdStats.onLosslessRaceStart(track)
        assertTrue("badge should be up while the lookup runs", track in NerdStats.racingLossless.value)

        val dropped = NerdStats.sweepExpiredRaces(Long.MAX_VALUE)

        assertTrue("the expired badge is the one reported", track in dropped)
        assertFalse("badge must not outlive its budget", track in NerdStats.racingLossless.value)
    }

    @Test
    fun `a badge that reports back does not wait for the budget`() {
        val track = "budget-test-reports"
        NerdStats.onLosslessRaceStart(track)
        NerdStats.onLosslessRaceEnd(track)

        assertFalse(track in NerdStats.racingLossless.value)
        // And it is not still sitting in the deadline map to be swept later.
        assertFalse(track in NerdStats.sweepExpiredRaces(Long.MAX_VALUE))
    }
}

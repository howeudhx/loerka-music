package com.music.bitchord

import com.music.bitchord.data.CertificateStore
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * The lapse is a calendar fact and nothing more: how long ago the certificate
 * ended, in whole days, is what the certificate page shows. It no longer drives
 * a slowdown or a second lock — access closes on the day it lapses — so only
 * the arithmetic is pinned here.
 */
class CertificateSlowdownTest {

    private val day = CertificateStore.DAY_MS

    @Test
    fun aValidCertificateHasNoLapseToCount() {
        assertEquals(0L, CertificateStore.daysBetween(null, 5 * day))
    }

    @Test
    fun theLapseIsCountedInWholeDays() {
        val since = 1_000L
        assertEquals(0L, CertificateStore.daysBetween(since, since))
        assertEquals(0L, CertificateStore.daysBetween(since, since + day - 1))
        assertEquals(1L, CertificateStore.daysBetween(since, since + day))
        assertEquals(3L, CertificateStore.daysBetween(since, since + 3 * day))
    }

    @Test
    fun aClockThatWentBackwardsDoesNotAgeTheLapse() {
        assertEquals(0L, CertificateStore.daysBetween(10 * day, 0L))
    }
}

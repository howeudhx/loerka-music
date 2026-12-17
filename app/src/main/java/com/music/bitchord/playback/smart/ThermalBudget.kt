package com.music.bitchord.playback.smart

/**
 * The thermal status at which background analysis steps aside.
 *
 * `PowerManager.THERMAL_STATUS_MODERATE`, spelled as a number so the rule can
 * be read and tested without an Android runtime. MODERATE rather than SEVERE:
 * at SEVERE the frames have already been lost, so pausing there gives back
 * nothing that was still being taken. The first reading that says the phone is
 * warm is the one that matters, because what analysis costs is a full decode
 * and two ONNX runs at two threads — four in performance mode — on top of
 * whatever is drawing the screen.
 */
const val ANALYSIS_PAUSE_THERMAL_STATUS = 2

/**
 * Whether a pass may start at [thermalStatus].
 *
 * Only the *start* of a pass is gated, plus a re-read between its stages: work
 * already queued finishes, so a track that was being measured is still measured
 * once, and the next pass waits for the phone to cool instead of for a restart.
 * The track mixes plainly until then, exactly as it does before it has ever
 * been measured.
 */
fun thermalAllowsAnalysis(thermalStatus: Int): Boolean =
    thermalStatus < ANALYSIS_PAUSE_THERMAL_STATUS

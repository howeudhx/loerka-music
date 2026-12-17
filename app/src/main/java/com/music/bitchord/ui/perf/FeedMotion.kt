package com.music.bitchord.ui.perf

import android.os.Handler
import android.os.Looper
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection
import androidx.compose.ui.input.nestedscroll.NestedScrollSource

/**
 * How long after the last scroll delta the feed counts as still.
 *
 * Long enough to cover the gap between two fling frames, short enough that the
 * top blur and the playing bars are back before the list has visibly stopped.
 */
private const val FEED_SETTLE_MS = 140L

/**
 * Whether a page is scrolling right now, for the whole app.
 *
 * [LocalFeedMoving] existed and nothing outside the shelf fed it, so
 * [effectiveDetailLevel] answered `Full` for every list: the app's idea of "the
 * feed is moving" was one carousel's own drag, and a list being flung paid full
 * detail on every frame of the gesture. Everything that redraws itself — the
 * playing bars above all, which invalidate the whole page and therefore every
 * glass surface over it — kept running at the exact moment the frame budget had
 * none to spare.
 *
 * One clock for the process, like [com.music.bitchord.ui.player.AutoMixRevealClock]:
 * the answer is the same for every reader, and the page host that attaches the
 * connection is not the composable that reads it.
 */
object FeedClock {
    private val moving = mutableStateOf(false)
    private val handler = Handler(Looper.getMainLooper())
    private val settle = Runnable { moving.value = false }

    /** Follow this in composition: it changes once per gesture, not once per frame. */
    val state: State<Boolean> get() = moving

    val isMoving: Boolean get() = moving.value

    private fun sawScroll(delta: Offset) {
        if (delta.x == 0f && delta.y == 0f) return
        if (!moving.value) moving.value = true
        handler.removeCallbacks(settle)
        handler.postDelayed(settle, FEED_SETTLE_MS)
    }

    /**
     * Watches without consuming: both pre-scroll and post-scroll report, so a
     * list that consumes everything still says it moved.
     */
    val connection: NestedScrollConnection by lazy {
        object : NestedScrollConnection {
            override fun onPreScroll(available: Offset, source: NestedScrollSource): Offset {
                sawScroll(available)
                return Offset.Zero
            }

            override fun onPostScroll(consumed: Offset, available: Offset, source: NestedScrollSource): Offset {
                sawScroll(consumed)
                return Offset.Zero
            }
        }
    }
}

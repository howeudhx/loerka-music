package com.music.bitchord.ui.components

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.grid.LazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.music.bitchord.ui.perf.DetailLevel
import com.music.bitchord.ui.perf.LocalDetailLevel
import com.music.bitchord.ui.player.PlayerSettings
import kotlin.math.abs
import kotlin.math.exp

// A vertical smear, along the axis the list moves, not a frosted-glass blur:
// the radius grows with how fast the list is travelling, so a slow drag stays
// sharp and only a real fling picks up the slight trailing smear that reads
// as smoother motion. The ceiling is deliberately low — 3 dp at 100 %, 60 %
// by default — because anything more turns text into a blur instead of
// smoothing it.
private const val BLUR_START_PX_PER_S = 700f
private const val BLUR_FULL_PX_PER_S = 4200f
private const val BLUR_SMOOTHING_SECONDS = 0.07f
private const val BLUR_STEP_COUNT = 6
private val BLUR_MAX_DP = 3.dp

/** Motion blur on a browse list while it scrolls; strength lives in Performance settings. */
@Composable
fun Modifier.scrollMotionBlur(state: LazyListState): Modifier = scrollMotionBlurBy(
    scrollOffset = { state.firstVisibleItemIndex.toLong() * 100_000L + state.firstVisibleItemScrollOffset },
    isScrolling = { state.isScrollInProgress },
)

/** Motion blur on a grid while it scrolls; strength lives in Performance settings. */
@Composable
fun Modifier.scrollMotionBlur(state: LazyGridState): Modifier = scrollMotionBlurBy(
    scrollOffset = { state.firstVisibleItemIndex.toLong() * 100_000L + state.firstVisibleItemScrollOffset },
    isScrolling = { state.isScrollInProgress },
)

@Composable
private fun Modifier.scrollMotionBlurBy(
    scrollOffset: () -> Long,
    isScrolling: () -> Boolean,
): Modifier {
    val enabled by PlayerSettings.scrollMotionBlur.collectAsStateWithLifecycle()
    val strength by PlayerSettings.scrollMotionBlurStrength.collectAsStateWithLifecycle()
    val reduceAnimation by PlayerSettings.reduceAnimation.collectAsStateWithLifecycle()
    val reduceDynamicBlur by PlayerSettings.reduceDynamicBlur.collectAsStateWithLifecycle()
    val detail = LocalDetailLevel.current
    val allowed = enabled && detail == DetailLevel.Full && !reduceAnimation && !reduceDynamicBlur
    val density = LocalDensity.current
    val maxRadiusPx = with(density) {
        (BLUR_MAX_DP * (strength.coerceIn(10, 100) / 100f)).toPx()
    }
    val effects = remember(maxRadiusPx) {
        List(BLUR_STEP_COUNT) { index ->
            val radius = maxRadiusPx * (index + 1) / BLUR_STEP_COUNT
            // Blur only down the scroll axis: a horizontal radius would smear
            // letters sideways and read as a frosted pane, not as motion.
            BlurEffect(0f, radius, TileMode.Decal)
        }
    }
    val speed = remember { mutableFloatStateOf(0f) }
    val latestOffset = rememberUpdatedState(scrollOffset)
    val latestScrolling = rememberUpdatedState(isScrolling)
    LaunchedEffect(allowed) {
        if (!allowed) {
            speed.floatValue = 0f
            return@LaunchedEffect
        }
        var lastOffset = latestOffset.value()
        var lastNanos = 0L
        var smoothed = 0f
        snapshotFlow { latestOffset.value() to latestScrolling.value() }.collect { (offset, scrolling) ->
            val now = System.nanoTime()
            if (!scrolling) {
                smoothed = 0f
                speed.floatValue = 0f
                lastNanos = 0L
                lastOffset = offset
            } else {
                if (lastNanos != 0L) {
                    val dt = ((now - lastNanos) / 1_000_000_000f).coerceIn(0.001f, 0.2f)
                    val instant = abs(offset - lastOffset) / dt
                    val blend = 1f - exp(-dt / BLUR_SMOOTHING_SECONDS)
                    smoothed += (instant - smoothed) * blend
                    speed.floatValue = smoothed
                }
                lastOffset = offset
                lastNanos = now
            }
        }
    }
    return graphicsLayer {
        if (!allowed) {
            renderEffect = null
            return@graphicsLayer
        }
        val fraction = ((speed.floatValue - BLUR_START_PX_PER_S) /
            (BLUR_FULL_PX_PER_S - BLUR_START_PX_PER_S)).coerceIn(0f, 1f)
        val eased = fraction * fraction * (3f - 2f * fraction)
        renderEffect = if (eased <= 0.01f) {
            null
        } else {
            effects[(eased * BLUR_STEP_COUNT).toInt().coerceIn(0, BLUR_STEP_COUNT - 1)]
        }
    }
}

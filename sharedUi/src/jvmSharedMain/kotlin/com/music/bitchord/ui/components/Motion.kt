package com.music.bitchord.ui.components

import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.SpringSpec
import androidx.compose.animation.core.spring
import kotlin.math.PI

/**
 * The app's motion ladder, named.
 *
 * These are the durations and curves that were already in use; the point of
 * collecting them is that the numbers are now visible next to each other, so a
 * new animation picks its rung instead of typing 220 for the twelfth time. The
 * rungs are what the screens settled on:
 *
 * - [PRESS_MS] — a finger down, and the return from it. The shortest thing here.
 * - [EXIT_MS] — something leaving. Exits run on [EXIT], an accelerating curve:
 *   a surface that decelerates on its way out reads as reluctant.
 * - [QUICK_MS] — a small state change inside one surface (a chip, a hint).
 * - [STANDARD_MS] — content and chrome: the fade between pages, a row opening.
 * - [LARGE_MS] — a whole sheet or pane folding away.
 * - [SETTLE_MS] — the lyric panel's handover, which is choreographed, not a
 *   transition: it is the one duration allowed to be this long.
 *
 * Two rules go with them. Nothing started by a tap may still be moving after
 * [SETTLE_MS] (a gesture may run to about 0.6 s). And a child that arrives with
 * its container arrives *after* it, by 40–60 ms, never by more.
 */
object Motion {
    const val PRESS_MS = 120
    const val EXIT_MS = 140
    const val QUICK_MS = 180
    const val STANDARD_MS = 220
    const val LARGE_MS = 300
    const val SETTLE_MS = 400

    /**
     * The pace the player itself moves at: the sleeve opening, the deck coming
     * up, the words handing over.
     *
     * A duration alone could not do this. A tween is a timeline, so two layers
     * given the same duration still pull apart whenever one of them is
     * interrupted — the second one restarts from zero while the first keeps
     * going, and the seam shows. A spring is a state: a new target is applied
     * to where the layer actually is and how fast it is already moving, so
     * every layer told the same thing at the same moment stays together through
     * a reversal as well as through a plain run.
     *
     * Read as a spring, 507 ms is a *perceptual* duration, not a settle time:
     * the number that stays fixed while the rest of the spring changes. At
     * [PLAYER_DAMPING] the travel is 99.7% done when the 507 ms mark lands and
     * the remaining motion is under a pixel of drift — the way iOS reads. The
     * matching stiffness is (2π / 0.507)² ≈ 154; [springAt] derives it, so a
     * different perceptual duration cannot drift out of step with the number
     * written next to it.
     */
    const val PLAYER_MS = 507

    /**
     * Damping for movement that travels: 0.63% overshoot, which is enough to
     * read as arriving under its own weight and not enough to see as a bounce.
     */
    const val PLAYER_DAMPING = 0.88f

    /** The player's travel, opening and closing. */
    val PLAYER: SpringSpec<Float> = springAt(PLAYER_DAMPING, PLAYER_MS)

    /**
     * The same pace without overshoot, for anything that would show it: an
     * opacity past 1, a height past its slot. Same start, same finish.
     */
    val PLAYER_SETTLED: SpringSpec<Float> = springAt(1f, PLAYER_MS)

    /**
     * A spring whose stiffness is the perceptual duration asked for.
     *
     * ω₀ = 2π / duration, and stiffness is ω₀²; damping ratio is what is left
     * of the bounce. Both halves of a spring in one place, so a layer that
     * wants to arrive with the player writes the player's number and not a
     * bespoke stiffness.
     */
    fun springAt(dampingRatio: Float, perceptualMs: Int = PLAYER_MS): SpringSpec<Float> =
        spring(dampingRatio = dampingRatio, stiffness = stiffnessFor(perceptualMs))

    /**
     * The stiffness that makes [perceptualMs] the perceptual duration. Read by
     * the one transition that cannot take a `SpringSpec<Float>` — a slide works
     * in pixels — so it can still arrive with everything else.
     */
    fun stiffnessFor(perceptualMs: Int = PLAYER_MS): Float {
        val omega = (2.0 * PI / (perceptualMs / 1000.0)).toFloat()
        return omega * omega
    }

    /** Chrome: lights and recedes with the player, at its own size's pace. */
    val CHROME: SpringSpec<Float> = springAt(1f, STANDARD_MS)

    /** Block content that fades in place, at the large rung's pace. */
    val CONTENT: SpringSpec<Float> = springAt(1f, LARGE_MS)

    /** Arrives and settles: the curve every enter-side animation in the app uses. */
    val ENTER: Easing = FastOutSlowInEasing

    /** Leaves: starts slowly and keeps accelerating, so the tail is the quick part. */
    val EXIT: Easing = FastOutLinearInEasing
}

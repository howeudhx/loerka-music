package com.music.bitchord.ui.perf

/**
 * When the app steps aside for a hot phone or a low battery, and where it puts
 * the panel while it does.
 *
 * Two lines, not one. From [HOT_CELSIUS] the notice appears and explains the
 * trade, and the reader keeps both ways out of it. From [CRITICAL_CELSIUS] the
 * trade is no longer theirs to make: the mode is applied and the notice shows
 * only the way through it, because a phone held at that temperature stutters
 * whatever the app does next.
 *
 * Pure functions and constants, so the numbers can be checked without a
 * device: see `ThermalGuardPolicyTest`.
 */
object ThermalPolicy {

    /** Battery temperature at which the notice appears, in °C. */
    const val HOT_CELSIUS = 42f

    /**
     * Battery temperature at which the notice stops offering a choice, in °C.
     *
     * Above this the phone is not merely warm: it is past what the platform
     * itself calls severe on most devices, so the mode holds and the reader can
     * only acknowledge it.
     */
    const val CRITICAL_CELSIUS = 45f

    /** The temperature at which the mode lets go again. */
    const val COOL_CELSIUS = 40f

    /** `PowerManager.THERMAL_STATUS_SEVERE`, written as a number to stay pure. */
    const val HOT_THERMAL_STATUS = 3

    /** `PowerManager.THERMAL_STATUS_LIGHT`, the status the mode lets go below. */
    const val COOL_THERMAL_STATUS = 2

    /** What a 120Hz-and-up panel is locked to while the heat mode is on. */
    const val HIGH_REFRESH_LOCK_HZ = 85

    /** What everything else is locked to. */
    const val BASE_REFRESH_LOCK_HZ = 60

    /** The battery percentage that raises the low-battery notice. */
    const val LOW_BATTERY_PERCENT = 15

    /** A reading the platform has not given yet. */
    const val UNKNOWN_CELSIUS = -1f

    fun isHot(celsius: Float, thermalStatus: Int): Boolean =
        celsius >= HOT_CELSIUS || thermalStatus >= HOT_THERMAL_STATUS

    /**
     * Whether the phone is hot enough that the mode is applied without a
     * choice: at [CRITICAL_CELSIUS] the notice explains, it does not ask.
     */
    fun isCritical(celsius: Float): Boolean = celsius >= CRITICAL_CELSIUS

    fun hasCooled(celsius: Float, thermalStatus: Int): Boolean =
        celsius <= COOL_CELSIUS && thermalStatus < COOL_THERMAL_STATUS

    fun isLowBattery(percent: Int): Boolean =
        percent in 0..LOW_BATTERY_PERCENT

    /**
     * The rate the panel is held at while the mode is on.
     *
     * A 120Hz-or-faster panel keeps most of its smoothness at
     * [HIGH_REFRESH_LOCK_HZ]; anything else is held at
     * [BASE_REFRESH_LOCK_HZ], which is what a 60Hz panel can do anyway.
     */
    fun lockedRate(panelMax: Int, lowBattery: Boolean): Int = when {
        lowBattery -> BASE_REFRESH_LOCK_HZ
        panelMax >= 120 -> HIGH_REFRESH_LOCK_HZ
        panelMax > 0 -> minOf(panelMax, BASE_REFRESH_LOCK_HZ)
        else -> BASE_REFRESH_LOCK_HZ
    }

    /** Whether the mode has done its job and may switch itself off. */
    fun mayRestore(celsius: Float, thermalStatus: Int, batteryPercent: Int): Boolean =
        hasCooled(celsius, thermalStatus) && !isLowBattery(batteryPercent)

    /**
     * Whether the mode switches itself on at this reading.
     *
     * The thresholds are the app's own behaviour now, not a question it asks: a
     * phone at [HOT_CELSIUS], or one the platform reports as SEVERE, or one at
     * [LOW_BATTERY_PERCENT] or less, gets the mode without a tap. [mayRestore]
     * is the other half of the same rule and is read first, so a phone that
     * never actually reached the line is not put into a mode it would have to
     * leave on the next reading.
     */
    fun engagesAutomatically(celsius: Float, thermalStatus: Int, batteryPercent: Int): Boolean =
        (isHot(celsius, thermalStatus) || isLowBattery(batteryPercent)) &&
            !mayRestore(celsius, thermalStatus, batteryPercent)
}

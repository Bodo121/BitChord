/*
 * BitChord transition contract shared by the Automix planner and renderer.
 * This combines the current MixPlanner-facing metadata with the advanced
 * transition timing fields used by the fork's WSOLA planner.
 */
package com.music.bitchord.playback.smart

import kotlin.math.roundToLong

/** The broad family a mix falls in, for the stats line and the renderer. */
enum class TransitionStyle {
    EQUAL_POWER,
    GAPLESS,
    DJ_BLEND,
    DJ_FILTER,
}

/** Stable per-pair gesture used inside an unmatched-tempo DJ_FILTER. */
enum class FilterTransitionVariant {
    SWEEP,
    BASS_HANDOFF,
    ECHO_RIDE,
}

/**
 * One planned transition, expressed in outgoing-track timeline seconds.
 * Fields are defaulted so both the upstream MixPlanner and the fork's
 * advanced planner can safely construct the same contract.
 */
data class TransitionPlan(
    val shouldStart: Boolean = false,
    val markerVisible: Boolean = false,
    val blocked: Boolean = false,
    val reason: String = "",
    val transitionStart: Double = 0.0,
    val transitionEnd: Double = 0.0,
    val fadeSeconds: Double = 0.0,
    val transitionStyle: TransitionStyle = TransitionStyle.EQUAL_POWER,
    val incomingCueTime: Double = 0.0,
    val incomingHandoffTime: Double = 0.0,
    val incomingPlaybackRate: Double = 1.0,
    val outgoingPlaybackRate: Double = 1.0,
    val handoffStartSeconds: Double = 0.0,
    val handoffDuration: Double = 0.0,
    val pickupSeconds: Double = 0.0,
    val transitionBeats: Int = 0,
    val bassSwap: Boolean = false,
    val handoffFraction: Double = HANDOFF_FRACTION,
    val bedPosition: Double = BED_POSITION,
    val bassSwapFraction: Double = 0.7,
    val filterSweep: Double = 0.0,
    val filterVariant: FilterTransitionVariant = FilterTransitionVariant.SWEEP,
    val vocalOverlap: Double = 0.0,
    val outgoingBpm: Double = 0.0,
    val incomingBpm: Double = 0.0,
    val beatSeconds: Double = 0.0,
    val phaseLock: Boolean = false,
    val echoSeconds: Double = 0.0,
    val policyReasons: List<String> = emptyList(),
    // Upstream MixPlanner presentation metadata.
    val mixStyle: String = "",
    val mixStyleName: String = "",
    val inStartFraction: Double = 0.0,
) {
    val fadeMs: Long get() = (fadeSeconds * 1000).roundToLong()
}

/** Number of audible repeats retained after an echo send closes. */
const val ECHO_REPEATS = 5

/** Longest echo delay; slower beats are halved until they fit. */
const val MAX_ECHO_SECONDS = 1.0

fun echoTailSeconds(echoSeconds: Double): Double = echoSeconds * ECHO_REPEATS

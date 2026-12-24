package one.haphazard.hudbridge.nav

import one.haphazard.hudbridge.hud.HudDirection

/** One snapshot of navigation state, whatever app it came from. */
data class NavUpdate(
    val source: String,                 // "maps" or "waze"
    val direction: HudDirection,
    val distanceToTurnM: Int,
    val roadName: String? = null,
    val remainingSeconds: Int? = null,
    val remainingMeters: Int? = null,
)

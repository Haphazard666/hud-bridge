package one.haphazard.hudbridge.hud

/** Icon codes the HUD understands (from the stock app's HudDirectionInstruction). */
enum class HudDirection(val code: Int) {
    UNKNOWN(13),
    LEFT(2), RIGHT(3),
    SLIGHT_LEFT(4), SLIGHT_RIGHT(5),
    SHARP_LEFT(6), SHARP_RIGHT(7),
    UTURN_LEFT(8), UTURN_RIGHT(19),
    STRAIGHT(9),
    ROUNDABOUT_ENTER(11),      // right-hand traffic (Israel)
    ROUNDABOUT_EXIT(12),
    ROUNDABOUT_LEFT(21), ROUNDABOUT_RIGHT(22),
    ROUNDABOUT_CONTINUE(23), ROUNDABOUT_UTURN(24),
    PARKING(13), TOLL(14), FINISH(15), TUNNEL(16),
}

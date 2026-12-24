package one.haphazard.hudbridge.nav

import android.app.Notification
import android.content.Context
import android.service.notification.StatusBarNotification

/**
 * Waze navigation notification, as captured on a real drive (Hebrew UI):
 *
 *   channel   "Waze Navigation Instructions", ongoing, category=navigation
 *   title     distance to the next turn: "3.4 ק״מ", "990 מ'"
 *   text      next road or instruction: "הרחוב הראשי", "המשך ישר"
 *   largeIcon 64x64 bitmap of the turn arrow (the only place the direction lives)
 *
 * Updates about once a second inside the last kilometre. No ETA in the notification.
 * The "Waze is running" notification (channel CLOSE_WAZE_CHANNEL) is ignored.
 */
class WazeParser : NavParser {
    override val packageName = "com.waze"
    override val source = "waze"

    override fun parse(context: Context, sbn: StatusBarNotification): NavUpdate? {
        val n = sbn.notification
        if (n.channelId != NAV_CHANNEL) return null
        val title = n.extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()
        val text = n.extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()
        val dist = Distance.parseMeters(title) ?: return null
        val arrow = IconCapture.classify(context, source, n.getLargeIcon(), "$title | $text")
        return NavUpdate(
            source = source,
            direction = arrow ?: Keywords.guess(text.orEmpty()),
            distanceToTurnM = dist,
            roadName = text,
        )
    }

    companion object { const val NAV_CHANNEL = "Waze Navigation Instructions" }
}

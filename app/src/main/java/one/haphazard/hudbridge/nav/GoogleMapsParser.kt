package one.haphazard.hudbridge.nav

import android.app.Notification
import android.content.Context
import android.service.notification.StatusBarNotification
import one.haphazard.hudbridge.hud.HudDirection
import java.util.Calendar

/**
 * Google Maps ongoing navigation notification, as seen on the Pixel 10 Pro XL
 * (Android 16, English UI, 2026-11-10):
 *
 *   title     "210 m · Turn left onto Example St"   (distance, separator dot, instruction)
 *   text      null
 *   subText   "Arrive 14:14"
 *   largeIcon the turn arrow
 *
 * Maps gives an arrival time but no remaining distance.
 */
class GoogleMapsParser : NavParser {
    override val packageName = "com.google.android.apps.maps"
    override val source = "maps"

    override fun parse(context: Context, sbn: StatusBarNotification): NavUpdate? {
        if (!sbn.isOngoing) return null
        val ex = sbn.notification.extras
        val title = ex.getCharSequence(Notification.EXTRA_TITLE)?.toString() ?: return null
        val text = ex.getCharSequence(Notification.EXTRA_TEXT)?.toString()
        val sub = ex.getCharSequence(Notification.EXTRA_SUB_TEXT)?.toString()
        val parsed = MapsText.parseTitle(title, text) ?: return null
        val arrow = IconCapture.classify(context, source, sbn.notification.getLargeIcon(), title)
        return NavUpdate(
            source = source,
            direction = arrow ?: Keywords.guess(parsed.instruction),
            distanceToTurnM = parsed.distanceM,
            roadName = parsed.road,
            remainingMeters = Distance.parseMeters(sub),
            remainingSeconds = Eta.parseSeconds(sub) ?: Eta.secondsUntilArrival(sub),
        )
    }
}

/** Pure text handling for the Maps notification, kept free of Android classes so it can be unit tested. */
object MapsText {
    data class Title(val distanceM: Int, val instruction: String, val road: String?)

    private val roadRe = Regex("""\b(?:onto|on|toward|towards|to)\s+(.+)$""", RegexOption.IGNORE_CASE)

    fun parseTitle(title: String, text: String?): Title? {
        // "210 m · Turn left onto Example St". Older layouts put the instruction in the text field.
        val parts = title.replace(' ', ' ').split('·', '•', limit = 2).map { it.trim() }
        val dist = Distance.parseMeters(parts[0]) ?: return null
        val instruction = (parts.getOrNull(1) ?: text.orEmpty()).trim()
        val road = roadRe.find(instruction)?.groupValues?.get(1)?.trim()?.ifEmpty { null }
        return Title(dist, instruction, road)
    }
}

object Eta {
    private val hr = Regex("""(\d+)\s*(hr|h\b|שע)""", RegexOption.IGNORE_CASE)
    private val min = Regex("""(\d+)\s*(min|דק)""", RegexOption.IGNORE_CASE)
    private val clock = Regex("""(\d{1,2}):(\d{2})\s*(AM|PM)?""", RegexOption.IGNORE_CASE)

    /** "12 min", "1 hr 5 min", "25 דק'" -> seconds. Null when there is no duration in the text. */
    fun parseSeconds(text: CharSequence?): Int? {
        text ?: return null
        val h = hr.find(text)?.groupValues?.get(1)?.toIntOrNull() ?: 0
        val m = min.find(text)?.groupValues?.get(1)?.toIntOrNull() ?: 0
        return if (h == 0 && m == 0) null else h * 3600 + m * 60
    }

    /** "Arrive 14:14" or "Arrive 2:14 PM" -> seconds from [now] until that clock time. */
    fun secondsUntilArrival(text: CharSequence?, now: Calendar = Calendar.getInstance()): Int? {
        val m = clock.find(text ?: return null) ?: return null
        var hour = m.groupValues[1].toInt()
        val minute = m.groupValues[2].toInt()
        when (m.groupValues[3].uppercase()) {
            "PM" -> if (hour < 12) hour += 12
            "AM" -> if (hour == 12) hour = 0
        }
        if (hour > 23 || minute > 59) return null
        val nowSec = now.get(Calendar.HOUR_OF_DAY) * 3600 + now.get(Calendar.MINUTE) * 60 + now.get(Calendar.SECOND)
        var diff = hour * 3600 + minute * 60 - nowSec
        if (diff < -60) diff += 24 * 3600 // arrival after midnight
        return diff.coerceAtLeast(0)
    }
}

/** Text fallback for the arrow, English and Hebrew. Order matters: specific phrases first. */
object Keywords {
    private val table = listOf(
        listOf("u-turn", "פניית פרסה") to HudDirection.UTURN_LEFT,
        listOf("roundabout", "כיכר", "מעגל תנועה") to HudDirection.ROUNDABOUT_ENTER,
        listOf("slight left", "keep left", "exit left", "להיצמד לשמאל", "שמאלה קלות") to HudDirection.SLIGHT_LEFT,
        listOf("slight right", "keep right", "exit right", "להיצמד לימין", "ימינה קלות") to HudDirection.SLIGHT_RIGHT,
        listOf("sharp left") to HudDirection.SHARP_LEFT,
        listOf("sharp right") to HudDirection.SHARP_RIGHT,
        listOf("left", "שמאלה") to HudDirection.LEFT,
        listOf("right", "ימינה") to HudDirection.RIGHT,
        listOf("arrive", "destination", "הגעת", "יעד") to HudDirection.FINISH,
        listOf("המשך ישר", "להמשיך", "continue", "straight", "head ") to HudDirection.STRAIGHT,
    )
    fun guess(text: String): HudDirection {
        val t = text.lowercase()
        return table.firstOrNull { (keys, _) -> keys.any { it in t } }?.second ?: HudDirection.STRAIGHT
    }
}

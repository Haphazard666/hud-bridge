package one.haphazard.hudbridge.nav

import android.content.Context
import android.service.notification.StatusBarNotification

interface NavParser {
    val packageName: String
    val source: String
    /** Return null when this notification is not a turn instruction. */
    fun parse(context: Context, sbn: StatusBarNotification): NavUpdate?
}

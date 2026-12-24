package one.haphazard.hudbridge.nav

import android.app.Notification
import android.content.ComponentName
import android.content.Context
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

/**
 * Reads navigation notifications and publishes them to [NavBus].
 *
 * Lessons from the stock app's bug, built in here:
 *  1. "Is the listener connected?" is answered by asking the live instance ([isConnected]),
 *     never by remembering an event that may have fired before anyone was listening.
 *  2. On connect we read the notifications that already exist, so a navigation
 *     that started earlier is picked up at once.
 */
class NavListenerService : NotificationListenerService() {

    private val parsers: Map<String, NavParser> =
        listOf(GoogleMapsParser(), WazeParser()).associateBy { it.packageName }

    override fun onListenerConnected() {
        instance = this
        Log.i(TAG, "listener connected")
        rescan()
    }

    override fun onListenerDisconnected() {
        instance = null
        Log.w(TAG, "listener disconnected, asking for rebind")
        requestRebind(ComponentName(this, NavListenerService::class.java))
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) = handle(sbn)

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        val cur = NavBus.current.value ?: return
        val parser = parsers[sbn.packageName] ?: return
        // Both apps keep one ongoing notification for the whole trip.
        // When the one we are showing goes away, navigation is over.
        if (cur.source != parser.source) return
        if (parser is WazeParser && sbn.notification.channelId != WazeParser.NAV_CHANNEL) return
        NavBus.current.value = null
    }

    /** Re-read what is on screen now. Safe to call any time. */
    fun rescan() {
        runCatching { activeNotifications }.getOrNull()?.forEach { handle(it) }
    }

    private fun handle(sbn: StatusBarNotification) {
        val parser = parsers[sbn.packageName] ?: return
        if (DEBUG_DUMP) dump(sbn)
        val update = runCatching { parser.parse(this, sbn) }
            .onFailure { Log.w(TAG, "parse failed for ${sbn.packageName}", it) }
            .getOrNull() ?: return
        NavBus.current.value = update
    }

    private fun dump(sbn: StatusBarNotification) {
        val ex = sbn.notification.extras
        Log.d(
            TAG,
            "pkg=${sbn.packageName} ch=${sbn.notification.channelId} ongoing=${sbn.isOngoing} " +
                "title=${ex.getCharSequence(Notification.EXTRA_TITLE)} " +
                "text=${ex.getCharSequence(Notification.EXTRA_TEXT)} " +
                "sub=${ex.getCharSequence(Notification.EXTRA_SUB_TEXT)} " +
                "big=${ex.getCharSequence(Notification.EXTRA_BIG_TEXT)}",
        )
    }

    companion object {
        private const val TAG = "HudNav"
        /** Logs every Maps/Waze notification to logcat. Turn off once the parsers are settled. */
        const val DEBUG_DUMP = true

        @Volatile private var instance: NavListenerService? = null

        val isConnected: Boolean get() = instance != null

        /** Call when the HUD connects: rescan if alive, otherwise ask Android to bind us again. */
        fun kick(context: Context) {
            val live = instance
            if (live != null) live.rescan()
            else requestRebind(ComponentName(context, NavListenerService::class.java))
        }
    }
}

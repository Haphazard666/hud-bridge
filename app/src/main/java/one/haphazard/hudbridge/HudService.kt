package one.haphazard.hudbridge

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.IBinder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import one.haphazard.hudbridge.hud.HudBleClient
import one.haphazard.hudbridge.hud.HudDirection
import one.haphazard.hudbridge.hud.HudProtocol
import one.haphazard.hudbridge.nav.NavBus
import one.haphazard.hudbridge.nav.NavListenerService
import one.haphazard.hudbridge.nav.NavUpdate

/** Foreground service: owns the BLE link and pushes [NavBus] updates to the HUD. */
class HudService : Service() {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private lateinit var ble: HudBleClient

    override fun onCreate() {
        super.onCreate()
        startForeground(1, buildNotification(), ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE)
        ble = HudBleClient(this)
        ble.onReady = {
            // HUD just (re)connected: make sure the listener is alive, then resend the current state.
            NavListenerService.kick(this)
            NavBus.current.value?.let(::push)
        }
        scope.launch { ble.state.collect { hudState.value = it } }
        scope.launch { NavBus.current.collect { it?.let(::push) } }
        // The HUD drops back to its speed screen after a few seconds without data
        // (seen on the bench, 2026-11-10), so repeat the current state while navigating.
        scope.launch { while (true) { delay(KEEPALIVE_MS); NavBus.current.value?.let(::push) } }
        ble.start()
        instance = this
    }

    private fun push(u: NavUpdate) {
        ble.send(HudProtocol.direction(u.direction, u.distanceToTurnM))
        // Always send the trip line, zeros when unknown, so the HUD never keeps stale numbers.
        ble.send(HudProtocol.eta(u.remainingSeconds ?: 0, u.remainingMeters ?: 0))
        u.roadName?.let(HudProtocol::roadName)?.let(ble::send)
    }

    /** Debug hook for the main screen: show a fake turn for 15 s, no navigation app needed. */
    fun sendTest() {
        val fake = NavUpdate("test", HudDirection.RIGHT, 250, null, 25 * 60, 18_300)
        NavBus.current.value = fake
        scope.launch { delay(15_000); if (NavBus.current.value === fake) NavBus.current.value = null }
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int) = START_STICKY
    override fun onBind(intent: Intent?): IBinder? = null

    override fun onDestroy() {
        instance = null
        ble.stop()
        scope.cancel()
        hudState.value = HudBleClient.State.IDLE
        super.onDestroy()
    }

    private fun buildNotification(): Notification {
        val nm = getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel(CH, "HUD link", NotificationManager.IMPORTANCE_LOW))
        return Notification.Builder(this, CH)
            .setContentTitle("HUD Bridge")
            .setContentText("Keeping the HUD connected")
            .setSmallIcon(android.R.drawable.ic_menu_directions)
            .setOngoing(true)
            .build()
    }

    companion object {
        private const val CH = "hud_link"
        private const val KEEPALIVE_MS = 1000L
        @Volatile var instance: HudService? = null
            private set
        val hudState = MutableStateFlow(HudBleClient.State.IDLE)
    }
}

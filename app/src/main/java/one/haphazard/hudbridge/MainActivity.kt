package one.haphazard.hudbridge

import android.Manifest
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import one.haphazard.hudbridge.nav.NavBus
import one.haphazard.hudbridge.nav.NavListenerService

/** Bare status screen. Plain views on purpose: this is a skeleton, not the final UI. */
class MainActivity : AppCompatActivity() {

    private val askPerms = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
    ) { granted -> if (granted.values.all { it }) startHud() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val status = TextView(this).apply { textSize = 18f }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(48, 96, 48, 48)
            addView(status)
            addView(button("1. Grant Bluetooth and start") {
                askPerms.launch(
                    arrayOf(
                        Manifest.permission.BLUETOOTH_SCAN,
                        Manifest.permission.BLUETOOTH_CONNECT,
                        Manifest.permission.POST_NOTIFICATIONS,
                    ),
                )
            })
            addView(button("2. Open notification access") {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            })
            addView(button("Send test: right turn in 250 m") { HudService.instance?.sendTest() })
        }
        setContentView(root)

        fun render() {
            status.text = buildString {
                appendLine("HUD: ${HudService.hudState.value}")
                appendLine("Listener: ${if (NavListenerService.isConnected) "connected" else "NOT connected"}")
                appendLine("Nav: ${NavBus.current.value ?: "none"}")
            }
        }
        lifecycleScope.launch { HudService.hudState.collect { render() } }
        lifecycleScope.launch { NavBus.current.collect { render() } }
        // The listener flag is read live, so poll it instead of trusting events.
        lifecycleScope.launch { while (true) { render(); delay(2000) } }
    }

    private fun startHud() = startForegroundService(Intent(this, HudService::class.java))

    private fun button(label: String, onClick: () -> Unit) =
        Button(this).apply { text = label; isAllCaps = false; setOnClickListener { onClick() } }
}

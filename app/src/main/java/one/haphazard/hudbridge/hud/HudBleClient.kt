package one.haphazard.hudbridge.hud

import android.annotation.SuppressLint
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothManager
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

/**
 * BLE link to one WiiYii HUD. Scans, connects, writes frames, reconnects forever.
 * Caller must hold BLUETOOTH_SCAN and BLUETOOTH_CONNECT before calling [start].
 */
@SuppressLint("MissingPermission")
class HudBleClient(private val context: Context) {

    enum class State { IDLE, SCANNING, CONNECTING, READY }

    private val _state = MutableStateFlow(State.IDLE)
    val state: StateFlow<State> = _state

    /** Fires each time the HUD becomes ready, so the caller can resend the current state. */
    var onReady: (() -> Unit)? = null

    private val main = Handler(Looper.getMainLooper())
    private val adapter get() = context.getSystemService(BluetoothManager::class.java).adapter
    private var gatt: BluetoothGatt? = null
    private var writeChar: BluetoothGattCharacteristic? = null
    private var mtu = 23
    private var running = false

    // Write queue: BLE allows one outstanding write at a time.
    private val queue = ArrayDeque<ByteArray>()
    private var writing = false

    fun start() {
        if (running) return
        running = true
        scan()
    }

    fun stop() {
        running = false
        main.removeCallbacksAndMessages(null)
        runCatching { adapter?.bluetoothLeScanner?.stopScan(scanCb) }
        gatt?.close(); gatt = null; writeChar = null
        synchronized(queue) { queue.clear(); writing = false }
        _state.value = State.IDLE
    }

    /** Queue one protocol frame. Dropped silently when the HUD is not ready. */
    fun send(frame: ByteArray) {
        if (_state.value != State.READY) return
        val chunk = (mtu - 3).coerceAtLeast(20)
        synchronized(queue) {
            // Keep only fresh data: a HUD that lags should not replay old turns.
            if (queue.size > 20) queue.clear()
            var off = 0
            while (off < frame.size) {
                val n = minOf(chunk, frame.size - off)
                queue.addLast(frame.copyOfRange(off, off + n))
                off += n
            }
        }
        pump()
    }

    private fun pump() {
        val g = gatt ?: return
        val c = writeChar ?: return
        val next = synchronized(queue) {
            if (writing || queue.isEmpty()) return
            writing = true
            queue.removeFirst()
        }
        val rc = g.writeCharacteristic(c, next, BluetoothGattCharacteristic.WRITE_TYPE_NO_RESPONSE)
        if (rc != 0) { // BluetoothStatusCodes.SUCCESS == 0
            Log.w(TAG, "write rc=$rc")
            synchronized(queue) { writing = false }
            main.postDelayed({ pump() }, 50)
        }
    }

    private fun scan() {
        if (!running) return
        val scanner = adapter?.bluetoothLeScanner
        if (scanner == null) { retryLater(); return }
        _state.value = State.SCANNING
        val settings = ScanSettings.Builder().setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY).build()
        // No ScanFilter: the stock app matches by name OR service UUID, so we do the same in the callback.
        scanner.startScan(null, settings, scanCb)
    }

    private val scanCb = object : ScanCallback() {
        override fun onScanResult(callbackType: Int, result: ScanResult) {
            val name = result.scanRecord?.deviceName ?: result.device.name
            val hasSvc = result.scanRecord?.serviceUuids?.any { it.uuid == SERVICE } == true
            if (!hasSvc && !DEVICE_NAME.equals(name, ignoreCase = true)) return
            adapter?.bluetoothLeScanner?.stopScan(this)
            connect(result.device)
        }
        override fun onScanFailed(errorCode: Int) { Log.w(TAG, "scan failed $errorCode"); retryLater() }
    }

    private fun connect(device: BluetoothDevice) {
        _state.value = State.CONNECTING
        gatt = device.connectGatt(context, false, gattCb, BluetoothDevice.TRANSPORT_LE)
    }

    private val gattCb = object : BluetoothGattCallback() {
        override fun onConnectionStateChange(g: BluetoothGatt, status: Int, newState: Int) {
            if (newState == BluetoothProfile.STATE_CONNECTED) {
                g.requestMtu(80) // same as the stock app
            } else {
                g.close(); gatt = null; writeChar = null
                synchronized(queue) { queue.clear(); writing = false }
                retryLater()
            }
        }
        override fun onMtuChanged(g: BluetoothGatt, newMtu: Int, status: Int) {
            if (status == BluetoothGatt.GATT_SUCCESS) mtu = newMtu
            g.discoverServices()
        }
        override fun onServicesDiscovered(g: BluetoothGatt, status: Int) {
            writeChar = g.getService(SERVICE)?.getCharacteristic(WRITE)
            if (writeChar == null) { Log.w(TAG, "HUD service missing"); g.disconnect(); return }
            _state.value = State.READY
            main.post { onReady?.invoke() }
        }
        override fun onCharacteristicWrite(g: BluetoothGatt, c: BluetoothGattCharacteristic, status: Int) {
            synchronized(queue) { writing = false }
            // Stock app waits 50 ms between chunks; do the same.
            main.postDelayed({ pump() }, 50)
        }
    }

    private fun retryLater() {
        _state.value = State.IDLE
        if (running) main.postDelayed({ scan() }, 3000)
    }

    companion object {
        private const val TAG = "HudBle"
        const val DEVICE_NAME = "WYHUD"
        val SERVICE: UUID = UUID.fromString("0000fee9-0000-1000-8000-00805f9b34fb")
        val WRITE: UUID = UUID.fromString("d44bc439-abfd-45a2-b575-925416129600")
        val NOTIFY: UUID = UUID.fromString("d44bc439-abfd-45a2-b575-925416129601")
    }
}

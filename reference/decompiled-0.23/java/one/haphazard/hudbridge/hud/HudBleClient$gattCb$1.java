package one.haphazard.hudbridge.hud;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.SharedPreferences;
import android.os.Handler;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import one.haphazard.hudbridge.hud.HudBleClient;

/* compiled from: HudBleClient.kt */
@Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J \u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"one/haphazard/hudbridge/hud/HudBleClient$gattCb$1", "Landroid/bluetooth/BluetoothGattCallback;", "onConnectionStateChange", "", "g", "Landroid/bluetooth/BluetoothGatt;", NotificationCompat.CATEGORY_STATUS, "", "newState", "onMtuChanged", "newMtu", "onServicesDiscovered", "onCharacteristicWrite", "c", "Landroid/bluetooth/BluetoothGattCharacteristic;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HudBleClient$gattCb$1 extends BluetoothGattCallback {
    final /* synthetic */ HudBleClient this$0;

    HudBleClient$gattCb$1(HudBleClient $receiver) {
        this.this$0 = $receiver;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onConnectionStateChange(BluetoothGatt g, int status, int newState) {
        Handler handler;
        Runnable runnable;
        ArrayDeque arrayDeque;
        ArrayDeque arrayDeque2;
        MutableStateFlow mutableStateFlow;
        Intrinsics.checkNotNullParameter(g, "g");
        if (newState != 2) {
            handler = this.this$0.main;
            runnable = this.this$0.connectTimeout;
            handler.removeCallbacks(runnable);
            Function1<String, Unit> log = this.this$0.getLog();
            if (log != null) {
                mutableStateFlow = this.this$0._state;
                log.invoke("hud link closed (status " + status + ", was " + mutableStateFlow.getValue() + ")");
            }
            g.close();
            this.this$0.gatt = null;
            this.this$0.writeChar = null;
            arrayDeque = this.this$0.queue;
            HudBleClient hudBleClient = this.this$0;
            synchronized (arrayDeque) {
                arrayDeque2 = hudBleClient.queue;
                arrayDeque2.clear();
                hudBleClient.writing = false;
                Unit unit = Unit.INSTANCE;
            }
            this.this$0.retryLater();
            return;
        }
        g.requestMtu(80);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onMtuChanged(BluetoothGatt g, int newMtu, int status) {
        Intrinsics.checkNotNullParameter(g, "g");
        if (status == 0) {
            this.this$0.mtu = newMtu;
        }
        g.discoverServices();
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onServicesDiscovered(BluetoothGatt g, int status) {
        BluetoothGattCharacteristic bluetoothGattCharacteristic;
        Handler handler;
        Runnable runnable;
        SharedPreferences prefs;
        MutableStateFlow mutableStateFlow;
        Handler handler2;
        Intrinsics.checkNotNullParameter(g, "g");
        HudBleClient hudBleClient = this.this$0;
        BluetoothGattService service = g.getService(HudBleClient.INSTANCE.getSERVICE());
        hudBleClient.writeChar = service != null ? service.getCharacteristic(HudBleClient.INSTANCE.getWRITE()) : null;
        bluetoothGattCharacteristic = this.this$0.writeChar;
        if (bluetoothGattCharacteristic == null) {
            Log.w("HudBle", "HUD service missing");
            g.disconnect();
            return;
        }
        handler = this.this$0.main;
        runnable = this.this$0.connectTimeout;
        handler.removeCallbacks(runnable);
        prefs = this.this$0.getPrefs();
        prefs.edit().putString("hud_mac", g.getDevice().getAddress()).apply();
        mutableStateFlow = this.this$0._state;
        mutableStateFlow.setValue(HudBleClient.State.READY);
        handler2 = this.this$0.main;
        final HudBleClient hudBleClient2 = this.this$0;
        handler2.post(new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$gattCb$1$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                HudBleClient$gattCb$1.onServicesDiscovered$lambda$1(HudBleClient.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onServicesDiscovered$lambda$1(HudBleClient this$0) {
        Function0<Unit> onReady = this$0.getOnReady();
        if (onReady != null) {
            onReady.invoke();
        }
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public void onCharacteristicWrite(BluetoothGatt g, BluetoothGattCharacteristic c, int status) {
        ArrayDeque arrayDeque;
        Handler handler;
        Intrinsics.checkNotNullParameter(g, "g");
        Intrinsics.checkNotNullParameter(c, "c");
        arrayDeque = this.this$0.queue;
        HudBleClient hudBleClient = this.this$0;
        synchronized (arrayDeque) {
            hudBleClient.writing = false;
            Unit unit = Unit.INSTANCE;
        }
        handler = this.this$0.main;
        final HudBleClient hudBleClient2 = this.this$0;
        handler.postDelayed(new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$gattCb$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                HudBleClient.access$pump(HudBleClient.this);
            }
        }, 50L);
    }
}

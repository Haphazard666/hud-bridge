package one.haphazard.hudbridge;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.os.EnvironmentCompat;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoStartReceiver.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lone/haphazard/hudbridge/AutoStartReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AutoStartReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Object m64constructorimpl;
        Object m64constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(intent.getAction(), "android.bluetooth.device.action.ACL_CONNECTED")) {
            EventLog.INSTANCE.init(context);
            BluetoothDevice dev = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE", BluetoothDevice.class);
            Set cars = Prefs.INSTANCE.cars(context);
            if (!cars.isEmpty()) {
                if (!CollectionsKt.contains(cars, dev != null ? dev.getAddress() : null)) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        AutoStartReceiver autoStartReceiver = this;
                        m64constructorimpl2 = Result.m64constructorimpl(dev != null ? dev.getName() : null);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        m64constructorimpl2 = Result.m64constructorimpl(ResultKt.createFailure(th));
                    }
                    String str = (String) (Result.m70isFailureimpl(m64constructorimpl2) ? null : m64constructorimpl2);
                    if (str == null) {
                        str = EnvironmentCompat.MEDIA_UNKNOWN;
                    }
                    String name = str;
                    EventLog.INSTANCE.add("auto-start: ignored Bluetooth device '" + name + "' (not a chosen car)");
                    return;
                }
            }
            if (HudService.INSTANCE.getInstance() != null) {
                HudService companion3 = HudService.INSTANCE.getInstance();
                if (companion3 != null) {
                    companion3.extend("bluetooth connect");
                    return;
                }
                return;
            }
            boolean z = false;
            Iterable $this$all$iv = CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT"});
            if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                Iterator it = $this$all$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String it2 = (String) element$iv;
                        String it3 = context.checkSelfPermission(it2) == 0 ? 1 : null;
                        if (it3 == null) {
                            break;
                        }
                    } else {
                        z = true;
                        break;
                    }
                }
            } else {
                z = true;
            }
            boolean ok = z;
            if (!ok) {
                EventLog.INSTANCE.add("auto-start skipped: Bluetooth permission missing");
                return;
            }
            EventLog.INSTANCE.add("auto-start: a Bluetooth device connected");
            try {
                Result.Companion companion4 = Result.INSTANCE;
                AutoStartReceiver autoStartReceiver2 = this;
                m64constructorimpl = Result.m64constructorimpl(context.startForegroundService(new Intent(context, (Class<?>) HudService.class)));
            } catch (Throwable th2) {
                Result.Companion companion5 = Result.INSTANCE;
                m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable it4 = Result.m67exceptionOrNullimpl(m64constructorimpl);
            if (it4 != null) {
                EventLog.INSTANCE.add("auto-start failed: " + it4.getClass().getSimpleName() + " " + it4.getMessage());
            }
        }
    }
}

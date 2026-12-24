package one.haphazard.hudbridge.hud;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import one.haphazard.hudbridge.hud.HudBleClient;

/* compiled from: HudBleClient.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 I2\u00020\u0001:\u0002HIB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u00104\u001a\u00020\u000fJ\b\u00105\u001a\u00020\u000fH\u0002J\u0010\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u0016H\u0002J\u0006\u00108\u001a\u00020\u000fJ\u000e\u00109\u001a\u00020\u000f2\u0006\u0010:\u001a\u000202J\b\u0010;\u001a\u00020\u000fH\u0002J\b\u0010<\u001a\u00020\u000fH\u0002J\u0010\u0010B\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020DH\u0002J\b\u0010G\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R(\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\n \u001f*\u0004\u0018\u00010\u001e0\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010,\u001a\n \u001f*\u0004\u0018\u00010-0-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\b\u0012\u0004\u0012\u00020201X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020>X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020FX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lone/haphazard/hudbridge/hud/HudBleClient;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lone/haphazard/hudbridge/hud/HudBleClient$State;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onReady", "Lkotlin/Function0;", "", "getOnReady", "()Lkotlin/jvm/functions/Function0;", "setOnReady", "(Lkotlin/jvm/functions/Function0;)V", "log", "Lkotlin/Function1;", "", "getLog", "()Lkotlin/jvm/functions/Function1;", "setLog", "(Lkotlin/jvm/functions/Function1;)V", "main", "Landroid/os/Handler;", "adapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "gatt", "Landroid/bluetooth/BluetoothGatt;", "writeChar", "Landroid/bluetooth/BluetoothGattCharacteristic;", "mtu", "", "running", "", "scanCount", "lastWasDirect", "prefs", "Landroid/content/SharedPreferences;", "getPrefs", "()Landroid/content/SharedPreferences;", "queue", "Lkotlin/collections/ArrayDeque;", "", "writing", "start", "next", "connectKnown", "mac", "stop", "send", "frame", "pump", "scan", "scanCycle", "Ljava/lang/Runnable;", "connectTimeout", "scanCb", "Landroid/bluetooth/le/ScanCallback;", "connect", "device", "Landroid/bluetooth/BluetoothDevice;", "gattCb", "Landroid/bluetooth/BluetoothGattCallback;", "retryLater", "State", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HudBleClient {
    private static final long CONNECT_TIMEOUT_MS = 15000;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DEVICE_NAME = "WYHUD";
    private static final long DIRECT_WAIT_MS = 45000;
    private static final String KEY_MAC = "hud_mac";
    private static final UUID NOTIFY;
    private static final long SCAN_CYCLE_MS = 30000;
    private static final UUID SERVICE;
    private static final String TAG = "HudBle";
    private static final UUID WRITE;
    private final MutableStateFlow<State> _state;
    private final Runnable connectTimeout;
    private final Context context;
    private BluetoothGatt gatt;
    private final BluetoothGattCallback gattCb;
    private boolean lastWasDirect;
    private Function1<? super String, Unit> log;
    private final Handler main;
    private int mtu;
    private Function0<Unit> onReady;
    private final ArrayDeque<byte[]> queue;
    private boolean running;
    private final ScanCallback scanCb;
    private int scanCount;
    private final Runnable scanCycle;
    private final StateFlow<State> state;
    private BluetoothGattCharacteristic writeChar;
    private boolean writing;

    public HudBleClient(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this._state = StateFlowKt.MutableStateFlow(State.IDLE);
        this.state = this._state;
        this.main = new Handler(Looper.getMainLooper());
        this.mtu = 23;
        this.queue = new ArrayDeque<>();
        this.scanCycle = new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                HudBleClient.scanCycle$lambda$13(HudBleClient.this);
            }
        };
        this.connectTimeout = new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                HudBleClient.connectTimeout$lambda$15(HudBleClient.this);
            }
        };
        this.scanCb = new ScanCallback() { // from class: one.haphazard.hudbridge.hud.HudBleClient$scanCb$1
            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int callbackType, ScanResult result) {
                String name;
                SharedPreferences prefs;
                MutableStateFlow mutableStateFlow;
                BluetoothAdapter adapter;
                Handler handler;
                Runnable runnable;
                BluetoothLeScanner bluetoothLeScanner;
                Iterable serviceUuids;
                boolean z;
                Intrinsics.checkNotNullParameter(result, "result");
                ScanRecord scanRecord = result.getScanRecord();
                if (scanRecord == null || (name = scanRecord.getDeviceName()) == null) {
                    name = result.getDevice().getName();
                }
                ScanRecord scanRecord2 = result.getScanRecord();
                boolean z2 = false;
                if (scanRecord2 != null && (serviceUuids = scanRecord2.getServiceUuids()) != null) {
                    Iterable $this$any$iv = serviceUuids;
                    if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                        Iterator it = $this$any$iv.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object element$iv = it.next();
                                ParcelUuid it2 = (ParcelUuid) element$iv;
                                if (Intrinsics.areEqual(it2.getUuid(), HudBleClient.INSTANCE.getSERVICE())) {
                                    z = true;
                                    break;
                                }
                            } else {
                                z = false;
                                break;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    }
                }
                boolean hasSvc = z2;
                String address = result.getDevice().getAddress();
                prefs = HudBleClient.this.getPrefs();
                boolean known = Intrinsics.areEqual(address, prefs.getString("hud_mac", null));
                if (known || hasSvc || StringsKt.equals(HudBleClient.DEVICE_NAME, name, true)) {
                    mutableStateFlow = HudBleClient.this._state;
                    if (mutableStateFlow.getValue() != HudBleClient.State.SCANNING) {
                        return;
                    }
                    adapter = HudBleClient.this.getAdapter();
                    if (adapter != null && (bluetoothLeScanner = adapter.getBluetoothLeScanner()) != null) {
                        bluetoothLeScanner.stopScan(this);
                    }
                    handler = HudBleClient.this.main;
                    runnable = HudBleClient.this.scanCycle;
                    handler.removeCallbacks(runnable);
                    HudBleClient hudBleClient = HudBleClient.this;
                    BluetoothDevice device = result.getDevice();
                    Intrinsics.checkNotNullExpressionValue(device, "getDevice(...)");
                    hudBleClient.connect(device);
                }
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int errorCode) {
                Log.w("HudBle", "scan failed " + errorCode);
                HudBleClient.this.retryLater();
            }
        };
        this.gattCb = new HudBleClient$gattCb$1(this);
    }

    /* compiled from: HudBleClient.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lone/haphazard/hudbridge/hud/HudBleClient$State;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "SCANNING", "CONNECTING", "READY", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum State {
        IDLE,
        SCANNING,
        CONNECTING,
        READY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<State> getState() {
        return this.state;
    }

    public final Function0<Unit> getOnReady() {
        return this.onReady;
    }

    public final void setOnReady(Function0<Unit> function0) {
        this.onReady = function0;
    }

    public final Function1<String, Unit> getLog() {
        return this.log;
    }

    public final void setLog(Function1<? super String, Unit> function1) {
        this.log = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BluetoothAdapter getAdapter() {
        return ((BluetoothManager) this.context.getSystemService(BluetoothManager.class)).getAdapter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getPrefs() {
        return this.context.getSharedPreferences("hud", 0);
    }

    public final void start() {
        if (this.running) {
            return;
        }
        this.running = true;
        next();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void next() {
        if (this.running) {
            String mac = getPrefs().getString(KEY_MAC, null);
            boolean direct = (mac == null || this.lastWasDirect) ? false : true;
            this.lastWasDirect = direct;
            if (direct) {
                Intrinsics.checkNotNull(mac);
                connectKnown(mac);
            } else {
                scan();
            }
        }
    }

    private final void connectKnown(String mac) {
        Object m64constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            HudBleClient $this$connectKnown_u24lambda_u240 = this;
            BluetoothAdapter adapter = $this$connectKnown_u24lambda_u240.getAdapter();
            m64constructorimpl = Result.m64constructorimpl(adapter != null ? adapter.getRemoteDevice(mac) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        BluetoothDevice device = (BluetoothDevice) (Result.m70isFailureimpl(m64constructorimpl) ? null : m64constructorimpl);
        if (device == null) {
            scan();
            return;
        }
        this._state.setValue(State.CONNECTING);
        this.gatt = device.connectGatt(this.context, true, this.gattCb, 2);
        this.main.postDelayed(this.connectTimeout, DIRECT_WAIT_MS);
    }

    public final void stop() {
        Unit unit;
        BluetoothLeScanner bluetoothLeScanner;
        this.running = false;
        this.main.removeCallbacksAndMessages(null);
        try {
            Result.Companion companion = Result.INSTANCE;
            HudBleClient $this$stop_u24lambda_u241 = this;
            BluetoothAdapter adapter = $this$stop_u24lambda_u241.getAdapter();
            if (adapter == null || (bluetoothLeScanner = adapter.getBluetoothLeScanner()) == null) {
                unit = null;
            } else {
                bluetoothLeScanner.stopScan($this$stop_u24lambda_u241.scanCb);
                unit = Unit.INSTANCE;
            }
            Result.m64constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        BluetoothGatt bluetoothGatt = this.gatt;
        if (bluetoothGatt != null) {
            bluetoothGatt.close();
        }
        this.gatt = null;
        this.writeChar = null;
        synchronized (this.queue) {
            this.queue.clear();
            this.writing = false;
            Unit unit2 = Unit.INSTANCE;
        }
        this._state.setValue(State.IDLE);
    }

    public final void send(byte[] frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
        if (this._state.getValue() != State.READY) {
            return;
        }
        int chunk = RangesKt.coerceAtLeast(this.mtu - 3, 20);
        synchronized (this.queue) {
            if (this.queue.size() > 20) {
                this.queue.clear();
            }
            int off = 0;
            while (off < frame.length) {
                int n = Math.min(chunk, frame.length - off);
                this.queue.addLast(ArraysKt.copyOfRange(frame, off, off + n));
                off += n;
            }
            Unit unit = Unit.INSTANCE;
        }
        pump();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pump() {
        BluetoothGattCharacteristic c;
        BluetoothGatt g = this.gatt;
        if (g == null || (c = this.writeChar) == null) {
            return;
        }
        synchronized (this.queue) {
            if (!this.writing && !this.queue.isEmpty()) {
                this.writing = true;
                byte[] next = this.queue.removeFirst();
                int rc = g.writeCharacteristic(c, next, 1);
                if (rc != 0) {
                    Log.w(TAG, "write rc=" + rc);
                    synchronized (this.queue) {
                        this.writing = false;
                        Unit unit = Unit.INSTANCE;
                    }
                    this.main.postDelayed(new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            HudBleClient.this.pump();
                        }
                    }, 50L);
                }
            }
        }
    }

    private final void scan() {
        Object m64constructorimpl;
        if (this.running) {
            BluetoothAdapter adapter = getAdapter();
            BluetoothLeScanner scanner = adapter != null ? adapter.getBluetoothLeScanner() : null;
            if (scanner == null) {
                retryLater();
                return;
            }
            this._state.setValue(State.SCANNING);
            ScanSettings settings = new ScanSettings.Builder().setScanMode(2).build();
            List $this$scan_u24lambda_u248 = CollectionsKt.createListBuilder();
            $this$scan_u24lambda_u248.add(new ScanFilter.Builder().setDeviceName(DEVICE_NAME).build());
            $this$scan_u24lambda_u248.add(new ScanFilter.Builder().setServiceUuid(new ParcelUuid(SERVICE)).build());
            String it = getPrefs().getString(KEY_MAC, null);
            if (it != null) {
                $this$scan_u24lambda_u248.add(new ScanFilter.Builder().setDeviceAddress(it).build());
            }
            List filters = CollectionsKt.build($this$scan_u24lambda_u248);
            int i = this.scanCount;
            this.scanCount = i + 1;
            boolean useFilters = i % 3 != 2;
            this.main.removeCallbacks(this.scanCycle);
            try {
                Result.Companion companion = Result.INSTANCE;
                HudBleClient $this$scan_u24lambda_u249 = this;
                scanner.startScan((List<ScanFilter>) (useFilters ? filters : null), settings, $this$scan_u24lambda_u249.scanCb);
                m64constructorimpl = Result.m64constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it2 = Result.m67exceptionOrNullimpl(m64constructorimpl);
            if (it2 != null) {
                Log.w(TAG, "startScan threw", it2);
                retryLater();
            } else {
                this.main.postDelayed(this.scanCycle, SCAN_CYCLE_MS);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scanCycle$lambda$13(final HudBleClient this$0) {
        Unit unit;
        BluetoothLeScanner bluetoothLeScanner;
        if (this$0.running && this$0._state.getValue() == State.SCANNING) {
            try {
                Result.Companion companion = Result.INSTANCE;
                BluetoothAdapter adapter = this$0.getAdapter();
                if (adapter == null || (bluetoothLeScanner = adapter.getBluetoothLeScanner()) == null) {
                    unit = null;
                } else {
                    bluetoothLeScanner.stopScan(this$0.scanCb);
                    unit = Unit.INSTANCE;
                }
                Result.m64constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m64constructorimpl(ResultKt.createFailure(th));
            }
            this$0._state.setValue(State.IDLE);
            this$0.main.postDelayed(new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    HudBleClient.this.next();
                }
            }, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectTimeout$lambda$15(final HudBleClient this$0) {
        if (this$0.running && this$0._state.getValue() == State.CONNECTING) {
            BluetoothGatt bluetoothGatt = this$0.gatt;
            if (bluetoothGatt != null) {
                bluetoothGatt.close();
            }
            this$0.gatt = null;
            this$0.writeChar = null;
            this$0._state.setValue(State.IDLE);
            this$0.main.postDelayed(new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    HudBleClient.this.next();
                }
            }, 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void connect(BluetoothDevice device) {
        this._state.setValue(State.CONNECTING);
        this.gatt = device.connectGatt(this.context, false, this.gattCb, 2);
        this.main.postDelayed(this.connectTimeout, CONNECT_TIMEOUT_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retryLater() {
        this._state.setValue(State.IDLE);
        this.lastWasDirect = false;
        if (this.running) {
            this.main.postDelayed(new Runnable() { // from class: one.haphazard.hudbridge.hud.HudBleClient$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    HudBleClient.this.next();
                }
            }, 2000L);
        }
    }

    /* compiled from: HudBleClient.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lone/haphazard/hudbridge/hud/HudBleClient$Companion;", "", "<init>", "()V", "TAG", "", "KEY_MAC", "SCAN_CYCLE_MS", "", "DIRECT_WAIT_MS", "CONNECT_TIMEOUT_MS", "DEVICE_NAME", "SERVICE", "Ljava/util/UUID;", "getSERVICE", "()Ljava/util/UUID;", "WRITE", "getWRITE", "NOTIFY", "getNOTIFY", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UUID getSERVICE() {
            return HudBleClient.SERVICE;
        }

        public final UUID getWRITE() {
            return HudBleClient.WRITE;
        }

        public final UUID getNOTIFY() {
            return HudBleClient.NOTIFY;
        }
    }

    static {
        UUID fromString = UUID.fromString("0000fee9-0000-1000-8000-00805f9b34fb");
        Intrinsics.checkNotNullExpressionValue(fromString, "fromString(...)");
        SERVICE = fromString;
        UUID fromString2 = UUID.fromString("d44bc439-abfd-45a2-b575-925416129600");
        Intrinsics.checkNotNullExpressionValue(fromString2, "fromString(...)");
        WRITE = fromString2;
        UUID fromString3 = UUID.fromString("d44bc439-abfd-45a2-b575-925416129601");
        Intrinsics.checkNotNullExpressionValue(fromString3, "fromString(...)");
        NOTIFY = fromString3;
    }
}

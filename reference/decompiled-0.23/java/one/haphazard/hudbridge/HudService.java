package one.haphazard.hudbridge;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.SystemClock;
import com.google.android.gms.common.ConnectionResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import one.haphazard.hudbridge.hud.HudBleClient;
import one.haphazard.hudbridge.hud.HudDirection;
import one.haphazard.hudbridge.nav.NavBus;
import one.haphazard.hudbridge.nav.NavListenerService;
import one.haphazard.hudbridge.nav.NavUpdate;

/* compiled from: HudService.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0002J\u0006\u0010\u000b\u001a\u00020\tJ\u0006\u0010\f\u001a\u00020\tJ\b\u0010\u0011\u001a\u00020\u000eH\u0002J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\tJ\"\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001aH\u0016J\u0014\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010!\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lone/haphazard/hudbridge/HudService;", "Landroid/app/Service;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", "ble", "Lone/haphazard/hudbridge/hud/HudBleClient;", "onCreate", "", "nudgeIfNoShell", "iconTour", "laneTour", "lastActive", "", "driveCounted", "", "now", "extend", "why", "", "push", "u0", "Lone/haphazard/hudbridge/nav/NavUpdate;", "sendTest", "onStartCommand", "", "intent", "Landroid/content/Intent;", "flags", "startId", "onBind", "Landroid/os/IBinder;", "onDestroy", "buildNotification", "Landroid/app/Notification;", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class HudService extends Service {
    private static final String CH = "hud_link";
    private static final long KEEPALIVE_MS = 1000;
    private static volatile HudService instance;
    private HudBleClient ble;
    private boolean driveCounted;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final MutableStateFlow<HudBleClient.State> hudState = StateFlowKt.MutableStateFlow(HudBleClient.State.IDLE);
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));
    private long lastActive = now();

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        EventLog.INSTANCE.init(this);
        EventLog.INSTANCE.add("service start");
        startForeground(1, buildNotification(), 16);
        this.ble = new HudBleClient(this);
        HudBleClient hudBleClient = this.ble;
        HudBleClient hudBleClient2 = null;
        if (hudBleClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ble");
            hudBleClient = null;
        }
        hudBleClient.setLog(new HudService$onCreate$1(EventLog.INSTANCE));
        HudBleClient hudBleClient3 = this.ble;
        if (hudBleClient3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ble");
            hudBleClient3 = null;
        }
        hudBleClient3.setOnReady(new Function0() { // from class: one.haphazard.hudbridge.HudService$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = HudService.onCreate$lambda$0(HudService.this);
                return onCreate$lambda$0;
            }
        });
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new HudService$onCreate$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new HudService$onCreate$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new HudService$onCreate$5(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new HudService$onCreate$6(this, null), 3, null);
        HudBleClient hudBleClient4 = this.ble;
        if (hudBleClient4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ble");
        } else {
            hudBleClient2 = hudBleClient4;
        }
        hudBleClient2.start();
        instance = this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(HudService this$0) {
        NavListenerService.INSTANCE.kick(this$0);
        NavUpdate p0 = NavBus.INSTANCE.getCurrent().getValue();
        if (p0 != null) {
            this$0.push(p0);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nudgeIfNoShell() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new HudService$nudgeIfNoShell$1(this, null), 2, null);
    }

    public final void iconTour() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new HudService$iconTour$1(this, null), 3, null);
    }

    public final void laneTour() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new HudService$laneTour$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    public final void extend(String why) {
        Intrinsics.checkNotNullParameter(why, "why");
        this.lastActive = now();
        EventLog.INSTANCE.add("search window extended: " + why);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a2, code lost:
    
        if (r4 == null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void push(one.haphazard.hudbridge.nav.NavUpdate r14) {
        /*
            r13 = this;
            one.haphazard.hudbridge.nav.MapsTrip r0 = one.haphazard.hudbridge.nav.MapsTrip.INSTANCE
            one.haphazard.hudbridge.nav.NavUpdate r0 = r0.apply(r14)
            one.haphazard.hudbridge.hud.HudDirection r1 = r0.getDirection()
            java.lang.String r1 = r1.name()
            java.lang.String r2 = "ROUNDABOUT"
            r3 = 0
            r4 = 2
            r5 = 0
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r1, r2, r3, r4, r5)
            one.haphazard.hudbridge.hud.HudDirection r4 = r0.getDirection()
            one.haphazard.hudbridge.hud.HudDirection r6 = one.haphazard.hudbridge.hud.HudDirection.ROUNDABOUT_ENTER
            if (r4 == r6) goto L2d
            one.haphazard.hudbridge.hud.HudDirection r4 = r0.getDirection()
            one.haphazard.hudbridge.hud.HudDirection r6 = one.haphazard.hudbridge.hud.HudDirection.ROUNDABOUT_EXIT
            if (r4 != r6) goto L28
            goto L2d
        L28:
            one.haphazard.hudbridge.hud.HudDirection r4 = r0.getDirection()
            goto L2f
        L2d:
            one.haphazard.hudbridge.hud.HudDirection r4 = one.haphazard.hudbridge.hud.HudDirection.STRAIGHT
        L2f:
            r7 = r4
            one.haphazard.hudbridge.hud.HudBleClient r4 = r13.ble
            java.lang.String r12 = "ble"
            if (r4 != 0) goto L3a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            r4 = r5
        L3a:
            one.haphazard.hudbridge.hud.HudProtocol r6 = one.haphazard.hudbridge.hud.HudProtocol.INSTANCE
            int r8 = r0.getDistanceToTurnM()
            r10 = 4
            r11 = 0
            r9 = 0
            byte[] r6 = one.haphazard.hudbridge.hud.HudProtocol.direction$default(r6, r7, r8, r9, r10, r11)
            r4.send(r6)
            one.haphazard.hudbridge.hud.HudBleClient r4 = r13.ble
            if (r4 != 0) goto L52
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            r4 = r5
        L52:
            one.haphazard.hudbridge.hud.HudProtocol r6 = one.haphazard.hudbridge.hud.HudProtocol.INSTANCE
            java.lang.Integer r8 = r0.getRemainingSeconds()
            if (r8 == 0) goto L5f
            int r8 = r8.intValue()
            goto L60
        L5f:
            r8 = r3
        L60:
            java.lang.Integer r9 = r0.getRemainingMeters()
            if (r9 == 0) goto L6a
            int r3 = r9.intValue()
        L6a:
            byte[] r3 = r6.eta(r8, r3)
            r4.send(r3)
            one.haphazard.hudbridge.Prefs r3 = one.haphazard.hudbridge.Prefs.INSTANCE
            r4 = r13
            android.content.Context r4 = (android.content.Context) r4
            boolean r3 = r3.roundaboutText(r4)
            if (r3 != 0) goto L80
            if (r1 == 0) goto L80
            r4 = r5
            goto L84
        L80:
            java.lang.String r4 = r0.getRoadName()
        L84:
            if (r4 != 0) goto L8d
            if (r1 == 0) goto L8b
            if (r3 == 0) goto L8b
            goto L8e
        L8b:
            r2 = r5
            goto L8e
        L8d:
            r2 = r4
        L8e:
            one.haphazard.hudbridge.hud.HudBleClient r4 = r13.ble
            if (r4 != 0) goto L96
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r12)
            goto L97
        L96:
            r5 = r4
        L97:
            if (r2 == 0) goto La4
            one.haphazard.hudbridge.hud.HudProtocol r4 = one.haphazard.hudbridge.hud.HudProtocol.INSTANCE
            r6 = r2
            r8 = 0
            r9 = 0
            byte[] r4 = r4.roadName(r6)
            if (r4 != 0) goto Laa
        La4:
            one.haphazard.hudbridge.hud.HudProtocol r4 = one.haphazard.hudbridge.hud.HudProtocol.INSTANCE
            byte[] r4 = r4.clearRoadName()
        Laa:
            r5.send(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.HudService.push(one.haphazard.hudbridge.nav.NavUpdate):void");
    }

    public final void sendTest() {
        NavBus.INSTANCE.getCurrent().setValue(new NavUpdate("test", HudDirection.RIGHT, 250, null, Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED), 18300));
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        instance = null;
        EventLog.INSTANCE.add("service stop");
        HudBleClient hudBleClient = this.ble;
        if (hudBleClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ble");
            hudBleClient = null;
        }
        hudBleClient.stop();
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        hudState.setValue(HudBleClient.State.IDLE);
        super.onDestroy();
    }

    private final Notification buildNotification() {
        NotificationManager nm = (NotificationManager) getSystemService(NotificationManager.class);
        nm.createNotificationChannel(new NotificationChannel(CH, "HUD link", 2));
        Notification build = new Notification.Builder(this, CH).setContentTitle("HUD Bridge").setContentText("Linked to the car HUD, or looking for it").setSmallIcon(android.R.drawable.ic_menu_directions).setOngoing(true).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    /* compiled from: HudService.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lone/haphazard/hudbridge/HudService$Companion;", "", "<init>", "()V", "CH", "", "KEEPALIVE_MS", "", "value", "Lone/haphazard/hudbridge/HudService;", "instance", "getInstance", "()Lone/haphazard/hudbridge/HudService;", "hudState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lone/haphazard/hudbridge/hud/HudBleClient$State;", "getHudState", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final HudService getInstance() {
            return HudService.instance;
        }

        public final MutableStateFlow<HudBleClient.State> getHudState() {
            return HudService.hudState;
        }
    }
}

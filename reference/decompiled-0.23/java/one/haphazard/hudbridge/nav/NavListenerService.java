package one.haphazard.hudbridge.nav;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: NavListenerService.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0006\u0010\u000f\u001a\u00020\tJ\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lone/haphazard/hudbridge/nav/NavListenerService;", "Landroid/service/notification/NotificationListenerService;", "<init>", "()V", "parsers", "", "", "Lone/haphazard/hudbridge/nav/NavParser;", "onListenerConnected", "", "onListenerDisconnected", "onNotificationPosted", "sbn", "Landroid/service/notification/StatusBarNotification;", "onNotificationRemoved", "rescan", "handle", "dump", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NavListenerService extends NotificationListenerService {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final boolean DEBUG_DUMP = true;
    private static final String TAG = "HudNav";
    private static volatile NavListenerService instance;
    private final Map<String, NavParser> parsers;

    public NavListenerService() {
        Iterable $this$associateBy$iv = CollectionsKt.listOf((Object[]) new NavParser[]{new GoogleMapsParser(), new WazeParser()});
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            NavParser it = (NavParser) element$iv$iv;
            destination$iv$iv.put(it.getPackageName(), element$iv$iv);
        }
        this.parsers = destination$iv$iv;
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerConnected() {
        instance = this;
        Log.i(TAG, "listener connected");
        rescan();
    }

    @Override // android.service.notification.NotificationListenerService
    public void onListenerDisconnected() {
        instance = null;
        Log.w(TAG, "listener disconnected, asking for rebind");
        NotificationListenerService.requestRebind(new ComponentName(this, (Class<?>) NavListenerService.class));
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationPosted(StatusBarNotification sbn) {
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        handle(sbn);
    }

    @Override // android.service.notification.NotificationListenerService
    public void onNotificationRemoved(StatusBarNotification sbn) {
        NavParser parser;
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        NavUpdate cur = NavBus.INSTANCE.getCurrent().getValue();
        if (cur == null || (parser = this.parsers.get(sbn.getPackageName())) == null || !Intrinsics.areEqual(cur.getSource(), parser.getSource())) {
            return;
        }
        if (!(parser instanceof WazeParser) || Intrinsics.areEqual(sbn.getNotification().getChannelId(), WazeParser.NAV_CHANNEL)) {
            NavBus.INSTANCE.getCurrent().setValue(null);
        }
    }

    public final void rescan() {
        Object m64constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            NavListenerService $this$rescan_u24lambda_u241 = this;
            m64constructorimpl = Result.m64constructorimpl($this$rescan_u24lambda_u241.getActiveNotifications());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m70isFailureimpl(m64constructorimpl)) {
            m64constructorimpl = null;
        }
        StatusBarNotification[] statusBarNotificationArr = (StatusBarNotification[]) m64constructorimpl;
        if (statusBarNotificationArr == null) {
            return;
        }
        for (StatusBarNotification statusBarNotification : statusBarNotificationArr) {
            Intrinsics.checkNotNull(statusBarNotification);
            handle(statusBarNotification);
        }
    }

    private final void handle(StatusBarNotification sbn) {
        Object m64constructorimpl;
        NavParser parser = this.parsers.get(sbn.getPackageName());
        if (parser == null) {
            return;
        }
        dump(sbn);
        try {
            Result.Companion companion = Result.INSTANCE;
            NavListenerService $this$handle_u24lambda_u243 = this;
            m64constructorimpl = Result.m64constructorimpl(parser.parse($this$handle_u24lambda_u243, sbn));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m67exceptionOrNullimpl(m64constructorimpl);
        if (it != null) {
            Log.w(TAG, "parse failed for " + sbn.getPackageName(), it);
        }
        if (Result.m70isFailureimpl(m64constructorimpl)) {
            m64constructorimpl = null;
        }
        NavUpdate update = (NavUpdate) m64constructorimpl;
        if (update == null) {
            return;
        }
        NavBus.INSTANCE.getCurrent().setValue(update);
    }

    private final void dump(StatusBarNotification sbn) {
        Bundle ex = sbn.getNotification().extras;
        Log.d(TAG, "pkg=" + sbn.getPackageName() + " ch=" + sbn.getNotification().getChannelId() + " ongoing=" + sbn.isOngoing() + " title=" + ((Object) ex.getCharSequence(NotificationCompat.EXTRA_TITLE)) + " text=" + ((Object) ex.getCharSequence(NotificationCompat.EXTRA_TEXT)) + " sub=" + ((Object) ex.getCharSequence(NotificationCompat.EXTRA_SUB_TEXT)) + " big=" + ((Object) ex.getCharSequence(NotificationCompat.EXTRA_BIG_TEXT)));
    }

    /* compiled from: NavListenerService.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lone/haphazard/hudbridge/nav/NavListenerService$Companion;", "", "<init>", "()V", "TAG", "", "DEBUG_DUMP", "", "instance", "Lone/haphazard/hudbridge/nav/NavListenerService;", "isConnected", "()Z", "kick", "", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isConnected() {
            return NavListenerService.instance != null;
        }

        public final void kick(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NavListenerService live = NavListenerService.instance;
            if (live == null) {
                NotificationListenerService.requestRebind(new ComponentName(context, (Class<?>) NavListenerService.class));
            } else {
                live.rescan();
            }
        }
    }
}

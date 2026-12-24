package one.haphazard.hudbridge.nav;

import android.app.Notification;
import android.content.Context;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import one.haphazard.hudbridge.hud.HudDirection;

/* compiled from: WazeParser.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0011"}, d2 = {"Lone/haphazard/hudbridge/nav/WazeParser;", "Lone/haphazard/hudbridge/nav/NavParser;", "<init>", "()V", "packageName", "", "getPackageName", "()Ljava/lang/String;", "source", "getSource", "parse", "Lone/haphazard/hudbridge/nav/NavUpdate;", "context", "Landroid/content/Context;", "sbn", "Landroid/service/notification/StatusBarNotification;", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WazeParser implements NavParser {
    public static final String NAV_CHANNEL = "Waze Navigation Instructions";
    private final String packageName = "com.waze";
    private final String source = "waze";

    @Override // one.haphazard.hudbridge.nav.NavParser
    public String getPackageName() {
        return this.packageName;
    }

    @Override // one.haphazard.hudbridge.nav.NavParser
    public String getSource() {
        return this.source;
    }

    @Override // one.haphazard.hudbridge.nav.NavParser
    public NavUpdate parse(Context context, StatusBarNotification sbn) {
        HudDirection hudDirection;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Notification n = sbn.getNotification();
        if (!Intrinsics.areEqual(n.getChannelId(), NAV_CHANNEL)) {
            return null;
        }
        CharSequence charSequence = n.extras.getCharSequence(NotificationCompat.EXTRA_TITLE);
        String title = charSequence != null ? charSequence.toString() : null;
        CharSequence charSequence2 = n.extras.getCharSequence(NotificationCompat.EXTRA_TEXT);
        String text = charSequence2 != null ? charSequence2.toString() : null;
        Integer parseMeters = Distance.INSTANCE.parseMeters(title);
        if (parseMeters == null) {
            return null;
        }
        int dist = parseMeters.intValue();
        HudDirection arrow = IconCapture.INSTANCE.classify(context, getSource(), n.getLargeIcon(), title + " | " + text);
        String source = getSource();
        if (arrow == null) {
            hudDirection = Keywords.INSTANCE.guess(text == null ? "" : text);
        } else {
            hudDirection = arrow;
        }
        return new NavUpdate(source, hudDirection, dist, text, null, null, 48, null);
    }
}

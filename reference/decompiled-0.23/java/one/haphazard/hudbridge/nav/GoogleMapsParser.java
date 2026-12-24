package one.haphazard.hudbridge.nav;

import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import one.haphazard.hudbridge.hud.HudDirection;
import one.haphazard.hudbridge.nav.MapsText;

/* compiled from: GoogleMapsParser.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0010"}, d2 = {"Lone/haphazard/hudbridge/nav/GoogleMapsParser;", "Lone/haphazard/hudbridge/nav/NavParser;", "<init>", "()V", "packageName", "", "getPackageName", "()Ljava/lang/String;", "source", "getSource", "parse", "Lone/haphazard/hudbridge/nav/NavUpdate;", "context", "Landroid/content/Context;", "sbn", "Landroid/service/notification/StatusBarNotification;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class GoogleMapsParser implements NavParser {
    private final String packageName = "com.google.android.apps.maps";
    private final String source = "maps";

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
        Bundle ex;
        CharSequence charSequence;
        String title;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        if (!sbn.isOngoing() || (charSequence = (ex = sbn.getNotification().extras).getCharSequence(NotificationCompat.EXTRA_TITLE)) == null || (title = charSequence.toString()) == null) {
            return null;
        }
        CharSequence charSequence2 = ex.getCharSequence(NotificationCompat.EXTRA_TEXT);
        String text = charSequence2 != null ? charSequence2.toString() : null;
        CharSequence charSequence3 = ex.getCharSequence(NotificationCompat.EXTRA_SUB_TEXT);
        String sub = charSequence3 != null ? charSequence3.toString() : null;
        MapsText.Title parsed = MapsText.INSTANCE.parseTitle(title, text);
        if (parsed == null) {
            return null;
        }
        HudDirection arrow = IconCapture.INSTANCE.classify(context, getSource(), sbn.getNotification().getLargeIcon(), title);
        String source = getSource();
        HudDirection guess = arrow == null ? Keywords.INSTANCE.guess(parsed.getInstruction()) : arrow;
        int distanceM = parsed.getDistanceM();
        String road = parsed.getRoad();
        Integer parseMeters = Distance.INSTANCE.parseMeters(sub);
        Integer parseSeconds = Eta.INSTANCE.parseSeconds(sub);
        return new NavUpdate(source, guess, distanceM, road, parseSeconds == null ? Eta.secondsUntilArrival$default(Eta.INSTANCE, sub, null, 2, null) : parseSeconds, parseMeters);
    }
}

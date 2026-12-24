package one.haphazard.hudbridge.nav;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MapsTrip.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0016R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lone/haphazard/hudbridge/nav/MapsTrip;", "", "<init>", "()V", "meters", "", "getMeters", "()Ljava/lang/Integer;", "setMeters", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "seconds", "getSeconds", "setSeconds", "at", "", "getAt", "()J", "setAt", "(J)V", "FRESH_MS", "apply", "Lone/haphazard/hudbridge/nav/NavUpdate;", "u", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MapsTrip {
    private static final long FRESH_MS = 180000;
    public static final MapsTrip INSTANCE = new MapsTrip();
    private static volatile long at;
    private static volatile Integer meters;
    private static volatile Integer seconds;

    private MapsTrip() {
    }

    public final Integer getMeters() {
        return meters;
    }

    public final void setMeters(Integer num) {
        meters = num;
    }

    public final Integer getSeconds() {
        return seconds;
    }

    public final void setSeconds(Integer num) {
        seconds = num;
    }

    public final long getAt() {
        return at;
    }

    public final void setAt(long j) {
        at = j;
    }

    public final NavUpdate apply(NavUpdate u) {
        Intrinsics.checkNotNullParameter(u, "u");
        if (!Intrinsics.areEqual(u.getSource(), "maps") || System.currentTimeMillis() - at > FRESH_MS) {
            return u;
        }
        Integer remainingMeters = u.getRemainingMeters();
        if (remainingMeters == null) {
            remainingMeters = meters;
        }
        Integer num = remainingMeters;
        Integer remainingSeconds = u.getRemainingSeconds();
        if (remainingSeconds == null) {
            remainingSeconds = seconds;
        }
        return NavUpdate.copy$default(u, null, null, 0, null, remainingSeconds, num, 15, null);
    }
}

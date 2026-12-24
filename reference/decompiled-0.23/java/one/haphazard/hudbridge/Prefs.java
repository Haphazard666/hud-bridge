package one.haphazard.hudbridge;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* compiled from: Prefs.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\tJ\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0007\u001a\u00020\bJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011J\u000e\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0011J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0018¨\u0006\u001a"}, d2 = {"Lone/haphazard/hudbridge/Prefs;", "", "<init>", "()V", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "cars", "", "", "setCar", "", "mac", DebugKt.DEBUG_PROPERTY_VALUE_ON, "", "roundaboutText", "setRoundaboutText", "v", "debugPics", "setDebugPics", "idleMin", "", "setIdleMin", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Prefs {
    public static final Prefs INSTANCE = new Prefs();

    private Prefs() {
    }

    private final SharedPreferences sp(Context c) {
        return c.getSharedPreferences("hud", 0);
    }

    public final Set<String> cars(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        Set<String> stringSet = sp(c).getStringSet("cars", SetsKt.emptySet());
        return stringSet == null ? SetsKt.emptySet() : stringSet;
    }

    public final void setCar(Context c, String mac, boolean on) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(mac, "mac");
        Set s = CollectionsKt.toMutableSet(cars(c));
        if (on) {
            s.add(mac);
        } else {
            s.remove(mac);
        }
        sp(c).edit().putStringSet("cars", s).apply();
    }

    public final boolean roundaboutText(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return sp(c).getBoolean("rbt_text", true);
    }

    public final void setRoundaboutText(Context c, boolean v) {
        Intrinsics.checkNotNullParameter(c, "c");
        sp(c).edit().putBoolean("rbt_text", v).apply();
    }

    public final boolean debugPics(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return sp(c).getBoolean("debug_pics", true);
    }

    public final void setDebugPics(Context c, boolean v) {
        Intrinsics.checkNotNullParameter(c, "c");
        sp(c).edit().putBoolean("debug_pics", v).apply();
    }

    public final int idleMin(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        return sp(c).getInt("idle_min", 5);
    }

    public final void setIdleMin(Context c, int v) {
        Intrinsics.checkNotNullParameter(c, "c");
        sp(c).edit().putInt("idle_min", v).apply();
    }
}

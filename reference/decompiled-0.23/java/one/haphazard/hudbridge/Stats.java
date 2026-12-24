package one.haphazard.hudbridge;

import android.content.Context;
import android.content.SharedPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Stats.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002¢\u0006\u0002\u0010\u0013J\u0015\u0010\u0014\u001a\n \u0010*\u0004\u0018\u00010\u00050\u0005H\u0002¢\u0006\u0002\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u000e\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u000bJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lone/haphazard/hudbridge/Stats;", "", "<init>", "()V", "day", "", "drives", "", "reads", "ok", "ms", "", "loaded", "", "sp", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "c", "Landroid/content/Context;", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "today", "()Ljava/lang/String;", "ensure", "", "flush", "drive", "reading", "found", "millis", "snapshot", "Lone/haphazard/hudbridge/Stats$Today;", "Today", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Stats {
    public static final Stats INSTANCE = new Stats();
    private static String day = "";
    private static int drives;
    private static boolean loaded;
    private static long ms;
    private static int ok;
    private static int reads;

    /* compiled from: Stats.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lone/haphazard/hudbridge/Stats$Today;", "", "drives", "", "reads", "ok", "avgMs", "<init>", "(IIII)V", "getDrives", "()I", "getReads", "getOk", "getAvgMs", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Today {
        private final int avgMs;
        private final int drives;
        private final int ok;
        private final int reads;

        public static /* synthetic */ Today copy$default(Today today, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = today.drives;
            }
            if ((i5 & 2) != 0) {
                i2 = today.reads;
            }
            if ((i5 & 4) != 0) {
                i3 = today.ok;
            }
            if ((i5 & 8) != 0) {
                i4 = today.avgMs;
            }
            return today.copy(i, i2, i3, i4);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDrives() {
            return this.drives;
        }

        /* renamed from: component2, reason: from getter */
        public final int getReads() {
            return this.reads;
        }

        /* renamed from: component3, reason: from getter */
        public final int getOk() {
            return this.ok;
        }

        /* renamed from: component4, reason: from getter */
        public final int getAvgMs() {
            return this.avgMs;
        }

        public final Today copy(int drives, int reads, int ok, int avgMs) {
            return new Today(drives, reads, ok, avgMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Today)) {
                return false;
            }
            Today today = (Today) other;
            return this.drives == today.drives && this.reads == today.reads && this.ok == today.ok && this.avgMs == today.avgMs;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.drives) * 31) + Integer.hashCode(this.reads)) * 31) + Integer.hashCode(this.ok)) * 31) + Integer.hashCode(this.avgMs);
        }

        public String toString() {
            return "Today(drives=" + this.drives + ", reads=" + this.reads + ", ok=" + this.ok + ", avgMs=" + this.avgMs + ")";
        }

        public Today(int drives, int reads, int ok, int avgMs) {
            this.drives = drives;
            this.reads = reads;
            this.ok = ok;
            this.avgMs = avgMs;
        }

        public final int getAvgMs() {
            return this.avgMs;
        }

        public final int getDrives() {
            return this.drives;
        }

        public final int getOk() {
            return this.ok;
        }

        public final int getReads() {
            return this.reads;
        }
    }

    private Stats() {
    }

    private final SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences("stats", 0);
    }

    private final String today() {
        return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
    }

    private final synchronized void ensure(Context c) {
        if (!loaded) {
            SharedPreferences s = sp(c);
            String string = s.getString("day", "");
            if (string == null) {
                string = "";
            }
            day = string;
            drives = s.getInt("drives", 0);
            reads = s.getInt("reads", 0);
            ok = s.getInt("ok", 0);
            ms = s.getLong("ms", 0L);
            loaded = true;
        }
        String t = today();
        if (!Intrinsics.areEqual(day, t)) {
            day = t;
            drives = 0;
            reads = 0;
            ok = 0;
            ms = 0L;
            flush(c);
        }
    }

    private final void flush(Context c) {
        sp(c).edit().putString("day", day).putInt("drives", drives).putInt("reads", reads).putInt("ok", ok).putLong("ms", ms).apply();
    }

    public final synchronized void drive(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        ensure(c);
        drives++;
        flush(c);
    }

    public final synchronized void reading(Context c, boolean found, long millis) {
        Intrinsics.checkNotNullParameter(c, "c");
        ensure(c);
        reads++;
        if (found) {
            ok++;
        }
        ms += millis;
        if (reads % 20 == 0) {
            flush(c);
        }
    }

    public final synchronized Today snapshot(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        ensure(c);
        return new Today(drives, reads, ok, reads == 0 ? 0 : (int) (ms / reads));
    }
}

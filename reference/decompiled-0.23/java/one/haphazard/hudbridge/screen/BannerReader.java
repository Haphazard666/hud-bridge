package one.haphazard.hudbridge.screen;

import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import one.haphazard.hudbridge.screen.BannerReader;

/* compiled from: BannerReader.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003*+,B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0007J2\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r0\u001bH\u0002J\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0011J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u001dJ \u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u001dJ\u001d\u0010%\u001a\u0004\u0018\u00010\u00072\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020#¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lone/haphazard/hudbridge/screen/BannerReader;", "", "<init>", "()V", "KM_UNIT_RATIO", "", "r", "", "p", "g", "b", "luma", "black", "", "ink", "white", "findBanner", "Lone/haphazard/hudbridge/screen/BannerReader$Banner;", "f", "Lone/haphazard/hudbridge/screen/Frame;", "statusBarH", "runs", "", "Lkotlin/ranges/IntRange;", "from", "to", "has", "Lkotlin/Function1;", "arrowBox", "Lone/haphazard/hudbridge/screen/BannerReader$Box;", "bn", "arrowMask", "", "box", "distanceLine", "Lone/haphazard/hudbridge/screen/BannerReader$DistanceLine;", "arrow", "meters", OptionalModuleUtils.OCR, "line", "(Ljava/lang/String;Lone/haphazard/hudbridge/screen/BannerReader$DistanceLine;)Ljava/lang/Integer;", "isWhite", "Banner", "Box", "DistanceLine", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class BannerReader {
    public static final BannerReader INSTANCE = new BannerReader();
    private static final float KM_UNIT_RATIO = 1.6f;

    private BannerReader() {
    }

    /* compiled from: BannerReader.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lone/haphazard/hudbridge/screen/BannerReader$Banner;", "", "top", "", "bottom", "<init>", "(II)V", "getTop", "()I", "getBottom", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Banner {
        private final int bottom;
        private final int top;

        public static /* synthetic */ Banner copy$default(Banner banner, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = banner.top;
            }
            if ((i3 & 2) != 0) {
                i2 = banner.bottom;
            }
            return banner.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getTop() {
            return this.top;
        }

        /* renamed from: component2, reason: from getter */
        public final int getBottom() {
            return this.bottom;
        }

        public final Banner copy(int top, int bottom) {
            return new Banner(top, bottom);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return this.top == banner.top && this.bottom == banner.bottom;
        }

        public int hashCode() {
            return (Integer.hashCode(this.top) * 31) + Integer.hashCode(this.bottom);
        }

        public String toString() {
            return "Banner(top=" + this.top + ", bottom=" + this.bottom + ")";
        }

        public Banner(int top, int bottom) {
            this.top = top;
            this.bottom = bottom;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getTop() {
            return this.top;
        }
    }

    /* compiled from: BannerReader.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0010\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\n¨\u0006\u001d"}, d2 = {"Lone/haphazard/hudbridge/screen/BannerReader$Box;", "", "x0", "", "y0", "x1", "y1", "<init>", "(IIII)V", "getX0", "()I", "getY0", "getX1", "getY1", "w", "getW", "h", "getH", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Box {
        private final int x0;
        private final int x1;
        private final int y0;
        private final int y1;

        public static /* synthetic */ Box copy$default(Box box, int i, int i2, int i3, int i4, int i5, Object obj) {
            if ((i5 & 1) != 0) {
                i = box.x0;
            }
            if ((i5 & 2) != 0) {
                i2 = box.y0;
            }
            if ((i5 & 4) != 0) {
                i3 = box.x1;
            }
            if ((i5 & 8) != 0) {
                i4 = box.y1;
            }
            return box.copy(i, i2, i3, i4);
        }

        /* renamed from: component1, reason: from getter */
        public final int getX0() {
            return this.x0;
        }

        /* renamed from: component2, reason: from getter */
        public final int getY0() {
            return this.y0;
        }

        /* renamed from: component3, reason: from getter */
        public final int getX1() {
            return this.x1;
        }

        /* renamed from: component4, reason: from getter */
        public final int getY1() {
            return this.y1;
        }

        public final Box copy(int x0, int y0, int x1, int y1) {
            return new Box(x0, y0, x1, y1);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Box)) {
                return false;
            }
            Box box = (Box) other;
            return this.x0 == box.x0 && this.y0 == box.y0 && this.x1 == box.x1 && this.y1 == box.y1;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.x0) * 31) + Integer.hashCode(this.y0)) * 31) + Integer.hashCode(this.x1)) * 31) + Integer.hashCode(this.y1);
        }

        public String toString() {
            return "Box(x0=" + this.x0 + ", y0=" + this.y0 + ", x1=" + this.x1 + ", y1=" + this.y1 + ")";
        }

        public Box(int x0, int y0, int x1, int y1) {
            this.x0 = x0;
            this.y0 = y0;
            this.x1 = x1;
            this.y1 = y1;
        }

        public final int getX0() {
            return this.x0;
        }

        public final int getX1() {
            return this.x1;
        }

        public final int getY0() {
            return this.y0;
        }

        public final int getY1() {
            return this.y1;
        }

        public final int getW() {
            return this.x1 - this.x0;
        }

        public final int getH() {
            return this.y1 - this.y0;
        }
    }

    /* compiled from: BannerReader.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\r¨\u0006\u001c"}, d2 = {"Lone/haphazard/hudbridge/screen/BannerReader$DistanceLine;", "", "number", "Lone/haphazard/hudbridge/screen/BannerReader$Box;", "hasDot", "", "unitRatio", "", "<init>", "(Lone/haphazard/hudbridge/screen/BannerReader$Box;ZF)V", "getNumber", "()Lone/haphazard/hudbridge/screen/BannerReader$Box;", "getHasDot", "()Z", "getUnitRatio", "()F", "km", "getKm", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DistanceLine {
        private final boolean hasDot;
        private final Box number;
        private final float unitRatio;

        public static /* synthetic */ DistanceLine copy$default(DistanceLine distanceLine, Box box, boolean z, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                box = distanceLine.number;
            }
            if ((i & 2) != 0) {
                z = distanceLine.hasDot;
            }
            if ((i & 4) != 0) {
                f = distanceLine.unitRatio;
            }
            return distanceLine.copy(box, z, f);
        }

        /* renamed from: component1, reason: from getter */
        public final Box getNumber() {
            return this.number;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getHasDot() {
            return this.hasDot;
        }

        /* renamed from: component3, reason: from getter */
        public final float getUnitRatio() {
            return this.unitRatio;
        }

        public final DistanceLine copy(Box number, boolean hasDot, float unitRatio) {
            Intrinsics.checkNotNullParameter(number, "number");
            return new DistanceLine(number, hasDot, unitRatio);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DistanceLine)) {
                return false;
            }
            DistanceLine distanceLine = (DistanceLine) other;
            return Intrinsics.areEqual(this.number, distanceLine.number) && this.hasDot == distanceLine.hasDot && Float.compare(this.unitRatio, distanceLine.unitRatio) == 0;
        }

        public int hashCode() {
            return (((this.number.hashCode() * 31) + Boolean.hashCode(this.hasDot)) * 31) + Float.hashCode(this.unitRatio);
        }

        public String toString() {
            return "DistanceLine(number=" + this.number + ", hasDot=" + this.hasDot + ", unitRatio=" + this.unitRatio + ")";
        }

        public DistanceLine(Box number, boolean hasDot, float unitRatio) {
            Intrinsics.checkNotNullParameter(number, "number");
            this.number = number;
            this.hasDot = hasDot;
            this.unitRatio = unitRatio;
        }

        public final boolean getHasDot() {
            return this.hasDot;
        }

        public final Box getNumber() {
            return this.number;
        }

        public final float getUnitRatio() {
            return this.unitRatio;
        }

        public final boolean getKm() {
            return this.hasDot || this.unitRatio > BannerReader.KM_UNIT_RATIO;
        }
    }

    private final int r(int p) {
        return (p >> 16) & 255;
    }

    private final int g(int p) {
        return (p >> 8) & 255;
    }

    private final int b(int p) {
        return p & 255;
    }

    private final int luma(int p) {
        return (((r(p) * 3) + (g(p) * 6)) + b(p)) / 10;
    }

    private final boolean black(int p) {
        return r(p) < 20 && g(p) < 20 && b(p) < 20;
    }

    private final boolean ink(int p) {
        return luma(p) > 60;
    }

    private final boolean white(int p) {
        return luma(p) > 140 && Math.max(r(p), Math.max(g(p), b(p))) - Math.min(r(p), Math.min(g(p), b(p))) < 50;
    }

    public final Banner findBanner(Frame f, int statusBarH) {
        Intrinsics.checkNotNullParameter(f, "f");
        int xl = f.getW() / 100;
        int xr = (f.getW() - 1) - (f.getW() / 100);
        int minH = (f.getH() * 5) / 100;
        int maxH = (f.getH() * 20) / 100;
        int y = RangesKt.coerceIn(statusBarH, 0, f.getH() - 1);
        int limit = Math.min(f.getRows(), (f.getH() * 40) / 100);
        while (y < limit) {
            if (black(f.at(xl, y)) && black(f.at(xr, y))) {
                int top = y;
                while (y < limit && black(f.at(xl, y)) && black(f.at(xr, y))) {
                    y++;
                }
                int i = y - top;
                if ((minH <= i && i <= maxH) && y < limit) {
                    return new Banner(top, y);
                }
            } else {
                y++;
            }
        }
        return null;
    }

    private final List<IntRange> runs(int from, int to, Function1<? super Integer, Boolean> has) {
        ArrayList out = new ArrayList();
        int s = -1;
        for (int i = from; i < to; i++) {
            boolean on = has.invoke(Integer.valueOf(i)).booleanValue();
            if (on && s < 0) {
                s = i;
            }
            if (!on && s >= 0) {
                out.add(RangesKt.until(s, i));
                s = -1;
            }
        }
        if (s >= 0) {
            out.add(RangesKt.until(s, to));
        }
        return out;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean arrowBox$lambda$1(Banner $bn, Frame $f, int x) {
        Iterable $this$any$iv = RangesKt.until($bn.getTop(), $bn.getBottom());
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        Iterator it = $this$any$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            if (INSTANCE.ink($f.at(x, element$iv))) {
                return true;
            }
        }
        return false;
    }

    public final Box arrowBox(final Frame f, final Banner bn) {
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(bn, "bn");
        List cols = runs(0, f.getW() / 2, new Function1() { // from class: one.haphazard.hudbridge.screen.BannerReader$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean arrowBox$lambda$1;
                arrowBox$lambda$1 = BannerReader.arrowBox$lambda$1(BannerReader.Banner.this, f, ((Integer) obj).intValue());
                return Boolean.valueOf(arrowBox$lambda$1);
            }
        });
        if (cols.isEmpty() || cols.get(0).getFirst() > (f.getW() * 14) / 100) {
            return null;
        }
        int gap = (f.getW() * 3) / 100;
        final Ref.IntRef x1 = new Ref.IntRef();
        x1.element = cols.get(0).getLast() + 1;
        int size = cols.size();
        for (int i = 1; i < size && cols.get(i).getFirst() - x1.element < gap; i++) {
            x1.element = cols.get(i).getLast() + 1;
        }
        final int x0 = cols.get(0).getFirst();
        List rows = runs(bn.getTop(), bn.getBottom(), new Function1() { // from class: one.haphazard.hudbridge.screen.BannerReader$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean arrowBox$lambda$3;
                arrowBox$lambda$3 = BannerReader.arrowBox$lambda$3(x0, x1, f, ((Integer) obj).intValue());
                return Boolean.valueOf(arrowBox$lambda$3);
            }
        });
        if (rows.isEmpty()) {
            return null;
        }
        Box box = new Box(x0, ((IntRange) CollectionsKt.first(rows)).getFirst(), x1.element, ((IntRange) CollectionsKt.last(rows)).getLast() + 1);
        if (box.getW() < (f.getW() * 3) / 100 || box.getH() < (f.getW() * 3) / 100) {
            return null;
        }
        return box;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean arrowBox$lambda$3(int $x0, Ref.IntRef $x1, Frame $f, int y) {
        Iterable $this$any$iv = RangesKt.until($x0, $x1.element);
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        Iterator it = $this$any$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            if (INSTANCE.ink($f.at(element$iv, y))) {
                return true;
            }
        }
        return false;
    }

    public final String arrowMask(Frame f, Box box) {
        Frame f2 = f;
        Intrinsics.checkNotNullParameter(f2, "f");
        Intrinsics.checkNotNullParameter(box, "box");
        int n = 16;
        int s = Math.max(box.getW(), box.getH());
        int ox = box.getX0() - ((s - box.getW()) / 2);
        int oy = box.getY0() - ((s - box.getH()) / 2);
        StringBuilder sb = new StringBuilder(64);
        int nib = 0;
        int bits = 0;
        int j = 0;
        while (j < n) {
            int i = 0;
            while (i < n) {
                int on = 0;
                int tot = 0;
                int y = ((j * s) / n) + oy;
                int i2 = (((j + 1) * s) / n) + oy;
                while (y < i2) {
                    int x = ox + ((i * s) / n);
                    int i3 = ox + (((i + 1) * s) / n);
                    int x2 = n;
                    int n2 = x;
                    while (n2 < i3) {
                        tot++;
                        if (n2 >= 0 && n2 < f.getW()) {
                            if (y >= 0 && y < f.getRows()) {
                                if (ink(f2.at(n2, y))) {
                                    on++;
                                }
                                n2++;
                                f2 = f;
                            }
                        }
                        n2++;
                        f2 = f;
                    }
                    y++;
                    f2 = f;
                    n = x2;
                }
                int n3 = n;
                int n4 = nib << 1;
                int nib2 = n4 | ((tot <= 0 || on * 2 < tot) ? 0 : 1);
                bits++;
                if (bits == 4) {
                    sb.append(Integer.toHexString(nib2));
                    nib = 0;
                    bits = 0;
                } else {
                    nib = nib2;
                }
                i++;
                f2 = f;
                n = n3;
            }
            j++;
            f2 = f;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01ed A[LOOP:2: B:37:0x00e2->B:73:0x01ed, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01ea A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final one.haphazard.hudbridge.screen.BannerReader.DistanceLine distanceLine(final one.haphazard.hudbridge.screen.Frame r35, one.haphazard.hudbridge.screen.BannerReader.Banner r36, one.haphazard.hudbridge.screen.BannerReader.Box r37) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.BannerReader.distanceLine(one.haphazard.hudbridge.screen.Frame, one.haphazard.hudbridge.screen.BannerReader$Banner, one.haphazard.hudbridge.screen.BannerReader$Box):one.haphazard.hudbridge.screen.BannerReader$DistanceLine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean distanceLine$lambda$5(int $xs, Frame $f, int y) {
        Iterable $this$any$iv = RangesKt.until($xs, $f.getW());
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        Iterator it = $this$any$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            if (INSTANCE.white($f.at(element$iv, y))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean distanceLine$lambda$8(IntRange $band, Frame $f, int x) {
        IntRange $this$any$iv = $band;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        Iterator it = $this$any$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            if (INSTANCE.white($f.at(x, element$iv))) {
                return true;
            }
        }
        return false;
    }

    public final Integer meters(String ocr, DistanceLine line) {
        Intrinsics.checkNotNullParameter(ocr, "ocr");
        Intrinsics.checkNotNullParameter(line, "line");
        String $this$filterTo$iv$iv = ocr;
        Appendable destination$iv$iv = new StringBuilder();
        int length = $this$filterTo$iv$iv.length();
        for (int index$iv$iv = 0; index$iv$iv < length; index$iv$iv++) {
            char element$iv$iv = $this$filterTo$iv$iv.charAt(index$iv$iv);
            if (Character.isDigit(element$iv$iv)) {
                destination$iv$iv.append(element$iv$iv);
            }
        }
        String digits = ((StringBuilder) destination$iv$iv).toString();
        Intrinsics.checkNotNullExpressionValue(digits, "toString(...)");
        if ((digits.length() == 0) || digits.length() > 4) {
            return null;
        }
        int n = Integer.parseInt(digits);
        if (line.getHasDot() && digits.length() >= 2) {
            return Integer.valueOf(n * 100);
        }
        if (line.getHasDot()) {
            return null;
        }
        if (line.getKm()) {
            if (1 <= n && n < 1000) {
                return Integer.valueOf(n * 1000);
            }
            return null;
        }
        if (n >= 0 && n < 2001) {
            return Integer.valueOf(n);
        }
        return null;
    }

    public final boolean isWhite(int p) {
        return white(p);
    }
}

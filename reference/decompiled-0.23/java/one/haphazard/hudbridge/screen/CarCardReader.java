package one.haphazard.hudbridge.screen;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import one.haphazard.hudbridge.hud.HudDirection;
import one.haphazard.hudbridge.nav.IconCapture;
import one.haphazard.hudbridge.nav.IconTable;
import one.haphazard.hudbridge.screen.BannerReader;

/* compiled from: CarCardReader.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001*B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J2\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00052\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0012H\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018J\u0015\u0010\u001e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0002\u0010 J\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\u0005J\u0010\u0010)\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u0018R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00050\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R-\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u001c0$0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&¨\u0006+"}, d2 = {"Lone/haphazard/hudbridge/screen/CarCardReader;", "", "<init>", "()V", "r", "", "p", "g", "b", "black", "", "ink", "runs", "", "Lkotlin/ranges/IntRange;", "from", "to", "has", "Lkotlin/Function1;", "read", "Lone/haphazard/hudbridge/screen/CarCardReader$Layout;", "f", "Lone/haphazard/hudbridge/screen/Frame;", "normalise", "", "hash", "carTable", "", "Lone/haphazard/hudbridge/hud/HudDirection;", "ringExit", "exitNumber", "mask", "(Ljava/lang/String;)Ljava/lang/Integer;", "arrowForExit", "n", "shapes", "Lkotlin/Pair;", "getShapes", "()Ljava/util/List;", "shapes$delegate", "Lkotlin/Lazy;", "direction", "Layout", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CarCardReader {
    public static final CarCardReader INSTANCE = new CarCardReader();
    private static final Map<String, HudDirection> carTable = MapsKt.mapOf(TuplesKt.to("0010001800fc07fe0fbc1c183810300070006000600060006000600060006000", HudDirection.RIGHT), TuplesKt.to("0018003c01fe07fe0ffe1e383810300070007000700070007000700070006000", HudDirection.RIGHT), TuplesKt.to("080018003f007fe03cf81818080c000e00060006000600060006000600060006", HudDirection.LEFT), TuplesKt.to("18003c007f807fe03ff01c38081c000e000e0006000600060006000600060006", HudDirection.LEFT), TuplesKt.to("00f008f818f818f819f81b981f001e001c001c00180018001800180018001800", HudDirection.SLIGHT_RIGHT), TuplesKt.to("00f818f818f81cf81df81f881f001e001c001c001c001c001c001c001c001800", HudDirection.SLIGHT_RIGHT), TuplesKt.to("01e007f8073c0e0c0c0e0c060c060c060c060c060c060c063f063f061e060c00", HudDirection.UTURN_LEFT), TuplesKt.to("01f003f807bc0e0e0e0e0e0e0e0e0e0e0e0e0e0e0e0e1e0e7f0e3f0e1e0e0c06", HudDirection.UTURN_LEFT), TuplesKt.to("0000007801fe1bce3b877f03ff037b033b8719fe00fc00300030003000300000", HudDirection.ROUNDABOUT_LEFT), TuplesKt.to("00001f003f8861ccc0fec0ffc0ffc0fe61cc7fc83f800e000e000e000c000000", HudDirection.ROUNDABOUT_RIGHT), TuplesKt.to("00003f007f88e1dcc0fec0ffc0ffc0dee1dc7f883f001c001c001c000c000000", HudDirection.ROUNDABOUT_RIGHT), TuplesKt.to("0100038007c007c0018007e00ee00830083008300c700fe003c0018001800180", HudDirection.ROUNDABOUT_CONTINUE), TuplesKt.to("018003c003c007e0018003e006f00c30083008300c3007f003c0018001800180", HudDirection.ROUNDABOUT_CONTINUE), TuplesKt.to("01e003f807fc0e1c0c0c0c0c0c0c0e1c0f3c0ff80c403f003f003e001e000c00", HudDirection.ROUNDABOUT_UTURN), TuplesKt.to("03e007f80ffc0e1c1c0e1c0e1c0c1c1c1f381ff01de07f007f003e001c001800", HudDirection.ROUNDABOUT_UTURN), TuplesKt.to("01c00ff01ff83c183004618663c2e2c7e1c7e18763c773ce380e3e3c1ff00600", HudDirection.ROUNDABOUT_ENTER), TuplesKt.to("07c00ff01ff03c3830046006c382c387c187c187e187e18e700e3c3c3e380e00", HudDirection.ROUNDABOUT_ENTER), TuplesKt.to("07c00ff01ff03c3830046006c3c2c6c7c0c7c187e387e3ce700e3c3c3e380e00", HudDirection.ROUNDABOUT_ENTER), TuplesKt.to("03c00ff01c383e7c2e74718e71ce71ce2e743e743e7c19980ff003e001c00180", HudDirection.FINISH));
    private static final Map<String, Integer> ringExit = MapsKt.mapOf(TuplesKt.to("07c00ff01ff03c3830046006c382c387c187c187e187e18e700e3c3c3e380e00", 1), TuplesKt.to("07c00ff01ff03c3830046006c3c2c6c7c0c7c187e387e3ce700e3c3c3e380e00", 2), TuplesKt.to("01c00ff01ff83c183004618663c2e2c7e1c7e18763c773ce380e3e3c1ff00600", 2));

    /* renamed from: shapes$delegate, reason: from kotlin metadata */
    private static final Lazy shapes = LazyKt.lazy(new Function0() { // from class: one.haphazard.hudbridge.screen.CarCardReader$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            List shapes_delegate$lambda$14;
            shapes_delegate$lambda$14 = CarCardReader.shapes_delegate$lambda$14();
            return shapes_delegate$lambda$14;
        }
    });

    private CarCardReader() {
    }

    /* compiled from: CarCardReader.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\u001b\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\u0007HÆ\u0003JS\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\nHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R#\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006 "}, d2 = {"Lone/haphazard/hudbridge/screen/CarCardReader$Layout;", "", "card", "Lone/haphazard/hudbridge/screen/BannerReader$Box;", "arrow", "text", "moreLines", "", "groups", "Lkotlin/Pair;", "", "<init>", "(Lone/haphazard/hudbridge/screen/BannerReader$Box;Lone/haphazard/hudbridge/screen/BannerReader$Box;Lone/haphazard/hudbridge/screen/BannerReader$Box;Ljava/util/List;Ljava/util/List;)V", "getCard", "()Lone/haphazard/hudbridge/screen/BannerReader$Box;", "getArrow", "getText", "getMoreLines", "()Ljava/util/List;", "getGroups", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Layout {
        private final BannerReader.Box arrow;
        private final BannerReader.Box card;
        private final List<Pair<BannerReader.Box, Integer>> groups;
        private final List<BannerReader.Box> moreLines;
        private final BannerReader.Box text;

        public static /* synthetic */ Layout copy$default(Layout layout, BannerReader.Box box, BannerReader.Box box2, BannerReader.Box box3, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                box = layout.card;
            }
            if ((i & 2) != 0) {
                box2 = layout.arrow;
            }
            BannerReader.Box box4 = box2;
            if ((i & 4) != 0) {
                box3 = layout.text;
            }
            BannerReader.Box box5 = box3;
            if ((i & 8) != 0) {
                list = layout.moreLines;
            }
            List list3 = list;
            if ((i & 16) != 0) {
                list2 = layout.groups;
            }
            return layout.copy(box, box4, box5, list3, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final BannerReader.Box getCard() {
            return this.card;
        }

        /* renamed from: component2, reason: from getter */
        public final BannerReader.Box getArrow() {
            return this.arrow;
        }

        /* renamed from: component3, reason: from getter */
        public final BannerReader.Box getText() {
            return this.text;
        }

        public final List<BannerReader.Box> component4() {
            return this.moreLines;
        }

        public final List<Pair<BannerReader.Box, Integer>> component5() {
            return this.groups;
        }

        public final Layout copy(BannerReader.Box card, BannerReader.Box arrow, BannerReader.Box text, List<BannerReader.Box> moreLines, List<Pair<BannerReader.Box, Integer>> groups) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(arrow, "arrow");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(moreLines, "moreLines");
            Intrinsics.checkNotNullParameter(groups, "groups");
            return new Layout(card, arrow, text, moreLines, groups);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Layout)) {
                return false;
            }
            Layout layout = (Layout) other;
            return Intrinsics.areEqual(this.card, layout.card) && Intrinsics.areEqual(this.arrow, layout.arrow) && Intrinsics.areEqual(this.text, layout.text) && Intrinsics.areEqual(this.moreLines, layout.moreLines) && Intrinsics.areEqual(this.groups, layout.groups);
        }

        public int hashCode() {
            return (((((((this.card.hashCode() * 31) + this.arrow.hashCode()) * 31) + this.text.hashCode()) * 31) + this.moreLines.hashCode()) * 31) + this.groups.hashCode();
        }

        public String toString() {
            return "Layout(card=" + this.card + ", arrow=" + this.arrow + ", text=" + this.text + ", moreLines=" + this.moreLines + ", groups=" + this.groups + ")";
        }

        public Layout(BannerReader.Box card, BannerReader.Box arrow, BannerReader.Box text, List<BannerReader.Box> moreLines, List<Pair<BannerReader.Box, Integer>> groups) {
            Intrinsics.checkNotNullParameter(card, "card");
            Intrinsics.checkNotNullParameter(arrow, "arrow");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(moreLines, "moreLines");
            Intrinsics.checkNotNullParameter(groups, "groups");
            this.card = card;
            this.arrow = arrow;
            this.text = text;
            this.moreLines = moreLines;
            this.groups = groups;
        }

        public final BannerReader.Box getArrow() {
            return this.arrow;
        }

        public final BannerReader.Box getCard() {
            return this.card;
        }

        public final BannerReader.Box getText() {
            return this.text;
        }

        public final List<Pair<BannerReader.Box, Integer>> getGroups() {
            return this.groups;
        }

        public final List<BannerReader.Box> getMoreLines() {
            return this.moreLines;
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

    private final boolean black(int p) {
        return r(p) < 20 && g(p) < 20 && b(p) < 20;
    }

    private final boolean ink(int p) {
        return (((r(p) * 3) + (g(p) * 6)) + b(p)) / 10 > 60;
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

    /* JADX WARN: Removed duplicated region for block: B:133:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0340 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final one.haphazard.hudbridge.screen.CarCardReader.Layout read(one.haphazard.hudbridge.screen.Frame r43) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.CarCardReader.read(one.haphazard.hudbridge.screen.Frame):one.haphazard.hudbridge.screen.CarCardReader$Layout");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean read$lambda$1(int $x0, int $x1, Frame $f, int y) {
        Iterable $this$any$iv = RangesKt.until($x0, $x1);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean read$lambda$4(IntRange $band, Frame $f, int x) {
        IntRange $this$any$iv = $band;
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

    private static final BannerReader.Box read$boxOf(IntRange band, final Frame $f, final IntRange xr) {
        List rows = INSTANCE.runs(band.getFirst(), band.getLast() + 1, new Function1() { // from class: one.haphazard.hudbridge.screen.CarCardReader$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean read$boxOf$lambda$6;
                read$boxOf$lambda$6 = CarCardReader.read$boxOf$lambda$6(IntRange.this, $f, ((Integer) obj).intValue());
                return Boolean.valueOf(read$boxOf$lambda$6);
            }
        });
        if (rows.isEmpty()) {
            return null;
        }
        return new BannerReader.Box(xr.getFirst(), ((IntRange) CollectionsKt.first(rows)).getFirst(), xr.getLast() + 1, ((IntRange) CollectionsKt.last(rows)).getLast() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean read$boxOf$lambda$6(IntRange $xr, Frame $f, int y) {
        IntRange $this$any$iv = $xr;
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

    public final String normalise(String hash) {
        Intrinsics.checkNotNullParameter(hash, "hash");
        int minX = 16;
        int minY = 16;
        int maxX = -1;
        int maxY = -1;
        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {
                if (normalise$bit(hash, 16, x, y) == 1) {
                    minX = Math.min(minX, x);
                    maxX = Math.max(maxX, x);
                    minY = Math.min(minY, y);
                    maxY = Math.max(maxY, y);
                }
            }
        }
        if (maxX < 0) {
            return hash;
        }
        int w = (maxX - minX) + 1;
        int h = (maxY - minY) + 1;
        int s = Math.max(w, h);
        double ox = minX - ((s - w) / 2.0d);
        double oy = minY - ((s - h) / 2.0d);
        StringBuilder sb = new StringBuilder(64);
        int nib = 0;
        int bits = 0;
        for (int j = 0; j < 16; j++) {
            int i = 0;
            while (i < 16) {
                int maxX2 = maxX;
                int maxY2 = maxY;
                int w2 = w;
                int bits2 = bits;
                int sx = (int) ((((i + 0.5d) * s) / 16) + ox);
                int h2 = h;
                int sy = (int) ((((j + 0.5d) * s) / 16) + oy);
                int i2 = nib << 1;
                int i3 = 0;
                if (sx >= 0 && sx < 16) {
                    if (sy >= 0 && sy < 16) {
                        i3 = normalise$bit(hash, 16, sx, sy);
                    }
                }
                nib = i2 | i3;
                bits = bits2 + 1;
                if (bits == 4) {
                    sb.append(Integer.toHexString(nib));
                    nib = 0;
                    bits = 0;
                }
                i++;
                maxX = maxX2;
                maxY = maxY2;
                h = h2;
                w = w2;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    private static final int normalise$bit(String $hash, int n, int x, int y) {
        return (CharsKt.digitToInt($hash.charAt(((y * n) + x) / 4), 16) >> (3 - (((y * n) + x) % 4))) & 1;
    }

    public final Integer exitNumber(String mask) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(mask, "mask");
        Integer num = ringExit.get(mask);
        if (num != null) {
            return num;
        }
        Iterable $this$map$iv = ringExit.entrySet();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it = (Map.Entry) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(Integer.valueOf(IconCapture.INSTANCE.hamming((String) it.getKey(), mask)), it.getValue()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Pair it2 = (Pair) element$iv$iv;
            if (((Number) it2.getFirst()).intValue() <= 8) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv2;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Pair it3 = (Pair) minElem$iv;
                int minValue$iv = ((Number) it3.getFirst()).intValue();
                do {
                    Object e$iv = iterator$iv.next();
                    Pair it4 = (Pair) e$iv;
                    int v$iv = ((Number) it4.getFirst()).intValue();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Pair pair = (Pair) minElem$iv;
        if (pair != null) {
            return (Integer) pair.getSecond();
        }
        return null;
    }

    public final HudDirection arrowForExit(int n) {
        switch (n) {
            case 1:
                return HudDirection.ROUNDABOUT_RIGHT;
            case 2:
                return HudDirection.ROUNDABOUT_CONTINUE;
            case 3:
                return HudDirection.ROUNDABOUT_LEFT;
            default:
                return HudDirection.ROUNDABOUT_UTURN;
        }
    }

    private final List<Pair<String, HudDirection>> getShapes() {
        return (List) shapes.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List shapes_delegate$lambda$14() {
        Map $this$map$iv = IconTable.INSTANCE.getWazeEntries();
        Collection destination$iv$iv = new ArrayList($this$map$iv.size());
        for (Map.Entry item$iv$iv : $this$map$iv.entrySet()) {
            destination$iv$iv.add(TuplesKt.to(INSTANCE.normalise(item$iv$iv.getKey()), item$iv$iv.getValue()));
        }
        return (List) destination$iv$iv;
    }

    public final HudDirection direction(String mask) {
        Object minElem$iv;
        Object element$iv;
        Intrinsics.checkNotNullParameter(mask, "mask");
        HudDirection it = carTable.get(mask);
        if (it != null) {
            return it;
        }
        Map $this$map$iv = carTable;
        Collection destination$iv$iv = new ArrayList($this$map$iv.size());
        for (Map.Entry item$iv$iv : $this$map$iv.entrySet()) {
            destination$iv$iv.add(TuplesKt.to(Integer.valueOf(IconCapture.INSTANCE.hamming(item$iv$iv.getKey(), mask)), item$iv$iv.getValue()));
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                int minValue$iv = ((Number) ((Pair) minElem$iv).getFirst()).intValue();
                do {
                    Object e$iv = iterator$iv.next();
                    int v$iv = ((Number) ((Pair) e$iv).getFirst()).intValue();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Pair own = (Pair) minElem$iv;
        if (own != null && ((Number) own.getFirst()).intValue() <= 26) {
            return (HudDirection) own.getSecond();
        }
        Iterable<Pair> $this$map$iv2 = getShapes();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Pair it2 : $this$map$iv2) {
            destination$iv$iv2.add(TuplesKt.to(Integer.valueOf(IconCapture.INSTANCE.hamming((String) it2.getFirst(), mask)), it2.getSecond()));
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv2;
        List ranked = CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: one.haphazard.hudbridge.screen.CarCardReader$direction$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                Pair it3 = (Pair) t;
                Integer num = (Integer) it3.getFirst();
                Pair it4 = (Pair) t2;
                return ComparisonsKt.compareValues(num, (Integer) it4.getFirst());
            }
        });
        Pair best = (Pair) CollectionsKt.firstOrNull(ranked);
        if (best == null) {
            return null;
        }
        List $this$firstOrNull$iv = ranked;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            if (((Pair) element$iv).getSecond() != best.getSecond()) {
                break;
            }
        }
        Pair runnerUp = (Pair) element$iv;
        if (((Number) best.getFirst()).intValue() > 48) {
            return null;
        }
        if (runnerUp == null || ((Number) runnerUp.getFirst()).intValue() - ((Number) best.getFirst()).intValue() >= 12) {
            return (HudDirection) best.getSecond();
        }
        return null;
    }
}

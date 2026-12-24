package one.haphazard.hudbridge.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import one.haphazard.hudbridge.hud.HudDirection;

/* compiled from: Ui.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190\u0018\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0007H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0014J8\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020\u0019H\u0002R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lone/haphazard/hudbridge/ui/ArrowView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "v", "Lone/haphazard/hudbridge/hud/HudDirection;", "dir", "getDir", "()Lone/haphazard/hudbridge/hud/HudDirection;", "setDir", "(Lone/haphazard/hudbridge/hud/HudDirection;)V", "", "color", "getColor", "()I", "setColor", "(I)V", "line", "Landroid/graphics/Paint;", "fill", "poly", "", "Lkotlin/Pair;", "", "d", "onDraw", "", "c", "Landroid/graphics/Canvas;", "head", "tx", "ty", "ux", "uy", "s", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ArrowView extends View {
    private int color;
    private HudDirection dir;
    private final Paint fill;
    private final Paint line;

    /* compiled from: Ui.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HudDirection.values().length];
            try {
                iArr[HudDirection.STRAIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[HudDirection.UNKNOWN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[HudDirection.PARKING.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[HudDirection.TOLL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[HudDirection.TUNNEL.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[HudDirection.LEFT.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[HudDirection.RIGHT.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[HudDirection.SLIGHT_LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[HudDirection.SLIGHT_RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[HudDirection.SHARP_LEFT.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[HudDirection.SHARP_RIGHT.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[HudDirection.UTURN_LEFT.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                iArr[HudDirection.UTURN_RIGHT.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrowView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.color = C.TEXT;
        Paint $this$line_u24lambda_u240 = new Paint(1);
        $this$line_u24lambda_u240.setStyle(Paint.Style.STROKE);
        $this$line_u24lambda_u240.setStrokeCap(Paint.Cap.ROUND);
        $this$line_u24lambda_u240.setStrokeJoin(Paint.Join.ROUND);
        this.line = $this$line_u24lambda_u240;
        Paint $this$fill_u24lambda_u241 = new Paint(1);
        $this$fill_u24lambda_u241.setStyle(Paint.Style.FILL);
        this.fill = $this$fill_u24lambda_u241;
    }

    public final HudDirection getDir() {
        return this.dir;
    }

    public final void setDir(HudDirection v) {
        this.dir = v;
        invalidate();
    }

    public final int getColor() {
        return this.color;
    }

    public final void setColor(int v) {
        this.color = v;
        invalidate();
    }

    private final List<Pair<Float, Float>> poly(HudDirection d) {
        int i = WhenMappings.$EnumSwitchMapping$0[d.ordinal()];
        Float valueOf = Float.valueOf(70.0f);
        Float valueOf2 = Float.valueOf(44.0f);
        Float valueOf3 = Float.valueOf(66.0f);
        Float valueOf4 = Float.valueOf(112.0f);
        Float valueOf5 = Float.valueOf(90.0f);
        Float valueOf6 = Float.valueOf(120.0f);
        Float valueOf7 = Float.valueOf(50.0f);
        Float valueOf8 = Float.valueOf(110.0f);
        Float valueOf9 = Float.valueOf(150.0f);
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(80.0f), valueOf9), TuplesKt.to(Float.valueOf(80.0f), valueOf2)});
            case 6:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(valueOf6, valueOf9), TuplesKt.to(valueOf6, valueOf5), TuplesKt.to(valueOf2, valueOf5)});
            case 7:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(40.0f), valueOf9), TuplesKt.to(Float.valueOf(40.0f), valueOf5), TuplesKt.to(Float.valueOf(116.0f), valueOf5)});
            case 8:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(100.0f), valueOf9), TuplesKt.to(Float.valueOf(100.0f), valueOf8), TuplesKt.to(valueOf7, valueOf7)});
            case 9:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(60.0f), valueOf9), TuplesKt.to(Float.valueOf(60.0f), valueOf8), TuplesKt.to(valueOf8, valueOf7)});
            case 10:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(valueOf8, valueOf9), TuplesKt.to(valueOf8, valueOf), TuplesKt.to(Float.valueOf(52.0f), valueOf6)});
            case 11:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(valueOf7, valueOf9), TuplesKt.to(valueOf7, valueOf), TuplesKt.to(Float.valueOf(108.0f), valueOf6)});
            case 12:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(valueOf4, valueOf9), TuplesKt.to(valueOf4, valueOf3), TuplesKt.to(Float.valueOf(56.0f), valueOf3), TuplesKt.to(Float.valueOf(56.0f), valueOf4)});
            case 13:
                return CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Float.valueOf(48.0f), valueOf9), TuplesKt.to(Float.valueOf(48.0f), valueOf3), TuplesKt.to(Float.valueOf(104.0f), valueOf3), TuplesKt.to(Float.valueOf(104.0f), valueOf4)});
            default:
                return null;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas c) {
        float len;
        Intrinsics.checkNotNullParameter(c, "c");
        HudDirection d = this.dir;
        if (d == null) {
            return;
        }
        float s = Math.min(getWidth(), getHeight()) / 160.0f;
        this.line.setColor(this.color);
        this.fill.setColor(this.color);
        this.line.setStrokeWidth(16.0f * s);
        if (StringsKt.startsWith$default(d.name(), "ROUNDABOUT", false, 2, (Object) null)) {
            c.drawCircle(s * 80.0f, 88.0f * s, s * 30.0f, this.line);
            c.drawLine(s * 80.0f, s * 152.0f, s * 80.0f, s * 118.0f, this.line);
            c.drawLine(s * 80.0f, s * 58.0f, s * 80.0f, s * 30.0f, this.line);
            head(c, s * 80.0f, s * 14.0f, 0.0f, -1.0f, s);
            return;
        }
        if (d == HudDirection.FINISH) {
            float sz = s * 26.0f;
            for (int r = 0; r < 3; r++) {
                for (int q = 0; q < 3; q++) {
                    if ((r + q) % 2 == 0) {
                        c.drawRect((s * 20.0f) + (q * sz * 1.7f), (s * 20.0f) + (r * sz * 1.7f), (s * 20.0f) + (q * sz * 1.7f) + (sz * 1.7f), (20.0f * s) + (r * sz * 1.7f) + (1.7f * sz), this.fill);
                    }
                }
            }
            return;
        }
        List pts = poly(d);
        if (pts == null) {
            return;
        }
        Path path = new Path();
        int i = 0;
        for (Object item$iv : pts) {
            int index$iv = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair p = (Pair) item$iv;
            if (i == 0) {
                path.moveTo(((Number) p.getFirst()).floatValue() * s, ((Number) p.getSecond()).floatValue() * s);
            } else {
                path.lineTo(((Number) p.getFirst()).floatValue() * s, ((Number) p.getSecond()).floatValue() * s);
            }
            i = index$iv;
        }
        Pair pair = (Pair) CollectionsKt.last(pts);
        float ex = ((Number) pair.component1()).floatValue();
        float ey = ((Number) pair.component2()).floatValue();
        Pair<Float, Float> pair2 = pts.get(pts.size() - 2);
        float bx = pair2.component1().floatValue();
        float by = pair2.component2().floatValue();
        float dx = ex - bx;
        float dy = ey - by;
        float len2 = (float) Math.hypot(dx, dy);
        float ux = dx / len2;
        float uy = dy / len2;
        Path shaft = new Path();
        List $this$forEachIndexed$iv = pts;
        int $i$f$forEachIndexed = 0;
        int index$iv2 = 0;
        for (Object item$iv2 : $this$forEachIndexed$iv) {
            int index$iv3 = index$iv2 + 1;
            if (index$iv2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Pair p2 = (Pair) item$iv2;
            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
            float x = index$iv2 == pts.size() + (-1) ? ex - (ux * 18.0f) : ((Number) p2.getFirst()).floatValue();
            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
            int $i$f$forEachIndexed3 = pts.size() - 1;
            float y = index$iv2 == $i$f$forEachIndexed3 ? ey - (18.0f * uy) : ((Number) p2.getSecond()).floatValue();
            if (index$iv2 == 0) {
                len = len2;
                shaft.moveTo(x * s, y * s);
            } else {
                len = len2;
                shaft.lineTo(x * s, y * s);
            }
            index$iv2 = index$iv3;
            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
            len2 = len;
            $i$f$forEachIndexed = $i$f$forEachIndexed2;
        }
        c.drawPath(shaft, this.line);
        head(c, ex * s, ey * s, ux, uy, s);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void head(android.graphics.Canvas r15, float r16, float r17, float r18, float r19, float r20) {
        /*
            r14 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            int r3 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            r4 = 1
            r5 = 0
            if (r3 != 0) goto Ld
            r3 = r4
            goto Le
        Ld:
            r3 = r5
        Le:
            if (r3 == 0) goto L1b
            int r3 = (r19 > r2 ? 1 : (r19 == r2 ? 0 : -1))
            if (r3 != 0) goto L16
            r3 = r4
            goto L17
        L16:
            r3 = r5
        L17:
            if (r3 == 0) goto L1b
            r3 = r2
            goto L1d
        L1b:
            r3 = r18
        L1d:
            int r6 = (r18 > r2 ? 1 : (r18 == r2 ? 0 : -1))
            if (r6 != 0) goto L23
            r6 = r4
            goto L24
        L23:
            r6 = r5
        L24:
            if (r6 == 0) goto L31
            int r2 = (r19 > r2 ? 1 : (r19 == r2 ? 0 : -1))
            if (r2 != 0) goto L2b
            goto L2c
        L2b:
            r4 = r5
        L2c:
            if (r4 == 0) goto L31
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L33
        L31:
            r2 = r19
        L33:
            r4 = 1108344832(0x42100000, float:36.0)
            float r5 = r3 * r4
            float r5 = r5 * r20
            float r5 = r0 - r5
            float r4 = r4 * r2
            float r4 = r4 * r20
            float r4 = r1 - r4
            float r6 = -r2
            r7 = r3
            android.graphics.Path r8 = new android.graphics.Path
            r8.<init>()
            r9 = r8
            r10 = 0
            r9.moveTo(r0, r1)
            r11 = 1103101952(0x41c00000, float:24.0)
            float r12 = r6 * r11
            float r12 = r12 * r20
            float r12 = r12 + r5
            float r13 = r7 * r11
            float r13 = r13 * r20
            float r13 = r13 + r4
            r9.lineTo(r12, r13)
            float r12 = r6 * r11
            float r12 = r12 * r20
            float r12 = r5 - r12
            float r11 = r11 * r7
            float r11 = r11 * r20
            float r11 = r4 - r11
            r9.lineTo(r12, r11)
            r9.close()
            r9 = r14
            android.graphics.Paint r10 = r9.fill
            r11 = r15
            r15.drawPath(r8, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.ui.ArrowView.head(android.graphics.Canvas, float, float, float, float, float):void");
    }
}

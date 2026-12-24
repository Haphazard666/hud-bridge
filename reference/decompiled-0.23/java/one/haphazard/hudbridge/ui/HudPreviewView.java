package one.haphazard.hudbridge.ui;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import one.haphazard.hudbridge.nav.MapsTrip;
import one.haphazard.hudbridge.nav.NavUpdate;

/* compiled from: Ui.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0014J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0014R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lone/haphazard/hudbridge/ui/HudPreviewView;", "Landroid/view/View;", "ctx", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "nav", "Lone/haphazard/hudbridge/nav/NavUpdate;", "p", "Landroid/graphics/Paint;", "arrow", "Lone/haphazard/hudbridge/ui/ArrowView;", "show", "", "u", "d", "", "v", "onMeasure", "w", "", "h", "onDraw", "c", "Landroid/graphics/Canvas;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class HudPreviewView extends View {
    private final ArrowView arrow;
    private NavUpdate nav;
    private final Paint p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HudPreviewView(Context ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.p = new Paint(1);
        this.arrow = new ArrowView(ctx);
    }

    public final void show(NavUpdate u) {
        this.nav = u != null ? MapsTrip.INSTANCE.apply(u) : null;
        invalidate();
    }

    private final float d(float v) {
        return getResources().getDisplayMetrics().density * v;
    }

    @Override // android.view.View
    protected void onMeasure(int w, int h) {
        setMeasuredDimension(View.MeasureSpec.getSize(w), (int) d(226.0f));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0399, code lost:
    
        if (r6 == null) goto L44;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onDraw(android.graphics.Canvas r27) {
        /*
            Method dump skipped, instructions count: 1059
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.ui.HudPreviewView.onDraw(android.graphics.Canvas):void");
    }
}

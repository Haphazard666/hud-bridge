package one.haphazard.hudbridge.screen;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BannerReader.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\r\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\n¨\u0006\u0013"}, d2 = {"Lone/haphazard/hudbridge/screen/Frame;", "", "w", "", "h", "px", "", "<init>", "(II[I)V", "getW", "()I", "getH", "getPx", "()[I", "rows", "getRows", "at", "x", "y", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Frame {
    private final int h;
    private final int[] px;
    private final int w;

    public Frame(int w, int h, int[] px) {
        Intrinsics.checkNotNullParameter(px, "px");
        this.w = w;
        this.h = h;
        this.px = px;
    }

    public final int getH() {
        return this.h;
    }

    public final int[] getPx() {
        return this.px;
    }

    public final int getW() {
        return this.w;
    }

    public final int getRows() {
        return this.px.length / this.w;
    }

    public final int at(int x, int y) {
        return this.px[(this.w * y) + x];
    }
}

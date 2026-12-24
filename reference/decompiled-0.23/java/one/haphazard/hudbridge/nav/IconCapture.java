package one.haphazard.hudbridge.nav;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import one.haphazard.hudbridge.hud.HudDirection;

/* compiled from: IconCapture.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0002J*\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0017\u001a\u00020\u0005J:\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0002J\u0016\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\tj\b\u0012\u0004\u0012\u00020\u0005`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lone/haphazard/hudbridge/nav/IconCapture;", "", "<init>", "()V", "TAG", "", "N", "", "seen", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "fingerprint", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "context", "Landroid/content/Context;", "icon", "Landroid/graphics/drawable/Icon;", "luma", "p", "classify", "Lone/haphazard/hudbridge/hud/HudDirection;", "source", "label", "save", "", "ctx", "hash", "bmp", "hit", "hamming", "a", "b", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class IconCapture {
    private static final int N = 16;
    private static final String TAG = "HudIcon";
    public static final IconCapture INSTANCE = new IconCapture();
    private static final HashSet<String> seen = new HashSet<>();

    private IconCapture() {
    }

    public final Pair<String, Bitmap> fingerprint(Context context, Icon icon) {
        Object m64constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            IconCapture iconCapture = this;
            m64constructorimpl = Result.m64constructorimpl(icon != null ? icon.loadDrawable(context) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m70isFailureimpl(m64constructorimpl)) {
            m64constructorimpl = null;
        }
        Drawable d = (Drawable) m64constructorimpl;
        if (d == null) {
            return null;
        }
        Bitmap full = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(full, "createBitmap(...)");
        d.setBounds(0, 0, 64, 64);
        d.draw(new Canvas(full));
        int i = 16;
        Bitmap small = Bitmap.createScaledBitmap(full, 16, 16, true);
        Intrinsics.checkNotNullExpressionValue(small, "createScaledBitmap(...)");
        int bg = small.getPixel(0, 0);
        StringBuilder sb = new StringBuilder(64);
        int bits = 0;
        int bits2 = 0;
        int y = 0;
        while (y < i) {
            int x = 0;
            while (x < i) {
                int p = small.getPixel(x, y);
                int diff = Math.abs(Color.alpha(p) - Color.alpha(bg)) + Math.abs(luma(p) - luma(bg));
                int nibble = (bits << 1) | (diff > 96 ? 1 : 0);
                bits2++;
                if (bits2 == 4) {
                    sb.append(Integer.toHexString(nibble));
                    nibble = 0;
                    bits2 = 0;
                }
                bits = nibble;
                x++;
                i = 16;
            }
            y++;
            i = 16;
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return TuplesKt.to(sb2, full);
    }

    private final int luma(int p) {
        return (((Color.red(p) * 3) + (Color.green(p) * 6)) + Color.blue(p)) / 10;
    }

    public final HudDirection classify(Context context, String source, Icon icon, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(label, "label");
        Pair<String, Bitmap> fingerprint = fingerprint(context, icon);
        if (fingerprint == null) {
            return null;
        }
        String hash = fingerprint.component1();
        Bitmap bmp = fingerprint.component2();
        HudDirection hit = IconTable.INSTANCE.lookup(source, hash);
        if (seen.add(source + "/" + hash)) {
            save(context, source, hash, bmp, label, hit);
        }
        return hit;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void save(android.content.Context r29, java.lang.String r30, java.lang.String r31, android.graphics.Bitmap r32, java.lang.String r33, one.haphazard.hudbridge.hud.HudDirection r34) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.nav.IconCapture.save(android.content.Context, java.lang.String, java.lang.String, android.graphics.Bitmap, java.lang.String, one.haphazard.hudbridge.hud.HudDirection):void");
    }

    public final int hamming(String a, String b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.length() != b.length()) {
            return Integer.MAX_VALUE;
        }
        int n = 0;
        int length = a.length();
        for (int i = 0; i < length; i++) {
            n += Integer.bitCount(CharsKt.digitToInt(a.charAt(i), 16) ^ CharsKt.digitToInt(b.charAt(i), 16));
        }
        return n;
    }
}

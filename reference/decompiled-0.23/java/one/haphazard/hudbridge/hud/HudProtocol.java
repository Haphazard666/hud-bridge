package one.haphazard.hudbridge.hud;

import androidx.core.location.LocationRequestCompat;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* compiled from: HudProtocol.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000eJ\"\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013J \u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u0005J\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u000eJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\u001fJ\u0014\u0010 \u001a\u00020\u000e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050!J\u0015\u0010\"\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lone/haphazard/hudbridge/hud/HudProtocol;", "", "<init>", "()V", "H0", "", "H1", "LEN_MARK", "MSG_DIRECTION", "MSG_CAMERA", "MSG_LANES", "MSG_ROAD_NAME", "MSG_ETA", "frame", "", "param", "payload", "direction", "dir", "Lone/haphazard/hudbridge/hud/HudDirection;", "distanceM", "second", "directionRaw", "d", "d2", "eta", "remainingSeconds", "remainingMeters", "clearRoadName", "roadName", "name", "", "lanes", "", "camera", "(Ljava/lang/Integer;)[B", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = HudProtocol.H1)
/* loaded from: classes5.dex */
public final class HudProtocol {
    private static final int H0 = 49;
    private static final int H1 = 48;
    public static final HudProtocol INSTANCE = new HudProtocol();
    private static final int LEN_MARK = 7;
    public static final int MSG_CAMERA = 3;
    public static final int MSG_DIRECTION = 1;
    public static final int MSG_ETA = 9;
    public static final int MSG_LANES = 4;
    public static final int MSG_ROAD_NAME = 6;

    private HudProtocol() {
    }

    public final byte[] frame(int param, byte[] payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        int i = param + LocationRequestCompat.QUALITY_LOW_POWER;
        int i2 = 0;
        for (byte it : payload) {
            i2 += it & UByte.MAX_VALUE;
        }
        int sum = (i + i2) & 65535;
        byte[] raw = ArraysKt.plus(new byte[]{49, 48, (byte) (sum >> 8), (byte) sum, 7, (byte) param}, payload);
        byte[] bytes = ("^" + Base64.getEncoder().encodeToString(raw) + "$").getBytes(Charsets.US_ASCII);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public static /* synthetic */ byte[] direction$default(HudProtocol hudProtocol, HudDirection hudDirection, int i, HudDirection hudDirection2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            hudDirection2 = null;
        }
        return hudProtocol.direction(hudDirection, i, hudDirection2);
    }

    public final byte[] direction(HudDirection dir, int distanceM, HudDirection second) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        return directionRaw(dir.getCode(), distanceM, (second == null ? dir : second).getCode());
    }

    public static /* synthetic */ byte[] directionRaw$default(HudProtocol hudProtocol, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = i;
        }
        return hudProtocol.directionRaw(i, i2, i3);
    }

    public final byte[] directionRaw(int d, int distanceM, int d2) {
        int dist = RangesKt.coerceAtLeast(distanceM, 0);
        return frame(1, new byte[]{(byte) (d >> 8), (byte) d, (byte) (dist >> 8), (byte) dist, 1, (byte) (dist >> 24), (byte) (dist >> 16), (byte) (d2 >> 8), (byte) d2});
    }

    public final byte[] eta(int remainingSeconds, int remainingMeters) {
        int minutes = RangesKt.coerceIn((int) Math.round(remainingSeconds / 60.0d), 0, 15359);
        int hundredM = RangesKt.coerceIn((int) Math.round(remainingMeters / 100.0d), 0, 65535);
        return frame(9, new byte[]{(byte) (minutes / 60), (byte) (minutes % 60), (byte) (hundredM >> 8), (byte) hundredM});
    }

    public final byte[] clearRoadName() {
        return frame(6, new byte[]{1, 32});
    }

    public final byte[] roadName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        String text = StringsKt.trim((CharSequence) name).toString();
        if (text.length() == 0) {
            return null;
        }
        Charset gb = Charset.forName("GB2312");
        Intrinsics.checkNotNullExpressionValue(gb, "forName(...)");
        if (!gb.newEncoder().canEncode(text)) {
            return null;
        }
        byte[] bytes = text.getBytes(gb);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        if (bytes.length > 255) {
            return null;
        }
        return frame(6, ArraysKt.plus(new byte[]{(byte) bytes.length}, bytes));
    }

    public final byte[] lanes(List<Integer> lanes) {
        Intrinsics.checkNotNullParameter(lanes, "lanes");
        byte[] bArr = new byte[12];
        for (int i = 0; i < 12; i++) {
            Integer num = (Integer) CollectionsKt.getOrNull(lanes, i);
            bArr[i] = (byte) (num != null ? num.intValue() : 15);
        }
        return frame(4, bArr);
    }

    public final byte[] camera(Integer distanceM) {
        int d = RangesKt.coerceIn(distanceM != null ? distanceM.intValue() : 0, 0, 65535);
        return d == 0 ? frame(3, new byte[]{0, 0, 0}) : frame(3, new byte[]{1, (byte) (d >> 8), (byte) d});
    }
}

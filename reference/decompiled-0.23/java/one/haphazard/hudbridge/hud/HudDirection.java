package one.haphazard.hudbridge.hud;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: HudDirection.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001c"}, d2 = {"Lone/haphazard/hudbridge/hud/HudDirection;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "UNKNOWN", "LEFT", "RIGHT", "SLIGHT_LEFT", "SLIGHT_RIGHT", "SHARP_LEFT", "SHARP_RIGHT", "UTURN_LEFT", "UTURN_RIGHT", "STRAIGHT", "ROUNDABOUT_ENTER", "ROUNDABOUT_EXIT", "ROUNDABOUT_LEFT", "ROUNDABOUT_RIGHT", "ROUNDABOUT_CONTINUE", "ROUNDABOUT_UTURN", "PARKING", "TOLL", "FINISH", "TUNNEL", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public enum HudDirection {
    UNKNOWN(13),
    LEFT(2),
    RIGHT(3),
    SLIGHT_LEFT(4),
    SLIGHT_RIGHT(5),
    SHARP_LEFT(6),
    SHARP_RIGHT(7),
    UTURN_LEFT(8),
    UTURN_RIGHT(19),
    STRAIGHT(9),
    ROUNDABOUT_ENTER(11),
    ROUNDABOUT_EXIT(12),
    ROUNDABOUT_LEFT(21),
    ROUNDABOUT_RIGHT(22),
    ROUNDABOUT_CONTINUE(23),
    ROUNDABOUT_UTURN(24),
    PARKING(13),
    TOLL(14),
    FINISH(15),
    TUNNEL(16);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    HudDirection(int code) {
        this.code = code;
    }

    public final int getCode() {
        return this.code;
    }

    public static EnumEntries<HudDirection> getEntries() {
        return $ENTRIES;
    }
}

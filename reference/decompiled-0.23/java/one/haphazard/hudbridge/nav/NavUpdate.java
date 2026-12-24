package one.haphazard.hudbridge.nav;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import one.haphazard.hudbridge.hud.HudDirection;

/* compiled from: NavUpdate.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015JP\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0007HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015¨\u0006%"}, d2 = {"Lone/haphazard/hudbridge/nav/NavUpdate;", "", "source", "", "direction", "Lone/haphazard/hudbridge/hud/HudDirection;", "distanceToTurnM", "", "roadName", "remainingSeconds", "remainingMeters", "<init>", "(Ljava/lang/String;Lone/haphazard/hudbridge/hud/HudDirection;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getSource", "()Ljava/lang/String;", "getDirection", "()Lone/haphazard/hudbridge/hud/HudDirection;", "getDistanceToTurnM", "()I", "getRoadName", "getRemainingSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getRemainingMeters", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lone/haphazard/hudbridge/hud/HudDirection;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lone/haphazard/hudbridge/nav/NavUpdate;", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class NavUpdate {
    private final HudDirection direction;
    private final int distanceToTurnM;
    private final Integer remainingMeters;
    private final Integer remainingSeconds;
    private final String roadName;
    private final String source;

    public static /* synthetic */ NavUpdate copy$default(NavUpdate navUpdate, String str, HudDirection hudDirection, int i, String str2, Integer num, Integer num2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = navUpdate.source;
        }
        if ((i2 & 2) != 0) {
            hudDirection = navUpdate.direction;
        }
        HudDirection hudDirection2 = hudDirection;
        if ((i2 & 4) != 0) {
            i = navUpdate.distanceToTurnM;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str2 = navUpdate.roadName;
        }
        String str3 = str2;
        if ((i2 & 16) != 0) {
            num = navUpdate.remainingSeconds;
        }
        Integer num3 = num;
        if ((i2 & 32) != 0) {
            num2 = navUpdate.remainingMeters;
        }
        return navUpdate.copy(str, hudDirection2, i3, str3, num3, num2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* renamed from: component2, reason: from getter */
    public final HudDirection getDirection() {
        return this.direction;
    }

    /* renamed from: component3, reason: from getter */
    public final int getDistanceToTurnM() {
        return this.distanceToTurnM;
    }

    /* renamed from: component4, reason: from getter */
    public final String getRoadName() {
        return this.roadName;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getRemainingSeconds() {
        return this.remainingSeconds;
    }

    /* renamed from: component6, reason: from getter */
    public final Integer getRemainingMeters() {
        return this.remainingMeters;
    }

    public final NavUpdate copy(String source, HudDirection direction, int distanceToTurnM, String roadName, Integer remainingSeconds, Integer remainingMeters) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new NavUpdate(source, direction, distanceToTurnM, roadName, remainingSeconds, remainingMeters);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavUpdate)) {
            return false;
        }
        NavUpdate navUpdate = (NavUpdate) other;
        return Intrinsics.areEqual(this.source, navUpdate.source) && this.direction == navUpdate.direction && this.distanceToTurnM == navUpdate.distanceToTurnM && Intrinsics.areEqual(this.roadName, navUpdate.roadName) && Intrinsics.areEqual(this.remainingSeconds, navUpdate.remainingSeconds) && Intrinsics.areEqual(this.remainingMeters, navUpdate.remainingMeters);
    }

    public int hashCode() {
        return (((((((((this.source.hashCode() * 31) + this.direction.hashCode()) * 31) + Integer.hashCode(this.distanceToTurnM)) * 31) + (this.roadName == null ? 0 : this.roadName.hashCode())) * 31) + (this.remainingSeconds == null ? 0 : this.remainingSeconds.hashCode())) * 31) + (this.remainingMeters != null ? this.remainingMeters.hashCode() : 0);
    }

    public String toString() {
        return "NavUpdate(source=" + this.source + ", direction=" + this.direction + ", distanceToTurnM=" + this.distanceToTurnM + ", roadName=" + this.roadName + ", remainingSeconds=" + this.remainingSeconds + ", remainingMeters=" + this.remainingMeters + ")";
    }

    public NavUpdate(String source, HudDirection direction, int distanceToTurnM, String roadName, Integer remainingSeconds, Integer remainingMeters) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(direction, "direction");
        this.source = source;
        this.direction = direction;
        this.distanceToTurnM = distanceToTurnM;
        this.roadName = roadName;
        this.remainingSeconds = remainingSeconds;
        this.remainingMeters = remainingMeters;
    }

    public /* synthetic */ NavUpdate(String str, HudDirection hudDirection, int i, String str2, Integer num, Integer num2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, hudDirection, i, (i2 & 8) != 0 ? null : str2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2);
    }

    public final String getSource() {
        return this.source;
    }

    public final HudDirection getDirection() {
        return this.direction;
    }

    public final int getDistanceToTurnM() {
        return this.distanceToTurnM;
    }

    public final String getRoadName() {
        return this.roadName;
    }

    public final Integer getRemainingSeconds() {
        return this.remainingSeconds;
    }

    public final Integer getRemainingMeters() {
        return this.remainingMeters;
    }
}

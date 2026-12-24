package one.haphazard.hudbridge.nav;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: GoogleMapsParser.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lone/haphazard/hudbridge/nav/MapsText;", "", "<init>", "()V", "roadRe", "Lkotlin/text/Regex;", "parseTitle", "Lone/haphazard/hudbridge/nav/MapsText$Title;", "title", "", "text", "Title", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MapsText {
    public static final MapsText INSTANCE = new MapsText();
    private static final Regex roadRe = new Regex("\\b(?:onto|on|toward|towards|to)\\s+(.+)$", RegexOption.IGNORE_CASE);

    /* compiled from: GoogleMapsParser.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, d2 = {"Lone/haphazard/hudbridge/nav/MapsText$Title;", "", "distanceM", "", "instruction", "", "road", "<init>", "(ILjava/lang/String;Ljava/lang/String;)V", "getDistanceM", "()I", "getInstruction", "()Ljava/lang/String;", "getRoad", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Title {
        private final int distanceM;
        private final String instruction;
        private final String road;

        public static /* synthetic */ Title copy$default(Title title, int i, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = title.distanceM;
            }
            if ((i2 & 2) != 0) {
                str = title.instruction;
            }
            if ((i2 & 4) != 0) {
                str2 = title.road;
            }
            return title.copy(i, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getDistanceM() {
            return this.distanceM;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInstruction() {
            return this.instruction;
        }

        /* renamed from: component3, reason: from getter */
        public final String getRoad() {
            return this.road;
        }

        public final Title copy(int distanceM, String instruction, String road) {
            Intrinsics.checkNotNullParameter(instruction, "instruction");
            return new Title(distanceM, instruction, road);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Title)) {
                return false;
            }
            Title title = (Title) other;
            return this.distanceM == title.distanceM && Intrinsics.areEqual(this.instruction, title.instruction) && Intrinsics.areEqual(this.road, title.road);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.distanceM) * 31) + this.instruction.hashCode()) * 31) + (this.road == null ? 0 : this.road.hashCode());
        }

        public String toString() {
            return "Title(distanceM=" + this.distanceM + ", instruction=" + this.instruction + ", road=" + this.road + ")";
        }

        public Title(int distanceM, String instruction, String road) {
            Intrinsics.checkNotNullParameter(instruction, "instruction");
            this.distanceM = distanceM;
            this.instruction = instruction;
            this.road = road;
        }

        public final int getDistanceM() {
            return this.distanceM;
        }

        public final String getInstruction() {
            return this.instruction;
        }

        public final String getRoad() {
            return this.road;
        }
    }

    private MapsText() {
    }

    public final Title parseTitle(String title, String text) {
        List<String> groupValues;
        String str;
        String obj;
        Intrinsics.checkNotNullParameter(title, "title");
        Iterable $this$map$iv = StringsKt.split$default((CharSequence) StringsKt.replace$default(title, Typography.nbsp, ' ', false, 4, (Object) null), new char[]{Typography.middleDot, Typography.bullet}, false, 2, 2, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        List parts = (List) destination$iv$iv;
        Integer parseMeters = Distance.INSTANCE.parseMeters((CharSequence) parts.get(0));
        String str2 = null;
        if (parseMeters == null) {
            return null;
        }
        int dist = parseMeters.intValue();
        String str3 = (String) CollectionsKt.getOrNull(parts, 1);
        if (str3 == null) {
            str3 = text == null ? "" : text;
        }
        String instruction = StringsKt.trim((CharSequence) str3).toString();
        MatchResult find$default = Regex.find$default(roadRe, instruction, 0, 2, null);
        if (find$default != null && (groupValues = find$default.getGroupValues()) != null && (str = groupValues.get(1)) != null && (obj = StringsKt.trim((CharSequence) str).toString()) != null) {
            String str4 = obj;
            if (!(str4.length() == 0)) {
                str2 = str4;
            }
            str2 = str2;
        }
        String road = str2;
        return new Title(dist, instruction, road);
    }
}

package one.haphazard.hudbridge.nav;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* compiled from: GoogleMapsParser.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ!\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lone/haphazard/hudbridge/nav/Eta;", "", "<init>", "()V", "hr", "Lkotlin/text/Regex;", "min", "clock", "parseSeconds", "", "text", "", "(Ljava/lang/CharSequence;)Ljava/lang/Integer;", "secondsUntilArrival", "now", "Ljava/util/Calendar;", "(Ljava/lang/CharSequence;Ljava/util/Calendar;)Ljava/lang/Integer;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Eta {
    public static final Eta INSTANCE = new Eta();
    private static final Regex hr = new Regex("(\\d+)\\s*(hr|h\\b|שע)", RegexOption.IGNORE_CASE);
    private static final Regex min = new Regex("(\\d+)\\s*(min|דק)", RegexOption.IGNORE_CASE);
    private static final Regex clock = new Regex("(\\d{1,2}):(\\d{2})\\s*(AM|PM)?", RegexOption.IGNORE_CASE);

    private Eta() {
    }

    public final Integer parseSeconds(CharSequence text) {
        List<String> groupValues;
        String str;
        Integer intOrNull;
        List<String> groupValues2;
        String str2;
        Integer intOrNull2;
        if (text == null) {
            return null;
        }
        int m = 0;
        MatchResult find$default = Regex.find$default(hr, text, 0, 2, null);
        int h = (find$default == null || (groupValues2 = find$default.getGroupValues()) == null || (str2 = groupValues2.get(1)) == null || (intOrNull2 = StringsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull2.intValue();
        MatchResult find$default2 = Regex.find$default(min, text, 0, 2, null);
        if (find$default2 != null && (groupValues = find$default2.getGroupValues()) != null && (str = groupValues.get(1)) != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            m = intOrNull.intValue();
        }
        if (h == 0 && m == 0) {
            return null;
        }
        return Integer.valueOf((h * 3600) + (m * 60));
    }

    public static /* synthetic */ Integer secondsUntilArrival$default(Eta eta, CharSequence charSequence, Calendar calendar, int i, Object obj) {
        if ((i & 2) != 0) {
            calendar = Calendar.getInstance();
        }
        return eta.secondsUntilArrival(charSequence, calendar);
    }

    public final Integer secondsUntilArrival(CharSequence text, Calendar now) {
        MatchResult m;
        Intrinsics.checkNotNullParameter(now, "now");
        Regex regex = clock;
        if (text == null || (m = Regex.find$default(regex, text, 0, 2, null)) == null) {
            return null;
        }
        int hour = Integer.parseInt(m.getGroupValues().get(1));
        int minute = Integer.parseInt(m.getGroupValues().get(2));
        String upperCase = m.getGroupValues().get(3).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (Intrinsics.areEqual(upperCase, "PM")) {
            if (hour < 12) {
                hour += 12;
            }
        } else if (Intrinsics.areEqual(upperCase, "AM") && hour == 12) {
            hour = 0;
        }
        if (hour > 23 || minute > 59) {
            return null;
        }
        int nowSec = (now.get(11) * 3600) + (now.get(12) * 60) + now.get(13);
        int diff = ((hour * 3600) + (minute * 60)) - nowSec;
        if (diff < -60) {
            diff += 86400;
        }
        return Integer.valueOf(RangesKt.coerceAtLeast(diff, 0));
    }
}

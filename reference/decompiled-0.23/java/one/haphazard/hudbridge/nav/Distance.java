package one.haphazard.hudbridge.nav;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;

/* compiled from: Distance.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lone/haphazard/hudbridge/nav/Distance;", "", "<init>", "()V", "re", "Lkotlin/text/Regex;", "parseMeters", "", "text", "", "(Ljava/lang/CharSequence;)Ljava/lang/Integer;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Distance {
    public static final Distance INSTANCE = new Distance();
    private static final Regex re = new Regex("(\\d+(?:[.,]\\d+)?)\\s*(km|ק\"מ|ק״מ|ק''מ|מטרים|מטר|m|מ'|מ׳)(?![A-Za-zא-ת])", RegexOption.IGNORE_CASE);

    private Distance() {
    }

    public final Integer parseMeters(CharSequence text) {
        Double doubleOrNull;
        Regex regex = re;
        if (text == null) {
            return null;
        }
        MatchResult m = Regex.find$default(regex, text, 0, 2, null);
        if (m == null || (doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.replace$default(m.getGroupValues().get(1), ',', '.', false, 4, (Object) null))) == null) {
            return null;
        }
        double value = doubleOrNull.doubleValue();
        String unit = m.getGroupValues().get(2).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(unit, "toLowerCase(...)");
        boolean isKm = Intrinsics.areEqual(unit, "km") || StringsKt.startsWith$default(unit, "ק", false, 2, (Object) null);
        return Integer.valueOf((int) Math.round(isKm ? 1000 * value : value));
    }
}

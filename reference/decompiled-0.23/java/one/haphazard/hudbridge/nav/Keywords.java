package one.haphazard.hudbridge.nav;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import one.haphazard.hudbridge.hud.HudDirection;

/* compiled from: GoogleMapsParser.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0007R&\u0010\u0004\u001a\u001a\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lone/haphazard/hudbridge/nav/Keywords;", "", "<init>", "()V", "table", "", "Lkotlin/Pair;", "", "Lone/haphazard/hudbridge/hud/HudDirection;", "guess", "text", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class Keywords {
    public static final Keywords INSTANCE = new Keywords();
    private static final List<Pair<List<String>, HudDirection>> table = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"u-turn", "פניית פרסה"}), HudDirection.UTURN_LEFT), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"roundabout", "כיכר", "מעגל תנועה"}), HudDirection.ROUNDABOUT_ENTER), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"slight left", "keep left", "exit left", "להיצמד לשמאל", "שמאלה קלות"}), HudDirection.SLIGHT_LEFT), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"slight right", "keep right", "exit right", "להיצמד לימין", "ימינה קלות"}), HudDirection.SLIGHT_RIGHT), TuplesKt.to(CollectionsKt.listOf("sharp left"), HudDirection.SHARP_LEFT), TuplesKt.to(CollectionsKt.listOf("sharp right"), HudDirection.SHARP_RIGHT), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"left", "שמאלה"}), HudDirection.LEFT), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"right", "ימינה"}), HudDirection.RIGHT), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"arrive", "destination", "הגעת", "יעד"}), HudDirection.FINISH), TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"המשך ישר", "להמשיך", "continue", "straight", "head "}), HudDirection.STRAIGHT)});

    private Keywords() {
    }

    public final HudDirection guess(String text) {
        Object obj;
        HudDirection hudDirection;
        String t;
        Iterable $this$firstOrNull$iv;
        Intrinsics.checkNotNullParameter(text, "text");
        String t2 = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(t2, "toLowerCase(...)");
        Iterable $this$firstOrNull$iv2 = table;
        Iterator it = $this$firstOrNull$iv2.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            Iterable keys = (List) ((Pair) element$iv).component1();
            Iterable $this$any$iv = keys;
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it2 = $this$any$iv.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        t = t2;
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        break;
                    }
                    String it3 = (String) it2.next();
                    t = t2;
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    if (StringsKt.contains$default((CharSequence) t2, (CharSequence) it3, false, 2, (Object) null)) {
                        z = true;
                        break;
                    }
                    t2 = t;
                    $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                }
            } else {
                t = t2;
                $this$firstOrNull$iv = $this$firstOrNull$iv2;
            }
            if (z) {
                obj = element$iv;
                break;
            }
            t2 = t;
            $this$firstOrNull$iv2 = $this$firstOrNull$iv;
        }
        Pair pair = (Pair) obj;
        return (pair == null || (hudDirection = (HudDirection) pair.getSecond()) == null) ? HudDirection.STRAIGHT : hudDirection;
    }
}

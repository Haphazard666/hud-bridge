package one.haphazard.hudbridge.screen;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import one.haphazard.hudbridge.hud.HudDirection;
import one.haphazard.hudbridge.nav.IconCapture;

/* compiled from: ScreenIconTable.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lone/haphazard/hudbridge/screen/ScreenIconTable;", "", "<init>", "()V", "MAX_DISTANCE", "", "table", "", "", "Lone/haphazard/hudbridge/hud/HudDirection;", "lookup", "mask", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ScreenIconTable {
    private static final int MAX_DISTANCE = 28;
    public static final ScreenIconTable INSTANCE = new ScreenIconTable();
    private static final Map<String, HudDirection> table = MapsKt.mapOf(TuplesKt.to("07e01ff03ff8380c30006000e182c083c083e107e007700e781e3e3c1f300600", HudDirection.ROUNDABOUT_ENTER), TuplesKt.to("080018003f807fe038f01818000c000c00060006000600060006000600060006", HudDirection.LEFT), TuplesKt.to("01e007f8071c0c0c0c0c0c060c060c060c060c060c060c063f063e061c060c00", HudDirection.UTURN_LEFT));

    private ScreenIconTable() {
    }

    public final HudDirection lookup(String mask) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(mask, "mask");
        HudDirection it = table.get(mask);
        if (it != null) {
            return it;
        }
        Iterable $this$map$iv = table.entrySet();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it2 = (Map.Entry) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(Integer.valueOf(IconCapture.INSTANCE.hamming((String) it2.getKey(), mask)), it2.getValue()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((Number) ((Pair) element$iv$iv).getFirst()).intValue() <= 28) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Iterable $this$minByOrNull$iv = (List) destination$iv$iv2;
        Iterator iterator$iv = $this$minByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            minElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                int minValue$iv = ((Number) ((Pair) minElem$iv).getFirst()).intValue();
                do {
                    Object e$iv = iterator$iv.next();
                    int v$iv = ((Number) ((Pair) e$iv).getFirst()).intValue();
                    if (minValue$iv > v$iv) {
                        minElem$iv = e$iv;
                        minValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
            }
        } else {
            minElem$iv = null;
        }
        Pair pair = (Pair) minElem$iv;
        if (pair != null) {
            return (HudDirection) pair.getSecond();
        }
        return null;
    }
}

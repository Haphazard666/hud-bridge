package one.haphazard.hudbridge.nav;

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

/* compiled from: IconCapture.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lone/haphazard/hudbridge/nav/IconTable;", "", "<init>", "()V", "MAX_DISTANCE", "", "wazeEntries", "", "", "Lone/haphazard/hudbridge/hud/HudDirection;", "getWazeEntries", "()Ljava/util/Map;", "waze", "maps", "lookup", "source", "hash", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class IconTable {
    private static final int MAX_DISTANCE = 20;
    public static final IconTable INSTANCE = new IconTable();
    private static final Map<String, HudDirection> waze = MapsKt.mapOf(TuplesKt.to("000000000030003803f807f80e300c0018001800180018001800180000000000", HudDirection.RIGHT), TuplesKt.to("000000000c001c003fc01fe00c70003000180018001800180018001800000000", HudDirection.LEFT), TuplesKt.to("0000000007c007e00c700c300c300c300c300c303e301e301c30000000000000", HudDirection.UTURN_LEFT), TuplesKt.to("00000000018003c007e001800180018001800180018001800180018000000000", HudDirection.STRAIGHT), TuplesKt.to("000000000f600f600f600fe001e000e000600060006000600060002000000000", HudDirection.SLIGHT_LEFT), TuplesKt.to("0000000000000000018007e8066c0c3e0c3f067c07e801c00180018000000000", HudDirection.ROUNDABOUT_RIGHT), TuplesKt.to("000000000000000003c017e03e707c307c30367017e001c00180018000000000", HudDirection.ROUNDABOUT_LEFT), TuplesKt.to("000000000000000003c007e00e700c300c300e700fe00d801f001e000c000000", HudDirection.ROUNDABOUT_UTURN), TuplesKt.to("0000018003c007e001c007e006700c300c30067007e001c00180018000000000", HudDirection.ROUNDABOUT_CONTINUE), TuplesKt.to("00000000000003c00ff00c3018181818181818181c300ff007c0000000000000", HudDirection.ROUNDABOUT_ENTER), TuplesKt.to("00000000000007c00ff00c3019981b9819981bd81c300ff007c0000000000000", HudDirection.ROUNDABOUT_ENTER), TuplesKt.to("0000000006f006f006f007f00780070006000600060006000600060000000000", HudDirection.SLIGHT_RIGHT));
    private static final Map<String, HudDirection> maps = MapsKt.mapOf(TuplesKt.to("0000000004000e001c003ff07ffc380c1c060e06000600060006000600000000", HudDirection.LEFT), TuplesKt.to("000000000020007000380ffc3ffe301c60386070600060006000600000000000", HudDirection.RIGHT), TuplesKt.to("000000000020007000381ffc3ffe701c60386070602060006000600000000000", HudDirection.RIGHT), TuplesKt.to("00000000018003c007e00ff00db0018001800180018001800180018000000000", HudDirection.STRAIGHT), TuplesKt.to("00000000018003c007e00ff00db0018003c007e006600e700c300c3000000000", HudDirection.STRAIGHT), TuplesKt.to("0000000003f003f000f001f003b007300e000c001c0018001800180000000000", HudDirection.SLIGHT_RIGHT), TuplesKt.to("000003c00ff01c381818119833cc318c181818180c300e7007e003c001800000", HudDirection.FINISH));

    private IconTable() {
    }

    public final Map<String, HudDirection> getWazeEntries() {
        return waze;
    }

    public final HudDirection lookup(String source, String hash) {
        Object minElem$iv;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Map table = Intrinsics.areEqual(source, "waze") ? waze : maps;
        HudDirection it = table.get(hash);
        if (it != null) {
            return it;
        }
        Iterable $this$map$iv = table.entrySet();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Map.Entry it2 = (Map.Entry) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(Integer.valueOf(IconCapture.INSTANCE.hamming((String) it2.getKey(), hash)), it2.getValue()));
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (((Number) ((Pair) element$iv$iv).getFirst()).intValue() <= 20) {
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

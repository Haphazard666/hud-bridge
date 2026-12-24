package one.haphazard.hudbridge.nav;

import kotlin.Metadata;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: NavBus.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lone/haphazard/hudbridge/nav/NavBus;", "", "<init>", "()V", "current", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lone/haphazard/hudbridge/nav/NavUpdate;", "getCurrent", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class NavBus {
    public static final NavBus INSTANCE = new NavBus();
    private static final MutableStateFlow<NavUpdate> current = StateFlowKt.MutableStateFlow(null);

    private NavBus() {
    }

    public final MutableStateFlow<NavUpdate> getCurrent() {
        return current;
    }
}

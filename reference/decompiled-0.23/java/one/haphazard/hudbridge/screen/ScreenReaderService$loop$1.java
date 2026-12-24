package one.haphazard.hudbridge.screen;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ScreenReaderService.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.screen.ScreenReaderService", f = "ScreenReaderService.kt", i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {80, 85, 92, 94, 95}, m = "loop", n = {"this", "wasActive", "this", "wasActive", "fast", "active", "this", "wasActive", "fast", "active", "this", "wasActive", "fast", "this", "wasActive", "fast"}, s = {"L$0", "I$0", "L$0", "I$0", "I$1", "I$2", "L$0", "I$0", "I$1", "I$2", "L$0", "I$0", "I$1", "L$0", "I$0", "I$1"})
/* loaded from: classes4.dex */
final class ScreenReaderService$loop$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenReaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenReaderService$loop$1(ScreenReaderService screenReaderService, Continuation<? super ScreenReaderService$loop$1> continuation) {
        super(continuation);
        this.this$0 = screenReaderService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object loop;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        loop = this.this$0.loop(this);
        return loop;
    }
}

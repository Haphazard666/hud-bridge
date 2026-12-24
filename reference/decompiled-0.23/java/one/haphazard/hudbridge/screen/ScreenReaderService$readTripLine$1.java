package one.haphazard.hudbridge.screen;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ScreenReaderService.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.screen.ScreenReaderService", f = "ScreenReaderService.kt", i = {0, 0, 0, 0}, l = {237}, m = "readTripLine", n = {"this", "f", "box", "now"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes4.dex */
final class ScreenReaderService$readTripLine$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenReaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenReaderService$readTripLine$1(ScreenReaderService screenReaderService, Continuation<? super ScreenReaderService$readTripLine$1> continuation) {
        super(continuation);
        this.this$0 = screenReaderService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object readTripLine;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        readTripLine = this.this$0.readTripLine(null, 0L, this);
        return readTripLine;
    }
}

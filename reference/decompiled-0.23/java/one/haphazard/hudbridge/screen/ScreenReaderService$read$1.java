package one.haphazard.hudbridge.screen;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ScreenReaderService.kt */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.screen.ScreenReaderService", f = "ScreenReaderService.kt", i = {0, 0, 0, 0, 0, 0}, l = {412}, m = "read", n = {"this", "bmp", "bn", "mask", "dir", "line"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes4.dex */
final class ScreenReaderService$read$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ScreenReaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenReaderService$read$1(ScreenReaderService screenReaderService, Continuation<? super ScreenReaderService$read$1> continuation) {
        super(continuation);
        this.this$0 = screenReaderService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object read;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        read = this.this$0.read(null, this);
        return read;
    }
}

package one.haphazard.hudbridge.screen;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.MatchResult;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ScreenReaderService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.screen.ScreenReaderService$readMapsTrip$2", f = "ScreenReaderService.kt", i = {0, 0}, l = {485}, m = "invokeSuspend", n = {"$this$withContext", "bmp"}, s = {"L$0", "L$1"})
/* loaded from: classes4.dex */
final class ScreenReaderService$readMapsTrip$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $now;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ScreenReaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenReaderService$readMapsTrip$2(ScreenReaderService screenReaderService, long j, Continuation<? super ScreenReaderService$readMapsTrip$2> continuation) {
        super(2, continuation);
        this.this$0 = screenReaderService;
        this.$now = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenReaderService$readMapsTrip$2 screenReaderService$readMapsTrip$2 = new ScreenReaderService$readMapsTrip$2(this.this$0, this.$now, continuation);
        screenReaderService$readMapsTrip$2.L$0 = obj;
        return screenReaderService$readMapsTrip$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ScreenReaderService$readMapsTrip$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x02a5, code lost:
    
        if (r9 < 60) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x032a, code lost:
    
        if (r0 < 3) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x004d, code lost:
    
        if ((r9 - r11) > 60000) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0317  */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v33, types: [one.haphazard.hudbridge.nav.MapsTrip] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.ScreenReaderService$readMapsTrip$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence invokeSuspend$lambda$0(MatchResult it) {
        return ((Object) it.getGroupValues().get(1)) + "=" + ((Object) it.getGroupValues().get(2));
    }
}

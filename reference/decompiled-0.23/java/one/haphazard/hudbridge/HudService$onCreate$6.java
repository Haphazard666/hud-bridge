package one.haphazard.hudbridge;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HudService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.HudService$onCreate$6", f = "HudService.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class HudService$onCreate$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HudService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HudService$onCreate$6(HudService hudService, Continuation<? super HudService$onCreate$6> continuation) {
        super(2, continuation);
        this.this$0 = hudService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HudService$onCreate$6(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudService$onCreate$6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:7:0x002d). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            switch(r1) {
                case 0: goto L18;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L11:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r0
            r0 = r7
            r7 = r6
            goto L2d
        L18:
            kotlin.ResultKt.throwOnFailure(r7)
            r1 = r0
            r0 = r7
            r7 = r6
        L1e:
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r7.label = r3
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r1) goto L2d
            return r1
        L2d:
            one.haphazard.hudbridge.nav.NavBus r2 = one.haphazard.hudbridge.nav.NavBus.INSTANCE
            kotlinx.coroutines.flow.MutableStateFlow r2 = r2.getCurrent()
            java.lang.Object r2 = r2.getValue()
            one.haphazard.hudbridge.nav.NavUpdate r2 = (one.haphazard.hudbridge.nav.NavUpdate) r2
            if (r2 == 0) goto L1e
            one.haphazard.hudbridge.HudService r3 = r7.this$0
            r4 = 0
            r5 = 0
            one.haphazard.hudbridge.HudService.access$push(r3, r2)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.HudService$onCreate$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

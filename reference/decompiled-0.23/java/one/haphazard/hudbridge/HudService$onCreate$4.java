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
@DebugMetadata(c = "one.haphazard.hudbridge.HudService$onCreate$4", f = "HudService.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class HudService$onCreate$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HudService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HudService$onCreate$4(HudService hudService, Continuation<? super HudService$onCreate$4> continuation) {
        super(2, continuation);
        this.this$0 = hudService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HudService$onCreate$4(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudService$onCreate$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002b -> B:7:0x002e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            switch(r1) {
                case 0: goto L18;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L11:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r0
            r0 = r9
            r9 = r8
            goto L2e
        L18:
            kotlin.ResultKt.throwOnFailure(r9)
            r1 = r0
            r0 = r9
            r9 = r8
        L1e:
            r2 = r9
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 1
            r9.label = r3
            r3 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r1) goto L2e
            return r1
        L2e:
            one.haphazard.hudbridge.HudService$Companion r2 = one.haphazard.hudbridge.HudService.INSTANCE
            kotlinx.coroutines.flow.MutableStateFlow r2 = r2.getHudState()
            java.lang.Object r2 = r2.getValue()
            one.haphazard.hudbridge.hud.HudBleClient$State r3 = one.haphazard.hudbridge.hud.HudBleClient.State.READY
            if (r2 != r3) goto L48
            one.haphazard.hudbridge.HudService r2 = r9.this$0
            one.haphazard.hudbridge.HudService r3 = r9.this$0
            long r3 = one.haphazard.hudbridge.HudService.access$now(r3)
            one.haphazard.hudbridge.HudService.access$setLastActive$p(r2, r3)
            goto L1e
        L48:
            one.haphazard.hudbridge.HudService r2 = r9.this$0
            long r2 = one.haphazard.hudbridge.HudService.access$now(r2)
            one.haphazard.hudbridge.HudService r4 = r9.this$0
            long r4 = one.haphazard.hudbridge.HudService.access$getLastActive$p(r4)
            long r2 = r2 - r4
            one.haphazard.hudbridge.Prefs r4 = one.haphazard.hudbridge.Prefs.INSTANCE
            one.haphazard.hudbridge.HudService r5 = r9.this$0
            android.content.Context r5 = (android.content.Context) r5
            int r4 = r4.idleMin(r5)
            long r4 = (long) r4
            r6 = 60000(0xea60, double:2.9644E-319)
            long r4 = r4 * r6
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L1e
            one.haphazard.hudbridge.EventLog r2 = one.haphazard.hudbridge.EventLog.INSTANCE
            one.haphazard.hudbridge.Prefs r3 = one.haphazard.hudbridge.Prefs.INSTANCE
            one.haphazard.hudbridge.HudService r4 = r9.this$0
            android.content.Context r4 = (android.content.Context) r4
            int r3 = r3.idleMin(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "no HUD for "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r4 = " min, stopping"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.add(r3)
            one.haphazard.hudbridge.HudService r2 = r9.this$0
            r2.stopSelf()
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.HudService$onCreate$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

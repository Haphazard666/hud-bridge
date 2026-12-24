package one.haphazard.hudbridge.screen;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import one.haphazard.hudbridge.nav.NavUpdate;

/* compiled from: ScreenReaderService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lone/haphazard/hudbridge/nav/NavUpdate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.screen.ScreenReaderService$loop$update$1", f = "ScreenReaderService.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
final class ScreenReaderService$loop$update$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NavUpdate>, Object> {
    final /* synthetic */ Bitmap $shot;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ScreenReaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenReaderService$loop$update$1(ScreenReaderService screenReaderService, Bitmap bitmap, Continuation<? super ScreenReaderService$loop$update$1> continuation) {
        super(2, continuation);
        this.this$0 = screenReaderService;
        this.$shot = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenReaderService$loop$update$1 screenReaderService$loop$update$1 = new ScreenReaderService$loop$update$1(this.this$0, this.$shot, continuation);
        screenReaderService$loop$update$1.L$0 = obj;
        return screenReaderService$loop$update$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NavUpdate> continuation) {
        return ((ScreenReaderService$loop$update$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            switch(r1) {
                case 0: goto L19;
                case 1: goto L12;
                default: goto La;
            }
        La:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L12:
            r0 = 0
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L3e
            r1 = r0
            r0 = r8
            goto L32
        L19:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.CoroutineScope r1 = (kotlinx.coroutines.CoroutineScope) r1
            one.haphazard.hudbridge.screen.ScreenReaderService r3 = r7.this$0
            android.graphics.Bitmap r4 = r7.$shot
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L3e
            r1 = 0
            r7.label = r2     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r3 = one.haphazard.hudbridge.screen.ScreenReaderService.access$read(r3, r4, r7)     // Catch: java.lang.Throwable -> L3e
            if (r3 != r0) goto L30
            return r0
        L30:
            r0 = r8
            r8 = r3
        L32:
            one.haphazard.hudbridge.nav.NavUpdate r8 = (one.haphazard.hudbridge.nav.NavUpdate) r8     // Catch: java.lang.Throwable -> L39
            java.lang.Object r8 = kotlin.Result.m64constructorimpl(r8)     // Catch: java.lang.Throwable -> L39
            goto L4c
        L39:
            r8 = move-exception
            r6 = r0
            r0 = r8
            r8 = r6
            goto L3f
        L3e:
            r0 = move-exception
        L3f:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r0 = kotlin.Result.m64constructorimpl(r0)
            r6 = r0
            r0 = r8
            r8 = r6
        L4c:
            one.haphazard.hudbridge.screen.ScreenReaderService r1 = r7.this$0
            java.lang.Throwable r3 = kotlin.Result.m67exceptionOrNullimpl(r8)
            if (r3 == 0) goto L76
            r4 = 0
            boolean r5 = one.haphazard.hudbridge.screen.ScreenReaderService.access$getErrorLogged$p(r1)
            if (r5 != 0) goto L76
            one.haphazard.hudbridge.screen.ScreenReaderService.access$setErrorLogged$p(r1, r2)
            one.haphazard.hudbridge.EventLog r1 = one.haphazard.hudbridge.EventLog.INSTANCE
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "screen reader error: "
            java.lang.StringBuilder r2 = r2.append(r5)
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.add(r2)
        L76:
            boolean r1 = kotlin.Result.m70isFailureimpl(r8)
            if (r1 == 0) goto L7d
            r8 = 0
        L7d:
            android.graphics.Bitmap r1 = r7.$shot
            r2 = r8
            one.haphazard.hudbridge.nav.NavUpdate r2 = (one.haphazard.hudbridge.nav.NavUpdate) r2
            r2 = 0
            r1.recycle()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.ScreenReaderService$loop$update$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

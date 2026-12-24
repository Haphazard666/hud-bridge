package one.haphazard.hudbridge;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import one.haphazard.hudbridge.screen.ShizukuShell;

/* compiled from: HudService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.HudService$nudgeIfNoShell$1", f = "HudService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class HudService$nudgeIfNoShell$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HudService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HudService$nudgeIfNoShell$1(HudService hudService, Continuation<? super HudService$nudgeIfNoShell$1> continuation) {
        super(2, continuation);
        this.this$0 = hudService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HudService$nudgeIfNoShell$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudService$nudgeIfNoShell$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                boolean ok = ShizukuShell.INSTANCE.selfTest();
                NotificationManager nm = (NotificationManager) this.this$0.getSystemService(NotificationManager.class);
                if (ok) {
                    nm.cancel(2);
                    return Unit.INSTANCE;
                }
                EventLog.INSTANCE.add("car screen reading unavailable: Shizuku not running or not allowed");
                nm.createNotificationChannel(new NotificationChannel("hud_nudge", "HUD warnings", 3));
                nm.notify(2, new Notification.Builder(this.this$0, "hud_nudge").setSmallIcon(android.R.drawable.stat_notify_error).setContentTitle("HUD: Waze on the car screen won't show").setContentText("Shizuku is off. Open Shizuku and tap Start (needs Wi-Fi).").setAutoCancel(true).build());
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}

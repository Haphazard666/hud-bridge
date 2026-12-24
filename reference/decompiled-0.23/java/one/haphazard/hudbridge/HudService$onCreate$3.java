package one.haphazard.hudbridge;

import androidx.core.view.MotionEventCompat;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import one.haphazard.hudbridge.hud.HudBleClient;

/* compiled from: HudService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.HudService$onCreate$3", f = "HudService.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class HudService$onCreate$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HudService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HudService$onCreate$3(HudService hudService, Continuation<? super HudService$onCreate$3> continuation) {
        super(2, continuation);
        this.this$0 = hudService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HudService$onCreate$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HudService$onCreate$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        HudBleClient hudBleClient;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                hudBleClient = this.this$0.ble;
                if (hudBleClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ble");
                    hudBleClient = null;
                }
                StateFlow<HudBleClient.State> state = hudBleClient.getState();
                final HudService hudService = this.this$0;
                this.label = 1;
                if (state.collect(new FlowCollector() { // from class: one.haphazard.hudbridge.HudService$onCreate$3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((HudBleClient.State) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(HudBleClient.State it, Continuation<? super Unit> continuation) {
                        boolean z;
                        long now;
                        if (it != HudService.INSTANCE.getHudState().getValue()) {
                            EventLog.INSTANCE.add("hud " + it);
                        }
                        HudService.INSTANCE.getHudState().setValue(it);
                        if (it == HudBleClient.State.READY) {
                            HudService hudService2 = HudService.this;
                            now = HudService.this.now();
                            hudService2.lastActive = now;
                        }
                        if (it == HudBleClient.State.READY) {
                            HudService.this.nudgeIfNoShell();
                        }
                        if (it == HudBleClient.State.READY) {
                            z = HudService.this.driveCounted;
                            if (!z) {
                                HudService.this.driveCounted = true;
                                Stats.INSTANCE.drive(HudService.this);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}

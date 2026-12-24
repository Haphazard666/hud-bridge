package one.haphazard.hudbridge;

import android.widget.Button;
import android.widget.TextView;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import one.haphazard.hudbridge.nav.NavBus;
import one.haphazard.hudbridge.nav.NavUpdate;
import one.haphazard.hudbridge.ui.ArrowView;
import one.haphazard.hudbridge.ui.HudPreviewView;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.MainActivity$onCreate$3", f = "MainActivity.kt", i = {}, l = {152}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MainActivity$onCreate$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextView $chipCar;
    final /* synthetic */ TextView $chipNotif;
    final /* synthetic */ TextView $chipWaze;
    final /* synthetic */ Button $grant;
    final /* synthetic */ HudPreviewView $hudView;
    final /* synthetic */ TextView $noCar;
    final /* synthetic */ ArrowView $phoneArrow;
    final /* synthetic */ TextView $phoneDist;
    final /* synthetic */ TextView $phoneLabel;
    final /* synthetic */ TextView $phoneText;
    final /* synthetic */ TextView $pill;
    final /* synthetic */ Button $search;
    final /* synthetic */ TextView $source;
    final /* synthetic */ TextView $tDrives;
    final /* synthetic */ TextView $tMs;
    final /* synthetic */ TextView $tOk;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$3(MainActivity mainActivity, TextView textView, TextView textView2, HudPreviewView hudPreviewView, TextView textView3, ArrowView arrowView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, Button button, Button button2, Continuation<? super MainActivity$onCreate$3> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
        this.$pill = textView;
        this.$source = textView2;
        this.$hudView = hudPreviewView;
        this.$phoneLabel = textView3;
        this.$phoneArrow = arrowView;
        this.$phoneDist = textView4;
        this.$phoneText = textView5;
        this.$tDrives = textView6;
        this.$tOk = textView7;
        this.$tMs = textView8;
        this.$chipNotif = textView9;
        this.$chipWaze = textView10;
        this.$chipCar = textView11;
        this.$noCar = textView12;
        this.$grant = button;
        this.$search = button2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$onCreate$3(this.this$0, this.$pill, this.$source, this.$hudView, this.$phoneLabel, this.$phoneArrow, this.$phoneDist, this.$phoneText, this.$tDrives, this.$tOk, this.$tMs, this.$chipNotif, this.$chipWaze, this.$chipCar, this.$noCar, this.$grant, this.$search, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MutableStateFlow<NavUpdate> current = NavBus.INSTANCE.getCurrent();
                final MainActivity mainActivity = this.this$0;
                final TextView textView = this.$pill;
                final TextView textView2 = this.$source;
                final HudPreviewView hudPreviewView = this.$hudView;
                final TextView textView3 = this.$phoneLabel;
                final ArrowView arrowView = this.$phoneArrow;
                final TextView textView4 = this.$phoneDist;
                final TextView textView5 = this.$phoneText;
                final TextView textView6 = this.$tDrives;
                final TextView textView7 = this.$tOk;
                final TextView textView8 = this.$tMs;
                final TextView textView9 = this.$chipNotif;
                final TextView textView10 = this.$chipWaze;
                final TextView textView11 = this.$chipCar;
                final TextView textView12 = this.$noCar;
                final Button button = this.$grant;
                final Button button2 = this.$search;
                this.label = 1;
                if (current.collect(new FlowCollector() { // from class: one.haphazard.hudbridge.MainActivity$onCreate$3.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                        return emit((NavUpdate) value, (Continuation<? super Unit>) $completion);
                    }

                    public final Object emit(NavUpdate it, Continuation<? super Unit> continuation) {
                        MainActivity.onCreate$render(MainActivity.this, textView, textView2, hudPreviewView, textView3, arrowView, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, button, button2);
                        return Unit.INSTANCE;
                    }
                }, this) != coroutine_suspended) {
                    break;
                } else {
                    return coroutine_suspended;
                }
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        throw new KotlinNothingValueException();
    }
}

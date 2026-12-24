package one.haphazard.hudbridge;

import android.widget.Button;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import one.haphazard.hudbridge.ui.ArrowView;
import one.haphazard.hudbridge.ui.HudPreviewView;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.MainActivity$onCreate$4", f = "MainActivity.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MainActivity$onCreate$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    MainActivity$onCreate$4(MainActivity mainActivity, TextView textView, TextView textView2, HudPreviewView hudPreviewView, TextView textView3, ArrowView arrowView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, Button button, Button button2, Continuation<? super MainActivity$onCreate$4> continuation) {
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
        return new MainActivity$onCreate$4(this.this$0, this.$pill, this.$source, this.$hudView, this.$phoneLabel, this.$phoneArrow, this.$phoneDist, this.$phoneText, this.$tDrives, this.$tOk, this.$tMs, this.$chipNotif, this.$chipWaze, this.$chipCar, this.$noCar, this.$grant, this.$search, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object $result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                $result = obj;
                break;
            case 1:
                $result = obj;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (true) {
            MainActivity mainActivity = this.this$0;
            TextView textView = this.$pill;
            TextView textView2 = this.$source;
            HudPreviewView hudPreviewView = this.$hudView;
            TextView textView3 = this.$phoneLabel;
            ArrowView arrowView = this.$phoneArrow;
            TextView textView4 = this.$phoneDist;
            TextView textView5 = this.$phoneText;
            TextView textView6 = this.$tDrives;
            TextView textView7 = this.$tOk;
            TextView textView8 = this.$tMs;
            TextView textView9 = this.$chipNotif;
            TextView textView10 = this.$chipWaze;
            Object $result2 = $result;
            MainActivity.onCreate$render(mainActivity, textView, textView2, hudPreviewView, textView3, arrowView, textView4, textView5, textView6, textView7, textView8, textView9, textView10, this.$chipCar, this.$noCar, this.$grant, this.$search);
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            $result = $result2;
        }
    }
}

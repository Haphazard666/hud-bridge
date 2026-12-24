package one.haphazard.hudbridge;

import android.widget.Button;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import one.haphazard.hudbridge.screen.ShizukuShell;
import one.haphazard.hudbridge.ui.ArrowView;
import one.haphazard.hudbridge.ui.HudPreviewView;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.MainActivity$onCreate$5", f = "MainActivity.kt", i = {}, l = {158, 159}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
final class MainActivity$onCreate$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
    MainActivity$onCreate$5(MainActivity mainActivity, TextView textView, TextView textView2, HudPreviewView hudPreviewView, TextView textView3, ArrowView arrowView, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, TextView textView10, TextView textView11, TextView textView12, Button button, Button button2, Continuation<? super MainActivity$onCreate$5> continuation) {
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
        return new MainActivity$onCreate$5(this.this$0, this.$pill, this.$source, this.$hudView, this.$phoneLabel, this.$phoneArrow, this.$phoneDist, this.$phoneText, this.$tDrives, this.$tOk, this.$tMs, this.$chipNotif, this.$chipWaze, this.$chipCar, this.$noCar, this.$grant, this.$search, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x007e -> B:7:0x0024). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            r20 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            r1 = r20
            int r2 = r1.label
            switch(r2) {
                case 0: goto L1f;
                case 1: goto L19;
                case 2: goto L13;
                default: goto Lb;
            }
        Lb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L13:
            r2 = r21
            kotlin.ResultKt.throwOnFailure(r2)
            goto L80
        L19:
            r2 = r21
            kotlin.ResultKt.throwOnFailure(r2)
            goto L40
        L1f:
            kotlin.ResultKt.throwOnFailure(r21)
            r2 = r21
        L24:
            kotlinx.coroutines.CoroutineDispatcher r3 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r3 = (kotlin.coroutines.CoroutineContext) r3
            one.haphazard.hudbridge.MainActivity$onCreate$5$1 r4 = new one.haphazard.hudbridge.MainActivity$onCreate$5$1
            r5 = 0
            r4.<init>(r5)
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r5 = r1
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6 = 1
            r1.label = r6
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r5)
            if (r3 != r0) goto L40
            return r0
        L40:
            one.haphazard.hudbridge.MainActivity r3 = r1.this$0
            android.widget.TextView r4 = r1.$pill
            android.widget.TextView r5 = r1.$source
            one.haphazard.hudbridge.ui.HudPreviewView r6 = r1.$hudView
            android.widget.TextView r7 = r1.$phoneLabel
            one.haphazard.hudbridge.ui.ArrowView r8 = r1.$phoneArrow
            android.widget.TextView r9 = r1.$phoneDist
            android.widget.TextView r10 = r1.$phoneText
            android.widget.TextView r11 = r1.$tDrives
            android.widget.TextView r12 = r1.$tOk
            android.widget.TextView r13 = r1.$tMs
            android.widget.TextView r14 = r1.$chipNotif
            android.widget.TextView r15 = r1.$chipWaze
            r20 = r2
            android.widget.TextView r2 = r1.$chipCar
            r16 = r2
            android.widget.TextView r2 = r1.$noCar
            r17 = r2
            android.widget.Button r2 = r1.$grant
            r18 = r2
            android.widget.Button r2 = r1.$search
            r19 = r2
            one.haphazard.hudbridge.MainActivity.access$onCreate$render(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r2 = r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r3 = 2
            r1.label = r3
            r3 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r2 = kotlinx.coroutines.DelayKt.delay(r3, r2)
            if (r2 != r0) goto L7e
            return r0
        L7e:
            r2 = r20
        L80:
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.MainActivity$onCreate$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "one.haphazard.hudbridge.MainActivity$onCreate$5$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: one.haphazard.hudbridge.MainActivity$onCreate$5$1, reason: invalid class name */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(ShizukuShell.INSTANCE.selfTest());
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}

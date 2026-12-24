package one.haphazard.hudbridge.screen;

import java.io.InputStream;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import rikka.shizuku.Shizuku;

/* compiled from: ShizukuShell.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\u0015\u001a\u00020\u0005J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019R#\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005@BX\u0086\u000e¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lone/haphazard/hudbridge/screen/ShizukuShell;", "", "<init>", "()V", "running", "", "ready", "request", "", "newProcess", "Ljava/lang/reflect/Method;", "kotlin.jvm.PlatformType", "getNewProcess", "()Ljava/lang/reflect/Method;", "newProcess$delegate", "Lkotlin/Lazy;", "value", "tested", "getTested", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "selfTest", "exec", "", "cmd", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ShizukuShell {
    public static final ShizukuShell INSTANCE = new ShizukuShell();

    /* renamed from: newProcess$delegate, reason: from kotlin metadata */
    private static final Lazy newProcess = LazyKt.lazy(new Function0() { // from class: one.haphazard.hudbridge.screen.ShizukuShell$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Method newProcess_delegate$lambda$4;
            newProcess_delegate$lambda$4 = ShizukuShell.newProcess_delegate$lambda$4();
            return newProcess_delegate$lambda$4;
        }
    });
    private static volatile Boolean tested;

    private ShizukuShell() {
    }

    public final boolean running() {
        Object m64constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuShell shizukuShell = this;
            m64constructorimpl = Result.m64constructorimpl(Boolean.valueOf(Shizuku.pingBinder()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m70isFailureimpl(m64constructorimpl)) {
            m64constructorimpl = false;
        }
        return ((Boolean) m64constructorimpl).booleanValue();
    }

    public final boolean ready() {
        Object m64constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuShell shizukuShell = this;
            m64constructorimpl = Result.m64constructorimpl(Boolean.valueOf(Shizuku.pingBinder() && Shizuku.checkSelfPermission() == 0));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m70isFailureimpl(m64constructorimpl)) {
            m64constructorimpl = false;
        }
        return ((Boolean) m64constructorimpl).booleanValue();
    }

    public final void request() {
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuShell shizukuShell = this;
            Shizuku.requestPermission(4711);
            Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m64constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final Method getNewProcess() {
        return (Method) newProcess.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method newProcess_delegate$lambda$4() {
        Method $this$newProcess_delegate_u24lambda_u244_u24lambda_u243 = Shizuku.class.getDeclaredMethod("newProcess", String[].class, String[].class, String.class);
        $this$newProcess_delegate_u24lambda_u244_u24lambda_u243.setAccessible(true);
        return $this$newProcess_delegate_u24lambda_u244_u24lambda_u243;
    }

    public final Boolean getTested() {
        return tested;
    }

    public final boolean selfTest() {
        boolean z = false;
        if (ready()) {
            byte[] exec = exec("echo hudbridge-ok");
            if (exec != null && StringsKt.contains$default((CharSequence) new String(exec, Charsets.UTF_8), (CharSequence) "hudbridge-ok", false, 2, (Object) null)) {
                z = true;
            }
        }
        boolean ok = z;
        tested = Boolean.valueOf(ok);
        return ok;
    }

    public final byte[] exec(String cmd) {
        Object m64constructorimpl;
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        try {
            Result.Companion companion = Result.INSTANCE;
            ShizukuShell $this$exec_u24lambda_u245 = this;
            Object invoke = $this$exec_u24lambda_u245.getNewProcess().invoke(null, new String[]{"sh", "-c", cmd}, null, null);
            Intrinsics.checkNotNull(invoke, "null cannot be cast to non-null type java.lang.Process");
            Process p = (Process) invoke;
            InputStream inputStream = p.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
            byte[] out = ByteStreamsKt.readBytes(inputStream);
            p.waitFor();
            p.destroy();
            m64constructorimpl = Result.m64constructorimpl(out);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        return (byte[]) (Result.m70isFailureimpl(m64constructorimpl) ? null : m64constructorimpl);
    }
}

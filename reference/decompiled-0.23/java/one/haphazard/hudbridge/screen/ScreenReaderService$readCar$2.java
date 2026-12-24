package one.haphazard.hudbridge.screen;

import android.graphics.Bitmap;
import com.google.mlkit.common.MlKitException;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import one.haphazard.hudbridge.Prefs;
import one.haphazard.hudbridge.nav.NavUpdate;
import one.haphazard.hudbridge.screen.CarCardReader;

/* compiled from: ScreenReaderService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lone/haphazard/hudbridge/nav/NavUpdate;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "one.haphazard.hudbridge.screen.ScreenReaderService$readCar$2", f = "ScreenReaderService.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3}, l = {167, 176, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS, 224}, m = "invokeSuspend", n = {"f", "lay", "now", "tShot", "f", "lay", "text", "meters", "mask", "dir", "mode", "now", "tShot", "f", "lay", "text", "meters", "mask", "dir", "mode", "now", "tShot", "meters", "mode", "out", "now"}, s = {"L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes4.dex */
final class ScreenReaderService$readCar$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NavUpdate>, Object> {
    long J$0;
    long J$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ ScreenReaderService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScreenReaderService$readCar$2(ScreenReaderService screenReaderService, Continuation<? super ScreenReaderService$readCar$2> continuation) {
        super(2, continuation);
        this.this$0 = screenReaderService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScreenReaderService$readCar$2 screenReaderService$readCar$2 = new ScreenReaderService$readCar$2(this.this$0, continuation);
        screenReaderService$readCar$2.L$0 = obj;
        return screenReaderService$readCar$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NavUpdate> continuation) {
        return ((ScreenReaderService$readCar$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x06e9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0672 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0594  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0422  */
    /* JADX WARN: Type inference failed for: r14v9, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v49, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0299 -> B:70:0x02a3). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 1800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.ScreenReaderService$readCar$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$4(ScreenReaderService this$0, Ref.ObjectRef $mask, Ref.ObjectRef $mode, Frame $f, CarCardReader.Layout $lay, File it) {
        HashSet hashSet;
        HashSet hashSet2;
        Bitmap cropBitmap;
        if (Prefs.INSTANCE.debugPics(this$0)) {
            hashSet = this$0.seenMasks;
            if (hashSet.add("car" + $mask.element + $mode.element)) {
                hashSet2 = this$0.seenMasks;
                if (hashSet2.size() < 400) {
                    String str = "";
                    if (!Intrinsics.areEqual($mode.element, "")) {
                        str = $mode.element + "_";
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(it, "car_" + str + $mask.element + ".png"));
                    try {
                        FileOutputStream o = fileOutputStream;
                        cropBitmap = this$0.cropBitmap($f, $lay.getCard());
                        cropBitmap.compress(Bitmap.CompressFormat.PNG, 100, o);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                    } finally {
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}

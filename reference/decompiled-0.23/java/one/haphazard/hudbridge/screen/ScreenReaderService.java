package one.haphazard.hudbridge.screen;

import android.accessibilityservice.AccessibilityService;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.Display;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.text.Text;
import com.google.mlkit.vision.text.TextRecognition;
import com.google.mlkit.vision.text.TextRecognizer;
import com.google.mlkit.vision.text.latin.TextRecognizerOptions;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import one.haphazard.hudbridge.EventLog;
import one.haphazard.hudbridge.Prefs;
import one.haphazard.hudbridge.hud.HudDirection;
import one.haphazard.hudbridge.nav.NavBus;
import one.haphazard.hudbridge.nav.NavUpdate;
import one.haphazard.hudbridge.screen.BannerReader;

/* compiled from: ScreenReaderService.kt */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 m2\u00020\u0001:\u0001mB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u001aH\u0016J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\u000e\u0010 \u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010!J\u001a\u00105\u001a\u0004\u0018\u00010/2\u0006\u00106\u001a\u00020\u00142\u0006\u00107\u001a\u00020\u0012H\u0002J\u0010\u00108\u001a\u00020\u00122\u0006\u00109\u001a\u00020\u0012H\u0002J\u0010\u0010:\u001a\u0004\u0018\u00010/H\u0082@¢\u0006\u0002\u0010!J\u001e\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020?2\u0006\u00106\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010@J\u000e\u0010H\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010!J.\u0010L\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\u00122\u0014\b\u0002\u0010N\u001a\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020\u001a0OH\u0002J\u0012\u0010R\u001a\u0004\u0018\u00010?2\u0006\u0010S\u001a\u00020\u0012H\u0002J\u0012\u0010T\u001a\u0004\u0018\u00010?2\u0006\u0010U\u001a\u00020VH\u0002J\u0018\u0010W\u001a\u00020X2\u0006\u0010>\u001a\u00020?2\u0006\u0010Y\u001a\u00020ZH\u0002J\b\u0010[\u001a\u00020\u001aH\u0002J\u0010\u0010\\\u001a\u0004\u0018\u00010XH\u0082@¢\u0006\u0002\u0010!J\u0018\u0010]\u001a\u0004\u0018\u00010/2\u0006\u0010^\u001a\u00020XH\u0082@¢\u0006\u0002\u0010_J\u001e\u0010`\u001a\u00020\u00122\u0006\u0010>\u001a\u00020?2\u0006\u0010a\u001a\u00020ZH\u0082@¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u00020\rH\u0002JK\u0010d\u001a\u00020\u001a2\u0006\u0010^\u001a\u00020X2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020\u00122\b\u0010h\u001a\u0004\u0018\u00010+2\u0006\u0010i\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010j2\b\u0010k\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0002\u0010lR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u0017j\b\u0012\u0004\u0012\u00020\u0012`\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R\u0012\u0010(\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0004\n\u0002\u0010'R\u000e\u0010)\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010B\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lone/haphazard/hudbridge/screen/ScreenReaderService;", "Landroid/accessibilityservice/AccessibilityService;", "<init>", "()V", "scope", "Lkotlinx/coroutines/CoroutineScope;", OptionalModuleUtils.OCR, "Lcom/google/mlkit/vision/text/TextRecognizer;", "getOcr", "()Lcom/google/mlkit/vision/text/TextRecognizer;", "ocr$delegate", "Lkotlin/Lazy;", "misses", "", "carMisses", "errorLogged", "", "lastLogged", "", "lastCropAt", "", "cropIndex", "seenMasks", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "onServiceConnected", "", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onInterrupt", "onDestroy", "loop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "carDisplayId", "carDisplayAt", "lastDisplays", "carTick", "carEtaSec", "Ljava/lang/Integer;", "carRemainM", "lastCarLog", "carDir", "Lone/haphazard/hudbridge/hud/HudDirection;", "carDirAt", "carDirDist", "carLast", "Lone/haphazard/hudbridge/nav/NavUpdate;", "carLastAt", "capMs", "workMs", "timed", "timedAt", "heldCar", "now", "why", "fixDigits", "t", "readCar", "tripSaved", "carRemainAt", "readTripLine", "f", "Lone/haphazard/hudbridge/screen/Frame;", "(Lone/haphazard/hudbridge/screen/Frame;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapsAt", "mapsDisplayId", "mapsDisplayAt", "mapsErr", "mapsSaved", "mapsLogged", "mapsListLogged", "readMapsTrip", "etaJumps", "remainJumps", "carTripRaw", "carLog", "line", "extra", "Lkotlin/Function1;", "Ljava/io/File;", "rawOk", "shot", "id", "parseRaw", "b", "", "cropBitmap", "Landroid/graphics/Bitmap;", "c", "Lone/haphazard/hudbridge/screen/BannerReader$Box;", "clearOurs", "capture", "read", "bmp", "(Landroid/graphics/Bitmap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recognise", "box", "(Lone/haphazard/hudbridge/screen/Frame;Lone/haphazard/hudbridge/screen/BannerReader$Box;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "statusBarHeight", "debug", "bn", "Lone/haphazard/hudbridge/screen/BannerReader$Banner;", "mask", "dir", "text", "Lone/haphazard/hudbridge/screen/BannerReader$DistanceLine;", "meters", "(Landroid/graphics/Bitmap;Lone/haphazard/hudbridge/screen/BannerReader$Banner;Ljava/lang/String;Lone/haphazard/hudbridge/hud/HudDirection;Ljava/lang/String;Lone/haphazard/hudbridge/screen/BannerReader$DistanceLine;Ljava/lang/Integer;)V", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ScreenReaderService extends AccessibilityService {
    public static final String AA_SOURCE = "waze-aa";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long INTERVAL_MS = 1100;
    private static final int MAX_MISSES = 5;
    public static final String SOURCE = "waze-screen";
    private static final String TAG = "HudScreen";
    private static final int TOP_PERCENT = 30;
    private static final String WAZE = "com.waze";
    private static volatile ScreenReaderService instance;
    private long capMs;
    private HudDirection carDir;
    private long carDirAt;
    private int carDirDist;
    private long carDisplayAt;
    private String carDisplayId;
    private Integer carEtaSec;
    private NavUpdate carLast;
    private long carLastAt;
    private int carMisses;
    private long carRemainAt;
    private Integer carRemainM;
    private int carTick;
    private int cropIndex;
    private boolean errorLogged;
    private int etaJumps;
    private long lastCropAt;
    private long mapsAt;
    private long mapsDisplayAt;
    private String mapsDisplayId;
    private boolean mapsErr;
    private boolean mapsListLogged;
    private int mapsLogged;
    private int mapsSaved;
    private int misses;
    private boolean rawOk;
    private int remainJumps;
    private int timed;
    private long timedAt;
    private int tripSaved;
    private long workMs;
    private final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()));

    /* renamed from: ocr$delegate, reason: from kotlin metadata */
    private final Lazy ocr = LazyKt.lazy(new Function0() { // from class: one.haphazard.hudbridge.screen.ScreenReaderService$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TextRecognizer ocr_delegate$lambda$0;
            ocr_delegate$lambda$0 = ScreenReaderService.ocr_delegate$lambda$0();
            return ocr_delegate$lambda$0;
        }
    });
    private String lastLogged = "";
    private final HashSet<String> seenMasks = new HashSet<>();
    private String lastDisplays = "";
    private String lastCarLog = "";
    private String carTripRaw = "";

    /* JADX INFO: Access modifiers changed from: private */
    public final TextRecognizer getOcr() {
        return (TextRecognizer) this.ocr.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextRecognizer ocr_delegate$lambda$0() {
        return TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS);
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        instance = this;
        EventLog.INSTANCE.init(this);
        EventLog.INSTANCE.add("screen reader on");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new ScreenReaderService$onServiceConnected$1(this, null), 3, null);
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onAccessibilityEvent(AccessibilityEvent event) {
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
    }

    @Override // android.app.Service
    public void onDestroy() {
        instance = null;
        CoroutineScopeKt.cancel$default(this.scope, null, 1, null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenReaderService $this$onDestroy_u24lambda_u241 = this;
            $this$onDestroy_u24lambda_u241.getOcr().close();
            Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x01b2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2 != null ? r2.getSource() : null, one.haphazard.hudbridge.screen.ScreenReaderService.AA_SOURCE) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        r12.carMisses = 0;
        one.haphazard.hudbridge.nav.NavBus.INSTANCE.getCurrent().setValue(r0);
        r2 = r3;
        r3 = r4;
        r4 = r5;
        r5 = r10;
        r10 = 1;
        r0 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x02b1 -> B:15:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x02d9 -> B:13:0x0309). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02fb -> B:12:0x02fe). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loop(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.ScreenReaderService.loop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavUpdate heldCar(long now, String why) {
        carLog$default(this, now, "-\t-\t" + why + "\t-\t-\t-\tmiss", null, 4, null);
        NavUpdate navUpdate = this.carLast;
        if (navUpdate != null) {
            if (now - this.carLastAt < CoroutineLiveDataKt.DEFAULT_TIMEOUT) {
                return navUpdate;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fixDigits(String t) {
        MatchResult m = Regex.find$default(new Regex("^\\s*([0-9OoIl.,]+)\\s*(km|m)\\b", RegexOption.IGNORE_CASE), t, 0, 2, null);
        if (m == null) {
            return t;
        }
        String num = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(m.getGroupValues().get(1), 'O', '0', false, 4, (Object) null), 'o', '0', false, 4, (Object) null), 'I', '1', false, 4, (Object) null), 'l', '1', false, 4, (Object) null);
        return num + " " + ((Object) m.getGroupValues().get(2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readCar(Continuation<? super NavUpdate> continuation) {
        Display[] displays = ((DisplayManager) getSystemService(DisplayManager.class)).getDisplays();
        Intrinsics.checkNotNull(displays);
        Collection destination$iv$iv = new ArrayList();
        for (Display display : displays) {
            if (display.getDisplayId() != 0) {
                destination$iv$iv.add(display);
            }
        }
        String names = CollectionsKt.joinToString$default((List) destination$iv$iv, null, null, null, 0, null, new Function1() { // from class: one.haphazard.hudbridge.screen.ScreenReaderService$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                CharSequence readCar$lambda$9;
                readCar$lambda$9 = ScreenReaderService.readCar$lambda$9((Display) obj);
                return readCar$lambda$9;
            }
        }, 31, null);
        if (!Intrinsics.areEqual(names, this.lastDisplays)) {
            this.lastDisplays = names;
            EventLog.INSTANCE.add("car displays: [" + names + "]");
        }
        if (!StringsKt.contains$default((CharSequence) names, (CharSequence) "", false, 2, (Object) null)) {
            return null;
        }
        NavUpdate cur = NavBus.INSTANCE.getCurrent().getValue();
        if (cur != null && !Intrinsics.areEqual(cur.getSource(), AA_SOURCE)) {
            return null;
        }
        if (ShizukuShell.INSTANCE.ready()) {
            return BuildersKt.withContext(Dispatchers.getIO(), new ScreenReaderService$readCar$2(this, null), continuation);
        }
        if (!Intrinsics.areEqual(this.lastCarLog, "noshizuku")) {
            this.lastCarLog = "noshizuku";
            EventLog.INSTANCE.add("car reader: Shizuku not available");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence readCar$lambda$9(Display it) {
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return StringsKt.trimEnd(StringsKt.substringAfterLast$default(name, '.', (String) null, 2, (Object) null), '}');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00b6, code lost:
    
        if (r5.etaJumps >= 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0106, code lost:
    
        if (r5.remainJumps >= 3) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readTripLine(one.haphazard.hudbridge.screen.Frame r20, long r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.ScreenReaderService.readTripLine(one.haphazard.hudbridge.screen.Frame, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readMapsTrip(Continuation<? super Unit> continuation) {
        long now = System.currentTimeMillis();
        if (now - this.mapsAt < 10000) {
            return Unit.INSTANCE;
        }
        this.mapsAt = now;
        if (!StringsKt.contains$default((CharSequence) this.lastDisplays, (CharSequence) "GmmCarProjectionService", false, 2, (Object) null) || !ShizukuShell.INSTANCE.ready()) {
            return Unit.INSTANCE;
        }
        Object withContext = BuildersKt.withContext(Dispatchers.getIO(), new ScreenReaderService$readMapsTrip$2(this, now, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void carLog$default(ScreenReaderService screenReaderService, long j, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: one.haphazard.hudbridge.screen.ScreenReaderService$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit carLog$lambda$12;
                    carLog$lambda$12 = ScreenReaderService.carLog$lambda$12((File) obj2);
                    return carLog$lambda$12;
                }
            };
        }
        screenReaderService.carLog(j, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit carLog$lambda$12(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void carLog(long now, String line, Function1<? super File, Unit> extra) {
        if (Intrinsics.areEqual(line, this.lastCarLog)) {
            return;
        }
        this.lastCarLog = line;
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenReaderService $this$carLog_u24lambda_u2414 = this;
            File dir0 = new File($this$carLog_u24lambda_u2414.getExternalFilesDir(null), "screen");
            dir0.mkdirs();
            FilesKt.appendText$default(new File(dir0, "car-log.tsv"), now + "\t" + line + "\n", null, 2, null);
            extra.invoke(dir0);
            Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m64constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Frame shot(String id) {
        Bitmap bmp;
        if (this.rawOk) {
            byte[] raw = ShizukuShell.INSTANCE.exec("screencap -d " + id);
            if (raw == null) {
                return null;
            }
            Frame it = parseRaw(raw);
            if (it != null) {
                return it;
            }
            this.rawOk = false;
            EventLog.INSTANCE.add("car reader: raw picture not usable (" + raw.length + " bytes), using PNG from now on");
        }
        byte[] png = ShizukuShell.INSTANCE.exec("screencap -d " + id + " -p");
        if (png == null || (bmp = BitmapFactory.decodeByteArray(png, 0, png.length)) == null) {
            return null;
        }
        int[] px = new int[bmp.getWidth() * bmp.getHeight()];
        bmp.getPixels(px, 0, bmp.getWidth(), 0, 0, bmp.getWidth(), bmp.getHeight());
        Frame frame = new Frame(bmp.getWidth(), bmp.getHeight(), px);
        bmp.recycle();
        return frame;
    }

    private final Frame parseRaw(byte[] b) {
        if (b.length < 16) {
            return null;
        }
        ByteBuffer bb = ByteBuffer.wrap(b).order(ByteOrder.LITTLE_ENDIAN);
        boolean z = false;
        int w = bb.getInt(0);
        int h = bb.getInt(4);
        if (100 <= w && w < 8001) {
            if (100 <= h && h < 8001) {
                z = true;
            }
            if (z && bb.getInt(8) == 1) {
                int n = w * h;
                int length = b.length;
                int i = 12;
                if (length != (n * 4) + 12) {
                    if (length != (n * 4) + 16) {
                        return null;
                    }
                    i = 16;
                }
                int i2 = i;
                int[] px = new int[n];
                for (int k = 0; k < n; k++) {
                    px[k] = ((b[i2] & UByte.MAX_VALUE) << 16) | ViewCompat.MEASURED_STATE_MASK | ((b[i2 + 1] & UByte.MAX_VALUE) << 8) | (b[i2 + 2] & UByte.MAX_VALUE);
                    i2 += 4;
                }
                return new Frame(w, h, px);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap cropBitmap(Frame f, BannerReader.Box c) {
        int[] px = new int[c.getW() * c.getH()];
        int h = c.getH();
        for (int y = 0; y < h; y++) {
            System.arraycopy(f.getPx(), ((c.getY0() + y) * f.getW()) + c.getX0(), px, c.getW() * y, c.getW());
        }
        int y2 = c.getW();
        Bitmap createBitmap = Bitmap.createBitmap(px, y2, c.getH(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        return createBitmap;
    }

    private final void clearOurs() {
        NavUpdate value = NavBus.INSTANCE.getCurrent().getValue();
        if (Intrinsics.areEqual(value != null ? value.getSource() : null, SOURCE)) {
            NavBus.INSTANCE.getCurrent().setValue(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object capture(Continuation<? super Bitmap> continuation) {
        Object m64constructorimpl;
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenReaderService $this$capture_u24lambda_u2419_u24lambda_u2417 = this;
            $this$capture_u24lambda_u2419_u24lambda_u2417.takeScreenshot(0, $this$capture_u24lambda_u2419_u24lambda_u2417.getMainExecutor(), new AccessibilityService.TakeScreenshotCallback() { // from class: one.haphazard.hudbridge.screen.ScreenReaderService$capture$2$1$1
                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onSuccess(AccessibilityService.ScreenshotResult result) {
                    Object m64constructorimpl2;
                    Intrinsics.checkNotNullParameter(result, "result");
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        ScreenReaderService$capture$2$1$1 screenReaderService$capture$2$1$1 = this;
                        Bitmap hw = Bitmap.wrapHardwareBuffer(result.getHardwareBuffer(), result.getColorSpace());
                        Bitmap soft = hw != null ? hw.copy(Bitmap.Config.ARGB_8888, false) : null;
                        if (hw != null) {
                            hw.recycle();
                        }
                        m64constructorimpl2 = Result.m64constructorimpl(soft);
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        m64constructorimpl2 = Result.m64constructorimpl(ResultKt.createFailure(th));
                    }
                    Bitmap bmp = (Bitmap) (Result.m70isFailureimpl(m64constructorimpl2) ? null : m64constructorimpl2);
                    result.getHardwareBuffer().close();
                    if (cont.isActive()) {
                        CancellableContinuation<Bitmap> cancellableContinuation = cont;
                        Result.Companion companion4 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m64constructorimpl(bmp));
                    }
                }

                @Override // android.accessibilityservice.AccessibilityService.TakeScreenshotCallback
                public void onFailure(int errorCode) {
                    Log.w("HudScreen", "screenshot failed " + errorCode);
                    if (cont.isActive()) {
                        CancellableContinuation<Bitmap> cancellableContinuation = cont;
                        Result.Companion companion2 = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m64constructorimpl(null));
                    }
                }
            });
            m64constructorimpl = Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m67exceptionOrNullimpl(m64constructorimpl) != null && cont.isActive()) {
            Result.Companion companion3 = Result.INSTANCE;
            cont.resumeWith(Result.m64constructorimpl(null));
        }
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x012e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object read(android.graphics.Bitmap r30, kotlin.coroutines.Continuation<? super one.haphazard.hudbridge.nav.NavUpdate> r31) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.screen.ScreenReaderService.read(android.graphics.Bitmap, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object recognise(Frame f, BannerReader.Box box, Continuation<? super String> continuation) {
        int scale = Math.max(1, 96 / RangesKt.coerceAtLeast(box.getH(), 1));
        int ow = (box.getW() * scale) + (32 * 2);
        int oh = (box.getH() * scale) + (32 * 2);
        int i = ow * oh;
        int[] o = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            o[i2] = -1;
        }
        int h = box.getH() * scale;
        for (int y = 0; y < h; y++) {
            int sy = box.getY0() + (y / scale);
            if (sy >= 0 && sy < f.getRows()) {
                int w = box.getW() * scale;
                for (int x = 0; x < w; x++) {
                    int sx = box.getX0() + (x / scale);
                    if ((sx >= 0 && sx < f.getW()) && BannerReader.INSTANCE.isWhite(f.at(sx, sy))) {
                        o[((y + 32) * ow) + x + 32] = -16777216;
                    }
                }
            }
        }
        Bitmap out = Bitmap.createBitmap(o, ow, oh, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(out, "createBitmap(...)");
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        getOcr().process(InputImage.fromBitmap(out, 0)).addOnSuccessListener(new ScreenReaderService$sam$com_google_android_gms_tasks_OnSuccessListener$0(new Function1<Text, Unit>() { // from class: one.haphazard.hudbridge.screen.ScreenReaderService$recognise$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Text text) {
                invoke2(text);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Text it) {
                if (cont.isActive()) {
                    CancellableContinuation<String> cancellableContinuation = cont;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m64constructorimpl(it.getText()));
                }
            }
        })).addOnFailureListener(new OnFailureListener() { // from class: one.haphazard.hudbridge.screen.ScreenReaderService$recognise$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (cont.isActive()) {
                    CancellableContinuation<String> cancellableContinuation = cont;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m64constructorimpl(""));
                }
            }
        });
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    private final int statusBarHeight() {
        int id = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (id > 0) {
            return getResources().getDimensionPixelSize(id);
        }
        return 0;
    }

    private final void debug(Bitmap bmp, BannerReader.Banner bn, String mask, HudDirection dir, String text, BannerReader.DistanceLine line, Integer meters) {
        StringBuilder append;
        try {
            Result.Companion companion = Result.INSTANCE;
            ScreenReaderService $this$debug_u24lambda_u2425 = this;
            File $this$debug_u24lambda_u2425_u24lambda_u2423 = new File($this$debug_u24lambda_u2425.getExternalFilesDir(null), "screen");
            $this$debug_u24lambda_u2425_u24lambda_u2423.mkdirs();
            String row = mask + "\t" + (dir == null ? "UNKNOWN" : dir) + "\t" + StringsKt.replace$default(text, '\n', ' ', false, 4, (Object) null) + "\t" + (line != null ? Boolean.valueOf(line.getHasDot()) : null) + "\t" + (line != null ? Float.valueOf(line.getUnitRatio()) : null) + "\t" + (meters == null ? "-" : meters);
            long now = System.currentTimeMillis();
            boolean newMask = $this$debug_u24lambda_u2425.seenMasks.add(mask);
            if (!Intrinsics.areEqual(row, $this$debug_u24lambda_u2425.lastLogged)) {
                $this$debug_u24lambda_u2425.lastLogged = row;
                FilesKt.appendText$default(new File($this$debug_u24lambda_u2425_u24lambda_u2423, "log.tsv"), now + "\t" + row + "\n", null, 2, null);
            }
            if (Prefs.INSTANCE.debugPics($this$debug_u24lambda_u2425)) {
                if (!newMask && now - $this$debug_u24lambda_u2425.lastCropAt <= 15000) {
                }
                $this$debug_u24lambda_u2425.lastCropAt = now;
                if (newMask) {
                    append = new StringBuilder().append("arrow_").append(mask).append(".png");
                } else {
                    int i = $this$debug_u24lambda_u2425.cropIndex;
                    $this$debug_u24lambda_u2425.cropIndex = i + 1;
                    append = new StringBuilder().append("banner_").append(i % 60).append(".png");
                }
                String name = append.toString();
                try {
                    Bitmap crop = Bitmap.createBitmap(bmp, 0, bn.getTop(), bmp.getWidth(), bn.getBottom() - bn.getTop());
                    Intrinsics.checkNotNullExpressionValue(crop, "createBitmap(...)");
                    FileOutputStream fileOutputStream = new FileOutputStream(new File($this$debug_u24lambda_u2425_u24lambda_u2423, name));
                    try {
                        FileOutputStream it = fileOutputStream;
                        crop.compress(Bitmap.CompressFormat.PNG, 100, it);
                        CloseableKt.closeFinally(fileOutputStream, null);
                    } finally {
                    }
                } catch (Throwable th) {
                    th = th;
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m64constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            }
            Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* compiled from: ScreenReaderService.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lone/haphazard/hudbridge/screen/ScreenReaderService$Companion;", "", "<init>", "()V", "TAG", "", "WAZE", "SOURCE", "AA_SOURCE", "INTERVAL_MS", "", "TOP_PERCENT", "", "MAX_MISSES", "instance", "Lone/haphazard/hudbridge/screen/ScreenReaderService;", "isOn", "", "()Z", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isOn() {
            return ScreenReaderService.instance != null;
        }
    }
}

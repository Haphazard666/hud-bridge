package one.haphazard.hudbridge;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import one.haphazard.hudbridge.screen.ShizukuShell;
import one.haphazard.hudbridge.ui.ArrowView;
import one.haphazard.hudbridge.ui.C;
import one.haphazard.hudbridge.ui.HudPreviewView;
import one.haphazard.hudbridge.ui.UiKt;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\fH\u0002J\u001e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u0016H\u0002R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R(\u0010\b\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0006 \n*\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00050\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lone/haphazard/hudbridge/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "perms", "", "", "[Ljava/lang/String;", "askPerms", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "hasBluetooth", "", "startHud", "button", "Landroid/widget/Button;", "text", "onClick", "Lkotlin/Function0;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MainActivity extends AppCompatActivity {
    private final ActivityResultLauncher<String[]> askPerms;
    private final String[] perms = {"android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.POST_NOTIFICATIONS"};

    public MainActivity() {
        ActivityResultLauncher<String[]> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                MainActivity.this.startHud();
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.askPerms = registerForActivityResult;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventLog.INSTANCE.init(this);
        TextView $this$onCreate_u24lambda_u241 = UiKt.label(this, "", 16.0f, C.TEXT, true);
        $this$onCreate_u24lambda_u241.setPadding(UiKt.dp(this, 16), UiKt.dp(this, 10), UiKt.dp(this, 16), UiKt.dp(this, 10));
        TextView source = UiKt.label$default(this, "", 14.0f, 0, false, 12, null);
        TextView hudLabel = UiKt.label$default(this, "ON THE HUD NOW", 13.0f, 0, false, 12, null);
        HudPreviewView hudView = new HudPreviewView(this);
        TextView phoneLabel = UiKt.label$default(this, "ON THE PHONE", 13.0f, 0, false, 12, null);
        ArrowView phoneArrow = new ArrowView(this);
        TextView phoneDist = UiKt.condensed$default(this, "", 52.0f, 0, 4, null);
        TextView phoneText = UiKt.label(this, "", 20.0f, C.TEXT, true);
        LinearLayout $this$onCreate_u24lambda_u245 = UiKt.card$default(this, C.CARD, 24, 20, 16, null, 16, null);
        phoneArrow.setLayoutParams(new LinearLayout.LayoutParams(UiKt.dp(this, 84), UiKt.dp(this, 84)));
        Unit unit = Unit.INSTANCE;
        phoneDist.setPadding(UiKt.dp(this, 14), 0, 0, 0);
        Unit unit2 = Unit.INSTANCE;
        $this$onCreate_u24lambda_u245.addView(UiKt.row(this, phoneArrow, phoneDist));
        phoneText.setPadding(0, UiKt.dp(this, 6), 0, 0);
        $this$onCreate_u24lambda_u245.addView(phoneText);
        TextView tDrives = UiKt.condensed$default(this, "0", 26.0f, 0, 4, null);
        TextView tOk = UiKt.condensed$default(this, "-", 26.0f, 0, 4, null);
        TextView tMs = UiKt.condensed$default(this, "-", 26.0f, 0, 4, null);
        LinearLayout $this$onCreate_u24lambda_u248 = UiKt.row(this, onCreate$tile(this, tDrives, "drives today"), onCreate$tile(this, tOk, "readings OK"), onCreate$tile(this, tMs, "per reading"));
        Iterable $this$forEach$iv = RangesKt.until(0, $this$onCreate_u24lambda_u248.getChildCount());
        Iterator<Integer> it = $this$forEach$iv.iterator();
        while (it.hasNext()) {
            int element$iv = ((IntIterator) it).nextInt();
            View childAt = $this$onCreate_u24lambda_u248.getChildAt(element$iv);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            UiKt.weight(childAt, 1.0f, element$iv == 0 ? 0 : 8);
        }
        TextView chipNotif = UiKt.label(this, "", 13.0f, C.TEXT, true);
        TextView chipWaze = UiKt.label(this, "", 13.0f, C.TEXT, true);
        TextView chipCar = UiKt.label(this, "", 13.0f, C.TEXT, true);
        LinearLayout chips = UiKt.row(this, onCreate$chip(this, chipNotif, new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$11;
                onCreate$lambda$11 = MainActivity.onCreate$lambda$11(MainActivity.this);
                return onCreate$lambda$11;
            }
        }), onCreate$chip(this, chipWaze, new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$12;
                onCreate$lambda$12 = MainActivity.onCreate$lambda$12(MainActivity.this);
                return onCreate$lambda$12;
            }
        }), onCreate$chip(this, chipCar, new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$13;
                onCreate$lambda$13 = MainActivity.onCreate$lambda$13();
                return onCreate$lambda$13;
            }
        }));
        LinearLayout $this$onCreate_u24lambda_u2415 = chips;
        int i = 0;
        Iterable $this$forEach$iv2 = RangesKt.until(0, $this$onCreate_u24lambda_u2415.getChildCount());
        Iterator<Integer> it2 = $this$forEach$iv2.iterator();
        while (it2.hasNext()) {
            int element$iv2 = ((IntIterator) it2).nextInt();
            View childAt2 = $this$onCreate_u24lambda_u2415.getChildAt(element$iv2);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
            LinearLayout $this$onCreate_u24lambda_u24152 = $this$onCreate_u24lambda_u2415;
            UiKt.weight(childAt2, 1.0f, element$iv2 == 0 ? 0 : 8);
            $this$onCreate_u24lambda_u2415 = $this$onCreate_u24lambda_u24152;
            i = i;
        }
        Button grant = button("Allow Bluetooth", new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$16;
                onCreate$lambda$16 = MainActivity.onCreate$lambda$16(MainActivity.this);
                return onCreate$lambda$16;
            }
        });
        TextView noCar = UiKt.label$default(this, "", 14.0f, C.YELLOW, false, 8, null);
        Button search = button("Look for the HUD now", new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$17;
                onCreate$lambda$17 = MainActivity.onCreate$lambda$17(MainActivity.this);
                return onCreate$lambda$17;
            }
        });
        TextView version = UiKt.label$default(this, "v" + getPackageManager().getPackageInfo(getPackageName(), 0).versionName, 12.0f, 0, false, 12, null);
        Button it3 = button("Settings", new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$18;
                onCreate$lambda$18 = MainActivity.onCreate$lambda$18(MainActivity.this);
                return onCreate$lambda$18;
            }
        });
        UiKt.weight$default(it3, 1.0f, 0, 2, null);
        Unit unit3 = Unit.INSTANCE;
        Button it4 = button("Log", new Function0() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onCreate$lambda$20;
                onCreate$lambda$20 = MainActivity.onCreate$lambda$20(MainActivity.this);
                return onCreate$lambda$20;
            }
        });
        UiKt.weight(it4, 1.0f, 10);
        Unit unit4 = Unit.INSTANCE;
        LinearLayout nav = UiKt.row(this, it3, it4);
        LinearLayout $this$onCreate_u24lambda_u2423 = new LinearLayout(this);
        $this$onCreate_u24lambda_u2423.setOrientation(1);
        $this$onCreate_u24lambda_u2423.setPadding(UiKt.dp(this, 20), UiKt.dp(this, 24), UiKt.dp(this, 20), UiKt.dp(this, 24));
        source.setPadding(UiKt.dp(this, 14), 0, 0, 0);
        Unit unit5 = Unit.INSTANCE;
        LinearLayout top = UiKt.row(this, $this$onCreate_u24lambda_u241, source);
        $this$onCreate_u24lambda_u2423.addView(top);
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 14);
        $this$onCreate_u24lambda_u2423.addView(hudLabel);
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 6);
        $this$onCreate_u24lambda_u2423.addView(hudView, new LinearLayout.LayoutParams(-1, -2));
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 16);
        $this$onCreate_u24lambda_u2423.addView(phoneLabel);
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 6);
        $this$onCreate_u24lambda_u2423.addView($this$onCreate_u24lambda_u245, new LinearLayout.LayoutParams(-1, -2));
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 14);
        $this$onCreate_u24lambda_u2423.addView($this$onCreate_u24lambda_u248, new LinearLayout.LayoutParams(-1, -2));
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 12);
        $this$onCreate_u24lambda_u2423.addView(chips, new LinearLayout.LayoutParams(-1, -2));
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 12);
        $this$onCreate_u24lambda_u2423.addView(noCar);
        $this$onCreate_u24lambda_u2423.addView(grant, new LinearLayout.LayoutParams(-1, -2));
        $this$onCreate_u24lambda_u2423.addView(search, new LinearLayout.LayoutParams(-1, -2));
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 10);
        $this$onCreate_u24lambda_u2423.addView(nav, new LinearLayout.LayoutParams(-1, -2));
        UiKt.gap($this$onCreate_u24lambda_u2423, this, 10);
        $this$onCreate_u24lambda_u2423.addView(version);
        ScrollView $this$onCreate_u24lambda_u2424 = new ScrollView(this);
        $this$onCreate_u24lambda_u2424.setBackgroundColor(C.BG);
        $this$onCreate_u24lambda_u2424.setFillViewport(true);
        $this$onCreate_u24lambda_u2424.addView($this$onCreate_u24lambda_u2423);
        setContentView($this$onCreate_u24lambda_u2424);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MainActivity$onCreate$2(this, $this$onCreate_u24lambda_u241, source, hudView, phoneLabel, phoneArrow, phoneDist, phoneText, tDrives, tOk, tMs, chipNotif, chipWaze, chipCar, noCar, grant, search, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MainActivity$onCreate$3(this, $this$onCreate_u24lambda_u241, source, hudView, phoneLabel, phoneArrow, phoneDist, phoneText, tDrives, tOk, tMs, chipNotif, chipWaze, chipCar, noCar, grant, search, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MainActivity$onCreate$4(this, $this$onCreate_u24lambda_u241, source, hudView, phoneLabel, phoneArrow, phoneDist, phoneText, tDrives, tOk, tMs, chipNotif, chipWaze, chipCar, noCar, grant, search, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new MainActivity$onCreate$5(this, $this$onCreate_u24lambda_u241, source, hudView, phoneLabel, phoneArrow, phoneDist, phoneText, tDrives, tOk, tMs, chipNotif, chipWaze, chipCar, noCar, grant, search, null), 3, null);
    }

    private static final LinearLayout onCreate$tile(MainActivity this$0, TextView v, String cap) {
        LinearLayout $this$onCreate_u24tile_u24lambda_u246 = UiKt.card$default(this$0, C.CARD, 16, 14, 8, null, 16, null);
        $this$onCreate_u24tile_u24lambda_u246.addView(v);
        $this$onCreate_u24tile_u24lambda_u246.addView(UiKt.label$default(this$0, cap, 12.0f, 0, false, 12, null));
        return $this$onCreate_u24tile_u24lambda_u246;
    }

    private static final LinearLayout onCreate$chip(MainActivity this$0, TextView t, final Function0<Unit> function0) {
        LinearLayout $this$onCreate_u24chip_u24lambda_u2410 = UiKt.card$default(this$0, C.CARD, 14, 10, 12, null, 16, null);
        t.setMaxLines(1);
        t.setTextSize(15.0f);
        t.setGravity(17);
        $this$onCreate_u24chip_u24lambda_u2410.setGravity(17);
        $this$onCreate_u24chip_u24lambda_u2410.addView(t, new LinearLayout.LayoutParams(-1, -2));
        $this$onCreate_u24chip_u24lambda_u2410.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return $this$onCreate_u24chip_u24lambda_u2410;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$11(MainActivity this$0) {
        this$0.startActivity(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$12(MainActivity this$0) {
        this$0.startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$13() {
        ShizukuShell.INSTANCE.request();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$16(MainActivity this$0) {
        this$0.askPerms.launch(this$0.perms);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$17(MainActivity this$0) {
        this$0.startHud();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$18(MainActivity this$0) {
        this$0.startActivity(new Intent(this$0, (Class<?>) SettingsActivity.class));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$20(MainActivity this$0) {
        this$0.startActivity(new Intent(this$0, (Class<?>) LogActivity.class));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x013c, code lost:
    
        if (r0 == null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x02cf, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) one.haphazard.hudbridge.screen.ShizukuShell.INSTANCE.getTested(), (java.lang.Object) true) != false) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x00f3, code lost:
    
        if (r15.equals("test") == false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onCreate$render(one.haphazard.hudbridge.MainActivity r27, android.widget.TextView r28, android.widget.TextView r29, one.haphazard.hudbridge.ui.HudPreviewView r30, android.widget.TextView r31, one.haphazard.hudbridge.ui.ArrowView r32, android.widget.TextView r33, android.widget.TextView r34, android.widget.TextView r35, android.widget.TextView r36, android.widget.TextView r37, android.widget.TextView r38, android.widget.TextView r39, android.widget.TextView r40, android.widget.TextView r41, android.widget.Button r42, android.widget.Button r43) {
        /*
            Method dump skipped, instructions count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.MainActivity.onCreate$render(one.haphazard.hudbridge.MainActivity, android.widget.TextView, android.widget.TextView, one.haphazard.hudbridge.ui.HudPreviewView, android.widget.TextView, one.haphazard.hudbridge.ui.ArrowView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.TextView, android.widget.Button, android.widget.Button):void");
    }

    private final boolean hasBluetooth() {
        Iterable $this$all$iv = ArraysKt.take(this.perms, 2);
        if (($this$all$iv instanceof Collection) && ((Collection) $this$all$iv).isEmpty()) {
            return true;
        }
        for (Object element$iv : $this$all$iv) {
            String it = (String) element$iv;
            String it2 = checkSelfPermission(it) == 0 ? 1 : null;
            if (it2 == null) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startHud() {
        if (hasBluetooth()) {
            startForegroundService(new Intent(this, (Class<?>) HudService.class));
        }
    }

    private final Button button(String text, final Function0<Unit> onClick) {
        Button $this$button_u24lambda_u2428 = new Button(this);
        $this$button_u24lambda_u2428.setText(text);
        $this$button_u24lambda_u2428.setAllCaps(false);
        $this$button_u24lambda_u2428.setTextSize(15.0f);
        $this$button_u24lambda_u2428.setTextColor(C.TEXT);
        $this$button_u24lambda_u2428.setBackground(UiKt.box$default(this, C.CARD2, 14, null, 0, 12, null));
        $this$button_u24lambda_u2428.setGravity(17);
        $this$button_u24lambda_u2428.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.MainActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return $this$button_u24lambda_u2428;
    }
}

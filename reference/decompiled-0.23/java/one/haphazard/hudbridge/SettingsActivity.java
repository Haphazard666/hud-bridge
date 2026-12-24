package one.haphazard.hudbridge;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.ConnectionResult;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;
import one.haphazard.hudbridge.hud.HudDirection;
import one.haphazard.hudbridge.nav.NavBus;
import one.haphazard.hudbridge.nav.NavUpdate;
import one.haphazard.hudbridge.screen.ShizukuShell;
import one.haphazard.hudbridge.ui.C;
import one.haphazard.hudbridge.ui.UiKt;

/* compiled from: SettingsActivity.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0002J,\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00070\u0012H\u0002J0\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0002J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0002J\u001e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lone/haphazard/hudbridge/SettingsActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "col", "Landroid/widget/LinearLayout;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "build", "toggle", "title", "", DebugKt.DEBUG_PROPERTY_VALUE_ON, "", "set", "Lkotlin/Function1;", "value", "v", "vColor", "", "click", "Lkotlin/Function0;", "pillButton", "Landroid/widget/TextView;", "t", "outlineButton", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SettingsActivity extends AppCompatActivity {
    private LinearLayout col;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventLog.INSTANCE.init(this);
        LinearLayout $this$onCreate_u24lambda_u240 = new LinearLayout(this);
        $this$onCreate_u24lambda_u240.setOrientation(1);
        $this$onCreate_u24lambda_u240.setPadding(UiKt.dp(this, 20), UiKt.dp(this, 24), UiKt.dp(this, 20), UiKt.dp(this, 24));
        this.col = $this$onCreate_u24lambda_u240;
        ScrollView $this$onCreate_u24lambda_u241 = new ScrollView(this);
        $this$onCreate_u24lambda_u241.setBackgroundColor(C.BG);
        $this$onCreate_u24lambda_u241.setFillViewport(true);
        LinearLayout linearLayout = this.col;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout = null;
        }
        $this$onCreate_u24lambda_u241.addView(linearLayout);
        setContentView($this$onCreate_u24lambda_u241);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        build();
    }

    private final void build() {
        Object m64constructorimpl;
        LinearLayout linearLayout = this.col;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        LinearLayout linearLayout2 = this.col;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout2 = null;
        }
        String str = UiKt.OFF;
        TextView it = UiKt.label$default(this, UiKt.OFF, 1.0f, 0, false, 12, null);
        it.setVisibility(8);
        Unit unit = Unit.INSTANCE;
        int i = 0;
        TextView it2 = UiKt.condensed$default(this, "SETTINGS", 30.0f, 0, 4, null);
        it2.setPadding(UiKt.dp(this, 14), 0, 0, 0);
        Unit unit2 = Unit.INSTANCE;
        linearLayout2.addView(UiKt.row(this, it, pillButton("◀ Back", new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$3;
                build$lambda$3 = SettingsActivity.build$lambda$3(SettingsActivity.this);
                return build$lambda$3;
            }
        }), it2));
        LinearLayout linearLayout3 = this.col;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout3 = null;
        }
        UiKt.gap(linearLayout3, this, 14);
        LinearLayout linearLayout4 = this.col;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout4 = null;
        }
        linearLayout4.addView(UiKt.label$default(this, "START THE HUD WHEN THIS CONNECTS", 13.0f, 0, false, 12, null));
        LinearLayout linearLayout5 = this.col;
        if (linearLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout5 = null;
        }
        UiKt.gap(linearLayout5, this, 8);
        boolean btOk = checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0;
        int i2 = 16;
        int i3 = C.TEXT;
        if (btOk) {
            try {
                Result.Companion companion = Result.INSTANCE;
                SettingsActivity $this$build_u24lambda_u246 = this;
                Set<BluetoothDevice> bondedDevices = ((BluetoothManager) $this$build_u24lambda_u246.getSystemService(BluetoothManager.class)).getAdapter().getBondedDevices();
                Intrinsics.checkNotNullExpressionValue(bondedDevices, "getBondedDevices(...)");
                Iterable $this$sortedBy$iv = CollectionsKt.toList(bondedDevices);
                m64constructorimpl = Result.m64constructorimpl(CollectionsKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: one.haphazard.hudbridge.SettingsActivity$build$lambda$6$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        BluetoothDevice it3 = (BluetoothDevice) t;
                        String name = it3.getName();
                        if (name == null) {
                            name = it3.getAddress();
                        }
                        String str2 = name;
                        BluetoothDevice it4 = (BluetoothDevice) t2;
                        String name2 = it4.getName();
                        if (name2 == null) {
                            name2 = it4.getAddress();
                        }
                        return ComparisonsKt.compareValues(str2, name2);
                    }
                }));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m64constructorimpl = Result.m64constructorimpl(ResultKt.createFailure(th));
            }
            List emptyList = CollectionsKt.emptyList();
            if (Result.m70isFailureimpl(m64constructorimpl)) {
                m64constructorimpl = emptyList;
            }
            List bonded = (List) m64constructorimpl;
            Set chosen = Prefs.INSTANCE.cars(this);
            if (bonded.isEmpty()) {
                LinearLayout linearLayout6 = this.col;
                if (linearLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("col");
                    linearLayout6 = null;
                }
                linearLayout6.addView(UiKt.label$default(this, "No paired Bluetooth devices found.", 15.0f, 0, false, 12, null));
            }
            List $this$forEach$iv = bonded;
            for (Object element$iv : $this$forEach$iv) {
                final BluetoothDevice dev = (BluetoothDevice) element$iv;
                final boolean on = chosen.contains(dev.getAddress());
                String name = dev.getName();
                if (name == null) {
                    name = dev.getAddress();
                }
                String name2 = name;
                LinearLayout $this$build_u24lambda_u2411_u24lambda_u249 = UiKt.card(this, C.CARD, 16, 16, 14, on ? Integer.valueOf(C.BLUE) : null);
                $this$build_u24lambda_u2411_u24lambda_u249.setOrientation(i);
                $this$build_u24lambda_u2411_u24lambda_u249.setGravity(i2);
                List bonded2 = bonded;
                TextView it3 = UiKt.label(this, (on ? UiKt.OK : str) + "  " + name2, 18.0f, on ? -657414 : -5655358, on);
                Set chosen2 = chosen;
                String str2 = str;
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                UiKt.weight$default(it3, 1.0f, 0, 2, null);
                $this$build_u24lambda_u2411_u24lambda_u249.addView(it3);
                $this$build_u24lambda_u2411_u24lambda_u249.addView(UiKt.label(this, on ? "starts HUD" : "ignored", 14.0f, on ? -10833665 : -5655358, on));
                $this$build_u24lambda_u2411_u24lambda_u249.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SettingsActivity.build$lambda$11$lambda$9$lambda$8(SettingsActivity.this, dev, on, view);
                    }
                });
                LinearLayout linearLayout7 = this.col;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("col");
                    linearLayout7 = null;
                }
                LinearLayout.LayoutParams it4 = new LinearLayout.LayoutParams(-1, -2);
                it4.bottomMargin = UiKt.dp(this, 8);
                Unit unit3 = Unit.INSTANCE;
                linearLayout7.addView($this$build_u24lambda_u2411_u24lambda_u249, it4);
                chosen = chosen2;
                bonded = bonded2;
                str = str2;
                $this$forEach$iv = $this$forEach$iv2;
                i2 = 16;
                i = 0;
            }
            LinearLayout linearLayout8 = this.col;
            if (linearLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("col");
                linearLayout8 = null;
            }
            linearLayout8.addView(UiKt.label$default(this, "Paired devices only. Tap to switch. Devices you leave off no longer start a HUD search. With none chosen, every device does.", 14.0f, 0, false, 12, null));
        } else {
            LinearLayout linearLayout9 = this.col;
            if (linearLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("col");
                linearLayout9 = null;
            }
            linearLayout9.addView(UiKt.label$default(this, "▲  Bluetooth is not allowed yet. Allow it on the main screen first.", 15.0f, C.YELLOW, false, 8, null));
        }
        LinearLayout linearLayout10 = this.col;
        if (linearLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout10 = null;
        }
        UiKt.gap(linearLayout10, this, 14);
        LinearLayout linearLayout11 = this.col;
        if (linearLayout11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout11 = null;
        }
        linearLayout11.addView(UiKt.label$default(this, "OPTIONS", 13.0f, 0, false, 12, null));
        LinearLayout linearLayout12 = this.col;
        if (linearLayout12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout12 = null;
        }
        UiKt.gap(linearLayout12, this, 8);
        toggle("Roundabout text on HUD", Prefs.INSTANCE.roundaboutText(this), new Function1() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit build$lambda$12;
                build$lambda$12 = SettingsActivity.build$lambda$12(SettingsActivity.this, ((Boolean) obj).booleanValue());
                return build$lambda$12;
            }
        });
        toggle("Save debug pictures", Prefs.INSTANCE.debugPics(this), new Function1() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit build$lambda$13;
                build$lambda$13 = SettingsActivity.build$lambda$13(SettingsActivity.this, ((Boolean) obj).booleanValue());
                return build$lambda$13;
            }
        });
        final int idle = Prefs.INSTANCE.idleMin(this);
        value$default(this, "Stop after no HUD for", idle + " min", 0, new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$14;
                build$lambda$14 = SettingsActivity.build$lambda$14(SettingsActivity.this, idle);
                return build$lambda$14;
            }
        }, 4, null);
        final boolean carOk = ShizukuShell.INSTANCE.ready() && Intrinsics.areEqual((Object) ShizukuShell.INSTANCE.getTested(), (Object) true);
        String str3 = carOk ? "●  on" : "▲  restart needed";
        if (!carOk) {
            i3 = C.YELLOW;
        }
        value("Allow Shizuku (car screen)", str3, i3, new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$15;
                build$lambda$15 = SettingsActivity.build$lambda$15(carOk);
                return build$lambda$15;
            }
        });
        LinearLayout linearLayout13 = this.col;
        if (linearLayout13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout13 = null;
        }
        UiKt.gap(linearLayout13, this, 16);
        LinearLayout linearLayout14 = this.col;
        if (linearLayout14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout14 = null;
        }
        TextView it5 = outlineButton("Test right turn", new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$16;
                build$lambda$16 = SettingsActivity.build$lambda$16();
                return build$lambda$16;
            }
        });
        LinearLayout linearLayout15 = null;
        UiKt.weight$default(it5, 1.0f, 0, 2, null);
        Unit unit4 = Unit.INSTANCE;
        TextView it6 = outlineButton("Test roundabout", new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$18;
                build$lambda$18 = SettingsActivity.build$lambda$18();
                return build$lambda$18;
            }
        });
        UiKt.weight(it6, 1.0f, 10);
        Unit unit5 = Unit.INSTANCE;
        linearLayout14.addView(UiKt.row(this, it5, it6), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout16 = this.col;
        if (linearLayout16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout16 = null;
        }
        UiKt.gap(linearLayout16, this, 10);
        LinearLayout linearLayout17 = this.col;
        if (linearLayout17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout17 = null;
        }
        linearLayout17.addView(outlineButton("Roundabout icon tour on the HUD (1 min)", new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$20;
                build$lambda$20 = SettingsActivity.build$lambda$20();
                return build$lambda$20;
            }
        }), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout18 = this.col;
        if (linearLayout18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout18 = null;
        }
        UiKt.gap(linearLayout18, this, 10);
        LinearLayout linearLayout19 = this.col;
        if (linearLayout19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout19 = null;
        }
        linearLayout19.addView(outlineButton("Lane tour on the HUD (1 min)", new Function0() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit build$lambda$21;
                build$lambda$21 = SettingsActivity.build$lambda$21();
                return build$lambda$21;
            }
        }), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout linearLayout20 = this.col;
        if (linearLayout20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout20 = null;
        }
        UiKt.gap(linearLayout20, this, 6);
        LinearLayout linearLayout21 = this.col;
        if (linearLayout21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
        } else {
            linearLayout15 = linearLayout21;
        }
        linearLayout15.addView(UiKt.label$default(this, "Tests only show while the HUD is connected. A test turn clears itself after 15 s.", 13.0f, 0, false, 12, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$3(SettingsActivity this$0) {
        this$0.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$11$lambda$9$lambda$8(SettingsActivity this$0, BluetoothDevice $dev, boolean $on, View it) {
        String address = $dev.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        Prefs.INSTANCE.setCar(this$0, address, !$on);
        this$0.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$12(SettingsActivity this$0, boolean it) {
        Prefs.INSTANCE.setRoundaboutText(this$0, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$13(SettingsActivity this$0, boolean it) {
        Prefs.INSTANCE.setDebugPics(this$0, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$14(SettingsActivity this$0, int $idle) {
        int i;
        Prefs prefs = Prefs.INSTANCE;
        SettingsActivity settingsActivity = this$0;
        switch ($idle) {
            case 5:
                i = 10;
                break;
            case 10:
                i = 20;
                break;
            default:
                i = 5;
                break;
        }
        prefs.setIdleMin(settingsActivity, i);
        this$0.build();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$15(boolean $carOk) {
        if (!$carOk) {
            ShizukuShell.INSTANCE.request();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$16() {
        NavUpdate fake = new NavUpdate("test", HudDirection.RIGHT, 250, null, Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED), 18300);
        NavBus.INSTANCE.getCurrent().setValue(fake);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$18() {
        NavUpdate fake = new NavUpdate("test", HudDirection.ROUNDABOUT_ENTER, 120, "RBT EXIT 2", Integer.valueOf(ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED), 18300);
        NavBus.INSTANCE.getCurrent().setValue(fake);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$20() {
        HudService companion = HudService.INSTANCE.getInstance();
        if (companion != null) {
            companion.iconTour();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$21() {
        HudService companion = HudService.INSTANCE.getInstance();
        if (companion != null) {
            companion.laneTour();
        }
        return Unit.INSTANCE;
    }

    private final void toggle(String title, final boolean on, final Function1<? super Boolean, Unit> set) {
        SettingsActivity settingsActivity = this;
        String str = on ? "ON" : "OFF";
        int i = C.BLUE;
        TextView $this$toggle_u24lambda_u2422 = UiKt.label(settingsActivity, str, 14.0f, on ? -10833665 : -5655358, true);
        $this$toggle_u24lambda_u2422.setPadding(UiKt.dp(this, 14), UiKt.dp(this, 4), UiKt.dp(this, 14), UiKt.dp(this, 4));
        SettingsActivity settingsActivity2 = this;
        if (!on) {
            i = -5655358;
        }
        $this$toggle_u24lambda_u2422.setBackground(UiKt.box$default(settingsActivity2, C.CARD, 40, Integer.valueOf(i), 0, 8, null));
        LinearLayout $this$toggle_u24lambda_u2425 = UiKt.card$default(this, C.CARD, 16, 16, 14, null, 16, null);
        $this$toggle_u24lambda_u2425.setOrientation(0);
        $this$toggle_u24lambda_u2425.setGravity(16);
        TextView it = UiKt.label$default(this, title, 17.0f, C.TEXT, false, 8, null);
        LinearLayout linearLayout = null;
        UiKt.weight$default(it, 1.0f, 0, 2, null);
        $this$toggle_u24lambda_u2425.addView(it);
        $this$toggle_u24lambda_u2425.addView($this$toggle_u24lambda_u2422);
        $this$toggle_u24lambda_u2425.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.toggle$lambda$25$lambda$24(Function1.this, on, this, view);
            }
        });
        LinearLayout linearLayout2 = this.col;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
        } else {
            linearLayout = linearLayout2;
        }
        LinearLayout.LayoutParams it2 = new LinearLayout.LayoutParams(-1, -2);
        it2.bottomMargin = UiKt.dp(this, 8);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView($this$toggle_u24lambda_u2425, it2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void toggle$lambda$25$lambda$24(Function1 $set, boolean $on, SettingsActivity this$0, View it) {
        $set.invoke(Boolean.valueOf(!$on));
        this$0.build();
    }

    static /* synthetic */ void value$default(SettingsActivity settingsActivity, String str, String str2, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = C.MUTED;
        }
        settingsActivity.value(str, str2, i, function0);
    }

    private final void value(String title, String v, int vColor, final Function0<Unit> click) {
        LinearLayout $this$value_u24lambda_u2429 = UiKt.card$default(this, C.CARD, 16, 16, 14, null, 16, null);
        $this$value_u24lambda_u2429.setOrientation(0);
        $this$value_u24lambda_u2429.setGravity(16);
        TextView it = UiKt.label$default(this, title, 17.0f, C.TEXT, false, 8, null);
        LinearLayout linearLayout = null;
        UiKt.weight$default(it, 1.0f, 0, 2, null);
        $this$value_u24lambda_u2429.addView(it);
        $this$value_u24lambda_u2429.addView(UiKt.label$default(this, v, 15.0f, vColor, false, 8, null));
        $this$value_u24lambda_u2429.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        LinearLayout linearLayout2 = this.col;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
        } else {
            linearLayout = linearLayout2;
        }
        LinearLayout.LayoutParams it2 = new LinearLayout.LayoutParams(-1, -2);
        it2.bottomMargin = UiKt.dp(this, 8);
        Unit unit = Unit.INSTANCE;
        linearLayout.addView($this$value_u24lambda_u2429, it2);
    }

    private final TextView pillButton(String t, final Function0<Unit> click) {
        TextView $this$pillButton_u24lambda_u2432 = UiKt.label(this, t, 16.0f, C.TEXT, true);
        $this$pillButton_u24lambda_u2432.setPadding(UiKt.dp(this, 16), UiKt.dp(this, 12), UiKt.dp(this, 16), UiKt.dp(this, 12));
        $this$pillButton_u24lambda_u2432.setBackground(UiKt.box$default(this, C.CARD2, 14, null, 0, 12, null));
        $this$pillButton_u24lambda_u2432.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return $this$pillButton_u24lambda_u2432;
    }

    private final TextView outlineButton(String t, final Function0<Unit> click) {
        TextView $this$outlineButton_u24lambda_u2434 = UiKt.label(this, t, 15.0f, C.TEXT, true);
        $this$outlineButton_u24lambda_u2434.setGravity(17);
        $this$outlineButton_u24lambda_u2434.setPadding(UiKt.dp(this, 12), UiKt.dp(this, 14), UiKt.dp(this, 12), UiKt.dp(this, 14));
        $this$outlineButton_u24lambda_u2434.setBackground(UiKt.box$default(this, C.BG, 14, Integer.valueOf(C.LINE), 0, 8, null));
        $this$outlineButton_u24lambda_u2434.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.SettingsActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return $this$outlineButton_u24lambda_u2434;
    }
}

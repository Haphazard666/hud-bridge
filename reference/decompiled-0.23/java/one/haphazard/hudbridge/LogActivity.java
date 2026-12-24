package one.haphazard.hudbridge;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.google.mlkit.common.MlKitException;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import one.haphazard.hudbridge.ui.C;
import one.haphazard.hudbridge.ui.UiKt;

/* compiled from: LogActivity.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\u000bH\u0014J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u000e\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u000bH\u0002J\u001a\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00100\u001b0\u0018H\u0002J&\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\"H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lone/haphazard/hudbridge/LogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "filter", "Lone/haphazard/hudbridge/LogActivity$Filter;", "col", "Landroid/widget/LinearLayout;", "scroll", "Landroid/widget/ScrollView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "logFile", "Ljava/io/File;", "isProblem", "", "l", "", "isHud", "isRead", "lines", "", "build", "latestPictures", "Lkotlin/Pair;", "outline", "Landroid/widget/TextView;", "t", "color", "", "click", "Lkotlin/Function0;", "Filter", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LogActivity extends AppCompatActivity {
    private LinearLayout col;
    private Filter filter = Filter.ALL;
    private ScrollView scroll;

    /* compiled from: LogActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Filter.values().length];
            try {
                iArr[Filter.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Filter.HUD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Filter.READ.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Filter.PROBLEMS.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LogActivity.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lone/haphazard/hudbridge/LogActivity$Filter;", "", "title", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "ALL", "HUD", "READ", "PROBLEMS", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    enum Filter {
        ALL("All"),
        HUD("HUD link"),
        READ("Readings"),
        PROBLEMS("▲ Problems");

        private final String title;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        Filter(String title) {
            this.title = title;
        }

        public static EnumEntries<Filter> getEntries() {
            return $ENTRIES;
        }

        public final String getTitle() {
            return this.title;
        }
    }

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
        ScrollView scrollView = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("col");
            linearLayout = null;
        }
        $this$onCreate_u24lambda_u241.addView(linearLayout);
        this.scroll = $this$onCreate_u24lambda_u241;
        ScrollView scrollView2 = this.scroll;
        if (scrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
        } else {
            scrollView = scrollView2;
        }
        setContentView(scrollView);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        build();
    }

    private final File logFile() {
        return new File(getExternalFilesDir(null), "hud-log.txt");
    }

    private final boolean isProblem(String l) {
        String s = l.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"error", "failed", "no hud for", "unavailable", "skipped", "not available", "no distance", "not usable", "ignored"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (StringsKt.contains$default((CharSequence) s, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isHud(String l) {
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"hud ", NotificationCompat.CATEGORY_SERVICE, "auto-start", "search window", "link closed"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            String lowerCase = l.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isRead(String l) {
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"car reader", "screen reader", "trip line", "turn ", "car displays"});
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            String lowerCase = l.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) it, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final List<String> lines() {
        List list;
        File f = logFile();
        List all = f.exists() ? CollectionsKt.takeLast(FilesKt.readLines$default(f, null, 1, null), 400) : CollectionsKt.emptyList();
        switch (WhenMappings.$EnumSwitchMapping$0[this.filter.ordinal()]) {
            case 1:
                list = all;
                break;
            case 2:
                Iterable $this$filter$iv = all;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String p0 = (String) element$iv$iv;
                    if (isHud(p0)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                list = (List) destination$iv$iv;
                break;
            case 3:
                Iterable $this$filter$iv2 = all;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv2 : $this$filter$iv2) {
                    String p02 = (String) element$iv$iv2;
                    if (isRead(p02)) {
                        destination$iv$iv2.add(element$iv$iv2);
                    }
                }
                list = (List) destination$iv$iv2;
                break;
            case 4:
                Iterable $this$filter$iv3 = all;
                Collection destination$iv$iv3 = new ArrayList();
                for (Object element$iv$iv3 : $this$filter$iv3) {
                    String p03 = (String) element$iv$iv3;
                    if (isProblem(p03)) {
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                }
                list = (List) destination$iv$iv3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return CollectionsKt.takeLast(list, MlKitException.CODE_SCANNER_UNAVAILABLE);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x043f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void build() {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.LogActivity.build():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$13$lambda$12$lambda$10(LogActivity this$0, Filter $f, View it) {
        this$0.filter = $f;
        this$0.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$16(LogActivity this$0) {
        ScrollView scrollView = this$0.scroll;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scroll");
            scrollView = null;
        }
        scrollView.fullScroll(130);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$24(LogActivity this$0) {
        String text = CollectionsKt.joinToString$default(this$0.lines(), "\n", null, null, 0, null, null, 62, null);
        Intent $this$build_u24lambda_u2424_u24lambda_u2423 = new Intent("android.intent.action.SEND");
        $this$build_u24lambda_u2424_u24lambda_u2423.setType("text/plain");
        $this$build_u24lambda_u2424_u24lambda_u2423.putExtra("android.intent.extra.TEXT", text);
        $this$build_u24lambda_u2424_u24lambda_u2423.putExtra("android.intent.extra.SUBJECT", "HUD Bridge log");
        this$0.startActivity(Intent.createChooser($this$build_u24lambda_u2424_u24lambda_u2423, "Share log"));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit build$lambda$28(final LogActivity this$0) {
        new AlertDialog.Builder(this$0).setMessage("Clear the log file?").setPositiveButton("Clear", new DialogInterface.OnClickListener() { // from class: one.haphazard.hudbridge.LogActivity$$ExternalSyntheticLambda6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                LogActivity.build$lambda$28$lambda$27(LogActivity.this, dialogInterface, i);
            }
        }).setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void build$lambda$28$lambda$27(LogActivity this$0, DialogInterface dialogInterface, int i) {
        try {
            Result.Companion companion = Result.INSTANCE;
            FilesKt.writeText$default(this$0.logFile(), "", null, 2, null);
            Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m64constructorimpl(ResultKt.createFailure(th));
        }
        this$0.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0130 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<kotlin.Pair<java.lang.String, java.io.File>> latestPictures() {
        /*
            Method dump skipped, instructions count: 491
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: one.haphazard.hudbridge.LogActivity.latestPictures():java.util.List");
    }

    private final TextView outline(String t, int color, final Function0<Unit> click) {
        TextView $this$outline_u24lambda_u2440 = UiKt.label(this, t, 15.0f, color, true);
        $this$outline_u24lambda_u2440.setGravity(17);
        $this$outline_u24lambda_u2440.setPadding(UiKt.dp(this, 12), UiKt.dp(this, 14), UiKt.dp(this, 12), UiKt.dp(this, 14));
        LogActivity logActivity = this;
        int i = C.BLUE;
        if (color != -10833665) {
            i = C.LINE;
        }
        $this$outline_u24lambda_u2440.setBackground(UiKt.box$default(logActivity, C.BG, 14, Integer.valueOf(i), 0, 8, null));
        $this$outline_u24lambda_u2440.setOnClickListener(new View.OnClickListener() { // from class: one.haphazard.hudbridge.LogActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        return $this$outline_u24lambda_u2440;
    }
}

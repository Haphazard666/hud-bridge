package one.haphazard.hudbridge;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EventLog.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lone/haphazard/hudbridge/EventLog;", "", "<init>", "()V", "MAX_BYTES", "", "fmt", "Ljava/text/SimpleDateFormat;", "file", "Ljava/io/File;", "init", "", "context", "Landroid/content/Context;", "add", NotificationCompat.CATEGORY_MESSAGE, "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventLog {
    private static final long MAX_BYTES = 200000;
    private static volatile File file;
    public static final EventLog INSTANCE = new EventLog();
    private static final SimpleDateFormat fmt = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.US);

    private EventLog() {
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (file == null) {
            file = new File(context.getExternalFilesDir(null), "hud-log.txt");
        }
    }

    public final synchronized void add(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.i("HudEvent", msg);
        File f = file;
        if (f == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            EventLog eventLog = this;
            if (f.length() > MAX_BYTES) {
                FilesKt.copyTo$default(f, new File(f.getParentFile(), "hud-log.old.txt"), true, 0, 4, null);
                FilesKt.writeText$default(f, "", null, 2, null);
            }
            FilesKt.appendText$default(f, fmt.format(new Date()) + "  " + msg + "\n", null, 2, null);
            Result.m64constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m64constructorimpl(ResultKt.createFailure(th));
        }
    }
}

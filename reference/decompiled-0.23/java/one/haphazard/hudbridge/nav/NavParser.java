package one.haphazard.hudbridge.nav;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import kotlin.Metadata;

/* compiled from: NavParser.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\u000e"}, d2 = {"Lone/haphazard/hudbridge/nav/NavParser;", "", "packageName", "", "getPackageName", "()Ljava/lang/String;", "source", "getSource", "parse", "Lone/haphazard/hudbridge/nav/NavUpdate;", "context", "Landroid/content/Context;", "sbn", "Landroid/service/notification/StatusBarNotification;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes7.dex */
public interface NavParser {
    String getPackageName();

    String getSource();

    NavUpdate parse(Context context, StatusBarNotification sbn);
}

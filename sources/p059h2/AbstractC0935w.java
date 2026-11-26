package p059h2;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.os.Bundle;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.w */
/* loaded from: classes.dex */
public abstract class AbstractC0935w {
    /* renamed from: a */
    public static Notification.Builder m2616a(Notification.Builder builder, Notification.Action action) {
        return builder.addAction(action);
    }

    /* renamed from: b */
    public static Notification.Action.Builder m2617b(Notification.Action.Builder builder, Bundle bundle) {
        return builder.addExtras(bundle);
    }

    /* renamed from: c */
    public static Notification.Action.Builder m2618c(Notification.Action.Builder builder, RemoteInput remoteInput) {
        return builder.addRemoteInput(remoteInput);
    }

    /* renamed from: d */
    public static Notification.Action m2619d(Notification.Action.Builder builder) {
        return builder.build();
    }

    /* renamed from: e */
    public static Notification.Action.Builder m2620e(int i7, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(i7, charSequence, pendingIntent);
    }

    /* renamed from: f */
    public static String m2621f(Notification notification) {
        return notification.getGroup();
    }

    /* renamed from: g */
    public static Notification.Builder m2622g(Notification.Builder builder, String str) {
        return builder.setGroup(str);
    }

    /* renamed from: h */
    public static Notification.Builder m2623h(Notification.Builder builder, boolean z6) {
        return builder.setGroupSummary(z6);
    }

    /* renamed from: i */
    public static Notification.Builder m2624i(Notification.Builder builder, boolean z6) {
        return builder.setLocalOnly(z6);
    }

    /* renamed from: j */
    public static Notification.Builder m2625j(Notification.Builder builder, String str) {
        return builder.setSortKey(str);
    }
}

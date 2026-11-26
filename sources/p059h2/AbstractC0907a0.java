package p059h2;

import android.app.Notification;
import android.content.Context;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC0907a0 {
    /* renamed from: a */
    public static Notification.Builder m2573a(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* renamed from: b */
    public static Notification.Builder m2574b(Notification.Builder builder, int i7) {
        return builder.setBadgeIconType(i7);
    }

    /* renamed from: c */
    public static Notification.Builder m2575c(Notification.Builder builder, boolean z6) {
        return builder.setColorized(z6);
    }

    /* renamed from: d */
    public static Notification.Builder m2576d(Notification.Builder builder, int i7) {
        return builder.setGroupAlertBehavior(i7);
    }

    /* renamed from: e */
    public static Notification.Builder m2577e(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSettingsText(charSequence);
    }

    /* renamed from: f */
    public static Notification.Builder m2578f(Notification.Builder builder, String str) {
        return builder.setShortcutId(str);
    }

    /* renamed from: g */
    public static Notification.Builder m2579g(Notification.Builder builder, long j7) {
        return builder.setTimeoutAfter(j7);
    }
}

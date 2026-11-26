package p059h2;

import android.app.Notification;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.y */
/* loaded from: classes.dex */
public abstract class AbstractC0937y {
    /* renamed from: a */
    public static Notification.Action.Builder m2632a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
        return new Notification.Action.Builder(icon, charSequence, pendingIntent);
    }

    /* renamed from: b */
    public static Notification.Builder m2633b(Notification.Builder builder, Icon icon) {
        return builder.setLargeIcon(icon);
    }

    /* renamed from: c */
    public static Notification.Builder m2634c(Notification.Builder builder, Object obj) {
        return builder.setSmallIcon((Icon) obj);
    }
}

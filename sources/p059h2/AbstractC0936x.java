package p059h2;

import android.app.Notification;
import android.media.AudioAttributes;
import android.net.Uri;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.x */
/* loaded from: classes.dex */
public abstract class AbstractC0936x {
    /* renamed from: a */
    public static Notification.Builder m2626a(Notification.Builder builder, String str) {
        return builder.addPerson(str);
    }

    /* renamed from: b */
    public static Notification.Builder m2627b(Notification.Builder builder, String str) {
        return builder.setCategory(str);
    }

    /* renamed from: c */
    public static Notification.Builder m2628c(Notification.Builder builder, int i7) {
        return builder.setColor(i7);
    }

    /* renamed from: d */
    public static Notification.Builder m2629d(Notification.Builder builder, Notification notification) {
        return builder.setPublicVersion(notification);
    }

    /* renamed from: e */
    public static Notification.Builder m2630e(Notification.Builder builder, Uri uri, Object obj) {
        return builder.setSound(uri, (AudioAttributes) obj);
    }

    /* renamed from: f */
    public static Notification.Builder m2631f(Notification.Builder builder, int i7) {
        return builder.setVisibility(i7);
    }
}

package p059h2;

import android.app.Notification;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.t */
/* loaded from: classes.dex */
public abstract class AbstractC0932t {
    /* renamed from: a */
    public static Notification m2610a(Notification.Builder builder) {
        return builder.build();
    }

    /* renamed from: b */
    public static Notification.Builder m2611b(Notification.Builder builder, int i7) {
        return builder.setPriority(i7);
    }

    /* renamed from: c */
    public static Notification.Builder m2612c(Notification.Builder builder, CharSequence charSequence) {
        return builder.setSubText(charSequence);
    }

    /* renamed from: d */
    public static Notification.Builder m2613d(Notification.Builder builder, boolean z6) {
        return builder.setUsesChronometer(z6);
    }
}

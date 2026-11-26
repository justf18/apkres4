package p059h2;

import android.app.Notification;
import android.widget.RemoteViews;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.z */
/* loaded from: classes.dex */
public abstract class AbstractC0938z {
    /* renamed from: a */
    public static Notification.Action.Builder m2635a(Notification.Action.Builder builder, boolean z6) {
        return builder.setAllowGeneratedReplies(z6);
    }

    /* renamed from: b */
    public static Notification.Builder m2636b(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomBigContentView(remoteViews);
    }

    /* renamed from: c */
    public static Notification.Builder m2637c(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomContentView(remoteViews);
    }

    /* renamed from: d */
    public static Notification.Builder m2638d(Notification.Builder builder, RemoteViews remoteViews) {
        return builder.setCustomHeadsUpContentView(remoteViews);
    }

    /* renamed from: e */
    public static Notification.Builder m2639e(Notification.Builder builder, CharSequence[] charSequenceArr) {
        return builder.setRemoteInputHistory(charSequenceArr);
    }
}

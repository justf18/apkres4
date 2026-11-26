package p059h2;

import android.app.Notification;
import android.content.LocusId;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h2.b0 */
/* loaded from: classes.dex */
public abstract class AbstractC0909b0 {
    /* renamed from: a */
    public static Notification.Builder m2585a(Notification.Builder builder, boolean z6) {
        return builder.setAllowSystemGeneratedContextualActions(z6);
    }

    /* renamed from: b */
    public static Notification.Builder m2586b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    /* renamed from: c */
    public static Notification.Action.Builder m2587c(Notification.Action.Builder builder, boolean z6) {
        return builder.setContextual(z6);
    }

    /* renamed from: d */
    public static Notification.Builder m2588d(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}

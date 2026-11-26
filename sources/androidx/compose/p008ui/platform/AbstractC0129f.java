package androidx.compose.p008ui.platform;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.f */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0129f {
    /* renamed from: b */
    public static /* synthetic */ NotificationChannel m394b() {
        return new NotificationChannel("CBT_ALARM_CHANNEL", "CBT Security Alarm", 4);
    }

    /* renamed from: e */
    public static /* synthetic */ AudioFocusRequest.Builder m397e() {
        return new AudioFocusRequest.Builder(4);
    }

    /* renamed from: l */
    public static /* bridge */ /* synthetic */ AutofillId m404l(Object obj) {
        return (AutofillId) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ AutofillManager m405m(Object obj) {
        return (AutofillManager) obj;
    }

    /* renamed from: n */
    public static /* bridge */ /* synthetic */ Class m406n() {
        return AutofillManager.class;
    }

    /* renamed from: o */
    public static /* synthetic */ void m407o() {
    }
}

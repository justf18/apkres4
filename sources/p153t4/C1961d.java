package p153t4;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.activity.C0062b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.d */
/* loaded from: classes.dex */
public final class C1961d implements OnBackAnimationCallback {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC1959b f7915a;

    /* renamed from: b */
    public final /* synthetic */ C1962e f7916b;

    public C1961d(C1962e c1962e, InterfaceC1959b interfaceC1959b) {
        this.f7916b = c1962e;
        this.f7915a = interfaceC1959b;
    }

    public final void onBackCancelled() {
        if (this.f7916b.f7914a != null) {
            this.f7915a.mo1873d();
        }
    }

    public final void onBackInvoked() {
        this.f7915a.mo1870a();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        if (this.f7916b.f7914a != null) {
            this.f7915a.mo1872c(new C0062b(backEvent));
        }
    }

    public final void onBackStarted(BackEvent backEvent) {
        if (this.f7916b.f7914a != null) {
            this.f7915a.mo1871b(new C0062b(backEvent));
        }
    }
}

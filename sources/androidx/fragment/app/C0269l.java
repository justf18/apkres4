package androidx.fragment.app;

import android.app.Dialog;
import android.view.View;
import p000a.AbstractC0000a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.l */
/* loaded from: classes.dex */
public final class C0269l extends AbstractC0000a {

    /* renamed from: k */
    public final /* synthetic */ C0273n f1600k;

    /* renamed from: l */
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0271m f1601l;

    public C0269l(DialogInterfaceOnCancelListenerC0271m dialogInterfaceOnCancelListenerC0271m, C0273n c0273n) {
        this.f1601l = dialogInterfaceOnCancelListenerC0271m;
        this.f1600k = c0273n;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: a0 */
    public final View mo58a0(int i7) {
        C0273n c0273n = this.f1600k;
        if (c0273n.mo59b0()) {
            return c0273n.mo58a0(i7);
        }
        Dialog dialog = this.f1601l.f1612c0;
        if (dialog != null) {
            return dialog.findViewById(i7);
        }
        return null;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: b0 */
    public final boolean mo59b0() {
        return this.f1600k.mo59b0() || this.f1601l.f1615f0;
    }
}

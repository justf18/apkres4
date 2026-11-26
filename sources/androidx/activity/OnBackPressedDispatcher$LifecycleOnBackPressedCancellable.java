package androidx.activity;

import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0332t;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements InterfaceC0328r, InterfaceC0063c {

    /* renamed from: c */
    public final AbstractC0322o f117c;

    /* renamed from: d */
    public final AbstractC0078r f118d;

    /* renamed from: e */
    public C0095y f119e;

    /* renamed from: f */
    public final /* synthetic */ C0061a0 f120f;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(C0061a0 c0061a0, AbstractC0322o abstractC0322o, AbstractC0078r abstractC0078r) {
        AbstractC2326h.m5099e("onBackPressedCallback", abstractC0078r);
        this.f120f = c0061a0;
        this.f117c = abstractC0322o;
        this.f118d = abstractC0078r;
        abstractC0322o.mo1038a(this);
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        if (enumC0318m != EnumC0318m.ON_START) {
            if (enumC0318m != EnumC0318m.ON_STOP) {
                if (enumC0318m == EnumC0318m.ON_DESTROY) {
                    cancel();
                    return;
                }
                return;
            } else {
                C0095y c0095y = this.f119e;
                if (c0095y != null) {
                    c0095y.cancel();
                    return;
                }
                return;
            }
        }
        C0061a0 c0061a0 = this.f120f;
        c0061a0.getClass();
        AbstractC0078r abstractC0078r = this.f118d;
        AbstractC2326h.m5099e("onBackPressedCallback", abstractC0078r);
        c0061a0.f123b.addLast(abstractC0078r);
        C0095y c0095y2 = new C0095y(c0061a0, abstractC0078r);
        abstractC0078r.addCancellable(c0095y2);
        c0061a0.m138d();
        abstractC0078r.setEnabledChangedCallback$activity_release(new C0096z(0, c0061a0, C0061a0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0, 1));
        this.f119e = c0095y2;
    }

    @Override // androidx.activity.InterfaceC0063c
    public final void cancel() {
        this.f117c.mo1039b(this);
        this.f118d.removeCancellable(this);
        C0095y c0095y = this.f119e;
        if (c0095y != null) {
            c0095y.cancel();
        }
        this.f119e = null;
    }
}

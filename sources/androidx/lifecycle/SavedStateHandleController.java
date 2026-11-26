package androidx.lifecycle;

import p107n3.C1501d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class SavedStateHandleController implements InterfaceC0328r {

    /* renamed from: c */
    public final String f1727c;

    /* renamed from: d */
    public final C0309h0 f1728d;

    /* renamed from: e */
    public boolean f1729e;

    public SavedStateHandleController(String str, C0309h0 c0309h0) {
        this.f1727c = str;
        this.f1728d = c0309h0;
    }

    /* renamed from: a */
    public final void m1017a(AbstractC0322o abstractC0322o, C1501d c1501d) {
        AbstractC2326h.m5099e("registry", c1501d);
        AbstractC2326h.m5099e("lifecycle", abstractC0322o);
        if (this.f1729e) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f1729e = true;
        abstractC0322o.mo1038a(this);
        c1501d.m3597c(this.f1727c, this.f1728d.f1754e);
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        if (enumC0318m == EnumC0318m.ON_DESTROY) {
            this.f1729e = false;
            interfaceC0332t.getLifecycle().mo1039b(this);
        }
    }
}

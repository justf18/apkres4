package p086k6;

import java.util.concurrent.CancellationException;
import p071i6.AbstractC1019a;
import p071i6.AbstractC1074v;
import p071i6.C1052l;
import p071i6.C1067r0;
import p071i6.C1077w0;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.n */
/* loaded from: classes.dex */
public final class C1215n extends AbstractC1019a implements InterfaceC1216o, InterfaceC1207f {

    /* renamed from: f */
    public final C1203b f6199f;

    public C1215n(InterfaceC1639i interfaceC1639i, C1203b c1203b) {
        super(interfaceC1639i, true);
        this.f6199f = c1203b;
    }

    @Override // p071i6.AbstractC1019a
    /* renamed from: T */
    public final void mo2843T(Throwable th, boolean z6) {
        if (this.f6199f.m3100f(th, false) || z6) {
            return;
        }
        AbstractC1074v.m2915h(th, this.f5691e);
    }

    @Override // p071i6.AbstractC1019a
    /* renamed from: U */
    public final void mo2844U(Object obj) {
        this.f6199f.m3100f(null, false);
    }

    @Override // p071i6.C1081y0, p071i6.InterfaceC1065q0
    /* renamed from: c */
    public final void mo2903c(CancellationException cancellationException) {
        Object objM2936E = m2936E();
        if (objM2936E instanceof C1052l) {
            return;
        }
        if ((objM2936E instanceof C1077w0) && ((C1077w0) objM2936E).m2928d()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new C1067r0(mo2846s(), null, this);
        }
        mo2948o(cancellationException);
    }

    @Override // p086k6.InterfaceC1218q
    /* renamed from: h */
    public final Object mo3102h(Object obj, InterfaceC1634d interfaceC1634d) {
        return this.f6199f.mo3102h(obj, interfaceC1634d);
    }

    @Override // p086k6.InterfaceC1218q
    /* renamed from: i */
    public final Object mo3103i(Object obj) {
        return this.f6199f.mo3103i(C1386i.f6605a);
    }

    @Override // p071i6.C1081y0
    /* renamed from: o */
    public final void mo2948o(CancellationException cancellationException) {
        this.f6199f.m3100f(cancellationException, true);
        m2947n(cancellationException);
    }
}

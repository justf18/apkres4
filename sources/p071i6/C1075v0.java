package p071i6;

import p093l5.C1386i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.v0 */
/* loaded from: classes.dex */
public final class C1075v0 extends AbstractC1073u0 {

    /* renamed from: g */
    public final C1081y0 f5762g;

    /* renamed from: h */
    public final C1077w0 f5763h;

    /* renamed from: i */
    public final C1046j f5764i;

    /* renamed from: j */
    public final Object f5765j;

    public C1075v0(C1081y0 c1081y0, C1077w0 c1077w0, C1046j c1046j, Object obj) {
        this.f5762g = c1081y0;
        this.f5763h = c1077w0;
        this.f5764i = c1046j;
        this.f5765j = obj;
    }

    @Override // p186y5.InterfaceC2210c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        mo2884l((Throwable) obj);
        return C1386i.f6605a;
    }

    @Override // p071i6.AbstractC1073u0
    /* renamed from: l */
    public final void mo2884l(Throwable th) {
        C1046j c1046jM2933L = C1081y0.m2933L(this.f5764i);
        C1081y0 c1081y0 = this.f5762g;
        C1077w0 c1077w0 = this.f5763h;
        Object obj = this.f5765j;
        if (c1046jM2933L != null) {
            while (c1046jM2933L.f5719g.m2938I((2 & 1) == 0, (2 & 2) != 0, new C1075v0(c1081y0, c1077w0, c1046jM2933L, obj)) == C1024b1.f5696c) {
                c1046jM2933L = C1081y0.m2933L(c1046jM2933L);
                if (c1046jM2933L == null) {
                }
            }
            return;
        }
        c1081y0.mo2858k(c1081y0.m2952w(c1077w0, obj));
    }
}

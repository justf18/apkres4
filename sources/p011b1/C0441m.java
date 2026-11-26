package p011b1;

import p188z0.AbstractC2292a;
import p188z0.AbstractC2298g;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.m */
/* loaded from: classes.dex */
public final class C0441m extends AbstractC0424d0 {

    /* renamed from: q */
    public final /* synthetic */ C0443n f2421q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0441m(C0443n c0443n) {
        super(c0443n);
        this.f2421q = c0443n;
    }

    @Override // p188z0.InterfaceC2296e
    /* renamed from: a */
    public final AbstractC2298g mo1490a(long j7) {
        m5072x(j7);
        C0443n c0443n = this.f2421q;
        C0419b c0419b = c0443n.f2430F;
        AbstractC0446o0 abstractC0446o0 = c0443n.f2447l;
        AbstractC2326h.m5096b(abstractC0446o0);
        AbstractC2326h.m5096b(abstractC0446o0.mo1493S());
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", c0419b.f2349o);
        throw new ClassCastException();
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: y */
    public final int mo1462y(AbstractC2292a abstractC2292a) {
        int iM1595c = AbstractC0459v.m1595c(this, abstractC2292a);
        this.f2363p.put(abstractC2292a, Integer.valueOf(iM1595c));
        return iM1595c;
    }
}

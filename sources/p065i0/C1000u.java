package p065i0;

import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.u */
/* loaded from: classes.dex */
public final class C1000u extends AbstractC0986g {

    /* renamed from: e */
    public final AbstractC0986g f5604e;

    /* renamed from: f */
    public final boolean f5605f;

    /* renamed from: g */
    public final InterfaceC2210c f5606g;

    public C1000u(AbstractC0986g abstractC0986g, InterfaceC2210c interfaceC2210c, boolean z6) {
        InterfaceC2210c interfaceC2210cMo2740f;
        super(0, C0990k.f5556g);
        this.f5604e = abstractC0986g;
        this.f5605f = z6;
        this.f5606g = AbstractC0992m.m2774k(interfaceC2210c, (abstractC0986g == null || (interfaceC2210cMo2740f = abstractC0986g.mo2740f()) == null) ? ((C0981b) AbstractC0992m.f5572i.get()).f5529e : interfaceC2210cMo2740f, false);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: c */
    public final void mo2733c() {
        AbstractC0986g abstractC0986g;
        this.f5546c = true;
        if (!this.f5605f || (abstractC0986g = this.f5604e) == null) {
            return;
        }
        abstractC0986g.mo2733c();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: d */
    public final int mo2754d() {
        return m2801u().mo2754d();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: e */
    public final C0990k mo2755e() {
        return m2801u().mo2755e();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: f */
    public final InterfaceC2210c mo2740f() {
        return this.f5606g;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: g */
    public final boolean mo2741g() {
        return m2801u().mo2741g();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: i */
    public final InterfaceC2210c mo2743i() {
        return null;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: k */
    public final void mo2734k() {
        AbstractC0836a.m2491g0();
        throw null;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: l */
    public final void mo2735l() {
        AbstractC0836a.m2491g0();
        throw null;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: m */
    public final void mo2736m() {
        m2801u().mo2736m();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: n */
    public final void mo2744n(AbstractC0997r abstractC0997r) {
        m2801u().mo2744n(abstractC0997r);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: t */
    public final AbstractC0986g mo2737t(InterfaceC2210c interfaceC2210c) {
        return AbstractC0992m.m2771h(m2801u().mo2737t(null), AbstractC0992m.m2774k(interfaceC2210c, this.f5606g, true), true);
    }

    /* renamed from: u */
    public final AbstractC0986g m2801u() {
        AbstractC0986g abstractC0986g = this.f5604e;
        return abstractC0986g == null ? (AbstractC0986g) AbstractC0992m.f5572i.get() : abstractC0986g;
    }
}

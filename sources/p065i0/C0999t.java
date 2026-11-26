package p065i0;

import p010b0.C0412d;
import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.t */
/* loaded from: classes.dex */
public final class C0999t extends C0982c {

    /* renamed from: o */
    public final C0982c f5601o;

    /* renamed from: p */
    public final boolean f5602p;

    /* renamed from: q */
    public final boolean f5603q;

    public C0999t(C0982c c0982c, InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2, boolean z6, boolean z7) {
        InterfaceC2210c interfaceC2210c3;
        InterfaceC2210c interfaceC2210c4;
        super(0, C0990k.f5556g, AbstractC0992m.m2774k(interfaceC2210c, (c0982c == null || (interfaceC2210c4 = c0982c.f5529e) == null) ? ((C0981b) AbstractC0992m.f5572i.get()).f5529e : interfaceC2210c4, z6), AbstractC0992m.m2765b(interfaceC2210c2, (c0982c == null || (interfaceC2210c3 = c0982c.f5530f) == null) ? ((C0981b) AbstractC0992m.f5572i.get()).f5530f : interfaceC2210c3));
        this.f5601o = c0982c;
        this.f5602p = z6;
        this.f5603q = z7;
    }

    @Override // p065i0.C0982c
    /* renamed from: A */
    public final C0982c mo2732A(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2) {
        InterfaceC2210c interfaceC2210cM2774k = AbstractC0992m.m2774k(interfaceC2210c, this.f5529e, true);
        InterfaceC2210c interfaceC2210cM2765b = AbstractC0992m.m2765b(interfaceC2210c2, this.f5530f);
        return !this.f5602p ? new C0999t(m2800B().mo2732A(null, interfaceC2210cM2765b), interfaceC2210cM2774k, interfaceC2210cM2765b, false, true) : m2800B().mo2732A(interfaceC2210cM2774k, interfaceC2210cM2765b);
    }

    /* renamed from: B */
    public final C0982c m2800B() {
        C0982c c0982c = this.f5601o;
        return c0982c == null ? (C0982c) AbstractC0992m.f5572i.get() : c0982c;
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: c */
    public final void mo2733c() {
        C0982c c0982c;
        this.f5546c = true;
        if (!this.f5603q || (c0982c = this.f5601o) == null) {
            return;
        }
        c0982c.mo2733c();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: d */
    public final int mo2754d() {
        return m2800B().mo2754d();
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: e */
    public final C0990k mo2755e() {
        return m2800B().mo2755e();
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: g */
    public final boolean mo2741g() {
        return m2800B().mo2741g();
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: h */
    public final int mo2742h() {
        return m2800B().mo2742h();
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: k */
    public final void mo2734k() {
        AbstractC0836a.m2491g0();
        throw null;
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: l */
    public final void mo2735l() {
        AbstractC0836a.m2491g0();
        throw null;
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: m */
    public final void mo2736m() {
        m2800B().mo2736m();
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: n */
    public final void mo2744n(AbstractC0997r abstractC0997r) {
        m2800B().mo2744n(abstractC0997r);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: q */
    public final void mo2757q(int i7) {
        AbstractC0836a.m2491g0();
        throw null;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: r */
    public final void mo2758r(C0990k c0990k) {
        AbstractC0836a.m2491g0();
        throw null;
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: s */
    public final void mo2746s(int i7) {
        m2800B().mo2746s(i7);
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: t */
    public final AbstractC0986g mo2737t(InterfaceC2210c interfaceC2210c) {
        InterfaceC2210c interfaceC2210cM2774k = AbstractC0992m.m2774k(interfaceC2210c, this.f5529e, true);
        return !this.f5602p ? AbstractC0992m.m2771h(m2800B().mo2737t(null), interfaceC2210cM2774k, true) : m2800B().mo2737t(interfaceC2210cM2774k);
    }

    @Override // p065i0.C0982c
    /* renamed from: v */
    public final AbstractC0836a mo2738v() {
        return m2800B().mo2738v();
    }

    @Override // p065i0.C0982c
    /* renamed from: w */
    public final C0412d mo2748w() {
        return m2800B().mo2748w();
    }

    @Override // p065i0.C0982c
    /* renamed from: z */
    public final void mo2751z(C0412d c0412d) {
        AbstractC0836a.m2491g0();
        throw null;
    }
}

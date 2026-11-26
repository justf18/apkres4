package p065i0;

import androidx.emoji2.text.C0241u;
import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.e */
/* loaded from: classes.dex */
public final class C0984e extends AbstractC0986g {

    /* renamed from: e */
    public final AbstractC0986g f5540e;

    /* renamed from: f */
    public final InterfaceC2210c f5541f;

    public C0984e(int i7, C0990k c0990k, InterfaceC2210c interfaceC2210c, AbstractC0986g abstractC0986g) {
        super(i7, c0990k);
        this.f5540e = abstractC0986g;
        abstractC0986g.mo2734k();
        if (interfaceC2210c != null) {
            InterfaceC2210c interfaceC2210cMo2740f = abstractC0986g.mo2740f();
            if (interfaceC2210cMo2740f != null) {
                interfaceC2210c = new C0980a(interfaceC2210c, interfaceC2210cMo2740f, 1);
            }
        } else {
            interfaceC2210c = abstractC0986g.mo2740f();
        }
        this.f5541f = interfaceC2210c;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: c */
    public final void mo2733c() {
        AbstractC0986g abstractC0986g = this.f5540e;
        if (this.f5546c) {
            return;
        }
        if (this.f5545b != abstractC0986g.mo2754d()) {
            m2753a();
        }
        abstractC0986g.mo2735l();
        this.f5546c = true;
        synchronized (AbstractC0992m.f5565b) {
            int i7 = this.f5547d;
            if (i7 >= 0) {
                AbstractC0992m.m2781r(i7);
                this.f5547d = -1;
            }
        }
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: f */
    public final InterfaceC2210c mo2740f() {
        return this.f5541f;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: g */
    public final boolean mo2741g() {
        return true;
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
    /* renamed from: n */
    public final void mo2744n(AbstractC0997r abstractC0997r) {
        C0241u c0241u = AbstractC0992m.f5564a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: t */
    public final AbstractC0986g mo2737t(InterfaceC2210c interfaceC2210c) {
        return new C0984e(this.f5545b, this.f5544a, interfaceC2210c, this.f5540e);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: m */
    public final void mo2736m() {
    }
}

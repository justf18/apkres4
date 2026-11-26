package p065i0;

import androidx.emoji2.text.C0241u;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.f */
/* loaded from: classes.dex */
public final class C0985f extends AbstractC0986g {

    /* renamed from: e */
    public final InterfaceC2210c f5542e;

    /* renamed from: f */
    public int f5543f;

    public C0985f(int i7, C0990k c0990k, InterfaceC2210c interfaceC2210c) {
        super(i7, c0990k);
        this.f5542e = interfaceC2210c;
        this.f5543f = 1;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: c */
    public final void mo2733c() {
        if (this.f5546c) {
            return;
        }
        mo2735l();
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
        return this.f5542e;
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
        this.f5543f++;
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: l */
    public final void mo2735l() {
        int i7 = this.f5543f - 1;
        this.f5543f = i7;
        if (i7 == 0) {
            m2753a();
        }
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
        AbstractC0992m.m2767d(this);
        return new C0984e(this.f5545b, this.f5544a, interfaceC2210c, this);
    }

    @Override // p065i0.AbstractC0986g
    /* renamed from: m */
    public final void mo2736m() {
    }
}

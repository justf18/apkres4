package p065i0;

import androidx.compose.p008ui.platform.C0172p0;
import p048g.AbstractC0836a;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.b */
/* loaded from: classes.dex */
public final class C0981b extends C0982c {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C0981b(int i7, C0990k c0990k) {
        InterfaceC2210c c0172p0;
        synchronized (AbstractC0992m.f5565b) {
            ?? r1 = AbstractC0992m.f5571h;
            AbstractC2326h.m5099e("<this>", r1);
            c0172p0 = (InterfaceC2210c) (r1.size() == 1 ? r1.get(0) : null);
            c0172p0 = c0172p0 == null ? new C0172p0(8, r1) : c0172p0;
        }
        super(i7, c0990k, null, c0172p0);
    }

    @Override // p065i0.C0982c
    /* renamed from: A */
    public final C0982c mo2732A(InterfaceC2210c interfaceC2210c, InterfaceC2210c interfaceC2210c2) {
        return (C0982c) ((AbstractC0986g) AbstractC0992m.m2769f(new C0172p0(new C0980a(interfaceC2210c, interfaceC2210c2, 0))));
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: c */
    public final void mo2733c() {
        synchronized (AbstractC0992m.f5565b) {
            int i7 = this.f5547d;
            if (i7 >= 0) {
                AbstractC0992m.m2781r(i7);
                this.f5547d = -1;
            }
        }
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
        AbstractC0992m.m2764a();
    }

    @Override // p065i0.C0982c, p065i0.AbstractC0986g
    /* renamed from: t */
    public final AbstractC0986g mo2737t(InterfaceC2210c interfaceC2210c) {
        return (AbstractC0986g) AbstractC0992m.m2769f(new C0172p0(new C0172p0(9, interfaceC2210c)));
    }

    @Override // p065i0.C0982c
    /* renamed from: v */
    public final AbstractC0836a mo2738v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}

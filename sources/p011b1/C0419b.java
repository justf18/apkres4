package p011b1;

import androidx.compose.p008ui.platform.AndroidComposeView;
import p002a1.C0025a;
import p002a1.InterfaceC0027c;
import p042f1.C0806f;
import p081k0.AbstractC1173c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.b */
/* loaded from: classes.dex */
public final class C0419b extends AbstractC1173c implements InterfaceC0462w0, InterfaceC0027c, InterfaceC0456t0, InterfaceC0421c {

    /* renamed from: o */
    public AbstractC0430g0 f2349o;

    @Override // p002a1.InterfaceC0027c
    /* renamed from: a */
    public final C0025a mo111a() {
        return C0025a.f56a;
    }

    @Override // p011b1.InterfaceC0462w0
    /* renamed from: b */
    public final void mo1449b(C0806f c0806f) {
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsModifier", this.f2349o);
        throw new ClassCastException();
    }

    @Override // p081k0.AbstractC1173c
    /* renamed from: e */
    public final void mo1450e() {
        m1452k(true);
    }

    @Override // p011b1.InterfaceC0456t0
    /* renamed from: f */
    public final boolean mo362f() {
        return this.f6090n;
    }

    @Override // p081k0.AbstractC1173c
    /* renamed from: g */
    public final void mo1451g() {
        m1453l();
    }

    /* renamed from: k */
    public final void m1452k(boolean z6) {
        if (!this.f6090n) {
            throw new IllegalStateException("initializeModifier called on unattached node");
        }
        if ((this.f6080d & 4) != 0 && !z6) {
            AbstractC0459v.m1605n(this, 2).m1527a0();
        }
        if ((this.f6080d & 2) != 0) {
            C0464x0 c0464x0 = AbstractC0459v.m1606o(this).f2497w.f2399d;
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode", c0464x0);
            if (c0464x0.f2537o) {
                AbstractC0446o0 abstractC0446o0 = this.f6085i;
                AbstractC2326h.m5096b(abstractC0446o0);
                ((C0443n) abstractC0446o0).f2430F = this;
                InterfaceC0452r0 interfaceC0452r0 = abstractC0446o0.f2445A;
                if (interfaceC0452r0 != null) {
                    interfaceC0452r0.invalidate();
                }
            }
            if (!z6) {
                AbstractC0459v.m1605n(this, 2).m1527a0();
                AbstractC0459v.m1606o(this).m1574u();
            }
        }
        if ((this.f6080d & 8) != 0) {
            ((AndroidComposeView) AbstractC0459v.m1607p(this)).m304v();
        }
    }

    /* renamed from: l */
    public final void m1453l() {
        if (!this.f6090n) {
            throw new IllegalStateException("unInitializeModifier called on unattached node");
        }
        if ((this.f6080d & 8) != 0) {
            ((AndroidComposeView) AbstractC0459v.m1607p(this)).m304v();
        }
    }

    public final String toString() {
        return this.f2349o.toString();
    }
}

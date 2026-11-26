package p071i6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p110n6.C1516j;
import p110n6.C1523q;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.u0 */
/* loaded from: classes.dex */
public abstract class AbstractC1073u0 extends C1516j implements InterfaceC1026c0, InterfaceC1056m0, InterfaceC2210c {

    /* renamed from: f */
    public C1081y0 f5751f;

    @Override // p071i6.InterfaceC1026c0
    /* renamed from: a */
    public final void mo2856a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C1081y0 c1081y0M2907k = m2907k();
        while (true) {
            Object objM2936E = c1081y0M2907k.m2936E();
            if (objM2936E instanceof AbstractC1073u0) {
                if (objM2936E != this) {
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1081y0.f5777c;
                C1032e0 c1032e0 = AbstractC1074v.f5761j;
                while (!atomicReferenceFieldUpdater2.compareAndSet(c1081y0M2907k, objM2936E, c1032e0)) {
                    if (atomicReferenceFieldUpdater2.get(c1081y0M2907k) != objM2936E) {
                        break;
                    }
                }
                return;
            }
            if (!(objM2936E instanceof InterfaceC1056m0) || ((InterfaceC1056m0) objM2936E).mo2854e() == null) {
                return;
            }
            while (true) {
                Object objM3634h = m3634h();
                if (objM3634h instanceof C1523q) {
                    return;
                }
                if (objM3634h == this) {
                    return;
                }
                AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", objM3634h);
                C1516j c1516j = (C1516j) objM3634h;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = C1516j.f6870e;
                C1523q c1523q = (C1523q) atomicReferenceFieldUpdater3.get(c1516j);
                if (c1523q == null) {
                    c1523q = new C1523q(c1516j);
                    atomicReferenceFieldUpdater3.lazySet(c1516j, c1523q);
                }
                do {
                    atomicReferenceFieldUpdater = C1516j.f6868c;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, objM3634h, c1523q)) {
                        c1516j.m3632f();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == objM3634h);
            }
        }
    }

    @Override // p071i6.InterfaceC1056m0
    /* renamed from: b */
    public final boolean mo2853b() {
        return true;
    }

    @Override // p071i6.InterfaceC1056m0
    /* renamed from: e */
    public final C1021a1 mo2854e() {
        return null;
    }

    public InterfaceC1065q0 getParent() {
        return m2907k();
    }

    /* renamed from: k */
    public final C1081y0 m2907k() {
        C1081y0 c1081y0 = this.f5751f;
        if (c1081y0 != null) {
            return c1081y0;
        }
        AbstractC2326h.m5102h("job");
        throw null;
    }

    /* renamed from: l */
    public abstract void mo2884l(Throwable th);

    @Override // p110n6.C1516j
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC1074v.m2913f(this) + "[job@" + AbstractC1074v.m2913f(m2907k()) + ']';
    }
}

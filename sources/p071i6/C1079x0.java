package p071i6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p110n6.AbstractC1507a;
import p110n6.AbstractC1508b;
import p110n6.C1516j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.x0 */
/* loaded from: classes.dex */
public final class C1079x0 extends AbstractC1508b {

    /* renamed from: b */
    public final AbstractC1073u0 f5773b;

    /* renamed from: c */
    public C1021a1 f5774c;

    /* renamed from: d */
    public final /* synthetic */ C1081y0 f5775d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC1056m0 f5776e;

    public C1079x0(AbstractC1073u0 abstractC1073u0, C1081y0 c1081y0, InterfaceC1056m0 interfaceC1056m0) {
        this.f5775d = c1081y0;
        this.f5776e = interfaceC1056m0;
        this.f5773b = abstractC1073u0;
    }

    @Override // p110n6.AbstractC1508b
    /* renamed from: b */
    public final void mo2931b(Object obj, Object obj2) {
        C1516j c1516j = (C1516j) obj;
        boolean z6 = obj2 == null;
        AbstractC1073u0 abstractC1073u0 = this.f5773b;
        InterfaceC1056m0 interfaceC1056m0 = z6 ? abstractC1073u0 : this.f5774c;
        if (interfaceC1056m0 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1516j.f6868c;
            while (!atomicReferenceFieldUpdater.compareAndSet(c1516j, this, interfaceC1056m0)) {
                if (atomicReferenceFieldUpdater.get(c1516j) != this) {
                    return;
                }
            }
            if (z6) {
                C1021a1 c1021a1 = this.f5774c;
                AbstractC2326h.m5096b(c1021a1);
                abstractC1073u0.m3633g(c1021a1);
            }
        }
    }

    @Override // p110n6.AbstractC1508b
    /* renamed from: c */
    public final C0239s mo2932c(Object obj) {
        if (this.f5775d.m2936E() == this.f5776e) {
            return null;
        }
        return AbstractC1507a.f6848e;
    }
}

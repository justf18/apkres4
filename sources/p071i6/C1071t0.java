package p071i6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.t0 */
/* loaded from: classes.dex */
public class C1071t0 extends C1081y0 {

    /* renamed from: e */
    public final boolean f5750e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071t0(InterfaceC1065q0 interfaceC1065q0) {
        super(true);
        boolean z6 = true;
        m2937H(interfaceC1065q0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1081y0.f5778d;
        InterfaceC1043i interfaceC1043i = (InterfaceC1043i) atomicReferenceFieldUpdater.get(this);
        C1046j c1046j = interfaceC1043i instanceof C1046j ? (C1046j) interfaceC1043i : null;
        if (c1046j == null) {
            z6 = false;
            break;
        }
        C1081y0 c1081y0M2907k = c1046j.m2907k();
        while (!c1081y0M2907k.mo2905A()) {
            InterfaceC1043i interfaceC1043i2 = (InterfaceC1043i) atomicReferenceFieldUpdater.get(c1081y0M2907k);
            C1046j c1046j2 = interfaceC1043i2 instanceof C1046j ? (C1046j) interfaceC1043i2 : null;
            if (c1046j2 == null) {
                z6 = false;
                break;
            }
            c1081y0M2907k = c1046j2.m2907k();
        }
        this.f5750e = z6;
    }

    @Override // p071i6.C1081y0
    /* renamed from: A */
    public final boolean mo2905A() {
        return this.f5750e;
    }

    @Override // p071i6.C1081y0
    /* renamed from: B */
    public final boolean mo2906B() {
        return true;
    }
}

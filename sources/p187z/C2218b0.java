package p187z;

import p186y5.InterfaceC2208a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.b0 */
/* loaded from: classes.dex */
public final class C2218b0 extends AbstractC2216a1 {

    /* renamed from: b */
    public final InterfaceC2276u1 f9088b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2218b0(InterfaceC2208a interfaceC2208a) {
        super(interfaceC2208a);
        C2251m0 c2251m0 = C2251m0.f9241g;
        this.f9088b = c2251m0;
    }

    @Override // p187z.AbstractC2216a1
    /* renamed from: b */
    public final InterfaceC2282w1 mo4886b(Object obj, InterfaceC2282w1 interfaceC2282w1) {
        if (interfaceC2282w1 == null || !(interfaceC2282w1 instanceof InterfaceC2263q0)) {
            int i7 = AbstractC2217b.f9087b;
            return new C2278v0(obj, this.f9088b);
        }
        ((InterfaceC2263q0) interfaceC2282w1).setValue(obj);
        return interfaceC2282w1;
    }
}

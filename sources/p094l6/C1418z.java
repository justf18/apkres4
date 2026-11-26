package p094l6;

import p048g.AbstractC0836a;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;
import p187z.EnumC2228e1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.z */
/* loaded from: classes.dex */
public final class C1418z extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f6695g;

    /* renamed from: h */
    public /* synthetic */ Object f6696h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1418z(int i7, InterfaceC1634d interfaceC1634d, int i8) {
        super(i7, interfaceC1634d);
        this.f6695g = i8;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f6695g) {
            case 0:
                C1418z c1418z = new C1418z(2, interfaceC1634d, 0);
                c1418z.f6696h = obj;
                return c1418z;
            default:
                C1418z c1418z2 = new C1418z(2, interfaceC1634d, 1);
                c1418z2.f6696h = obj;
                return c1418z2;
        }
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        switch (this.f6695g) {
            case 0:
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                AbstractC0836a.m2485d0(obj);
                return Boolean.valueOf(((EnumC1414v) this.f6696h) != EnumC1414v.f6684c);
            default:
                EnumC1729a enumC1729a2 = EnumC1729a.f7419c;
                AbstractC0836a.m2485d0(obj);
                return Boolean.valueOf(((EnumC2228e1) this.f6696h) == EnumC2228e1.f9113c);
        }
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6695g) {
            case 0:
                return ((C1418z) mo380e((EnumC1414v) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
            default:
                return ((C1418z) mo380e((EnumC2228e1) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
        }
    }
}

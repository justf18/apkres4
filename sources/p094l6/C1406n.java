package p094l6;

import p048g.AbstractC0836a;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.n */
/* loaded from: classes.dex */
public final class C1406n extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public /* synthetic */ int f6660g;

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        C1406n c1406n = new C1406n(2, interfaceC1634d);
        c1406n.f6660g = ((Number) obj).intValue();
        return c1406n;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        AbstractC0836a.m2485d0(obj);
        return Boolean.valueOf(this.f6660g > 0);
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1406n) mo380e(Integer.valueOf(((Number) obj).intValue()), (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
    }
}

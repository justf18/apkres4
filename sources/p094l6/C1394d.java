package p094l6;

import p093l5.C1386i;
import p102m6.AbstractC1460c;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.d */
/* loaded from: classes.dex */
public final class C1394d implements InterfaceC1396e {

    /* renamed from: c */
    public final InterfaceC1396e f6626c;

    public C1394d(InterfaceC1396e interfaceC1396e) {
        this.f6626c = interfaceC1396e;
    }

    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    public final Object mo81i(InterfaceC1398f interfaceC1398f, InterfaceC1634d interfaceC1634d) {
        C2331m c2331m = new C2331m();
        c2331m.f9483c = AbstractC1460c.f6728b;
        Object objMo81i = this.f6626c.mo81i(new C1392c(this, c2331m, interfaceC1398f), interfaceC1634d);
        return objMo81i == EnumC1729a.f7419c ? objMo81i : C1386i.f6605a;
    }
}

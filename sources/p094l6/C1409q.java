package p094l6;

import p102m6.C1464g;
import p102m6.InterfaceC1471n;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.q */
/* loaded from: classes.dex */
public final class C1409q implements InterfaceC1391b0, InterfaceC1396e, InterfaceC1471n {

    /* renamed from: c */
    public final /* synthetic */ C1395d0 f6667c;

    public C1409q(C1395d0 c1395d0) {
        this.f6667c = c1395d0;
    }

    @Override // p102m6.InterfaceC1471n
    /* renamed from: g */
    public final InterfaceC1396e mo3395g(InterfaceC1639i interfaceC1639i, int i7, int i8) {
        return ((((i7 < 0 || i7 >= 2) && i7 != -2) || i8 != 2) && !((i7 == 0 || i7 == -3) && i8 == 1)) ? new C1464g(this, interfaceC1639i, i7, i8) : this;
    }

    @Override // p094l6.InterfaceC1391b0
    public final Object getValue() {
        return this.f6667c.getValue();
    }

    @Override // p094l6.InterfaceC1396e
    /* renamed from: i */
    public final Object mo81i(InterfaceC1398f interfaceC1398f, InterfaceC1634d interfaceC1634d) {
        this.f6667c.mo81i(interfaceC1398f, interfaceC1634d);
        return EnumC1729a.f7419c;
    }
}

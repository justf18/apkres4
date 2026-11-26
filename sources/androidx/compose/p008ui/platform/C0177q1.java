package androidx.compose.p008ui.platform;

import p081k0.C1175e;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2217b;
import p187z.C2272t0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.q1 */
/* loaded from: classes.dex */
public final class C0177q1 implements InterfaceC1637g {

    /* renamed from: c */
    public final C2272t0 f880c;

    public C0177q1() {
        int i7 = AbstractC2217b.f9087b;
        this.f880c = new C2272t0(1.0f);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3762T(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1637g
    public InterfaceC1638h getKey() {
        return C1175e.f6091c;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3791u(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        return interfaceC2212e.invoke(obj, this);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        return AbstractC1593j.m3766Z(this, interfaceC1639i);
    }
}

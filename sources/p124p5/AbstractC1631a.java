package p124p5;

import p121p1.AbstractC1593j;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p5.a */
/* loaded from: classes.dex */
public abstract class AbstractC1631a implements InterfaceC1637g {

    /* renamed from: c */
    public final InterfaceC1638h f7124c;

    public AbstractC1631a(InterfaceC1638h interfaceC1638h) {
        this.f7124c = interfaceC1638h;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3762T(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1637g
    public final InterfaceC1638h getKey() {
        return this.f7124c;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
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

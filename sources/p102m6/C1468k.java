package p102m6;

import p071i6.AbstractC1074v;
import p093l5.C1386i;
import p094l6.InterfaceC1396e;
import p094l6.InterfaceC1398f;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2213f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.k */
/* loaded from: classes.dex */
public final class C1468k extends AbstractC1463f {

    /* renamed from: g */
    public final AbstractC1801g f6751g;

    /* JADX WARN: Multi-variable type inference failed */
    public C1468k(InterfaceC2213f interfaceC2213f, InterfaceC1396e interfaceC1396e, InterfaceC1639i interfaceC1639i, int i7, int i8) {
        super(interfaceC1396e, interfaceC1639i, i7, i8);
        this.f6751g = (AbstractC1801g) interfaceC2213f;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [r5.g, y5.f] */
    @Override // p102m6.AbstractC1463f
    /* renamed from: a */
    public final AbstractC1463f mo3558a(InterfaceC1639i interfaceC1639i, int i7, int i8) {
        return new C1468k(this.f6751g, this.f6736f, interfaceC1639i, i7, i8);
    }

    @Override // p102m6.AbstractC1463f
    /* renamed from: c */
    public final Object mo3560c(InterfaceC1398f interfaceC1398f, AbstractC1797c abstractC1797c) throws Throwable {
        Object objM2909b = AbstractC1074v.m2909b(new C1465h(this, interfaceC1398f, null), abstractC1797c);
        return objM2909b == EnumC1729a.f7419c ? objM2909b : C1386i.f6605a;
    }
}

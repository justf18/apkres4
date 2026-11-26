package p102m6;

import p093l5.C1386i;
import p094l6.InterfaceC1396e;
import p094l6.InterfaceC1398f;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.g */
/* loaded from: classes.dex */
public final class C1464g extends AbstractC1463f {
    @Override // p102m6.AbstractC1463f
    /* renamed from: a */
    public final AbstractC1463f mo3558a(InterfaceC1639i interfaceC1639i, int i7, int i8) {
        return new C1464g(this.f6736f, interfaceC1639i, i7, i8);
    }

    @Override // p102m6.AbstractC1463f
    /* renamed from: b */
    public final InterfaceC1396e mo3559b() {
        return this.f6736f;
    }

    @Override // p102m6.AbstractC1463f
    /* renamed from: c */
    public final Object mo3560c(InterfaceC1398f interfaceC1398f, AbstractC1797c abstractC1797c) {
        Object objMo81i = this.f6736f.mo81i(interfaceC1398f, abstractC1797c);
        return objMo81i == EnumC1729a.f7419c ? objMo81i : C1386i.f6605a;
    }
}

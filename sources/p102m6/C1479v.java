package p102m6;

import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p139r5.InterfaceC1798d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.v */
/* loaded from: classes.dex */
public final class C1479v implements InterfaceC1634d, InterfaceC1798d {

    /* renamed from: c */
    public final InterfaceC1634d f6766c;

    /* renamed from: d */
    public final InterfaceC1639i f6767d;

    public C1479v(InterfaceC1634d interfaceC1634d, InterfaceC1639i interfaceC1639i) {
        this.f6766c = interfaceC1634d;
        this.f6767d = interfaceC1639i;
    }

    @Override // p139r5.InterfaceC1798d
    /* renamed from: a */
    public final InterfaceC1798d mo2864a() {
        InterfaceC1634d interfaceC1634d = this.f6766c;
        if (interfaceC1634d instanceof InterfaceC1798d) {
            return (InterfaceC1798d) interfaceC1634d;
        }
        return null;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        return this.f6767d;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: g */
    public final void mo2562g(Object obj) {
        this.f6766c.mo2562g(obj);
    }
}

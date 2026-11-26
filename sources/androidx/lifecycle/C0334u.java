package androidx.lifecycle;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.lifecycle.u */
/* loaded from: classes.dex */
public final class C0334u {

    /* renamed from: a */
    public EnumC0320n f1790a;

    /* renamed from: b */
    public InterfaceC0328r f1791b;

    /* renamed from: a */
    public final void m1042a(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        EnumC0320n enumC0320nM1034a = enumC0318m.m1034a();
        EnumC0320n enumC0320n = this.f1790a;
        AbstractC2326h.m5099e("state1", enumC0320n);
        if (enumC0320nM1034a.compareTo(enumC0320n) < 0) {
            enumC0320n = enumC0320nM1034a;
        }
        this.f1790a = enumC0320n;
        this.f1791b.mo129c(interfaceC0332t, enumC0318m);
        this.f1790a = enumC0320nM1034a;
    }
}

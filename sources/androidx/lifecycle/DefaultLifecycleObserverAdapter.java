package androidx.lifecycle;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements InterfaceC0328r {

    /* renamed from: c */
    public final InterfaceC0302e f1720c;

    /* renamed from: d */
    public final InterfaceC0328r f1721d;

    public DefaultLifecycleObserverAdapter(InterfaceC0302e interfaceC0302e, InterfaceC0328r interfaceC0328r) {
        AbstractC2326h.m5099e("defaultLifecycleObserver", interfaceC0302e);
        this.f1720c = interfaceC0302e;
        this.f1721d = interfaceC0328r;
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        int i7 = AbstractC0304f.f1746a[enumC0318m.ordinal()];
        InterfaceC0302e interfaceC0302e = this.f1720c;
        switch (i7) {
            case 1:
                interfaceC0302e.getClass();
                break;
            case 2:
                interfaceC0302e.mo331d(interfaceC0332t);
                break;
            case 3:
                interfaceC0302e.mo292b(interfaceC0332t);
                break;
            case 4:
                interfaceC0302e.getClass();
                break;
            case 5:
                interfaceC0302e.mo332e(interfaceC0332t);
                break;
            case 6:
                interfaceC0302e.getClass();
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC0328r interfaceC0328r = this.f1721d;
        if (interfaceC0328r != null) {
            interfaceC0328r.mo129c(interfaceC0332t, enumC0318m);
        }
    }
}

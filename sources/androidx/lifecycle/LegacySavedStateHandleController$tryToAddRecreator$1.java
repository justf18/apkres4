package androidx.lifecycle;

import p107n3.C1501d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class LegacySavedStateHandleController$tryToAddRecreator$1 implements InterfaceC0328r {

    /* renamed from: c */
    public final /* synthetic */ AbstractC0322o f1722c;

    /* renamed from: d */
    public final /* synthetic */ C1501d f1723d;

    public LegacySavedStateHandleController$tryToAddRecreator$1(AbstractC0322o abstractC0322o, C1501d c1501d) {
        this.f1722c = abstractC0322o;
        this.f1723d = c1501d;
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) throws NoSuchMethodException, SecurityException {
        if (enumC0318m == EnumC0318m.ON_START) {
            this.f1722c.mo1039b(this);
            this.f1723d.m3598d();
        }
    }
}

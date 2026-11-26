package androidx.lifecycle;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class SavedStateHandleAttacher implements InterfaceC0328r {

    /* renamed from: c */
    public final C0313j0 f1726c;

    public SavedStateHandleAttacher(C0313j0 c0313j0) {
        this.f1726c = c0313j0;
    }

    @Override // androidx.lifecycle.InterfaceC0328r
    /* renamed from: c */
    public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
        if (enumC0318m != EnumC0318m.ON_CREATE) {
            throw new IllegalStateException(("Next event must be ON_CREATE, it was " + enumC0318m).toString());
        }
        interfaceC0332t.getLifecycle().mo1039b(this);
        C0313j0 c0313j0 = this.f1726c;
        if (c0313j0.f1759b) {
            return;
        }
        c0313j0.f1760c = c0313j0.f1758a.m3595a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        c0313j0.f1759b = true;
    }
}

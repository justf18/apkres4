package p193z5;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z5.j */
/* loaded from: classes.dex */
public final class C2328j implements InterfaceC2321c {

    /* renamed from: a */
    public final Class f9480a;

    public C2328j(Class cls) {
        this.f9480a = cls;
    }

    @Override // p193z5.InterfaceC2321c
    /* renamed from: a */
    public final Class mo5093a() {
        return this.f9480a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2328j) {
            return AbstractC2326h.m5095a(this.f9480a, ((C2328j) obj).f9480a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9480a.hashCode();
    }

    public final String toString() {
        return this.f9480a.toString() + " (Kotlin reflection is not available)";
    }
}

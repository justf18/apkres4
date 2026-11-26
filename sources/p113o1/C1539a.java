package p113o1;

import p120p0.C1573f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o1.a */
/* loaded from: classes.dex */
public final class C1539a implements InterfaceC1544f {

    /* renamed from: a */
    public final float f6923a;

    public C1539a(float f7) {
        this.f6923a = f7;
    }

    @Override // p113o1.InterfaceC1544f
    /* renamed from: a */
    public final long mo3670a() {
        int i7 = C1573f.f6962f;
        return C1573f.f6961e;
    }

    @Override // p113o1.InterfaceC1544f
    /* renamed from: c */
    public final float mo3671c() {
        return this.f6923a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1539a) && Float.compare(this.f6923a, ((C1539a) obj).f6923a) == 0;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        return "BrushStyle(value=null, alpha=" + this.f6923a + ')';
    }
}

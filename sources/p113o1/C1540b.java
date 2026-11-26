package p113o1;

import p120p0.C1573f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o1.b */
/* loaded from: classes.dex */
public final class C1540b implements InterfaceC1544f {

    /* renamed from: a */
    public final long f6924a;

    public C1540b(long j7) {
        this.f6924a = j7;
        if (j7 == C1573f.f6961e) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // p113o1.InterfaceC1544f
    /* renamed from: a */
    public final long mo3670a() {
        return this.f6924a;
    }

    @Override // p113o1.InterfaceC1544f
    /* renamed from: c */
    public final float mo3671c() {
        return C1573f.m3730d(this.f6924a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1540b) && C1573f.m3729c(this.f6924a, ((C1540b) obj).f6924a);
    }

    public final int hashCode() {
        int i7 = C1573f.f6962f;
        return Long.hashCode(this.f6924a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C1573f.m3734h(this.f6924a)) + ')';
    }
}

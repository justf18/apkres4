package p135r0;

import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p120p0.InterfaceC1571d;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r0.a */
/* loaded from: classes.dex */
public final class C1733a {

    /* renamed from: a */
    public InterfaceC1585b f7428a;

    /* renamed from: b */
    public EnumC1594k f7429b;

    /* renamed from: c */
    public InterfaceC1571d f7430c;

    /* renamed from: d */
    public long f7431d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1733a) {
            C1733a c1733a = (C1733a) obj;
            if (AbstractC2326h.m5095a(this.f7428a, c1733a.f7428a) && this.f7429b == c1733a.f7429b && AbstractC2326h.m5095a(this.f7430c, c1733a.f7430c)) {
                long j7 = this.f7431d;
                long j8 = c1733a.f7431d;
                int i7 = AbstractC1538f.f6922c;
                return j7 == j8;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f7430c.hashCode() + ((this.f7429b.hashCode() + (this.f7428a.hashCode() * 31)) * 31)) * 31;
        long j7 = this.f7431d;
        int i7 = AbstractC1538f.f6922c;
        return Long.hashCode(j7) + iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("DrawParams(density=");
        sb.append(this.f7428a);
        sb.append(", layoutDirection=");
        sb.append(this.f7429b);
        sb.append(", canvas=");
        sb.append(this.f7430c);
        sb.append(", size=");
        long j7 = this.f7431d;
        if (j7 != AbstractC1538f.f6921b) {
            str = "Size(" + AbstractC1445k.m3500S(AbstractC1538f.m3669b(j7)) + ", " + AbstractC1445k.m3500S(AbstractC1538f.m3668a(j7)) + ')';
        } else {
            str = "Size.Unspecified";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}

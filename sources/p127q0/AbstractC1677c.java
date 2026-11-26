package p127q0;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.c */
/* loaded from: classes.dex */
public abstract class AbstractC1677c {

    /* renamed from: a */
    public final String f7245a;

    /* renamed from: b */
    public final long f7246b;

    /* renamed from: c */
    public final int f7247c;

    public AbstractC1677c(int i7, String str, long j7) {
        this.f7245a = str;
        this.f7246b = j7;
        this.f7247c = i7;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i7 < -1 || i7 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    /* renamed from: a */
    public abstract float mo3946a(int i7);

    /* renamed from: b */
    public abstract float mo3947b(int i7);

    /* renamed from: c */
    public boolean mo3948c() {
        return false;
    }

    /* renamed from: d */
    public abstract long mo3949d(float f7, float f8, float f9);

    /* renamed from: e */
    public abstract float mo3950e(float f7, float f8, float f9);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC1677c abstractC1677c = (AbstractC1677c) obj;
        if (this.f7247c == abstractC1677c.f7247c && AbstractC2326h.m5095a(this.f7245a, abstractC1677c.f7245a)) {
            return AbstractC1676b.m3945a(this.f7246b, abstractC1677c.f7246b);
        }
        return false;
    }

    /* renamed from: f */
    public abstract long mo3951f(float f7, float f8, float f9, float f10, AbstractC1677c abstractC1677c);

    public int hashCode() {
        int iHashCode = this.f7245a.hashCode() * 31;
        int i7 = AbstractC1676b.f7244e;
        return ((Long.hashCode(this.f7246b) + iHashCode) * 31) + this.f7247c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7245a);
        sb.append(" (id=");
        sb.append(this.f7247c);
        sb.append(", model=");
        long j7 = AbstractC1676b.f7240a;
        long j8 = this.f7246b;
        sb.append((Object) (AbstractC1676b.m3945a(j8, j7) ? "Rgb" : AbstractC1676b.m3945a(j8, AbstractC1676b.f7241b) ? "Xyz" : AbstractC1676b.m3945a(j8, AbstractC1676b.f7242c) ? "Lab" : AbstractC1676b.m3945a(j8, AbstractC1676b.f7243d) ? "Cmyk" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }
}

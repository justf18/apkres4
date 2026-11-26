package p127q0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.p */
/* loaded from: classes.dex */
public final class C1690p {

    /* renamed from: a */
    public final double f7294a;

    /* renamed from: b */
    public final double f7295b;

    /* renamed from: c */
    public final double f7296c;

    /* renamed from: d */
    public final double f7297d;

    /* renamed from: e */
    public final double f7298e;

    public C1690p(double d7, double d8, double d9, double d10, double d11) {
        this.f7294a = d7;
        this.f7295b = d8;
        this.f7296c = d9;
        this.f7297d = d10;
        this.f7298e = d11;
        if (Double.isNaN(d8) || Double.isNaN(d9) || Double.isNaN(d10) || Double.isNaN(d11) || Double.isNaN(0.0d) || Double.isNaN(0.0d) || Double.isNaN(d7)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d11 < 0.0d || d11 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d11);
        }
        if (d11 == 0.0d && (d8 == 0.0d || d7 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d11 >= 1.0d && d10 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d8 == 0.0d || d7 == 0.0d) && d10 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d10 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d8 < 0.0d || d7 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1690p)) {
            return false;
        }
        C1690p c1690p = (C1690p) obj;
        return Double.compare(this.f7294a, c1690p.f7294a) == 0 && Double.compare(this.f7295b, c1690p.f7295b) == 0 && Double.compare(this.f7296c, c1690p.f7296c) == 0 && Double.compare(this.f7297d, c1690p.f7297d) == 0 && Double.compare(this.f7298e, c1690p.f7298e) == 0 && Double.compare(0.0d, 0.0d) == 0 && Double.compare(0.0d, 0.0d) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(0.0d) + ((Double.hashCode(0.0d) + ((Double.hashCode(this.f7298e) + ((Double.hashCode(this.f7297d) + ((Double.hashCode(this.f7296c) + ((Double.hashCode(this.f7295b) + (Double.hashCode(this.f7294a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f7294a + ", a=" + this.f7295b + ", b=" + this.f7296c + ", c=" + this.f7297d + ", d=" + this.f7298e + ", e=0.0, f=0.0)";
    }
}

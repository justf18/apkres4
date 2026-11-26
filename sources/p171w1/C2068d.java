package p171w1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.d */
/* loaded from: classes.dex */
public final class C2068d extends C2069e {

    /* renamed from: e */
    public final double f8178e;

    /* renamed from: f */
    public final double f8179f;

    /* renamed from: g */
    public final double f8180g;

    /* renamed from: h */
    public final double f8181h;

    public C2068d(String str) {
        super(0);
        this.f8185b = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f8178e = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i7 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i7);
        this.f8179f = Double.parseDouble(str.substring(i7, iIndexOf3).trim());
        int i8 = iIndexOf3 + 1;
        int iIndexOf4 = str.indexOf(44, i8);
        this.f8180g = Double.parseDouble(str.substring(i8, iIndexOf4).trim());
        int i9 = iIndexOf4 + 1;
        this.f8181h = Double.parseDouble(str.substring(i9, str.indexOf(41, i9)).trim());
    }

    @Override // p171w1.C2069e
    /* renamed from: a */
    public final double mo4622a(double d7) {
        if (d7 <= 0.0d) {
            return 0.0d;
        }
        if (d7 >= 1.0d) {
            return 1.0d;
        }
        double d8 = 0.5d;
        double d9 = 0.5d;
        while (d8 > 0.01d) {
            d8 *= 0.5d;
            d9 = m4624e(d9) < d7 ? d9 + d8 : d9 - d8;
        }
        double d10 = d9 - d8;
        double dM4624e = m4624e(d10);
        double d11 = d9 + d8;
        double dM4624e2 = m4624e(d11);
        double dM4625f = m4625f(d10);
        return (((d7 - dM4624e) * (m4625f(d11) - dM4625f)) / (dM4624e2 - dM4624e)) + dM4625f;
    }

    @Override // p171w1.C2069e
    /* renamed from: b */
    public final double mo4623b(double d7) {
        double d8 = 0.5d;
        double d9 = 0.5d;
        while (d8 > 1.0E-4d) {
            d8 *= 0.5d;
            d9 = m4624e(d9) < d7 ? d9 + d8 : d9 - d8;
        }
        double d10 = d9 - d8;
        double d11 = d9 + d8;
        return (m4625f(d11) - m4625f(d10)) / (m4624e(d11) - m4624e(d10));
    }

    /* renamed from: e */
    public final double m4624e(double d7) {
        double d8 = 1.0d - d7;
        double d9 = 3.0d * d8;
        double d10 = d8 * d9 * d7;
        double d11 = d9 * d7 * d7;
        return (this.f8180g * d11) + (this.f8178e * d10) + (d7 * d7 * d7);
    }

    /* renamed from: f */
    public final double m4625f(double d7) {
        double d8 = 1.0d - d7;
        double d9 = 3.0d * d8;
        double d10 = d8 * d9 * d7;
        double d11 = d9 * d7 * d7;
        return (this.f8181h * d11) + (this.f8179f * d10) + (d7 * d7 * d7);
    }
}

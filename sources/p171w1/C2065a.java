package p171w1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.a */
/* loaded from: classes.dex */
public final class C2065a {

    /* renamed from: s */
    public static final double[] f8155s = new double[91];

    /* renamed from: a */
    public double[] f8156a;

    /* renamed from: b */
    public double f8157b;

    /* renamed from: c */
    public double f8158c;

    /* renamed from: d */
    public double f8159d;

    /* renamed from: e */
    public double f8160e;

    /* renamed from: f */
    public double f8161f;

    /* renamed from: g */
    public double f8162g;

    /* renamed from: h */
    public double f8163h;

    /* renamed from: i */
    public double f8164i;

    /* renamed from: j */
    public double f8165j;

    /* renamed from: k */
    public double f8166k;

    /* renamed from: l */
    public double f8167l;

    /* renamed from: m */
    public double f8168m;

    /* renamed from: n */
    public double f8169n;

    /* renamed from: o */
    public double f8170o;

    /* renamed from: p */
    public double f8171p;

    /* renamed from: q */
    public boolean f8172q;

    /* renamed from: r */
    public boolean f8173r;

    /* renamed from: a */
    public final double m4615a() {
        double d7 = this.f8165j * this.f8171p;
        double dHypot = this.f8169n / Math.hypot(d7, (-this.f8166k) * this.f8170o);
        return this.f8172q ? (-d7) * dHypot : d7 * dHypot;
    }

    /* renamed from: b */
    public final double m4616b() {
        double d7 = this.f8165j * this.f8171p;
        double d8 = (-this.f8166k) * this.f8170o;
        double dHypot = this.f8169n / Math.hypot(d7, d8);
        return this.f8172q ? (-d8) * dHypot : d8 * dHypot;
    }

    /* renamed from: c */
    public final double m4617c(double d7) {
        double d8 = (d7 - this.f8158c) * this.f8164i;
        double d9 = this.f8160e;
        return ((this.f8161f - d9) * d8) + d9;
    }

    /* renamed from: d */
    public final double m4618d(double d7) {
        double d8 = (d7 - this.f8158c) * this.f8164i;
        double d9 = this.f8162g;
        return ((this.f8163h - d9) * d8) + d9;
    }

    /* renamed from: e */
    public final double m4619e() {
        return (this.f8165j * this.f8170o) + this.f8167l;
    }

    /* renamed from: f */
    public final double m4620f() {
        return (this.f8166k * this.f8171p) + this.f8168m;
    }

    /* renamed from: g */
    public final void m4621g(double d7) {
        double d8 = (this.f8172q ? this.f8159d - d7 : d7 - this.f8158c) * this.f8164i;
        double d9 = 0.0d;
        if (d8 > 0.0d) {
            d9 = 1.0d;
            if (d8 < 1.0d) {
                double[] dArr = this.f8156a;
                double length = d8 * (dArr.length - 1);
                int i7 = (int) length;
                double d10 = dArr[i7];
                d9 = ((dArr[i7 + 1] - d10) * (length - i7)) + d10;
            }
        }
        double d11 = d9 * 1.5707963267948966d;
        this.f8170o = Math.sin(d11);
        this.f8171p = Math.cos(d11);
    }
}

package p036e3;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e3.f */
/* loaded from: classes.dex */
public final class C0746f {

    /* renamed from: a */
    public double f4778a;

    /* renamed from: b */
    public double f4779b;

    /* renamed from: c */
    public boolean f4780c;

    /* renamed from: d */
    public double f4781d;

    /* renamed from: e */
    public double f4782e;

    /* renamed from: f */
    public double f4783f;

    /* renamed from: g */
    public double f4784g;

    /* renamed from: h */
    public double f4785h;

    /* renamed from: i */
    public double f4786i;

    /* renamed from: j */
    public final C0744d f4787j;

    public C0746f() {
        this.f4778a = Math.sqrt(1500.0d);
        this.f4779b = 0.5d;
        this.f4780c = false;
        this.f4786i = Double.MAX_VALUE;
        this.f4787j = new C0744d();
    }

    /* renamed from: a */
    public final C0744d m2315a(double d7, double d8, long j7) {
        double dSin;
        double dCos;
        if (!this.f4780c) {
            if (this.f4786i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d9 = this.f4779b;
            if (d9 > 1.0d) {
                double d10 = this.f4778a;
                this.f4783f = (Math.sqrt((d9 * d9) - 1.0d) * d10) + ((-d9) * d10);
                double d11 = this.f4779b;
                double d12 = this.f4778a;
                this.f4784g = ((-d11) * d12) - (Math.sqrt((d11 * d11) - 1.0d) * d12);
            } else if (d9 >= 0.0d && d9 < 1.0d) {
                this.f4785h = Math.sqrt(1.0d - (d9 * d9)) * this.f4778a;
            }
            this.f4780c = true;
        }
        double d13 = j7 / 1000.0d;
        double d14 = d7 - this.f4786i;
        double d15 = this.f4779b;
        if (d15 > 1.0d) {
            double d16 = this.f4784g;
            double d17 = ((d16 * d14) - d8) / (d16 - this.f4783f);
            double d18 = d14 - d17;
            dSin = (Math.pow(2.718281828459045d, this.f4783f * d13) * d17) + (Math.pow(2.718281828459045d, d16 * d13) * d18);
            double d19 = this.f4784g;
            double dPow = Math.pow(2.718281828459045d, d19 * d13) * d18 * d19;
            double d20 = this.f4783f;
            dCos = (Math.pow(2.718281828459045d, d20 * d13) * d17 * d20) + dPow;
        } else if (d15 == 1.0d) {
            double d21 = this.f4778a;
            double d22 = (d21 * d14) + d8;
            double d23 = (d22 * d13) + d14;
            double dPow2 = Math.pow(2.718281828459045d, (-d21) * d13) * d23;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f4778a) * d13) * d23;
            double d24 = -this.f4778a;
            dCos = (Math.pow(2.718281828459045d, d24 * d13) * d22) + (dPow3 * d24);
            dSin = dPow2;
        } else {
            double d25 = 1.0d / this.f4785h;
            double d26 = this.f4778a;
            double d27 = ((d15 * d26 * d14) + d8) * d25;
            dSin = ((Math.sin(this.f4785h * d13) * d27) + (Math.cos(this.f4785h * d13) * d14)) * Math.pow(2.718281828459045d, (-d15) * d26 * d13);
            double d28 = this.f4778a;
            double d29 = this.f4779b;
            double d30 = (-d28) * dSin * d29;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d13);
            double d31 = this.f4785h;
            double dSin2 = Math.sin(d31 * d13) * (-d31) * d14;
            double d32 = this.f4785h;
            dCos = (((Math.cos(d32 * d13) * d27 * d32) + dSin2) * dPow4) + d30;
        }
        float f7 = (float) (dSin + this.f4786i);
        C0744d c0744d = this.f4787j;
        c0744d.f4757a = f7;
        c0744d.f4758b = (float) dCos;
        return c0744d;
    }

    public C0746f(float f7) {
        this.f4778a = Math.sqrt(1500.0d);
        this.f4779b = 0.5d;
        this.f4780c = false;
        this.f4787j = new C0744d();
        this.f4786i = f7;
    }
}

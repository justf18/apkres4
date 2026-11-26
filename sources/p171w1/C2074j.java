package p171w1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.j */
/* loaded from: classes.dex */
public final class C2074j implements InterfaceC2076l {

    /* renamed from: a */
    public double f8204a;

    /* renamed from: b */
    public double f8205b;

    /* renamed from: c */
    public double f8206c;

    /* renamed from: d */
    public float f8207d;

    /* renamed from: e */
    public float f8208e;

    /* renamed from: f */
    public float f8209f;

    /* renamed from: g */
    public float f8210g;

    /* renamed from: h */
    public float f8211h;

    /* renamed from: i */
    public int f8212i;

    @Override // p171w1.InterfaceC2076l
    /* renamed from: a */
    public final boolean mo4630a() {
        double d7 = this.f8208e - this.f8206c;
        double d8 = this.f8205b;
        double d9 = this.f8209f;
        return Math.sqrt((((d8 * d7) * d7) + ((d9 * d9) * ((double) this.f8210g))) / d8) <= ((double) this.f8211h);
    }

    @Override // p171w1.InterfaceC2076l
    /* renamed from: b */
    public final float mo4631b() {
        return 0.0f;
    }

    @Override // p171w1.InterfaceC2076l
    public final float getInterpolation(float f7) {
        double d7 = f7 - this.f8207d;
        double d8 = this.f8205b;
        double d9 = this.f8204a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d8 / this.f8210g) * d7) * 4.0d)) + 1.0d);
        double d10 = d7 / iSqrt;
        int i7 = 0;
        while (i7 < iSqrt) {
            double d11 = this.f8208e;
            double d12 = this.f8206c;
            double d13 = d10;
            double d14 = this.f8209f;
            double d15 = this.f8210g;
            double d16 = ((((((-d8) * (d11 - d12)) - (d9 * d14)) / d15) * d13) / 2.0d) + d14;
            double d17 = ((((-((((d13 * d16) / 2.0d) + d11) - d12)) * d8) - (d16 * d9)) / d15) * d13;
            double d18 = (d17 / 2.0d) + d14;
            float f8 = (float) (d14 + d17);
            this.f8209f = f8;
            float f9 = (float) ((d18 * d13) + d11);
            this.f8208e = f9;
            int i8 = this.f8212i;
            if (i8 > 0) {
                if (f9 < 0.0f && (i8 & 1) == 1) {
                    this.f8208e = -f9;
                    this.f8209f = -f8;
                }
                float f10 = this.f8208e;
                if (f10 > 1.0f && (i8 & 2) == 2) {
                    this.f8208e = 2.0f - f10;
                    this.f8209f = -this.f8209f;
                }
            }
            i7++;
            d10 = d13;
        }
        this.f8207d = f7;
        return this.f8208e;
    }
}

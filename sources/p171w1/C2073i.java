package p171w1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.i */
/* loaded from: classes.dex */
public final class C2073i extends C2069e {

    /* renamed from: e */
    public double f8202e;

    /* renamed from: f */
    public double f8203f;

    @Override // p171w1.C2069e
    /* renamed from: a */
    public final double mo4622a(double d7) {
        double d8 = this.f8202e;
        double d9 = this.f8203f;
        if (d7 < d9) {
            return (d9 * d7) / (((d9 - d7) * d8) + d7);
        }
        return ((d7 - 1.0d) * (1.0d - d9)) / ((1.0d - d7) - ((d9 - d7) * d8));
    }

    @Override // p171w1.C2069e
    /* renamed from: b */
    public final double mo4623b(double d7) {
        double d8 = this.f8202e;
        double d9 = this.f8203f;
        if (d7 < d9) {
            double d10 = d8 * d9 * d9;
            double d11 = ((d9 - d7) * d8) + d7;
            return d10 / (d11 * d11);
        }
        double d12 = d9 - 1.0d;
        double d13 = (((d9 - d7) * (-d8)) - d7) + 1.0d;
        return ((d12 * d8) * d12) / (d13 * d13);
    }
}

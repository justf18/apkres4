package p040f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.j0 */
/* loaded from: classes.dex */
public final class C0778j0 {

    /* renamed from: d */
    public static C0778j0 f4914d;

    /* renamed from: a */
    public long f4915a;

    /* renamed from: b */
    public long f4916b;

    /* renamed from: c */
    public int f4917c;

    /* renamed from: a */
    public final void m2353a(double d7, double d8, long j7) {
        double d9 = (0.01720197f * ((j7 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(d9) * 0.03341960161924362d) + d9 + 1.796593063d + 3.141592653589793d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d9) * 0.0053d) + Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d8) / 360.0d);
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d10 = 0.01745329238474369d * d7;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d10))) / (Math.cos(dAsin) * Math.cos(d10));
        if (dSin3 >= 1.0d) {
            this.f4917c = 1;
            this.f4915a = -1L;
            this.f4916b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.f4917c = 0;
                this.f4915a = -1L;
                this.f4916b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f4915a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.f4916b = jRound;
            if (jRound >= j7 || this.f4915a <= j7) {
                this.f4917c = 1;
            } else {
                this.f4917c = 0;
            }
        }
    }
}

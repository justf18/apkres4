package p083k2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k2.o */
/* loaded from: classes.dex */
public final class C1194o {

    /* renamed from: k */
    public static final C1194o f6130k;

    /* renamed from: a */
    public final float f6131a;

    /* renamed from: b */
    public final float f6132b;

    /* renamed from: c */
    public final float f6133c;

    /* renamed from: d */
    public final float f6134d;

    /* renamed from: e */
    public final float f6135e;

    /* renamed from: f */
    public final float f6136f;

    /* renamed from: g */
    public final float[] f6137g;

    /* renamed from: h */
    public final float f6138h;

    /* renamed from: i */
    public final float f6139i;

    /* renamed from: j */
    public final float f6140j;

    static {
        float[] fArr = AbstractC1181b.f6105c;
        float fM3076l = (float) ((AbstractC1181b.m3076l() * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = AbstractC1181b.f6103a;
        float f7 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f8 = fArr3[0] * f7;
        float f9 = fArr[1];
        float f10 = (fArr3[1] * f9) + f8;
        float f11 = fArr[2];
        float f12 = (fArr3[2] * f11) + f10;
        float[] fArr4 = fArr2[1];
        float f13 = (fArr4[2] * f11) + (fArr4[1] * f9) + (fArr4[0] * f7);
        float[] fArr5 = fArr2[2];
        float f14 = (f11 * fArr5[2]) + (f9 * fArr5[1]) + (f7 * fArr5[0]);
        float f15 = ((double) 1.0f) >= 0.9d ? 0.69f : 0.655f;
        float fExp = (1.0f - (((float) Math.exp(((-fM3076l) - 42.0f) / 92.0f)) * 0.2777778f)) * 1.0f;
        double d7 = fExp;
        if (d7 > 1.0d) {
            fExp = 1.0f;
        } else if (d7 < 0.0d) {
            fExp = 0.0f;
        }
        float f16 = 1.0f / ((5.0f * fM3076l) + 1.0f);
        float f17 = f16 * f16 * f16 * f16;
        float f18 = 1.0f - f17;
        float fCbrt = (0.1f * f18 * f18 * ((float) Math.cbrt(fM3076l * 5.0d))) + (f17 * fM3076l);
        float fM3076l2 = AbstractC1181b.m3076l() / fArr[1];
        double d8 = fM3076l2;
        float fSqrt = ((float) Math.sqrt(d8)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d8, 0.2d));
        float[] fArr6 = {(float) Math.pow(((r2[0] * fCbrt) * f12) / 100.0d, 0.42d), (float) Math.pow(((r2[1] * fCbrt) * f13) / 100.0d, 0.42d), (float) Math.pow(((r2[2] * fCbrt) * f14) / 100.0d, 0.42d)};
        float f19 = fArr6[0];
        float f20 = (f19 * 400.0f) / (f19 + 27.13f);
        float f21 = fArr6[1];
        float f22 = (f21 * 400.0f) / (f21 + 27.13f);
        float f23 = fArr6[2];
        float[] fArr7 = {f20, f22, (400.0f * f23) / (f23 + 27.13f)};
        f6130k = new C1194o(fM3076l2, ((fArr7[2] * 0.05f) + (fArr7[0] * 2.0f) + fArr7[1]) * fPow, fPow, fPow, f15, 1.0f, new float[]{(((100.0f / f12) * fExp) + 1.0f) - fExp, (((100.0f / f13) * fExp) + 1.0f) - fExp, (((100.0f / f14) * fExp) + 1.0f) - fExp}, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    public C1194o(float f7, float f8, float f9, float f10, float f11, float f12, float[] fArr, float f13, float f14, float f15) {
        this.f6136f = f7;
        this.f6131a = f8;
        this.f6132b = f9;
        this.f6133c = f10;
        this.f6134d = f11;
        this.f6135e = f12;
        this.f6137g = fArr;
        this.f6138h = f13;
        this.f6139i = f14;
        this.f6140j = f15;
    }
}

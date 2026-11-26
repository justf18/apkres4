package p127q0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.i */
/* loaded from: classes.dex */
public abstract class AbstractC1683i {

    /* renamed from: a */
    public static final C1691q f7265a = new C1691q(0.31006f, 0.31616f);

    /* renamed from: b */
    public static final C1691q f7266b = new C1691q(0.34567f, 0.3585f);

    /* renamed from: c */
    public static final C1691q f7267c = new C1691q(0.32168f, 0.33767f);

    /* renamed from: d */
    public static final C1691q f7268d = new C1691q(0.31271f, 0.32902f);

    /* renamed from: e */
    public static final float[] f7269e = {0.964212f, 1.0f, 0.825188f};

    /* renamed from: a */
    public static AbstractC1677c m3953a(AbstractC1677c abstractC1677c) {
        if (AbstractC1676b.m3945a(abstractC1677c.f7246b, AbstractC1676b.f7240a)) {
            C1689o c1689o = (C1689o) abstractC1677c;
            C1691q c1691q = c1689o.f7282d;
            C1691q c1691q2 = f7266b;
            if (!m3956d(c1691q, c1691q2)) {
                return new C1689o(c1689o.f7245a, c1689o.f7286h, c1691q2, m3959g(m3955c(C1675a.f7238b.f7239a, c1691q.m3965a(), c1691q2.m3965a()), c1689o.f7287i), c1689o.f7289k, c1689o.f7291m, c1689o.f7283e, c1689o.f7284f, c1689o.f7285g, -1);
            }
        }
        return abstractC1677c;
    }

    /* renamed from: b */
    public static float m3954b(float[] fArr) {
        float f7 = fArr[0];
        float f8 = fArr[1];
        float f9 = fArr[2];
        float f10 = fArr[3];
        float f11 = fArr[4];
        float f12 = fArr[5];
        float f13 = (((((f9 * f12) + ((f8 * f11) + (f7 * f10))) - (f10 * f11)) - (f8 * f9)) - (f7 * f12)) * 0.5f;
        return f13 < 0.0f ? -f13 : f13;
    }

    /* renamed from: c */
    public static final float[] m3955c(float[] fArr, float[] fArr2, float[] fArr3) {
        m3960h(fArr, fArr2);
        m3960h(fArr, fArr3);
        float[] fArr4 = {fArr3[0] / fArr2[0], fArr3[1] / fArr2[1], fArr3[2] / fArr2[2]};
        float[] fArrM3958f = m3958f(fArr);
        float f7 = fArr4[0];
        float f8 = fArr[0] * f7;
        float f9 = fArr4[1];
        float f10 = fArr[1] * f9;
        float f11 = fArr4[2];
        return m3959g(fArrM3958f, new float[]{f8, f10, fArr[2] * f11, fArr[3] * f7, fArr[4] * f9, fArr[5] * f11, f7 * fArr[6], f9 * fArr[7], f11 * fArr[8]});
    }

    /* renamed from: d */
    public static final boolean m3956d(C1691q c1691q, C1691q c1691q2) {
        if (c1691q == c1691q2) {
            return true;
        }
        return Math.abs(c1691q.f7299a - c1691q2.f7299a) < 0.001f && Math.abs(c1691q.f7300b - c1691q2.f7300b) < 0.001f;
    }

    /* renamed from: e */
    public static float m3957e(float f7, float f8, float f9, float f10) {
        return (f7 * f10) - (f8 * f9);
    }

    /* renamed from: f */
    public static final float[] m3958f(float[] fArr) {
        float f7 = fArr[0];
        float f8 = fArr[3];
        float f9 = fArr[6];
        float f10 = fArr[1];
        float f11 = fArr[4];
        float f12 = fArr[7];
        float f13 = fArr[2];
        float f14 = fArr[5];
        float f15 = fArr[8];
        float f16 = (f11 * f15) - (f12 * f14);
        float f17 = (f12 * f13) - (f10 * f15);
        float f18 = (f10 * f14) - (f11 * f13);
        float f19 = (f9 * f18) + (f8 * f17) + (f7 * f16);
        float[] fArr2 = new float[fArr.length];
        fArr2[0] = f16 / f19;
        fArr2[1] = f17 / f19;
        fArr2[2] = f18 / f19;
        fArr2[3] = ((f9 * f14) - (f8 * f15)) / f19;
        fArr2[4] = ((f15 * f7) - (f9 * f13)) / f19;
        fArr2[5] = ((f13 * f8) - (f14 * f7)) / f19;
        fArr2[6] = ((f8 * f12) - (f9 * f11)) / f19;
        fArr2[7] = ((f9 * f10) - (f12 * f7)) / f19;
        fArr2[8] = ((f7 * f11) - (f8 * f10)) / f19;
        return fArr2;
    }

    /* renamed from: g */
    public static final float[] m3959g(float[] fArr, float[] fArr2) {
        float f7 = fArr[0];
        float f8 = fArr2[0];
        float f9 = fArr[3];
        float f10 = fArr2[1];
        float f11 = fArr[6];
        float f12 = fArr2[2];
        float f13 = (f11 * f12) + (f9 * f10) + (f7 * f8);
        float f14 = fArr[1];
        float f15 = fArr[4];
        float f16 = fArr[7];
        float f17 = (f16 * f12) + (f15 * f10) + (f14 * f8);
        float f18 = fArr[2];
        float f19 = fArr[5];
        float f20 = fArr[8];
        float f21 = (f12 * f20) + (f10 * f19) + (f8 * f18);
        float f22 = fArr2[3];
        float f23 = fArr2[4];
        float f24 = fArr2[5];
        float f25 = (f11 * f24) + (f9 * f23) + (f7 * f22);
        float f26 = (f16 * f24) + (f15 * f23) + (f14 * f22);
        float f27 = (f24 * f20) + (f23 * f19) + (f22 * f18);
        float f28 = fArr2[6];
        float f29 = fArr2[7];
        float f30 = (f9 * f29) + (f7 * f28);
        float f31 = fArr2[8];
        return new float[]{f13, f17, f21, f25, f26, f27, (f11 * f31) + f30, (f16 * f31) + (f15 * f29) + (f14 * f28), (f20 * f31) + (f19 * f29) + (f18 * f28)};
    }

    /* renamed from: h */
    public static final void m3960h(float[] fArr, float[] fArr2) {
        float f7 = fArr2[0];
        float f8 = fArr2[1];
        float f9 = fArr2[2];
        fArr2[0] = (fArr[6] * f9) + (fArr[3] * f8) + (fArr[0] * f7);
        fArr2[1] = (fArr[7] * f9) + (fArr[4] * f8) + (fArr[1] * f7);
        fArr2[2] = (fArr[8] * f9) + (fArr[5] * f8) + (fArr[2] * f7);
    }

    /* renamed from: i */
    public static final float m3961i(float f7, float f8, float f9, float[] fArr) {
        return (fArr[6] * f9) + (fArr[3] * f8) + (fArr[0] * f7);
    }

    /* renamed from: j */
    public static final float m3962j(float f7, float f8, float f9, float[] fArr) {
        return (fArr[7] * f9) + (fArr[4] * f8) + (fArr[1] * f7);
    }

    /* renamed from: k */
    public static final float m3963k(float f7, float f8, float f9, float[] fArr) {
        return (fArr[8] * f9) + (fArr[5] * f8) + (fArr[2] * f7);
    }
}

package p127q0;

import p000a.AbstractC0000a;
import p120p0.AbstractC1579l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.k */
/* loaded from: classes.dex */
public final class C1685k extends AbstractC1677c {

    /* renamed from: d */
    public static final float[] f7271d;

    /* renamed from: e */
    public static final float[] f7272e;

    /* renamed from: f */
    public static final float[] f7273f;

    /* renamed from: g */
    public static final float[] f7274g;

    static {
        float[] fArrM3959g = AbstractC1683i.m3959g(new float[]{0.818933f, 0.032984544f, 0.0482003f, 0.36186674f, 0.9293119f, 0.26436627f, -0.12885971f, 0.03614564f, 0.6338517f}, AbstractC1683i.m3955c(C1675a.f7238b.f7239a, new float[]{0.964212f, 1.0f, 0.8251883f}, new float[]{0.95042855f, 1.0f, 1.0889004f}));
        f7271d = fArrM3959g;
        float[] fArr = {0.21045426f, 1.9779985f, 0.025904037f, 0.7936178f, -2.4285922f, 0.78277177f, -0.004072047f, 0.4505937f, -0.80867577f};
        f7272e = fArr;
        f7273f = AbstractC1683i.m3958f(fArrM3959g);
        f7274g = AbstractC1683i.m3958f(fArr);
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: a */
    public final float mo3946a(int i7) {
        return i7 == 0 ? 1.0f : 0.5f;
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: b */
    public final float mo3947b(int i7) {
        return i7 == 0 ? 0.0f : -0.5f;
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: d */
    public final long mo3949d(float f7, float f8, float f9) {
        float fM31q = AbstractC0000a.m31q(f7, 0.0f, 1.0f);
        float fM31q2 = AbstractC0000a.m31q(f8, -0.5f, 0.5f);
        float fM31q3 = AbstractC0000a.m31q(f9, -0.5f, 0.5f);
        float[] fArr = f7274g;
        float fM3961i = AbstractC1683i.m3961i(fM31q, fM31q2, fM31q3, fArr);
        float fM3962j = AbstractC1683i.m3962j(fM31q, fM31q2, fM31q3, fArr);
        float fM3963k = AbstractC1683i.m3963k(fM31q, fM31q2, fM31q3, fArr);
        float f10 = fM3961i * fM3961i * fM3961i;
        float f11 = fM3962j * fM3962j * fM3962j;
        float f12 = fM3963k * fM3963k * fM3963k;
        float[] fArr2 = f7273f;
        float fM3961i2 = AbstractC1683i.m3961i(f10, f11, f12, fArr2);
        float fM3962j2 = AbstractC1683i.m3962j(f10, f11, f12, fArr2);
        return (Float.floatToRawIntBits(fM3961i2) << 32) | (Float.floatToRawIntBits(fM3962j2) & 4294967295L);
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: e */
    public final float mo3950e(float f7, float f8, float f9) {
        float fM31q = AbstractC0000a.m31q(f7, 0.0f, 1.0f);
        float fM31q2 = AbstractC0000a.m31q(f8, -0.5f, 0.5f);
        float fM31q3 = AbstractC0000a.m31q(f9, -0.5f, 0.5f);
        float[] fArr = f7274g;
        float fM3961i = AbstractC1683i.m3961i(fM31q, fM31q2, fM31q3, fArr);
        float fM3962j = AbstractC1683i.m3962j(fM31q, fM31q2, fM31q3, fArr);
        float fM3963k = AbstractC1683i.m3963k(fM31q, fM31q2, fM31q3, fArr);
        return AbstractC1683i.m3963k(fM3961i * fM3961i * fM3961i, fM3962j * fM3962j * fM3962j, fM3963k * fM3963k * fM3963k, f7273f);
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: f */
    public final long mo3951f(float f7, float f8, float f9, float f10, AbstractC1677c abstractC1677c) {
        float[] fArr = f7271d;
        float fM3961i = AbstractC1683i.m3961i(f7, f8, f9, fArr);
        float fM3962j = AbstractC1683i.m3962j(f7, f8, f9, fArr);
        float fM3963k = AbstractC1683i.m3963k(f7, f8, f9, fArr);
        double d7 = 0.33333334f;
        float fSignum = Math.signum(fM3961i) * ((float) Math.pow(Math.abs(fM3961i), d7));
        float fSignum2 = Math.signum(fM3962j) * ((float) Math.pow(Math.abs(fM3962j), d7));
        float fSignum3 = Math.signum(fM3963k) * ((float) Math.pow(Math.abs(fM3963k), d7));
        float[] fArr2 = f7272e;
        return AbstractC1579l.m3737a(AbstractC1683i.m3961i(fSignum, fSignum2, fSignum3, fArr2), AbstractC1683i.m3962j(fSignum, fSignum2, fSignum3, fArr2), AbstractC1683i.m3963k(fSignum, fSignum2, fSignum3, fArr2), f10, abstractC1677c);
    }
}

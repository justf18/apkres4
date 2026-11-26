package p127q0;

import p000a.AbstractC0000a;
import p120p0.AbstractC1579l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.j */
/* loaded from: classes.dex */
public final class C1684j extends AbstractC1677c {

    /* renamed from: d */
    public final /* synthetic */ int f7270d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1684j(int i7, int i8, long j7, String str) {
        super(i7, str, j7);
        this.f7270d = i8;
    }

    /* renamed from: g */
    public static float m3964g(float f7) {
        return AbstractC0000a.m31q(f7, -2.0f, 2.0f);
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: a */
    public final float mo3946a(int i7) {
        switch (this.f7270d) {
            case 0:
                return i7 == 0 ? 100.0f : 128.0f;
            default:
                return 2.0f;
        }
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: b */
    public final float mo3947b(int i7) {
        switch (this.f7270d) {
            case 0:
                return i7 == 0 ? 0.0f : -128.0f;
            default:
                return -2.0f;
        }
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: d */
    public final long mo3949d(float f7, float f8, float f9) {
        long jFloatToRawIntBits;
        int iFloatToRawIntBits;
        switch (this.f7270d) {
            case 0:
                float fM31q = (AbstractC0000a.m31q(f7, 0.0f, 100.0f) + 16.0f) / 116.0f;
                float fM31q2 = (AbstractC0000a.m31q(f8, -128.0f, 128.0f) * 0.002f) + fM31q;
                float f10 = fM31q2 > 0.20689656f ? fM31q2 * fM31q2 * fM31q2 : (fM31q2 - 0.13793103f) * 0.12841855f;
                float f11 = fM31q > 0.20689656f ? fM31q * fM31q * fM31q : (fM31q - 0.13793103f) * 0.12841855f;
                float[] fArr = AbstractC1683i.f7269e;
                float f12 = f10 * fArr[0];
                float f13 = f11 * fArr[1];
                jFloatToRawIntBits = Float.floatToRawIntBits(f12);
                iFloatToRawIntBits = Float.floatToRawIntBits(f13);
                break;
            default:
                float fM3964g = m3964g(f7);
                float fM3964g2 = m3964g(f8);
                jFloatToRawIntBits = Float.floatToRawIntBits(fM3964g);
                iFloatToRawIntBits = Float.floatToRawIntBits(fM3964g2);
                break;
        }
        return (iFloatToRawIntBits & 4294967295L) | (jFloatToRawIntBits << 32);
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: e */
    public final float mo3950e(float f7, float f8, float f9) {
        switch (this.f7270d) {
            case 0:
                float fM31q = ((AbstractC0000a.m31q(f7, 0.0f, 100.0f) + 16.0f) / 116.0f) - (AbstractC0000a.m31q(f9, -128.0f, 128.0f) * 0.005f);
                return (fM31q > 0.20689656f ? fM31q * fM31q * fM31q : 0.12841855f * (fM31q - 0.13793103f)) * AbstractC1683i.f7269e[2];
            default:
                return m3964g(f9);
        }
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: f */
    public final long mo3951f(float f7, float f8, float f9, float f10, AbstractC1677c abstractC1677c) {
        switch (this.f7270d) {
            case 0:
                float[] fArr = AbstractC1683i.f7269e;
                float f11 = f7 / fArr[0];
                float f12 = f8 / fArr[1];
                float f13 = f9 / fArr[2];
                float fPow = f11 > 0.008856452f ? (float) Math.pow(f11, 0.33333334f) : (f11 * 7.787037f) + 0.13793103f;
                float fPow2 = f12 > 0.008856452f ? (float) Math.pow(f12, 0.33333334f) : (f12 * 7.787037f) + 0.13793103f;
                return AbstractC1579l.m3737a(AbstractC0000a.m31q((116.0f * fPow2) - 16.0f, 0.0f, 100.0f), AbstractC0000a.m31q((fPow - fPow2) * 500.0f, -128.0f, 128.0f), AbstractC0000a.m31q((fPow2 - (f13 > 0.008856452f ? (float) Math.pow(f13, 0.33333334f) : (f13 * 7.787037f) + 0.13793103f)) * 200.0f, -128.0f, 128.0f), f10, abstractC1677c);
            default:
                return AbstractC1579l.m3737a(m3964g(f7), m3964g(f8), m3964g(f9), f10, abstractC1677c);
        }
    }
}

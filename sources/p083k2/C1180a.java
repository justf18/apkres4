package p083k2;

import android.graphics.Color;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k2.a */
/* loaded from: classes.dex */
public final class C1180a {

    /* renamed from: a */
    public float f6097a;

    /* renamed from: b */
    public float f6098b;

    /* renamed from: c */
    public float f6099c;

    /* renamed from: d */
    public float f6100d;

    /* renamed from: e */
    public float f6101e;

    /* renamed from: f */
    public float f6102f;

    public C1180a(float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f6097a = f7;
        this.f6098b = f8;
        this.f6099c = f9;
        this.f6100d = f10;
        this.f6101e = f11;
        this.f6102f = f12;
    }

    /* renamed from: b */
    public static C1180a m3064b(int i7) {
        C1194o c1194o = C1194o.f6130k;
        float fM3071e = AbstractC1181b.m3071e(Color.red(i7));
        float fM3071e2 = AbstractC1181b.m3071e(Color.green(i7));
        float fM3071e3 = AbstractC1181b.m3071e(Color.blue(i7));
        float[][] fArr = AbstractC1181b.f6106d;
        float[] fArr2 = fArr[0];
        float f7 = (fArr2[2] * fM3071e3) + (fArr2[1] * fM3071e2) + (fArr2[0] * fM3071e);
        float[] fArr3 = fArr[1];
        float f8 = (fArr3[2] * fM3071e3) + (fArr3[1] * fM3071e2) + (fArr3[0] * fM3071e);
        float[] fArr4 = fArr[2];
        float f9 = (fM3071e3 * fArr4[2]) + (fM3071e2 * fArr4[1]) + (fM3071e * fArr4[0]);
        float[][] fArr5 = AbstractC1181b.f6103a;
        float[] fArr6 = fArr5[0];
        float f10 = (fArr6[2] * f9) + (fArr6[1] * f8) + (fArr6[0] * f7);
        float[] fArr7 = fArr5[1];
        float f11 = (fArr7[2] * f9) + (fArr7[1] * f8) + (fArr7[0] * f7);
        float[] fArr8 = fArr5[2];
        float f12 = (f9 * fArr8[2]) + (f8 * fArr8[1]) + (f7 * fArr8[0]);
        float[] fArr9 = c1194o.f6137g;
        float f13 = c1194o.f6139i;
        float f14 = c1194o.f6134d;
        float f15 = c1194o.f6131a;
        float f16 = fArr9[0] * f10;
        float f17 = fArr9[1] * f11;
        float f18 = fArr9[2] * f12;
        float f19 = c1194o.f6138h;
        float fPow = (float) Math.pow((Math.abs(f16) * f19) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((Math.abs(f17) * f19) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((Math.abs(f18) * f19) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f16) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f17) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f18) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d7 = fSignum3;
        float f20 = ((float) (((fSignum2 * (-12.0d)) + (fSignum * 11.0d)) + d7)) / 11.0f;
        float f21 = ((float) ((fSignum + fSignum2) - (d7 * 2.0d))) / 9.0f;
        float f22 = fSignum2 * 20.0f;
        float f23 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f22)) / 20.0f;
        float f24 = (((fSignum * 40.0f) + f22) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f21, f20)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f25 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f24 * c1194o.f6132b) / f15, c1194o.f6140j * f14)) * 100.0f;
        Math.sqrt(fPow4 / 100.0f);
        float f26 = f15 + 4.0f;
        float fPow5 = ((float) Math.pow(1.64d - Math.pow(0.29d, c1194o.f6136f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * c1194o.f6135e) * c1194o.f6133c) * ((float) Math.sqrt((f21 * f21) + (f20 * f20)))) / (f23 + 0.305f), 0.9d)) * ((float) Math.sqrt(fPow4 / 100.0d));
        Math.sqrt((r0 * f14) / f26);
        float f27 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((f13 * fPow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d8 = f25;
        return new C1180a(fAtan2, fPow5, fPow4, f27, fLog * ((float) Math.cos(d8)), fLog * ((float) Math.sin(d8)));
    }

    /* renamed from: c */
    public static C1180a m3065c(float f7, float f8, float f9) {
        C1194o c1194o = C1194o.f6130k;
        float f10 = c1194o.f6134d;
        Math.sqrt(f7 / 100.0d);
        float f11 = c1194o.f6131a + 4.0f;
        float f12 = c1194o.f6139i * f8;
        Math.sqrt(((f8 / ((float) Math.sqrt(r1))) * c1194o.f6134d) / f11);
        float f13 = (1.7f * f7) / ((0.007f * f7) + 1.0f);
        float fLog = ((float) Math.log((f12 * 0.0228d) + 1.0d)) * 43.85965f;
        double d7 = (3.1415927f * f9) / 180.0f;
        return new C1180a(f9, f8, f7, f13, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    /* renamed from: a */
    public void m3066a(float f7, float f8, int i7, int i8, float[] fArr) {
        float f9 = fArr[0];
        float f10 = fArr[1];
        float f11 = (f8 - 0.5f) * 2.0f;
        float f12 = f9 + this.f6099c;
        float f13 = f10 + this.f6100d;
        float f14 = (this.f6097a * (f7 - 0.5f) * 2.0f) + f12;
        float f15 = (this.f6098b * f11) + f13;
        float radians = (float) Math.toRadians(this.f6102f);
        float radians2 = (float) Math.toRadians(this.f6101e);
        double d7 = radians;
        double d8 = i8 * f11;
        float fSin = (((float) ((Math.sin(d7) * ((-i7) * r7)) - (Math.cos(d7) * d8))) * radians2) + f14;
        float fCos = (radians2 * ((float) ((Math.cos(d7) * (i7 * r7)) - (Math.sin(d7) * d8)))) + f15;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int m3067d(p083k2.C1194o r20) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p083k2.C1180a.m3067d(k2.o):int");
    }
}

package p012b2;

import java.util.LinkedHashMap;
import p027d2.C0697a;
import p027d2.C0705i;
import p027d2.C0707k;
import p171w1.C2069e;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.x */
/* loaded from: classes.dex */
public final class C0499x implements Comparable {

    /* renamed from: t */
    public static final String[] f2780t = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: c */
    public C2069e f2781c;

    /* renamed from: e */
    public float f2783e;

    /* renamed from: f */
    public float f2784f;

    /* renamed from: g */
    public float f2785g;

    /* renamed from: h */
    public float f2786h;

    /* renamed from: i */
    public float f2787i;

    /* renamed from: j */
    public float f2788j;

    /* renamed from: d */
    public int f2782d = 0;

    /* renamed from: k */
    public float f2789k = Float.NaN;

    /* renamed from: l */
    public int f2790l = -1;

    /* renamed from: m */
    public int f2791m = -1;

    /* renamed from: n */
    public float f2792n = Float.NaN;

    /* renamed from: o */
    public C0489n f2793o = null;

    /* renamed from: p */
    public LinkedHashMap f2794p = new LinkedHashMap();

    /* renamed from: q */
    public int f2795q = 0;

    /* renamed from: r */
    public double[] f2796r = new double[18];

    /* renamed from: s */
    public double[] f2797s = new double[18];

    /* renamed from: b */
    public static boolean m1685b(float f7, float f8) {
        return (Float.isNaN(f7) || Float.isNaN(f8)) ? Float.isNaN(f7) != Float.isNaN(f8) : Math.abs(f7 - f8) > 1.0E-6f;
    }

    /* renamed from: e */
    public static void m1686e(float f7, float f8, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f9 = 0.0f;
        float f10 = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f13 = (float) dArr[i7];
            double d7 = dArr2[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f9 = f13;
            } else if (i8 == 2) {
                f11 = f13;
            } else if (i8 == 3) {
                f10 = f13;
            } else if (i8 == 4) {
                f12 = f13;
            }
        }
        float f14 = f9 - ((0.0f * f10) / 2.0f);
        float f15 = f11 - ((0.0f * f12) / 2.0f);
        fArr[0] = (((f10 * 1.0f) + f14) * f7) + ((1.0f - f7) * f14) + 0.0f;
        fArr[1] = (((f12 * 1.0f) + f15) * f8) + ((1.0f - f8) * f15) + 0.0f;
    }

    /* renamed from: a */
    public final void m1687a(C0705i c0705i) {
        int iM4899f;
        this.f2781c = C2069e.m4626d(c0705i.f4447d.f4525d);
        C0707k c0707k = c0705i.f4447d;
        this.f2790l = c0707k.f4526e;
        this.f2791m = c0707k.f4523b;
        this.f2789k = c0707k.f4529h;
        this.f2782d = c0707k.f4527f;
        this.f2792n = c0705i.f4448e.f4455C;
        for (String str : c0705i.f4450g.keySet()) {
            C0697a c0697a = (C0697a) c0705i.f4450g.get(str);
            if (c0697a != null && (iM4899f = AbstractC2233g0.m4899f(c0697a.f4333c)) != 4 && iM4899f != 5 && iM4899f != 7) {
                this.f2794p.put(str, c0697a);
            }
        }
    }

    /* renamed from: c */
    public final void m1688c(double d7, int[] iArr, double[] dArr, float[] fArr, int i7) {
        float fSin = this.f2785g;
        float fCos = this.f2786h;
        float f7 = this.f2787i;
        float f8 = this.f2788j;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            float f9 = (float) dArr[i8];
            int i9 = iArr[i8];
            if (i9 == 1) {
                fSin = f9;
            } else if (i9 == 2) {
                fCos = f9;
            } else if (i9 == 3) {
                f7 = f9;
            } else if (i9 == 4) {
                f8 = f9;
            }
        }
        C0489n c0489n = this.f2793o;
        if (c0489n != null) {
            float[] fArr2 = new float[2];
            c0489n.m1667c(d7, fArr2, new float[2]);
            float f10 = fArr2[0];
            float f11 = fArr2[1];
            double d8 = f10;
            double d9 = fSin;
            double d10 = fCos;
            fSin = (float) (((Math.sin(d10) * d9) + d8) - (f7 / 2.0f));
            fCos = (float) ((f11 - (Math.cos(d10) * d9)) - (f8 / 2.0f));
        }
        fArr[i7] = (f7 / 2.0f) + fSin + 0.0f;
        fArr[i7 + 1] = (f8 / 2.0f) + fCos + 0.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f2784f, ((C0499x) obj).f2784f);
    }

    /* renamed from: d */
    public final void m1689d(float f7, float f8, float f9, float f10) {
        this.f2785g = f7;
        this.f2786h = f8;
        this.f2787i = f9;
        this.f2788j = f10;
    }

    /* renamed from: f */
    public final void m1690f(C0489n c0489n, C0499x c0499x) {
        double d7 = (((this.f2787i / 2.0f) + this.f2785g) - c0499x.f2785g) - (c0499x.f2787i / 2.0f);
        double d8 = (((this.f2788j / 2.0f) + this.f2786h) - c0499x.f2786h) - (c0499x.f2788j / 2.0f);
        this.f2793o = c0489n;
        this.f2785g = (float) Math.hypot(d8, d7);
        if (Float.isNaN(this.f2792n)) {
            this.f2786h = (float) (Math.atan2(d8, d7) + 1.5707963267948966d);
        } else {
            this.f2786h = (float) Math.toRadians(this.f2792n);
        }
    }
}

package p014b4;

import androidx.activity.AbstractC0068h;
import p015b5.C0525f;
import p015b5.C0545z;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.i */
/* loaded from: classes.dex */
public final class C0514i extends C0525f implements Cloneable {

    /* renamed from: e */
    public float f2879e;

    /* renamed from: f */
    public float f2880f;

    /* renamed from: g */
    public float f2881g;

    /* renamed from: h */
    public float f2882h;

    /* renamed from: i */
    public float f2883i;

    /* renamed from: j */
    public float f2884j;

    @Override // p015b5.C0525f
    /* renamed from: i */
    public final void mo1732i(float f7, float f8, float f9, C0545z c0545z) {
        float f10;
        float f11;
        float f12 = this.f2881g;
        if (f12 == 0.0f) {
            c0545z.m1786d(f7, 0.0f);
            return;
        }
        float f13 = ((this.f2880f * 2.0f) + f12) / 2.0f;
        float f14 = f9 * this.f2879e;
        float f15 = f8 + this.f2883i;
        float fM144d = AbstractC0068h.m144d(1.0f, f9, f13, this.f2882h * f9);
        if (fM144d / f13 >= 1.0f) {
            c0545z.m1786d(f7, 0.0f);
            return;
        }
        float f16 = this.f2884j;
        float f17 = f16 * f9;
        boolean z6 = f16 == -1.0f || Math.abs((f16 * 2.0f) - f12) < 0.1f;
        if (z6) {
            f10 = fM144d;
            f11 = 0.0f;
        } else {
            f11 = 1.75f;
            f10 = 0.0f;
        }
        float f18 = f13 + f14;
        float f19 = f10 + f14;
        float fSqrt = (float) Math.sqrt((f18 * f18) - (f19 * f19));
        float f20 = f15 - fSqrt;
        float f21 = f15 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f19));
        float f22 = (90.0f - degrees) + f11;
        c0545z.m1786d(f20, 0.0f);
        float f23 = f20 - f14;
        float f24 = f20 + f14;
        float f25 = f14 * 2.0f;
        c0545z.m1783a(f23, 0.0f, f24, f25, 270.0f, degrees);
        if (z6) {
            c0545z.m1783a(f15 - f13, (-f13) - f10, f15 + f13, f13 - f10, 180.0f - f22, (f22 * 2.0f) - 180.0f);
        } else {
            float f26 = this.f2880f;
            float f27 = f17 * 2.0f;
            float f28 = f26 + f27;
            float f29 = f15 - f13;
            c0545z.m1783a(f29, -(f17 + f26), f28 + f29, f26 + f17, 180.0f - f22, ((f22 * 2.0f) - 180.0f) / 2.0f);
            float f30 = f15 + f13;
            float f31 = this.f2880f;
            c0545z.m1786d(f30 - ((f31 / 2.0f) + f17), f31 + f17);
            float f32 = this.f2880f;
            c0545z.m1783a(f30 - (f27 + f32), -(f17 + f32), f30, f32 + f17, 90.0f, f22 - 90.0f);
        }
        c0545z.m1783a(f21 - f14, 0.0f, f21 + f14, f25, 270.0f - degrees, degrees);
        c0545z.m1786d(f7, 0.0f);
    }

    /* renamed from: p */
    public final void m1733p(float f7) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f2882h = f7;
    }
}

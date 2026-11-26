package p171w1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.m */
/* loaded from: classes.dex */
public final class C2077m implements InterfaceC2076l {

    /* renamed from: a */
    public float f8214a;

    /* renamed from: b */
    public float f8215b;

    /* renamed from: c */
    public float f8216c;

    /* renamed from: d */
    public float f8217d;

    /* renamed from: e */
    public float f8218e;

    /* renamed from: f */
    public float f8219f;

    /* renamed from: g */
    public float f8220g;

    /* renamed from: h */
    public float f8221h;

    /* renamed from: i */
    public float f8222i;

    /* renamed from: j */
    public int f8223j;

    /* renamed from: k */
    public boolean f8224k;

    /* renamed from: l */
    public float f8225l;

    /* renamed from: m */
    public float f8226m;

    @Override // p171w1.InterfaceC2076l
    /* renamed from: a */
    public final boolean mo4630a() {
        return mo4631b() < 1.0E-5f && Math.abs(this.f8222i - this.f8226m) < 1.0E-5f;
    }

    @Override // p171w1.InterfaceC2076l
    /* renamed from: b */
    public final float mo4631b() {
        return this.f8224k ? -m4632c(this.f8226m) : m4632c(this.f8226m);
    }

    /* renamed from: c */
    public final float m4632c(float f7) {
        float f8;
        float f9;
        float f10 = this.f8217d;
        if (f7 <= f10) {
            f8 = this.f8214a;
            f9 = this.f8215b;
        } else {
            int i7 = this.f8223j;
            if (i7 == 1) {
                return 0.0f;
            }
            f7 -= f10;
            f10 = this.f8218e;
            if (f7 >= f10) {
                if (i7 == 2) {
                    return this.f8221h;
                }
                float f11 = f7 - f10;
                float f12 = this.f8219f;
                if (f11 >= f12) {
                    return this.f8222i;
                }
                float f13 = this.f8216c;
                return f13 - ((f11 * f13) / f12);
            }
            f8 = this.f8215b;
            f9 = this.f8216c;
        }
        return (((f9 - f8) * f7) / f10) + f8;
    }

    /* renamed from: d */
    public final void m4633d(float f7, float f8, float f9, float f10, float f11) {
        if (f7 == 0.0f) {
            f7 = 1.0E-4f;
        }
        this.f8214a = f7;
        float f12 = f7 / f9;
        float f13 = (f12 * f7) / 2.0f;
        if (f7 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f8 - ((((-f7) / f9) * f7) / 2.0f)) * f9);
            if (fSqrt < f10) {
                this.f8223j = 2;
                this.f8214a = f7;
                this.f8215b = fSqrt;
                this.f8216c = 0.0f;
                float f14 = (fSqrt - f7) / f9;
                this.f8217d = f14;
                this.f8218e = fSqrt / f9;
                this.f8220g = ((f7 + fSqrt) * f14) / 2.0f;
                this.f8221h = f8;
                this.f8222i = f8;
                return;
            }
            this.f8223j = 3;
            this.f8214a = f7;
            this.f8215b = f10;
            this.f8216c = f10;
            float f15 = (f10 - f7) / f9;
            this.f8217d = f15;
            float f16 = f10 / f9;
            this.f8219f = f16;
            float f17 = ((f7 + f10) * f15) / 2.0f;
            float f18 = (f16 * f10) / 2.0f;
            this.f8218e = ((f8 - f17) - f18) / f10;
            this.f8220g = f17;
            this.f8221h = f8 - f18;
            this.f8222i = f8;
            return;
        }
        if (f13 >= f8) {
            this.f8223j = 1;
            this.f8214a = f7;
            this.f8215b = 0.0f;
            this.f8220g = f8;
            this.f8217d = (2.0f * f8) / f7;
            return;
        }
        float f19 = f8 - f13;
        float f20 = f19 / f7;
        if (f20 + f12 < f11) {
            this.f8223j = 2;
            this.f8214a = f7;
            this.f8215b = f7;
            this.f8216c = 0.0f;
            this.f8220g = f19;
            this.f8221h = f8;
            this.f8217d = f20;
            this.f8218e = f12;
            return;
        }
        float fSqrt2 = (float) Math.sqrt(((f7 * f7) / 2.0f) + (f9 * f8));
        float f21 = (fSqrt2 - f7) / f9;
        this.f8217d = f21;
        float f22 = fSqrt2 / f9;
        this.f8218e = f22;
        if (fSqrt2 < f10) {
            this.f8223j = 2;
            this.f8214a = f7;
            this.f8215b = fSqrt2;
            this.f8216c = 0.0f;
            this.f8217d = f21;
            this.f8218e = f22;
            this.f8220g = ((f7 + fSqrt2) * f21) / 2.0f;
            this.f8221h = f8;
            return;
        }
        this.f8223j = 3;
        this.f8214a = f7;
        this.f8215b = f10;
        this.f8216c = f10;
        float f23 = (f10 - f7) / f9;
        this.f8217d = f23;
        float f24 = f10 / f9;
        this.f8219f = f24;
        float f25 = ((f7 + f10) * f23) / 2.0f;
        float f26 = (f24 * f10) / 2.0f;
        this.f8218e = ((f8 - f25) - f26) / f10;
        this.f8220g = f25;
        this.f8221h = f8 - f26;
        this.f8222i = f8;
    }

    @Override // p171w1.InterfaceC2076l
    public final float getInterpolation(float f7) {
        float f8;
        float f9 = this.f8217d;
        if (f7 <= f9) {
            float f10 = this.f8214a;
            f8 = ((((this.f8215b - f10) * f7) * f7) / (f9 * 2.0f)) + (f10 * f7);
        } else {
            int i7 = this.f8223j;
            if (i7 == 1) {
                f8 = this.f8220g;
            } else {
                float f11 = f7 - f9;
                float f12 = this.f8218e;
                if (f11 < f12) {
                    float f13 = this.f8220g;
                    float f14 = this.f8215b;
                    f8 = ((((this.f8216c - f14) * f11) * f11) / (f12 * 2.0f)) + (f14 * f11) + f13;
                } else if (i7 == 2) {
                    f8 = this.f8221h;
                } else {
                    float f15 = f11 - f12;
                    float f16 = this.f8219f;
                    if (f15 <= f16) {
                        float f17 = this.f8221h;
                        float f18 = this.f8216c * f15;
                        f8 = (f17 + f18) - ((f18 * f15) / (f16 * 2.0f));
                    } else {
                        f8 = this.f8222i;
                    }
                }
            }
        }
        this.f8226m = f7;
        return this.f8224k ? this.f8225l - f8 : this.f8225l + f8;
    }
}

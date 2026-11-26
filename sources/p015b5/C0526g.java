package p015b5;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.g */
/* loaded from: classes.dex */
public final class C0526g extends C0525f {

    /* renamed from: e */
    public final float f2900e;

    public C0526g(float f7) {
        super(0);
        this.f2900e = f7 - 0.001f;
    }

    @Override // p015b5.C0525f
    /* renamed from: i */
    public final void mo1732i(float f7, float f8, float f9, C0545z c0545z) {
        double d7 = this.f2900e;
        float fSqrt = (float) ((Math.sqrt(2.0d) * d7) / 2.0d);
        float fSqrt2 = (float) Math.sqrt(Math.pow(d7, 2.0d) - Math.pow(fSqrt, 2.0d));
        c0545z.m1787e(f8 - fSqrt, ((float) (-((Math.sqrt(2.0d) * d7) - d7))) + fSqrt2, 270.0f, 0.0f);
        c0545z.m1786d(f8, (float) (-((Math.sqrt(2.0d) * d7) - d7)));
        c0545z.m1786d(f8 + fSqrt, ((float) (-((Math.sqrt(2.0d) * d7) - d7))) + fSqrt2);
    }
}

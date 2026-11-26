package p177x2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x2.a */
/* loaded from: classes.dex */
public final class C2134a {

    /* renamed from: a */
    public int f8694a;

    /* renamed from: b */
    public int f8695b;

    /* renamed from: c */
    public float f8696c;

    /* renamed from: d */
    public float f8697d;

    /* renamed from: e */
    public long f8698e;

    /* renamed from: f */
    public long f8699f;

    /* renamed from: g */
    public long f8700g;

    /* renamed from: h */
    public float f8701h;

    /* renamed from: i */
    public int f8702i;

    /* renamed from: a */
    public final float m4751a(long j7) {
        if (j7 < this.f8698e) {
            return 0.0f;
        }
        long j8 = this.f8700g;
        if (j8 < 0 || j7 < j8) {
            return ViewOnTouchListenerC2141h.m4765b((j7 - r0) / this.f8694a, 0.0f, 1.0f) * 0.5f;
        }
        float f7 = this.f8701h;
        return (ViewOnTouchListenerC2141h.m4765b((j7 - j8) / this.f8702i, 0.0f, 1.0f) * f7) + (1.0f - f7);
    }
}

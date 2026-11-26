package p112o0;

import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o0.f */
/* loaded from: classes.dex */
public abstract class AbstractC1538f {

    /* renamed from: a */
    public static final long f6920a = AbstractC1445k.m3509h(0.0f, 0.0f);

    /* renamed from: b */
    public static final long f6921b = AbstractC1445k.m3509h(Float.NaN, Float.NaN);

    /* renamed from: c */
    public static final /* synthetic */ int f6922c = 0;

    /* renamed from: a */
    public static final float m3668a(long j7) {
        if (j7 != f6921b) {
            return Float.intBitsToFloat((int) (j7 & 4294967295L));
        }
        throw new IllegalStateException("Size is unspecified");
    }

    /* renamed from: b */
    public static final float m3669b(long j7) {
        if (j7 != f6921b) {
            return Float.intBitsToFloat((int) (j7 >> 32));
        }
        throw new IllegalStateException("Size is unspecified");
    }
}

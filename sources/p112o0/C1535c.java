package p112o0;

import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o0.c */
/* loaded from: classes.dex */
public final class C1535c {

    /* renamed from: b */
    public static final long f6902b = AbstractC1445k.m3508g(0.0f, 0.0f);

    /* renamed from: c */
    public static final long f6903c = AbstractC1445k.m3508g(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d */
    public static final long f6904d = AbstractC1445k.m3508g(Float.NaN, Float.NaN);

    /* renamed from: e */
    public static final /* synthetic */ int f6905e = 0;

    /* renamed from: a */
    public final long f6906a;

    /* renamed from: a */
    public static final boolean m3659a(long j7, long j8) {
        return j7 == j8;
    }

    /* renamed from: b */
    public static final float m3660b(long j7) {
        if (j7 != f6904d) {
            return Float.intBitsToFloat((int) (j7 >> 32));
        }
        throw new IllegalStateException("Offset is unspecified");
    }

    /* renamed from: c */
    public static final float m3661c(long j7) {
        if (j7 != f6904d) {
            return Float.intBitsToFloat((int) (j7 & 4294967295L));
        }
        throw new IllegalStateException("Offset is unspecified");
    }

    /* renamed from: d */
    public static final long m3662d(long j7, long j8) {
        return AbstractC1445k.m3508g(m3660b(j8) + m3660b(j7), m3661c(j8) + m3661c(j7));
    }

    /* renamed from: e */
    public static String m3663e(long j7) {
        if (j7 == f6904d) {
            return "Offset.Unspecified";
        }
        return "Offset(" + AbstractC1445k.m3500S(m3660b(j7)) + ", " + AbstractC1445k.m3500S(m3661c(j7)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1535c) {
            return this.f6906a == ((C1535c) obj).f6906a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6906a);
    }

    public final String toString() {
        return m3663e(this.f6906a);
    }
}

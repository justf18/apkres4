package p112o0;

import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o0.a */
/* loaded from: classes.dex */
public abstract class AbstractC1533a {

    /* renamed from: a */
    public static final long f6896a = AbstractC1445k.m3504c(0.0f);

    /* renamed from: b */
    public static final /* synthetic */ int f6897b = 0;

    /* renamed from: a */
    public static final boolean m3654a(long j7, long j8) {
        return j7 == j8;
    }

    /* renamed from: b */
    public static final float m3655b(long j7) {
        return Float.intBitsToFloat((int) (j7 >> 32));
    }

    /* renamed from: c */
    public static final float m3656c(long j7) {
        return Float.intBitsToFloat((int) (j7 & 4294967295L));
    }

    /* renamed from: d */
    public static String m3657d(long j7) {
        if (m3655b(j7) == m3656c(j7)) {
            return "CornerRadius.circular(" + AbstractC1445k.m3500S(m3655b(j7)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC1445k.m3500S(m3655b(j7)) + ", " + AbstractC1445k.m3500S(m3656c(j7)) + ')';
    }
}

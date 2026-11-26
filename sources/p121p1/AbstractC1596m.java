package p121p1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.m */
/* loaded from: classes.dex */
public abstract class AbstractC1596m {

    /* renamed from: a */
    public static final C1597n[] f7011a = {new C1597n(0), new C1597n(4294967296L), new C1597n(8589934592L)};

    /* renamed from: b */
    public static final long f7012b = AbstractC1593j.m3764X(0, Float.NaN);

    /* renamed from: a */
    public static final boolean m3817a(long j7, long j8) {
        return j7 == j8;
    }

    /* renamed from: b */
    public static final long m3818b(long j7) {
        return f7011a[(int) ((j7 & 1095216660480L) >>> 32)].f7013a;
    }

    /* renamed from: c */
    public static final float m3819c(long j7) {
        return Float.intBitsToFloat((int) (j7 & 4294967295L));
    }

    /* renamed from: d */
    public static String m3820d(long j7) {
        long jM3818b = m3818b(j7);
        if (C1597n.m3821a(jM3818b, 0L)) {
            return "Unspecified";
        }
        if (C1597n.m3821a(jM3818b, 4294967296L)) {
            return m3819c(j7) + ".sp";
        }
        if (!C1597n.m3821a(jM3818b, 8589934592L)) {
            return "Invalid";
        }
        return m3819c(j7) + ".em";
    }
}

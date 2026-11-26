package p121p1;

import okhttp3.internal.http2.Settings;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.a */
/* loaded from: classes.dex */
public final class C1584a {

    /* renamed from: b */
    public static final int[] f6982b = {18, 20, 17, 15};

    /* renamed from: c */
    public static final int[] f6983c = {Settings.DEFAULT_INITIAL_WINDOW_SIZE, 262143, 32767, 8191};

    /* renamed from: d */
    public static final int[] f6984d = {32767, 8191, Settings.DEFAULT_INITIAL_WINDOW_SIZE, 262143};

    /* renamed from: a */
    public final long f6985a;

    /* renamed from: a */
    public static final int m3747a(long j7) {
        int i7 = (int) (3 & j7);
        int i8 = ((int) (j7 >> (f6982b[i7] + 31))) & f6984d[i7];
        if (i8 == 0) {
            return Integer.MAX_VALUE;
        }
        return i8 - 1;
    }

    /* renamed from: b */
    public static final int m3748b(long j7) {
        int i7 = ((int) (j7 >> 33)) & f6983c[(int) (3 & j7)];
        if (i7 == 0) {
            return Integer.MAX_VALUE;
        }
        return i7 - 1;
    }

    /* renamed from: c */
    public static final int m3749c(long j7) {
        int i7 = (int) (3 & j7);
        return ((int) (j7 >> f6982b[i7])) & f6984d[i7];
    }

    /* renamed from: d */
    public static final int m3750d(long j7) {
        return ((int) (j7 >> 2)) & f6983c[(int) (3 & j7)];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1584a) {
            return this.f6985a == ((C1584a) obj).f6985a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6985a);
    }

    public final String toString() {
        long j7 = this.f6985a;
        int iM3748b = m3748b(j7);
        String strValueOf = iM3748b == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iM3748b);
        int iM3747a = m3747a(j7);
        return "Constraints(minWidth = " + m3750d(j7) + ", maxWidth = " + strValueOf + ", minHeight = " + m3749c(j7) + ", maxHeight = " + (iM3747a != Integer.MAX_VALUE ? String.valueOf(iM3747a) : "Infinity") + ')';
    }
}

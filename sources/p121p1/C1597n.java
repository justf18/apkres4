package p121p1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.n */
/* loaded from: classes.dex */
public final class C1597n {

    /* renamed from: a */
    public final long f7013a;

    /* renamed from: a */
    public static final boolean m3821a(long j7, long j8) {
        return j7 == j8;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1597n) {
            return this.f7013a == ((C1597n) obj).f7013a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f7013a);
    }

    public final String toString() {
        long j7 = this.f7013a;
        return m3821a(j7, 0L) ? "Unspecified" : m3821a(j7, 4294967296L) ? "Sp" : m3821a(j7, 8589934592L) ? "Em" : "Invalid";
    }
}

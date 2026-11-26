package p121p1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.e */
/* loaded from: classes.dex */
public final class C1588e implements Comparable {
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((C1588e) obj).getClass();
        return Float.compare(Float.NaN, Float.NaN);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1588e) && Float.compare(Float.NaN, Float.NaN) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(Float.NaN);
    }

    public final String toString() {
        return Float.isNaN(Float.NaN) ? "Dp.Unspecified" : "NaN.dp";
    }
}

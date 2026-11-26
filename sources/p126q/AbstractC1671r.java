package p126q;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.r */
/* loaded from: classes.dex */
public abstract class AbstractC1671r {

    /* renamed from: a */
    public static final long[] f7230a = {-9187201950435737345L, -1};

    static {
        new C1668o(0);
    }

    /* renamed from: a */
    public static final int m3928a(int i7) {
        if (i7 == 7) {
            return 6;
        }
        return i7 - (i7 / 8);
    }

    /* renamed from: b */
    public static final int m3929b(int i7) {
        if (i7 == 0) {
            return 6;
        }
        return (i7 * 2) + 1;
    }

    /* renamed from: c */
    public static final int m3930c(int i7) {
        if (i7 > 0) {
            return (-1) >>> Integer.numberOfLeadingZeros(i7);
        }
        return 0;
    }

    /* renamed from: d */
    public static final int m3931d(int i7) {
        if (i7 == 7) {
            return 8;
        }
        return ((i7 - 1) / 7) + i7;
    }
}

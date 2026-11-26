package p134r;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r.a */
/* loaded from: classes.dex */
public abstract class AbstractC1731a {

    /* renamed from: a */
    public static final int[] f7423a = new int[0];

    /* renamed from: b */
    public static final long[] f7424b = new long[0];

    /* renamed from: c */
    public static final Object[] f7425c = new Object[0];

    /* renamed from: a */
    public static final int m4022a(int i7, int i8, int[] iArr) {
        AbstractC2326h.m5099e("array", iArr);
        int i9 = i7 - 1;
        int i10 = 0;
        while (i10 <= i9) {
            int i11 = (i10 + i9) >>> 1;
            int i12 = iArr[i11];
            if (i12 < i8) {
                i10 = i11 + 1;
            } else {
                if (i12 <= i8) {
                    return i11;
                }
                i9 = i11 - 1;
            }
        }
        return ~i10;
    }

    /* renamed from: b */
    public static final int m4023b(long[] jArr, int i7, long j7) {
        AbstractC2326h.m5099e("array", jArr);
        int i8 = i7 - 1;
        int i9 = 0;
        while (i9 <= i8) {
            int i10 = (i9 + i8) >>> 1;
            long j8 = jArr[i10];
            if (j8 < j7) {
                i9 = i10 + 1;
            } else {
                if (j8 <= j7) {
                    return i10;
                }
                i8 = i10 - 1;
            }
        }
        return ~i9;
    }
}

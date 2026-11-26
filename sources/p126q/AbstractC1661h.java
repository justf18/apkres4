package p126q;

import p101m5.AbstractC1444j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.h */
/* loaded from: classes.dex */
public abstract class AbstractC1661h {

    /* renamed from: a */
    public static final int[] f7193a;

    static {
        long[] jArr = AbstractC1671r.f7230a;
        int iM3931d = AbstractC1671r.m3931d(0);
        int iMax = iM3931d > 0 ? Math.max(7, AbstractC1671r.m3930c(iM3931d)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC1444j.m3477c0(jArr);
        }
        int i7 = iMax >> 3;
        long j7 = 255 << ((iMax & 7) << 3);
        jArr[i7] = (jArr[i7] & (~j7)) | j7;
        int[] iArr = new int[iMax];
        f7193a = new int[0];
    }
}

package p049g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.f */
/* loaded from: classes.dex */
public final class C0842f {

    /* renamed from: a */
    public final int f5207a;

    /* renamed from: b */
    public final long[] f5208b;

    /* renamed from: c */
    public final Object[] f5209c;

    public C0842f(int i7, long[] jArr, Object[] objArr) {
        this.f5207a = i7;
        this.f5208b = jArr;
        this.f5209c = objArr;
    }

    /* renamed from: a */
    public final int m2527a(long j7) {
        int i7 = this.f5207a - 1;
        if (i7 != -1) {
            long[] jArr = this.f5208b;
            int i8 = 0;
            if (i7 != 0) {
                while (i8 <= i7) {
                    int i9 = (i8 + i7) >>> 1;
                    long j8 = jArr[i9] - j7;
                    if (j8 < 0) {
                        i8 = i9 + 1;
                    } else {
                        if (j8 <= 0) {
                            return i9;
                        }
                        i7 = i9 - 1;
                    }
                }
                return -(i8 + 1);
            }
            long j9 = jArr[0];
            if (j9 == j7) {
                return 0;
            }
            if (j9 > j7) {
                return -2;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public final C0842f m2528b(long j7, Object obj) {
        long[] jArr;
        int i7;
        Object[] objArr = this.f5209c;
        int i8 = 0;
        int i9 = 0;
        for (Object obj2 : objArr) {
            if (obj2 != null) {
                i9++;
            }
        }
        int i10 = i9 + 1;
        long[] jArr2 = new long[i10];
        Object[] objArr2 = new Object[i10];
        if (i10 > 1) {
            int i11 = 0;
            while (true) {
                jArr = this.f5208b;
                i7 = this.f5207a;
                if (i8 >= i10 || i11 >= i7) {
                    break;
                }
                long j8 = jArr[i11];
                Object obj3 = objArr[i11];
                if (j8 > j7) {
                    jArr2[i8] = j7;
                    objArr2[i8] = obj;
                    i8++;
                    break;
                }
                if (obj3 != null) {
                    jArr2[i8] = j8;
                    objArr2[i8] = obj3;
                    i8++;
                }
                i11++;
            }
            if (i11 == i7) {
                jArr2[i9] = j7;
                objArr2[i9] = obj;
            } else {
                while (i8 < i10) {
                    long j9 = jArr[i11];
                    Object obj4 = objArr[i11];
                    if (obj4 != null) {
                        jArr2[i8] = j9;
                        objArr2[i8] = obj4;
                        i8++;
                    }
                    i11++;
                }
            }
        } else {
            jArr2[0] = j7;
            objArr2[0] = obj;
        }
        return new C0842f(i10, jArr2, objArr2);
    }
}

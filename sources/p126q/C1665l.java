package p126q;

import androidx.activity.AbstractC0068h;
import java.util.NoSuchElementException;
import p101m5.AbstractC1444j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.l */
/* loaded from: classes.dex */
public final class C1665l {

    /* renamed from: a */
    public long[] f7201a;

    /* renamed from: b */
    public int[] f7202b;

    /* renamed from: c */
    public int[] f7203c;

    /* renamed from: d */
    public int f7204d;

    /* renamed from: e */
    public int f7205e;

    /* renamed from: f */
    public int f7206f;

    /* renamed from: a */
    public final int m3895a(int i7) {
        int i8 = this.f7204d;
        int i9 = i7 & i8;
        int i10 = 0;
        while (true) {
            long[] jArr = this.f7201a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            long j7 = ((jArr[i11 + 1] << (64 - i12)) & ((-i12) >> 63)) | (jArr[i11] >>> i12);
            long j8 = j7 & ((~j7) << 7) & (-9187201950435737472L);
            if (j8 != 0) {
                return (i9 + (Long.numberOfTrailingZeros(j8) >> 3)) & i8;
            }
            i10 += 8;
            i9 = (i9 + i10) & i8;
        }
    }

    /* renamed from: b */
    public final int m3896b(int i7) {
        int iHashCode = Integer.hashCode(i7) * (-862048943);
        int i8 = iHashCode ^ (iHashCode << 16);
        int i9 = i8 & 127;
        int i10 = this.f7204d;
        int i11 = (i8 >>> 7) & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f7201a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            long j7 = ((jArr[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr[i13] >>> i14);
            long j8 = (i9 * 72340172838076673L) ^ j7;
            for (long j9 = (~j8) & (j8 - 72340172838076673L) & (-9187201950435737472L); j9 != 0; j9 &= j9 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i11) & i10;
                if (this.f7202b[iNumberOfTrailingZeros] == i7) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i12 += 8;
            i11 = (i11 + i12) & i10;
        }
    }

    /* renamed from: c */
    public final int m3897c(int i7) {
        int iM3896b = m3896b(i7);
        if (iM3896b >= 0) {
            return this.f7203c[iM3896b];
        }
        throw new NoSuchElementException(AbstractC0068h.m148h(i7, "Cannot find value for key "));
    }

    /* renamed from: d */
    public final void m3898d(int i7) {
        long[] jArr;
        int iMax = i7 > 0 ? Math.max(7, AbstractC1671r.m3930c(i7)) : 0;
        this.f7204d = iMax;
        if (iMax == 0) {
            jArr = AbstractC1671r.f7230a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            AbstractC1444j.m3477c0(jArr);
        }
        this.f7201a = jArr;
        int i8 = iMax >> 3;
        long j7 = 255 << ((iMax & 7) << 3);
        jArr[i8] = (jArr[i8] & (~j7)) | j7;
        this.f7206f = AbstractC1671r.m3928a(this.f7204d) - this.f7205e;
        this.f7202b = new int[iMax];
        this.f7203c = new int[iMax];
    }

    /* renamed from: e */
    public final void m3899e(int i7) {
        long[] jArr;
        C1665l c1665l = this;
        long[] jArr2 = c1665l.f7201a;
        int[] iArr = c1665l.f7202b;
        int[] iArr2 = c1665l.f7203c;
        int i8 = c1665l.f7204d;
        m3898d(i7);
        int[] iArr3 = c1665l.f7202b;
        int[] iArr4 = c1665l.f7203c;
        int i9 = 0;
        while (i9 < i8) {
            if (((jArr2[i9 >> 3] >> ((i9 & 7) << 3)) & 255) < 128) {
                int i10 = iArr[i9];
                int iHashCode = Integer.hashCode(i10) * (-862048943);
                int i11 = iHashCode ^ (iHashCode << 16);
                int iM3895a = c1665l.m3895a(i11 >>> 7);
                long j7 = i11 & 127;
                long[] jArr3 = c1665l.f7201a;
                int i12 = iM3895a >> 3;
                int i13 = (iM3895a & 7) << 3;
                jArr3[i12] = (jArr3[i12] & (~(255 << i13))) | (j7 << i13);
                int i14 = c1665l.f7204d;
                int i15 = ((iM3895a - 7) & i14) + (i14 & 7);
                int i16 = i15 >> 3;
                int i17 = (i15 & 7) << 3;
                jArr = jArr2;
                jArr3[i16] = ((~(255 << i17)) & jArr3[i16]) | (j7 << i17);
                iArr3[iM3895a] = i10;
                iArr4[iM3895a] = iArr2[i9];
            } else {
                jArr = jArr2;
            }
            i9++;
            c1665l = this;
            jArr2 = jArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof p126q.C1665l
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            q.l r1 = (p126q.C1665l) r1
            int r3 = r1.f7205e
            int r5 = r0.f7205e
            if (r3 == r5) goto L17
            return r4
        L17:
            int[] r3 = r0.f7202b
            int[] r5 = r0.f7203c
            long[] r6 = r0.f7201a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L61
            r8 = r4
        L23:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L5c
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L3d:
            if (r13 >= r11) goto L5a
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L56
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r14 = r5[r14]
            int r15 = r1.m3897c(r15)
            if (r14 == r15) goto L56
            return r4
        L56:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L3d
        L5a:
            if (r11 != r12) goto L61
        L5c:
            if (r8 == r7) goto L61
            int r8 = r8 + 1
            goto L23
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p126q.C1665l.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int[] iArr = this.f7202b;
        int[] iArr2 = this.f7203c;
        long[] jArr = this.f7201a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i7 = 0;
        int iHashCode = 0;
        while (true) {
            long j7 = jArr[i7];
            if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i8 = 8 - ((~(i7 - length)) >>> 31);
                for (int i9 = 0; i9 < i8; i9++) {
                    if ((255 & j7) < 128) {
                        int i10 = (i7 << 3) + i9;
                        int i11 = iArr[i10];
                        iHashCode += Integer.hashCode(iArr2[i10]) ^ Integer.hashCode(i11);
                    }
                    j7 >>= 8;
                }
                if (i8 != 8) {
                    return iHashCode;
                }
            }
            if (i7 == length) {
                return iHashCode;
            }
            i7++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[PHI: r8
  0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            r18 = this;
            r0 = r18
            int r1 = r0.f7205e
            if (r1 != 0) goto L9
            java.lang.String r1 = "{}"
            return r1
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "{"
            r1.<init>(r2)
            int[] r2 = r0.f7202b
            int[] r3 = r0.f7203c
            long[] r4 = r0.f7201a
            int r5 = r4.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L6b
            r6 = 0
            r7 = r6
            r8 = r7
        L1e:
            r9 = r4[r7]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L66
            int r11 = r7 - r5
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r6
        L38:
            if (r13 >= r11) goto L64
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L60
            int r14 = r7 << 3
            int r14 = r14 + r13
            r15 = r2[r14]
            r14 = r3[r14]
            r1.append(r15)
            java.lang.String r15 = "="
            r1.append(r15)
            r1.append(r14)
            int r8 = r8 + 1
            int r14 = r0.f7205e
            if (r8 >= r14) goto L60
            java.lang.String r14 = ", "
            r1.append(r14)
        L60:
            long r9 = r9 >> r12
            int r13 = r13 + 1
            goto L38
        L64:
            if (r11 != r12) goto L6b
        L66:
            if (r7 == r5) goto L6b
            int r7 = r7 + 1
            goto L1e
        L6b:
            r2 = 125(0x7d, float:1.75E-43)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "s.append('}').toString()"
            p193z5.AbstractC2326h.m5098d(r2, r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p126q.C1665l.toString():java.lang.String");
    }
}

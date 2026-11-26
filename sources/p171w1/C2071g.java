package p171w1;

import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.g */
/* loaded from: classes.dex */
public final class C2071g extends AbstractC1593j {

    /* renamed from: k */
    public double[] f8195k;

    /* renamed from: l */
    public double[][] f8196l;

    /* renamed from: m */
    public double[] f8197m;

    @Override // p121p1.AbstractC1593j
    /* renamed from: B */
    public final double mo3797B(double d7) {
        double d8;
        double d9;
        double dMo3800F;
        double[][] dArr = this.f8196l;
        double[] dArr2 = this.f8195k;
        int length = dArr2.length;
        double d10 = dArr2[0];
        if (d7 <= d10) {
            d8 = dArr[0][0];
            d9 = d7 - d10;
            dMo3800F = mo3800F(d10);
        } else {
            int i7 = length - 1;
            double d11 = dArr2[i7];
            if (d7 < d11) {
                int i8 = 0;
                while (i8 < i7) {
                    double d12 = dArr2[i8];
                    if (d7 == d12) {
                        return dArr[i8][0];
                    }
                    int i9 = i8 + 1;
                    double d13 = dArr2[i9];
                    if (d7 < d13) {
                        double d14 = (d7 - d12) / (d13 - d12);
                        return (dArr[i9][0] * d14) + ((1.0d - d14) * dArr[i8][0]);
                    }
                    i8 = i9;
                }
                return 0.0d;
            }
            d8 = dArr[i7][0];
            d9 = d7 - d11;
            dMo3800F = mo3800F(d11);
        }
        return (dMo3800F * d9) + d8;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: C */
    public final void mo3798C(double d7, double[] dArr) {
        double[] dArr2 = this.f8197m;
        double[] dArr3 = this.f8195k;
        int length = dArr3.length;
        double[][] dArr4 = this.f8196l;
        int i7 = 0;
        int length2 = dArr4[0].length;
        double d8 = dArr3[0];
        if (d7 <= d8) {
            mo3801G(d8, dArr2);
            for (int i8 = 0; i8 < length2; i8++) {
                dArr[i8] = ((d7 - dArr3[0]) * dArr2[i8]) + dArr4[0][i8];
            }
            return;
        }
        int i9 = length - 1;
        double d9 = dArr3[i9];
        if (d7 >= d9) {
            mo3801G(d9, dArr2);
            while (i7 < length2) {
                dArr[i7] = ((d7 - dArr3[i9]) * dArr2[i7]) + dArr4[i9][i7];
                i7++;
            }
            return;
        }
        int i10 = 0;
        while (i10 < length - 1) {
            if (d7 == dArr3[i10]) {
                for (int i11 = 0; i11 < length2; i11++) {
                    dArr[i11] = dArr4[i10][i11];
                }
            }
            int i12 = i10 + 1;
            double d10 = dArr3[i12];
            if (d7 < d10) {
                double d11 = dArr3[i10];
                double d12 = (d7 - d11) / (d10 - d11);
                while (i7 < length2) {
                    dArr[i7] = (dArr4[i12][i7] * d12) + ((1.0d - d12) * dArr4[i10][i7]);
                    i7++;
                }
                return;
            }
            i10 = i12;
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: D */
    public final void mo3799D(double d7, float[] fArr) {
        double[] dArr = this.f8197m;
        double[] dArr2 = this.f8195k;
        int length = dArr2.length;
        double[][] dArr3 = this.f8196l;
        int i7 = 0;
        int length2 = dArr3[0].length;
        double d8 = dArr2[0];
        if (d7 <= d8) {
            mo3801G(d8, dArr);
            for (int i8 = 0; i8 < length2; i8++) {
                fArr[i8] = (float) (((d7 - dArr2[0]) * dArr[i8]) + dArr3[0][i8]);
            }
            return;
        }
        int i9 = length - 1;
        double d9 = dArr2[i9];
        if (d7 >= d9) {
            mo3801G(d9, dArr);
            while (i7 < length2) {
                fArr[i7] = (float) (((d7 - dArr2[i9]) * dArr[i7]) + dArr3[i9][i7]);
                i7++;
            }
            return;
        }
        int i10 = 0;
        while (i10 < length - 1) {
            if (d7 == dArr2[i10]) {
                for (int i11 = 0; i11 < length2; i11++) {
                    fArr[i11] = (float) dArr3[i10][i11];
                }
            }
            int i12 = i10 + 1;
            double d10 = dArr2[i12];
            if (d7 < d10) {
                double d11 = dArr2[i10];
                double d12 = (d7 - d11) / (d10 - d11);
                while (i7 < length2) {
                    fArr[i7] = (float) ((dArr3[i12][i7] * d12) + ((1.0d - d12) * dArr3[i10][i7]));
                    i7++;
                }
                return;
            }
            i10 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v6 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p121p1.AbstractC1593j
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double mo3800F(double r9) {
        /*
            r8 = this;
            double[] r0 = r8.f8195k
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r9 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r5 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r5 < 0) goto L15
            goto La
        L15:
            r3 = r2
        L16:
            int r4 = r1 + (-1)
            if (r3 >= r4) goto L34
            int r4 = r3 + 1
            r5 = r0[r4]
            int r7 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r7 > 0) goto L32
            r9 = r0[r3]
            double r5 = r5 - r9
            double[][] r9 = r8.f8196l
            r10 = r9[r3]
            r0 = r10[r2]
            r9 = r9[r4]
            r2 = r9[r2]
            double r2 = r2 - r0
            double r2 = r2 / r5
            return r2
        L32:
            r3 = r4
            goto L16
        L34:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p171w1.C2071g.mo3800F(double):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r5
  0x000f: PHI (r5v6 double) = (r5v0 double), (r5v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p121p1.AbstractC1593j
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo3801G(double r12, double[] r14) {
        /*
            r11 = this;
            double[] r0 = r11.f8195k
            int r1 = r0.length
            double[][] r2 = r11.f8196l
            r3 = 0
            r4 = r2[r3]
            int r4 = r4.length
            r5 = r0[r3]
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 > 0) goto L11
        Lf:
            r12 = r5
            goto L1a
        L11:
            int r5 = r1 + (-1)
            r5 = r0[r5]
            int r7 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r7 < 0) goto L1a
            goto Lf
        L1a:
            r5 = r3
        L1b:
            int r6 = r1 + (-1)
            if (r5 >= r6) goto L3d
            int r6 = r5 + 1
            r7 = r0[r6]
            int r9 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r9 > 0) goto L3b
            r12 = r0[r5]
            double r7 = r7 - r12
        L2a:
            if (r3 >= r4) goto L3d
            r12 = r2[r5]
            r0 = r12[r3]
            r12 = r2[r6]
            r9 = r12[r3]
            double r9 = r9 - r0
            double r9 = r9 / r7
            r14[r3] = r9
            int r3 = r3 + 1
            goto L2a
        L3b:
            r5 = r6
            goto L1b
        L3d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p171w1.C2071g.mo3801G(double, double[]):void");
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: K */
    public final double[] mo3802K() {
        return this.f8195k;
    }
}

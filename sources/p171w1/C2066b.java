package p171w1;

import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.b */
/* loaded from: classes.dex */
public final class C2066b extends AbstractC1593j {

    /* renamed from: k */
    public final double[] f8174k;

    /* renamed from: l */
    public final C2065a[] f8175l;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, w1.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2066b(int[] r33, double[] r34, double[][] r35) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p171w1.C2066b.<init>(int[], double[], double[][]):void");
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: B */
    public final double mo3797B(double d7) {
        C2065a[] c2065aArr = this.f8175l;
        C2065a c2065a = c2065aArr[0];
        double d8 = c2065a.f8158c;
        if (d7 < d8) {
            double d9 = d7 - d8;
            if (c2065a.f8173r) {
                return (d9 * c2065aArr[0].f8167l) + c2065a.m4617c(d8);
            }
            c2065a.m4621g(d8);
            return (c2065aArr[0].m4615a() * d9) + c2065aArr[0].m4619e();
        }
        if (d7 > c2065aArr[c2065aArr.length - 1].f8159d) {
            double d10 = c2065aArr[c2065aArr.length - 1].f8159d;
            double d11 = d7 - d10;
            int length = c2065aArr.length - 1;
            return (d11 * c2065aArr[length].f8167l) + c2065aArr[length].m4617c(d10);
        }
        for (int i7 = 0; i7 < c2065aArr.length; i7++) {
            C2065a c2065a2 = c2065aArr[i7];
            if (d7 <= c2065a2.f8159d) {
                if (c2065a2.f8173r) {
                    return c2065a2.m4617c(d7);
                }
                c2065a2.m4621g(d7);
                return c2065aArr[i7].m4619e();
            }
        }
        return Double.NaN;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: C */
    public final void mo3798C(double d7, double[] dArr) {
        C2065a[] c2065aArr = this.f8175l;
        C2065a c2065a = c2065aArr[0];
        double d8 = c2065a.f8158c;
        if (d7 < d8) {
            double d9 = d7 - d8;
            if (c2065a.f8173r) {
                double dM4617c = c2065a.m4617c(d8);
                C2065a c2065a2 = c2065aArr[0];
                dArr[0] = (c2065a2.f8167l * d9) + dM4617c;
                dArr[1] = (d9 * c2065aArr[0].f8168m) + c2065a2.m4618d(d8);
                return;
            }
            c2065a.m4621g(d8);
            dArr[0] = (c2065aArr[0].m4615a() * d9) + c2065aArr[0].m4619e();
            dArr[1] = (c2065aArr[0].m4616b() * d9) + c2065aArr[0].m4620f();
            return;
        }
        if (d7 <= c2065aArr[c2065aArr.length - 1].f8159d) {
            for (int i7 = 0; i7 < c2065aArr.length; i7++) {
                C2065a c2065a3 = c2065aArr[i7];
                if (d7 <= c2065a3.f8159d) {
                    if (c2065a3.f8173r) {
                        dArr[0] = c2065a3.m4617c(d7);
                        dArr[1] = c2065aArr[i7].m4618d(d7);
                        return;
                    } else {
                        c2065a3.m4621g(d7);
                        dArr[0] = c2065aArr[i7].m4619e();
                        dArr[1] = c2065aArr[i7].m4620f();
                        return;
                    }
                }
            }
            return;
        }
        double d10 = c2065aArr[c2065aArr.length - 1].f8159d;
        double d11 = d7 - d10;
        int length = c2065aArr.length - 1;
        C2065a c2065a4 = c2065aArr[length];
        if (c2065a4.f8173r) {
            double dM4617c2 = c2065a4.m4617c(d10);
            C2065a c2065a5 = c2065aArr[length];
            dArr[0] = (c2065a5.f8167l * d11) + dM4617c2;
            dArr[1] = (d11 * c2065aArr[length].f8168m) + c2065a5.m4618d(d10);
            return;
        }
        c2065a4.m4621g(d7);
        dArr[0] = (c2065aArr[length].m4615a() * d11) + c2065aArr[length].m4619e();
        dArr[1] = (c2065aArr[length].m4616b() * d11) + c2065aArr[length].m4620f();
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: D */
    public final void mo3799D(double d7, float[] fArr) {
        C2065a[] c2065aArr = this.f8175l;
        C2065a c2065a = c2065aArr[0];
        double d8 = c2065a.f8158c;
        if (d7 < d8) {
            double d9 = d7 - d8;
            if (c2065a.f8173r) {
                double dM4617c = c2065a.m4617c(d8);
                C2065a c2065a2 = c2065aArr[0];
                fArr[0] = (float) ((c2065a2.f8167l * d9) + dM4617c);
                fArr[1] = (float) ((d9 * c2065aArr[0].f8168m) + c2065a2.m4618d(d8));
                return;
            }
            c2065a.m4621g(d8);
            fArr[0] = (float) ((c2065aArr[0].m4615a() * d9) + c2065aArr[0].m4619e());
            fArr[1] = (float) ((c2065aArr[0].m4616b() * d9) + c2065aArr[0].m4620f());
            return;
        }
        if (d7 <= c2065aArr[c2065aArr.length - 1].f8159d) {
            for (int i7 = 0; i7 < c2065aArr.length; i7++) {
                C2065a c2065a3 = c2065aArr[i7];
                if (d7 <= c2065a3.f8159d) {
                    if (c2065a3.f8173r) {
                        fArr[0] = (float) c2065a3.m4617c(d7);
                        fArr[1] = (float) c2065aArr[i7].m4618d(d7);
                        return;
                    } else {
                        c2065a3.m4621g(d7);
                        fArr[0] = (float) c2065aArr[i7].m4619e();
                        fArr[1] = (float) c2065aArr[i7].m4620f();
                        return;
                    }
                }
            }
            return;
        }
        double d10 = c2065aArr[c2065aArr.length - 1].f8159d;
        double d11 = d7 - d10;
        int length = c2065aArr.length - 1;
        C2065a c2065a4 = c2065aArr[length];
        if (!c2065a4.f8173r) {
            c2065a4.m4621g(d7);
            fArr[0] = (float) c2065aArr[length].m4619e();
            fArr[1] = (float) c2065aArr[length].m4620f();
        } else {
            double dM4617c2 = c2065a4.m4617c(d10);
            C2065a c2065a5 = c2065aArr[length];
            fArr[0] = (float) ((c2065a5.f8167l * d11) + dM4617c2);
            fArr[1] = (float) ((d11 * c2065aArr[length].f8168m) + c2065a5.m4618d(d10));
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: F */
    public final double mo3800F(double d7) {
        C2065a[] c2065aArr = this.f8175l;
        double d8 = c2065aArr[0].f8158c;
        if (d7 < d8) {
            d7 = d8;
        }
        if (d7 > c2065aArr[c2065aArr.length - 1].f8159d) {
            d7 = c2065aArr[c2065aArr.length - 1].f8159d;
        }
        for (int i7 = 0; i7 < c2065aArr.length; i7++) {
            C2065a c2065a = c2065aArr[i7];
            if (d7 <= c2065a.f8159d) {
                if (c2065a.f8173r) {
                    return c2065a.f8167l;
                }
                c2065a.m4621g(d7);
                return c2065aArr[i7].m4615a();
            }
        }
        return Double.NaN;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: G */
    public final void mo3801G(double d7, double[] dArr) {
        C2065a[] c2065aArr = this.f8175l;
        double d8 = c2065aArr[0].f8158c;
        if (d7 < d8) {
            d7 = d8;
        } else if (d7 > c2065aArr[c2065aArr.length - 1].f8159d) {
            d7 = c2065aArr[c2065aArr.length - 1].f8159d;
        }
        for (int i7 = 0; i7 < c2065aArr.length; i7++) {
            C2065a c2065a = c2065aArr[i7];
            if (d7 <= c2065a.f8159d) {
                if (c2065a.f8173r) {
                    dArr[0] = c2065a.f8167l;
                    dArr[1] = c2065a.f8168m;
                    return;
                } else {
                    c2065a.m4621g(d7);
                    dArr[0] = c2065aArr[i7].m4615a();
                    dArr[1] = c2065aArr[i7].m4616b();
                    return;
                }
            }
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: K */
    public final double[] mo3802K() {
        return this.f8174k;
    }
}

package p171w1;

import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w1.c */
/* loaded from: classes.dex */
public final class C2067c extends AbstractC1593j {

    /* renamed from: k */
    public double f8176k;

    /* renamed from: l */
    public double[] f8177l;

    @Override // p121p1.AbstractC1593j
    /* renamed from: B */
    public final double mo3797B(double d7) {
        return this.f8177l[0];
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: C */
    public final void mo3798C(double d7, double[] dArr) {
        double[] dArr2 = this.f8177l;
        System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: D */
    public final void mo3799D(double d7, float[] fArr) {
        int i7 = 0;
        while (true) {
            double[] dArr = this.f8177l;
            if (i7 >= dArr.length) {
                return;
            }
            fArr[i7] = (float) dArr[i7];
            i7++;
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: F */
    public final double mo3800F(double d7) {
        return 0.0d;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: G */
    public final void mo3801G(double d7, double[] dArr) {
        for (int i7 = 0; i7 < this.f8177l.length; i7++) {
            dArr[i7] = 0.0d;
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: K */
    public final double[] mo3802K() {
        return new double[]{this.f8176k};
    }
}

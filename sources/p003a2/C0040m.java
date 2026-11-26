package p003a2;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import p000a.AbstractC0000a;
import p027d2.C0697a;
import p121p1.AbstractC1593j;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.m */
/* loaded from: classes.dex */
public final class C0040m extends AbstractC0043p {

    /* renamed from: g */
    public String f76g;

    /* renamed from: h */
    public SparseArray f77h;

    /* renamed from: i */
    public SparseArray f78i;

    /* renamed from: j */
    public float[] f79j;

    /* renamed from: k */
    public float[] f80k;

    @Override // p003a2.AbstractC0043p
    /* renamed from: b */
    public final boolean mo123b(float f7, long j7, View view, C2069e c2069e) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f82a.mo3799D(f7, this.f79j);
        float[] fArr = this.f79j;
        float f8 = fArr[fArr.length - 2];
        float f9 = fArr[fArr.length - 1];
        long j8 = j7 - this.f86e;
        if (Float.isNaN(this.f87f)) {
            float fM4627c = c2069e.m4627c(view, this.f76g);
            this.f87f = fM4627c;
            if (Float.isNaN(fM4627c)) {
                this.f87f = 0.0f;
            }
        }
        this.f87f = (float) ((((j8 * 1.0E-9d) * f8) + this.f87f) % 1.0d);
        this.f86e = j7;
        float fSin = (float) Math.sin(r15 * 6.2831855f);
        this.f85d = false;
        int i7 = 0;
        while (true) {
            float[] fArr2 = this.f80k;
            if (i7 >= fArr2.length) {
                break;
            }
            boolean z6 = this.f85d;
            float f10 = this.f79j[i7];
            this.f85d = z6 | (((double) f10) != 0.0d);
            fArr2[i7] = (f10 * fSin) + f9;
            i7++;
        }
        AbstractC0000a.m27n0((C0697a) this.f77h.valueAt(0), view, this.f80k);
        if (f8 != 0.0f) {
            this.f85d = true;
        }
        return this.f85d;
    }

    @Override // p003a2.AbstractC0043p
    /* renamed from: c */
    public final void mo124c(int i7) {
        SparseArray sparseArray = this.f77h;
        int size = sparseArray.size();
        int iM2241c = ((C0697a) sparseArray.valueAt(0)).m2241c();
        double[] dArr = new double[size];
        int i8 = iM2241c + 2;
        this.f79j = new float[i8];
        this.f80k = new float[iM2241c];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i8);
        for (int i9 = 0; i9 < size; i9++) {
            int iKeyAt = sparseArray.keyAt(i9);
            C0697a c0697a = (C0697a) sparseArray.valueAt(i9);
            float[] fArr = (float[]) this.f78i.valueAt(i9);
            dArr[i9] = iKeyAt * 0.01d;
            c0697a.m2240b(this.f79j);
            int i10 = 0;
            while (true) {
                if (i10 < this.f79j.length) {
                    dArr2[i9][i10] = r10[i10];
                    i10++;
                }
            }
            double[] dArr3 = dArr2[i9];
            dArr3[iM2241c] = fArr[0];
            dArr3[iM2241c + 1] = fArr[1];
        }
        this.f82a = AbstractC1593j.m3790t(i7, dArr, dArr2);
    }
}

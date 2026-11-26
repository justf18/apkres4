package p003a2;

import android.util.SparseArray;
import android.view.View;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import p000a.AbstractC0000a;
import p027d2.C0697a;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.h */
/* loaded from: classes.dex */
public final class C0035h extends AbstractC0038k {

    /* renamed from: f */
    public SparseArray f67f;

    /* renamed from: g */
    public float[] f68g;

    @Override // p003a2.AbstractC0038k
    /* renamed from: b */
    public final void mo120b(int i7, float f7) {
        throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
    }

    @Override // p003a2.AbstractC0038k
    /* renamed from: c */
    public final void mo119c(View view, float f7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f70a.mo3799D(f7, this.f68g);
        AbstractC0000a.m27n0((C0697a) this.f67f.valueAt(0), view, this.f68g);
    }

    @Override // p003a2.AbstractC0038k
    /* renamed from: d */
    public final void mo121d(int i7) {
        SparseArray sparseArray = this.f67f;
        int size = sparseArray.size();
        int iM2241c = ((C0697a) sparseArray.valueAt(0)).m2241c();
        double[] dArr = new double[size];
        this.f68g = new float[iM2241c];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iM2241c);
        for (int i8 = 0; i8 < size; i8++) {
            int iKeyAt = sparseArray.keyAt(i8);
            C0697a c0697a = (C0697a) sparseArray.valueAt(i8);
            dArr[i8] = iKeyAt * 0.01d;
            c0697a.m2240b(this.f68g);
            int i9 = 0;
            while (true) {
                if (i9 < this.f68g.length) {
                    dArr2[i8][i9] = r7[i9];
                    i9++;
                }
            }
        }
        this.f70a = AbstractC1593j.m3790t(i7, dArr, dArr2);
    }
}

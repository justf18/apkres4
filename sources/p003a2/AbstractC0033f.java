package p003a2;

import android.view.View;
import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0241u;
import androidx.recyclerview.widget.C0385p;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import p121p1.AbstractC1593j;
import p171w1.C2070f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.f */
/* loaded from: classes.dex */
public abstract class AbstractC0033f {

    /* renamed from: a */
    public C2070f f63a;

    /* renamed from: b */
    public String f64b;

    /* renamed from: c */
    public final ArrayList f65c = new ArrayList();

    /* renamed from: c */
    public static AbstractC0033f m115c(String str) {
        if (str.startsWith("CUSTOM")) {
            C0030c c0030c = new C0030c();
            c0030c.f61d = new float[1];
            return c0030c;
        }
        switch (str) {
            case "rotationX":
                return new C0029b(3);
            case "rotationY":
                return new C0029b(4);
            case "translationX":
                return new C0029b(7);
            case "translationY":
                return new C0029b(8);
            case "translationZ":
                return new C0029b(9);
            case "progress":
                C0032e c0032e = new C0032e();
                c0032e.f62d = false;
                return c0032e;
            case "scaleX":
                return new C0029b(5);
            case "scaleY":
                return new C0029b(6);
            case "waveVariesBy":
                return new C0029b(0);
            case "rotation":
                return new C0029b(2);
            case "elevation":
                return new C0029b(1);
            case "transitionPathRotate":
                return new C0031d();
            case "alpha":
                return new C0029b(0);
            case "waveOffset":
                return new C0029b(0);
            default:
                return null;
        }
    }

    /* renamed from: a */
    public final float m116a(float f7) {
        C2070f c2070f = this.f63a;
        AbstractC1593j abstractC1593j = c2070f.f8192g;
        if (abstractC1593j != null) {
            abstractC1593j.mo3798C(f7, c2070f.f8193h);
        } else {
            double[] dArr = c2070f.f8193h;
            dArr[0] = c2070f.f8190e[0];
            dArr[1] = c2070f.f8191f[0];
            dArr[2] = c2070f.f8187b[0];
        }
        double[] dArr2 = c2070f.f8193h;
        return (float) ((c2070f.f8186a.m855I(f7, dArr2[1]) * c2070f.f8193h[2]) + dArr2[0]);
    }

    /* renamed from: b */
    public final float m117b(float f7) {
        C2070f c2070f = this.f63a;
        C0241u c0241u = c2070f.f8186a;
        AbstractC1593j abstractC1593j = c2070f.f8192g;
        double d7 = 0.0d;
        if (abstractC1593j != null) {
            double d8 = f7;
            abstractC1593j.mo3801G(d8, c2070f.f8194i);
            c2070f.f8192g.mo3798C(d8, c2070f.f8193h);
        } else {
            double[] dArr = c2070f.f8194i;
            dArr[0] = 0.0d;
            dArr[1] = 0.0d;
            dArr[2] = 0.0d;
        }
        double d9 = f7;
        double dM855I = c0241u.m855I(d9, c2070f.f8193h[1]);
        double d10 = c2070f.f8193h[1];
        double d11 = c2070f.f8194i[1];
        double dM852F = c0241u.m852F(d9) + d10;
        if (d9 <= 0.0d) {
            d9 = 1.0E-5d;
        } else if (d9 >= 1.0d) {
            d9 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch((double[]) c0241u.f1450e, d9);
        if (iBinarySearch <= 0 && iBinarySearch != 0) {
            int i7 = -iBinarySearch;
            int i8 = i7 - 1;
            float[] fArr = (float[]) c0241u.f1449d;
            float f8 = fArr[i8];
            int i9 = i7 - 2;
            float f9 = fArr[i9];
            double[] dArr2 = (double[]) c0241u.f1450e;
            double d12 = dArr2[i8];
            double d13 = dArr2[i9];
            double d14 = (f8 - f9) / (d12 - d13);
            d7 = (f9 - (d14 * d13)) + (d9 * d14);
        }
        double dCos = Math.cos(6.283185307179586d * dM852F) * (d7 + d11) * 6.283185307179586d;
        double[] dArr3 = c2070f.f8194i;
        return (float) ((dCos * c2070f.f8193h[2]) + (dM855I * dArr3[2]) + dArr3[0]);
    }

    /* renamed from: d */
    public abstract void mo114d(View view, float f7);

    /* renamed from: e */
    public final void m118e() {
        int i7;
        ArrayList arrayList = this.f65c;
        int size = arrayList.size();
        if (size == 0) {
            return;
        }
        Collections.sort(arrayList, new C0385p(8));
        double[] dArr = new double[size];
        int i8 = 0;
        Class cls = Double.TYPE;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) cls, size, 3);
        C2070f c2070f = new C2070f();
        C0241u c0241u = new C0241u(13, false);
        c0241u.f1449d = new float[0];
        c0241u.f1450e = new double[0];
        c2070f.f8186a = c0241u;
        c2070f.f8187b = new float[size];
        c2070f.f8188c = new double[size];
        c2070f.f8189d = new float[size];
        c2070f.f8190e = new float[size];
        c2070f.f8191f = new float[size];
        float[] fArr = new float[size];
        this.f63a = c2070f;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        C2070f c2070f2 = this.f63a;
        float[] fArr2 = c2070f2.f8189d;
        C0241u c0241u2 = c2070f2.f8186a;
        double[] dArr3 = c2070f2.f8188c;
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, dArr3.length, 3);
        float[] fArr3 = c2070f2.f8187b;
        c2070f2.f8193h = new double[fArr3.length + 2];
        c2070f2.f8194i = new double[fArr3.length + 2];
        if (dArr3[0] > 0.0d) {
            c0241u2.m875k(0.0d, fArr2[0]);
        }
        int length = dArr3.length - 1;
        if (dArr3[length] < 1.0d) {
            c0241u2.m875k(1.0d, fArr2[length]);
        }
        for (int i9 = 0; i9 < dArr4.length; i9++) {
            double[] dArr5 = dArr4[i9];
            dArr5[0] = c2070f2.f8190e[i9];
            dArr5[1] = c2070f2.f8191f[i9];
            dArr5[2] = fArr3[i9];
            c0241u2.m875k(dArr3[i9], fArr2[i9]);
        }
        int i10 = 0;
        double d7 = 0.0d;
        while (true) {
            if (i10 >= ((float[]) c0241u2.f1449d).length) {
                break;
            }
            d7 += r4[i10];
            i10++;
        }
        int i11 = 1;
        double d8 = 0.0d;
        while (true) {
            float[] fArr4 = (float[]) c0241u2.f1449d;
            if (i11 >= fArr4.length) {
                break;
            }
            int i12 = i11 - 1;
            float f7 = (fArr4[i12] + fArr4[i11]) / 2.0f;
            int i13 = i8;
            double[] dArr6 = (double[]) c0241u2.f1450e;
            d8 = ((dArr6[i11] - dArr6[i12]) * f7) + d8;
            i11++;
            i8 = i13;
        }
        int i14 = i8;
        int i15 = i14;
        while (true) {
            float[] fArr5 = (float[]) c0241u2.f1449d;
            if (i15 >= fArr5.length) {
                break;
            }
            fArr5[i15] = (float) (fArr5[i15] * (d7 / d8));
            i15++;
        }
        ((double[]) c0241u2.f1451f)[i14] = 0.0d;
        int i16 = 1;
        while (true) {
            float[] fArr6 = (float[]) c0241u2.f1449d;
            if (i16 >= fArr6.length) {
                break;
            }
            int i17 = i16 - 1;
            float f8 = (fArr6[i17] + fArr6[i16]) / 2.0f;
            double[] dArr7 = (double[]) c0241u2.f1450e;
            double d9 = dArr7[i16] - dArr7[i17];
            double[] dArr8 = (double[]) c0241u2.f1451f;
            dArr8[i16] = (d9 * f8) + dArr8[i17];
            i16++;
        }
        if (dArr3.length > 1) {
            i7 = i14;
            c2070f2.f8192g = AbstractC1593j.m3790t(i7, dArr3, dArr4);
        } else {
            i7 = i14;
            c2070f2.f8192g = null;
        }
        AbstractC1593j.m3790t(i7, dArr, dArr2);
    }

    public final String toString() {
        String str = this.f64b;
        new DecimalFormat("##.##");
        Iterator it = this.f65c.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        return str;
    }
}

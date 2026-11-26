package p015b5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import p000a.AbstractC0000a;
import p001a0.C0001a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.r */
/* loaded from: classes.dex */
public final class C0537r {

    /* renamed from: a */
    public final C0545z[] f2973a = new C0545z[4];

    /* renamed from: b */
    public final Matrix[] f2974b = new Matrix[4];

    /* renamed from: c */
    public final Matrix[] f2975c = new Matrix[4];

    /* renamed from: d */
    public final PointF f2976d = new PointF();

    /* renamed from: e */
    public final Path f2977e = new Path();

    /* renamed from: f */
    public final Path f2978f = new Path();

    /* renamed from: g */
    public final C0545z f2979g = new C0545z();

    /* renamed from: h */
    public final float[] f2980h = new float[2];

    /* renamed from: i */
    public final float[] f2981i = new float[2];

    /* renamed from: j */
    public final Path f2982j = new Path();

    /* renamed from: k */
    public final Path f2983k = new Path();

    /* renamed from: l */
    public final boolean f2984l = true;

    public C0537r() {
        for (int i7 = 0; i7 < 4; i7++) {
            this.f2973a[i7] = new C0545z();
            this.f2974b[i7] = new Matrix();
            this.f2975c[i7] = new Matrix();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* renamed from: a */
    public final void m1778a(C0535p c0535p, float f7, RectF rectF, C0001a c0001a, Path path) {
        Matrix[] matrixArr;
        float[] fArr;
        int i7;
        C0545z[] c0545zArr;
        boolean z6;
        Matrix[] matrixArr2;
        boolean z7;
        int i8;
        path.rewind();
        Path path2 = this.f2977e;
        path2.rewind();
        Path path3 = this.f2978f;
        path3.rewind();
        path3.addRect(rectF, Path.Direction.CW);
        int i9 = 0;
        while (true) {
            matrixArr = this.f2975c;
            fArr = this.f2980h;
            c0545zArr = this.f2973a;
            z6 = 0;
            matrixArr2 = this.f2974b;
            if (i9 >= 4) {
                break;
            }
            InterfaceC0521d interfaceC0521d = i9 != 1 ? i9 != 2 ? i9 != 3 ? c0535p.f2965f : c0535p.f2964e : c0535p.f2967h : c0535p.f2966g;
            AbstractC0000a abstractC0000a = i9 != 1 ? i9 != 2 ? i9 != 3 ? c0535p.f2961b : c0535p.f2960a : c0535p.f2963d : c0535p.f2962c;
            C0545z c0545z = c0545zArr[i9];
            abstractC0000a.getClass();
            abstractC0000a.mo74z(c0545z, f7, interfaceC0521d.mo1734a(rectF));
            int i10 = i9 + 1;
            float f8 = (i10 % 4) * 90;
            matrixArr2[i9].reset();
            PointF pointF = this.f2976d;
            if (i9 == 1) {
                i8 = i9;
                pointF.set(rectF.right, rectF.bottom);
            } else if (i9 == 2) {
                i8 = i9;
                pointF.set(rectF.left, rectF.bottom);
            } else if (i9 != 3) {
                i8 = i9;
                pointF.set(rectF.right, rectF.top);
            } else {
                i8 = i9;
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i8].setTranslate(pointF.x, pointF.y);
            matrixArr2[i8].preRotate(f8);
            C0545z c0545z2 = c0545zArr[i8];
            fArr[0] = c0545z2.f3005c;
            fArr[1] = c0545z2.f3006d;
            matrixArr2[i8].mapPoints(fArr);
            matrixArr[i8].reset();
            matrixArr[i8].setTranslate(fArr[0], fArr[1]);
            matrixArr[i8].preRotate(f8);
            i9 = i10;
        }
        char c7 = 1;
        int i11 = 0;
        for (i7 = 4; i11 < i7; i7 = 4) {
            C0545z c0545z3 = c0545zArr[i11];
            fArr[z6] = c0545z3.f3003a;
            fArr[c7] = c0545z3.f3004b;
            matrixArr2[i11].mapPoints(fArr);
            if (i11 == 0) {
                path.moveTo(fArr[z6], fArr[c7]);
            } else {
                path.lineTo(fArr[z6], fArr[c7]);
            }
            c0545zArr[i11].m1785c(matrixArr2[i11], path);
            if (c0001a != null) {
                C0545z c0545z4 = c0545zArr[i11];
                Matrix matrix = matrixArr2[i11];
                C0529j c0529j = (C0529j) c0001a.f9d;
                BitSet bitSet = c0529j.f2924f;
                c0545z4.getClass();
                bitSet.set(i11, z6);
                AbstractC0544y[] abstractC0544yArr = c0529j.f2922d;
                c0545z4.m1784b(c0545z4.f3008f);
                abstractC0544yArr[i11] = new C0538s(new ArrayList(c0545z4.f3010h), new Matrix(matrix));
            }
            int i12 = i11 + 1;
            int i13 = i12 % 4;
            C0545z c0545z5 = c0545zArr[i11];
            fArr[0] = c0545z5.f3005c;
            fArr[1] = c0545z5.f3006d;
            matrixArr2[i11].mapPoints(fArr);
            C0545z c0545z6 = c0545zArr[i13];
            float f9 = c0545z6.f3003a;
            float[] fArr2 = this.f2981i;
            fArr2[0] = f9;
            fArr2[1] = c0545z6.f3004b;
            matrixArr2[i13].mapPoints(fArr2);
            C0545z[] c0545zArr2 = c0545zArr;
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            C0545z c0545z7 = c0545zArr2[i11];
            fArr[0] = c0545z7.f3005c;
            fArr[1] = c0545z7.f3006d;
            matrixArr2[i11].mapPoints(fArr);
            float fAbs = (i11 == 1 || i11 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            C0545z c0545z8 = this.f2979g;
            c0545z8.m1787e(0.0f, 0.0f, 270.0f, 0.0f);
            C0525f c0525f = i11 != 1 ? i11 != 2 ? i11 != 3 ? c0535p.f2969j : c0535p.f2968i : c0535p.f2971l : c0535p.f2970k;
            c0525f.mo1732i(fMax, fAbs, f7, c0545z8);
            Path path4 = this.f2982j;
            path4.reset();
            c0545z8.m1785c(matrixArr[i11], path4);
            if (this.f2984l && (c0525f.mo1745h() || m1779b(path4, i11) || m1779b(path4, i13))) {
                path4.op(path4, path3, Path.Op.DIFFERENCE);
                fArr[0] = c0545z8.f3003a;
                c7 = 1;
                fArr[1] = c0545z8.f3004b;
                matrixArr[i11].mapPoints(fArr);
                path2.moveTo(fArr[0], fArr[1]);
                c0545z8.m1785c(matrixArr[i11], path2);
            } else {
                c7 = 1;
                c0545z8.m1785c(matrixArr[i11], path);
            }
            if (c0001a != null) {
                Matrix matrix2 = matrixArr[i11];
                C0529j c0529j2 = (C0529j) c0001a.f9d;
                z7 = false;
                c0529j2.f2924f.set(i11 + 4, false);
                AbstractC0544y[] abstractC0544yArr2 = c0529j2.f2923e;
                c0545z8.m1784b(c0545z8.f3008f);
                abstractC0544yArr2[i11] = new C0538s(new ArrayList(c0545z8.f3010h), new Matrix(matrix2));
            } else {
                z7 = false;
            }
            z6 = z7;
            c0545zArr = c0545zArr2;
            i11 = i12;
        }
        path.close();
        path2.close();
        if (path2.isEmpty()) {
            return;
        }
        path.op(path2, Path.Op.UNION);
    }

    /* renamed from: b */
    public final boolean m1779b(Path path, int i7) {
        Path path2 = this.f2983k;
        path2.reset();
        this.f2973a[i7].m1785c(this.f2974b[i7], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }
}

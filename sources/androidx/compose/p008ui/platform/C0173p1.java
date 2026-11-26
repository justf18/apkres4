package androidx.compose.p008ui.platform;

import android.graphics.Matrix;
import p120p0.AbstractC1579l;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.p1 */
/* loaded from: classes.dex */
public final class C0173p1 {

    /* renamed from: a */
    public final AbstractC2327i f869a;

    /* renamed from: b */
    public Matrix f870b;

    /* renamed from: c */
    public Matrix f871c;

    /* renamed from: d */
    public float[] f872d;

    /* renamed from: e */
    public float[] f873e;

    /* renamed from: f */
    public boolean f874f = true;

    /* renamed from: g */
    public boolean f875g = true;

    /* renamed from: h */
    public boolean f876h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C0173p1(InterfaceC2212e interfaceC2212e) {
        this.f869a = (AbstractC2327i) interfaceC2212e;
    }

    /* renamed from: a */
    public final float[] m615a(Object obj) {
        float[] fArrM3740d = this.f873e;
        if (fArrM3740d == null) {
            fArrM3740d = AbstractC1579l.m3740d();
            this.f873e = fArrM3740d;
        }
        if (this.f875g) {
            this.f876h = AbstractC0148j0.m456e(m616b(obj), fArrM3740d);
            this.f875g = false;
        }
        if (this.f876h) {
            return fArrM3740d;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [y5.e, z5.i] */
    /* renamed from: b */
    public final float[] m616b(Object obj) {
        float[] fArrM3740d = this.f872d;
        if (fArrM3740d == null) {
            fArrM3740d = AbstractC1579l.m3740d();
            this.f872d = fArrM3740d;
        }
        if (!this.f874f) {
            return fArrM3740d;
        }
        Matrix matrix = this.f870b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f870b = matrix;
        }
        this.f869a.invoke(obj, matrix);
        Matrix matrix2 = this.f871c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC1579l.m3745i(fArrM3740d, matrix);
            this.f870b = matrix2;
            this.f871c = matrix;
        }
        this.f874f = false;
        return fArrM3740d;
    }

    /* renamed from: c */
    public final void m617c() {
        this.f874f = true;
        this.f875g = true;
    }
}

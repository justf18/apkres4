package p137r3;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;
import p010b0.C0409a;
import p090l2.C1356f;
import p126q.C1659f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r3.l */
/* loaded from: classes.dex */
public final class C1756l {

    /* renamed from: p */
    public static final Matrix f7496p = new Matrix();

    /* renamed from: a */
    public final Path f7497a;

    /* renamed from: b */
    public final Path f7498b;

    /* renamed from: c */
    public final Matrix f7499c;

    /* renamed from: d */
    public Paint f7500d;

    /* renamed from: e */
    public Paint f7501e;

    /* renamed from: f */
    public PathMeasure f7502f;

    /* renamed from: g */
    public final C1753i f7503g;

    /* renamed from: h */
    public float f7504h;

    /* renamed from: i */
    public float f7505i;

    /* renamed from: j */
    public float f7506j;

    /* renamed from: k */
    public float f7507k;

    /* renamed from: l */
    public int f7508l;

    /* renamed from: m */
    public String f7509m;

    /* renamed from: n */
    public Boolean f7510n;

    /* renamed from: o */
    public final C1659f f7511o;

    public C1756l() {
        this.f7499c = new Matrix();
        this.f7504h = 0.0f;
        this.f7505i = 0.0f;
        this.f7506j = 0.0f;
        this.f7507k = 0.0f;
        this.f7508l = 255;
        this.f7509m = null;
        this.f7510n = null;
        this.f7511o = new C1659f(0);
        this.f7503g = new C1753i();
        this.f7497a = new Path();
        this.f7498b = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m4049a(C1753i c1753i, Matrix matrix, Canvas canvas, int i7, int i8) {
        int i9;
        float f7;
        int i10;
        float f8;
        Matrix matrix2 = c1753i.f7482a;
        ArrayList arrayList = c1753i.f7483b;
        matrix2.set(matrix);
        Matrix matrix3 = c1753i.f7482a;
        matrix3.preConcat(c1753i.f7491j);
        canvas.save();
        char c7 = 0;
        int i11 = 0;
        while (i11 < arrayList.size()) {
            AbstractC1754j abstractC1754j = (AbstractC1754j) arrayList.get(i11);
            if (abstractC1754j instanceof C1753i) {
                m4049a((C1753i) abstractC1754j, matrix3, canvas, i7, i8);
            } else if (abstractC1754j instanceof AbstractC1755k) {
                AbstractC1755k abstractC1755k = (AbstractC1755k) abstractC1754j;
                float f9 = i7 / this.f7506j;
                float f10 = i8 / this.f7507k;
                float fMin = Math.min(f9, f10);
                Matrix matrix4 = this.f7499c;
                matrix4.set(matrix3);
                matrix4.postScale(f9, f10);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float fHypot = (float) Math.hypot(fArr[c7], fArr[1]);
                boolean z6 = c7;
                i9 = i11;
                float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f11 = (fArr[z6 ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float fMax = Math.max(fHypot, fHypot2);
                float fAbs = fMax > 0.0f ? Math.abs(f11) / fMax : 0.0f;
                if (fAbs != 0.0f) {
                    Path path = this.f7497a;
                    path.reset();
                    C1356f[] c1356fArr = abstractC1755k.f7493a;
                    if (c1356fArr != null) {
                        C1356f.m3337b(c1356fArr, path);
                    }
                    Path path2 = this.f7498b;
                    path2.reset();
                    if (abstractC1755k instanceof C1751g) {
                        path2.setFillType(abstractC1755k.f7495c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        path2.addPath(path, matrix4);
                        canvas.clipPath(path2);
                    } else {
                        C1752h c1752h = (C1752h) abstractC1755k;
                        float f12 = c1752h.f7476i;
                        if (f12 != 0.0f || c1752h.f7477j != 1.0f) {
                            float f13 = c1752h.f7478k;
                            float f14 = (f12 + f13) % 1.0f;
                            float f15 = (c1752h.f7477j + f13) % 1.0f;
                            if (this.f7502f == null) {
                                this.f7502f = new PathMeasure();
                            }
                            this.f7502f.setPath(path, z6);
                            float length = this.f7502f.getLength();
                            float f16 = f14 * length;
                            float f17 = f15 * length;
                            path.reset();
                            if (f16 > f17) {
                                this.f7502f.getSegment(f16, length, path, true);
                                f7 = 0.0f;
                                this.f7502f.getSegment(0.0f, f17, path, true);
                            } else {
                                f7 = 0.0f;
                                this.f7502f.getSegment(f16, f17, path, true);
                            }
                            path.rLineTo(f7, f7);
                        }
                        path2.addPath(path, matrix4);
                        C0409a c0409a = c1752h.f7473f;
                        if (((Shader) c0409a.f2315b) == null && c0409a.f2314a == 0) {
                            f8 = 255.0f;
                            i10 = 16777215;
                        } else {
                            if (this.f7501e == null) {
                                i10 = 16777215;
                                Paint paint = new Paint(1);
                                this.f7501e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            } else {
                                i10 = 16777215;
                            }
                            Paint paint2 = this.f7501e;
                            Shader shader = (Shader) c0409a.f2315b;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(c1752h.f7475h * 255.0f));
                                f8 = 255.0f;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(255);
                                int i12 = c0409a.f2314a;
                                float f18 = c1752h.f7475h;
                                PorterDuff.Mode mode = C1759o.f7525l;
                                f8 = 255.0f;
                                paint2.setColor((i12 & i10) | (((int) (Color.alpha(i12) * f18)) << 24));
                            }
                            paint2.setColorFilter(null);
                            path2.setFillType(c1752h.f7495c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(path2, paint2);
                        }
                        C0409a c0409a2 = c1752h.f7471d;
                        if (((Shader) c0409a2.f2315b) != null || c0409a2.f2314a != 0) {
                            if (this.f7500d == null) {
                                Paint paint3 = new Paint(1);
                                this.f7500d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.f7500d;
                            Paint.Join join = c1752h.f7480m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = c1752h.f7479l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(c1752h.f7481n);
                            Shader shader2 = (Shader) c0409a2.f2315b;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(c1752h.f7474g * f8));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(255);
                                int i13 = c0409a2.f2314a;
                                float f19 = c1752h.f7474g;
                                PorterDuff.Mode mode2 = C1759o.f7525l;
                                paint4.setColor((i13 & i10) | (((int) (Color.alpha(i13) * f19)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(c1752h.f7472e * fMin * fAbs);
                            canvas.drawPath(path2, paint4);
                        }
                    }
                }
                i11 = i9 + 1;
                c7 = 0;
            }
            i9 = i11;
            i11 = i9 + 1;
            c7 = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.f7508l;
    }

    public void setAlpha(float f7) {
        setRootAlpha((int) (f7 * 255.0f));
    }

    public void setRootAlpha(int i7) {
        this.f7508l = i7;
    }

    public C1756l(C1756l c1756l) {
        this.f7499c = new Matrix();
        this.f7504h = 0.0f;
        this.f7505i = 0.0f;
        this.f7506j = 0.0f;
        this.f7507k = 0.0f;
        this.f7508l = 255;
        this.f7509m = null;
        this.f7510n = null;
        C1659f c1659f = new C1659f(0);
        this.f7511o = c1659f;
        this.f7503g = new C1753i(c1756l.f7503g, c1659f);
        this.f7497a = new Path(c1756l.f7497a);
        this.f7498b = new Path(c1756l.f7498b);
        this.f7504h = c1756l.f7504h;
        this.f7505i = c1756l.f7505i;
        this.f7506j = c1756l.f7506j;
        this.f7507k = c1756l.f7507k;
        this.f7508l = c1756l.f7508l;
        this.f7509m = c1756l.f7509m;
        String str = c1756l.f7509m;
        if (str != null) {
            c1659f.put(str, this);
        }
        this.f7510n = c1756l.f7510n;
    }
}

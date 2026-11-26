package p015b5;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.v */
/* loaded from: classes.dex */
public final class C0541v extends AbstractC0543x {

    /* renamed from: h */
    public static final RectF f2991h = new RectF();

    /* renamed from: b */
    public final float f2992b;

    /* renamed from: c */
    public final float f2993c;

    /* renamed from: d */
    public final float f2994d;

    /* renamed from: e */
    public final float f2995e;

    /* renamed from: f */
    public float f2996f;

    /* renamed from: g */
    public float f2997g;

    public C0541v(float f7, float f8, float f9, float f10) {
        this.f2992b = f7;
        this.f2993c = f8;
        this.f2994d = f9;
        this.f2995e = f10;
    }

    @Override // p015b5.AbstractC0543x
    /* renamed from: a */
    public final void mo1782a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f3000a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f7 = this.f2994d;
        float f8 = this.f2995e;
        RectF rectF = f2991h;
        rectF.set(this.f2992b, this.f2993c, f7, f8);
        path.arcTo(rectF, this.f2996f, this.f2997g, false);
        path.transform(matrix);
    }
}

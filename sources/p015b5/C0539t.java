package p015b5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p006a5.C0050a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.t */
/* loaded from: classes.dex */
public final class C0539t extends AbstractC0544y {

    /* renamed from: c */
    public final C0541v f2987c;

    public C0539t(C0541v c0541v) {
        this.f2987c = c0541v;
    }

    @Override // p015b5.AbstractC0544y
    /* renamed from: a */
    public final void mo1780a(Matrix matrix, C0050a c0050a, int i7, Canvas canvas) {
        float f7;
        C0541v c0541v = this.f2987c;
        float f8 = c0541v.f2996f;
        float f9 = c0541v.f2997g;
        RectF rectF = new RectF(c0541v.f2992b, c0541v.f2993c, c0541v.f2994d, c0541v.f2995e);
        Paint paint = c0050a.f104b;
        boolean z6 = f9 < 0.0f;
        Path path = c0050a.f109g;
        int[] iArr = C0050a.f101k;
        if (z6) {
            iArr[0] = 0;
            iArr[1] = c0050a.f108f;
            iArr[2] = c0050a.f107e;
            iArr[3] = c0050a.f106d;
            f7 = 0.0f;
        } else {
            path.rewind();
            f7 = 0.0f;
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f8, f9);
            path.close();
            float f10 = -i7;
            rectF.inset(f10, f10);
            iArr[0] = 0;
            iArr[1] = c0050a.f106d;
            iArr[2] = c0050a.f107e;
            iArr[3] = c0050a.f108f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= f7) {
            return;
        }
        float f11 = 1.0f - (i7 / fWidth);
        float[] fArr = C0050a.f102l;
        fArr[1] = f11;
        fArr[2] = ((1.0f - f11) / 2.0f) + f11;
        paint.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, iArr, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z6) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, c0050a.f110h);
        }
        canvas.drawArc(rectF, f8, f9, true, paint);
        canvas.restore();
    }
}

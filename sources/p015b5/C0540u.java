package p015b5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import p006a5.C0050a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.u */
/* loaded from: classes.dex */
public final class C0540u extends AbstractC0544y {

    /* renamed from: c */
    public final C0542w f2988c;

    /* renamed from: d */
    public final float f2989d;

    /* renamed from: e */
    public final float f2990e;

    public C0540u(C0542w c0542w, float f7, float f8) {
        this.f2988c = c0542w;
        this.f2989d = f7;
        this.f2990e = f8;
    }

    @Override // p015b5.AbstractC0544y
    /* renamed from: a */
    public final void mo1780a(Matrix matrix, C0050a c0050a, int i7, Canvas canvas) {
        C0542w c0542w = this.f2988c;
        float f7 = c0542w.f2999c;
        float f8 = this.f2990e;
        float f9 = c0542w.f2998b;
        float f10 = this.f2989d;
        RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(f7 - f8, f9 - f10), 0.0f);
        Matrix matrix2 = this.f3002a;
        matrix2.set(matrix);
        matrix2.preTranslate(f10, f8);
        matrix2.preRotate(m1781b());
        c0050a.getClass();
        rectF.bottom += i7;
        rectF.offset(0.0f, -i7);
        int i8 = c0050a.f108f;
        int[] iArr = C0050a.f99i;
        iArr[0] = i8;
        iArr[1] = c0050a.f107e;
        iArr[2] = c0050a.f106d;
        Paint paint = c0050a.f105c;
        float f11 = rectF.left;
        paint.setShader(new LinearGradient(f11, rectF.top, f11, rectF.bottom, iArr, C0050a.f100j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix2);
        canvas.drawRect(rectF, paint);
        canvas.restore();
    }

    /* renamed from: b */
    public final float m1781b() {
        C0542w c0542w = this.f2988c;
        return (float) Math.toDegrees(Math.atan((c0542w.f2999c - this.f2990e) / (c0542w.f2998b - this.f2989d)));
    }
}

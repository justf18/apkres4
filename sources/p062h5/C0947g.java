package p062h5;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import p015b5.C0529j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.g */
/* loaded from: classes.dex */
public final class C0947g extends C0529j {

    /* renamed from: B */
    public static final /* synthetic */ int f5409B = 0;

    /* renamed from: A */
    public C0946f f5410A;

    @Override // p015b5.C0529j
    /* renamed from: f */
    public final void mo1751f(Canvas canvas) {
        if (this.f5410A.f5408s.isEmpty()) {
            super.mo1751f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.f5410A.f5408s);
        } else {
            canvas.clipRect(this.f5410A.f5408s, Region.Op.DIFFERENCE);
        }
        super.mo1751f(canvas);
        canvas.restore();
    }

    @Override // p015b5.C0529j, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f5410A = new C0946f(this.f5410A);
        return this;
    }

    /* renamed from: w */
    public final void m2652w(float f7, float f8, float f9, float f10) {
        RectF rectF = this.f5410A.f5408s;
        if (f7 == rectF.left && f8 == rectF.top && f9 == rectF.right && f10 == rectF.bottom) {
            return;
        }
        rectF.set(f7, f8, f9, f10);
        invalidateSelf();
    }
}

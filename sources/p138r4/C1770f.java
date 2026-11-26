package p138r4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.f */
/* loaded from: classes.dex */
public final class C1770f extends Drawable {

    /* renamed from: a */
    public final Drawable f7624a;

    /* renamed from: b */
    public final Drawable f7625b;

    /* renamed from: c */
    public final float[] f7626c;

    /* renamed from: d */
    public float f7627d;

    public C1770f(Drawable drawable, Drawable drawable2) {
        this.f7624a = drawable.getConstantState().newDrawable().mutate();
        Drawable drawableMutate = drawable2.getConstantState().newDrawable().mutate();
        this.f7625b = drawableMutate;
        drawableMutate.setAlpha(0);
        this.f7626c = new float[2];
    }

    /* renamed from: a */
    public final void m4095a(float f7) {
        if (this.f7627d != f7) {
            this.f7627d = f7;
            float[] fArr = this.f7626c;
            AbstractC1769e0.m4080a(f7, fArr);
            this.f7624a.setAlpha((int) (fArr[0] * 255.0f));
            this.f7625b.setAlpha((int) (fArr[1] * 255.0f));
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.f7624a.draw(canvas);
        this.f7625b.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.f7624a.getIntrinsicHeight(), this.f7625b.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.f7624a.getIntrinsicWidth(), this.f7625b.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return Math.max(this.f7624a.getMinimumHeight(), this.f7625b.getMinimumHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return Math.max(this.f7624a.getMinimumWidth(), this.f7625b.getMinimumWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return this.f7624a.isStateful() || this.f7625b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        float f7 = this.f7627d;
        Drawable drawable = this.f7625b;
        Drawable drawable2 = this.f7624a;
        if (f7 <= 0.5f) {
            drawable2.setAlpha(i7);
            drawable.setAlpha(0);
        } else {
            drawable2.setAlpha(0);
            drawable.setAlpha(i7);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i7, int i8, int i9, int i10) {
        super.setBounds(i7, i8, i9, i10);
        this.f7624a.setBounds(i7, i8, i9, i10);
        this.f7625b.setBounds(i7, i8, i9, i10);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f7624a.setColorFilter(colorFilter);
        this.f7625b.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        return this.f7624a.setState(iArr) || this.f7625b.setState(iArr);
    }
}

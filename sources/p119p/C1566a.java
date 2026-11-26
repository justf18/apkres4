package p119p;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p.a */
/* loaded from: classes.dex */
public final class C1566a extends Drawable {

    /* renamed from: a */
    public float f6940a;

    /* renamed from: b */
    public final Paint f6941b;

    /* renamed from: c */
    public final RectF f6942c;

    /* renamed from: d */
    public final Rect f6943d;

    /* renamed from: e */
    public float f6944e;

    /* renamed from: h */
    public ColorStateList f6947h;

    /* renamed from: i */
    public PorterDuffColorFilter f6948i;

    /* renamed from: j */
    public ColorStateList f6949j;

    /* renamed from: f */
    public boolean f6945f = false;

    /* renamed from: g */
    public boolean f6946g = true;

    /* renamed from: k */
    public PorterDuff.Mode f6950k = PorterDuff.Mode.SRC_IN;

    public C1566a(ColorStateList colorStateList, float f7) {
        this.f6940a = f7;
        Paint paint = new Paint(5);
        this.f6941b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f6947h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f6947h.getDefaultColor()));
        this.f6942c = new RectF();
        this.f6943d = new Rect();
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m3712a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public final void m3713b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f7 = rect.left;
        float f8 = rect.top;
        float f9 = rect.right;
        float f10 = rect.bottom;
        RectF rectF = this.f6942c;
        rectF.set(f7, f8, f9, f10);
        Rect rect2 = this.f6943d;
        rect2.set(rect);
        if (this.f6945f) {
            rect2.inset((int) Math.ceil(AbstractC1567b.m3714a(this.f6944e, this.f6940a, this.f6946g)), (int) Math.ceil(AbstractC1567b.m3715b(this.f6944e, this.f6940a, this.f6946g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z6;
        PorterDuffColorFilter porterDuffColorFilter = this.f6948i;
        Paint paint = this.f6941b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z6 = false;
        } else {
            paint.setColorFilter(this.f6948i);
            z6 = true;
        }
        RectF rectF = this.f6942c;
        float f7 = this.f6940a;
        canvas.drawRoundRect(rectF, f7, f7, paint);
        if (z6) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f6943d, this.f6940a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f6949j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f6947h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m3713b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f6947h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f6941b;
        boolean z6 = colorForState != paint.getColor();
        if (z6) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f6949j;
        if (colorStateList2 == null || (mode = this.f6950k) == null) {
            return z6;
        }
        this.f6948i = m3712a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f6941b.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f6941b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f6949j = colorStateList;
        this.f6948i = m3712a(colorStateList, this.f6950k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f6950k = mode;
        this.f6948i = m3712a(this.f6949j, mode);
        invalidateSelf();
    }
}

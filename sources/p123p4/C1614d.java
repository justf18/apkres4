package p123p4;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import p015b5.AbstractC0536q;
import p015b5.C0535p;
import p015b5.C0537r;
import p015b5.InterfaceC0521d;
import p048g.AbstractC0836a;
import p090l2.AbstractC1351a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.d */
/* loaded from: classes.dex */
public final class C1614d extends Drawable {

    /* renamed from: b */
    public final Paint f7034b;

    /* renamed from: h */
    public float f7040h;

    /* renamed from: i */
    public int f7041i;

    /* renamed from: j */
    public int f7042j;

    /* renamed from: k */
    public int f7043k;

    /* renamed from: l */
    public int f7044l;

    /* renamed from: m */
    public int f7045m;

    /* renamed from: o */
    public C0535p f7047o;

    /* renamed from: p */
    public ColorStateList f7048p;

    /* renamed from: a */
    public final C0537r f7033a = AbstractC0536q.f2972a;

    /* renamed from: c */
    public final Path f7035c = new Path();

    /* renamed from: d */
    public final Rect f7036d = new Rect();

    /* renamed from: e */
    public final RectF f7037e = new RectF();

    /* renamed from: f */
    public final RectF f7038f = new RectF();

    /* renamed from: g */
    public final C1613c f7039g = new C1613c(this);

    /* renamed from: n */
    public boolean f7046n = true;

    public C1614d(C0535p c0535p) {
        this.f7047o = c0535p;
        Paint paint = new Paint(1);
        this.f7034b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z6 = this.f7046n;
        Rect rect = this.f7036d;
        Paint paint = this.f7034b;
        if (z6) {
            copyBounds(rect);
            float fHeight = this.f7040h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{AbstractC1351a.m3327c(this.f7041i, this.f7045m), AbstractC1351a.m3327c(this.f7042j, this.f7045m), AbstractC1351a.m3327c(AbstractC1351a.m3329e(this.f7042j, 0), this.f7045m), AbstractC1351a.m3327c(AbstractC1351a.m3329e(this.f7044l, 0), this.f7045m), AbstractC1351a.m3327c(this.f7044l, this.f7045m), AbstractC1351a.m3327c(this.f7043k, this.f7045m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f7046n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f7037e;
        rectF.set(rect);
        InterfaceC0521d interfaceC0521d = this.f7047o.f2964e;
        Rect bounds = getBounds();
        RectF rectF2 = this.f7038f;
        rectF2.set(bounds);
        float fMin = Math.min(interfaceC0521d.mo1734a(rectF2), rectF.width() / 2.0f);
        C0535p c0535p = this.f7047o;
        rectF2.set(getBounds());
        if (c0535p.m1775f(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f7039g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f7040h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        C0535p c0535p = this.f7047o;
        Rect bounds = getBounds();
        RectF rectF = this.f7038f;
        rectF.set(bounds);
        if (c0535p.m1775f(rectF)) {
            InterfaceC0521d interfaceC0521d = this.f7047o.f2964e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), interfaceC0521d.mo1734a(rectF));
            return;
        }
        Rect rect = this.f7036d;
        copyBounds(rect);
        RectF rectF2 = this.f7037e;
        rectF2.set(rect);
        C0535p c0535p2 = this.f7047o;
        C0537r c0537r = this.f7033a;
        Path path = this.f7035c;
        c0537r.m1778a(c0535p2, 1.0f, rectF2, null, path);
        AbstractC0836a.m2479a0(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        C0535p c0535p = this.f7047o;
        Rect bounds = getBounds();
        RectF rectF = this.f7038f;
        rectF.set(bounds);
        if (!c0535p.m1775f(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f7040h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f7048p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f7046n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f7048p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f7045m)) != this.f7045m) {
            this.f7046n = true;
            this.f7045m = colorForState;
        }
        if (this.f7046n) {
            invalidateSelf();
        }
        return this.f7046n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f7034b.setAlpha(i7);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f7034b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}

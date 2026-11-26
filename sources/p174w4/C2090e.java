package p174w4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.e */
/* loaded from: classes.dex */
public final class C2090e extends AbstractC2098m {

    /* renamed from: c */
    public int f8303c;

    /* renamed from: d */
    public float f8304d;

    /* renamed from: e */
    public float f8305e;

    /* renamed from: f */
    public float f8306f;

    public C2090e(C2093h c2093h) {
        super(c2093h);
        this.f8303c = 1;
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: a */
    public final void mo4642a(Canvas canvas, Rect rect, float f7) {
        float fWidth = rect.width() / m4648g();
        float fHeight = rect.height() / m4648g();
        C2093h c2093h = (C2093h) this.f8344a;
        float f8 = (c2093h.f8322g / 2.0f) + c2093h.f8323h;
        canvas.translate((f8 * fWidth) + rect.left, (f8 * fHeight) + rect.top);
        canvas.scale(fWidth, fHeight);
        canvas.rotate(-90.0f);
        float f9 = -f8;
        canvas.clipRect(f9, f9, f8, f8);
        this.f8303c = c2093h.f8324i == 0 ? 1 : -1;
        this.f8304d = c2093h.f8297a * f7;
        this.f8305e = c2093h.f8298b * f7;
        this.f8306f = (c2093h.f8322g - r9) / 2.0f;
        if ((this.f8345b.m4659d() && c2093h.f8301e == 2) || (this.f8345b.m4658c() && c2093h.f8302f == 1)) {
            this.f8306f = (((1.0f - f7) * c2093h.f8297a) / 2.0f) + this.f8306f;
        } else if ((this.f8345b.m4659d() && c2093h.f8301e == 1) || (this.f8345b.m4658c() && c2093h.f8302f == 2)) {
            this.f8306f -= ((1.0f - f7) * c2093h.f8297a) / 2.0f;
        }
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: b */
    public final void mo4643b(Canvas canvas, Paint paint, float f7, float f8, int i7) {
        if (f7 == f8) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        paint.setStrokeWidth(this.f8304d);
        float f9 = this.f8303c;
        float f10 = f7 * 360.0f * f9;
        float f11 = (f8 >= f7 ? f8 - f7 : (1.0f + f8) - f7) * 360.0f * f9;
        float f12 = this.f8306f;
        float f13 = -f12;
        canvas.drawArc(new RectF(f13, f13, f12, f12), f10, f11, false, paint);
        if (this.f8305e <= 0.0f || Math.abs(f11) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        m4647f(canvas, paint, this.f8304d, this.f8305e, f10);
        m4647f(canvas, paint, this.f8304d, this.f8305e, f10 + f11);
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: c */
    public final void mo4644c(Canvas canvas, Paint paint) {
        int iM2499m = AbstractC0836a.m2499m(((C2093h) this.f8344a).f8300d, this.f8345b.f8343l);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iM2499m);
        paint.setStrokeWidth(this.f8304d);
        float f7 = this.f8306f;
        float f8 = -f7;
        canvas.drawArc(new RectF(f8, f8, f7, f7), 0.0f, 360.0f, false, paint);
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: d */
    public final int mo4645d() {
        return m4648g();
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: e */
    public final int mo4646e() {
        return m4648g();
    }

    /* renamed from: f */
    public final void m4647f(Canvas canvas, Paint paint, float f7, float f8, float f9) {
        canvas.save();
        canvas.rotate(f9);
        float f10 = this.f8306f;
        float f11 = f7 / 2.0f;
        canvas.drawRoundRect(new RectF(f10 - f11, f8, f10 + f11, -f8), f8, f8, paint);
        canvas.restore();
    }

    /* renamed from: g */
    public final int m4648g() {
        AbstractC2089d abstractC2089d = this.f8344a;
        return (((C2093h) abstractC2089d).f8323h * 2) + ((C2093h) abstractC2089d).f8322g;
    }
}

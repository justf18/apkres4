package p174w4;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.p */
/* loaded from: classes.dex */
public final class C2101p extends AbstractC2098m {

    /* renamed from: c */
    public float f8351c;

    /* renamed from: d */
    public float f8352d;

    /* renamed from: e */
    public float f8353e;

    /* renamed from: f */
    public Path f8354f;

    public C2101p(C2105t c2105t) {
        super(c2105t);
        this.f8351c = 300.0f;
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: a */
    public final void mo4642a(Canvas canvas, Rect rect, float f7) {
        this.f8351c = rect.width();
        C2105t c2105t = (C2105t) this.f8344a;
        float f8 = c2105t.f8297a;
        canvas.translate((rect.width() / 2.0f) + rect.left, Math.max(0.0f, (rect.height() - c2105t.f8297a) / 2.0f) + (rect.height() / 2.0f) + rect.top);
        if (c2105t.f8377i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f8345b.m4659d() && c2105t.f8301e == 1) || (this.f8345b.m4658c() && c2105t.f8302f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f8345b.m4659d() || this.f8345b.m4658c()) {
            canvas.translate(0.0f, ((f7 - 1.0f) * c2105t.f8297a) / 2.0f);
        }
        float f9 = this.f8351c;
        canvas.clipRect((-f9) / 2.0f, (-f8) / 2.0f, f9 / 2.0f, f8 / 2.0f);
        this.f8352d = c2105t.f8297a * f7;
        this.f8353e = c2105t.f8298b * f7;
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: b */
    public final void mo4643b(Canvas canvas, Paint paint, float f7, float f8, int i7) {
        if (f7 == f8) {
            return;
        }
        float f9 = this.f8351c;
        float f10 = (-f9) / 2.0f;
        float f11 = ((f7 * f9) + f10) - (this.f8353e * 2.0f);
        float f12 = (f8 * f9) + f10;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i7);
        canvas.save();
        canvas.clipPath(this.f8354f);
        float f13 = this.f8352d;
        RectF rectF = new RectF(f11, (-f13) / 2.0f, f12, f13 / 2.0f);
        float f14 = this.f8353e;
        canvas.drawRoundRect(rectF, f14, f14, paint);
        canvas.restore();
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: c */
    public final void mo4644c(Canvas canvas, Paint paint) {
        int iM2499m = AbstractC0836a.m2499m(((C2105t) this.f8344a).f8300d, this.f8345b.f8343l);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iM2499m);
        Path path = new Path();
        this.f8354f = path;
        float f7 = this.f8351c;
        float f8 = this.f8352d;
        RectF rectF = new RectF((-f7) / 2.0f, (-f8) / 2.0f, f7 / 2.0f, f8 / 2.0f);
        float f9 = this.f8353e;
        path.addRoundRect(rectF, f9, f9, Path.Direction.CCW);
        canvas.drawPath(this.f8354f, paint);
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: d */
    public final int mo4645d() {
        return ((C2105t) this.f8344a).f8297a;
    }

    @Override // p174w4.AbstractC2098m
    /* renamed from: e */
    public final int mo4646e() {
        return -1;
    }
}

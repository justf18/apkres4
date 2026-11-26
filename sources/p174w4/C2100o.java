package p174w4;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.o */
/* loaded from: classes.dex */
public final class C2100o extends AbstractC2097l {

    /* renamed from: n */
    public final AbstractC2098m f8349n;

    /* renamed from: o */
    public AbstractC2099n f8350o;

    public C2100o(Context context, AbstractC2089d abstractC2089d, AbstractC2098m abstractC2098m, AbstractC2099n abstractC2099n) {
        super(context, abstractC2089d);
        this.f8349n = abstractC2098m;
        abstractC2098m.f8345b = this;
        this.f8350o = abstractC2099n;
        abstractC2099n.f8346a = this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        Rect bounds = getBounds();
        float fM4657b = m4657b();
        AbstractC2098m abstractC2098m = this.f8349n;
        abstractC2098m.f8344a.mo4641a();
        abstractC2098m.mo4642a(canvas, bounds, fM4657b);
        AbstractC2098m abstractC2098m2 = this.f8349n;
        Paint paint = this.f8342k;
        abstractC2098m2.mo4644c(canvas, paint);
        int i7 = 0;
        while (true) {
            AbstractC2099n abstractC2099n = this.f8350o;
            int[] iArr = abstractC2099n.f8348c;
            if (i7 >= iArr.length) {
                canvas.restore();
                return;
            }
            float[] fArr = abstractC2099n.f8347b;
            int i8 = i7 * 2;
            this.f8349n.mo4643b(canvas, paint, fArr[i8], fArr[i8 + 1], iArr[i7]);
            i7++;
        }
    }

    @Override // p174w4.AbstractC2097l
    /* renamed from: f */
    public final boolean mo4655f(boolean z6, boolean z7, boolean z8) {
        boolean zMo4655f = super.mo4655f(z6, z7, z8);
        if (!isRunning()) {
            this.f8350o.mo4649a();
        }
        C2086a c2086a = this.f8336e;
        ContentResolver contentResolver = this.f8334c.getContentResolver();
        c2086a.getClass();
        Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z6 && z8) {
            this.f8350o.mo4653e();
        }
        return zMo4655f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f8349n.mo4645d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f8349n.mo4646e();
    }
}

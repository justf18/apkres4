package p174w4;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Looper;
import android.provider.Settings;
import android.util.AndroidRuntimeException;
import android.view.Choreographer;
import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import p036e3.C0742b;
import p036e3.C0745e;
import p036e3.C0746f;
import p036e3.ChoreographerFrameCallbackC0741a;
import p048g.AbstractC0836a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.j */
/* loaded from: classes.dex */
public final class C2095j extends AbstractC2097l {

    /* renamed from: s */
    public static final C2094i f8325s = new C2094i();

    /* renamed from: n */
    public final AbstractC2098m f8326n;

    /* renamed from: o */
    public final C0746f f8327o;

    /* renamed from: p */
    public final C0745e f8328p;

    /* renamed from: q */
    public float f8329q;

    /* renamed from: r */
    public boolean f8330r;

    public C2095j(Context context, AbstractC2089d abstractC2089d, AbstractC2098m abstractC2098m) {
        super(context, abstractC2089d);
        this.f8330r = false;
        this.f8326n = abstractC2098m;
        abstractC2098m.f8345b = this;
        C0746f c0746f = new C0746f();
        this.f8327o = c0746f;
        c0746f.f4779b = 1.0f;
        c0746f.f4780c = false;
        c0746f.f4778a = Math.sqrt(50.0f);
        c0746f.f4780c = false;
        C0745e c0745e = new C0745e(this);
        this.f8328p = c0745e;
        c0745e.f4775k = c0746f;
        if (this.f8341j != 1.0f) {
            this.f8341j = 1.0f;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            Rect bounds = getBounds();
            float fM4657b = m4657b();
            AbstractC2098m abstractC2098m = this.f8326n;
            abstractC2098m.f8344a.mo4641a();
            abstractC2098m.mo4642a(canvas, bounds, fM4657b);
            AbstractC2098m abstractC2098m2 = this.f8326n;
            Paint paint = this.f8342k;
            abstractC2098m2.mo4644c(canvas, paint);
            int iM2499m = AbstractC0836a.m2499m(this.f8335d.f8299c[0], this.f8343l);
            this.f8326n.mo4643b(canvas, paint, 0.0f, this.f8329q, iM2499m);
            canvas.restore();
        }
    }

    @Override // p174w4.AbstractC2097l
    /* renamed from: f */
    public final boolean mo4655f(boolean z6, boolean z7, boolean z8) {
        boolean zMo4655f = super.mo4655f(z6, z7, z8);
        C2086a c2086a = this.f8336e;
        ContentResolver contentResolver = this.f8334c.getContentResolver();
        c2086a.getClass();
        float f7 = Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (f7 == 0.0f) {
            this.f8330r = true;
            return zMo4655f;
        }
        this.f8330r = false;
        float f8 = 50.0f / f7;
        C0746f c0746f = this.f8327o;
        c0746f.getClass();
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        c0746f.f4778a = Math.sqrt(f8);
        c0746f.f4780c = false;
        return zMo4655f;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f8326n.mo4645d();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f8326n.mo4646e();
    }

    @Override // android.graphics.drawable.Drawable
    public final void jumpToCurrentState() {
        this.f8328p.m2314b();
        this.f8329q = getLevel() / 10000.0f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        boolean z6 = this.f8330r;
        C0745e c0745e = this.f8328p;
        if (z6) {
            c0745e.m2314b();
            this.f8329q = i7 / 10000.0f;
            invalidateSelf();
            return true;
        }
        c0745e.f4766b = this.f8329q * 10000.0f;
        c0745e.f4767c = true;
        float f7 = i7;
        if (c0745e.f4770f) {
            c0745e.f4776l = f7;
            return true;
        }
        if (c0745e.f4775k == null) {
            c0745e.f4775k = new C0746f(f7);
        }
        C0746f c0746f = c0745e.f4775k;
        double d7 = f7;
        c0746f.f4786i = d7;
        double d8 = (float) d7;
        if (d8 > Float.MAX_VALUE) {
            throw new UnsupportedOperationException("Final position of the spring cannot be greater than the max value.");
        }
        if (d8 < -3.4028235E38f) {
            throw new UnsupportedOperationException("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(c0745e.f4772h * 0.75f);
        c0746f.f4781d = dAbs;
        c0746f.f4782e = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z7 = c0745e.f4770f;
        if (!z7 && !z7) {
            c0745e.f4770f = true;
            if (!c0745e.f4767c) {
                C2094i c2094i = c0745e.f4769e;
                C2095j c2095j = c0745e.f4768d;
                c2094i.getClass();
                c0745e.f4766b = c2095j.f8329q * 10000.0f;
            }
            float f8 = c0745e.f4766b;
            if (f8 > Float.MAX_VALUE || f8 < -3.4028235E38f) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            ThreadLocal threadLocal = C0742b.f4751f;
            if (threadLocal.get() == null) {
                threadLocal.set(new C0742b());
            }
            C0742b c0742b = (C0742b) threadLocal.get();
            ArrayList arrayList = c0742b.f4753b;
            if (arrayList.size() == 0) {
                if (c0742b.f4755d == null) {
                    c0742b.f4755d = new C0241u(c0742b.f4754c);
                }
                C0241u c0241u = c0742b.f4755d;
                ((Choreographer) c0241u.f1450e).postFrameCallback((ChoreographerFrameCallbackC0741a) c0241u.f1451f);
            }
            if (!arrayList.contains(c0745e)) {
                arrayList.add(c0745e);
                return true;
            }
        }
        return true;
    }
}

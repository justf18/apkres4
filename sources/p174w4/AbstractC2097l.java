package p174w4;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import java.util.ArrayList;
import p087l.C1329w2;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.l */
/* loaded from: classes.dex */
public abstract class AbstractC2097l extends Drawable implements Animatable {

    /* renamed from: m */
    public static final C1329w2 f8333m = new C1329w2(Float.class, "growFraction", 14);

    /* renamed from: c */
    public final Context f8334c;

    /* renamed from: d */
    public final AbstractC2089d f8335d;

    /* renamed from: f */
    public ObjectAnimator f8337f;

    /* renamed from: g */
    public ObjectAnimator f8338g;

    /* renamed from: h */
    public ArrayList f8339h;

    /* renamed from: i */
    public boolean f8340i;

    /* renamed from: j */
    public float f8341j;

    /* renamed from: l */
    public int f8343l;

    /* renamed from: k */
    public final Paint f8342k = new Paint();

    /* renamed from: e */
    public C2086a f8336e = new C2086a();

    public AbstractC2097l(Context context, AbstractC2089d abstractC2089d) {
        this.f8334c = context;
        this.f8335d = abstractC2089d;
        setAlpha(255);
    }

    /* renamed from: b */
    public final float m4657b() {
        AbstractC2089d abstractC2089d = this.f8335d;
        if (abstractC2089d.f8301e == 0 && abstractC2089d.f8302f == 0) {
            return 1.0f;
        }
        return this.f8341j;
    }

    /* renamed from: c */
    public final boolean m4658c() {
        ObjectAnimator objectAnimator = this.f8338g;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    /* renamed from: d */
    public final boolean m4659d() {
        ObjectAnimator objectAnimator = this.f8337f;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    /* renamed from: e */
    public final boolean m4660e(boolean z6, boolean z7, boolean z8) {
        C2086a c2086a = this.f8336e;
        ContentResolver contentResolver = this.f8334c.getContentResolver();
        c2086a.getClass();
        return mo4655f(z6, z7, z8 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    /* renamed from: f */
    public boolean mo4655f(boolean z6, boolean z7, boolean z8) {
        ObjectAnimator objectAnimator = this.f8337f;
        int i7 = 0;
        C1329w2 c1329w2 = f8333m;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c1329w2, 0.0f, 1.0f);
            this.f8337f = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f8337f.setInterpolator(AbstractC2156a.f8731b);
            ObjectAnimator objectAnimator2 = this.f8337f;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f8337f = objectAnimator2;
            objectAnimator2.addListener(new C2096k(this, i7));
        }
        int i8 = 1;
        if (this.f8338g == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, c1329w2, 1.0f, 0.0f);
            this.f8338g = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f8338g.setInterpolator(AbstractC2156a.f8731b);
            ObjectAnimator objectAnimator3 = this.f8338g;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f8338g = objectAnimator3;
            objectAnimator3.addListener(new C2096k(this, i8));
        }
        if (isVisible() || z6) {
            ObjectAnimator objectAnimator4 = z6 ? this.f8337f : this.f8338g;
            ObjectAnimator objectAnimator5 = z6 ? this.f8338g : this.f8337f;
            if (!z8) {
                if (objectAnimator5.isRunning()) {
                    boolean z9 = this.f8340i;
                    this.f8340i = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f8340i = z9;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z10 = this.f8340i;
                    this.f8340i = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f8340i = z10;
                }
                return super.setVisible(z6, false);
            }
            if (!z8 || !objectAnimator4.isRunning()) {
                boolean z11 = !z6 || super.setVisible(z6, false);
                AbstractC2089d abstractC2089d = this.f8335d;
                if (!z6 ? abstractC2089d.f8302f != 0 : abstractC2089d.f8301e != 0) {
                    boolean z12 = this.f8340i;
                    this.f8340i = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f8340i = z12;
                    return z11;
                }
                if (z7 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z11;
                }
                objectAnimator4.resume();
                return z11;
            }
        }
        return false;
    }

    /* renamed from: g */
    public final void m4661g(C2088c c2088c) {
        ArrayList arrayList = this.f8339h;
        if (arrayList == null || !arrayList.contains(c2088c)) {
            return;
        }
        this.f8339h.remove(c2088c);
        if (this.f8339h.isEmpty()) {
            this.f8339h = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f8343l;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return m4659d() || m4658c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        this.f8343l = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8342k.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z6, boolean z7) {
        return m4660e(z6, z7, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        mo4655f(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        mo4655f(false, true, false);
    }
}

package p012b2;

import android.graphics.Rect;
import android.view.animation.Interpolator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.ArrayList;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.d0 */
/* loaded from: classes.dex */
public final class C0476d0 {

    /* renamed from: a */
    public final int f2622a;

    /* renamed from: b */
    public final int f2623b;

    /* renamed from: c */
    public final C0489n f2624c;

    /* renamed from: d */
    public final int f2625d;

    /* renamed from: f */
    public final C0482g0 f2627f;

    /* renamed from: g */
    public final Interpolator f2628g;

    /* renamed from: i */
    public float f2630i;

    /* renamed from: j */
    public float f2631j;

    /* renamed from: m */
    public final boolean f2634m;

    /* renamed from: e */
    public final C2069e f2626e = new C2069e(1);

    /* renamed from: h */
    public boolean f2629h = false;

    /* renamed from: l */
    public final Rect f2633l = new Rect();

    /* renamed from: k */
    public long f2632k = System.nanoTime();

    public C0476d0(C0482g0 c0482g0, C0489n c0489n, int i7, int i8, int i9, Interpolator interpolator, int i10, int i11) {
        this.f2634m = false;
        this.f2627f = c0482g0;
        this.f2624c = c0489n;
        this.f2625d = i8;
        if (((ArrayList) c0482g0.f2676d) == null) {
            c0482g0.f2676d = new ArrayList();
        }
        ((ArrayList) c0482g0.f2676d).add(this);
        this.f2628g = interpolator;
        this.f2622a = i10;
        this.f2623b = i11;
        if (i9 == 3) {
            this.f2634m = true;
        }
        this.f2631j = i7 == 0 ? Float.MAX_VALUE : 1.0f / i7;
        m1644a();
    }

    /* renamed from: a */
    public final void m1644a() {
        boolean z6 = this.f2629h;
        int i7 = this.f2623b;
        int i8 = this.f2622a;
        Interpolator interpolator = this.f2628g;
        C0482g0 c0482g0 = this.f2627f;
        C0489n c0489n = this.f2624c;
        if (!z6) {
            long jNanoTime = System.nanoTime();
            long j7 = jNanoTime - this.f2632k;
            this.f2632k = jNanoTime;
            float f7 = (((float) (j7 * 1.0E-6d)) * this.f2631j) + this.f2630i;
            this.f2630i = f7;
            if (f7 >= 1.0f) {
                this.f2630i = 1.0f;
            }
            boolean zM1669e = c0489n.m1669e(interpolator == null ? this.f2630i : interpolator.getInterpolation(this.f2630i), jNanoTime, c0489n.f2716b, this.f2626e);
            if (this.f2630i >= 1.0f) {
                if (i8 != -1) {
                    c0489n.f2716b.setTag(i8, Long.valueOf(System.nanoTime()));
                }
                if (i7 != -1) {
                    c0489n.f2716b.setTag(i7, null);
                }
                if (!this.f2634m) {
                    ((ArrayList) c0482g0.f2677e).add(this);
                }
            }
            if (this.f2630i < 1.0f || zM1669e) {
                ((MotionLayout) c0482g0.f2674b).invalidate();
                return;
            }
            return;
        }
        long jNanoTime2 = System.nanoTime();
        long j8 = jNanoTime2 - this.f2632k;
        this.f2632k = jNanoTime2;
        float f8 = this.f2630i - (((float) (j8 * 1.0E-6d)) * this.f2631j);
        this.f2630i = f8;
        if (f8 < 0.0f) {
            this.f2630i = 0.0f;
        }
        float interpolation = this.f2630i;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        boolean zM1669e2 = c0489n.m1669e(interpolation, jNanoTime2, c0489n.f2716b, this.f2626e);
        if (this.f2630i <= 0.0f) {
            if (i8 != -1) {
                c0489n.f2716b.setTag(i8, Long.valueOf(System.nanoTime()));
            }
            if (i7 != -1) {
                c0489n.f2716b.setTag(i7, null);
            }
            ((ArrayList) c0482g0.f2677e).add(this);
        }
        if (this.f2630i > 0.0f || zM1669e2) {
            ((MotionLayout) c0482g0.f2674b).invalidate();
        }
    }

    /* renamed from: b */
    public final void m1645b() {
        this.f2629h = true;
        int i7 = this.f2625d;
        if (i7 != -1) {
            this.f2631j = i7 == 0 ? Float.MAX_VALUE : 1.0f / i7;
        }
        ((MotionLayout) this.f2627f.f2674b).invalidate();
        this.f2632k = System.nanoTime();
    }
}

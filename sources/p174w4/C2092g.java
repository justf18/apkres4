package p174w4;

import android.animation.ObjectAnimator;
import p048g.AbstractC0836a;
import p068i3.C1006a;
import p087l.C1329w2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.g */
/* loaded from: classes.dex */
public final class C2092g extends AbstractC2099n {

    /* renamed from: l */
    public static final int[] f8309l = {0, 1350, 2700, 4050};

    /* renamed from: m */
    public static final int[] f8310m = {667, 2017, 3367, 4717};

    /* renamed from: n */
    public static final int[] f8311n = {1000, 2350, 3700, 5050};

    /* renamed from: o */
    public static final C1329w2 f8312o = new C1329w2(Float.class, "animationFraction", 12);

    /* renamed from: p */
    public static final C1329w2 f8313p = new C1329w2(Float.class, "completeEndFraction", 13);

    /* renamed from: d */
    public ObjectAnimator f8314d;

    /* renamed from: e */
    public ObjectAnimator f8315e;

    /* renamed from: f */
    public final C1006a f8316f;

    /* renamed from: g */
    public final C2093h f8317g;

    /* renamed from: h */
    public int f8318h;

    /* renamed from: i */
    public float f8319i;

    /* renamed from: j */
    public float f8320j;

    /* renamed from: k */
    public C2088c f8321k;

    public C2092g(C2093h c2093h) {
        super(1);
        this.f8318h = 0;
        this.f8321k = null;
        this.f8317g = c2093h;
        this.f8316f = new C1006a(1);
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: a */
    public final void mo4649a() {
        ObjectAnimator objectAnimator = this.f8314d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: b */
    public final void mo4650b() {
        this.f8318h = 0;
        this.f8348c[0] = AbstractC0836a.m2499m(this.f8317g.f8299c[0], this.f8346a.f8343l);
        this.f8320j = 0.0f;
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: c */
    public final void mo4651c(C2088c c2088c) {
        this.f8321k = c2088c;
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: d */
    public final void mo4652d() {
        ObjectAnimator objectAnimator = this.f8315e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (this.f8346a.isVisible()) {
            this.f8315e.start();
        } else {
            mo4649a();
        }
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: e */
    public final void mo4653e() {
        if (this.f8314d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f8312o, 0.0f, 1.0f);
            this.f8314d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f8314d.setInterpolator(null);
            this.f8314d.setRepeatCount(-1);
            this.f8314d.addListener(new C2091f(this, 0));
        }
        if (this.f8315e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f8313p, 0.0f, 1.0f);
            this.f8315e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f8315e.setInterpolator(this.f8316f);
            this.f8315e.addListener(new C2091f(this, 1));
        }
        this.f8318h = 0;
        this.f8348c[0] = AbstractC0836a.m2499m(this.f8317g.f8299c[0], this.f8346a.f8343l);
        this.f8320j = 0.0f;
        this.f8314d.start();
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: f */
    public final void mo4654f() {
        this.f8321k = null;
    }
}

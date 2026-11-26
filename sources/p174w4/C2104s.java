package p174w4;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p087l.C1329w2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.s */
/* loaded from: classes.dex */
public final class C2104s extends AbstractC2099n {

    /* renamed from: l */
    public static final int[] f8364l = {533, 567, 850, 750};

    /* renamed from: m */
    public static final int[] f8365m = {1267, 1000, 333, 0};

    /* renamed from: n */
    public static final C1329w2 f8366n = new C1329w2(Float.class, "animationFraction", 16);

    /* renamed from: d */
    public ObjectAnimator f8367d;

    /* renamed from: e */
    public ObjectAnimator f8368e;

    /* renamed from: f */
    public final Interpolator[] f8369f;

    /* renamed from: g */
    public final C2105t f8370g;

    /* renamed from: h */
    public int f8371h;

    /* renamed from: i */
    public boolean f8372i;

    /* renamed from: j */
    public float f8373j;

    /* renamed from: k */
    public C2088c f8374k;

    public C2104s(Context context, C2105t c2105t) {
        super(2);
        this.f8371h = 0;
        this.f8374k = null;
        this.f8370g = c2105t;
        this.f8369f = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: a */
    public final void mo4649a() {
        ObjectAnimator objectAnimator = this.f8367d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: b */
    public final void mo4650b() {
        this.f8371h = 0;
        int iM2499m = AbstractC0836a.m2499m(this.f8370g.f8299c[0], this.f8346a.f8343l);
        int[] iArr = this.f8348c;
        iArr[0] = iM2499m;
        iArr[1] = iM2499m;
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: c */
    public final void mo4651c(C2088c c2088c) {
        this.f8374k = c2088c;
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: d */
    public final void mo4652d() {
        ObjectAnimator objectAnimator = this.f8368e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo4649a();
        if (this.f8346a.isVisible()) {
            this.f8368e.setFloatValues(this.f8373j, 1.0f);
            this.f8368e.setDuration((long) ((1.0f - this.f8373j) * 1800.0f));
            this.f8368e.start();
        }
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: e */
    public final void mo4653e() {
        ObjectAnimator objectAnimator = this.f8367d;
        C1329w2 c1329w2 = f8366n;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, c1329w2, 0.0f, 1.0f);
            this.f8367d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f8367d.setInterpolator(null);
            this.f8367d.setRepeatCount(-1);
            this.f8367d.addListener(new C2103r(this, 0));
        }
        if (this.f8368e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, c1329w2, 1.0f);
            this.f8368e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f8368e.setInterpolator(null);
            this.f8368e.addListener(new C2103r(this, 1));
        }
        this.f8371h = 0;
        int iM2499m = AbstractC0836a.m2499m(this.f8370g.f8299c[0], this.f8346a.f8343l);
        int[] iArr = this.f8348c;
        iArr[0] = iM2499m;
        iArr[1] = iM2499m;
        this.f8367d.start();
    }

    @Override // p174w4.AbstractC2099n
    /* renamed from: f */
    public final void mo4654f() {
        this.f8374k = null;
    }
}

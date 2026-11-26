package p123p4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import p015b5.C0529j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p4.q */
/* loaded from: classes.dex */
public abstract class AbstractC1627q extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public boolean f7080a;

    /* renamed from: b */
    public float f7081b;

    /* renamed from: c */
    public float f7082c;

    /* renamed from: d */
    public final /* synthetic */ C1630t f7083d;

    public AbstractC1627q(C1630t c1630t) {
        this.f7083d = c1630t;
    }

    /* renamed from: a */
    public abstract float mo3845a();

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f7 = (int) this.f7082c;
        C0529j c0529j = this.f7083d.f7098b;
        if (c0529j != null) {
            c0529j.m1757l(f7);
        }
        this.f7080a = false;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z6 = this.f7080a;
        C1630t c1630t = this.f7083d;
        if (!z6) {
            C0529j c0529j = c1630t.f7098b;
            this.f7081b = c0529j == null ? 0.0f : c0529j.f2921c.f2914m;
            this.f7082c = mo3845a();
            this.f7080a = true;
        }
        float f7 = this.f7081b;
        float animatedFraction = (int) ((valueAnimator.getAnimatedFraction() * (this.f7082c - f7)) + f7);
        C0529j c0529j2 = c1630t.f7098b;
        if (c0529j2 != null) {
            c0529j2.m1757l(animatedFraction);
        }
    }
}

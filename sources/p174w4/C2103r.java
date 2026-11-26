package p174w4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.r */
/* loaded from: classes.dex */
public final class C2103r extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f8362a;

    /* renamed from: b */
    public final /* synthetic */ C2104s f8363b;

    public /* synthetic */ C2103r(C2104s c2104s, int i7) {
        this.f8362a = i7;
        this.f8363b = c2104s;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f8362a) {
            case 1:
                super.onAnimationEnd(animator);
                C2104s c2104s = this.f8363b;
                c2104s.mo4649a();
                C2088c c2088c = c2104s.f8374k;
                if (c2088c != null) {
                    c2088c.m4638a(c2104s.f8346a);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f8362a) {
            case 0:
                super.onAnimationRepeat(animator);
                C2104s c2104s = this.f8363b;
                c2104s.f8371h = (c2104s.f8371h + 1) % c2104s.f8370g.f8299c.length;
                c2104s.f8372i = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}

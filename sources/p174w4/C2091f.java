package p174w4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: w4.f */
/* loaded from: classes.dex */
public final class C2091f extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f8307a;

    /* renamed from: b */
    public final /* synthetic */ C2092g f8308b;

    public /* synthetic */ C2091f(C2092g c2092g, int i7) {
        this.f8307a = i7;
        this.f8308b = c2092g;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f8307a) {
            case 1:
                super.onAnimationEnd(animator);
                C2092g c2092g = this.f8308b;
                c2092g.mo4649a();
                C2088c c2088c = c2092g.f8321k;
                if (c2088c != null) {
                    c2088c.m4638a(c2092g.f8346a);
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
        switch (this.f8307a) {
            case 0:
                super.onAnimationRepeat(animator);
                C2092g c2092g = this.f8308b;
                c2092g.f8318h = (c2092g.f8318h + 4) % c2092g.f8317g.f8299c.length;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }
}

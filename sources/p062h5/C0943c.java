package p062h5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.c */
/* loaded from: classes.dex */
public final class C0943c extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f5396a;

    /* renamed from: b */
    public final /* synthetic */ C0944d f5397b;

    public /* synthetic */ C0943c(C0944d c0944d, int i7) {
        this.f5396a = i7;
        this.f5397b = c0944d;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f5396a) {
            case 1:
                this.f5397b.f5455b.m2670h(false);
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f5396a) {
            case 0:
                this.f5397b.f5455b.m2670h(true);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}

package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.e */
/* loaded from: classes.dex */
public final class C0352e extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f1979a = 1;

    /* renamed from: b */
    public final /* synthetic */ AbstractC0354e1 f1980b;

    /* renamed from: c */
    public final /* synthetic */ View f1981c;

    /* renamed from: d */
    public final /* synthetic */ ViewPropertyAnimator f1982d;

    /* renamed from: e */
    public final /* synthetic */ C0367j f1983e;

    public C0352e(C0367j c0367j, AbstractC0354e1 abstractC0354e1, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f1983e = c0367j;
        this.f1980b = abstractC0354e1;
        this.f1982d = viewPropertyAnimator;
        this.f1981c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1979a) {
            case 1:
                this.f1981c.setAlpha(1.0f);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1979a) {
            case 0:
                this.f1982d.setListener(null);
                this.f1981c.setAlpha(1.0f);
                C0367j c0367j = this.f1983e;
                AbstractC0354e1 abstractC0354e1 = this.f1980b;
                c0367j.m1313c(abstractC0354e1);
                c0367j.f2032q.remove(abstractC0354e1);
                c0367j.m1307i();
                break;
            default:
                this.f1982d.setListener(null);
                C0367j c0367j2 = this.f1983e;
                AbstractC0354e1 abstractC0354e12 = this.f1980b;
                c0367j2.m1313c(abstractC0354e12);
                c0367j2.f2030o.remove(abstractC0354e12);
                c0367j2.m1307i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1979a) {
            case 0:
                this.f1983e.getClass();
                break;
            default:
                this.f1983e.getClass();
                break;
        }
    }

    public C0352e(C0367j c0367j, AbstractC0354e1 abstractC0354e1, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1983e = c0367j;
        this.f1980b = abstractC0354e1;
        this.f1981c = view;
        this.f1982d = viewPropertyAnimator;
    }
}

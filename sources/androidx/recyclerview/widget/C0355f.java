package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.f */
/* loaded from: classes.dex */
public final class C0355f extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ AbstractC0354e1 f1985a;

    /* renamed from: b */
    public final /* synthetic */ int f1986b;

    /* renamed from: c */
    public final /* synthetic */ View f1987c;

    /* renamed from: d */
    public final /* synthetic */ int f1988d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f1989e;

    /* renamed from: f */
    public final /* synthetic */ C0367j f1990f;

    public C0355f(C0367j c0367j, AbstractC0354e1 abstractC0354e1, int i7, View view, int i8, ViewPropertyAnimator viewPropertyAnimator) {
        this.f1990f = c0367j;
        this.f1985a = abstractC0354e1;
        this.f1986b = i7;
        this.f1987c = view;
        this.f1988d = i8;
        this.f1989e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i7 = this.f1986b;
        View view = this.f1987c;
        if (i7 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f1988d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.f1989e.setListener(null);
        C0367j c0367j = this.f1990f;
        AbstractC0354e1 abstractC0354e1 = this.f1985a;
        c0367j.m1313c(abstractC0354e1);
        c0367j.f2031p.remove(abstractC0354e1);
        c0367j.m1307i();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f1990f.getClass();
    }
}

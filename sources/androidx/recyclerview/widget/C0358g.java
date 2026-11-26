package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes.dex */
public final class C0358g extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f1994a;

    /* renamed from: b */
    public final /* synthetic */ C0361h f1995b;

    /* renamed from: c */
    public final /* synthetic */ ViewPropertyAnimator f1996c;

    /* renamed from: d */
    public final /* synthetic */ View f1997d;

    /* renamed from: e */
    public final /* synthetic */ C0367j f1998e;

    public /* synthetic */ C0358g(C0367j c0367j, C0361h c0361h, ViewPropertyAnimator viewPropertyAnimator, View view, int i7) {
        this.f1994a = i7;
        this.f1998e = c0367j;
        this.f1995b = c0361h;
        this.f1996c = viewPropertyAnimator;
        this.f1997d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f1994a) {
            case 0:
                this.f1996c.setListener(null);
                View view = this.f1997d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C0361h c0361h = this.f1995b;
                AbstractC0354e1 abstractC0354e1 = c0361h.f2001a;
                C0367j c0367j = this.f1998e;
                c0367j.m1313c(abstractC0354e1);
                c0367j.f2033r.remove(c0361h.f2001a);
                c0367j.m1307i();
                break;
            default:
                this.f1996c.setListener(null);
                View view2 = this.f1997d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C0361h c0361h2 = this.f1995b;
                AbstractC0354e1 abstractC0354e12 = c0361h2.f2002b;
                C0367j c0367j2 = this.f1998e;
                c0367j2.m1313c(abstractC0354e12);
                c0367j2.f2033r.remove(c0361h2.f2002b);
                c0367j2.m1307i();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f1994a) {
            case 0:
                AbstractC0354e1 abstractC0354e1 = this.f1995b.f2001a;
                this.f1998e.getClass();
                break;
            default:
                AbstractC0354e1 abstractC0354e12 = this.f1995b.f2002b;
                this.f1998e.getClass();
                break;
        }
    }
}

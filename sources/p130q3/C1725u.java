package p130q3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.u */
/* loaded from: classes.dex */
public final class C1725u extends AnimatorListenerAdapter implements InterfaceC1713i {

    /* renamed from: a */
    public final View f7404a;

    /* renamed from: b */
    public final int f7405b;

    /* renamed from: c */
    public final ViewGroup f7406c;

    /* renamed from: e */
    public boolean f7408e;

    /* renamed from: f */
    public boolean f7409f = false;

    /* renamed from: d */
    public final boolean f7407d = true;

    public C1725u(int i7, View view) {
        this.f7404a = view;
        this.f7405b = i7;
        this.f7406c = (ViewGroup) view.getParent();
        m4021f(true);
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: b */
    public final void mo3990b() {
        m4021f(false);
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: c */
    public final void mo3991c() {
        m4021f(true);
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: d */
    public final void mo3992d(AbstractC1714j abstractC1714j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!this.f7409f) {
            AbstractC1721q.f7394a.mo3814n0(this.f7405b, this.f7404a);
            ViewGroup viewGroup = this.f7406c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m4021f(false);
        abstractC1714j.m4014u(this);
    }

    /* renamed from: f */
    public final void m4021f(boolean z6) {
        ViewGroup viewGroup;
        if (!this.f7407d || this.f7408e == z6 || (viewGroup = this.f7406c) == null) {
            return;
        }
        this.f7408e = z6;
        AbstractC1593j.m3784p0(viewGroup, z6);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f7409f = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (!this.f7409f) {
            AbstractC1721q.f7394a.mo3814n0(this.f7405b, this.f7404a);
            ViewGroup viewGroup = this.f7406c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        m4021f(false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationPause(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f7409f) {
            return;
        }
        AbstractC1721q.f7394a.mo3814n0(this.f7405b, this.f7404a);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
    public final void onAnimationResume(Animator animator) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (this.f7409f) {
            return;
        }
        AbstractC1721q.f7394a.mo3814n0(0, this.f7404a);
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: a */
    public final void mo3997a() {
    }

    @Override // p130q3.InterfaceC1713i
    /* renamed from: e */
    public final void mo3993e() {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}

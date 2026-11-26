package p153t4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t4.h */
/* loaded from: classes.dex */
public final class C1965h extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ boolean f7925a;

    /* renamed from: b */
    public final /* synthetic */ int f7926b;

    /* renamed from: c */
    public final /* synthetic */ C1966i f7927c;

    public C1965h(C1966i c1966i, boolean z6, int i7) {
        this.f7927c = c1966i;
        this.f7925a = z6;
        this.f7926b = i7;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        C1966i c1966i = this.f7927c;
        c1966i.f7909b.setTranslationX(0.0f);
        c1966i.m4485c(this.f7926b, 0.0f, this.f7925a);
    }
}

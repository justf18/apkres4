package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.f */
/* loaded from: classes.dex */
public final class AnimationAnimationListenerC0257f implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ ViewGroup f1526a;

    /* renamed from: b */
    public final /* synthetic */ View f1527b;

    /* renamed from: c */
    public final /* synthetic */ C0259g f1528c;

    public AnimationAnimationListenerC0257f(ViewGroup viewGroup, View view, C0259g c0259g) {
        this.f1526a = viewGroup;
        this.f1527b = view;
        this.f1528c = c0259g;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.f1526a.post(new RunnableC0255e(0, this));
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
    }
}

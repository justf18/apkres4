package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.appbar.a */
/* loaded from: classes.dex */
public final class C0568a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public final /* synthetic */ CoordinatorLayout f3120a;

    /* renamed from: b */
    public final /* synthetic */ AppBarLayout f3121b;

    /* renamed from: c */
    public final /* synthetic */ AppBarLayout.BaseBehavior f3122c;

    public C0568a(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
        this.f3122c = baseBehavior;
        this.f3120a = coordinatorLayout;
        this.f3121b = appBarLayout;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f3122c.m4875A(this.f3120a, this.f3121b, ((Integer) valueAnimator.getAnimatedValue()).intValue());
    }
}

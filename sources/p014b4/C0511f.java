package p014b4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionMenuView;
import com.google.android.material.bottomappbar.BottomAppBar;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.f */
/* loaded from: classes.dex */
public final class C0511f extends AnimatorListenerAdapter {

    /* renamed from: a */
    public boolean f2868a;

    /* renamed from: b */
    public final /* synthetic */ ActionMenuView f2869b;

    /* renamed from: c */
    public final /* synthetic */ int f2870c;

    /* renamed from: d */
    public final /* synthetic */ boolean f2871d;

    /* renamed from: e */
    public final /* synthetic */ BottomAppBar f2872e;

    public C0511f(BottomAppBar bottomAppBar, ActionMenuView actionMenuView, int i7, boolean z6) {
        this.f2872e = bottomAppBar;
        this.f2869b = actionMenuView;
        this.f2870c = i7;
        this.f2871d = z6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.f2868a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f2868a) {
            return;
        }
        BottomAppBar bottomAppBar = this.f2872e;
        int i7 = bottomAppBar.f3168o0;
        boolean z6 = i7 != 0;
        if (i7 != 0) {
            bottomAppBar.f3168o0 = 0;
            bottomAppBar.getMenu().clear();
            bottomAppBar.mo258m(i7);
        }
        bottomAppBar.m1850K(this.f2869b, this.f2870c, this.f2871d, z6);
    }
}

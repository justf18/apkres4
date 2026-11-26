package p014b4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.b */
/* loaded from: classes.dex */
public final class C0507b extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2863a;

    /* renamed from: b */
    public final /* synthetic */ BottomAppBar f2864b;

    public /* synthetic */ C0507b(BottomAppBar bottomAppBar, int i7) {
        this.f2863a = i7;
        this.f2864b = bottomAppBar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        int i7 = this.f2863a;
        BottomAppBar bottomAppBar = this.f2864b;
        switch (i7) {
            case 1:
                int i8 = BottomAppBar.f3152x0;
                bottomAppBar.f3155b0 = null;
                break;
            case 2:
                int i9 = BottomAppBar.f3152x0;
                bottomAppBar.f3169p0 = false;
                bottomAppBar.f3156c0 = null;
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i7 = this.f2863a;
        BottomAppBar bottomAppBar = this.f2864b;
        switch (i7) {
            case 0:
                if (!bottomAppBar.f3169p0) {
                    bottomAppBar.m1846G(bottomAppBar.f3157d0, bottomAppBar.f3170q0);
                    break;
                }
                break;
            case 1:
                int i8 = BottomAppBar.f3152x0;
                break;
            case 2:
                int i9 = BottomAppBar.f3152x0;
                break;
            default:
                bottomAppBar.f3175v0.onAnimationStart(animator);
                View viewM1842C = bottomAppBar.m1842C();
                FloatingActionButton floatingActionButton = viewM1842C instanceof FloatingActionButton ? (FloatingActionButton) viewM1842C : null;
                if (floatingActionButton != null) {
                    floatingActionButton.setTranslationX(bottomAppBar.getFabTranslationX());
                    break;
                }
                break;
        }
    }
}

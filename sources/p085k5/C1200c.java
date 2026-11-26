package p085k5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import p077j4.InterfaceC1132f;
import p126q.C1659f;
import p130q3.AbstractC1714j;
import p151t2.C1907m1;
import p151t2.C1919q1;
import p151t2.InterfaceC1890h1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k5.c */
/* loaded from: classes.dex */
public final class C1200c extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f6152a;

    /* renamed from: b */
    public final /* synthetic */ Object f6153b;

    /* renamed from: c */
    public final /* synthetic */ Object f6154c;

    public /* synthetic */ C1200c(int i7, Object obj, Object obj2) {
        this.f6152a = i7;
        this.f6153b = obj;
        this.f6154c = obj2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f6152a) {
            case 2:
                ((InterfaceC1890h1) this.f6153b).mo2962b((View) this.f6154c);
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6152a) {
            case 0:
                ((InterfaceC1132f) this.f6153b).setCircularRevealOverlayDrawable(null);
                break;
            case 1:
                ((C1659f) this.f6153b).remove(animator);
                ((AbstractC1714j) this.f6154c).f7374o.remove(animator);
                break;
            case 2:
                ((InterfaceC1890h1) this.f6153b).mo2354a();
                break;
            case 3:
                ((C1919q1) this.f6153b).f7851a.mo4372d(1.0f);
                C1907m1.m4332e((View) this.f6154c);
                break;
            default:
                DrawerLayout drawerLayout = (DrawerLayout) this.f6153b;
                drawerLayout.m785b((NavigationView) this.f6154c, false);
                drawerLayout.setScrimColor(-1728053248);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6152a) {
            case 0:
                ((InterfaceC1132f) this.f6153b).setCircularRevealOverlayDrawable((Drawable) this.f6154c);
                break;
            case 1:
                ((AbstractC1714j) this.f6154c).f7374o.add(animator);
                break;
            case 2:
                ((InterfaceC1890h1) this.f6153b).mo2387c();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C1200c(AbstractC1714j abstractC1714j, C1659f c1659f) {
        this.f6152a = 1;
        this.f6154c = abstractC1714j;
        this.f6153b = c1659f;
    }
}

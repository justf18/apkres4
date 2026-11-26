package p192z4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.google.android.material.search.SearchBar;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.k */
/* loaded from: classes.dex */
public final class C2317k extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f9450a;

    /* renamed from: b */
    public final /* synthetic */ C2318l f9451b;

    public /* synthetic */ C2317k(C2318l c2318l, int i7) {
        this.f9450a = i7;
        this.f9451b = c2318l;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f9450a) {
            case 0:
                C2318l c2318l = this.f9451b;
                if (!c2318l.f9452a.m2002h()) {
                    c2318l.f9452a.m2004j();
                }
                c2318l.f9452a.setTransitionState(EnumC2314h.f9442f);
                break;
            case 1:
                C2318l c2318l2 = this.f9451b;
                c2318l2.f9454c.setVisibility(8);
                if (!c2318l2.f9452a.m2002h()) {
                    c2318l2.f9452a.m2000f();
                }
                c2318l2.f9452a.setTransitionState(EnumC2314h.f9440d);
                break;
            case 2:
                C2318l c2318l3 = this.f9451b;
                if (!c2318l3.f9452a.m2002h()) {
                    c2318l3.f9452a.m2004j();
                }
                c2318l3.f9452a.setTransitionState(EnumC2314h.f9442f);
                break;
            default:
                C2318l c2318l4 = this.f9451b;
                c2318l4.f9454c.setVisibility(8);
                if (!c2318l4.f9452a.m2002h()) {
                    c2318l4.f9452a.m2000f();
                }
                c2318l4.f9452a.setTransitionState(EnumC2314h.f9440d);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.f9450a) {
            case 0:
                C2318l c2318l = this.f9451b;
                c2318l.f9454c.setVisibility(0);
                SearchBar searchBar = c2318l.f9466o;
                searchBar.f3692c0.getClass();
                View centerView = searchBar.getCenterView();
                if (centerView != null) {
                    centerView.setAlpha(0.0f);
                    break;
                }
                break;
            case 1:
                this.f9451b.f9452a.setTransitionState(EnumC2314h.f9439c);
                break;
            case 2:
                C2318l c2318l2 = this.f9451b;
                c2318l2.f9454c.setVisibility(0);
                c2318l2.f9452a.setTransitionState(EnumC2314h.f9441e);
                break;
            default:
                this.f9451b.f9452a.setTransitionState(EnumC2314h.f9439c);
                break;
        }
    }
}

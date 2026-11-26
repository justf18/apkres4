package p005a4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.emoji2.text.C0241u;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.android.material.transformation.ExpandableTransformationBehavior;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import p030d5.AbstractC0731c;
import p062h5.C0950j;
import p078j5.C1134b;
import p123p4.AbstractC1612b;
import p130q3.AbstractC1714j;
import p134r.C1732b;
import p137r3.C1749e;
import p138r4.AbstractC1769e0;
import p153t4.C1963f;
import p174w4.C2088c;
import p174w4.C2102q;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a4.a */
/* loaded from: classes.dex */
public final class C0047a extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f91a;

    /* renamed from: b */
    public final /* synthetic */ Object f92b;

    public /* synthetic */ C0047a(int i7, Object obj) {
        this.f91a = i7;
        this.f92b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f91a) {
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f92b;
                actionBarOverlayLayout.f284y = null;
                actionBarOverlayLayout.f272m = false;
                break;
            case 7:
                ((AbstractC1612b) this.f92b).mo3840d();
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f91a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f92b).f3144k = null;
                break;
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f92b;
                sideSheetBehavior.m2012x(5);
                WeakReference weakReference = sideSheetBehavior.f3750r;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) sideSheetBehavior.f3750r.get()).requestLayout();
                    break;
                }
                break;
            case 2:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f92b;
                bottomSheetBehavior.m1862J(5);
                WeakReference weakReference2 = bottomSheetBehavior.f3210W;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) bottomSheetBehavior.f3210W.get()).requestLayout();
                    break;
                }
                break;
            case 3:
                super.onAnimationEnd(animator);
                AbstractC0731c abstractC0731c = (AbstractC0731c) this.f92b;
                ViewGroup viewGroupM4088i = AbstractC1769e0.m4088i(abstractC0731c);
                C1732b c1732b = viewGroupM4088i == null ? null : new C1732b(viewGroupM4088i);
                ArrayList arrayList = abstractC0731c.f4691m;
                int size = arrayList.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((ViewOverlay) c1732b.f7427d).remove((C1134b) obj);
                }
                break;
            case 4:
                C0950j c0950j = (C0950j) this.f92b;
                c0950j.m2679p();
                c0950j.f5427r.start();
                break;
            case 5:
                ((ExpandableTransformationBehavior) this.f92b).f3978d = null;
                break;
            case 6:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f92b;
                actionBarOverlayLayout.f284y = null;
                actionBarOverlayLayout.f272m = false;
                break;
            case 7:
                ((AbstractC1612b) this.f92b).mo3841e();
                break;
            case 8:
                ((AbstractC1714j) this.f92b).m4010l();
                animator.removeListener(this);
                break;
            case 9:
                C1749e c1749e = (C1749e) this.f92b;
                ArrayList arrayList2 = new ArrayList(c1749e.f7468g);
                int size2 = arrayList2.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    ((C2088c) arrayList2.get(i8)).m4638a(c1749e);
                }
                break;
            case 10:
                C0241u c0241u = (C0241u) this.f92b;
                if (((ValueAnimator) c0241u.f1450e) == animator) {
                    c0241u.f1450e = null;
                    break;
                }
                break;
            case 11:
                C1963f c1963f = (C1963f) this.f92b;
                c1963f.f7909b.setTranslationY(0.0f);
                c1963f.m4480b(0.0f);
                break;
            case 12:
                View view = (View) this.f92b;
                if (view != null) {
                    view.setVisibility(0);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
        switch (this.f91a) {
            case 13:
                super.onAnimationRepeat(animator);
                C2102q c2102q = (C2102q) this.f92b;
                c2102q.f8359g = (c2102q.f8359g + 1) % c2102q.f8358f.f8299c.length;
                c2102q.f8360h = true;
                break;
            default:
                super.onAnimationRepeat(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f91a) {
            case 7:
                ((AbstractC1612b) this.f92b).mo3842f(animator);
                break;
            case 8:
            default:
                super.onAnimationStart(animator);
                break;
            case 9:
                C1749e c1749e = (C1749e) this.f92b;
                ArrayList arrayList = new ArrayList(c1749e.f7468g);
                int size = arrayList.size();
                for (int i7 = 0; i7 < size; i7++) {
                    ((C2088c) arrayList.get(i7)).m4639b(c1749e);
                }
                break;
        }
    }
}

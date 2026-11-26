package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ScrollingTabContainerView;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import p192z4.C2318l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.m */
/* loaded from: classes.dex */
public final class C0376m extends AnimatorListenerAdapter {

    /* renamed from: a */
    public final /* synthetic */ int f2060a;

    /* renamed from: b */
    public boolean f2061b;

    /* renamed from: c */
    public final /* synthetic */ Object f2062c;

    public /* synthetic */ C0376m(int i7, Object obj) {
        this.f2060a = i7;
        this.f2062c = obj;
        this.f2061b = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f2060a) {
            case 0:
                this.f2061b = true;
                break;
            case 1:
                this.f2061b = true;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f2060a) {
            case 0:
                C0382o c0382o = (C0382o) this.f2062c;
                if (!this.f2061b) {
                    if (((Float) c0382o.f2107z.getAnimatedValue()).floatValue() != 0.0f) {
                        c0382o.f2080A = 2;
                        c0382o.f2100s.invalidate();
                        break;
                    } else {
                        c0382o.f2080A = 0;
                        c0382o.m1334f(0);
                        break;
                    }
                } else {
                    this.f2061b = false;
                    break;
                }
            case 1:
                ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.f2062c;
                if (!this.f2061b) {
                    scrollingTabContainerView.setVisibility(0);
                    break;
                }
                break;
            default:
                C2318l c2318l = (C2318l) this.f2062c;
                C2318l.m5082a(c2318l, this.f2061b ? 1.0f : 0.0f);
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = c2318l.f9454c;
                clippableRoundedCornerLayout.f3530c = null;
                clippableRoundedCornerLayout.f3531d = 0.0f;
                clippableRoundedCornerLayout.invalidate();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f2060a) {
            case 1:
                ((ScrollingTabContainerView) this.f2062c).setVisibility(0);
                this.f2061b = false;
                break;
            case 2:
                C2318l.m5082a((C2318l) this.f2062c, this.f2061b ? 0.0f : 1.0f);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public C0376m(C2318l c2318l, boolean z6) {
        this.f2060a = 2;
        this.f2062c = c2318l;
        this.f2061b = z6;
    }
}

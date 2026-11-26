package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.activity.AbstractC0068h;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.sekolah.cbt.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import p005a4.C0047a;
import p043f2.AbstractC0818b;
import p121p1.AbstractC1593j;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends AbstractC0818b {

    /* renamed from: d */
    public int f3137d;

    /* renamed from: e */
    public int f3138e;

    /* renamed from: f */
    public TimeInterpolator f3139f;

    /* renamed from: g */
    public TimeInterpolator f3140g;

    /* renamed from: k */
    public ViewPropertyAnimator f3144k;

    /* renamed from: c */
    public final LinkedHashSet f3136c = new LinkedHashSet();

    /* renamed from: h */
    public int f3141h = 0;

    /* renamed from: i */
    public int f3142i = 2;

    /* renamed from: j */
    public int f3143j = 0;

    public HideBottomViewOnScrollBehavior() {
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: l */
    public boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        this.f3141h = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.f3137d = AbstractC1593j.m3771e0(view.getContext(), R.attr.motionDurationLong2, 225);
        this.f3138e = AbstractC1593j.m3771e0(view.getContext(), R.attr.motionDurationMedium4, 175);
        this.f3139f = AbstractC1593j.m3772f0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8733d);
        this.f3140g = AbstractC1593j.m3772f0(view.getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8732c);
        return false;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: p */
    public final void mo1814p(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9, int[] iArr) {
        LinkedHashSet linkedHashSet = this.f3136c;
        if (i7 > 0) {
            if (this.f3142i == 1) {
                return;
            }
            ViewPropertyAnimator viewPropertyAnimator = this.f3144k;
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
                view.clearAnimation();
            }
            this.f3142i = 1;
            Iterator it = linkedHashSet.iterator();
            if (it.hasNext()) {
                throw AbstractC0068h.m147g(it);
            }
            this.f3144k = view.animate().translationY(this.f3141h + this.f3143j).setInterpolator(this.f3140g).setDuration(this.f3138e).setListener(new C0047a(0, this));
            return;
        }
        if (i7 >= 0 || this.f3142i == 2) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator2 = this.f3144k;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            view.clearAnimation();
        }
        this.f3142i = 2;
        Iterator it2 = linkedHashSet.iterator();
        if (it2.hasNext()) {
            throw AbstractC0068h.m147g(it2);
        }
        this.f3144k = view.animate().translationY(0).setInterpolator(this.f3139f).setDuration(this.f3137d).setListener(new C0047a(0, this));
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: t */
    public boolean mo1817t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i8) {
        return i7 == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}

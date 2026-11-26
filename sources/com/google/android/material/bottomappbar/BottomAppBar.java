package com.google.android.material.bottomappbar;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p014b4.C0507b;
import p014b4.C0508c;
import p014b4.C0510e;
import p014b4.C0511f;
import p014b4.C0513h;
import p014b4.C0514i;
import p014b4.RunnableC0506a;
import p014b4.RunnableC0512g;
import p015b5.C0515a;
import p015b5.C0525f;
import p015b5.C0529j;
import p015b5.C0532m;
import p015b5.C0535p;
import p043f2.C0821e;
import p043f2.InterfaceC0817a;
import p070i5.AbstractC1018a;
import p087l.C1254g3;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p126q.C1673t;
import p138r4.AbstractC1769e0;
import p138r4.C1771f0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class BottomAppBar extends Toolbar implements InterfaceC0817a {

    /* renamed from: x0 */
    public static final /* synthetic */ int f3152x0 = 0;

    /* renamed from: W */
    public Integer f3153W;

    /* renamed from: a0 */
    public final C0529j f3154a0;

    /* renamed from: b0 */
    public AnimatorSet f3155b0;

    /* renamed from: c0 */
    public AnimatorSet f3156c0;

    /* renamed from: d0 */
    public int f3157d0;

    /* renamed from: e0 */
    public int f3158e0;

    /* renamed from: f0 */
    public int f3159f0;

    /* renamed from: g0 */
    public final int f3160g0;

    /* renamed from: h0 */
    public int f3161h0;

    /* renamed from: i0 */
    public int f3162i0;

    /* renamed from: j0 */
    public final boolean f3163j0;

    /* renamed from: k0 */
    public boolean f3164k0;

    /* renamed from: l0 */
    public final boolean f3165l0;

    /* renamed from: m0 */
    public final boolean f3166m0;

    /* renamed from: n0 */
    public final boolean f3167n0;

    /* renamed from: o0 */
    public int f3168o0;

    /* renamed from: p0 */
    public boolean f3169p0;

    /* renamed from: q0 */
    public boolean f3170q0;

    /* renamed from: r0 */
    public Behavior f3171r0;

    /* renamed from: s0 */
    public int f3172s0;

    /* renamed from: t0 */
    public int f3173t0;

    /* renamed from: u0 */
    public int f3174u0;

    /* renamed from: v0 */
    public final C0507b f3175v0;

    /* renamed from: w0 */
    public final C0508c f3176w0;

    public BottomAppBar(Context context) {
        this(context, null);
    }

    /* renamed from: L */
    public static void m1838L(BottomAppBar bottomAppBar, View view) {
        C0821e c0821e = (C0821e) view.getLayoutParams();
        c0821e.f5139d = 17;
        int i7 = bottomAppBar.f3159f0;
        if (i7 == 1) {
            c0821e.f5139d = 49;
        }
        if (i7 == 0) {
            c0821e.f5139d |= 80;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f3172s0;
    }

    private int getFabAlignmentAnimationDuration() {
        return AbstractC1593j.m3771e0(getContext(), R.attr.motionDurationLong2, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m1844E(this.f3157d0);
    }

    private float getFabTranslationY() {
        if (this.f3159f0 == 1) {
            return -getTopEdgeTreatment().f2882h;
        }
        return m1842C() != null ? (-((getMeasuredHeight() + getBottomInset()) - r0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f3174u0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f3173t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0514i getTopEdgeTreatment() {
        return (C0514i) this.f3154a0.f2921c.f2902a.f2968i;
    }

    /* renamed from: C */
    public final View m1842C() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        List list = (List) ((C1673t) coordinatorLayout.f1277d.f1464d).get(this);
        ArrayList arrayList = coordinatorLayout.f1279f;
        arrayList.clear();
        if (list != null) {
            arrayList.addAll(list);
        }
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            View view = (View) obj;
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: D */
    public final int m1843D(ActionMenuView actionMenuView, int i7, boolean z6) throws Resources.NotFoundException {
        int dimensionPixelOffset = 0;
        if (this.f3162i0 != 1 && (i7 != 1 || !z6)) {
            return 0;
        }
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        int measuredWidth = zM4091l ? getMeasuredWidth() : 0;
        for (int i8 = 0; i8 < getChildCount(); i8++) {
            View childAt = getChildAt(i8);
            if ((childAt.getLayoutParams() instanceof C1254g3) && (((C1254g3) childAt.getLayoutParams()).f6261a & 8388615) == 8388611) {
                measuredWidth = zM4091l ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM4091l ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i9 = zM4091l ? this.f3173t0 : -this.f3174u0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!zM4091l) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i9) + dimensionPixelOffset);
    }

    /* renamed from: E */
    public final float m1844E(int i7) {
        boolean zM4091l = AbstractC1769e0.m4091l(this);
        if (i7 != 1) {
            return 0.0f;
        }
        View viewM1842C = m1842C();
        int i8 = zM4091l ? this.f3174u0 : this.f3173t0;
        return ((getMeasuredWidth() / 2) - ((this.f3161h0 == -1 || viewM1842C == null) ? this.f3160g0 + i8 : ((viewM1842C.getMeasuredWidth() / 2) + this.f3161h0) + i8)) * (zM4091l ? -1 : 1);
    }

    /* renamed from: F */
    public final boolean m1845F() {
        View viewM1842C = m1842C();
        FloatingActionButton floatingActionButton = viewM1842C instanceof FloatingActionButton ? (FloatingActionButton) viewM1842C : null;
        return floatingActionButton != null && floatingActionButton.m1964i();
    }

    /* renamed from: G */
    public final void m1846G(int i7, boolean z6) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4316c(this)) {
            this.f3169p0 = false;
            int i8 = this.f3168o0;
            if (i8 != 0) {
                this.f3168o0 = 0;
                getMenu().clear();
                mo258m(i8);
                return;
            }
            return;
        }
        AnimatorSet animatorSet = this.f3156c0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m1845F()) {
            i7 = 0;
            z6 = false;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        int i9 = 2;
        if (actionMenuView != null) {
            float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
            objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
            if (Math.abs(actionMenuView.getTranslationX() - m1843D(actionMenuView, i7, z6)) > 1.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
                objectAnimatorOfFloat2.addListener(new C0511f(this, actionMenuView, i7, z6));
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
                arrayList.add(animatorSet2);
            } else if (actionMenuView.getAlpha() < 1.0f) {
                arrayList.add(objectAnimatorOfFloat);
            }
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(arrayList);
        this.f3156c0 = animatorSet3;
        animatorSet3.addListener(new C0507b(this, i9));
        this.f3156c0.start();
    }

    /* renamed from: H */
    public final void m1847H() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f3156c0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m1845F()) {
            m1850K(actionMenuView, this.f3157d0, this.f3170q0, false);
        } else {
            m1850K(actionMenuView, 0, false, false);
        }
    }

    /* renamed from: I */
    public final void m1848I() {
        getTopEdgeTreatment().f2883i = getFabTranslationX();
        this.f3154a0.m1759n((this.f3170q0 && m1845F() && this.f3159f0 == 1) ? 1.0f : 0.0f);
        View viewM1842C = m1842C();
        if (viewM1842C != null) {
            viewM1842C.setTranslationY(getFabTranslationY());
            viewM1842C.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: J */
    public final void m1849J(int i7) {
        float f7 = i7;
        if (f7 != getTopEdgeTreatment().f2881g) {
            getTopEdgeTreatment().f2881g = f7;
            this.f3154a0.invalidateSelf();
        }
    }

    /* renamed from: K */
    public final void m1850K(ActionMenuView actionMenuView, int i7, boolean z6, boolean z7) {
        RunnableC0512g runnableC0512g = new RunnableC0512g(this, actionMenuView, i7, z6);
        if (z7) {
            actionMenuView.post(runnableC0512g);
        } else {
            runnableC0512g.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        return this.f3154a0.f2921c.f2906e;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f2882h;
    }

    public int getFabAlignmentMode() {
        return this.f3157d0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f3161h0;
    }

    public int getFabAnchorMode() {
        return this.f3159f0;
    }

    public int getFabAnimationMode() {
        return this.f3158e0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f2880f;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f2879e;
    }

    public boolean getHideOnScroll() {
        return this.f3164k0;
    }

    public int getMenuAlignmentMode() {
        return this.f3162i0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m30p0(this, this.f3154a0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        if (z6) {
            AnimatorSet animatorSet = this.f3156c0;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f3155b0;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            m1848I();
            View viewM1842C = m1842C();
            if (viewM1842C != null) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1900k0.m4316c(viewM1842C)) {
                    viewM1842C.post(new RunnableC0506a(0, viewM1842C));
                }
            }
        }
        m1847H();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0513h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0513h c0513h = (C0513h) parcelable;
        super.onRestoreInstanceState(c0513h.f90c);
        this.f3157d0 = c0513h.f2877e;
        this.f3170q0 = c0513h.f2878f;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0513h c0513h = new C0513h(super.onSaveInstanceState());
        c0513h.f2877e = this.f3157d0;
        c0513h.f2878f = this.f3170q0;
        return c0513h;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        AbstractC1428b.m3424h(this.f3154a0, colorStateList);
    }

    public void setCradleVerticalOffset(float f7) {
        if (f7 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m1733p(f7);
            this.f3154a0.invalidateSelf();
            m1848I();
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        C0529j c0529j = this.f3154a0;
        c0529j.m1757l(f7);
        int iM1753h = c0529j.f2921c.f2916o - c0529j.m1753h();
        Behavior behavior = getBehavior();
        behavior.f3143j = iM1753h;
        if (behavior.f3142i == 1) {
            setTranslationY(behavior.f3141h + iM1753h);
        }
    }

    public void setFabAlignmentMode(int i7) {
        setFabAlignmentModeAndReplaceMenu(i7, 0);
    }

    public void setFabAlignmentModeAndReplaceMenu(int i7, int i8) {
        this.f3168o0 = i8;
        int i9 = 1;
        this.f3169p0 = true;
        m1846G(i7, this.f3170q0);
        if (this.f3157d0 != i7) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4316c(this)) {
                AnimatorSet animatorSet = this.f3155b0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                ArrayList arrayList = new ArrayList();
                if (this.f3158e0 == 1) {
                    View viewM1842C = m1842C();
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewM1842C instanceof FloatingActionButton ? (FloatingActionButton) viewM1842C : null, "translationX", m1844E(i7));
                    objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
                    arrayList.add(objectAnimatorOfFloat);
                } else {
                    View viewM1842C2 = m1842C();
                    FloatingActionButton floatingActionButton = viewM1842C2 instanceof FloatingActionButton ? (FloatingActionButton) viewM1842C2 : null;
                    if (floatingActionButton != null && !floatingActionButton.m1963h()) {
                        floatingActionButton.m1962g(new C0510e(this, i7), true);
                    }
                }
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(arrayList);
                animatorSet2.setInterpolator(AbstractC1593j.m3772f0(getContext(), R.attr.motionEasingEmphasizedInterpolator, AbstractC2156a.f8730a));
                this.f3155b0 = animatorSet2;
                animatorSet2.addListener(new C0507b(this, i9));
                this.f3155b0.start();
            }
        }
        this.f3157d0 = i7;
    }

    public void setFabAlignmentModeEndMargin(int i7) {
        if (this.f3161h0 != i7) {
            this.f3161h0 = i7;
            m1848I();
        }
    }

    public void setFabAnchorMode(int i7) {
        this.f3159f0 = i7;
        m1848I();
        View viewM1842C = m1842C();
        if (viewM1842C != null) {
            m1838L(this, viewM1842C);
            viewM1842C.requestLayout();
            this.f3154a0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i7) {
        this.f3158e0 = i7;
    }

    public void setFabCornerSize(float f7) {
        if (f7 != getTopEdgeTreatment().f2884j) {
            getTopEdgeTreatment().f2884j = f7;
            this.f3154a0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(float f7) {
        if (f7 != getFabCradleMargin()) {
            getTopEdgeTreatment().f2880f = f7;
            this.f3154a0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(float f7) {
        if (f7 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().f2879e = f7;
            this.f3154a0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z6) {
        this.f3164k0 = z6;
    }

    public void setMenuAlignmentMode(int i7) {
        if (this.f3162i0 != i7) {
            this.f3162i0 = i7;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m1850K(actionMenuView, this.f3157d0, m1845F(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f3153W != null) {
            drawable = drawable.mutate();
            AbstractC1428b.m3423g(drawable, this.f3153W.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i7) {
        this.f3153W = Integer.valueOf(i7);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.bottomAppBarStyle);
    }

    @Override // p043f2.InterfaceC0817a
    public Behavior getBehavior() {
        if (this.f3171r0 == null) {
            this.f3171r0 = new Behavior();
        }
        return this.f3171r0;
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: l */
        public final Rect f3177l;

        /* renamed from: m */
        public WeakReference f3178m;

        /* renamed from: n */
        public int f3179n;

        /* renamed from: o */
        public final ViewOnLayoutChangeListenerC0574a f3180o;

        public Behavior() {
            this.f3180o = new ViewOnLayoutChangeListenerC0574a(this);
            this.f3177l = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, p043f2.AbstractC0818b
        /* renamed from: l */
        public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f3178m = new WeakReference(bottomAppBar);
            int i8 = BottomAppBar.f3152x0;
            View viewM1842C = bottomAppBar.m1842C();
            if (viewM1842C != null) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (!AbstractC1900k0.m4316c(viewM1842C)) {
                    BottomAppBar.m1838L(bottomAppBar, viewM1842C);
                    this.f3179n = ((ViewGroup.MarginLayoutParams) ((C0821e) viewM1842C.getLayoutParams())).bottomMargin;
                    if (viewM1842C instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) viewM1842C;
                        if (bottomAppBar.f3159f0 == 0 && bottomAppBar.f3163j0) {
                            AbstractC1909n0.m4356s(floatingActionButton, 0.0f);
                            floatingActionButton.setCompatElevation(0.0f);
                        }
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.m1958c(bottomAppBar.f3175v0);
                        floatingActionButton.m1959d(new C0507b(bottomAppBar, 3));
                        floatingActionButton.m1960e(bottomAppBar.f3176w0);
                    }
                    viewM1842C.addOnLayoutChangeListener(this.f3180o);
                    bottomAppBar.m1848I();
                }
            }
            coordinatorLayout.m754u(i7, bottomAppBar);
            super.mo1811l(coordinatorLayout, bottomAppBar, i7);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, p043f2.AbstractC0818b
        /* renamed from: t */
        public final boolean mo1817t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i8) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            return bottomAppBar.getHideOnScroll() && super.mo1817t(coordinatorLayout, bottomAppBar, view2, view3, i7, i8);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f3180o = new ViewOnLayoutChangeListenerC0574a(this);
            this.f3177l = new Rect();
        }
    }

    public BottomAppBar(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_BottomAppBar), attributeSet, i7);
        C0529j c0529j = new C0529j();
        this.f3154a0 = c0529j;
        int i8 = 0;
        this.f3168o0 = 0;
        this.f3169p0 = false;
        this.f3170q0 = true;
        this.f3175v0 = new C0507b(this, i8);
        this.f3176w0 = new C0508c(this);
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8265e, i7, R.style.Widget_MaterialComponents_BottomAppBar, new int[0]);
        ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context2, typedArrayM4092m, 1);
        if (typedArrayM4092m.hasValue(12)) {
            setNavigationIconTint(typedArrayM4092m.getColor(12, -1));
        }
        int dimensionPixelSize = typedArrayM4092m.getDimensionPixelSize(2, 0);
        float dimensionPixelOffset = typedArrayM4092m.getDimensionPixelOffset(7, 0);
        float dimensionPixelOffset2 = typedArrayM4092m.getDimensionPixelOffset(8, 0);
        float dimensionPixelOffset3 = typedArrayM4092m.getDimensionPixelOffset(9, 0);
        this.f3157d0 = typedArrayM4092m.getInt(3, 0);
        this.f3158e0 = typedArrayM4092m.getInt(6, 0);
        this.f3159f0 = typedArrayM4092m.getInt(5, 1);
        this.f3163j0 = typedArrayM4092m.getBoolean(16, true);
        this.f3162i0 = typedArrayM4092m.getInt(11, 0);
        this.f3164k0 = typedArrayM4092m.getBoolean(10, false);
        this.f3165l0 = typedArrayM4092m.getBoolean(13, false);
        this.f3166m0 = typedArrayM4092m.getBoolean(14, false);
        this.f3167n0 = typedArrayM4092m.getBoolean(15, false);
        this.f3161h0 = typedArrayM4092m.getDimensionPixelOffset(4, -1);
        boolean z6 = typedArrayM4092m.getBoolean(0, true);
        typedArrayM4092m.recycle();
        this.f3160g0 = getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fabOffsetEndMode);
        C0514i c0514i = new C0514i(i8);
        c0514i.f2884j = -1.0f;
        c0514i.f2880f = dimensionPixelOffset;
        c0514i.f2879e = dimensionPixelOffset2;
        c0514i.m1733p(dimensionPixelOffset3);
        c0514i.f2883i = 0.0f;
        C0532m c0532m = new C0532m();
        C0532m c0532m2 = new C0532m();
        C0532m c0532m3 = new C0532m();
        C0532m c0532m4 = new C0532m();
        C0515a c0515a = new C0515a(0.0f);
        C0515a c0515a2 = new C0515a(0.0f);
        C0515a c0515a3 = new C0515a(0.0f);
        C0515a c0515a4 = new C0515a(0.0f);
        int i9 = 0;
        C0525f c0525f = new C0525f(i9);
        C0525f c0525f2 = new C0525f(i9);
        C0525f c0525f3 = new C0525f(i9);
        C0535p c0535p = new C0535p();
        c0535p.f2960a = c0532m;
        c0535p.f2961b = c0532m2;
        c0535p.f2962c = c0532m3;
        c0535p.f2963d = c0532m4;
        c0535p.f2964e = c0515a;
        c0535p.f2965f = c0515a2;
        c0535p.f2966g = c0515a3;
        c0535p.f2967h = c0515a4;
        c0535p.f2968i = c0514i;
        c0535p.f2969j = c0525f;
        c0535p.f2970k = c0525f2;
        c0535p.f2971l = c0525f3;
        c0529j.setShapeAppearanceModel(c0535p);
        if (z6) {
            c0529j.m1762q(2);
        } else {
            c0529j.m1762q(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        Paint.Style style = Paint.Style.FILL;
        c0529j.m1760o();
        c0529j.m1756k(context2);
        setElevation(dimensionPixelSize);
        AbstractC1428b.m3424h(c0529j, colorStateListM3792v);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(this, c0529j);
        C0508c c0508c = new C0508c(this);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC2085a.f8288w, i7, R.style.Widget_MaterialComponents_BottomAppBar);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(3, false);
        boolean z8 = typedArrayObtainStyledAttributes.getBoolean(4, false);
        boolean z9 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        typedArrayObtainStyledAttributes.recycle();
        AbstractC1769e0.m4085f(this, new C1771f0(z7, z8, z9, c0508c));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}

package com.google.android.material.sidesheet;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.AbstractC0068h;
import androidx.activity.C0062b;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p005a4.C0047a;
import p013b3.C0505d;
import p015b5.C0515a;
import p015b5.C0529j;
import p015b5.C0533n;
import p015b5.C0535p;
import p021c5.C0557a;
import p021c5.C0561e;
import p021c5.C0562f;
import p021c5.C0563g;
import p021c5.RunnableC0559c;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p153t4.C1966i;
import p153t4.InterfaceC1959b;
import p158u2.C1988h;
import p158u2.InterfaceC2005y;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SideSheetBehavior<V extends View> extends AbstractC0818b implements InterfaceC1959b {

    /* renamed from: c */
    public AbstractC0000a f3735c;

    /* renamed from: d */
    public final C0529j f3736d;

    /* renamed from: e */
    public final ColorStateList f3737e;

    /* renamed from: f */
    public final C0535p f3738f;

    /* renamed from: g */
    public final C0563g f3739g;

    /* renamed from: h */
    public final float f3740h;

    /* renamed from: i */
    public final boolean f3741i;

    /* renamed from: j */
    public int f3742j;

    /* renamed from: k */
    public C0505d f3743k;

    /* renamed from: l */
    public boolean f3744l;

    /* renamed from: m */
    public final float f3745m;

    /* renamed from: n */
    public int f3746n;

    /* renamed from: o */
    public int f3747o;

    /* renamed from: p */
    public int f3748p;

    /* renamed from: q */
    public int f3749q;

    /* renamed from: r */
    public WeakReference f3750r;

    /* renamed from: s */
    public WeakReference f3751s;

    /* renamed from: t */
    public final int f3752t;

    /* renamed from: u */
    public VelocityTracker f3753u;

    /* renamed from: v */
    public C1966i f3754v;

    /* renamed from: w */
    public int f3755w;

    /* renamed from: x */
    public final LinkedHashSet f3756x;

    /* renamed from: y */
    public final C0561e f3757y;

    public SideSheetBehavior() {
        this.f3739g = new C0563g(this);
        this.f3741i = true;
        this.f3742j = 5;
        this.f3745m = 0.1f;
        this.f3752t = -1;
        this.f3756x = new LinkedHashSet();
        this.f3757y = new C0561e(this, 0);
    }

    /* renamed from: A */
    public final void m2010A() {
        View view;
        WeakReference weakReference = this.f3750r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        AbstractC1945z0.m4471m(262144, view);
        AbstractC1945z0.m4467i(0, view);
        AbstractC1945z0.m4471m(1048576, view);
        AbstractC1945z0.m4467i(0, view);
        final int i7 = 5;
        if (this.f3742j != 5) {
            AbstractC1945z0.m4472n(view, C1988h.f7985n, null, new InterfaceC2005y() { // from class: c5.b
                @Override // p158u2.InterfaceC2005y
                /* renamed from: d */
                public final boolean mo77d(View view2) {
                    this.f3031c.m2011w(i7);
                    return true;
                }
            });
        }
        final int i8 = 3;
        if (this.f3742j != 3) {
            AbstractC1945z0.m4472n(view, C1988h.f7983l, null, new InterfaceC2005y() { // from class: c5.b
                @Override // p158u2.InterfaceC2005y
                /* renamed from: d */
                public final boolean mo77d(View view2) {
                    this.f3031c.m2011w(i8);
                    return true;
                }
            });
        }
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: a */
    public final void mo1870a() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        C1966i c1966i = this.f3754v;
        if (c1966i == null) {
            return;
        }
        C0062b c0062b = c1966i.f7913f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        c1966i.f7913f = null;
        int i7 = 5;
        if (c0062b == null || Build.VERSION.SDK_INT < 34) {
            m2011w(5);
            return;
        }
        AbstractC0000a abstractC0000a = this.f3735c;
        if (abstractC0000a != null && abstractC0000a.mo49N() != 0) {
            i7 = 3;
        }
        C0047a c0047a = new C0047a(1, this);
        WeakReference weakReference = this.f3751s;
        final View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            final int iMo73y = this.f3735c.mo73y(marginLayoutParams);
            animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: c5.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f3036a.f3735c.mo71w0(marginLayoutParams, AbstractC2156a.m4805c(iMo73y, valueAnimator.getAnimatedFraction(), 0));
                    view.requestLayout();
                }
            };
        }
        c1966i.m4484b(c0062b, i7, c0047a, animatorUpdateListener);
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: b */
    public final void mo1871b(C0062b c0062b) {
        C1966i c1966i = this.f3754v;
        if (c1966i == null) {
            return;
        }
        c1966i.f7913f = c0062b;
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: c */
    public final void mo1872c(C0062b c0062b) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C1966i c1966i = this.f3754v;
        if (c1966i == null) {
            return;
        }
        AbstractC0000a abstractC0000a = this.f3735c;
        int i7 = (abstractC0000a == null || abstractC0000a.mo49N() == 0) ? 5 : 3;
        C0062b c0062b2 = c1966i.f7913f;
        c1966i.f7913f = c0062b;
        if (c0062b2 != null) {
            c1966i.m4485c(i7, c0062b.f131c, c0062b.f132d == 0);
        }
        WeakReference weakReference = this.f3750r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.f3750r.get();
        WeakReference weakReference2 = this.f3751s;
        View view2 = weakReference2 != null ? (View) weakReference2.get() : null;
        if (view2 == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) == null) {
            return;
        }
        this.f3735c.mo71w0(marginLayoutParams, (int) ((view.getScaleX() * this.f3746n) + this.f3749q));
        view2.requestLayout();
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: d */
    public final void mo1873d() {
        C1966i c1966i = this.f3754v;
        if (c1966i == null) {
            return;
        }
        c1966i.m4483a();
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: g */
    public final void mo1874g(C0821e c0821e) {
        this.f3750r = null;
        this.f3743k = null;
        this.f3754v = null;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: j */
    public final void mo1875j() {
        this.f3750r = null;
        this.f3743k = null;
        this.f3754v = null;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: k */
    public final boolean mo1833k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        C0505d c0505d;
        VelocityTracker velocityTracker;
        if ((!view.isShown() && AbstractC1945z0.m4463e(view) == null) || !this.f3741i) {
            this.f3744l = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.f3753u) != null) {
            velocityTracker.recycle();
            this.f3753u = null;
        }
        if (this.f3753u == null) {
            this.f3753u = VelocityTracker.obtain();
        }
        this.f3753u.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.f3755w = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.f3744l) {
            this.f3744l = false;
            return false;
        }
        return (this.f3744l || (c0505d = this.f3743k) == null || !c0505d.m1726q(motionEvent)) ? false : true;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: l */
    public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
        View view2;
        View view3;
        int i8;
        View viewFindViewById;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int i9 = 1;
        if (AbstractC1889h0.m4271b(coordinatorLayout) && !AbstractC1889h0.m4271b(view)) {
            view.setFitsSystemWindows(true);
        }
        WeakReference weakReference = this.f3750r;
        C0529j c0529j = this.f3736d;
        int iMo47K = 0;
        if (weakReference == null) {
            this.f3750r = new WeakReference(view);
            this.f3754v = new C1966i(view);
            if (c0529j != null) {
                AbstractC1889h0.m4286q(view, c0529j);
                float fM4346i = this.f3740h;
                if (fM4346i == -1.0f) {
                    fM4346i = AbstractC1909n0.m4346i(view);
                }
                c0529j.m1757l(fM4346i);
            } else {
                ColorStateList colorStateList = this.f3737e;
                if (colorStateList != null) {
                    AbstractC1909n0.m4354q(view, colorStateList);
                }
            }
            int i10 = this.f3742j == 5 ? 4 : 0;
            if (view.getVisibility() != i10) {
                view.setVisibility(i10);
            }
            m2010A();
            if (AbstractC1889h0.m4272c(view) == 0) {
                AbstractC1889h0.m4288s(view, 1);
            }
            if (AbstractC1945z0.m4463e(view) == null) {
                AbstractC1945z0.m4475q(view, view.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        int i11 = Gravity.getAbsoluteGravity(((C0821e) view.getLayoutParams()).f5138c, i7) == 3 ? 1 : 0;
        AbstractC0000a abstractC0000a = this.f3735c;
        if (abstractC0000a == null || abstractC0000a.mo49N() != i11) {
            C0821e c0821e = null;
            C0535p c0535p = this.f3738f;
            if (i11 == 0) {
                this.f3735c = new C0557a(this, i9);
                if (c0535p != null) {
                    WeakReference weakReference2 = this.f3750r;
                    if (weakReference2 != null && (view3 = (View) weakReference2.get()) != null && (view3.getLayoutParams() instanceof C0821e)) {
                        c0821e = (C0821e) view3.getLayoutParams();
                    }
                    if (c0821e == null || ((ViewGroup.MarginLayoutParams) c0821e).rightMargin <= 0) {
                        C0533n c0533nM1776g = c0535p.m1776g();
                        c0533nM1776g.f2952f = new C0515a(0.0f);
                        c0533nM1776g.f2953g = new C0515a(0.0f);
                        C0535p c0535pM1768a = c0533nM1776g.m1768a();
                        if (c0529j != null) {
                            c0529j.setShapeAppearanceModel(c0535pM1768a);
                        }
                    }
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalArgumentException(AbstractC2233g0.m4894a("Invalid sheet edge position value: ", i11, ". Must be 0 or 1."));
                }
                this.f3735c = new C0557a(this, iMo47K);
                if (c0535p != null) {
                    WeakReference weakReference3 = this.f3750r;
                    if (weakReference3 != null && (view2 = (View) weakReference3.get()) != null && (view2.getLayoutParams() instanceof C0821e)) {
                        c0821e = (C0821e) view2.getLayoutParams();
                    }
                    if (c0821e == null || ((ViewGroup.MarginLayoutParams) c0821e).leftMargin <= 0) {
                        C0533n c0533nM1776g2 = c0535p.m1776g();
                        c0533nM1776g2.f2951e = new C0515a(0.0f);
                        c0533nM1776g2.f2954h = new C0515a(0.0f);
                        C0535p c0535pM1768a2 = c0533nM1776g2.m1768a();
                        if (c0529j != null) {
                            c0529j.setShapeAppearanceModel(c0535pM1768a2);
                        }
                    }
                }
            }
        }
        if (this.f3743k == null) {
            this.f3743k = new C0505d(coordinatorLayout.getContext(), coordinatorLayout, this.f3757y);
        }
        int iMo47K2 = this.f3735c.mo47K(view);
        coordinatorLayout.m754u(i7, view);
        this.f3747o = coordinatorLayout.getWidth();
        this.f3748p = this.f3735c.mo48M(coordinatorLayout);
        this.f3746n = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.f3749q = marginLayoutParams != null ? this.f3735c.mo65k(marginLayoutParams) : 0;
        int i12 = this.f3742j;
        if (i12 == 1 || i12 == 2) {
            iMo47K = iMo47K2 - this.f3735c.mo47K(view);
        } else if (i12 != 3) {
            if (i12 != 5) {
                throw new IllegalStateException("Unexpected value: " + this.f3742j);
            }
            iMo47K = this.f3735c.mo44C();
        }
        view.offsetLeftAndRight(iMo47K);
        if (this.f3751s == null && (i8 = this.f3752t) != -1 && (viewFindViewById = coordinatorLayout.findViewById(i8)) != null) {
            this.f3751s = new WeakReference(viewFindViewById);
        }
        Iterator it = this.f3756x.iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                throw new ClassCastException();
            }
        }
        return true;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: m */
    public final boolean mo1812m(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i7, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i8, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i9, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height));
        return true;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: r */
    public final void mo1815r(View view, Parcelable parcelable) {
        int i7 = ((C0562f) parcelable).f3042e;
        if (i7 == 1 || i7 == 2) {
            i7 = 5;
        }
        this.f3742j = i7;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: s */
    public final Parcelable mo1816s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C0562f(this);
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: v */
    public final boolean mo1834v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f3742j == 1 && actionMasked == 0) {
            return true;
        }
        if (m2013y()) {
            this.f3743k.m1719j(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.f3753u) != null) {
            velocityTracker.recycle();
            this.f3753u = null;
        }
        if (this.f3753u == null) {
            this.f3753u = VelocityTracker.obtain();
        }
        this.f3753u.addMovement(motionEvent);
        if (m2013y() && actionMasked == 2 && !this.f3744l && m2013y()) {
            float fAbs = Math.abs(this.f3755w - motionEvent.getX());
            C0505d c0505d = this.f3743k;
            if (fAbs > c0505d.f2839b) {
                c0505d.m1711b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f3744l;
    }

    /* renamed from: w */
    public final void m2011w(int i7) {
        if (i7 == 1 || i7 == 2) {
            throw new IllegalArgumentException(AbstractC0068h.m152l(new StringBuilder("STATE_"), i7 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = this.f3750r;
        if (weakReference == null || weakReference.get() == null) {
            m2012x(i7);
            return;
        }
        View view = (View) this.f3750r.get();
        RunnableC0559c runnableC0559c = new RunnableC0559c(i7, 0, this);
        ViewParent parent = view.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4315b(view)) {
                view.post(runnableC0559c);
                return;
            }
        }
        runnableC0559c.run();
    }

    /* renamed from: x */
    public final void m2012x(int i7) {
        View view;
        if (this.f3742j == i7) {
            return;
        }
        this.f3742j = i7;
        WeakReference weakReference = this.f3750r;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        int i8 = this.f3742j == 5 ? 4 : 0;
        if (view.getVisibility() != i8) {
            view.setVisibility(i8);
        }
        Iterator it = this.f3756x.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        m2010A();
    }

    /* renamed from: y */
    public final boolean m2013y() {
        if (this.f3743k != null) {
            return this.f3741i || this.f3742j == 1;
        }
        return false;
    }

    /* renamed from: z */
    public final void m2014z(View view, int i7, boolean z6) {
        int iMo43B;
        if (i7 == 3) {
            iMo43B = this.f3735c.mo43B();
        } else {
            if (i7 != 5) {
                throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Invalid state to get outer edge offset: "));
            }
            iMo43B = this.f3735c.mo44C();
        }
        C0505d c0505d = this.f3743k;
        if (c0505d == null || (!z6 ? c0505d.m1727r(view, iMo43B, view.getTop()) : c0505d.m1725p(iMo43B, view.getTop()))) {
            m2012x(i7);
        } else {
            m2012x(2);
            this.f3739g.m1790a(i7);
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        this.f3739g = new C0563g(this);
        this.f3741i = true;
        this.f3742j = 5;
        this.f3745m = 0.1f;
        this.f3752t = -1;
        this.f3756x = new LinkedHashSet();
        this.f3757y = new C0561e(this, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8255Y);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f3737e = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f3738f = C0535p.m1773d(context, attributeSet, 0, R.style.Widget_Material3_SideSheet).m1768a();
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(5, -1);
            this.f3752t = resourceId;
            WeakReference weakReference = this.f3751s;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f3751s = null;
            WeakReference weakReference2 = this.f3750r;
            if (weakReference2 != null) {
                View view = (View) weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    if (AbstractC1900k0.m4316c(view)) {
                        view.requestLayout();
                    }
                }
            }
        }
        C0535p c0535p = this.f3738f;
        if (c0535p != null) {
            C0529j c0529j = new C0529j(c0535p);
            this.f3736d = c0529j;
            c0529j.m1756k(context);
            ColorStateList colorStateList = this.f3737e;
            if (colorStateList != null) {
                this.f3736d.m1758m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f3736d.setTint(typedValue.data);
            }
        }
        this.f3740h = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        this.f3741i = typedArrayObtainStyledAttributes.getBoolean(4, true);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}

package com.google.android.material.bottomsheet;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import androidx.activity.AbstractC0068h;
import androidx.activity.C0062b;
import androidx.activity.RunnableC0069i;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import p005a4.C0047a;
import p013b3.C0505d;
import p015b5.C0529j;
import p015b5.C0535p;
import p021c5.C0561e;
import p021c5.C0563g;
import p025d0.C0683m;
import p027d2.C0703g;
import p029d4.C0724a;
import p029d4.C0725b;
import p029d4.C0726c;
import p029d4.C0728e;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p068i3.C1006a;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1860a;
import p151t2.C1868c;
import p151t2.C1907m1;
import p151t2.C1910n1;
import p151t2.ViewOnApplyWindowInsetsListenerC1904l1;
import p153t4.C1963f;
import p153t4.InterfaceC1959b;
import p158u2.C1988h;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class BottomSheetBehavior<V extends View> extends AbstractC0818b implements InterfaceC1959b {

    /* renamed from: A */
    public final C0535p f3188A;

    /* renamed from: B */
    public boolean f3189B;

    /* renamed from: C */
    public final C0563g f3190C;

    /* renamed from: D */
    public final ValueAnimator f3191D;

    /* renamed from: E */
    public final int f3192E;

    /* renamed from: F */
    public int f3193F;

    /* renamed from: G */
    public int f3194G;

    /* renamed from: H */
    public final float f3195H;

    /* renamed from: I */
    public int f3196I;

    /* renamed from: J */
    public final float f3197J;

    /* renamed from: K */
    public boolean f3198K;

    /* renamed from: L */
    public boolean f3199L;

    /* renamed from: M */
    public final boolean f3200M;

    /* renamed from: N */
    public int f3201N;

    /* renamed from: O */
    public C0505d f3202O;

    /* renamed from: P */
    public boolean f3203P;

    /* renamed from: Q */
    public int f3204Q;

    /* renamed from: R */
    public boolean f3205R;

    /* renamed from: S */
    public final float f3206S;

    /* renamed from: T */
    public int f3207T;

    /* renamed from: U */
    public int f3208U;

    /* renamed from: V */
    public int f3209V;

    /* renamed from: W */
    public WeakReference f3210W;

    /* renamed from: X */
    public WeakReference f3211X;

    /* renamed from: Y */
    public WeakReference f3212Y;

    /* renamed from: Z */
    public final ArrayList f3213Z;

    /* renamed from: a0 */
    public VelocityTracker f3214a0;

    /* renamed from: b0 */
    public C1963f f3215b0;

    /* renamed from: c */
    public final int f3216c;

    /* renamed from: c0 */
    public int f3217c0;

    /* renamed from: d */
    public boolean f3218d;

    /* renamed from: d0 */
    public int f3219d0;

    /* renamed from: e */
    public final float f3220e;

    /* renamed from: e0 */
    public boolean f3221e0;

    /* renamed from: f */
    public final int f3222f;

    /* renamed from: f0 */
    public HashMap f3223f0;

    /* renamed from: g */
    public int f3224g;

    /* renamed from: g0 */
    public final SparseIntArray f3225g0;

    /* renamed from: h */
    public boolean f3226h;

    /* renamed from: h0 */
    public final C0561e f3227h0;

    /* renamed from: i */
    public int f3228i;

    /* renamed from: j */
    public final int f3229j;

    /* renamed from: k */
    public final C0529j f3230k;

    /* renamed from: l */
    public final ColorStateList f3231l;

    /* renamed from: m */
    public final int f3232m;

    /* renamed from: n */
    public final int f3233n;

    /* renamed from: o */
    public int f3234o;

    /* renamed from: p */
    public final boolean f3235p;

    /* renamed from: q */
    public final boolean f3236q;

    /* renamed from: r */
    public final boolean f3237r;

    /* renamed from: s */
    public final boolean f3238s;

    /* renamed from: t */
    public final boolean f3239t;

    /* renamed from: u */
    public final boolean f3240u;

    /* renamed from: v */
    public final boolean f3241v;

    /* renamed from: w */
    public final boolean f3242w;

    /* renamed from: x */
    public int f3243x;

    /* renamed from: y */
    public int f3244y;

    /* renamed from: z */
    public final boolean f3245z;

    public BottomSheetBehavior() {
        this.f3216c = 0;
        this.f3218d = true;
        this.f3232m = -1;
        this.f3233n = -1;
        this.f3190C = new C0563g(this);
        this.f3195H = 0.5f;
        this.f3197J = -1.0f;
        this.f3200M = true;
        this.f3201N = 4;
        this.f3206S = 0.1f;
        this.f3213Z = new ArrayList();
        this.f3219d0 = -1;
        this.f3225g0 = new SparseIntArray();
        this.f3227h0 = new C0561e(this, 1);
    }

    /* renamed from: B */
    public static View m1853B(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1909n0.m4353p(view)) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewM1853B = m1853B(viewGroup.getChildAt(i7));
            if (viewM1853B != null) {
                return viewM1853B;
            }
        }
        return null;
    }

    /* renamed from: C */
    public static int m1854C(int i7, int i8, int i9, int i10) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, i8, i10);
        if (i9 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i9), 1073741824);
        }
        if (size != 0) {
            i9 = Math.min(size, i9);
        }
        return View.MeasureSpec.makeMeasureSpec(i9, Integer.MIN_VALUE);
    }

    /* renamed from: A */
    public final void m1855A(int i7) {
        if (((View) this.f3210W.get()) != null) {
            ArrayList arrayList = this.f3213Z;
            if (arrayList.isEmpty()) {
                return;
            }
            int i8 = this.f3196I;
            if (i7 <= i8 && i8 != m1856D()) {
                m1856D();
            }
            for (int i9 = 0; i9 < arrayList.size(); i9++) {
                ((C0728e) arrayList.get(i9)).getClass();
            }
        }
    }

    /* renamed from: D */
    public final int m1856D() {
        if (this.f3218d) {
            return this.f3193F;
        }
        return Math.max(this.f3192E, this.f3239t ? 0 : this.f3244y);
    }

    /* renamed from: E */
    public final int m1857E(int i7) {
        if (i7 == 3) {
            return m1856D();
        }
        if (i7 == 4) {
            return this.f3196I;
        }
        if (i7 == 5) {
            return this.f3209V;
        }
        if (i7 == 6) {
            return this.f3194G;
        }
        throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Invalid state to get top offset: "));
    }

    /* renamed from: F */
    public final boolean m1858F() {
        WeakReference weakReference = this.f3210W;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f3210W.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: G */
    public final void m1859G(BottomSheetDragHandleView bottomSheetDragHandleView) throws Resources.NotFoundException {
        WeakReference weakReference;
        if (bottomSheetDragHandleView != null || (weakReference = this.f3211X) == null) {
            this.f3211X = new WeakReference(bottomSheetDragHandleView);
            m1866N(1, bottomSheetDragHandleView);
        } else {
            m1880z(1, (View) weakReference.get());
            this.f3211X = null;
        }
    }

    /* renamed from: H */
    public final void m1860H(int i7) {
        if (i7 == -1) {
            if (this.f3226h) {
                return;
            } else {
                this.f3226h = true;
            }
        } else {
            if (!this.f3226h && this.f3224g == i7) {
                return;
            }
            this.f3226h = false;
            this.f3224g = Math.max(0, i7);
        }
        m1869Q();
    }

    /* renamed from: I */
    public final void m1861I(int i7) {
        if (i7 == 1 || i7 == 2) {
            throw new IllegalArgumentException(AbstractC0068h.m152l(new StringBuilder("STATE_"), i7 == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        if (this.f3198K || i7 != 5) {
            int i8 = (i7 == 6 && this.f3218d && m1857E(i7) <= this.f3193F) ? 3 : i7;
            WeakReference weakReference = this.f3210W;
            if (weakReference == null || weakReference.get() == null) {
                m1862J(i7);
                return;
            }
            View view = (View) this.f3210W.get();
            RunnableC0069i runnableC0069i = new RunnableC0069i(this, view, i8);
            ViewParent parent = view.getParent();
            if (parent != null && parent.isLayoutRequested()) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1900k0.m4315b(view)) {
                    view.post(runnableC0069i);
                    return;
                }
            }
            runnableC0069i.run();
        }
    }

    /* renamed from: J */
    public final void m1862J(int i7) {
        if (this.f3201N == i7) {
            return;
        }
        this.f3201N = i7;
        if (i7 != 4 && i7 != 3 && i7 != 6) {
            boolean z6 = this.f3198K;
        }
        WeakReference weakReference = this.f3210W;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        int i8 = 0;
        if (i7 == 3) {
            m1868P(true);
        } else if (i7 == 6 || i7 == 5 || i7 == 4) {
            m1868P(false);
        }
        m1867O(i7, true);
        while (true) {
            ArrayList arrayList = this.f3213Z;
            if (i8 >= arrayList.size()) {
                m1865M();
                return;
            }
            BottomSheetDragHandleView bottomSheetDragHandleView = ((C0728e) arrayList.get(i8)).f4640a;
            int i9 = BottomSheetDragHandleView.f3246o;
            bottomSheetDragHandleView.m1882d(i7);
            i8++;
        }
    }

    /* renamed from: K */
    public final boolean m1863K(View view, float f7) {
        if (this.f3199L) {
            return true;
        }
        if (view.getTop() < this.f3196I) {
            return false;
        }
        return Math.abs(((f7 * this.f3206S) + ((float) view.getTop())) - ((float) this.f3196I)) / ((float) m1879y()) > 0.5f;
    }

    /* renamed from: L */
    public final void m1864L(View view, int i7, boolean z6) {
        int iM1857E = m1857E(i7);
        C0505d c0505d = this.f3202O;
        if (c0505d == null || (!z6 ? c0505d.m1727r(view, view.getLeft(), iM1857E) : c0505d.m1725p(view.getLeft(), iM1857E))) {
            m1862J(i7);
            return;
        }
        m1862J(2);
        m1867O(i7, true);
        this.f3190C.m1790a(i7);
    }

    /* renamed from: M */
    public final void m1865M() throws Resources.NotFoundException {
        WeakReference weakReference = this.f3210W;
        if (weakReference != null) {
            m1866N(0, (View) weakReference.get());
        }
        WeakReference weakReference2 = this.f3211X;
        if (weakReference2 != null) {
            m1866N(1, (View) weakReference2.get());
        }
    }

    /* renamed from: N */
    public final void m1866N(int i7, View view) throws Resources.NotFoundException {
        int iM4503a;
        int i8;
        if (view == null) {
            return;
        }
        m1880z(i7, view);
        if (!this.f3218d && this.f3201N != 6) {
            String string = view.getResources().getString(R.string.bottomsheet_action_expand_halfway);
            C0683m c0683m = new C0683m(i, this);
            ArrayList arrayListM4464f = AbstractC1945z0.m4464f(view);
            int i9 = 0;
            while (true) {
                if (i9 >= arrayListM4464f.size()) {
                    int i10 = 0;
                    int i11 = -1;
                    while (true) {
                        int[] iArr = AbstractC1945z0.f7892d;
                        if (i10 >= iArr.length || i11 != -1) {
                            break;
                        }
                        int i12 = iArr[i10];
                        boolean z6 = true;
                        for (int i13 = 0; i13 < arrayListM4464f.size(); i13++) {
                            z6 &= ((C1988h) arrayListM4464f.get(i13)).m4503a() != i12;
                        }
                        if (z6) {
                            i11 = i12;
                        }
                        i10++;
                    }
                    iM4503a = i11;
                } else {
                    if (TextUtils.equals(string, ((AccessibilityNodeInfo.AccessibilityAction) ((C1988h) arrayListM4464f.get(i9)).f7989a).getLabel())) {
                        iM4503a = ((C1988h) arrayListM4464f.get(i9)).m4503a();
                        break;
                    }
                    i9++;
                }
            }
            if (iM4503a != -1) {
                i8 = iM4503a;
                C1988h c1988h = new C1988h(null, i8, string, c0683m, null);
                View.AccessibilityDelegate accessibilityDelegateM4462d = AbstractC1945z0.m4462d(view);
                C1868c c1868c = accessibilityDelegateM4462d == null ? null : accessibilityDelegateM4462d instanceof C1860a ? ((C1860a) accessibilityDelegateM4462d).f7790a : new C1868c(accessibilityDelegateM4462d);
                if (c1868c == null) {
                    c1868c = new C1868c();
                }
                AbstractC1945z0.m4474p(view, c1868c);
                AbstractC1945z0.m4471m(c1988h.m4503a(), view);
                AbstractC1945z0.m4464f(view).add(c1988h);
                AbstractC1945z0.m4467i(0, view);
            } else {
                i8 = iM4503a;
            }
            this.f3225g0.put(i7, i8);
        }
        if (this.f3198K) {
            int i14 = 5;
            if (this.f3201N != 5) {
                AbstractC1945z0.m4472n(view, C1988h.f7985n, null, new C0683m(i14, this));
            }
        }
        int i15 = this.f3201N;
        int i16 = 4;
        int i17 = 3;
        if (i15 == 3) {
            AbstractC1945z0.m4472n(view, C1988h.f7984m, null, new C0683m(this.f3218d ? 4 : 6, this));
            return;
        }
        if (i15 == 4) {
            AbstractC1945z0.m4472n(view, C1988h.f7983l, null, new C0683m(this.f3218d ? 3 : 6, this));
        } else {
            if (i15 != 6) {
                return;
            }
            AbstractC1945z0.m4472n(view, C1988h.f7984m, null, new C0683m(i16, this));
            AbstractC1945z0.m4472n(view, C1988h.f7983l, null, new C0683m(i17, this));
        }
    }

    /* renamed from: O */
    public final void m1867O(int i7, boolean z6) {
        C0529j c0529j;
        if (i7 == 2) {
            return;
        }
        boolean z7 = this.f3201N == 3 && (this.f3245z || m1858F());
        if (this.f3189B == z7 || (c0529j = this.f3230k) == null) {
            return;
        }
        this.f3189B = z7;
        ValueAnimator valueAnimator = this.f3191D;
        if (!z6 || valueAnimator == null) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
            c0529j.m1759n(this.f3189B ? m1878x() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            valueAnimator.reverse();
        } else {
            valueAnimator.setFloatValues(c0529j.f2921c.f2910i, z7 ? m1878x() : 1.0f);
            valueAnimator.start();
        }
    }

    /* renamed from: P */
    public final void m1868P(boolean z6) {
        WeakReference weakReference = this.f3210W;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z6) {
                if (this.f3223f0 != null) {
                    return;
                } else {
                    this.f3223f0 = new HashMap(childCount);
                }
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if (childAt != this.f3210W.get() && z6) {
                    this.f3223f0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                }
            }
            if (z6) {
                return;
            }
            this.f3223f0 = null;
        }
    }

    /* renamed from: Q */
    public final void m1869Q() {
        View view;
        if (this.f3210W != null) {
            m1877w();
            if (this.f3201N != 4 || (view = (View) this.f3210W.get()) == null) {
                return;
            }
            view.requestLayout();
        }
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: a */
    public final void mo1870a() {
        C1963f c1963f = this.f3215b0;
        if (c1963f == null) {
            return;
        }
        int i7 = c1963f.f7911d;
        int i8 = c1963f.f7910c;
        C0062b c0062b = c1963f.f7913f;
        c1963f.f7913f = null;
        if (c0062b != null) {
            float f7 = c0062b.f131c;
            if (Build.VERSION.SDK_INT >= 34) {
                if (!this.f3198K) {
                    AnimatorSet animatorSetM4479a = c1963f.m4479a();
                    animatorSetM4479a.setDuration(AbstractC2156a.m4805c(i8, f7, i7));
                    animatorSetM4479a.start();
                    m1861I(4);
                    return;
                }
                C0047a c0047a = new C0047a(2, this);
                View view = c1963f.f7909b;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, view.getScaleY() * view.getHeight());
                objectAnimatorOfFloat.setInterpolator(new C1006a(1));
                objectAnimatorOfFloat.setDuration(AbstractC2156a.m4805c(i8, f7, i7));
                objectAnimatorOfFloat.addListener(new C0047a(11, c1963f));
                objectAnimatorOfFloat.addListener(c0047a);
                objectAnimatorOfFloat.start();
                return;
            }
        }
        m1861I(this.f3198K ? 5 : 4);
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: b */
    public final void mo1871b(C0062b c0062b) {
        C1963f c1963f = this.f3215b0;
        if (c1963f == null) {
            return;
        }
        c1963f.f7913f = c0062b;
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: c */
    public final void mo1872c(C0062b c0062b) {
        C1963f c1963f = this.f3215b0;
        if (c1963f == null) {
            return;
        }
        C0062b c0062b2 = c1963f.f7913f;
        c1963f.f7913f = c0062b;
        if (c0062b2 == null) {
            return;
        }
        c1963f.m4480b(c0062b.f131c);
    }

    @Override // p153t4.InterfaceC1959b
    /* renamed from: d */
    public final void mo1873d() {
        C1963f c1963f = this.f3215b0;
        if (c1963f == null) {
            return;
        }
        C0062b c0062b = c1963f.f7913f;
        c1963f.f7913f = null;
        if (c0062b == null) {
            return;
        }
        AnimatorSet animatorSetM4479a = c1963f.m4479a();
        animatorSetM4479a.setDuration(c1963f.f7912e);
        animatorSetM4479a.start();
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: g */
    public final void mo1874g(C0821e c0821e) {
        this.f3210W = null;
        this.f3202O = null;
        this.f3215b0 = null;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: j */
    public final void mo1875j() {
        this.f3210W = null;
        this.f3202O = null;
        this.f3215b0 = null;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: k */
    public final boolean mo1833k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i7;
        C0505d c0505d;
        if (!view.isShown() || !this.f3200M) {
            this.f3203P = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3217c0 = -1;
            this.f3219d0 = -1;
            VelocityTracker velocityTracker = this.f3214a0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3214a0 = null;
            }
        }
        if (this.f3214a0 == null) {
            this.f3214a0 = VelocityTracker.obtain();
        }
        this.f3214a0.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x5 = (int) motionEvent.getX();
            this.f3219d0 = (int) motionEvent.getY();
            if (this.f3201N != 2) {
                WeakReference weakReference = this.f3212Y;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && coordinatorLayout.m752s(view2, x5, this.f3219d0)) {
                    this.f3217c0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.f3221e0 = true;
                }
            }
            this.f3203P = this.f3217c0 == -1 && !coordinatorLayout.m752s(view, x5, this.f3219d0);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f3221e0 = false;
            this.f3217c0 = -1;
            if (this.f3203P) {
                this.f3203P = false;
                return false;
            }
        }
        if (this.f3203P || (c0505d = this.f3202O) == null || !c0505d.m1726q(motionEvent)) {
            WeakReference weakReference2 = this.f3212Y;
            View view3 = weakReference2 != null ? (View) weakReference2.get() : null;
            if (actionMasked != 2 || view3 == null || this.f3203P || this.f3201N == 1 || coordinatorLayout.m752s(view3, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f3202O == null || (i7 = this.f3219d0) == -1 || Math.abs(i7 - motionEvent.getY()) <= this.f3202O.f2839b) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [int[], java.lang.Cloneable] */
    @Override // p043f2.AbstractC0818b
    /* renamed from: l */
    public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) throws Resources.NotFoundException {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1889h0.m4271b(coordinatorLayout) && !AbstractC1889h0.m4271b(view)) {
            view.setFitsSystemWindows(true);
        }
        int i8 = 0;
        if (this.f3210W == null) {
            this.f3228i = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i9 = Build.VERSION.SDK_INT;
            boolean z6 = (i9 < 29 || this.f3235p || this.f3226h) ? false : true;
            if (this.f3236q || this.f3237r || this.f3238s || this.f3240u || this.f3241v || this.f3242w || z6) {
                AbstractC1769e0.m4085f(view, new C0725b(this, z6));
            }
            C0703g c0703g = new C0703g();
            c0703g.f4431e = new int[2];
            c0703g.f4430d = view;
            if (i9 >= 30) {
                view.setWindowInsetsAnimationCallback(new C1910n1(c0703g));
            } else {
                PathInterpolator pathInterpolator = C1907m1.f7832e;
                Object tag = view.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener viewOnApplyWindowInsetsListenerC1904l1 = new ViewOnApplyWindowInsetsListenerC1904l1(view, c0703g);
                view.setTag(R.id.tag_window_insets_animation_callback, viewOnApplyWindowInsetsListenerC1904l1);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(viewOnApplyWindowInsetsListenerC1904l1);
                }
            }
            this.f3210W = new WeakReference(view);
            this.f3215b0 = new C1963f(view);
            C0529j c0529j = this.f3230k;
            if (c0529j != null) {
                AbstractC1889h0.m4286q(view, c0529j);
                float fM4346i = this.f3197J;
                if (fM4346i == -1.0f) {
                    fM4346i = AbstractC1909n0.m4346i(view);
                }
                c0529j.m1757l(fM4346i);
            } else {
                ColorStateList colorStateList = this.f3231l;
                if (colorStateList != null) {
                    AbstractC1909n0.m4354q(view, colorStateList);
                }
            }
            m1865M();
            if (AbstractC1889h0.m4272c(view) == 0) {
                AbstractC1889h0.m4288s(view, 1);
            }
        }
        if (this.f3202O == null) {
            this.f3202O = new C0505d(coordinatorLayout.getContext(), coordinatorLayout, this.f3227h0);
        }
        int top = view.getTop();
        coordinatorLayout.m754u(i7, view);
        this.f3208U = coordinatorLayout.getWidth();
        this.f3209V = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f3207T = height;
        int iMin = this.f3209V;
        int i10 = iMin - height;
        int i11 = this.f3244y;
        if (i10 < i11) {
            boolean z7 = this.f3239t;
            int i12 = this.f3233n;
            if (z7) {
                if (i12 != -1) {
                    iMin = Math.min(iMin, i12);
                }
                this.f3207T = iMin;
            } else {
                int iMin2 = iMin - i11;
                if (i12 != -1) {
                    iMin2 = Math.min(iMin2, i12);
                }
                this.f3207T = iMin2;
            }
        }
        this.f3193F = Math.max(0, this.f3209V - this.f3207T);
        this.f3194G = (int) ((1.0f - this.f3195H) * this.f3209V);
        m1877w();
        int i13 = this.f3201N;
        if (i13 == 3) {
            view.offsetTopAndBottom(m1856D());
        } else if (i13 == 6) {
            view.offsetTopAndBottom(this.f3194G);
        } else if (this.f3198K && i13 == 5) {
            view.offsetTopAndBottom(this.f3209V);
        } else if (i13 == 4) {
            view.offsetTopAndBottom(this.f3196I);
        } else if (i13 == 1 || i13 == 2) {
            view.offsetTopAndBottom(top - view.getTop());
        }
        m1867O(this.f3201N, false);
        this.f3212Y = new WeakReference(m1853B(view));
        while (true) {
            ArrayList arrayList = this.f3213Z;
            if (i8 >= arrayList.size()) {
                return true;
            }
            ((C0728e) arrayList.get(i8)).getClass();
            i8++;
        }
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: m */
    public final boolean mo1812m(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m1854C(i7, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i8, this.f3232m, marginLayoutParams.width), m1854C(i9, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, this.f3233n, marginLayoutParams.height));
        return true;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: n */
    public final boolean mo1876n(View view) {
        WeakReference weakReference = this.f3212Y;
        return (weakReference == null || view != weakReference.get() || this.f3201N == 3) ? false : true;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: o */
    public final void mo1813o(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i8, int[] iArr, int i9) {
        if (i9 == 1) {
            return;
        }
        WeakReference weakReference = this.f3212Y;
        if (view2 != (weakReference != null ? (View) weakReference.get() : null)) {
            return;
        }
        int top = view.getTop();
        int i10 = top - i8;
        boolean z6 = this.f3200M;
        if (i8 > 0) {
            if (i10 < m1856D()) {
                int iM1856D = top - m1856D();
                iArr[1] = iM1856D;
                int i11 = -iM1856D;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                view.offsetTopAndBottom(i11);
                m1862J(3);
            } else {
                if (!z6) {
                    return;
                }
                iArr[1] = i8;
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                view.offsetTopAndBottom(-i8);
                m1862J(1);
            }
        } else if (i8 < 0 && !view2.canScrollVertically(-1)) {
            int i12 = this.f3196I;
            if (i10 > i12 && !this.f3198K) {
                int i13 = top - i12;
                iArr[1] = i13;
                int i14 = -i13;
                WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                view.offsetTopAndBottom(i14);
                m1862J(4);
            } else {
                if (!z6) {
                    return;
                }
                iArr[1] = i8;
                WeakHashMap weakHashMap4 = AbstractC1945z0.f7889a;
                view.offsetTopAndBottom(-i8);
                m1862J(1);
            }
        }
        m1855A(view.getTop());
        this.f3204Q = i8;
        this.f3205R = true;
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: r */
    public final void mo1815r(View view, Parcelable parcelable) {
        C0726c c0726c = (C0726c) parcelable;
        int i7 = this.f3216c;
        if (i7 != 0) {
            if (i7 == -1 || (i7 & 1) == 1) {
                this.f3224g = c0726c.f4634f;
            }
            if (i7 == -1 || (i7 & 2) == 2) {
                this.f3218d = c0726c.f4635g;
            }
            if (i7 == -1 || (i7 & 4) == 4) {
                this.f3198K = c0726c.f4636h;
            }
            if (i7 == -1 || (i7 & 8) == 8) {
                this.f3199L = c0726c.f4637i;
            }
        }
        int i8 = c0726c.f4633e;
        if (i8 == 1 || i8 == 2) {
            this.f3201N = 4;
        } else {
            this.f3201N = i8;
        }
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: s */
    public final Parcelable mo1816s(View view) {
        AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
        return new C0726c(this);
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: t */
    public final boolean mo1817t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i8) {
        this.f3204Q = 0;
        this.f3205R = false;
        return (i7 & 2) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    @Override // p043f2.AbstractC0818b
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo1818u(androidx.coordinatorlayout.widget.CoordinatorLayout r3, android.view.View r4, android.view.View r5, int r6) {
        /*
            r2 = this;
            int r3 = r4.getTop()
            int r6 = r2.m1856D()
            r0 = 3
            if (r3 != r6) goto Lf
            r2.m1862J(r0)
            return
        Lf:
            java.lang.ref.WeakReference r3 = r2.f3212Y
            if (r3 == 0) goto Lb5
            java.lang.Object r3 = r3.get()
            if (r5 != r3) goto Lb5
            boolean r3 = r2.f3205R
            if (r3 != 0) goto L1f
            goto Lb5
        L1f:
            int r3 = r2.f3204Q
            r5 = 6
            if (r3 <= 0) goto L34
            boolean r3 = r2.f3218d
            if (r3 == 0) goto L2a
            goto Laf
        L2a:
            int r3 = r4.getTop()
            int r6 = r2.f3194G
            if (r3 <= r6) goto Laf
            goto Lae
        L34:
            boolean r3 = r2.f3198K
            if (r3 == 0) goto L55
            android.view.VelocityTracker r3 = r2.f3214a0
            if (r3 != 0) goto L3e
            r3 = 0
            goto L4d
        L3e:
            r6 = 1000(0x3e8, float:1.401E-42)
            float r1 = r2.f3220e
            r3.computeCurrentVelocity(r6, r1)
            android.view.VelocityTracker r3 = r2.f3214a0
            int r6 = r2.f3217c0
            float r3 = r3.getYVelocity(r6)
        L4d:
            boolean r3 = r2.m1863K(r4, r3)
            if (r3 == 0) goto L55
            r0 = 5
            goto Laf
        L55:
            int r3 = r2.f3204Q
            r6 = 4
            if (r3 != 0) goto L93
            int r3 = r4.getTop()
            boolean r1 = r2.f3218d
            if (r1 == 0) goto L74
            int r5 = r2.f3193F
            int r5 = r3 - r5
            int r5 = java.lang.Math.abs(r5)
            int r1 = r2.f3196I
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r5 >= r3) goto L97
            goto Laf
        L74:
            int r1 = r2.f3194G
            if (r3 >= r1) goto L83
            int r6 = r2.f3196I
            int r6 = r3 - r6
            int r6 = java.lang.Math.abs(r6)
            if (r3 >= r6) goto Lae
            goto Laf
        L83:
            int r0 = r3 - r1
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f3196I
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
            goto Lae
        L93:
            boolean r3 = r2.f3218d
            if (r3 == 0) goto L99
        L97:
            r0 = r6
            goto Laf
        L99:
            int r3 = r4.getTop()
            int r0 = r2.f3194G
            int r0 = r3 - r0
            int r0 = java.lang.Math.abs(r0)
            int r1 = r2.f3196I
            int r3 = r3 - r1
            int r3 = java.lang.Math.abs(r3)
            if (r0 >= r3) goto L97
        Lae:
            r0 = r5
        Laf:
            r3 = 0
            r2.m1864L(r4, r0, r3)
            r2.f3205R = r3
        Lb5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.mo1818u(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: v */
    public final boolean mo1834v(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i7 = this.f3201N;
        if (i7 == 1 && actionMasked == 0) {
            return true;
        }
        C0505d c0505d = this.f3202O;
        if (c0505d != null && (this.f3200M || i7 == 1)) {
            c0505d.m1719j(motionEvent);
        }
        if (actionMasked == 0) {
            this.f3217c0 = -1;
            this.f3219d0 = -1;
            VelocityTracker velocityTracker = this.f3214a0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3214a0 = null;
            }
        }
        if (this.f3214a0 == null) {
            this.f3214a0 = VelocityTracker.obtain();
        }
        this.f3214a0.addMovement(motionEvent);
        if (this.f3202O != null && ((this.f3200M || this.f3201N == 1) && actionMasked == 2 && !this.f3203P)) {
            float fAbs = Math.abs(this.f3219d0 - motionEvent.getY());
            C0505d c0505d2 = this.f3202O;
            if (fAbs > c0505d2.f2839b) {
                c0505d2.m1711b(motionEvent.getPointerId(motionEvent.getActionIndex()), view);
            }
        }
        return !this.f3203P;
    }

    /* renamed from: w */
    public final void m1877w() {
        int iM1879y = m1879y();
        if (this.f3218d) {
            this.f3196I = Math.max(this.f3209V - iM1879y, this.f3193F);
        } else {
            this.f3196I = this.f3209V - iM1879y;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float m1878x() {
        /*
            r5 = this;
            b5.j r0 = r5.f3230k
            r1 = 0
            if (r0 == 0) goto L6f
            java.lang.ref.WeakReference r0 = r5.f3210W
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L6f
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r0 < r2) goto L6f
            java.lang.ref.WeakReference r0 = r5.f3210W
            java.lang.Object r0 = r0.get()
            android.view.View r0 = (android.view.View) r0
            boolean r2 = r5.m1858F()
            if (r2 == 0) goto L6f
            android.view.WindowInsets r0 = r0.getRootWindowInsets()
            if (r0 == 0) goto L6f
            b5.j r2 = r5.f3230k
            float r2 = r2.m1754i()
            android.view.RoundedCorner r3 = androidx.compose.p008ui.platform.AbstractC0147j.m433h(r0)
            if (r3 == 0) goto L44
            int r3 = androidx.compose.p008ui.platform.AbstractC0147j.m428c(r3)
            float r3 = (float) r3
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L44
            float r3 = r3 / r2
            goto L45
        L44:
            r3 = r1
        L45:
            b5.j r2 = r5.f3230k
            b5.i r4 = r2.f2921c
            b5.p r4 = r4.f2902a
            b5.d r4 = r4.f2965f
            android.graphics.RectF r2 = r2.m1752g()
            float r2 = r4.mo1734a(r2)
            android.view.RoundedCorner r0 = androidx.compose.p008ui.platform.AbstractC0147j.m450y(r0)
            if (r0 == 0) goto L6a
            int r0 = androidx.compose.p008ui.platform.AbstractC0147j.m428c(r0)
            float r0 = (float) r0
            int r4 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r4 <= 0) goto L6a
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L6a
            float r1 = r0 / r2
        L6a:
            float r0 = java.lang.Math.max(r3, r1)
            return r0
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.bottomsheet.BottomSheetBehavior.m1878x():float");
    }

    /* renamed from: y */
    public final int m1879y() {
        int i7;
        return this.f3226h ? Math.min(Math.max(this.f3228i, this.f3209V - ((this.f3208U * 9) / 16)), this.f3207T) + this.f3243x : (this.f3235p || this.f3236q || (i7 = this.f3234o) <= 0) ? this.f3224g + this.f3243x : Math.max(this.f3224g, i7 + this.f3229j);
    }

    /* renamed from: z */
    public final void m1880z(int i7, View view) {
        if (view == null) {
            return;
        }
        AbstractC1945z0.m4471m(524288, view);
        AbstractC1945z0.m4467i(0, view);
        AbstractC1945z0.m4471m(262144, view);
        AbstractC1945z0.m4467i(0, view);
        AbstractC1945z0.m4471m(1048576, view);
        AbstractC1945z0.m4467i(0, view);
        SparseIntArray sparseIntArray = this.f3225g0;
        int i8 = sparseIntArray.get(i7, -1);
        if (i8 != -1) {
            AbstractC1945z0.m4471m(i8, view);
            AbstractC1945z0.m4467i(0, view);
            sparseIntArray.delete(i7);
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int i7;
        int i8 = 0;
        this.f3216c = 0;
        this.f3218d = true;
        this.f3232m = -1;
        this.f3233n = -1;
        this.f3190C = new C0563g(this);
        this.f3195H = 0.5f;
        this.f3197J = -1.0f;
        this.f3200M = true;
        this.f3201N = 4;
        this.f3206S = 0.1f;
        this.f3213Z = new ArrayList();
        this.f3219d0 = -1;
        this.f3225g0 = new SparseIntArray();
        this.f3227h0 = new C0561e(this, 1);
        this.f3229j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8269g);
        if (typedArrayObtainStyledAttributes.hasValue(3)) {
            this.f3231l = AbstractC1593j.m3792v(context, typedArrayObtainStyledAttributes, 3);
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            this.f3188A = C0535p.m1773d(context, attributeSet, R.attr.bottomSheetStyle, R.style.Widget_Design_BottomSheet_Modal).m1768a();
        }
        C0535p c0535p = this.f3188A;
        if (c0535p != null) {
            C0529j c0529j = new C0529j(c0535p);
            this.f3230k = c0529j;
            c0529j.m1756k(context);
            ColorStateList colorStateList = this.f3231l;
            if (colorStateList != null) {
                this.f3230k.m1758m(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f3230k.setTint(typedValue.data);
            }
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m1878x(), 1.0f);
        this.f3191D = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f3191D.addUpdateListener(new C0724a(i8, this));
        this.f3197J = typedArrayObtainStyledAttributes.getDimension(2, -1.0f);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            this.f3232m = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.f3233n = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(9);
        if (typedValuePeekValue != null && (i7 = typedValuePeekValue.data) == -1) {
            m1860H(i7);
        } else {
            m1860H(typedArrayObtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        boolean z6 = typedArrayObtainStyledAttributes.getBoolean(8, false);
        if (this.f3198K != z6) {
            this.f3198K = z6;
            if (!z6 && this.f3201N == 5) {
                m1861I(4);
            }
            m1865M();
        }
        this.f3235p = typedArrayObtainStyledAttributes.getBoolean(13, false);
        boolean z7 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f3218d != z7) {
            this.f3218d = z7;
            if (this.f3210W != null) {
                m1877w();
            }
            m1862J((this.f3218d && this.f3201N == 6) ? 3 : this.f3201N);
            m1867O(this.f3201N, true);
            m1865M();
        }
        this.f3199L = typedArrayObtainStyledAttributes.getBoolean(12, false);
        this.f3200M = typedArrayObtainStyledAttributes.getBoolean(4, true);
        this.f3216c = typedArrayObtainStyledAttributes.getInt(10, 0);
        float f7 = typedArrayObtainStyledAttributes.getFloat(7, 0.5f);
        if (f7 > 0.0f && f7 < 1.0f) {
            this.f3195H = f7;
            if (this.f3210W != null) {
                this.f3194G = (int) ((1.0f - f7) * this.f3209V);
            }
            TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(5);
            if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
                int i9 = typedValuePeekValue2.data;
                if (i9 >= 0) {
                    this.f3192E = i9;
                    m1867O(this.f3201N, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.f3192E = dimensionPixelOffset;
                    m1867O(this.f3201N, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f3222f = typedArrayObtainStyledAttributes.getInt(11, 500);
            this.f3236q = typedArrayObtainStyledAttributes.getBoolean(17, false);
            this.f3237r = typedArrayObtainStyledAttributes.getBoolean(18, false);
            this.f3238s = typedArrayObtainStyledAttributes.getBoolean(19, false);
            this.f3239t = typedArrayObtainStyledAttributes.getBoolean(20, true);
            this.f3240u = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.f3241v = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.f3242w = typedArrayObtainStyledAttributes.getBoolean(16, false);
            this.f3245z = typedArrayObtainStyledAttributes.getBoolean(23, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f3220e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    @Override // p043f2.AbstractC0818b
    /* renamed from: p */
    public final void mo1814p(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9, int[] iArr) {
    }
}

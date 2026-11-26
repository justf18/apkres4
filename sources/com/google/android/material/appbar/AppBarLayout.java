package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.activity.AbstractC0068h;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.sekolah.cbt.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p004a3.AbstractC0046c;
import p015b5.C0529j;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p043f2.InterfaceC0817a;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1120c;
import p098m2.AbstractC1428b;
import p098m2.AbstractC1429c;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1593j;
import p134r.C1732b;
import p138r4.AbstractC1769e0;
import p138r4.C1766d;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p151t2.InterfaceC1923s;
import p158u2.C1988h;
import p170w0.C2061k;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;
import p184y3.AbstractC2202g;
import p184y3.AbstractC2203h;
import p184y3.AbstractC2206k;
import p184y3.C2198c;
import p184y3.C2199d;
import p184y3.C2200e;
import p184y3.C2205j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppBarLayout extends LinearLayout implements InterfaceC0817a {

    /* renamed from: B */
    public static final /* synthetic */ int f3051B = 0;

    /* renamed from: A */
    public Behavior f3052A;

    /* renamed from: c */
    public int f3053c;

    /* renamed from: d */
    public int f3054d;

    /* renamed from: e */
    public int f3055e;

    /* renamed from: f */
    public int f3056f;

    /* renamed from: g */
    public boolean f3057g;

    /* renamed from: h */
    public int f3058h;

    /* renamed from: i */
    public C1879e2 f3059i;

    /* renamed from: j */
    public ArrayList f3060j;

    /* renamed from: k */
    public boolean f3061k;

    /* renamed from: l */
    public boolean f3062l;

    /* renamed from: m */
    public boolean f3063m;

    /* renamed from: n */
    public boolean f3064n;

    /* renamed from: o */
    public int f3065o;

    /* renamed from: p */
    public WeakReference f3066p;

    /* renamed from: q */
    public final boolean f3067q;

    /* renamed from: r */
    public ValueAnimator f3068r;

    /* renamed from: s */
    public final ValueAnimator.AnimatorUpdateListener f3069s;

    /* renamed from: t */
    public final ArrayList f3070t;

    /* renamed from: u */
    public final long f3071u;

    /* renamed from: v */
    public final TimeInterpolator f3072v;

    /* renamed from: w */
    public int[] f3073w;

    /* renamed from: x */
    public Drawable f3074x;

    /* renamed from: y */
    public Integer f3075y;

    /* renamed from: z */
    public final float f3076z;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class ScrollingViewBehavior extends AbstractC2203h {
        public ScrollingViewBehavior() {
        }

        /* renamed from: z */
        public static AppBarLayout m1821z(ArrayList arrayList) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = (View) arrayList.get(i7);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: f */
        public final boolean mo1822f(View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: h */
        public boolean mo1823h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            AbstractC0818b abstractC0818b = ((C0821e) view2.getLayoutParams()).f5136a;
            if (abstractC0818b instanceof BaseBehavior) {
                int bottom = (((view2.getBottom() - view.getTop()) + ((BaseBehavior) abstractC0818b).f3077l) + this.f9070g) - m4877y(view2);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                view.offsetTopAndBottom(bottom);
            }
            if (!(view2 instanceof AppBarLayout)) {
                return false;
            }
            AppBarLayout appBarLayout = (AppBarLayout) view2;
            if (!appBarLayout.f3064n) {
                return false;
            }
            appBarLayout.m1801e(appBarLayout.m1802f(view));
            return false;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: i */
        public final void mo1824i(CoordinatorLayout coordinatorLayout, View view) {
            if (view instanceof AppBarLayout) {
                AbstractC1945z0.m4471m(C1988h.f7981j.m4503a(), coordinatorLayout);
                AbstractC1945z0.m4467i(0, coordinatorLayout);
                AbstractC1945z0.m4471m(C1988h.f7982k.m4503a(), coordinatorLayout);
                AbstractC1945z0.m4467i(0, coordinatorLayout);
                AbstractC1945z0.m4474p(coordinatorLayout, null);
            }
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: q */
        public final boolean mo1825q(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z6) {
            AppBarLayout appBarLayoutM1821z = m1821z(coordinatorLayout.m750o(view));
            if (appBarLayoutM1821z != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f9068e;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayoutM1821z.setExpanded(false, !z6);
                    return true;
                }
            }
            return false;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8250T);
            this.f9071h = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public AppBarLayout(Context context) {
        this(context, null);
    }

    /* renamed from: b */
    public static C2198c m1797b(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            C2198c c2198c = new C2198c((LinearLayout.LayoutParams) layoutParams);
            c2198c.f9055a = 1;
            return c2198c;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C2198c c2198c2 = new C2198c((ViewGroup.MarginLayoutParams) layoutParams);
            c2198c2.f9055a = 1;
            return c2198c2;
        }
        C2198c c2198c3 = new C2198c(layoutParams);
        c2198c3.f9055a = 1;
        return c2198c3;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C2198c generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C2198c c2198c = new C2198c(context, attributeSet);
        c2198c.f9055a = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8259b);
        c2198c.f9055a = typedArrayObtainStyledAttributes.getInt(1, 0);
        c2198c.f9056b = typedArrayObtainStyledAttributes.getInt(0, 0) != 1 ? null : new C2061k();
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            c2198c.f9057c = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        return c2198c;
    }

    /* renamed from: c */
    public final void m1799c() {
        Behavior behavior = this.f3052A;
        C0573f c0573fM1808E = (behavior == null || this.f3054d == -1 || this.f3058h != 0) ? null : behavior.m1808E(AbstractC0046c.f89d, this);
        this.f3054d = -1;
        this.f3055e = -1;
        this.f3056f = -1;
        if (c0573fM1808E != null) {
            Behavior behavior2 = this.f3052A;
            if (behavior2.f3080o != null) {
                return;
            }
            behavior2.f3080o = c0573fM1808E;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C2198c;
    }

    /* renamed from: d */
    public final void m1800d(int i7) {
        this.f3053c = i7;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
        ArrayList arrayList = this.f3060j;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                C2200e c2200e = (C2200e) this.f3060j.get(i8);
                if (c2200e != null) {
                    CollapsingToolbarLayout collapsingToolbarLayout = c2200e.f9060a;
                    collapsingToolbarLayout.f3083A = i7;
                    C1766d c1766d = collapsingToolbarLayout.f3100m;
                    C1879e2 c1879e2 = collapsingToolbarLayout.f3085C;
                    int iM4258d = c1879e2 != null ? c1879e2.m4258d() : 0;
                    int childCount = collapsingToolbarLayout.getChildCount();
                    for (int i9 = 0; i9 < childCount; i9++) {
                        View childAt = collapsingToolbarLayout.getChildAt(i9);
                        C2199d c2199d = (C2199d) childAt.getLayoutParams();
                        C2205j c2205jM1826b = CollapsingToolbarLayout.m1826b(childAt);
                        int i10 = c2199d.f9058a;
                        if (i10 == 1) {
                            c2205jM1826b.m4880b(AbstractC1445k.m3515n(-i7, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.m1826b(childAt).f9075b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((C2199d) childAt.getLayoutParams())).bottomMargin));
                        } else if (i10 == 2) {
                            c2205jM1826b.m4880b(Math.round((-i7) * c2199d.f9059b));
                        }
                    }
                    collapsingToolbarLayout.m1829d();
                    if (collapsingToolbarLayout.f3105r != null && iM4258d > 0) {
                        WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4280k(collapsingToolbarLayout);
                    }
                    int height = collapsingToolbarLayout.getHeight();
                    WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                    int iM4273d = (height - AbstractC1889h0.m4273d(collapsingToolbarLayout)) - iM4258d;
                    float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
                    float f7 = iM4273d;
                    float fMin = Math.min(1.0f, scrimVisibleHeightTrigger / f7);
                    c1766d.f7581d = fMin;
                    c1766d.f7583e = AbstractC0068h.m144d(1.0f, fMin, 0.5f, fMin);
                    c1766d.f7585f = collapsingToolbarLayout.f3083A + iM4273d;
                    c1766d.m4075p(Math.abs(i7) / f7);
                }
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f3074x == null || getTopInset() <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(0.0f, -this.f3053c);
        this.f3074x.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f3074x;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    /* renamed from: e */
    public final boolean m1801e(boolean z6) {
        if (this.f3061k || this.f3063m == z6) {
            return false;
        }
        this.f3063m = z6;
        refreshDrawableState();
        if (!(getBackground() instanceof C0529j)) {
            return true;
        }
        if (this.f3067q) {
            m1803g(z6 ? 0.0f : 1.0f, z6 ? 1.0f : 0.0f);
            return true;
        }
        if (!this.f3064n) {
            return true;
        }
        float f7 = this.f3076z;
        m1803g(z6 ? 0.0f : f7, z6 ? f7 : 0.0f);
        return true;
    }

    /* renamed from: f */
    public final boolean m1802f(View view) {
        int i7;
        if (this.f3066p == null && (i7 = this.f3065o) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i7) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.f3065o);
            }
            if (viewFindViewById != null) {
                this.f3066p = new WeakReference(viewFindViewById);
            }
        }
        WeakReference weakReference = this.f3066p;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        if (view2 != null) {
            view = view2;
        }
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
    }

    /* renamed from: g */
    public final void m1803g(float f7, float f8) {
        ValueAnimator valueAnimator = this.f3068r;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f7, f8);
        this.f3068r = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(this.f3071u);
        this.f3068r.setInterpolator(this.f3072v);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f3069s;
        if (animatorUpdateListener != null) {
            this.f3068r.addUpdateListener(animatorUpdateListener);
        }
        this.f3068r.start();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C2198c c2198c = new C2198c(-1, -2);
        c2198c.f9055a = 1;
        return c2198c;
    }

    @Override // p043f2.InterfaceC0817a
    public AbstractC0818b getBehavior() {
        Behavior behavior = new Behavior();
        this.f3052A = behavior;
        return behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int getDownNestedPreScrollRange() {
        /*
            r9 = this;
            int r0 = r9.f3055e
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r9.getChildCount()
            int r0 = r0 + (-1)
            r1 = 0
            r2 = r1
        Le:
            if (r0 < 0) goto L69
            android.view.View r3 = r9.getChildAt(r0)
            int r4 = r3.getVisibility()
            r5 = 8
            if (r4 != r5) goto L1d
            goto L66
        L1d:
            android.view.ViewGroup$LayoutParams r4 = r3.getLayoutParams()
            y3.c r4 = (p184y3.C2198c) r4
            int r5 = r3.getMeasuredHeight()
            int r6 = r4.f9055a
            r7 = r6 & 5
            r8 = 5
            if (r7 != r8) goto L63
            int r7 = r4.topMargin
            int r4 = r4.bottomMargin
            int r7 = r7 + r4
            r4 = r6 & 8
            if (r4 == 0) goto L3f
            java.util.WeakHashMap r4 = p151t2.AbstractC1945z0.f7889a
            int r4 = p151t2.AbstractC1889h0.m4273d(r3)
        L3d:
            int r4 = r4 + r7
            goto L4e
        L3f:
            r4 = r6 & 2
            if (r4 == 0) goto L4c
            java.util.WeakHashMap r4 = p151t2.AbstractC1945z0.f7889a
            int r4 = p151t2.AbstractC1889h0.m4273d(r3)
            int r4 = r5 - r4
            goto L3d
        L4c:
            int r4 = r7 + r5
        L4e:
            if (r0 != 0) goto L61
            java.util.WeakHashMap r6 = p151t2.AbstractC1945z0.f7889a
            boolean r3 = p151t2.AbstractC1889h0.m4271b(r3)
            if (r3 == 0) goto L61
            int r3 = r9.getTopInset()
            int r5 = r5 - r3
            int r4 = java.lang.Math.min(r4, r5)
        L61:
            int r2 = r2 + r4
            goto L66
        L63:
            if (r2 <= 0) goto L66
            goto L69
        L66:
            int r0 = r0 + (-1)
            goto Le
        L69:
            int r0 = java.lang.Math.max(r1, r2)
            r9.f3055e = r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.getDownNestedPreScrollRange():int");
    }

    public int getDownNestedScrollRange() {
        int i7 = this.f3056f;
        if (i7 != -1) {
            return i7;
        }
        int childCount = getChildCount();
        int i8 = 0;
        int iM4273d = 0;
        while (true) {
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C2198c c2198c = (C2198c) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) c2198c).topMargin + ((LinearLayout.LayoutParams) c2198c).bottomMargin + childAt.getMeasuredHeight();
                int i9 = c2198c.f9055a;
                if ((i9 & 1) == 0) {
                    break;
                }
                iM4273d += measuredHeight;
                if ((i9 & 2) != 0) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    iM4273d -= AbstractC1889h0.m4273d(childAt);
                    break;
                }
            }
            i8++;
        }
        int iMax = Math.max(0, iM4273d);
        this.f3056f = iMax;
        return iMax;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.f3065o;
    }

    public C0529j getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof C0529j) {
            return (C0529j) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4273d = AbstractC1889h0.m4273d(this);
        if (iM4273d == 0) {
            int childCount = getChildCount();
            iM4273d = childCount >= 1 ? AbstractC1889h0.m4273d(getChildAt(childCount - 1)) : 0;
            if (iM4273d == 0) {
                return getHeight() / 3;
            }
        }
        return (iM4273d * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f3058h;
    }

    public Drawable getStatusBarForeground() {
        return this.f3074x;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        C1879e2 c1879e2 = this.f3059i;
        if (c1879e2 != null) {
            return c1879e2.m4258d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i7 = this.f3054d;
        if (i7 != -1) {
            return i7;
        }
        int childCount = getChildCount();
        int i8 = 0;
        int iM4273d = 0;
        while (true) {
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                C2198c c2198c = (C2198c) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i9 = c2198c.f9055a;
                if ((i9 & 1) == 0) {
                    break;
                }
                int topInset = measuredHeight + ((LinearLayout.LayoutParams) c2198c).topMargin + ((LinearLayout.LayoutParams) c2198c).bottomMargin + iM4273d;
                if (i8 == 0) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    if (AbstractC1889h0.m4271b(childAt)) {
                        topInset -= getTopInset();
                    }
                }
                iM4273d = topInset;
                if ((i9 & 2) != 0) {
                    WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                    iM4273d -= AbstractC1889h0.m4273d(childAt);
                    break;
                }
            }
            i8++;
        }
        int iMax = Math.max(0, iM4273d);
        this.f3054d = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC0000a.m32q0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        if (this.f3073w == null) {
            this.f3073w = new int[4];
        }
        int[] iArr = this.f3073w;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + iArr.length);
        boolean z6 = this.f3062l;
        iArr[0] = z6 ? R.attr.state_liftable : -2130904046;
        iArr[1] = (z6 && this.f3063m) ? R.attr.state_lifted : -2130904047;
        iArr[2] = z6 ? R.attr.state_collapsible : -2130904042;
        iArr[3] = (z6 && this.f3063m) ? R.attr.state_collapsed : -2130904041;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference weakReference = this.f3066p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3066p = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z7 = true;
        if (AbstractC1889h0.m4271b(this) && getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8 && !AbstractC1889h0.m4271b(childAt)) {
                int topInset = getTopInset();
                for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                    getChildAt(childCount).offsetTopAndBottom(topInset);
                }
            }
        }
        m1799c();
        this.f3057g = false;
        int childCount2 = getChildCount();
        int i11 = 0;
        while (true) {
            if (i11 >= childCount2) {
                break;
            }
            if (((C2198c) getChildAt(i11).getLayoutParams()).f9057c != null) {
                this.f3057g = true;
                break;
            }
            i11++;
        }
        Drawable drawable = this.f3074x;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.f3061k) {
            return;
        }
        if (!this.f3064n) {
            int childCount3 = getChildCount();
            int i12 = 0;
            while (true) {
                if (i12 >= childCount3) {
                    z7 = false;
                    break;
                }
                int i13 = ((C2198c) getChildAt(i12).getLayoutParams()).f9055a;
                if ((i13 & 1) == 1 && (i13 & 10) != 0) {
                    break;
                } else {
                    i12++;
                }
            }
        }
        if (this.f3062l != z7) {
            this.f3062l = z7;
            refreshDrawableState();
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        int mode = View.MeasureSpec.getMode(i8);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1889h0.m4271b(this) && getChildCount() > 0) {
                View childAt = getChildAt(0);
                if (childAt.getVisibility() != 8 && !AbstractC1889h0.m4271b(childAt)) {
                    int measuredHeight = getMeasuredHeight();
                    if (mode == Integer.MIN_VALUE) {
                        measuredHeight = AbstractC1445k.m3515n(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i8));
                    } else if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight);
                }
            }
        }
        m1799c();
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        AbstractC0000a.m24l0(this, f7);
    }

    public void setExpanded(boolean z6) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        setExpanded(z6, AbstractC1900k0.m4316c(this));
    }

    public void setLiftOnScroll(boolean z6) {
        this.f3064n = z6;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.f3065o = -1;
        if (view != null) {
            this.f3066p = new WeakReference(view);
            return;
        }
        WeakReference weakReference = this.f3066p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3066p = null;
    }

    public void setLiftOnScrollTargetViewId(int i7) {
        this.f3065o = i7;
        WeakReference weakReference = this.f3066p;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f3066p = null;
    }

    public void setLiftableOverrideEnabled(boolean z6) {
        this.f3061k = z6;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i7) {
        if (i7 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i7);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.f3074x;
        if (drawable2 != drawable) {
            Integer numValueOf = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f3074x = drawableMutate;
            if (drawableMutate instanceof C0529j) {
                numValueOf = Integer.valueOf(((C0529j) drawableMutate).f2941w);
            } else {
                ColorStateList colorStateListM2462G = AbstractC0836a.m2462G(drawableMutate);
                if (colorStateListM2462G != null) {
                    numValueOf = Integer.valueOf(colorStateListM2462G.getDefaultColor());
                }
            }
            this.f3075y = numValueOf;
            Drawable drawable3 = this.f3074x;
            boolean z6 = false;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f3074x.setState(getDrawableState());
                }
                Drawable drawable4 = this.f3074x;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1429c.m3427b(drawable4, AbstractC1893i0.m4298d(this));
                this.f3074x.setVisible(getVisibility() == 0, false);
                this.f3074x.setCallback(this);
            }
            if (this.f3074x != null && getTopInset() > 0) {
                z6 = true;
            }
            setWillNotDraw(!z6);
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    public void setStatusBarForegroundColor(int i7) {
        setStatusBarForeground(new ColorDrawable(i7));
    }

    public void setStatusBarForegroundResource(int i7) {
        setStatusBarForeground(AbstractC0836a.m2463H(getContext(), i7));
    }

    @Deprecated
    public void setTargetElevation(float f7) {
        AbstractC2206k.m4881a(this, f7);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z6 = i7 == 0;
        Drawable drawable = this.f3074x;
        if (drawable != null) {
            drawable.setVisible(z6, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3074x;
    }

    public AppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.appBarLayoutStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m1797b(layoutParams);
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class BaseBehavior<T extends AppBarLayout> extends AbstractC2202g {

        /* renamed from: l */
        public int f3077l;

        /* renamed from: m */
        public int f3078m;

        /* renamed from: n */
        public ValueAnimator f3079n;

        /* renamed from: o */
        public C0573f f3080o;

        /* renamed from: p */
        public WeakReference f3081p;

        /* renamed from: q */
        public boolean f3082q;

        public BaseBehavior() {
            this.f9064h = -1;
            this.f9066j = -1;
        }

        /* renamed from: C */
        public static View m1804C(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if ((childAt instanceof InterfaceC1923s) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
        /* renamed from: H */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static void m1805H(androidx.coordinatorlayout.widget.CoordinatorLayout r6, com.google.android.material.appbar.AppBarLayout r7, int r8, int r9, boolean r10) {
            /*
                int r0 = java.lang.Math.abs(r8)
                int r1 = r7.getChildCount()
                r2 = 0
                r3 = r2
            La:
                if (r3 >= r1) goto L20
                android.view.View r4 = r7.getChildAt(r3)
                int r5 = r4.getTop()
                if (r0 < r5) goto L1d
                int r5 = r4.getBottom()
                if (r0 > r5) goto L1d
                goto L21
            L1d:
                int r3 = r3 + 1
                goto La
            L20:
                r4 = 0
            L21:
                if (r4 == 0) goto L5c
                android.view.ViewGroup$LayoutParams r0 = r4.getLayoutParams()
                y3.c r0 = (p184y3.C2198c) r0
                int r0 = r0.f9055a
                r1 = r0 & 1
                if (r1 == 0) goto L5c
                java.util.WeakHashMap r1 = p151t2.AbstractC1945z0.f7889a
                int r1 = p151t2.AbstractC1889h0.m4273d(r4)
                r3 = 1
                if (r9 <= 0) goto L4a
                r9 = r0 & 12
                if (r9 == 0) goto L4a
                int r8 = -r8
                int r9 = r4.getBottom()
                int r9 = r9 - r1
                int r0 = r7.getTopInset()
                int r9 = r9 - r0
                if (r8 < r9) goto L5c
                goto L5d
            L4a:
                r9 = r0 & 2
                if (r9 == 0) goto L5c
                int r8 = -r8
                int r9 = r4.getBottom()
                int r9 = r9 - r1
                int r0 = r7.getTopInset()
                int r9 = r9 - r0
                if (r8 < r9) goto L5c
                goto L5d
            L5c:
                r3 = r2
            L5d:
                boolean r8 = r7.f3064n
                if (r8 == 0) goto L69
                android.view.View r8 = m1804C(r6)
                boolean r3 = r7.m1802f(r8)
            L69:
                boolean r8 = r7.m1801e(r3)
                if (r10 != 0) goto La9
                if (r8 == 0) goto Ld0
                androidx.emoji2.text.y r8 = r6.f1277d
                java.lang.Object r8 = r8.f1464d
                q.t r8 = (p126q.C1673t) r8
                java.lang.Object r8 = r8.get(r7)
                java.util.List r8 = (java.util.List) r8
                java.util.ArrayList r6 = r6.f1279f
                r6.clear()
                if (r8 == 0) goto L87
                r6.addAll(r8)
            L87:
                int r8 = r6.size()
            L8b:
                if (r2 >= r8) goto Ld0
                java.lang.Object r9 = r6.get(r2)
                android.view.View r9 = (android.view.View) r9
                android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
                f2.e r9 = (p043f2.C0821e) r9
                f2.b r9 = r9.f5136a
                boolean r10 = r9 instanceof com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
                if (r10 == 0) goto La6
                com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior r9 = (com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior) r9
                int r6 = r9.f9071h
                if (r6 == 0) goto Ld0
                goto La9
            La6:
                int r2 = r2 + 1
                goto L8b
            La9:
                android.graphics.drawable.Drawable r6 = r7.getBackground()
                if (r6 == 0) goto Lb6
                android.graphics.drawable.Drawable r6 = r7.getBackground()
                r6.jumpToCurrentState()
            Lb6:
                android.graphics.drawable.Drawable r6 = r7.getForeground()
                if (r6 == 0) goto Lc3
                android.graphics.drawable.Drawable r6 = r7.getForeground()
                r6.jumpToCurrentState()
            Lc3:
                android.animation.StateListAnimator r6 = r7.getStateListAnimator()
                if (r6 == 0) goto Ld0
                android.animation.StateListAnimator r6 = r7.getStateListAnimator()
                r6.jumpToCurrentState()
            Ld0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m1805H(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, int, int, boolean):void");
        }

        /* renamed from: B */
        public final void m1806B(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, int i7) {
            int iAbs = Math.abs(mo1819y() - i7);
            float fAbs = Math.abs(0.0f);
            int iRound = fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            int iMo1819y = mo1819y();
            if (iMo1819y == i7) {
                ValueAnimator valueAnimator = this.f3079n;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f3079n.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.f3079n;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f3079n = valueAnimator3;
                valueAnimator3.setInterpolator(AbstractC2156a.f8734e);
                this.f3079n.addUpdateListener(new C0568a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f3079n.setDuration(Math.min(iRound, 600));
            this.f3079n.setIntValues(iMo1819y, i7);
            this.f3079n.start();
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
        /* renamed from: D */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m1807D(androidx.coordinatorlayout.widget.CoordinatorLayout r9, com.google.android.material.appbar.AppBarLayout r10, android.view.View r11, int r12, int[] r13) {
            /*
                r8 = this;
                if (r12 == 0) goto L2b
                if (r12 >= 0) goto L11
                int r0 = r10.getTotalScrollRange()
                int r0 = -r0
                int r1 = r10.getDownNestedPreScrollRange()
                int r1 = r1 + r0
            Le:
                r6 = r0
                r7 = r1
                goto L18
            L11:
                int r0 = r10.getUpNestedPreScrollRange()
                int r0 = -r0
                r1 = 0
                goto Le
            L18:
                if (r6 == r7) goto L2b
                int r0 = r8.mo1819y()
                int r5 = r0 - r12
                r2 = r8
                r3 = r9
                r4 = r10
                int r9 = r2.mo1820z(r3, r4, r5, r6, r7)
                r10 = 1
                r13[r10] = r9
                goto L2c
            L2b:
                r4 = r10
            L2c:
                boolean r9 = r4.f3064n
                if (r9 == 0) goto L37
                boolean r9 = r4.m1802f(r11)
                r4.m1801e(r9)
            L37:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m1807D(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout, android.view.View, int, int[]):void");
        }

        /* renamed from: E */
        public final C0573f m1808E(Parcelable parcelable, AppBarLayout appBarLayout) {
            int iM4878w = m4878w();
            int childCount = appBarLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = appBarLayout.getChildAt(i7);
                int bottom = childAt.getBottom() + iM4878w;
                if (childAt.getTop() + iM4878w <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbstractC0046c.f89d;
                    }
                    C0573f c0573f = new C0573f(parcelable);
                    boolean z6 = iM4878w == 0;
                    c0573f.f3132f = z6;
                    c0573f.f3131e = !z6 && (-iM4878w) >= appBarLayout.getTotalScrollRange();
                    c0573f.f3133g = i7;
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    c0573f.f3135i = bottom == appBarLayout.getTopInset() + AbstractC1889h0.m4273d(childAt);
                    c0573f.f3134h = bottom / childAt.getHeight();
                    return c0573f;
                }
            }
            return null;
        }

        /* renamed from: F */
        public final void m1809F(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) {
            int paddingTop = appBarLayout.getPaddingTop() + appBarLayout.getTopInset();
            int iMo1819y = mo1819y() - paddingTop;
            int childCount = appBarLayout.getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    i7 = -1;
                    break;
                }
                View childAt = appBarLayout.getChildAt(i7);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                C2198c c2198c = (C2198c) childAt.getLayoutParams();
                if ((c2198c.f9055a & 32) == 32) {
                    top -= ((LinearLayout.LayoutParams) c2198c).topMargin;
                    bottom += ((LinearLayout.LayoutParams) c2198c).bottomMargin;
                }
                int i8 = -iMo1819y;
                if (top <= i8 && bottom >= i8) {
                    break;
                } else {
                    i7++;
                }
            }
            if (i7 >= 0) {
                View childAt2 = appBarLayout.getChildAt(i7);
                C2198c c2198c2 = (C2198c) childAt2.getLayoutParams();
                int i9 = c2198c2.f9055a;
                if ((i9 & 17) == 17) {
                    int topInset = -childAt2.getTop();
                    int iM4273d = -childAt2.getBottom();
                    if (i7 == 0) {
                        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                        if (AbstractC1889h0.m4271b(appBarLayout) && AbstractC1889h0.m4271b(childAt2)) {
                            topInset -= appBarLayout.getTopInset();
                        }
                    }
                    if ((i9 & 2) == 2) {
                        WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                        iM4273d += AbstractC1889h0.m4273d(childAt2);
                    } else if ((i9 & 5) == 5) {
                        WeakHashMap weakHashMap3 = AbstractC1945z0.f7889a;
                        int iM4273d2 = AbstractC1889h0.m4273d(childAt2) + iM4273d;
                        if (iMo1819y < iM4273d2) {
                            topInset = iM4273d2;
                        } else {
                            iM4273d = iM4273d2;
                        }
                    }
                    if ((i9 & 32) == 32) {
                        topInset += ((LinearLayout.LayoutParams) c2198c2).topMargin;
                        iM4273d -= ((LinearLayout.LayoutParams) c2198c2).bottomMargin;
                    }
                    if (iMo1819y < (iM4273d + topInset) / 2) {
                        topInset = iM4273d;
                    }
                    m1806B(coordinatorLayout, appBarLayout, AbstractC1445k.m3515n(topInset + paddingTop, -appBarLayout.getTotalScrollRange(), 0));
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
        /* renamed from: G */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void m1810G(androidx.coordinatorlayout.widget.CoordinatorLayout r12, com.google.android.material.appbar.AppBarLayout r13) {
            /*
                r11 = this;
                u2.h r0 = p158u2.C1988h.f7981j
                int r0 = r0.m4503a()
                p151t2.AbstractC1945z0.m4471m(r0, r12)
                r0 = 0
                p151t2.AbstractC1945z0.m4467i(r0, r12)
                u2.h r1 = p158u2.C1988h.f7982k
                int r1 = r1.m4503a()
                p151t2.AbstractC1945z0.m4471m(r1, r12)
                p151t2.AbstractC1945z0.m4467i(r0, r12)
                int r1 = r13.getTotalScrollRange()
                if (r1 != 0) goto L22
            L1f:
                r5 = r11
                goto Lba
            L22:
                int r1 = r12.getChildCount()
                r2 = r0
            L27:
                r3 = 0
                if (r2 >= r1) goto L3f
                android.view.View r4 = r12.getChildAt(r2)
                android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
                f2.e r5 = (p043f2.C0821e) r5
                f2.b r5 = r5.f5136a
                boolean r5 = r5 instanceof com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior
                if (r5 == 0) goto L3c
                r8 = r4
                goto L40
            L3c:
                int r2 = r2 + 1
                goto L27
            L3f:
                r8 = r3
            L40:
                if (r8 != 0) goto L43
                goto L1f
            L43:
                int r1 = r13.getChildCount()
                r2 = r0
            L48:
                if (r2 >= r1) goto L1f
                android.view.View r4 = r13.getChildAt(r2)
                android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
                y3.c r4 = (p184y3.C2198c) r4
                int r4 = r4.f9055a
                if (r4 == 0) goto Lb4
                android.view.View$AccessibilityDelegate r1 = p151t2.AbstractC1945z0.m4462d(r12)
                if (r1 == 0) goto L5f
                goto L67
            L5f:
                com.google.android.material.appbar.b r1 = new com.google.android.material.appbar.b
                r1.<init>(r11)
                p151t2.AbstractC1945z0.m4474p(r12, r1)
            L67:
                int r1 = r11.mo1819y()
                int r2 = r13.getTotalScrollRange()
                int r2 = -r2
                r10 = 1
                if (r1 == r2) goto L7e
                u2.h r1 = p158u2.C1988h.f7981j
                com.google.android.material.appbar.d r2 = new com.google.android.material.appbar.d
                r2.<init>(r13, r0)
                p151t2.AbstractC1945z0.m4472n(r12, r1, r3, r2)
                r0 = r10
            L7e:
                int r1 = r11.mo1819y()
                if (r1 == 0) goto La0
                r1 = -1
                boolean r1 = r8.canScrollVertically(r1)
                if (r1 == 0) goto La2
                int r1 = r13.getDownNestedPreScrollRange()
                int r9 = -r1
                if (r9 == 0) goto La0
                u2.h r0 = p158u2.C1988h.f7982k
                com.google.android.material.appbar.c r4 = new com.google.android.material.appbar.c
                r5 = r11
                r6 = r12
                r7 = r13
                r4.<init>(r5, r6, r7, r8, r9)
                p151t2.AbstractC1945z0.m4472n(r6, r0, r3, r4)
                goto Lb1
            La0:
                r5 = r11
                goto Lb0
            La2:
                r5 = r11
                r6 = r12
                r7 = r13
                u2.h r12 = p158u2.C1988h.f7982k
                com.google.android.material.appbar.d r13 = new com.google.android.material.appbar.d
                r13.<init>(r7, r10)
                p151t2.AbstractC1945z0.m4472n(r6, r12, r3, r13)
                goto Lb1
            Lb0:
                r10 = r0
            Lb1:
                r5.f3082q = r10
                return
            Lb4:
                r5 = r11
                r6 = r12
                r7 = r13
                int r2 = r2 + 1
                goto L48
            Lba:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.m1810G(androidx.coordinatorlayout.widget.CoordinatorLayout, com.google.android.material.appbar.AppBarLayout):void");
        }

        @Override // p184y3.AbstractC2204i, p043f2.AbstractC0818b
        /* renamed from: l */
        public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
            int iRound;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.mo1811l(coordinatorLayout, appBarLayout, i7);
            int pendingAction = appBarLayout.getPendingAction();
            C0573f c0573f = this.f3080o;
            if (c0573f == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z6 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i8 = -appBarLayout.getUpNestedPreScrollRange();
                        if (z6) {
                            m1806B(coordinatorLayout, appBarLayout, i8);
                        } else {
                            m4875A(coordinatorLayout, appBarLayout, i8);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z6) {
                            m1806B(coordinatorLayout, appBarLayout, 0);
                        } else {
                            m4875A(coordinatorLayout, appBarLayout, 0);
                        }
                    }
                }
            } else if (c0573f.f3131e) {
                m4875A(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
            } else if (c0573f.f3132f) {
                m4875A(coordinatorLayout, appBarLayout, 0);
            } else {
                View childAt = appBarLayout.getChildAt(c0573f.f3133g);
                int i9 = -childAt.getBottom();
                if (this.f3080o.f3135i) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    iRound = appBarLayout.getTopInset() + AbstractC1889h0.m4273d(childAt) + i9;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.f3080o.f3134h) + i9;
                }
                m4875A(coordinatorLayout, appBarLayout, iRound);
            }
            appBarLayout.f3058h = 0;
            this.f3080o = null;
            int iM3515n = AbstractC1445k.m3515n(m4878w(), -appBarLayout.getTotalScrollRange(), 0);
            C2205j c2205j = this.f9072c;
            if (c2205j != null) {
                c2205j.m4880b(iM3515n);
            } else {
                this.f9073d = iM3515n;
            }
            m1805H(coordinatorLayout, appBarLayout, m4878w(), 0, true);
            appBarLayout.m1800d(m4878w());
            m1810G(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: m */
        public final boolean mo1812m(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((C0821e) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.m755v(i7, i8, View.MeasureSpec.makeMeasureSpec(0, 0), appBarLayout);
            return true;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: o */
        public final /* bridge */ /* synthetic */ void mo1813o(CoordinatorLayout coordinatorLayout, View view, View view2, int i7, int i8, int[] iArr, int i9) {
            m1807D(coordinatorLayout, (AppBarLayout) view, view2, i8, iArr);
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: p */
        public final void mo1814p(CoordinatorLayout coordinatorLayout, View view, int i7, int i8, int i9, int[] iArr) {
            CoordinatorLayout coordinatorLayout2;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i9 < 0) {
                coordinatorLayout2 = coordinatorLayout;
                iArr[1] = mo1820z(coordinatorLayout2, appBarLayout, mo1819y() - i9, -appBarLayout.getDownNestedScrollRange(), 0);
            } else {
                coordinatorLayout2 = coordinatorLayout;
            }
            if (i9 == 0) {
                m1810G(coordinatorLayout2, appBarLayout);
            }
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: r */
        public final void mo1815r(View view, Parcelable parcelable) {
            if (parcelable instanceof C0573f) {
                this.f3080o = (C0573f) parcelable;
            } else {
                this.f3080o = null;
            }
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: s */
        public final Parcelable mo1816s(View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            C0573f c0573fM1808E = m1808E(absSavedState, (AppBarLayout) view);
            return c0573fM1808E == null ? absSavedState : c0573fM1808E;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: t */
        public final boolean mo1817t(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i7, int i8) {
            ValueAnimator valueAnimator;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            boolean z6 = (i7 & 2) != 0 && (appBarLayout.f3064n || (appBarLayout.getTotalScrollRange() != 0 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()));
            if (z6 && (valueAnimator = this.f3079n) != null) {
                valueAnimator.cancel();
            }
            this.f3081p = null;
            this.f3078m = i8;
            return z6;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: u */
        public final void mo1818u(CoordinatorLayout coordinatorLayout, View view, View view2, int i7) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f3078m == 0 || i7 == 1) {
                m1809F(coordinatorLayout, appBarLayout);
                if (appBarLayout.f3064n) {
                    appBarLayout.m1801e(appBarLayout.m1802f(view2));
                }
            }
            this.f3081p = new WeakReference(view2);
        }

        @Override // p184y3.AbstractC2202g
        /* renamed from: y */
        public final int mo1819y() {
            return m4878w() + this.f3077l;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:55:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0141  */
        @Override // p184y3.AbstractC2202g
        /* renamed from: z */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int mo1820z(androidx.coordinatorlayout.widget.CoordinatorLayout r17, android.view.View r18, int r19, int r20, int r21) {
            /*
                Method dump skipped, instructions count: 333
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.AppBarLayout.BaseBehavior.mo1820z(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, int, int, int):int");
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(0);
            this.f9064h = -1;
            this.f9066j = -1;
        }
    }

    /* JADX WARN: Finally extract failed */
    public AppBarLayout(Context context, AttributeSet attributeSet, int i7) {
        Integer numValueOf;
        int iM2976a;
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Design_AppBarLayout), attributeSet, i7);
        this.f3054d = -1;
        this.f3055e = -1;
        this.f3056f = -1;
        this.f3058h = 0;
        this.f3070t = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        int i8 = Build.VERSION.SDK_INT;
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context3, attributeSet, AbstractC2206k.f9078a, i7, R.style.Widget_Design_AppBarLayout, new int[0]);
        try {
            if (typedArrayM4092m.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, typedArrayM4092m.getResourceId(0, 0)));
            }
            typedArrayM4092m.recycle();
            TypedArray typedArrayM4092m2 = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8257a, i7, R.style.Widget_Design_AppBarLayout, new int[0]);
            Drawable drawable = typedArrayM4092m2.getDrawable(0);
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(this, drawable);
            final ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(context2, typedArrayM4092m2, 6);
            this.f3067q = colorStateListM3792v != null;
            final ColorStateList colorStateListM2462G = AbstractC0836a.m2462G(getBackground());
            if (colorStateListM2462G != null) {
                final C0529j c0529j = new C0529j();
                c0529j.m1758m(colorStateListM2462G);
                if (colorStateListM3792v != null) {
                    Context context4 = getContext();
                    TypedValue typedValueM3767c0 = AbstractC1593j.m3767c0(context4, R.attr.colorSurface);
                    if (typedValueM3767c0 != null) {
                        int i9 = typedValueM3767c0.resourceId;
                        if (i9 != 0) {
                            iM2976a = AbstractC1120c.m2976a(context4, i9);
                        } else {
                            iM2976a = typedValueM3767c0.data;
                        }
                        numValueOf = Integer.valueOf(iM2976a);
                    } else {
                        numValueOf = null;
                    }
                    final Integer num = numValueOf;
                    this.f3069s = new ValueAnimator.AnimatorUpdateListener() { // from class: y3.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num2;
                            AppBarLayout appBarLayout = this.f9048a;
                            ArrayList arrayList = appBarLayout.f3070t;
                            int iM2470Q = AbstractC0836a.m2470Q(colorStateListM2462G.getDefaultColor(), ((Float) valueAnimator.getAnimatedValue()).floatValue(), colorStateListM3792v.getDefaultColor());
                            ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM2470Q);
                            C0529j c0529j2 = c0529j;
                            c0529j2.m1758m(colorStateListValueOf);
                            if (appBarLayout.f3074x != null && (num2 = appBarLayout.f3075y) != null && num2.equals(num)) {
                                AbstractC1428b.m3423g(appBarLayout.f3074x, iM2470Q);
                            }
                            if (arrayList.isEmpty()) {
                                return;
                            }
                            int size = arrayList.size();
                            int i10 = 0;
                            while (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                if (obj != null) {
                                    throw new ClassCastException();
                                }
                                if (c0529j2.f2921c.f2904c != null) {
                                    throw null;
                                }
                            }
                        }
                    };
                    AbstractC1889h0.m4286q(this, c0529j);
                } else {
                    c0529j.m1756k(context2);
                    this.f3069s = new ValueAnimator.AnimatorUpdateListener() { // from class: y3.b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i10 = AppBarLayout.f3051B;
                            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            c0529j.m1757l(fFloatValue);
                            AppBarLayout appBarLayout = this.f9053a;
                            Drawable drawable2 = appBarLayout.f3074x;
                            if (drawable2 instanceof C0529j) {
                                ((C0529j) drawable2).m1757l(fFloatValue);
                            }
                            Iterator it = appBarLayout.f3070t.iterator();
                            if (it.hasNext()) {
                                throw AbstractC0068h.m147g(it);
                            }
                        }
                    };
                    AbstractC1889h0.m4286q(this, c0529j);
                }
            }
            this.f3071u = AbstractC1593j.m3771e0(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.f3072v = AbstractC1593j.m3772f0(context2, R.attr.motionEasingStandardInterpolator, AbstractC2156a.f8730a);
            if (typedArrayM4092m2.hasValue(4)) {
                this.f3058h = typedArrayM4092m2.getBoolean(4, false) ? 1 : 2;
                requestLayout();
            }
            if (typedArrayM4092m2.hasValue(3)) {
                AbstractC2206k.m4881a(this, typedArrayM4092m2.getDimensionPixelSize(3, 0));
            }
            if (i8 >= 26) {
                if (typedArrayM4092m2.hasValue(2)) {
                    setKeyboardNavigationCluster(typedArrayM4092m2.getBoolean(2, false));
                }
                if (typedArrayM4092m2.hasValue(1)) {
                    setTouchscreenBlocksFocus(typedArrayM4092m2.getBoolean(1, false));
                }
            }
            this.f3076z = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f3064n = typedArrayM4092m2.getBoolean(5, false);
            this.f3065o = typedArrayM4092m2.getResourceId(7, -1);
            setStatusBarForeground(typedArrayM4092m2.getDrawable(8));
            typedArrayM4092m2.recycle();
            AbstractC1909n0.m4358u(this, new C1732b(17, this));
        } catch (Throwable th) {
            typedArrayM4092m.recycle();
            throw th;
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        C2198c c2198c = new C2198c(-1, -2);
        c2198c.f9055a = 1;
        return c2198c;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return m1797b(layoutParams);
    }

    public void setExpanded(boolean z6, boolean z7) {
        this.f3058h = (z6 ? 1 : 2) | (z7 ? 4 : 0) | 8;
        requestLayout();
    }
}

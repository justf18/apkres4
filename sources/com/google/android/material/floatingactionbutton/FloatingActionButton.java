package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p001a0.C0001a;
import p010b0.C0409a;
import p014b4.C0507b;
import p014b4.C0508c;
import p014b4.C0509d;
import p014b4.C0510e;
import p015b5.C0529j;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p043f2.AbstractC0818b;
import p043f2.C0821e;
import p043f2.InterfaceC0817a;
import p043f2.ViewTreeObserverOnPreDrawListenerC0822f;
import p046f5.C0832a;
import p070i5.AbstractC1018a;
import p085k5.C1199b;
import p087l.C1220a;
import p087l.C1322v;
import p115o4.InterfaceC1547a;
import p121p1.AbstractC1593j;
import p123p4.AbstractC1628r;
import p123p4.C1614d;
import p123p4.C1620j;
import p123p4.C1621k;
import p123p4.C1630t;
import p138r4.AbstractC1768e;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.C2160e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements InterfaceC1547a, InterfaceC0516a0, InterfaceC0817a {

    /* renamed from: d */
    public ColorStateList f3490d;

    /* renamed from: e */
    public PorterDuff.Mode f3491e;

    /* renamed from: f */
    public ColorStateList f3492f;

    /* renamed from: g */
    public PorterDuff.Mode f3493g;

    /* renamed from: h */
    public ColorStateList f3494h;

    /* renamed from: i */
    public int f3495i;

    /* renamed from: j */
    public int f3496j;

    /* renamed from: k */
    public int f3497k;

    /* renamed from: l */
    public int f3498l;

    /* renamed from: m */
    public boolean f3499m;

    /* renamed from: n */
    public final Rect f3500n;

    /* renamed from: o */
    public final Rect f3501o;

    /* renamed from: p */
    public final C0409a f3502p;

    /* renamed from: q */
    public final C1220a f3503q;

    /* renamed from: r */
    public C1630t f3504r;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private AbstractC1628r getImpl() {
        if (this.f3504r == null) {
            this.f3504r = new C1630t(this, new C0001a(29, this));
        }
        return this.f3504r;
    }

    /* renamed from: c */
    public final void m1958c(C0507b c0507b) {
        AbstractC1628r impl = getImpl();
        if (impl.f7116t == null) {
            impl.f7116t = new ArrayList();
        }
        impl.f7116t.add(c0507b);
    }

    /* renamed from: d */
    public final void m1959d(C0507b c0507b) {
        AbstractC1628r impl = getImpl();
        if (impl.f7115s == null) {
            impl.f7115s = new ArrayList();
        }
        impl.f7115s.add(c0507b);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo3855j(getDrawableState());
    }

    /* renamed from: e */
    public final void m1960e(C0508c c0508c) {
        AbstractC1628r impl = getImpl();
        C1620j c1620j = new C1620j(this, c0508c);
        if (impl.f7117u == null) {
            impl.f7117u = new ArrayList();
        }
        impl.f7117u.add(c1620j);
    }

    /* renamed from: f */
    public final int m1961f(int i7) {
        int i8 = this.f3496j;
        if (i8 != 0) {
            return i8;
        }
        Resources resources = getResources();
        return i7 != -1 ? i7 != 1 ? resources.getDimensionPixelSize(R.dimen.design_fab_size_normal) : resources.getDimensionPixelSize(R.dimen.design_fab_size_mini) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m1961f(1) : m1961f(0);
    }

    /* renamed from: g */
    public final void m1962g(C0510e c0510e, boolean z6) {
        AbstractC1628r impl = getImpl();
        int i7 = 0;
        C0170o2 c0170o2 = c0510e == null ? null : new C0170o2(22, this, c0510e, 0 == true ? 1 : 0);
        FloatingActionButton floatingActionButton = impl.f7118v;
        FloatingActionButton floatingActionButton2 = impl.f7118v;
        if (floatingActionButton.getVisibility() == 0) {
            if (impl.f7114r == 1) {
                return;
            }
        } else if (impl.f7114r != 2) {
            return;
        }
        Animator animator = impl.f7108l;
        if (animator != null) {
            animator.cancel();
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4316c(floatingActionButton2) || floatingActionButton2.isInEditMode()) {
            floatingActionButton2.m1974a(z6 ? 8 : 4, z6);
            if (c0170o2 != null) {
                ((AbstractC1593j) c0170o2.f862d).mo1731U((FloatingActionButton) c0170o2.f863e);
                return;
            }
            return;
        }
        C2160e c2160e = impl.f7110n;
        AnimatorSet animatorSetM3848b = c2160e != null ? impl.m3848b(c2160e, 0.0f, 0.0f, 0.0f) : impl.m3849c(0.0f, 0.4f, 0.4f, AbstractC1628r.f7087F, AbstractC1628r.f7088G);
        animatorSetM3848b.addListener(new C1621k(impl, z6, c0170o2));
        ArrayList arrayList = impl.f7116t;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                animatorSetM3848b.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetM3848b.start();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f3490d;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f3491e;
    }

    @Override // p043f2.InterfaceC0817a
    public AbstractC0818b getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo3850e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f7105i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f7106j;
    }

    public Drawable getContentBackground() {
        return getImpl().f7101e;
    }

    public int getCustomSize() {
        return this.f3496j;
    }

    public int getExpandedComponentIdHint() {
        return this.f3503q.f6202b;
    }

    public C2160e getHideMotionSpec() {
        return getImpl().f7110n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f3494h;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f3494h;
    }

    public C0535p getShapeAppearanceModel() {
        C0535p c0535p = getImpl().f7097a;
        c0535p.getClass();
        return c0535p;
    }

    public C2160e getShowMotionSpec() {
        return getImpl().f7109m;
    }

    public int getSize() {
        return this.f3495i;
    }

    public int getSizeDimension() {
        return m1961f(this.f3495i);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f3492f;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f3493g;
    }

    public boolean getUseCompatPadding() {
        return this.f3499m;
    }

    /* renamed from: h */
    public final boolean m1963h() {
        AbstractC1628r impl = getImpl();
        if (impl.f7118v.getVisibility() == 0) {
            if (impl.f7114r != 1) {
                return false;
            }
        } else if (impl.f7114r == 2) {
            return false;
        }
        return true;
    }

    /* renamed from: i */
    public final boolean m1964i() {
        AbstractC1628r impl = getImpl();
        if (impl.f7118v.getVisibility() != 0) {
            if (impl.f7114r != 2) {
                return false;
            }
        } else if (impl.f7114r == 1) {
            return false;
        }
        return true;
    }

    /* renamed from: j */
    public final void m1965j(Rect rect) {
        int i7 = rect.left;
        Rect rect2 = this.f3500n;
        rect.left = i7 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo3853h();
    }

    /* renamed from: k */
    public final void m1966k() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f3492f;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f3493g;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C1322v.m3249c(colorForState, mode));
    }

    /* renamed from: l */
    public final void m1967l(C0509d c0509d, boolean z6) {
        AbstractC1628r impl = getImpl();
        int i7 = 0;
        C0170o2 c0170o2 = c0509d == null ? null : new C0170o2(22, this, c0509d, 0 == true ? 1 : 0);
        FloatingActionButton floatingActionButton = impl.f7118v;
        Matrix matrix = impl.f7095A;
        FloatingActionButton floatingActionButton2 = impl.f7118v;
        if (floatingActionButton.getVisibility() != 0) {
            if (impl.f7114r == 2) {
                return;
            }
        } else if (impl.f7114r != 1) {
            return;
        }
        Animator animator = impl.f7108l;
        if (animator != null) {
            animator.cancel();
        }
        boolean z7 = impl.f7109m == null;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4316c(floatingActionButton2) || floatingActionButton2.isInEditMode()) {
            floatingActionButton.m1974a(0, z6);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f7112p = 1.0f;
            impl.m3847a(1.0f, matrix);
            floatingActionButton2.setImageMatrix(matrix);
            if (c0170o2 != null) {
                ((AbstractC1593j) c0170o2.f862d).mo1730W();
                return;
            }
            return;
        }
        if (floatingActionButton.getVisibility() != 0) {
            floatingActionButton.setAlpha(0.0f);
            floatingActionButton.setScaleY(z7 ? 0.4f : 0.0f);
            floatingActionButton.setScaleX(z7 ? 0.4f : 0.0f);
            float f7 = z7 ? 0.4f : 0.0f;
            impl.f7112p = f7;
            impl.m3847a(f7, matrix);
            floatingActionButton2.setImageMatrix(matrix);
        }
        C2160e c2160e = impl.f7109m;
        AnimatorSet animatorSetM3848b = c2160e != null ? impl.m3848b(c2160e, 1.0f, 1.0f, 1.0f) : impl.m3849c(1.0f, 1.0f, 1.0f, AbstractC1628r.f7085D, AbstractC1628r.f7086E);
        animatorSetM3848b.addListener(new C1199b(impl, z6, c0170o2));
        ArrayList arrayList = impl.f7115s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                animatorSetM3848b.addListener((Animator.AnimatorListener) obj);
            }
        }
        animatorSetM3848b.start();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC1628r impl = getImpl();
        FloatingActionButton floatingActionButton = impl.f7118v;
        C0529j c0529j = impl.f7098b;
        if (c0529j != null) {
            AbstractC0000a.m30p0(floatingActionButton, c0529j);
        }
        if (impl instanceof C1630t) {
            return;
        }
        ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
        if (impl.f7096B == null) {
            impl.f7096B = new ViewTreeObserverOnPreDrawListenerC0822f(1, impl);
        }
        viewTreeObserver.addOnPreDrawListener(impl.f7096B);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AbstractC1628r impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f7118v.getViewTreeObserver();
        ViewTreeObserverOnPreDrawListenerC0822f viewTreeObserverOnPreDrawListenerC0822f = impl.f7096B;
        if (viewTreeObserverOnPreDrawListenerC0822f != null) {
            viewTreeObserver.removeOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0822f);
            impl.f7096B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i7, int i8) {
        int sizeDimension = getSizeDimension();
        this.f3497k = (sizeDimension - this.f3498l) / 2;
        getImpl().m3863r();
        int iMin = Math.min(View.resolveSize(sizeDimension, i7), View.resolveSize(sizeDimension, i8));
        Rect rect = this.f3500n;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0832a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0832a c0832a = (C0832a) parcelable;
        super.onRestoreInstanceState(c0832a.f90c);
        Bundle bundle = (Bundle) c0832a.f5189e.get("expandableWidgetHelper");
        bundle.getClass();
        C1220a c1220a = this.f3503q;
        c1220a.getClass();
        c1220a.f6201a = bundle.getBoolean("expanded", false);
        c1220a.f6202b = bundle.getInt("expandedComponentIdHint", 0);
        if (c1220a.f6201a) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) c1220a.f6203c;
            ViewParent parent = floatingActionButton.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).m748m(floatingActionButton);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        C0832a c0832a = new C0832a(parcelableOnSaveInstanceState);
        C1220a c1220a = this.f3503q;
        c1220a.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", c1220a.f6201a);
        bundle.putInt("expandedComponentIdHint", c1220a.f6202b);
        c0832a.f5189e.put("expandableWidgetHelper", bundle);
        return c0832a;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.f3501o;
            rect.set(0, 0, measuredWidth, measuredHeight);
            m1965j(rect);
            C1630t c1630t = this.f3504r;
            int i7 = -(c1630t.f7102f ? Math.max((c1630t.f7107k - c1630t.f7118v.getSizeDimension()) / 2, 0) : 0);
            rect.inset(i7, i7);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f3490d != colorStateList) {
            this.f3490d = colorStateList;
            AbstractC1628r impl = getImpl();
            C0529j c0529j = impl.f7098b;
            if (c0529j != null) {
                c0529j.setTintList(colorStateList);
            }
            C1614d c1614d = impl.f7100d;
            if (c1614d != null) {
                if (colorStateList != null) {
                    c1614d.f7045m = colorStateList.getColorForState(c1614d.getState(), c1614d.f7045m);
                }
                c1614d.f7048p = colorStateList;
                c1614d.f7046n = true;
                c1614d.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f3491e != mode) {
            this.f3491e = mode;
            C0529j c0529j = getImpl().f7098b;
            if (c0529j != null) {
                c0529j.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f7) {
        AbstractC1628r impl = getImpl();
        if (impl.f7104h != f7) {
            impl.f7104h = f7;
            impl.mo3856k(f7, impl.f7105i, impl.f7106j);
        }
    }

    public void setCompatElevationResource(int i7) {
        setCompatElevation(getResources().getDimension(i7));
    }

    public void setCompatHoveredFocusedTranslationZ(float f7) {
        AbstractC1628r impl = getImpl();
        if (impl.f7105i != f7) {
            impl.f7105i = f7;
            impl.mo3856k(impl.f7104h, f7, impl.f7106j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i7) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i7));
    }

    public void setCompatPressedTranslationZ(float f7) {
        AbstractC1628r impl = getImpl();
        if (impl.f7106j != f7) {
            impl.f7106j = f7;
            impl.mo3856k(impl.f7104h, impl.f7105i, f7);
        }
    }

    public void setCompatPressedTranslationZResource(int i7) {
        setCompatPressedTranslationZ(getResources().getDimension(i7));
    }

    public void setCustomSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i7 != this.f3496j) {
            this.f3496j = i7;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        C0529j c0529j = getImpl().f7098b;
        if (c0529j != null) {
            c0529j.m1757l(f7);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z6) {
        if (z6 != getImpl().f7102f) {
            getImpl().f7102f = z6;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i7) {
        this.f3503q.f6202b = i7;
    }

    public void setHideMotionSpec(C2160e c2160e) {
        getImpl().f7110n = c2160e;
    }

    public void setHideMotionSpecResource(int i7) {
        setHideMotionSpec(C2160e.m4808b(getContext(), i7));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            AbstractC1628r impl = getImpl();
            float f7 = impl.f7112p;
            impl.f7112p = f7;
            Matrix matrix = impl.f7095A;
            impl.m3847a(f7, matrix);
            impl.f7118v.setImageMatrix(matrix);
            if (this.f3492f != null) {
                m1966k();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        this.f3502p.m1422g(i7);
        m1966k();
    }

    public void setMaxImageSize(int i7) {
        this.f3498l = i7;
        AbstractC1628r impl = getImpl();
        if (impl.f7113q != i7) {
            impl.f7113q = i7;
            float f7 = impl.f7112p;
            impl.f7112p = f7;
            Matrix matrix = impl.f7095A;
            impl.m3847a(f7, matrix);
            impl.f7118v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i7) {
        setRippleColor(ColorStateList.valueOf(i7));
    }

    @Override // android.view.View
    public void setScaleX(float f7) {
        super.setScaleX(f7);
        getImpl().m3857l();
    }

    @Override // android.view.View
    public void setScaleY(float f7) {
        super.setScaleY(f7);
        getImpl().m3857l();
    }

    public void setShadowPaddingEnabled(boolean z6) {
        AbstractC1628r impl = getImpl();
        impl.f7103g = z6;
        impl.m3863r();
    }

    @Override // p015b5.InterfaceC0516a0
    public void setShapeAppearanceModel(C0535p c0535p) {
        getImpl().m3860o(c0535p);
    }

    public void setShowMotionSpec(C2160e c2160e) {
        getImpl().f7109m = c2160e;
    }

    public void setShowMotionSpecResource(int i7) {
        setShowMotionSpec(C2160e.m4808b(getContext(), i7));
    }

    public void setSize(int i7) {
        this.f3496j = 0;
        if (i7 != this.f3495i) {
            this.f3495i = i7;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f3492f != colorStateList) {
            this.f3492f = colorStateList;
            m1966k();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f3493g != mode) {
            this.f3493g = mode;
            m1966k();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f7) {
        super.setTranslationX(f7);
        getImpl().m3858m();
    }

    @Override // android.view.View
    public void setTranslationY(float f7) {
        super.setTranslationY(f7);
        getImpl().m3858m();
    }

    @Override // android.view.View
    public void setTranslationZ(float f7) {
        super.setTranslationZ(f7);
        getImpl().m3858m();
    }

    public void setUseCompatPadding(boolean z6) {
        if (this.f3499m != z6) {
            this.f3499m = z6;
            getImpl().mo3854i();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static class BaseBehavior<T extends FloatingActionButton> extends AbstractC0818b {

        /* renamed from: c */
        public Rect f3505c;

        /* renamed from: d */
        public final boolean f3506d;

        public BaseBehavior() {
            this.f3506d = true;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: e */
        public final boolean mo1954e(View view, Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            Rect rect2 = floatingActionButton.f3500n;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: g */
        public final void mo1874g(C0821e c0821e) {
            if (c0821e.f5143h == 0) {
                c0821e.f5143h = 80;
            }
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: h */
        public final boolean mo1823h(CoordinatorLayout coordinatorLayout, View view, View view2) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                m1968w(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof C0821e ? ((C0821e) layoutParams).f5136a instanceof BottomSheetBehavior : false) {
                    m1969x(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // p043f2.AbstractC0818b
        /* renamed from: l */
        public final boolean mo1811l(CoordinatorLayout coordinatorLayout, View view, int i7) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList arrayListM750o = coordinatorLayout.m750o(floatingActionButton);
            int size = arrayListM750o.size();
            int i8 = 0;
            for (int i9 = 0; i9 < size; i9++) {
                View view2 = (View) arrayListM750o.get(i9);
                if (!(view2 instanceof AppBarLayout)) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if ((layoutParams instanceof C0821e ? ((C0821e) layoutParams).f5136a instanceof BottomSheetBehavior : false) && m1969x(view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m1968w(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m754u(i7, floatingActionButton);
            Rect rect = floatingActionButton.f3500n;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                C0821e c0821e = (C0821e) floatingActionButton.getLayoutParams();
                int i10 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c0821e).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c0821e).leftMargin ? -rect.left : 0;
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c0821e).bottomMargin) {
                    i8 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c0821e).topMargin) {
                    i8 = -rect.top;
                }
                if (i8 != 0) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    floatingActionButton.offsetTopAndBottom(i8);
                }
                if (i10 != 0) {
                    WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                    floatingActionButton.offsetLeftAndRight(i10);
                }
            }
            return true;
        }

        /* renamed from: w */
        public final boolean m1968w(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            C0821e c0821e = (C0821e) floatingActionButton.getLayoutParams();
            if (!this.f3506d || c0821e.f5141f != appBarLayout.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (this.f3505c == null) {
                this.f3505c = new Rect();
            }
            Rect rect = this.f3505c;
            AbstractC1768e.m4077a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m1962g(null, false);
                return true;
            }
            floatingActionButton.m1967l(null, false);
            return true;
        }

        /* renamed from: x */
        public final boolean m1969x(View view, FloatingActionButton floatingActionButton) {
            C0821e c0821e = (C0821e) floatingActionButton.getLayoutParams();
            if (!this.f3506d || c0821e.f5141f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((C0821e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m1962g(null, false);
                return true;
            }
            floatingActionButton.m1967l(null, false);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8285t);
            this.f3506d = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f3494h != colorStateList) {
            this.f3494h = colorStateList;
            getImpl().mo3859n(this.f3494h);
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Design_FloatingActionButton), attributeSet, i7);
        this.f3500n = new Rect();
        this.f3501o = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8284s, i7, R.style.Widget_Design_FloatingActionButton, new int[0]);
        this.f3490d = AbstractC1593j.m3792v(context2, typedArrayM4092m, 1);
        this.f3491e = AbstractC1769e0.m4094o(typedArrayM4092m.getInt(2, -1), null);
        this.f3494h = AbstractC1593j.m3792v(context2, typedArrayM4092m, 12);
        this.f3495i = typedArrayM4092m.getInt(7, -1);
        this.f3496j = typedArrayM4092m.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = typedArrayM4092m.getDimensionPixelSize(3, 0);
        float dimension = typedArrayM4092m.getDimension(4, 0.0f);
        float dimension2 = typedArrayM4092m.getDimension(9, 0.0f);
        float dimension3 = typedArrayM4092m.getDimension(11, 0.0f);
        this.f3499m = typedArrayM4092m.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayM4092m.getDimensionPixelSize(10, 0));
        C2160e c2160eM4807a = C2160e.m4807a(context2, typedArrayM4092m, 15);
        C2160e c2160eM4807a2 = C2160e.m4807a(context2, typedArrayM4092m, 8);
        C0535p c0535pM1768a = C0535p.m1772c(context2, attributeSet, i7, R.style.Widget_Design_FloatingActionButton, C0535p.f2959m).m1768a();
        boolean z6 = typedArrayM4092m.getBoolean(5, false);
        setEnabled(typedArrayM4092m.getBoolean(0, true));
        typedArrayM4092m.recycle();
        C0409a c0409a = new C0409a(this);
        this.f3502p = c0409a;
        c0409a.m1420e(attributeSet, i7);
        this.f3503q = new C1220a(this);
        getImpl().m3860o(c0535pM1768a);
        getImpl().mo3852g(this.f3490d, this.f3491e, this.f3494h, dimensionPixelSize);
        getImpl().f7107k = dimensionPixelSize2;
        AbstractC1628r impl = getImpl();
        if (impl.f7104h != dimension) {
            impl.f7104h = dimension;
            impl.mo3856k(dimension, impl.f7105i, impl.f7106j);
        }
        AbstractC1628r impl2 = getImpl();
        if (impl2.f7105i != dimension2) {
            impl2.f7105i = dimension2;
            impl2.mo3856k(impl2.f7104h, dimension2, impl2.f7106j);
        }
        AbstractC1628r impl3 = getImpl();
        if (impl3.f7106j != dimension3) {
            impl3.f7106j = dimension3;
            impl3.mo3856k(impl3.f7104h, impl3.f7105i, dimension3);
        }
        getImpl().f7109m = c2160eM4807a;
        getImpl().f7110n = c2160eM4807a2;
        getImpl().f7102f = z6;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
    }
}

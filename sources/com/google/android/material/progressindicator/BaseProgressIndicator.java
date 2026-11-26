package com.google.android.material.progressindicator;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1900k0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p174w4.AbstractC2089d;
import p174w4.AbstractC2097l;
import p174w4.AbstractC2098m;
import p174w4.C2086a;
import p174w4.C2088c;
import p174w4.C2095j;
import p174w4.C2100o;
import p174w4.RunnableC2087b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public abstract class BaseProgressIndicator<S extends AbstractC2089d> extends ProgressBar {

    /* renamed from: o */
    public static final /* synthetic */ int f3672o = 0;

    /* renamed from: c */
    public final AbstractC2089d f3673c;

    /* renamed from: d */
    public int f3674d;

    /* renamed from: e */
    public boolean f3675e;

    /* renamed from: f */
    public final boolean f3676f;

    /* renamed from: g */
    public final int f3677g;

    /* renamed from: h */
    public C2086a f3678h;

    /* renamed from: i */
    public boolean f3679i;

    /* renamed from: j */
    public int f3680j;

    /* renamed from: k */
    public final RunnableC2087b f3681k;

    /* renamed from: l */
    public final RunnableC2087b f3682l;

    /* renamed from: m */
    public final C2088c f3683m;

    /* renamed from: n */
    public final C2088c f3684n;

    public BaseProgressIndicator(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_ProgressIndicator), attributeSet, i7);
        this.f3679i = false;
        this.f3680j = 4;
        this.f3681k = new RunnableC2087b(this, 0);
        this.f3682l = new RunnableC2087b(this, 1);
        this.f3683m = new C2088c(0, this);
        this.f3684n = new C2088c(1, this);
        Context context2 = getContext();
        this.f3673c = mo1996a(context2, attributeSet);
        AbstractC1769e0.m4082c(context2, attributeSet, i7, i8);
        int[] iArr = AbstractC2085a.f8263d;
        AbstractC1769e0.m4083d(context2, attributeSet, iArr, i7, i8, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i7, i8);
        typedArrayObtainStyledAttributes.getInt(5, -1);
        this.f3677g = Math.min(typedArrayObtainStyledAttributes.getInt(3, -1), 1000);
        typedArrayObtainStyledAttributes.recycle();
        this.f3678h = new C2086a();
        this.f3676f = true;
    }

    private AbstractC2098m getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().f8349n;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().f8326n;
    }

    /* renamed from: a */
    public abstract AbstractC2089d mo1996a(Context context, AttributeSet attributeSet);

    /* renamed from: b */
    public final boolean m1997b() {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1900k0.m4315b(this) || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.f3673c.f8302f;
    }

    public int[] getIndicatorColor() {
        return this.f3673c.f8299c;
    }

    public int getShowAnimationBehavior() {
        return this.f3673c.f8301e;
    }

    public int getTrackColor() {
        return this.f3673c.f8300d;
    }

    public int getTrackCornerRadius() {
        return this.f3673c.f8298b;
    }

    public int getTrackThickness() {
        return this.f3673c.f8297a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f8350o.mo4651c(this.f3683m);
        }
        C2095j progressDrawable = getProgressDrawable();
        C2088c c2088c = this.f3684n;
        if (progressDrawable != null) {
            C2095j progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.f8339h == null) {
                progressDrawable2.f8339h = new ArrayList();
            }
            if (!progressDrawable2.f8339h.contains(c2088c)) {
                progressDrawable2.f8339h.add(c2088c);
            }
        }
        if (getIndeterminateDrawable() != null) {
            C2100o indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.f8339h == null) {
                indeterminateDrawable.f8339h = new ArrayList();
            }
            if (!indeterminateDrawable.f8339h.contains(c2088c)) {
                indeterminateDrawable.f8339h.add(c2088c);
            }
        }
        if (m1997b()) {
            if (this.f3677g > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f3682l);
        removeCallbacks(this.f3681k);
        ((AbstractC2097l) getCurrentDrawable()).m4660e(false, false, false);
        C2100o indeterminateDrawable = getIndeterminateDrawable();
        C2088c c2088c = this.f3684n;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().m4661g(c2088c);
            getIndeterminateDrawable().f8350o.mo4654f();
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().m4661g(c2088c);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i7, int i8) {
        try {
            AbstractC2098m currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(currentDrawingDelegate.mo4646e() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i7) : currentDrawingDelegate.mo4646e() + getPaddingLeft() + getPaddingRight(), currentDrawingDelegate.mo4645d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i8) : currentDrawingDelegate.mo4645d() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        boolean z6 = i7 == 0;
        if (this.f3676f) {
            ((AbstractC2097l) getCurrentDrawable()).m4660e(m1997b(), false, z6);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        if (this.f3676f) {
            ((AbstractC2097l) getCurrentDrawable()).m4660e(m1997b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(C2086a c2086a) {
        this.f3678h = c2086a;
        if (getProgressDrawable() != null) {
            getProgressDrawable().f8336e = c2086a;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().f8336e = c2086a;
        }
    }

    public void setHideAnimationBehavior(int i7) {
        this.f3673c.f8302f = i7;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z6) {
        try {
            if (z6 == isIndeterminate()) {
                return;
            }
            AbstractC2097l abstractC2097l = (AbstractC2097l) getCurrentDrawable();
            if (abstractC2097l != null) {
                abstractC2097l.m4660e(false, false, false);
            }
            super.setIndeterminate(z6);
            AbstractC2097l abstractC2097l2 = (AbstractC2097l) getCurrentDrawable();
            if (abstractC2097l2 != null) {
                abstractC2097l2.m4660e(m1997b(), false, false);
            }
            if ((abstractC2097l2 instanceof C2100o) && m1997b()) {
                ((C2100o) abstractC2097l2).f8350o.mo4653e();
            }
            this.f3679i = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof C2100o)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((AbstractC2097l) drawable).m4660e(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{AbstractC0836a.m2461F(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.f3673c.f8299c = iArr;
        getIndeterminateDrawable().f8350o.mo4650b();
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i7) {
        if (isIndeterminate()) {
            return;
        }
        setProgressCompat(i7, false);
    }

    public void setProgressCompat(int i7, boolean z6) {
        if (!isIndeterminate()) {
            super.setProgress(i7);
            if (getProgressDrawable() == null || z6) {
                return;
            }
            getProgressDrawable().jumpToCurrentState();
            return;
        }
        if (getProgressDrawable() != null) {
            this.f3674d = i7;
            this.f3675e = z6;
            this.f3679i = true;
            if (getIndeterminateDrawable().isVisible()) {
                C2086a c2086a = this.f3678h;
                ContentResolver contentResolver = getContext().getContentResolver();
                c2086a.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    getIndeterminateDrawable().f8350o.mo4652d();
                    return;
                }
            }
            this.f3683m.m4638a(getIndeterminateDrawable());
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof C2095j)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            C2095j c2095j = (C2095j) drawable;
            c2095j.m4660e(false, false, false);
            super.setProgressDrawable(c2095j);
            c2095j.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i7) {
        this.f3673c.f8301e = i7;
        invalidate();
    }

    public void setTrackColor(int i7) {
        AbstractC2089d abstractC2089d = this.f3673c;
        if (abstractC2089d.f8300d != i7) {
            abstractC2089d.f8300d = i7;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i7) {
        AbstractC2089d abstractC2089d = this.f3673c;
        if (abstractC2089d.f8298b != i7) {
            abstractC2089d.f8298b = Math.min(i7, abstractC2089d.f8297a / 2);
        }
    }

    public void setTrackThickness(int i7) {
        AbstractC2089d abstractC2089d = this.f3673c;
        if (abstractC2089d.f8297a != i7) {
            abstractC2089d.f8297a = i7;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i7) {
        if (i7 != 0 && i7 != 4 && i7 != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.f3680j = i7;
    }

    @Override // android.widget.ProgressBar
    public C2100o getIndeterminateDrawable() {
        return (C2100o) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public C2095j getProgressDrawable() {
        return (C2095j) super.getProgressDrawable();
    }
}

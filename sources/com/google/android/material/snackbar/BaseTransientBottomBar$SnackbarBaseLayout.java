package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p012b2.ViewOnTouchListenerC0472b0;
import p015b5.C0529j;
import p015b5.C0535p;
import p038e5.AbstractC0753b;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class BaseTransientBottomBar$SnackbarBaseLayout extends FrameLayout {

    /* renamed from: k */
    public static final ViewOnTouchListenerC0472b0 f3761k = new ViewOnTouchListenerC0472b0(1);

    /* renamed from: c */
    public final C0535p f3762c;

    /* renamed from: d */
    public int f3763d;

    /* renamed from: e */
    public final float f3764e;

    /* renamed from: f */
    public final float f3765f;

    /* renamed from: g */
    public final int f3766g;

    /* renamed from: h */
    public final int f3767h;

    /* renamed from: i */
    public ColorStateList f3768i;

    /* renamed from: j */
    public PorterDuff.Mode f3769j;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseTransientBottomBar$SnackbarBaseLayout(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        GradientDrawable gradientDrawable;
        super(AbstractC1018a.m2840a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC2085a.f8258a0);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            float dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1909n0.m4356s(this, dimensionPixelSize);
        }
        this.f3763d = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f3762c = C0535p.m1773d(context2, attributeSet, 0, 0).m1768a();
        }
        this.f3764e = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(AbstractC1593j.m3792v(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(AbstractC1769e0.m4094o(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f3765f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f3766g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f3767h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f3761k);
        setFocusable(true);
        if (getBackground() == null) {
            int iM2470Q = AbstractC0836a.m2470Q(AbstractC0836a.m2460E(R.attr.colorSurface, this), getBackgroundOverlayColorAlpha(), AbstractC0836a.m2460E(R.attr.colorOnSurface, this));
            C0535p c0535p = this.f3762c;
            if (c0535p != null) {
                int i7 = AbstractC0753b.f4815a;
                C0529j c0529j = new C0529j(c0535p);
                c0529j.m1758m(ColorStateList.valueOf(iM2470Q));
                gradientDrawable = c0529j;
            } else {
                Resources resources = getResources();
                int i8 = AbstractC0753b.f4815a;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(dimension);
                gradientDrawable2.setColor(iM2470Q);
                gradientDrawable = gradientDrawable2;
            }
            ColorStateList colorStateList = this.f3768i;
            if (colorStateList != null) {
                AbstractC1428b.m3424h(gradientDrawable, colorStateList);
            }
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(this, gradientDrawable);
        }
    }

    public float getActionTextColorAlpha() {
        return this.f3765f;
    }

    public int getAnimationMode() {
        return this.f3763d;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f3764e;
    }

    public int getMaxInlineActionWidth() {
        return this.f3767h;
    }

    public int getMaxWidth() {
        return this.f3766g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1903l0.m4323c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        int i9 = this.f3766g;
        if (i9 <= 0 || getMeasuredWidth() <= i9) {
            return;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), i8);
    }

    public void setAnimationMode(int i7) {
        this.f3763d = i7;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f3768i != null) {
            drawable = drawable.mutate();
            AbstractC1428b.m3424h(drawable, this.f3768i);
            AbstractC1428b.m3425i(drawable, this.f3769j);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f3768i = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            AbstractC1428b.m3424h(drawableMutate, colorStateList);
            AbstractC1428b.m3425i(drawableMutate, this.f3769j);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f3769j = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            AbstractC1428b.m3425i(drawableMutate, mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f3761k);
        super.setOnClickListener(onClickListener);
    }

    private void setBaseTransientBottomBar(AbstractC0753b abstractC0753b) {
    }
}

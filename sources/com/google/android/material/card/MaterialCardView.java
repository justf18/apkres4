package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import p000a.AbstractC0000a;
import p015b5.C0529j;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p045f4.C0831d;
import p045f4.InterfaceC0828a;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1121d;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC0516a0 {

    /* renamed from: n */
    public static final int[] f3283n = {R.attr.state_checkable};

    /* renamed from: o */
    public static final int[] f3284o = {R.attr.state_checked};

    /* renamed from: p */
    public static final int[] f3285p = {com.sekolah.cbt.R.attr.state_dragged};

    /* renamed from: j */
    public final C0831d f3286j;

    /* renamed from: k */
    public final boolean f3287k;

    /* renamed from: l */
    public boolean f3288l;

    /* renamed from: m */
    public boolean f3289m;

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f3286j.f5167c.getBounds());
        return rectF;
    }

    /* renamed from: b */
    public final void m1893b() {
        C0831d c0831d;
        RippleDrawable rippleDrawable;
        if (Build.VERSION.SDK_INT <= 26 || (rippleDrawable = (c0831d = this.f3286j).f5179o) == null) {
            return;
        }
        Rect bounds = rippleDrawable.getBounds();
        int i7 = bounds.bottom;
        c0831d.f5179o.setBounds(bounds.left, bounds.top, bounds.right, i7 - 1);
        c0831d.f5179o.setBounds(bounds.left, bounds.top, bounds.right, i7);
    }

    /* renamed from: g */
    public final void m1894g(int i7, int i8, int i9, int i10) {
        super.setContentPadding(i7, i8, i9, i10);
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.f3286j.f5167c.f2921c.f2904c;
    }

    public ColorStateList getCardForegroundColor() {
        return this.f3286j.f5168d.f2921c.f2904c;
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.f3286j.f5174j;
    }

    public int getCheckedIconGravity() {
        return this.f3286j.f5171g;
    }

    public int getCheckedIconMargin() {
        return this.f3286j.f5169e;
    }

    public int getCheckedIconSize() {
        return this.f3286j.f5170f;
    }

    public ColorStateList getCheckedIconTint() {
        return this.f3286j.f5176l;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f3286j.f5166b.bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f3286j.f5166b.left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f3286j.f5166b.right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f3286j.f5166b.top;
    }

    public float getProgress() {
        return this.f3286j.f5167c.f2921c.f2910i;
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f3286j.f5167c.m1754i();
    }

    public ColorStateList getRippleColor() {
        return this.f3286j.f5175k;
    }

    public C0535p getShapeAppearanceModel() {
        return this.f3286j.f5177m;
    }

    @Deprecated
    public int getStrokeColor() {
        ColorStateList colorStateList = this.f3286j.f5178n;
        if (colorStateList == null) {
            return -1;
        }
        return colorStateList.getDefaultColor();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.f3286j.f5178n;
    }

    public int getStrokeWidth() {
        return this.f3286j.f5172h;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f3288l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0831d c0831d = this.f3286j;
        c0831d.m2454k();
        AbstractC0000a.m30p0(this, c0831d.f5167c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 3);
        C0831d c0831d = this.f3286j;
        if (c0831d != null && c0831d.f5183s) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3283n);
        }
        if (this.f3288l) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3284o);
        }
        if (this.f3289m) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3285p);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(this.f3288l);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        C0831d c0831d = this.f3286j;
        accessibilityNodeInfo.setCheckable(c0831d != null && c0831d.f5183s);
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(this.f3288l);
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        this.f3286j.m2448e(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f3287k) {
            C0831d c0831d = this.f3286j;
            if (!c0831d.f5182r) {
                c0831d.f5182r = true;
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i7) {
        this.f3286j.f5167c.m1758m(ColorStateList.valueOf(i7));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f7) {
        super.setCardElevation(f7);
        C0831d c0831d = this.f3286j;
        c0831d.f5167c.m1757l(c0831d.f5165a.getCardElevation());
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        C0529j c0529j = this.f3286j.f5168d;
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        c0529j.m1758m(colorStateList);
    }

    public void setCheckable(boolean z6) {
        this.f3286j.f5183s = z6;
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z6) {
        if (this.f3288l != z6) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.f3286j.m2450g(drawable);
    }

    public void setCheckedIconGravity(int i7) {
        C0831d c0831d = this.f3286j;
        if (c0831d.f5171g != i7) {
            c0831d.f5171g = i7;
            MaterialCardView materialCardView = c0831d.f5165a;
            c0831d.m2448e(materialCardView.getMeasuredWidth(), materialCardView.getMeasuredHeight());
        }
    }

    public void setCheckedIconMargin(int i7) {
        this.f3286j.f5169e = i7;
    }

    public void setCheckedIconMarginResource(int i7) {
        if (i7 != -1) {
            this.f3286j.f5169e = getResources().getDimensionPixelSize(i7);
        }
    }

    public void setCheckedIconResource(int i7) {
        this.f3286j.m2450g(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setCheckedIconSize(int i7) {
        this.f3286j.f5170f = i7;
    }

    public void setCheckedIconSizeResource(int i7) {
        if (i7 != 0) {
            this.f3286j.f5170f = getResources().getDimensionPixelSize(i7);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        C0831d c0831d = this.f3286j;
        c0831d.f5176l = colorStateList;
        Drawable drawable = c0831d.f5174j;
        if (drawable != null) {
            AbstractC1428b.m3424h(drawable, colorStateList);
        }
    }

    @Override // android.view.View
    public void setClickable(boolean z6) {
        super.setClickable(z6);
        C0831d c0831d = this.f3286j;
        if (c0831d != null) {
            c0831d.m2454k();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i7, int i8, int i9, int i10) {
        C0831d c0831d = this.f3286j;
        c0831d.f5166b.set(i7, i8, i9, i10);
        c0831d.m2455l();
    }

    public void setDragged(boolean z6) {
        if (this.f3289m != z6) {
            this.f3289m = z6;
            refreshDrawableState();
            m1893b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f7) {
        super.setMaxCardElevation(f7);
        this.f3286j.m2456m();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z6) {
        super.setPreventCornerOverlap(z6);
        C0831d c0831d = this.f3286j;
        c0831d.m2456m();
        c0831d.m2455l();
    }

    public void setProgress(float f7) {
        C0831d c0831d = this.f3286j;
        c0831d.f5167c.m1759n(f7);
        C0529j c0529j = c0831d.f5168d;
        if (c0529j != null) {
            c0529j.m1759n(f7);
        }
        C0529j c0529j2 = c0831d.f5181q;
        if (c0529j2 != null) {
            c0529j2.m1759n(f7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    @Override // androidx.cardview.widget.CardView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setRadius(float r3) {
        /*
            r2 = this;
            super.setRadius(r3)
            f4.d r0 = r2.f3286j
            b5.p r1 = r0.f5177m
            b5.n r1 = r1.m1776g()
            r1.m1769b(r3)
            b5.p r3 = r1.m1768a()
            r0.m2451h(r3)
            android.graphics.drawable.Drawable r3 = r0.f5173i
            r3.invalidateSelf()
            boolean r3 = r0.m2452i()
            if (r3 != 0) goto L38
            com.google.android.material.card.MaterialCardView r3 = r0.f5165a
            boolean r3 = r3.getPreventCornerOverlap()
            if (r3 == 0) goto L3b
            b5.j r3 = r0.f5167c
            b5.i r1 = r3.f2921c
            b5.p r1 = r1.f2902a
            android.graphics.RectF r3 = r3.m1752g()
            boolean r3 = r1.m1775f(r3)
            if (r3 != 0) goto L3b
        L38:
            r0.m2455l()
        L3b:
            boolean r3 = r0.m2452i()
            if (r3 == 0) goto L44
            r0.m2456m()
        L44:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.card.MaterialCardView.setRadius(float):void");
    }

    public void setRippleColor(ColorStateList colorStateList) {
        C0831d c0831d = this.f3286j;
        c0831d.f5175k = colorStateList;
        RippleDrawable rippleDrawable = c0831d.f5179o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateList);
        }
    }

    public void setRippleColorResource(int i7) {
        ColorStateList colorStateListM2981c = AbstractC1121d.m2981c(getContext(), i7);
        C0831d c0831d = this.f3286j;
        c0831d.f5175k = colorStateListM2981c;
        RippleDrawable rippleDrawable = c0831d.f5179o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(colorStateListM2981c);
        }
    }

    @Override // p015b5.InterfaceC0516a0
    public void setShapeAppearanceModel(C0535p c0535p) {
        setClipToOutline(c0535p.m1775f(getBoundsAsRectF()));
        this.f3286j.m2451h(c0535p);
    }

    public void setStrokeColor(int i7) {
        setStrokeColor(ColorStateList.valueOf(i7));
    }

    public void setStrokeWidth(int i7) {
        C0831d c0831d = this.f3286j;
        if (i7 != c0831d.f5172h) {
            c0831d.f5172h = i7;
            C0529j c0529j = c0831d.f5168d;
            ColorStateList colorStateList = c0831d.f5178n;
            c0529j.m1764s(i7);
            c0529j.m1763r(colorStateList);
        }
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z6) {
        super.setUseCompatPadding(z6);
        C0831d c0831d = this.f3286j;
        c0831d.m2456m();
        c0831d.m2455l();
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        C0831d c0831d = this.f3286j;
        if (c0831d != null && c0831d.f5183s && isEnabled()) {
            this.f3288l = !this.f3288l;
            refreshDrawableState();
            m1893b();
            c0831d.m2449f(this.f3288l, true);
        }
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.materialCardViewStyle);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        C0831d c0831d = this.f3286j;
        if (c0831d.f5178n != colorStateList) {
            c0831d.f5178n = colorStateList;
            C0529j c0529j = c0831d.f5168d;
            c0529j.m1764s(c0831d.f5172h);
            c0529j.m1763r(colorStateList);
        }
        invalidate();
    }

    public MaterialCardView(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CardView), attributeSet, i7);
        this.f3288l = false;
        this.f3289m = false;
        this.f3287k = true;
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(getContext(), attributeSet, AbstractC2085a.f8234D, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CardView, new int[0]);
        C0831d c0831d = new C0831d(this, attributeSet, i7);
        this.f3286j = c0831d;
        ColorStateList cardBackgroundColor = super.getCardBackgroundColor();
        C0529j c0529j = c0831d.f5167c;
        c0529j.m1758m(cardBackgroundColor);
        c0831d.f5166b.set(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c0831d.m2455l();
        MaterialCardView materialCardView = c0831d.f5165a;
        ColorStateList colorStateListM3792v = AbstractC1593j.m3792v(materialCardView.getContext(), typedArrayM4092m, 11);
        c0831d.f5178n = colorStateListM3792v;
        if (colorStateListM3792v == null) {
            c0831d.f5178n = ColorStateList.valueOf(-1);
        }
        c0831d.f5172h = typedArrayM4092m.getDimensionPixelSize(12, 0);
        boolean z6 = typedArrayM4092m.getBoolean(0, false);
        c0831d.f5183s = z6;
        materialCardView.setLongClickable(z6);
        c0831d.f5176l = AbstractC1593j.m3792v(materialCardView.getContext(), typedArrayM4092m, 6);
        c0831d.m2450g(AbstractC1593j.m3796z(materialCardView.getContext(), typedArrayM4092m, 2));
        c0831d.f5170f = typedArrayM4092m.getDimensionPixelSize(5, 0);
        c0831d.f5169e = typedArrayM4092m.getDimensionPixelSize(4, 0);
        c0831d.f5171g = typedArrayM4092m.getInteger(3, 8388661);
        ColorStateList colorStateListM3792v2 = AbstractC1593j.m3792v(materialCardView.getContext(), typedArrayM4092m, 7);
        c0831d.f5175k = colorStateListM3792v2;
        if (colorStateListM3792v2 == null) {
            c0831d.f5175k = ColorStateList.valueOf(AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorControlHighlight, materialCardView));
        }
        ColorStateList colorStateListM3792v3 = AbstractC1593j.m3792v(materialCardView.getContext(), typedArrayM4092m, 1);
        colorStateListM3792v3 = colorStateListM3792v3 == null ? ColorStateList.valueOf(0) : colorStateListM3792v3;
        C0529j c0529j2 = c0831d.f5168d;
        c0529j2.m1758m(colorStateListM3792v3);
        RippleDrawable rippleDrawable = c0831d.f5179o;
        if (rippleDrawable != null) {
            rippleDrawable.setColor(c0831d.f5175k);
        }
        c0529j.m1757l(materialCardView.getCardElevation());
        float f7 = c0831d.f5172h;
        ColorStateList colorStateList = c0831d.f5178n;
        c0529j2.m1764s(f7);
        c0529j2.m1763r(colorStateList);
        materialCardView.setBackgroundInternal(c0831d.m2447d(c0529j));
        Drawable drawableM2446c = c0831d.m2453j() ? c0831d.m2446c() : c0529j2;
        c0831d.f5173i = drawableM2446c;
        materialCardView.setForeground(c0831d.m2447d(drawableM2446c));
        typedArrayM4092m.recycle();
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.f3286j.f5167c.m1758m(colorStateList);
    }

    public void setOnCheckedChangeListener(InterfaceC0828a interfaceC0828a) {
    }
}

package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.activity.AbstractC0068h;
import androidx.appcompat.widget.AppCompatButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p001a0.C0001a;
import p015b5.C0533n;
import p015b5.C0535p;
import p015b5.InterfaceC0516a0;
import p037e4.C0748b;
import p037e4.C0749c;
import p037e4.InterfaceC0747a;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1121d;
import p098m2.AbstractC1428b;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p177x2.AbstractC2149p;
import p185y4.AbstractC2207a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, InterfaceC0516a0 {

    /* renamed from: t */
    public static final int[] f3256t = {R.attr.state_checkable};

    /* renamed from: u */
    public static final int[] f3257u = {R.attr.state_checked};

    /* renamed from: f */
    public final C0749c f3258f;

    /* renamed from: g */
    public final LinkedHashSet f3259g;

    /* renamed from: h */
    public InterfaceC0747a f3260h;

    /* renamed from: i */
    public PorterDuff.Mode f3261i;

    /* renamed from: j */
    public ColorStateList f3262j;

    /* renamed from: k */
    public Drawable f3263k;

    /* renamed from: l */
    public String f3264l;

    /* renamed from: m */
    public int f3265m;

    /* renamed from: n */
    public int f3266n;

    /* renamed from: o */
    public int f3267o;

    /* renamed from: p */
    public int f3268p;

    /* renamed from: q */
    public boolean f3269q;

    /* renamed from: r */
    public boolean f3270r;

    /* renamed from: s */
    public int f3271s;

    public MaterialButton(Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i7 = 0; i7 < lineCount; i7++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i7));
        }
        return (int) Math.ceil(fMax);
    }

    /* renamed from: a */
    public final boolean m1884a() {
        C0749c c0749c = this.f3258f;
        return (c0749c == null || c0749c.f4803o) ? false : true;
    }

    /* renamed from: b */
    public final void m1885b() {
        int i7 = this.f3271s;
        if (i7 == 1 || i7 == 2) {
            AbstractC2149p.m4785e(this, this.f3263k, null, null, null);
            return;
        }
        if (i7 == 3 || i7 == 4) {
            AbstractC2149p.m4785e(this, null, null, this.f3263k, null);
        } else if (i7 == 16 || i7 == 32) {
            AbstractC2149p.m4785e(this, null, this.f3263k, null, null);
        }
    }

    /* renamed from: c */
    public final void m1886c(boolean z6) {
        Drawable drawable = this.f3263k;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.f3263k = drawableMutate;
            AbstractC1428b.m3424h(drawableMutate, this.f3262j);
            PorterDuff.Mode mode = this.f3261i;
            if (mode != null) {
                AbstractC1428b.m3425i(this.f3263k, mode);
            }
            int intrinsicWidth = this.f3265m;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f3263k.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f3265m;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f3263k.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f3263k;
            int i7 = this.f3266n;
            int i8 = this.f3267o;
            drawable2.setBounds(i7, i8, intrinsicWidth + i7, intrinsicHeight + i8);
            this.f3263k.setVisible(true, z6);
        }
        if (z6) {
            m1885b();
            return;
        }
        Drawable[] drawableArrM4781a = AbstractC2149p.m4781a(this);
        Drawable drawable3 = drawableArrM4781a[0];
        Drawable drawable4 = drawableArrM4781a[1];
        Drawable drawable5 = drawableArrM4781a[2];
        int i9 = this.f3271s;
        if (((i9 == 1 || i9 == 2) && drawable3 != this.f3263k) || (((i9 == 3 || i9 == 4) && drawable5 != this.f3263k) || ((i9 == 16 || i9 == 32) && drawable4 != this.f3263k))) {
            m1885b();
        }
    }

    /* renamed from: d */
    public final void m1887d(int i7, int i8) {
        if (this.f3263k == null || getLayout() == null) {
            return;
        }
        int i9 = this.f3271s;
        if (i9 != 1 && i9 != 2 && i9 != 3 && i9 != 4) {
            if (i9 == 16 || i9 == 32) {
                this.f3266n = 0;
                if (i9 == 16) {
                    this.f3267o = 0;
                    m1886c(false);
                    return;
                }
                int intrinsicHeight = this.f3265m;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f3263k.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i8 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f3268p) - getPaddingBottom()) / 2);
                if (this.f3267o != iMax) {
                    this.f3267o = iMax;
                    m1886c(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f3267o = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i10 = this.f3271s;
        if (i10 == 1 || i10 == 3 || ((i10 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i10 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f3266n = 0;
            m1886c(false);
            return;
        }
        int intrinsicWidth = this.f3265m;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f3263k.getIntrinsicWidth();
        }
        int textLayoutWidth = i7 - getTextLayoutWidth();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4299e = (((textLayoutWidth - AbstractC1893i0.m4299e(this)) - intrinsicWidth) - this.f3268p) - AbstractC1893i0.m4300f(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            iM4299e /= 2;
        }
        if ((AbstractC1893i0.m4298d(this) == 1) != (this.f3271s == 4)) {
            iM4299e = -iM4299e;
        }
        if (this.f3266n != iM4299e) {
            this.f3266n = iM4299e;
            m1886c(false);
        }
    }

    public String getA11yClassName() {
        if (!TextUtils.isEmpty(this.f3264l)) {
            return this.f3264l;
        }
        C0749c c0749c = this.f3258f;
        return ((c0749c == null || !c0749c.f4805q) ? Button.class : CompoundButton.class).getName();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (m1884a()) {
            return this.f3258f.f4795g;
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f3263k;
    }

    public int getIconGravity() {
        return this.f3271s;
    }

    public int getIconPadding() {
        return this.f3268p;
    }

    public int getIconSize() {
        return this.f3265m;
    }

    public ColorStateList getIconTint() {
        return this.f3262j;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f3261i;
    }

    public int getInsetBottom() {
        return this.f3258f.f4794f;
    }

    public int getInsetTop() {
        return this.f3258f.f4793e;
    }

    public ColorStateList getRippleColor() {
        if (m1884a()) {
            return this.f3258f.f4800l;
        }
        return null;
    }

    public C0535p getShapeAppearanceModel() {
        if (m1884a()) {
            return this.f3258f.f4790b;
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m1884a()) {
            return this.f3258f.f4799k;
        }
        return null;
    }

    public int getStrokeWidth() {
        if (m1884a()) {
            return this.f3258f.f4796h;
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return m1884a() ? this.f3258f.f4798j : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m1884a() ? this.f3258f.f4797i : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f3269q;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m1884a()) {
            AbstractC0000a.m30p0(this, this.f3258f.m2317b(false));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 2);
        C0749c c0749c = this.f3258f;
        if (c0749c != null && c0749c.f4805q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3256t);
        }
        if (this.f3269q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3257u);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(this.f3269q);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        C0749c c0749c = this.f3258f;
        accessibilityNodeInfo.setCheckable(c0749c != null && c0749c.f4805q);
        accessibilityNodeInfo.setChecked(this.f3269q);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        super.onLayout(z6, i7, i8, i9, i10);
        m1887d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C0748b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0748b c0748b = (C0748b) parcelable;
        super.onRestoreInstanceState(c0748b.f90c);
        setChecked(c0748b.f4788e);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0748b c0748b = new C0748b(super.onSaveInstanceState());
        c0748b.f4788e = this.f3269q;
        return c0748b;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
        super.onTextChanged(charSequence, i7, i8, i9);
        m1887d(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (this.f3258f.f4806r) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f3263k != null) {
            if (this.f3263k.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(String str) {
        this.f3264l = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i7) {
        if (!m1884a()) {
            super.setBackgroundColor(i7);
            return;
        }
        C0749c c0749c = this.f3258f;
        if (c0749c.m2317b(false) != null) {
            c0749c.m2317b(false).setTint(i7);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!m1884a()) {
            super.setBackgroundDrawable(drawable);
            return;
        }
        if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
            return;
        }
        C0749c c0749c = this.f3258f;
        c0749c.f4803o = true;
        MaterialButton materialButton = c0749c.f4789a;
        materialButton.setSupportBackgroundTintList(c0749c.f4798j);
        materialButton.setSupportBackgroundTintMode(c0749c.f4797i);
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i7) {
        setBackgroundDrawable(i7 != 0 ? AbstractC0836a.m2463H(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z6) {
        if (m1884a()) {
            this.f3258f.f4805q = z6;
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z6) {
        C0749c c0749c = this.f3258f;
        if (c0749c == null || !c0749c.f4805q || !isEnabled() || this.f3269q == z6) {
            return;
        }
        this.f3269q = z6;
        refreshDrawableState();
        if (getParent() instanceof MaterialButtonToggleGroup) {
            MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) getParent();
            boolean z7 = this.f3269q;
            if (!materialButtonToggleGroup.f3278h) {
                materialButtonToggleGroup.m1889b(getId(), z7);
            }
        }
        if (this.f3270r) {
            return;
        }
        this.f3270r = true;
        Iterator it = this.f3259g.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        this.f3270r = false;
    }

    public void setCornerRadius(int i7) {
        if (m1884a()) {
            C0749c c0749c = this.f3258f;
            if (c0749c.f4804p && c0749c.f4795g == i7) {
                return;
            }
            c0749c.f4795g = i7;
            c0749c.f4804p = true;
            C0533n c0533nM1776g = c0749c.f4790b.m1776g();
            c0533nM1776g.m1769b(i7);
            c0749c.m2318c(c0533nM1776g.m1768a());
        }
    }

    public void setCornerRadiusResource(int i7) {
        if (m1884a()) {
            setCornerRadius(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // android.view.View
    public void setElevation(float f7) {
        super.setElevation(f7);
        if (m1884a()) {
            this.f3258f.m2317b(false).m1757l(f7);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f3263k != drawable) {
            this.f3263k = drawable;
            m1886c(true);
            m1887d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i7) {
        if (this.f3271s != i7) {
            this.f3271s = i7;
            m1887d(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i7) {
        if (this.f3268p != i7) {
            this.f3268p = i7;
            setCompoundDrawablePadding(i7);
        }
    }

    public void setIconResource(int i7) {
        setIcon(i7 != 0 ? AbstractC0836a.m2463H(getContext(), i7) : null);
    }

    public void setIconSize(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f3265m != i7) {
            this.f3265m = i7;
            m1886c(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f3262j != colorStateList) {
            this.f3262j = colorStateList;
            m1886c(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f3261i != mode) {
            this.f3261i = mode;
            m1886c(false);
        }
    }

    public void setIconTintResource(int i7) {
        setIconTint(AbstractC1121d.m2981c(getContext(), i7));
    }

    public void setInsetBottom(int i7) {
        C0749c c0749c = this.f3258f;
        c0749c.m2319d(c0749c.f4793e, i7);
    }

    public void setInsetTop(int i7) {
        C0749c c0749c = this.f3258f;
        c0749c.m2319d(i7, c0749c.f4794f);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(InterfaceC0747a interfaceC0747a) {
        this.f3260h = interfaceC0747a;
    }

    @Override // android.view.View
    public void setPressed(boolean z6) {
        InterfaceC0747a interfaceC0747a = this.f3260h;
        if (interfaceC0747a != null) {
            ((MaterialButtonToggleGroup) ((C0001a) interfaceC0747a).f9d).invalidate();
        }
        super.setPressed(z6);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (m1884a()) {
            C0749c c0749c = this.f3258f;
            MaterialButton materialButton = c0749c.f4789a;
            if (c0749c.f4800l != colorStateList) {
                c0749c.f4800l = colorStateList;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(AbstractC2207a.m4884c(colorStateList));
                }
            }
        }
    }

    public void setRippleColorResource(int i7) {
        if (m1884a()) {
            setRippleColor(AbstractC1121d.m2981c(getContext(), i7));
        }
    }

    @Override // p015b5.InterfaceC0516a0
    public void setShapeAppearanceModel(C0535p c0535p) {
        if (!m1884a()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f3258f.m2318c(c0535p);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z6) {
        if (m1884a()) {
            C0749c c0749c = this.f3258f;
            c0749c.f4802n = z6;
            c0749c.m2321f();
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (m1884a()) {
            C0749c c0749c = this.f3258f;
            if (c0749c.f4799k != colorStateList) {
                c0749c.f4799k = colorStateList;
                c0749c.m2321f();
            }
        }
    }

    public void setStrokeColorResource(int i7) {
        if (m1884a()) {
            setStrokeColor(AbstractC1121d.m2981c(getContext(), i7));
        }
    }

    public void setStrokeWidth(int i7) {
        if (m1884a()) {
            C0749c c0749c = this.f3258f;
            if (c0749c.f4796h != i7) {
                c0749c.f4796h = i7;
                c0749c.m2321f();
            }
        }
    }

    public void setStrokeWidthResource(int i7) {
        if (m1884a()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i7));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (!m1884a()) {
            super.setSupportBackgroundTintList(colorStateList);
            return;
        }
        C0749c c0749c = this.f3258f;
        if (c0749c.f4798j != colorStateList) {
            c0749c.f4798j = colorStateList;
            if (c0749c.m2317b(false) != null) {
                AbstractC1428b.m3424h(c0749c.m2317b(false), c0749c.f4798j);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (!m1884a()) {
            super.setSupportBackgroundTintMode(mode);
            return;
        }
        C0749c c0749c = this.f3258f;
        if (c0749c.f4797i != mode) {
            c0749c.f4797i = mode;
            if (c0749c.m2317b(false) == null || c0749c.f4797i == null) {
                return;
            }
            AbstractC1428b.m3425i(c0749c.m2317b(false), c0749c.f4797i);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i7) {
        super.setTextAlignment(i7);
        m1887d(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z6) {
        this.f3258f.f4806r = z6;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f3269q);
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.materialButtonStyle);
    }

    public MaterialButton(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Button), attributeSet, i7);
        this.f3259g = new LinkedHashSet();
        this.f3269q = false;
        this.f3270r = false;
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8291z, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.f3268p = typedArrayM4092m.getDimensionPixelSize(12, 0);
        int i8 = typedArrayM4092m.getInt(15, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f3261i = AbstractC1769e0.m4094o(i8, mode);
        this.f3262j = AbstractC1593j.m3792v(getContext(), typedArrayM4092m, 14);
        this.f3263k = AbstractC1593j.m3796z(getContext(), typedArrayM4092m, 10);
        this.f3271s = typedArrayM4092m.getInteger(11, 1);
        this.f3265m = typedArrayM4092m.getDimensionPixelSize(13, 0);
        C0749c c0749c = new C0749c(this, C0535p.m1773d(context2, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_Button).m1768a());
        this.f3258f = c0749c;
        c0749c.f4791c = typedArrayM4092m.getDimensionPixelOffset(1, 0);
        c0749c.f4792d = typedArrayM4092m.getDimensionPixelOffset(2, 0);
        c0749c.f4793e = typedArrayM4092m.getDimensionPixelOffset(3, 0);
        c0749c.f4794f = typedArrayM4092m.getDimensionPixelOffset(4, 0);
        if (typedArrayM4092m.hasValue(8)) {
            int dimensionPixelSize = typedArrayM4092m.getDimensionPixelSize(8, -1);
            c0749c.f4795g = dimensionPixelSize;
            C0533n c0533nM1776g = c0749c.f4790b.m1776g();
            c0533nM1776g.m1769b(dimensionPixelSize);
            c0749c.m2318c(c0533nM1776g.m1768a());
            c0749c.f4804p = true;
        }
        c0749c.f4796h = typedArrayM4092m.getDimensionPixelSize(20, 0);
        c0749c.f4797i = AbstractC1769e0.m4094o(typedArrayM4092m.getInt(7, -1), mode);
        c0749c.f4798j = AbstractC1593j.m3792v(getContext(), typedArrayM4092m, 6);
        c0749c.f4799k = AbstractC1593j.m3792v(getContext(), typedArrayM4092m, 19);
        c0749c.f4800l = AbstractC1593j.m3792v(getContext(), typedArrayM4092m, 16);
        c0749c.f4805q = typedArrayM4092m.getBoolean(5, false);
        c0749c.f4808t = typedArrayM4092m.getDimensionPixelSize(9, 0);
        c0749c.f4806r = typedArrayM4092m.getBoolean(21, true);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4300f = AbstractC1893i0.m4300f(this);
        int paddingTop = getPaddingTop();
        int iM4299e = AbstractC1893i0.m4299e(this);
        int paddingBottom = getPaddingBottom();
        if (typedArrayM4092m.hasValue(0)) {
            c0749c.f4803o = true;
            setSupportBackgroundTintList(c0749c.f4798j);
            setSupportBackgroundTintMode(c0749c.f4797i);
        } else {
            c0749c.m2320e();
        }
        AbstractC1893i0.m4305k(this, iM4300f + c0749c.f4791c, paddingTop + c0749c.f4793e, iM4299e + c0749c.f4792d, paddingBottom + c0749c.f4794f);
        typedArrayM4092m.recycle();
        setCompoundDrawablePadding(this.f3268p);
        m1886c(this.f3263k != null);
    }
}

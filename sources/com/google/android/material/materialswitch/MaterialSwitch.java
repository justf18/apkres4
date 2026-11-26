package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p090l2.AbstractC1351a;
import p098m2.AbstractC1428b;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialSwitch extends SwitchCompat {

    /* renamed from: l0 */
    public static final int[] f3563l0 = {R.attr.state_with_icon};

    /* renamed from: V */
    public Drawable f3564V;

    /* renamed from: W */
    public Drawable f3565W;

    /* renamed from: a0 */
    public int f3566a0;

    /* renamed from: b0 */
    public Drawable f3567b0;

    /* renamed from: c0 */
    public Drawable f3568c0;

    /* renamed from: d0 */
    public ColorStateList f3569d0;

    /* renamed from: e0 */
    public ColorStateList f3570e0;

    /* renamed from: f0 */
    public PorterDuff.Mode f3571f0;

    /* renamed from: g0 */
    public ColorStateList f3572g0;

    /* renamed from: h0 */
    public ColorStateList f3573h0;

    /* renamed from: i0 */
    public PorterDuff.Mode f3574i0;

    /* renamed from: j0 */
    public int[] f3575j0;

    /* renamed from: k0 */
    public int[] f3576k0;

    public MaterialSwitch(Context context) {
        this(context, null);
    }

    /* renamed from: g */
    public static void m1975g(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f7) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        AbstractC1428b.m3423g(drawable, AbstractC1351a.m3326b(colorStateList.getColorForState(iArr, 0), f7, colorStateList.getColorForState(iArr2, 0)));
    }

    /* renamed from: e */
    public final void m1976e() {
        this.f3564V = AbstractC0836a.m2508z(this.f3564V, this.f3569d0, getThumbTintMode());
        this.f3565W = AbstractC0836a.m2508z(this.f3565W, this.f3570e0, this.f3571f0);
        m1978h();
        Drawable drawable = this.f3564V;
        Drawable drawable2 = this.f3565W;
        int i7 = this.f3566a0;
        super.setThumbDrawable(AbstractC0836a.m2500n(drawable, drawable2, i7, i7));
        refreshDrawableState();
    }

    /* renamed from: f */
    public final void m1977f() {
        this.f3567b0 = AbstractC0836a.m2508z(this.f3567b0, this.f3572g0, getTrackTintMode());
        this.f3568c0 = AbstractC0836a.m2508z(this.f3568c0, this.f3573h0, this.f3574i0);
        m1978h();
        Drawable layerDrawable = this.f3567b0;
        if (layerDrawable != null && this.f3568c0 != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.f3567b0, this.f3568c0});
        } else if (layerDrawable == null) {
            layerDrawable = this.f3568c0;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.f3564V;
    }

    public Drawable getThumbIconDrawable() {
        return this.f3565W;
    }

    public int getThumbIconSize() {
        return this.f3566a0;
    }

    public ColorStateList getThumbIconTintList() {
        return this.f3570e0;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.f3571f0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.f3569d0;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.f3568c0;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.f3573h0;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.f3574i0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.f3567b0;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.f3572g0;
    }

    /* renamed from: h */
    public final void m1978h() {
        if (this.f3569d0 == null && this.f3570e0 == null && this.f3572g0 == null && this.f3573h0 == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.f3569d0;
        if (colorStateList != null) {
            m1975g(this.f3564V, colorStateList, this.f3575j0, this.f3576k0, thumbPosition);
        }
        ColorStateList colorStateList2 = this.f3570e0;
        if (colorStateList2 != null) {
            m1975g(this.f3565W, colorStateList2, this.f3575j0, this.f3576k0, thumbPosition);
        }
        ColorStateList colorStateList3 = this.f3572g0;
        if (colorStateList3 != null) {
            m1975g(this.f3567b0, colorStateList3, this.f3575j0, this.f3576k0, thumbPosition);
        }
        ColorStateList colorStateList4 = this.f3573h0;
        if (colorStateList4 != null) {
            m1975g(this.f3568c0, colorStateList4, this.f3575j0, this.f3576k0, thumbPosition);
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        m1978h();
        super.invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i7) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + 1);
        if (this.f3565W != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f3563l0);
        }
        int[] iArr = new int[iArrOnCreateDrawableState.length];
        int i8 = 0;
        for (int i9 : iArrOnCreateDrawableState) {
            if (i9 != 16842912) {
                iArr[i8] = i9;
                i8++;
            }
        }
        this.f3575j0 = iArr;
        this.f3576k0 = AbstractC0836a.m2459D(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.f3564V = drawable;
        m1976e();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.f3565W = drawable;
        m1976e();
    }

    public void setThumbIconResource(int i7) {
        setThumbIconDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setThumbIconSize(int i7) {
        if (this.f3566a0 != i7) {
            this.f3566a0 = i7;
            m1976e();
        }
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.f3570e0 = colorStateList;
        m1976e();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.f3571f0 = mode;
        m1976e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.f3569d0 = colorStateList;
        m1976e();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        m1976e();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.f3568c0 = drawable;
        m1977f();
    }

    public void setTrackDecorationResource(int i7) {
        setTrackDecorationDrawable(AbstractC0836a.m2463H(getContext(), i7));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.f3573h0 = colorStateList;
        m1977f();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.f3574i0 = mode;
        m1977f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.f3567b0 = drawable;
        m1977f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.f3572g0 = colorStateList;
        m1977f();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        m1977f();
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSwitchStyle);
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_Material3_CompoundButton_MaterialSwitch), attributeSet, i7);
        this.f3566a0 = -1;
        Context context2 = getContext();
        this.f3564V = super.getThumbDrawable();
        this.f3569d0 = super.getThumbTintList();
        super.setThumbTintList(null);
        this.f3567b0 = super.getTrackDrawable();
        this.f3572g0 = super.getTrackTintList();
        super.setTrackTintList(null);
        C0241u c0241uM4093n = AbstractC1769e0.m4093n(context2, attributeSet, AbstractC2085a.f8239I, i7, R.style.Widget_Material3_CompoundButton_MaterialSwitch, new int[0]);
        this.f3565W = c0241uM4093n.m847A(0);
        TypedArray typedArray = (TypedArray) c0241uM4093n.f1450e;
        this.f3566a0 = typedArray.getDimensionPixelSize(1, -1);
        this.f3570e0 = c0241uM4093n.m888z(2);
        int i8 = typedArray.getInt(3, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.f3571f0 = AbstractC1769e0.m4094o(i8, mode);
        this.f3568c0 = c0241uM4093n.m847A(4);
        this.f3573h0 = c0241uM4093n.m888z(5);
        this.f3574i0 = AbstractC1769e0.m4094o(typedArray.getInt(6, -1), mode);
        c0241uM4093n.m863S();
        setEnforceSwitchWidth(false);
        m1976e();
        m1977f();
    }
}

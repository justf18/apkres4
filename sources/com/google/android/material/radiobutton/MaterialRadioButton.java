package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;
import p177x2.AbstractC2135b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialRadioButton extends AppCompatRadioButton {

    /* renamed from: i */
    public static final int[][] f3685i = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: g */
    public ColorStateList f3686g;

    /* renamed from: h */
    public boolean f3687h;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f3686g == null) {
            int iM2460E = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorControlActivated, this);
            int iM2460E2 = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorOnSurface, this);
            int iM2460E3 = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorSurface, this);
            this.f3686g = new ColorStateList(f3685i, new int[]{AbstractC0836a.m2470Q(iM2460E3, 1.0f, iM2460E), AbstractC0836a.m2470Q(iM2460E3, 0.54f, iM2460E2), AbstractC0836a.m2470Q(iM2460E3, 0.38f, iM2460E2), AbstractC0836a.m2470Q(iM2460E3, 0.38f, iM2460E2)});
        }
        return this.f3686g;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3687h && AbstractC2135b.m4752a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z6) {
        this.f3687h = z6;
        if (z6) {
            AbstractC2135b.m4754c(this, getMaterialThemeColorsTintList());
        } else {
            AbstractC2135b.m4754c(this, null);
        }
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.radioButtonStyle);
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i7);
        Context context2 = getContext();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8237G, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayM4092m.hasValue(0)) {
            AbstractC2135b.m4754c(this, AbstractC1593j.m3792v(context2, typedArrayM4092m, 0));
        }
        this.f3687h = typedArrayM4092m.getBoolean(1, false);
        typedArrayM4092m.recycle();
    }
}

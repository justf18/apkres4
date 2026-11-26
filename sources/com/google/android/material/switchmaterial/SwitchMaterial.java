package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.widget.SwitchCompat;
import java.util.WeakHashMap;
import p048g.AbstractC0836a;
import p070i5.AbstractC1018a;
import p108n4.C1505a;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class SwitchMaterial extends SwitchCompat {

    /* renamed from: c0 */
    public static final int[][] f3773c0 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* renamed from: V */
    public final C1505a f3774V;

    /* renamed from: W */
    public ColorStateList f3775W;

    /* renamed from: a0 */
    public ColorStateList f3776a0;

    /* renamed from: b0 */
    public boolean f3777b0;

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() throws Resources.NotFoundException {
        if (this.f3775W == null) {
            int iM2460E = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorSurface, this);
            int iM2460E2 = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorControlActivated, this);
            float dimension = getResources().getDimension(com.sekolah.cbt.R.dimen.mtrl_switch_thumb_elevation);
            C1505a c1505a = this.f3774V;
            if (c1505a.f6832a) {
                float fM4346i = 0.0f;
                for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
                    WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                    fM4346i += AbstractC1909n0.m4346i((View) parent);
                }
                dimension += fM4346i;
            }
            int iM3602a = c1505a.m3602a(iM2460E, dimension);
            this.f3775W = new ColorStateList(f3773c0, new int[]{AbstractC0836a.m2470Q(iM2460E, 1.0f, iM2460E2), iM3602a, AbstractC0836a.m2470Q(iM2460E, 0.38f, iM2460E2), iM3602a});
        }
        return this.f3775W;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.f3776a0 == null) {
            int iM2460E = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorSurface, this);
            int iM2460E2 = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorControlActivated, this);
            int iM2460E3 = AbstractC0836a.m2460E(com.sekolah.cbt.R.attr.colorOnSurface, this);
            this.f3776a0 = new ColorStateList(f3773c0, new int[]{AbstractC0836a.m2470Q(iM2460E, 0.54f, iM2460E2), AbstractC0836a.m2470Q(iM2460E, 0.32f, iM2460E3), AbstractC0836a.m2470Q(iM2460E, 0.12f, iM2460E2), AbstractC0836a.m2470Q(iM2460E, 0.12f, iM2460E3)});
        }
        return this.f3776a0;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f3777b0 && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.f3777b0 && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z6) {
        this.f3777b0 = z6;
        if (z6) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.switchStyle);
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CompoundButton_Switch), attributeSet, i7);
        Context context2 = getContext();
        this.f3774V = new C1505a(context2);
        AbstractC1769e0.m4082c(context2, attributeSet, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        int[] iArr = AbstractC2085a.f8260b0;
        AbstractC1769e0.m4083d(context2, attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CompoundButton_Switch, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i7, com.sekolah.cbt.R.style.Widget_MaterialComponents_CompoundButton_Switch);
        this.f3777b0 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }
}

package com.google.android.material.slider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.List;
import p015b5.C0529j;
import p030d5.AbstractC0731c;
import p030d5.C0730b;
import p030d5.C0733e;
import p030d5.InterfaceC0732d;
import p075j2.AbstractC1121d;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class RangeSlider extends AbstractC0731c {

    /* renamed from: k0 */
    public float f3758k0;

    /* renamed from: l0 */
    public int f3759l0;

    public RangeSlider(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int getActiveThumbIndex() {
        return this.f4661N;
    }

    public int getFocusedThumbIndex() {
        return this.f4662O;
    }

    public int getHaloRadius() {
        return this.f4653F;
    }

    public ColorStateList getHaloTintList() {
        return this.f4671a0;
    }

    public int getLabelBehavior() {
        return this.f4649B;
    }

    @Override // p030d5.AbstractC0731c
    public float getMinSeparation() {
        return this.f3758k0;
    }

    public float getStepSize() {
        return this.f4663P;
    }

    public float getThumbElevation() {
        return this.f4680f0.f2921c.f2914m;
    }

    public int getThumbRadius() {
        return this.f4652E;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f4680f0.f2921c.f2905d;
    }

    public float getThumbStrokeWidth() {
        return this.f4680f0.f2921c.f2911j;
    }

    public ColorStateList getThumbTintList() {
        return this.f4680f0.f2921c.f2904c;
    }

    public int getTickActiveRadius() {
        return this.f4666S;
    }

    public ColorStateList getTickActiveTintList() {
        return this.f4672b0;
    }

    public int getTickInactiveRadius() {
        return this.f4667T;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f4674c0;
    }

    public ColorStateList getTickTintList() {
        if (this.f4674c0.equals(this.f4672b0)) {
            return this.f4672b0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f4676d0;
    }

    public int getTrackHeight() {
        return this.f4650C;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f4678e0;
    }

    public int getTrackSidePadding() {
        return this.f4651D;
    }

    public ColorStateList getTrackTintList() {
        if (this.f4678e0.equals(this.f4676d0)) {
            return this.f4676d0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f4668U;
    }

    @Override // p030d5.AbstractC0731c
    public float getValueFrom() {
        return this.f4658K;
    }

    @Override // p030d5.AbstractC0731c
    public float getValueTo() {
        return this.f4659L;
    }

    @Override // p030d5.AbstractC0731c
    public List<Float> getValues() {
        return super.getValues();
    }

    @Override // p030d5.AbstractC0731c, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        C0733e c0733e = (C0733e) parcelable;
        super.onRestoreInstanceState(c0733e.getSuperState());
        this.f3758k0 = c0733e.f4705c;
        int i7 = c0733e.f4706d;
        this.f3759l0 = i7;
        setSeparationUnit(i7);
    }

    @Override // p030d5.AbstractC0731c, android.view.View
    public final Parcelable onSaveInstanceState() {
        C0733e c0733e = new C0733e((C0730b) super.onSaveInstanceState());
        c0733e.f4705c = this.f3758k0;
        c0733e.f4706d = this.f3759l0;
        return c0733e;
    }

    public void setCustomThumbDrawable(int i7) {
        setCustomThumbDrawable(getResources().getDrawable(i7));
    }

    @Override // p030d5.AbstractC0731c
    public void setCustomThumbDrawablesForValues(int... iArr) {
        super.setCustomThumbDrawablesForValues(iArr);
    }

    @Override // p030d5.AbstractC0731c, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z6) {
        super.setEnabled(z6);
    }

    @Override // p030d5.AbstractC0731c
    public /* bridge */ /* synthetic */ void setFocusedThumbIndex(int i7) {
        super.setFocusedThumbIndex(i7);
    }

    @Override // p030d5.AbstractC0731c
    public /* bridge */ /* synthetic */ void setHaloRadius(int i7) {
        super.setHaloRadius(i7);
    }

    public void setHaloRadiusResource(int i7) {
        setHaloRadius(getResources().getDimensionPixelSize(i7));
    }

    @Override // p030d5.AbstractC0731c
    public /* bridge */ /* synthetic */ void setHaloTintList(ColorStateList colorStateList) {
        super.setHaloTintList(colorStateList);
    }

    @Override // p030d5.AbstractC0731c
    public void setLabelBehavior(int i7) {
        if (this.f4649B != i7) {
            this.f4649B = i7;
            requestLayout();
        }
    }

    public void setMinSeparation(float f7) {
        this.f3758k0 = f7;
        this.f3759l0 = 0;
        setSeparationUnit(0);
    }

    public void setMinSeparationValue(float f7) {
        this.f3758k0 = f7;
        this.f3759l0 = 1;
        setSeparationUnit(1);
    }

    @Override // p030d5.AbstractC0731c
    public /* bridge */ /* synthetic */ void setStepSize(float f7) {
        super.setStepSize(f7);
    }

    @Override // p030d5.AbstractC0731c
    public void setThumbElevation(float f7) {
        this.f4680f0.m1757l(f7);
    }

    public void setThumbElevationResource(int i7) {
        setThumbElevation(getResources().getDimension(i7));
    }

    @Override // p030d5.AbstractC0731c
    public /* bridge */ /* synthetic */ void setThumbRadius(int i7) {
        super.setThumbRadius(i7);
    }

    public void setThumbRadiusResource(int i7) {
        setThumbRadius(getResources().getDimensionPixelSize(i7));
    }

    @Override // p030d5.AbstractC0731c
    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f4680f0.m1763r(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i7) {
        if (i7 != 0) {
            setThumbStrokeColor(AbstractC1121d.m2981c(getContext(), i7));
        }
    }

    @Override // p030d5.AbstractC0731c
    public void setThumbStrokeWidth(float f7) {
        this.f4680f0.m1764s(f7);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i7) {
        if (i7 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i7));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        C0529j c0529j = this.f4680f0;
        if (colorStateList.equals(c0529j.f2921c.f2904c)) {
            return;
        }
        c0529j.m1758m(colorStateList);
        invalidate();
    }

    @Override // p030d5.AbstractC0731c
    public void setTickActiveRadius(int i7) {
        if (this.f4666S != i7) {
            this.f4666S = i7;
            this.f4683h.setStrokeWidth(i7 * 2);
            m2309v();
        }
    }

    @Override // p030d5.AbstractC0731c
    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4672b0)) {
            return;
        }
        this.f4672b0 = colorStateList;
        this.f4683h.setColor(m2294f(colorStateList));
        invalidate();
    }

    @Override // p030d5.AbstractC0731c
    public void setTickInactiveRadius(int i7) {
        if (this.f4667T != i7) {
            this.f4667T = i7;
            this.f4681g.setStrokeWidth(i7 * 2);
            m2309v();
        }
    }

    @Override // p030d5.AbstractC0731c
    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4674c0)) {
            return;
        }
        this.f4674c0 = colorStateList;
        this.f4681g.setColor(m2294f(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z6) {
        if (this.f4665R != z6) {
            this.f4665R = z6;
            postInvalidate();
        }
    }

    @Override // p030d5.AbstractC0731c
    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4676d0)) {
            return;
        }
        this.f4676d0 = colorStateList;
        this.f4675d.setColor(m2294f(colorStateList));
        invalidate();
    }

    @Override // p030d5.AbstractC0731c
    public void setTrackHeight(int i7) {
        if (this.f4650C != i7) {
            this.f4650C = i7;
            this.f4673c.setStrokeWidth(i7);
            this.f4675d.setStrokeWidth(this.f4650C);
            m2309v();
        }
    }

    @Override // p030d5.AbstractC0731c
    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4678e0)) {
            return;
        }
        this.f4678e0 = colorStateList;
        this.f4673c.setColor(m2294f(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f7) {
        this.f4658K = f7;
        this.f4670W = true;
        postInvalidate();
    }

    public void setValueTo(float f7) {
        this.f4659L = f7;
        this.f4670W = true;
        postInvalidate();
    }

    @Override // p030d5.AbstractC0731c
    public void setValues(Float... fArr) {
        super.setValues(fArr);
    }

    public RangeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        m2289a(drawableNewDrawable);
        this.f4682g0 = drawableNewDrawable;
        this.f4684h0.clear();
        postInvalidate();
    }

    @Override // p030d5.AbstractC0731c
    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        super.setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // p030d5.AbstractC0731c
    public void setValues(List<Float> list) {
        super.setValues(list);
    }

    public RangeSlider(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7);
        AbstractC1769e0.m4082c(context, attributeSet, i7, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = AbstractC2085a.f8248R;
        AbstractC1769e0.m4083d(context, attributeSet, iArr, i7, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, R.style.Widget_MaterialComponents_Slider);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(typedArrayObtainStyledAttributes.getResourceId(1, 0));
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < typedArrayObtainTypedArray.length(); i8++) {
                arrayList.add(Float.valueOf(typedArrayObtainTypedArray.getFloat(i8, -1.0f)));
            }
            setValues(arrayList);
        }
        this.f3758k0 = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public /* bridge */ /* synthetic */ void setLabelFormatter(InterfaceC0732d interfaceC0732d) {
    }
}

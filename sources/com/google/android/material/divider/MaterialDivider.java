package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p015b5.C0529j;
import p070i5.AbstractC1018a;
import p075j2.AbstractC1120c;
import p121p1.AbstractC1593j;
import p138r4.AbstractC1769e0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialDivider extends View {

    /* renamed from: c */
    public final C0529j f3463c;

    /* renamed from: d */
    public int f3464d;

    /* renamed from: e */
    public int f3465e;

    /* renamed from: f */
    public int f3466f;

    /* renamed from: g */
    public int f3467g;

    public MaterialDivider(Context context) {
        this(context, null);
    }

    public int getDividerColor() {
        return this.f3465e;
    }

    public int getDividerInsetEnd() {
        return this.f3467g;
    }

    public int getDividerInsetStart() {
        return this.f3466f;
    }

    public int getDividerThickness() {
        return this.f3464d;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        int i7;
        super.onDraw(canvas);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z6 = AbstractC1893i0.m4298d(this) == 1;
        int i8 = z6 ? this.f3467g : this.f3466f;
        if (z6) {
            width = getWidth();
            i7 = this.f3466f;
        } else {
            width = getWidth();
            i7 = this.f3467g;
        }
        int i9 = width - i7;
        int bottom = getBottom() - getTop();
        C0529j c0529j = this.f3463c;
        c0529j.setBounds(i8, 0, i9, bottom);
        c0529j.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        int mode = View.MeasureSpec.getMode(i8);
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE || mode == 0) {
            int i9 = this.f3464d;
            if (i9 > 0 && measuredHeight != i9) {
                measuredHeight = i9;
            }
            setMeasuredDimension(getMeasuredWidth(), measuredHeight);
        }
    }

    public void setDividerColor(int i7) {
        if (this.f3465e != i7) {
            this.f3465e = i7;
            this.f3463c.m1758m(ColorStateList.valueOf(i7));
            invalidate();
        }
    }

    public void setDividerColorResource(int i7) {
        setDividerColor(AbstractC1120c.m2976a(getContext(), i7));
    }

    public void setDividerInsetEnd(int i7) {
        this.f3467g = i7;
    }

    public void setDividerInsetEndResource(int i7) {
        setDividerInsetEnd(getContext().getResources().getDimensionPixelOffset(i7));
    }

    public void setDividerInsetStart(int i7) {
        this.f3466f = i7;
    }

    public void setDividerInsetStartResource(int i7) {
        setDividerInsetStart(getContext().getResources().getDimensionPixelOffset(i7));
    }

    public void setDividerThickness(int i7) {
        if (this.f3464d != i7) {
            this.f3464d = i7;
            requestLayout();
        }
    }

    public void setDividerThicknessResource(int i7) {
        setDividerThickness(getContext().getResources().getDimensionPixelSize(i7));
    }

    public MaterialDivider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialDividerStyle);
    }

    public MaterialDivider(Context context, AttributeSet attributeSet, int i7) {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, R.style.Widget_MaterialComponents_MaterialDivider), attributeSet, i7);
        Context context2 = getContext();
        this.f3463c = new C0529j();
        TypedArray typedArrayM4092m = AbstractC1769e0.m4092m(context2, attributeSet, AbstractC2085a.f8236F, i7, R.style.Widget_MaterialComponents_MaterialDivider, new int[0]);
        this.f3464d = typedArrayM4092m.getDimensionPixelSize(3, getResources().getDimensionPixelSize(R.dimen.material_divider_thickness));
        this.f3466f = typedArrayM4092m.getDimensionPixelOffset(2, 0);
        this.f3467g = typedArrayM4092m.getDimensionPixelOffset(1, 0);
        setDividerColor(AbstractC1593j.m3792v(context2, typedArrayM4092m, 0).getDefaultColor());
        typedArrayM4092m.recycle();
    }
}

package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1905m;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class FlowLayout extends ViewGroup {

    /* renamed from: c */
    public int f3532c;

    /* renamed from: d */
    public int f3533d;

    /* renamed from: e */
    public boolean f3534e;

    /* renamed from: f */
    public int f3535f;

    public FlowLayout(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public boolean mo1931a() {
        return this.f3534e;
    }

    public int getItemSpacing() {
        return this.f3533d;
    }

    public int getLineSpacing() {
        return this.f3532c;
    }

    public int getRowCount() {
        return this.f3535f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int iM4325b;
        int iM4326c;
        if (getChildCount() == 0) {
            this.f3535f = 0;
            return;
        }
        this.f3535f = 1;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        boolean z7 = AbstractC1893i0.m4298d(this) == 1;
        int paddingRight = z7 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = z7 ? getPaddingLeft() : getPaddingRight();
        int paddingTop = getPaddingTop();
        int i11 = (i9 - i7) - paddingLeft;
        int measuredWidth = paddingRight;
        int i12 = paddingTop;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() == 8) {
                childAt.setTag(R.id.row_index_key, -1);
            } else {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    iM4326c = AbstractC1905m.m4326c(marginLayoutParams);
                    iM4325b = AbstractC1905m.m4325b(marginLayoutParams);
                } else {
                    iM4325b = 0;
                    iM4326c = 0;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + measuredWidth + iM4326c;
                if (!this.f3534e && measuredWidth2 > i11) {
                    i12 = this.f3532c + paddingTop;
                    this.f3535f++;
                    measuredWidth = paddingRight;
                }
                childAt.setTag(R.id.row_index_key, Integer.valueOf(this.f3535f - 1));
                int i14 = measuredWidth + iM4326c;
                int measuredWidth3 = childAt.getMeasuredWidth() + i14;
                int measuredHeight = childAt.getMeasuredHeight() + i12;
                if (z7) {
                    childAt.layout(i11 - measuredWidth3, i12, (i11 - measuredWidth) - iM4326c, measuredHeight);
                } else {
                    childAt.layout(i14, i12, measuredWidth3, measuredHeight);
                }
                measuredWidth += childAt.getMeasuredWidth() + iM4326c + iM4325b + this.f3533d;
                paddingTop = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int size = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        int size2 = View.MeasureSpec.getSize(i8);
        int mode2 = View.MeasureSpec.getMode(i8);
        int i12 = (mode == Integer.MIN_VALUE || mode == 1073741824) ? size : Integer.MAX_VALUE;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i12 - getPaddingRight();
        int i13 = paddingTop;
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i7, i8);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    i11 = marginLayoutParams.leftMargin;
                    i10 = marginLayoutParams.rightMargin;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i16 = i10;
                if (childAt.getMeasuredWidth() + paddingLeft + i11 > paddingRight && !mo1931a()) {
                    paddingLeft = getPaddingLeft();
                    i13 = paddingTop + this.f3532c;
                }
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft + i11;
                int measuredHeight = childAt.getMeasuredHeight() + i13;
                if (measuredWidth > i14) {
                    i14 = measuredWidth;
                }
                int measuredWidth2 = childAt.getMeasuredWidth() + i11 + i16 + this.f3533d + paddingLeft;
                if (i15 == getChildCount() - 1) {
                    i14 += i16;
                }
                paddingLeft = measuredWidth2;
                paddingTop = measuredHeight;
            }
        }
        int paddingRight2 = getPaddingRight() + i14;
        int paddingBottom = getPaddingBottom() + paddingTop;
        if (mode != Integer.MIN_VALUE) {
            i9 = 1073741824;
            if (mode != 1073741824) {
                size = paddingRight2;
            }
        } else {
            i9 = 1073741824;
            size = Math.min(paddingRight2, size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(paddingBottom, size2);
        } else if (mode2 != i9) {
            size2 = paddingBottom;
        }
        setMeasuredDimension(size, size2);
    }

    public void setItemSpacing(int i7) {
        this.f3533d = i7;
    }

    public void setLineSpacing(int i7) {
        this.f3532c = i7;
    }

    public void setSingleLine(boolean z6) {
        this.f3534e = z6;
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f3534e = false;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, AbstractC2085a.f8286u, 0, 0);
        this.f3532c = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.f3533d = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
    }
}

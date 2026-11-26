package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import p167v4.C2044a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class NavigationRailMenuView extends NavigationBarMenuView {

    /* renamed from: J */
    public int f3665J;

    /* renamed from: K */
    public final FrameLayout.LayoutParams f3666K;

    public NavigationRailMenuView(Context context) {
        super(context);
        this.f3665J = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.f3666K = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    /* renamed from: e */
    public final NavigationBarItemView mo1851e(Context context) {
        return new C2044a(context);
    }

    /* renamed from: g */
    public final int m1995g(int i7, int i8, int i9, View view) {
        int iMakeMeasureSpec;
        int measuredHeight;
        if (view == null) {
            int iMax = i8 / Math.max(1, i9);
            int size = this.f3665J;
            if (size == -1) {
                size = View.MeasureSpec.getSize(i7);
            }
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        }
        int childCount = getChildCount();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt != view) {
                if (childAt.getVisibility() != 8) {
                    childAt.measure(i7, iMakeMeasureSpec);
                    measuredHeight = childAt.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                i10 += measuredHeight;
            }
        }
        return i10;
    }

    public int getItemMinimumHeight() {
        return this.f3665J;
    }

    public int getMenuGravity() {
        return this.f3666K.gravity;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i12;
                childAt.layout(0, i12, i11, measuredHeight);
                i12 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int iM1995g;
        int measuredHeight;
        int size = View.MeasureSpec.getSize(i8);
        int size2 = getMenu().m3032l().size();
        if (size2 <= 1 || !NavigationBarMenuView.m1988f(getLabelVisibilityMode(), size2)) {
            iM1995g = m1995g(i7, size, size2, null);
        } else {
            View childAt = getChildAt(getSelectedItemPosition());
            if (childAt != null) {
                int iMax = size / Math.max(1, size2);
                int size3 = this.f3665J;
                if (size3 == -1) {
                    size3 = View.MeasureSpec.getSize(i7);
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(size3, iMax), 0);
                if (childAt.getVisibility() != 8) {
                    childAt.measure(i7, iMakeMeasureSpec);
                    measuredHeight = childAt.getMeasuredHeight();
                } else {
                    measuredHeight = 0;
                }
                size -= measuredHeight;
                size2--;
            } else {
                measuredHeight = 0;
            }
            iM1995g = m1995g(i7, size, size2, childAt) + measuredHeight;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i7), View.resolveSizeAndState(iM1995g, i8, 0));
    }

    public void setItemMinimumHeight(int i7) {
        if (this.f3665J != i7) {
            this.f3665J = i7;
            requestLayout();
        }
    }

    public void setMenuGravity(int i7) {
        FrameLayout.LayoutParams layoutParams = this.f3666K;
        if (layoutParams.gravity != i7) {
            layoutParams.gravity = i7;
            setLayoutParams(layoutParams);
        }
    }
}

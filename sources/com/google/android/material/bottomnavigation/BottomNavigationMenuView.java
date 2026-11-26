package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p080k.MenuC1157m;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class BottomNavigationMenuView extends NavigationBarMenuView {

    /* renamed from: J */
    public final int f3182J;

    /* renamed from: K */
    public final int f3183K;

    /* renamed from: L */
    public final int f3184L;

    /* renamed from: M */
    public final int f3185M;

    /* renamed from: N */
    public boolean f3186N;

    /* renamed from: O */
    public final ArrayList f3187O;

    public BottomNavigationMenuView(Context context) {
        super(context);
        this.f3187O = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f3182J = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_max_width);
        this.f3183K = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_item_min_width);
        this.f3184L = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_max_width);
        this.f3185M = resources.getDimensionPixelSize(R.dimen.design_bottom_navigation_active_item_min_width);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    /* renamed from: e */
    public final NavigationBarItemView mo1851e(Context context) {
        return new BottomNavigationItemView(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int i12 = i10 - i8;
        int measuredWidth = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1893i0.m4298d(this) == 1) {
                    int i14 = i11 - measuredWidth;
                    childAt.layout(i14 - childAt.getMeasuredWidth(), 0, i14, i12);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i12);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        int i9;
        int i10;
        MenuC1157m menu = getMenu();
        int size = View.MeasureSpec.getSize(i7);
        int size2 = menu.m3032l().size();
        int childCount = getChildCount();
        ArrayList arrayList = this.f3187O;
        arrayList.clear();
        int size3 = View.MeasureSpec.getSize(i8);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        boolean zM1988f = NavigationBarMenuView.m1988f(getLabelVisibilityMode(), size2);
        int i11 = this.f3184L;
        if (zM1988f && this.f3186N) {
            View childAt = getChildAt(getSelectedItemPosition());
            int visibility = childAt.getVisibility();
            int iMax = this.f3185M;
            if (visibility != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i12 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f3183K * i12), Math.min(iMax, i11));
            int i13 = size - iMin;
            int iMin2 = Math.min(i13 / (i12 != 0 ? i12 : 1), this.f3182J);
            int i14 = i13 - (i12 * iMin2);
            int i15 = 0;
            while (i15 < childCount) {
                if (getChildAt(i15).getVisibility() != 8) {
                    i10 = i15 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i14 > 0) {
                        i10++;
                        i14--;
                    }
                } else {
                    i10 = 0;
                }
                arrayList.add(Integer.valueOf(i10));
                i15++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), i11);
            int i16 = size - (size2 * iMin3);
            for (int i17 = 0; i17 < childCount; i17++) {
                if (getChildAt(i17).getVisibility() == 8) {
                    i9 = 0;
                } else if (i16 > 0) {
                    i9 = iMin3 + 1;
                    i16--;
                } else {
                    i9 = iMin3;
                }
                arrayList.add(Integer.valueOf(i9));
            }
        }
        int measuredWidth = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(((Integer) arrayList.get(i18)).intValue(), 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth = childAt2.getMeasuredWidth() + measuredWidth;
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z6) {
        this.f3186N = z6;
    }
}

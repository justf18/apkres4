package com.google.android.material.navigationrail;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.emoji2.text.C0241u;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import com.sekolah.cbt.R;
import p134r.C1732b;
import p138r4.AbstractC1769e0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class NavigationRailView extends NavigationBarView {

    /* renamed from: h */
    public final int f3667h;

    /* renamed from: i */
    public final View f3668i;

    /* renamed from: j */
    public final Boolean f3669j;

    /* renamed from: k */
    public final Boolean f3670k;

    /* renamed from: l */
    public final Boolean f3671l;

    public NavigationRailView(Context context) {
        this(context, null);
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* renamed from: a */
    public final NavigationBarMenuView mo1852a(Context context) {
        return new NavigationRailMenuView(context);
    }

    public View getHeaderView() {
        return this.f3668i;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        /*
            r2 = this;
            super.onLayout(r3, r4, r5, r6, r7)
            r3 = r2
            com.google.android.material.navigationrail.NavigationRailMenuView r4 = r2.getNavigationRailMenuView()
            int r5 = r3.f3667h
            r6 = 0
            android.view.View r7 = r3.f3668i
            if (r7 == 0) goto L27
            int r7 = r7.getVisibility()
            r0 = 8
            if (r7 == r0) goto L27
            android.view.View r7 = r3.f3668i
            int r7 = r7.getBottom()
            int r7 = r7 + r5
            int r5 = r4.getTop()
            if (r5 >= r7) goto L32
            int r7 = r7 - r5
            r5 = r7
            goto L33
        L27:
            android.widget.FrameLayout$LayoutParams r7 = r4.f3666K
            int r7 = r7.gravity
            r7 = r7 & 112(0x70, float:1.57E-43)
            r0 = 48
            if (r7 != r0) goto L32
            goto L33
        L32:
            r5 = r6
        L33:
            if (r5 <= 0) goto L4a
            int r6 = r4.getLeft()
            int r7 = r4.getTop()
            int r7 = r7 + r5
            int r0 = r4.getRight()
            int r1 = r4.getBottom()
            int r1 = r1 + r5
            r4.layout(r6, r7, r0, r1)
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.navigationrail.NavigationRailView.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i7) != 1073741824 && suggestedMinimumWidth > 0) {
            i7 = View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i7), getPaddingRight() + getPaddingLeft() + suggestedMinimumWidth), 1073741824);
        }
        super.onMeasure(i7, i8);
        View view = this.f3668i;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        measureChild(getNavigationRailMenuView(), i7, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f3668i.getMeasuredHeight()) - this.f3667h, Integer.MIN_VALUE));
    }

    public void setItemMinimumHeight(int i7) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i7);
    }

    public void setMenuGravity(int i7) {
        getNavigationRailMenuView().setMenuGravity(i7);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.navigationRailStyle);
    }

    public NavigationRailView(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(context, attributeSet, i7, R.style.Widget_MaterialComponents_NavigationRailView);
        this.f3669j = null;
        this.f3670k = null;
        this.f3671l = null;
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_rail_margin);
        this.f3667h = dimensionPixelSize;
        Context context2 = getContext();
        C0241u c0241uM4093n = AbstractC1769e0.m4093n(context2, attributeSet, AbstractC2085a.f8245O, i7, R.style.Widget_MaterialComponents_NavigationRailView, new int[0]);
        TypedArray typedArray = (TypedArray) c0241uM4093n.f1450e;
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
            View view = this.f3668i;
            if (view != null) {
                removeView(view);
                this.f3668i = null;
            }
            this.f3668i = viewInflate;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 49;
            layoutParams.topMargin = dimensionPixelSize;
            addView(viewInflate, 0, layoutParams);
        }
        setMenuGravity(typedArray.getInt(2, 49));
        if (typedArray.hasValue(1)) {
            setItemMinimumHeight(typedArray.getDimensionPixelSize(1, -1));
        }
        if (typedArray.hasValue(5)) {
            this.f3669j = Boolean.valueOf(typedArray.getBoolean(5, false));
        }
        if (typedArray.hasValue(3)) {
            this.f3670k = Boolean.valueOf(typedArray.getBoolean(3, false));
        }
        if (typedArray.hasValue(4)) {
            this.f3671l = Boolean.valueOf(typedArray.getBoolean(4, false));
        }
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.m3_navigation_rail_item_padding_top_with_large_font);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(R.dimen.m3_navigation_rail_item_padding_bottom_with_large_font);
        float fM4804b = AbstractC2156a.m4804b(0.0f, 1.0f, 0.3f, 1.0f, context2.getResources().getConfiguration().fontScale - 1.0f);
        float fM4805c = AbstractC2156a.m4805c(getItemPaddingTop(), fM4804b, dimensionPixelOffset);
        float fM4805c2 = AbstractC2156a.m4805c(getItemPaddingBottom(), fM4804b, dimensionPixelOffset2);
        setItemPaddingTop(Math.round(fM4805c));
        setItemPaddingBottom(Math.round(fM4805c2));
        c0241uM4093n.m863S();
        AbstractC1769e0.m4085f(this, new C1732b(13, this));
    }
}

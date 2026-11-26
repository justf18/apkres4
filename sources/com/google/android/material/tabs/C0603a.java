package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import p138r4.AbstractC1769e0;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.tabs.a */
/* loaded from: classes.dex */
public class C0603a {
    /* renamed from: a */
    public static RectF m2035a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.f3788G || !(view instanceof TabLayout.TabView)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        TabLayout.TabView tabView = (TabLayout.TabView) view;
        int contentWidth = tabView.getContentWidth();
        int contentHeight = tabView.getContentHeight();
        int iM4086g = (int) AbstractC1769e0.m4086g(tabView.getContext(), 24);
        if (contentWidth < iM4086g) {
            contentWidth = iM4086g;
        }
        int right = (tabView.getRight() + tabView.getLeft()) / 2;
        int bottom = (tabView.getBottom() + tabView.getTop()) / 2;
        int i7 = contentWidth / 2;
        return new RectF(right - i7, bottom - (contentHeight / 2), i7 + right, (right / 2) + bottom);
    }

    /* renamed from: b */
    public void mo2036b(TabLayout tabLayout, View view, View view2, float f7, Drawable drawable) {
        RectF rectFM2035a = m2035a(tabLayout, view);
        RectF rectFM2035a2 = m2035a(tabLayout, view2);
        drawable.setBounds(AbstractC2156a.m4805c((int) rectFM2035a.left, f7, (int) rectFM2035a2.left), drawable.getBounds().top, AbstractC2156a.m4805c((int) rectFM2035a.right, f7, (int) rectFM2035a2.right), drawable.getBounds().bottom);
    }
}

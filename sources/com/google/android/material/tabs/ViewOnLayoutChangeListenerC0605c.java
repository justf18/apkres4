package com.google.android.material.tabs;

import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.tabs.c */
/* loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC0605c implements View.OnLayoutChangeListener {

    /* renamed from: a */
    public final /* synthetic */ View f3847a;

    /* renamed from: b */
    public final /* synthetic */ TabLayout.TabView f3848b;

    public ViewOnLayoutChangeListenerC0605c(TabLayout.TabView tabView, View view) {
        this.f3848b = tabView;
        this.f3847a = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        View view2 = this.f3847a;
        if (view2.getVisibility() == 0) {
            int i15 = TabLayout.TabView.f3828n;
            this.f3848b.m2030c(view2);
        }
    }
}

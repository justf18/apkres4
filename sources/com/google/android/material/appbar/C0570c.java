package com.google.android.material.appbar;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import p158u2.InterfaceC2005y;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.appbar.c */
/* loaded from: classes.dex */
public final class C0570c implements InterfaceC2005y {

    /* renamed from: c */
    public final /* synthetic */ CoordinatorLayout f3124c;

    /* renamed from: d */
    public final /* synthetic */ AppBarLayout f3125d;

    /* renamed from: e */
    public final /* synthetic */ View f3126e;

    /* renamed from: f */
    public final /* synthetic */ int f3127f;

    /* renamed from: g */
    public final /* synthetic */ AppBarLayout.BaseBehavior f3128g;

    public C0570c(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i7) {
        this.f3128g = baseBehavior;
        this.f3124c = coordinatorLayout;
        this.f3125d = appBarLayout;
        this.f3126e = view;
        this.f3127f = i7;
    }

    @Override // p158u2.InterfaceC2005y
    /* renamed from: d */
    public final boolean mo77d(View view) {
        this.f3128g.m1807D(this.f3124c, this.f3125d, this.f3126e, this.f3127f, new int[]{0, 0});
        return true;
    }
}

package com.google.android.material.appbar;

import android.view.View;
import p158u2.InterfaceC2005y;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.appbar.d */
/* loaded from: classes.dex */
public final class C0571d implements InterfaceC2005y {

    /* renamed from: c */
    public final /* synthetic */ AppBarLayout f3129c;

    /* renamed from: d */
    public final /* synthetic */ boolean f3130d;

    public C0571d(AppBarLayout appBarLayout, boolean z6) {
        this.f3129c = appBarLayout;
        this.f3130d = z6;
    }

    @Override // p158u2.InterfaceC2005y
    /* renamed from: d */
    public final boolean mo77d(View view) {
        this.f3129c.setExpanded(this.f3130d);
        return true;
    }
}

package com.google.android.material.appbar;

import android.view.View;
import android.widget.ScrollView;
import com.google.android.material.appbar.AppBarLayout;
import p151t2.C1868c;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: com.google.android.material.appbar.b */
/* loaded from: classes.dex */
public final class C0569b extends C1868c {

    /* renamed from: f */
    public final /* synthetic */ AppBarLayout.BaseBehavior f3123f;

    public C0569b(AppBarLayout.BaseBehavior baseBehavior) {
        this.f3123f = baseBehavior;
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
        c1994n.m4545n(this.f3123f.f3082q);
        c1994n.m4540i(ScrollView.class.getName());
    }
}

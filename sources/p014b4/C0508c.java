package p014b4;

import android.animation.AnimatorSet;
import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import p138r4.C1777i0;
import p138r4.InterfaceC1775h0;
import p151t2.C1879e2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b4.c */
/* loaded from: classes.dex */
public final class C0508c implements InterfaceC1775h0 {

    /* renamed from: c */
    public final /* synthetic */ BottomAppBar f2865c;

    public /* synthetic */ C0508c(BottomAppBar bottomAppBar) {
        this.f2865c = bottomAppBar;
    }

    @Override // p138r4.InterfaceC1775h0
    /* renamed from: c */
    public C1879e2 mo1729c(View view, C1879e2 c1879e2, C1777i0 c1777i0) {
        boolean z6;
        BottomAppBar bottomAppBar = this.f2865c;
        if (bottomAppBar.f3165l0) {
            bottomAppBar.f3172s0 = c1879e2.m4255a();
        }
        boolean z7 = false;
        if (bottomAppBar.f3166m0) {
            z6 = bottomAppBar.f3174u0 != c1879e2.m4256b();
            bottomAppBar.f3174u0 = c1879e2.m4256b();
        } else {
            z6 = false;
        }
        if (bottomAppBar.f3167n0) {
            boolean z8 = bottomAppBar.f3173t0 != c1879e2.m4257c();
            bottomAppBar.f3173t0 = c1879e2.m4257c();
            z7 = z8;
        }
        if (!z6 && !z7) {
            return c1879e2;
        }
        AnimatorSet animatorSet = bottomAppBar.f3156c0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = bottomAppBar.f3155b0;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        bottomAppBar.m1848I();
        bottomAppBar.m1847H();
        return c1879e2;
    }
}

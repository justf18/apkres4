package p028d3;

import android.view.View;
import androidx.activity.RunnableC0071k;
import androidx.drawerlayout.widget.DrawerLayout;
import p000a.AbstractC0000a;
import p013b3.C0505d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d3.e */
/* loaded from: classes.dex */
public final class C0723e extends AbstractC0000a {

    /* renamed from: k */
    public final int f4625k;

    /* renamed from: l */
    public C0505d f4626l;

    /* renamed from: m */
    public final RunnableC0071k f4627m = new RunnableC0071k(2, this);

    /* renamed from: n */
    public final /* synthetic */ DrawerLayout f4628n;

    public C0723e(DrawerLayout drawerLayout, int i7) {
        this.f4628n = drawerLayout;
        this.f4625k = i7;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: O */
    public final int mo50O(View view) {
        if (DrawerLayout.m783k(view)) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: X */
    public final void mo55X(int i7, int i8) {
        int i9 = i7 & 1;
        DrawerLayout drawerLayout = this.f4628n;
        View viewM787d = i9 == 1 ? drawerLayout.m787d(3) : drawerLayout.m787d(5);
        if (viewM787d == null || drawerLayout.m789f(viewM787d) != 0) {
            return;
        }
        this.f4626l.m1711b(i8, viewM787d);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: Y */
    public final void mo56Y() {
        this.f4628n.postDelayed(this.f4627m, 160L);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: d0 */
    public final void mo61d0(int i7, View view) {
        ((C0721c) view.getLayoutParams()).f4618c = false;
        int i8 = this.f4625k == 3 ? 5 : 3;
        DrawerLayout drawerLayout = this.f4628n;
        View viewM787d = drawerLayout.m787d(i8);
        if (viewM787d != null) {
            drawerLayout.m785b(viewM787d, true);
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: e0 */
    public final void mo62e0(int i7) {
        this.f4628n.m796q(i7, this.f4626l.f2857t);
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: f0 */
    public final void mo63f0(View view, int i7, int i8) {
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f4628n;
        float width2 = (drawerLayout.m784a(3, view) ? i7 + width : drawerLayout.getWidth() - i7) / width;
        drawerLayout.m793n(view, width2);
        view.setVisibility(width2 == 0.0f ? 4 : 0);
        drawerLayout.invalidate();
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: g0 */
    public final void mo64g0(View view, float f7, float f8) {
        int i7;
        int[] iArr = DrawerLayout.f1351N;
        float f9 = ((C0721c) view.getLayoutParams()).f4617b;
        int width = view.getWidth();
        DrawerLayout drawerLayout = this.f4628n;
        if (drawerLayout.m784a(3, view)) {
            i7 = (f7 > 0.0f || (f7 == 0.0f && f9 > 0.5f)) ? 0 : -width;
        } else {
            int width2 = drawerLayout.getWidth();
            if (f7 < 0.0f || (f7 == 0.0f && f9 > 0.5f)) {
                width2 -= width;
            }
            i7 = width2;
        }
        this.f4626l.m1725p(i7, view.getTop());
        drawerLayout.invalidate();
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: n */
    public final int mo67n(int i7, View view) {
        DrawerLayout drawerLayout = this.f4628n;
        if (drawerLayout.m784a(3, view)) {
            return Math.max(-view.getWidth(), Math.min(i7, 0));
        }
        int width = drawerLayout.getWidth();
        return Math.max(width - view.getWidth(), Math.min(i7, width));
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: o */
    public final int mo68o(int i7, View view) {
        return view.getTop();
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: u0 */
    public final boolean mo70u0(int i7, View view) {
        if (!DrawerLayout.m783k(view)) {
            return false;
        }
        int i8 = this.f4625k;
        DrawerLayout drawerLayout = this.f4628n;
        return drawerLayout.m784a(i8, view) && drawerLayout.m789f(view) == 0;
    }
}

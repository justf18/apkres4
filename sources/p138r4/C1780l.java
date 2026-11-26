package p138r4;

import android.view.View;
import p151t2.C1868c;
import p158u2.C1993m;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.l */
/* loaded from: classes.dex */
public final class C1780l extends C1868c {

    /* renamed from: f */
    public final /* synthetic */ int f7638f;

    /* renamed from: g */
    public final /* synthetic */ boolean f7639g;

    /* renamed from: h */
    public final /* synthetic */ C1781m f7640h;

    public C1780l(C1781m c1781m, int i7, boolean z6) {
        this.f7640h = c1781m;
        this.f7638f = i7;
        this.f7639g = z6;
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public final void mo1281h(View view, C1994n c1994n) {
        this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
        C1789u c1789u = this.f7640h.f7644d;
        int i7 = this.f7638f;
        int i8 = i7;
        for (int i9 = 0; i9 < i7; i9++) {
            if (c1789u.f7659g.getItemViewType(i9) == 2 || c1789u.f7659g.getItemViewType(i9) == 3) {
                i8--;
            }
        }
        c1994n.m4542k(C1993m.m4531a(i8, 1, 1, 1, this.f7639g, view.isSelected()));
    }
}

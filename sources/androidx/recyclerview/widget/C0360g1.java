package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import p151t2.C1868c;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.g1 */
/* loaded from: classes.dex */
public class C0360g1 extends C1868c {

    /* renamed from: f */
    public final RecyclerView f1999f;

    /* renamed from: g */
    public final C0357f1 f2000g;

    public C0360g1(RecyclerView recyclerView) {
        this.f1999f = recyclerView;
        C0357f1 c0357f1 = this.f2000g;
        if (c0357f1 != null) {
            this.f2000g = c0357f1;
        } else {
            this.f2000g = new C0357f1(this);
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: g */
    public final void mo1280g(View view, AccessibilityEvent accessibilityEvent) {
        super.mo1280g(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.f1999f.m1153L()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().mo1111R(accessibilityEvent);
        }
    }

    @Override // p151t2.C1868c
    /* renamed from: h */
    public void mo1281h(View view, C1994n c1994n) {
        this.f7796c.onInitializeAccessibilityNodeInfo(view, c1994n.f7995a);
        RecyclerView recyclerView = this.f1999f;
        if (recyclerView.m1153L() || recyclerView.getLayoutManager() == null) {
            return;
        }
        AbstractC0386p0 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f2118b;
        layoutManager.mo1350S(recyclerView2.f1869d, recyclerView2.f1878h0, c1994n);
    }

    @Override // p151t2.C1868c
    /* renamed from: k */
    public final boolean mo1284k(View view, int i7, Bundle bundle) {
        if (super.mo1284k(view, i7, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.f1999f;
        if (recyclerView.m1153L() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        AbstractC0386p0 layoutManager = recyclerView.getLayoutManager();
        RecyclerView recyclerView2 = layoutManager.f2118b;
        return layoutManager.mo1353f0(recyclerView2.f1869d, recyclerView2.f1878h0, i7, bundle);
    }
}

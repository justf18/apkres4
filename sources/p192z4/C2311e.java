package p192z4;

import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.search.SearchView;
import p138r4.AbstractC1769e0;
import p138r4.C1777i0;
import p138r4.InterfaceC1775h0;
import p151t2.C1879e2;
import p151t2.InterfaceC1935w;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z4.e */
/* loaded from: classes.dex */
public final /* synthetic */ class C2311e implements InterfaceC1775h0, InterfaceC1935w {

    /* renamed from: c */
    public final /* synthetic */ SearchView f9436c;

    public /* synthetic */ C2311e(SearchView searchView) {
        this.f9436c = searchView;
    }

    @Override // p138r4.InterfaceC1775h0
    /* renamed from: c */
    public C1879e2 mo1729c(View view, C1879e2 c1879e2, C1777i0 c1777i0) {
        MaterialToolbar materialToolbar = this.f9436c.f3717i;
        boolean zM4091l = AbstractC1769e0.m4091l(materialToolbar);
        materialToolbar.setPadding(c1879e2.m4256b() + (zM4091l ? c1777i0.f7636c : c1777i0.f7634a), c1777i0.f7635b, c1879e2.m4257c() + (zM4091l ? c1777i0.f7634a : c1777i0.f7636c), c1777i0.f7637d);
        return c1879e2;
    }

    @Override // p151t2.InterfaceC1935w
    /* renamed from: l */
    public C1879e2 mo84l(View view, C1879e2 c1879e2) {
        SearchView.m1999e(this.f9436c, c1879e2);
        return c1879e2;
    }
}

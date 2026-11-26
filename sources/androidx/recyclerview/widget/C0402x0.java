package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.WeakHashMap;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.x0 */
/* loaded from: classes.dex */
public final class C0402x0 extends AbstractC0362h0 {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f2196a;

    public C0402x0(RecyclerView recyclerView) {
        this.f2196a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: a */
    public final void mo1293a() {
        RecyclerView recyclerView = this.f2196a;
        recyclerView.m1177i(null);
        recyclerView.f1878h0.f1955f = true;
        recyclerView.m1163V(true);
        if (recyclerView.f1873f.m1239j()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: b */
    public final void mo1294b(int i7, int i8, Object obj) {
        RecyclerView recyclerView = this.f2196a;
        recyclerView.m1177i(null);
        C0343b c0343b = recyclerView.f1873f;
        ArrayList arrayList = (ArrayList) c0343b.f1942c;
        if (i8 < 1) {
            return;
        }
        arrayList.add(c0343b.m1241l(obj, 4, i7, i8));
        c0343b.f1940a |= 4;
        if (arrayList.size() == 1) {
            m1393f();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: c */
    public final void mo1295c(int i7, int i8) {
        RecyclerView recyclerView = this.f2196a;
        recyclerView.m1177i(null);
        C0343b c0343b = recyclerView.f1873f;
        ArrayList arrayList = (ArrayList) c0343b.f1942c;
        if (i8 < 1) {
            return;
        }
        arrayList.add(c0343b.m1241l(null, 1, i7, i8));
        c0343b.f1940a |= 1;
        if (arrayList.size() == 1) {
            m1393f();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: d */
    public final void mo1296d(int i7, int i8) {
        RecyclerView recyclerView = this.f2196a;
        recyclerView.m1177i(null);
        C0343b c0343b = recyclerView.f1873f;
        ArrayList arrayList = (ArrayList) c0343b.f1942c;
        if (i7 == i8) {
            return;
        }
        arrayList.add(c0343b.m1241l(null, 8, i7, i8));
        c0343b.f1940a |= 8;
        if (arrayList.size() == 1) {
            m1393f();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0362h0
    /* renamed from: e */
    public final void mo1297e(int i7, int i8) {
        RecyclerView recyclerView = this.f2196a;
        recyclerView.m1177i(null);
        C0343b c0343b = recyclerView.f1873f;
        ArrayList arrayList = (ArrayList) c0343b.f1942c;
        if (i8 < 1) {
            return;
        }
        arrayList.add(c0343b.m1241l(null, 2, i7, i8));
        c0343b.f1940a |= 2;
        if (arrayList.size() == 1) {
            m1393f();
        }
    }

    /* renamed from: f */
    public final void m1393f() {
        int[] iArr = RecyclerView.f1839x0;
        RecyclerView recyclerView = this.f2196a;
        if (!recyclerView.f1901t || !recyclerView.f1899s) {
            recyclerView.f1842A = true;
            recyclerView.requestLayout();
        } else {
            RunnableC0347c0 runnableC0347c0 = recyclerView.f1881j;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4282m(recyclerView, runnableC0347c0);
        }
    }
}

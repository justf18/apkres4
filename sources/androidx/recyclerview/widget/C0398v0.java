package androidx.recyclerview.widget;

import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p001a0.C0023w;
import p151t2.AbstractC1945z0;
import p151t2.C1868c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.v0 */
/* loaded from: classes.dex */
public final class C0398v0 {

    /* renamed from: a */
    public final ArrayList f2173a;

    /* renamed from: b */
    public ArrayList f2174b;

    /* renamed from: c */
    public final ArrayList f2175c;

    /* renamed from: d */
    public final List f2176d;

    /* renamed from: e */
    public int f2177e;

    /* renamed from: f */
    public int f2178f;

    /* renamed from: g */
    public C0396u0 f2179g;

    /* renamed from: h */
    public final /* synthetic */ RecyclerView f2180h;

    public C0398v0(RecyclerView recyclerView) {
        this.f2180h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.f2173a = arrayList;
        this.f2174b = null;
        this.f2175c = new ArrayList();
        this.f2176d = Collections.unmodifiableList(arrayList);
        this.f2177e = 2;
        this.f2178f = 2;
    }

    /* renamed from: a */
    public final void m1380a(AbstractC0354e1 abstractC0354e1, boolean z6) {
        RecyclerView.m1143j(abstractC0354e1);
        View view = abstractC0354e1.itemView;
        RecyclerView recyclerView = this.f2180h;
        C0360g1 c0360g1 = recyclerView.f1892o0;
        if (c0360g1 != null) {
            C0357f1 c0357f1 = c0360g1.f2000g;
            AbstractC1945z0.m4474p(view, c0357f1 != null ? (C1868c) ((WeakHashMap) c0357f1.f1993h).remove(view) : null);
        }
        if (z6) {
            AbstractC0356f0 abstractC0356f0 = recyclerView.f1889n;
            if (abstractC0356f0 != null) {
                abstractC0356f0.onViewRecycled(abstractC0354e1);
            }
            if (recyclerView.f1878h0 != null) {
                recyclerView.f1877h.m590V(abstractC0354e1);
            }
        }
        abstractC0354e1.mOwnerRecyclerView = null;
        C0396u0 c0396u0M1382c = m1382c();
        c0396u0M1382c.getClass();
        int itemViewType = abstractC0354e1.getItemViewType();
        ArrayList arrayList = c0396u0M1382c.m1379a(itemViewType).f2158a;
        if (((C0394t0) c0396u0M1382c.f2167a.get(itemViewType)).f2159b <= arrayList.size()) {
            return;
        }
        abstractC0354e1.resetInternal();
        arrayList.add(abstractC0354e1);
    }

    /* renamed from: b */
    public final int m1381b(int i7) {
        RecyclerView recyclerView = this.f2180h;
        if (i7 >= 0 && i7 < recyclerView.f1878h0.m1260b()) {
            return !recyclerView.f1878h0.f1956g ? i7 : recyclerView.f1873f.m1236g(i7, 0);
        }
        throw new IndexOutOfBoundsException("invalid position " + i7 + ". State item count is " + recyclerView.f1878h0.m1260b() + recyclerView.m1193z());
    }

    /* renamed from: c */
    public final C0396u0 m1382c() {
        if (this.f2179g == null) {
            C0396u0 c0396u0 = new C0396u0();
            c0396u0.f2167a = new SparseArray();
            c0396u0.f2168b = 0;
            this.f2179g = c0396u0;
        }
        return this.f2179g;
    }

    /* renamed from: d */
    public final void m1383d() {
        ArrayList arrayList = this.f2175c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            m1384e(size);
        }
        arrayList.clear();
        int[] iArr = RecyclerView.f1839x0;
        C0023w c0023w = this.f2180h.f1876g0;
        int[] iArr2 = (int[]) c0023w.f47d;
        if (iArr2 != null) {
            Arrays.fill(iArr2, -1);
        }
        c0023w.f46c = 0;
    }

    /* renamed from: e */
    public final void m1384e(int i7) {
        ArrayList arrayList = this.f2175c;
        m1380a((AbstractC0354e1) arrayList.get(i7), true);
        arrayList.remove(i7);
    }

    /* renamed from: f */
    public final void m1385f(View view) {
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        boolean zIsTmpDetached = abstractC0354e1M1138J.isTmpDetached();
        RecyclerView recyclerView = this.f2180h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (abstractC0354e1M1138J.isScrap()) {
            abstractC0354e1M1138J.unScrap();
        } else if (abstractC0354e1M1138J.wasReturnedFromScrap()) {
            abstractC0354e1M1138J.clearReturnedFromScrapFlag();
        }
        m1386g(abstractC0354e1M1138J);
        if (recyclerView.f1854M == null || abstractC0354e1M1138J.isRecyclable()) {
            return;
        }
        recyclerView.f1854M.mo1303d(abstractC0354e1M1138J);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0096, code lost:
    
        r6 = r6 - 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1386g(androidx.recyclerview.widget.AbstractC0354e1 r12) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0398v0.m1386g(androidx.recyclerview.widget.e1):void");
    }

    /* renamed from: h */
    public final void m1387h(View view) {
        AbstractC0374l0 abstractC0374l0;
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        boolean zHasAnyOfTheFlags = abstractC0354e1M1138J.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.f2180h;
        if (!zHasAnyOfTheFlags && abstractC0354e1M1138J.isUpdated() && (abstractC0374l0 = recyclerView.f1854M) != null) {
            C0367j c0367j = (C0367j) abstractC0374l0;
            if (abstractC0354e1M1138J.getUnmodifiedPayloads().isEmpty() && c0367j.f2022g && !abstractC0354e1M1138J.isInvalid()) {
                if (this.f2174b == null) {
                    this.f2174b = new ArrayList();
                }
                abstractC0354e1M1138J.setScrapContainer(this, true);
                this.f2174b.add(abstractC0354e1M1138J);
                return;
            }
        }
        if (!abstractC0354e1M1138J.isInvalid() || abstractC0354e1M1138J.isRemoved() || recyclerView.f1889n.hasStableIds()) {
            abstractC0354e1M1138J.setScrapContainer(this, false);
            this.f2173a.add(abstractC0354e1M1138J);
        } else {
            throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.m1193z());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.recyclerview.widget.AbstractC0354e1 m1388i(int r28, long r29) {
        /*
            Method dump skipped, instructions count: 1305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0398v0.m1388i(int, long):androidx.recyclerview.widget.e1");
    }

    /* renamed from: j */
    public final void m1389j(AbstractC0354e1 abstractC0354e1) {
        if (abstractC0354e1.mInChangeScrap) {
            this.f2174b.remove(abstractC0354e1);
        } else {
            this.f2173a.remove(abstractC0354e1);
        }
        abstractC0354e1.mScrapContainer = null;
        abstractC0354e1.mInChangeScrap = false;
        abstractC0354e1.clearReturnedFromScrapFlag();
    }

    /* renamed from: k */
    public final void m1390k() {
        AbstractC0386p0 abstractC0386p0 = this.f2180h.f1891o;
        this.f2178f = this.f2177e + (abstractC0386p0 != null ? abstractC0386p0.f2126j : 0);
        ArrayList arrayList = this.f2175c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f2178f; size--) {
            m1384e(size);
        }
    }
}

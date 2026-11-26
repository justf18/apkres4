package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.e0 */
/* loaded from: classes.dex */
public final class C0353e0 {

    /* renamed from: a */
    public final /* synthetic */ RecyclerView f1984a;

    public /* synthetic */ C0353e0(RecyclerView recyclerView) {
        this.f1984a = recyclerView;
    }

    /* renamed from: a */
    public void m1271a(C0340a c0340a) {
        int i7 = c0340a.f1934a;
        RecyclerView recyclerView = this.f1984a;
        if (i7 == 1) {
            recyclerView.f1891o.mo1063V(c0340a.f1935b, c0340a.f1937d);
            return;
        }
        if (i7 == 2) {
            recyclerView.f1891o.mo1067Y(c0340a.f1935b, c0340a.f1937d);
        } else if (i7 == 4) {
            recyclerView.f1891o.mo1068Z(c0340a.f1935b, c0340a.f1937d);
        } else {
            if (i7 != 8) {
                return;
            }
            recyclerView.f1891o.mo1066X(c0340a.f1935b, c0340a.f1937d);
        }
    }

    /* renamed from: b */
    public AbstractC0354e1 m1272b(int i7) {
        RecyclerView recyclerView = this.f1984a;
        int iM854H = recyclerView.f1875g.m854H();
        int i8 = 0;
        AbstractC0354e1 abstractC0354e1 = null;
        while (true) {
            if (i8 >= iM854H) {
                break;
            }
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(recyclerView.f1875g.m853G(i8));
            if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.isRemoved() && abstractC0354e1M1138J.mPosition == i7) {
                if (!((ArrayList) recyclerView.f1875g.f1451f).contains(abstractC0354e1M1138J.itemView)) {
                    abstractC0354e1 = abstractC0354e1M1138J;
                    break;
                }
                abstractC0354e1 = abstractC0354e1M1138J;
            }
            i8++;
        }
        if (abstractC0354e1 != null) {
            if (!((ArrayList) recyclerView.f1875g.f1451f).contains(abstractC0354e1.itemView)) {
                return abstractC0354e1;
            }
        }
        return null;
    }

    /* renamed from: c */
    public void m1273c(int i7, int i8, Object obj) {
        int i9;
        int i10;
        RecyclerView recyclerView = this.f1984a;
        int iM854H = recyclerView.f1875g.m854H();
        int i11 = i8 + i7;
        for (int i12 = 0; i12 < iM854H; i12++) {
            View viewM853G = recyclerView.f1875g.m853G(i12);
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(viewM853G);
            if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.shouldIgnore() && (i10 = abstractC0354e1M1138J.mPosition) >= i7 && i10 < i11) {
                abstractC0354e1M1138J.addFlags(2);
                abstractC0354e1M1138J.addChangePayload(obj);
                ((C0388q0) viewM853G.getLayoutParams()).f2139c = true;
            }
        }
        C0398v0 c0398v0 = recyclerView.f1869d;
        ArrayList arrayList = c0398v0.f2175c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList.get(size);
            if (abstractC0354e1 != null && (i9 = abstractC0354e1.mPosition) >= i7 && i9 < i11) {
                abstractC0354e1.addFlags(2);
                c0398v0.m1384e(size);
            }
        }
        recyclerView.f1886l0 = true;
    }

    /* renamed from: d */
    public void m1274d(int i7, int i8) {
        RecyclerView recyclerView = this.f1984a;
        int iM854H = recyclerView.f1875g.m854H();
        for (int i9 = 0; i9 < iM854H; i9++) {
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(recyclerView.f1875g.m853G(i9));
            if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.shouldIgnore() && abstractC0354e1M1138J.mPosition >= i7) {
                abstractC0354e1M1138J.offsetPosition(i8, false);
                recyclerView.f1878h0.f1955f = true;
            }
        }
        ArrayList arrayList = recyclerView.f1869d.f2175c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList.get(i10);
            if (abstractC0354e1 != null && abstractC0354e1.mPosition >= i7) {
                abstractC0354e1.offsetPosition(i8, true);
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1884k0 = true;
    }

    /* renamed from: e */
    public void m1275e(int i7, int i8) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        RecyclerView recyclerView = this.f1984a;
        int iM854H = recyclerView.f1875g.m854H();
        int i16 = -1;
        if (i7 < i8) {
            i10 = i7;
            i9 = i8;
            i11 = -1;
        } else {
            i9 = i7;
            i10 = i8;
            i11 = 1;
        }
        for (int i17 = 0; i17 < iM854H; i17++) {
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(recyclerView.f1875g.m853G(i17));
            if (abstractC0354e1M1138J != null && (i15 = abstractC0354e1M1138J.mPosition) >= i10 && i15 <= i9) {
                if (i15 == i7) {
                    abstractC0354e1M1138J.offsetPosition(i8 - i7, false);
                } else {
                    abstractC0354e1M1138J.offsetPosition(i11, false);
                }
                recyclerView.f1878h0.f1955f = true;
            }
        }
        ArrayList arrayList = recyclerView.f1869d.f2175c;
        if (i7 < i8) {
            i13 = i7;
            i12 = i8;
        } else {
            i12 = i7;
            i13 = i8;
            i16 = 1;
        }
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList.get(i18);
            if (abstractC0354e1 != null && (i14 = abstractC0354e1.mPosition) >= i13 && i14 <= i12) {
                if (i14 == i7) {
                    abstractC0354e1.offsetPosition(i8 - i7, false);
                } else {
                    abstractC0354e1.offsetPosition(i16, false);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.f1884k0 = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m1276f(androidx.recyclerview.widget.AbstractC0354e1 r9, androidx.recyclerview.widget.C0371k0 r10, androidx.recyclerview.widget.C0371k0 r11) {
        /*
            r8 = this;
            androidx.recyclerview.widget.RecyclerView r0 = r8.f1984a
            r0.getClass()
            r1 = 0
            r9.setIsRecyclable(r1)
            androidx.recyclerview.widget.l0 r1 = r0.f1854M
            r2 = r1
            androidx.recyclerview.widget.j r2 = (androidx.recyclerview.widget.C0367j) r2
            if (r10 == 0) goto L20
            r2.getClass()
            int r4 = r10.f2037a
            int r6 = r11.f2037a
            if (r4 != r6) goto L22
            int r1 = r10.f2038b
            int r3 = r11.f2038b
            if (r1 == r3) goto L20
            goto L22
        L20:
            r3 = r9
            goto L2c
        L22:
            int r5 = r10.f2038b
            int r7 = r11.f2038b
            r3 = r9
            boolean r9 = r2.m1306g(r3, r4, r5, r6, r7)
            goto L3b
        L2c:
            r2.m1310l(r3)
            android.view.View r9 = r3.itemView
            r10 = 0
            r9.setAlpha(r10)
            java.util.ArrayList r9 = r2.f2024i
            r9.add(r3)
            r9 = 1
        L3b:
            if (r9 == 0) goto L40
            r0.m1161T()
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0353e0.m1276f(androidx.recyclerview.widget.e1, androidx.recyclerview.widget.k0, androidx.recyclerview.widget.k0):void");
    }

    /* renamed from: g */
    public void m1277g(AbstractC0354e1 abstractC0354e1, C0371k0 c0371k0, C0371k0 c0371k02) {
        boolean zM1306g;
        RecyclerView recyclerView = this.f1984a;
        recyclerView.f1869d.m1389j(abstractC0354e1);
        recyclerView.m1173f(abstractC0354e1);
        abstractC0354e1.setIsRecyclable(false);
        C0367j c0367j = (C0367j) recyclerView.f1854M;
        c0367j.getClass();
        int i7 = c0371k0.f2037a;
        int i8 = c0371k0.f2038b;
        View view = abstractC0354e1.itemView;
        int left = c0371k02 == null ? view.getLeft() : c0371k02.f2037a;
        int top = c0371k02 == null ? view.getTop() : c0371k02.f2038b;
        if (abstractC0354e1.isRemoved() || (i7 == left && i8 == top)) {
            c0367j.m1310l(abstractC0354e1);
            c0367j.f2023h.add(abstractC0354e1);
            zM1306g = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zM1306g = c0367j.m1306g(abstractC0354e1, i7, i8, left, top);
        }
        if (zM1306g) {
            recyclerView.m1161T();
        }
    }

    /* renamed from: h */
    public void m1278h(int i7) {
        RecyclerView recyclerView = this.f1984a;
        View childAt = recyclerView.getChildAt(i7);
        if (childAt != null) {
            recyclerView.m1182o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i7);
    }
}

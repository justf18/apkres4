package p160u4;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import p080k.C1159o;
import p080k.InterfaceC1170z;
import p080k.MenuC1157m;
import p080k.SubMenuC1150f0;
import p130q3.AbstractC1718n;
import p130q3.C1705a;
import p138r4.C1791w;
import p191z3.C2304a;
import p191z3.C2305b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u4.f */
/* loaded from: classes.dex */
public final class C2012f implements InterfaceC1170z {

    /* renamed from: c */
    public NavigationBarMenuView f8006c;

    /* renamed from: d */
    public boolean f8007d;

    /* renamed from: e */
    public int f8008e;

    @Override // p080k.InterfaceC1170z
    /* renamed from: c */
    public final boolean mo3021c(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: d */
    public final boolean mo2996d(SubMenuC1150f0 subMenuC1150f0) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: f */
    public final boolean mo3022f(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: g */
    public final void mo2997g(Parcelable parcelable) {
        if (parcelable instanceof C2011e) {
            NavigationBarMenuView navigationBarMenuView = this.f8006c;
            C2011e c2011e = (C2011e) parcelable;
            int i7 = c2011e.f8004c;
            int size = navigationBarMenuView.f3620G.f6003f.size();
            int i8 = 0;
            while (true) {
                if (i8 >= size) {
                    break;
                }
                MenuItem item = navigationBarMenuView.f3620G.getItem(i8);
                if (i7 == item.getItemId()) {
                    navigationBarMenuView.f3627i = i7;
                    navigationBarMenuView.f3628j = i8;
                    item.setChecked(true);
                    break;
                }
                i8++;
            }
            Context context = this.f8006c.getContext();
            C1791w c1791w = c2011e.f8005d;
            SparseArray sparseArray = new SparseArray(c1791w.size());
            for (int i9 = 0; i9 < c1791w.size(); i9++) {
                int iKeyAt = c1791w.keyAt(i9);
                C2305b c2305b = (C2305b) c1791w.valueAt(i9);
                sparseArray.put(iKeyAt, c2305b != null ? new C2304a(context, c2305b) : null);
            }
            NavigationBarMenuView navigationBarMenuView2 = this.f8006c;
            SparseArray sparseArray2 = navigationBarMenuView2.f3639u;
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                int iKeyAt2 = sparseArray.keyAt(i10);
                if (sparseArray2.indexOfKey(iKeyAt2) < 0) {
                    sparseArray2.append(iKeyAt2, (C2304a) sparseArray.get(iKeyAt2));
                }
            }
            NavigationBarItemView[] navigationBarItemViewArr = navigationBarMenuView2.f3626h;
            if (navigationBarItemViewArr != null) {
                for (NavigationBarItemView navigationBarItemView : navigationBarItemViewArr) {
                    C2304a c2304a = (C2304a) sparseArray2.get(navigationBarItemView.getId());
                    if (c2304a != null) {
                        navigationBarItemView.setBadge(c2304a);
                    }
                }
            }
        }
    }

    @Override // p080k.InterfaceC1170z
    public final int getId() {
        return this.f8008e;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        C1705a c1705a;
        if (this.f8007d) {
            return;
        }
        if (z6) {
            this.f8006c.m1989a();
            return;
        }
        NavigationBarMenuView navigationBarMenuView = this.f8006c;
        MenuC1157m menuC1157m = navigationBarMenuView.f3620G;
        if (menuC1157m == null || navigationBarMenuView.f3626h == null) {
            return;
        }
        int size = menuC1157m.f6003f.size();
        if (size != navigationBarMenuView.f3626h.length) {
            navigationBarMenuView.m1989a();
            return;
        }
        int i7 = navigationBarMenuView.f3627i;
        for (int i8 = 0; i8 < size; i8++) {
            MenuItem item = navigationBarMenuView.f3620G.getItem(i8);
            if (item.isChecked()) {
                navigationBarMenuView.f3627i = item.getItemId();
                navigationBarMenuView.f3628j = i8;
            }
        }
        if (i7 != navigationBarMenuView.f3627i && (c1705a = navigationBarMenuView.f3621c) != null) {
            AbstractC1718n.m4015a(navigationBarMenuView, c1705a);
        }
        boolean zM1988f = NavigationBarMenuView.m1988f(navigationBarMenuView.f3625g, navigationBarMenuView.f3620G.m3032l().size());
        for (int i9 = 0; i9 < size; i9++) {
            navigationBarMenuView.f3619F.f8007d = true;
            navigationBarMenuView.f3626h[i9].setLabelVisibilityMode(navigationBarMenuView.f3625g);
            navigationBarMenuView.f3626h[i9].setShifting(zM1988f);
            navigationBarMenuView.f3626h[i9].mo183b((C1159o) navigationBarMenuView.f3620G.getItem(i9));
            navigationBarMenuView.f3619F.f8007d = false;
        }
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: k */
    public final void mo3023k(Context context, MenuC1157m menuC1157m) {
        this.f8006c.f3620G = menuC1157m;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: l */
    public final boolean mo3000l() {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: m */
    public final Parcelable mo3001m() {
        C2011e c2011e = new C2011e();
        c2011e.f8004c = this.f8006c.getSelectedItemId();
        SparseArray<C2304a> badgeDrawables = this.f8006c.getBadgeDrawables();
        C1791w c1791w = new C1791w();
        for (int i7 = 0; i7 < badgeDrawables.size(); i7++) {
            int iKeyAt = badgeDrawables.keyAt(i7);
            C2304a c2304aValueAt = badgeDrawables.valueAt(i7);
            c1791w.put(iKeyAt, c2304aValueAt != null ? c2304aValueAt.f9378g.f9417a : null);
        }
        c2011e.f8005d = c1791w;
        return c2011e;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
    }
}

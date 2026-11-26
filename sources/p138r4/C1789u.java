package p138r4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import com.google.android.material.internal.NavigationMenuView;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import p080k.C1159o;
import p080k.InterfaceC1170z;
import p080k.MenuC1157m;
import p080k.SubMenuC1150f0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r4.u */
/* loaded from: classes.dex */
public final class C1789u implements InterfaceC1170z {

    /* renamed from: A */
    public int f7650A;

    /* renamed from: B */
    public int f7651B;

    /* renamed from: C */
    public int f7652C;

    /* renamed from: c */
    public NavigationMenuView f7655c;

    /* renamed from: d */
    public LinearLayout f7656d;

    /* renamed from: e */
    public MenuC1157m f7657e;

    /* renamed from: f */
    public int f7658f;

    /* renamed from: g */
    public C1781m f7659g;

    /* renamed from: h */
    public LayoutInflater f7660h;

    /* renamed from: j */
    public ColorStateList f7662j;

    /* renamed from: m */
    public ColorStateList f7665m;

    /* renamed from: n */
    public ColorStateList f7666n;

    /* renamed from: o */
    public Drawable f7667o;

    /* renamed from: p */
    public RippleDrawable f7668p;

    /* renamed from: q */
    public int f7669q;

    /* renamed from: r */
    public int f7670r;

    /* renamed from: s */
    public int f7671s;

    /* renamed from: t */
    public int f7672t;

    /* renamed from: u */
    public int f7673u;

    /* renamed from: v */
    public int f7674v;

    /* renamed from: w */
    public int f7675w;

    /* renamed from: x */
    public int f7676x;

    /* renamed from: y */
    public boolean f7677y;

    /* renamed from: i */
    public int f7661i = 0;

    /* renamed from: k */
    public int f7663k = 0;

    /* renamed from: l */
    public boolean f7664l = true;

    /* renamed from: z */
    public boolean f7678z = true;

    /* renamed from: D */
    public int f7653D = -1;

    /* renamed from: E */
    public final ViewOnClickListenerC0588l f7654E = new ViewOnClickListenerC0588l(4, this);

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
        C1159o c1159o;
        View actionView;
        C1791w c1791w;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f7655c.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                C1781m c1781m = this.f7659g;
                ArrayList arrayList = c1781m.f7641a;
                int i7 = bundle2.getInt("android:menu:checked", 0);
                if (i7 != 0) {
                    c1781m.f7643c = true;
                    int size = arrayList.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= size) {
                            break;
                        }
                        InterfaceC1783o interfaceC1783o = (InterfaceC1783o) arrayList.get(i8);
                        if (interfaceC1783o instanceof C1785q) {
                            C1159o c1159o2 = ((C1785q) interfaceC1783o).f7647a;
                            if (c1159o2.f6028a == i7) {
                                c1781m.m4098b(c1159o2);
                                break;
                            }
                        }
                        i8++;
                    }
                    c1781m.f7643c = false;
                    c1781m.m4097a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i9 = 0; i9 < size2; i9++) {
                        InterfaceC1783o interfaceC1783o2 = (InterfaceC1783o) arrayList.get(i9);
                        if ((interfaceC1783o2 instanceof C1785q) && (actionView = (c1159o = ((C1785q) interfaceC1783o2).f7647a).getActionView()) != null && (c1791w = (C1791w) sparseParcelableArray2.get(c1159o.f6028a)) != null) {
                            actionView.restoreHierarchyState(c1791w);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f7656d.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // p080k.InterfaceC1170z
    public final int getId() {
        return this.f7658f;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        C1781m c1781m = this.f7659g;
        if (c1781m != null) {
            c1781m.m4097a();
            c1781m.notifyDataSetChanged();
        }
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: k */
    public final void mo3023k(Context context, MenuC1157m menuC1157m) {
        this.f7660h = LayoutInflater.from(context);
        this.f7657e = menuC1157m;
        this.f7652C = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: l */
    public final boolean mo3000l() {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: m */
    public final Parcelable mo3001m() {
        Bundle bundle = new Bundle();
        if (this.f7655c != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f7655c.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        C1781m c1781m = this.f7659g;
        if (c1781m != null) {
            ArrayList arrayList = c1781m.f7641a;
            Bundle bundle2 = new Bundle();
            C1159o c1159o = c1781m.f7642b;
            if (c1159o != null) {
                bundle2.putInt("android:menu:checked", c1159o.f6028a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                InterfaceC1783o interfaceC1783o = (InterfaceC1783o) arrayList.get(i7);
                if (interfaceC1783o instanceof C1785q) {
                    C1159o c1159o2 = ((C1785q) interfaceC1783o).f7647a;
                    View actionView = c1159o2 != null ? c1159o2.getActionView() : null;
                    if (actionView != null) {
                        C1791w c1791w = new C1791w();
                        actionView.saveHierarchyState(c1791w);
                        sparseArray2.put(c1159o2.f6028a, c1791w);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f7656d != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.f7656d.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
    }
}

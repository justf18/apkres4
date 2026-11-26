package p080k;

import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import p025d0.C0683m;
import p040f.C0765d;
import p040f.DialogC0773h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.i */
/* loaded from: classes.dex */
public final class C1153i implements InterfaceC1170z, AdapterView.OnItemClickListener {

    /* renamed from: c */
    public Context f5985c;

    /* renamed from: d */
    public LayoutInflater f5986d;

    /* renamed from: e */
    public MenuC1157m f5987e;

    /* renamed from: f */
    public ExpandedMenuView f5988f;

    /* renamed from: g */
    public InterfaceC1169y f5989g;

    /* renamed from: h */
    public C1152h f5990h;

    public C1153i(ContextWrapper contextWrapper) {
        this.f5985c = contextWrapper;
        this.f5986d = LayoutInflater.from(contextWrapper);
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
        InterfaceC1169y interfaceC1169y = this.f5989g;
        if (interfaceC1169y != null) {
            interfaceC1169y.mo75a(menuC1157m, z6);
        }
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: c */
    public final boolean mo3021c(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: d */
    public final boolean mo2996d(SubMenuC1150f0 subMenuC1150f0) {
        boolean zHasVisibleItems = subMenuC1150f0.hasVisibleItems();
        Context context = subMenuC1150f0.f5998a;
        if (!zHasVisibleItems) {
            return false;
        }
        DialogInterfaceOnKeyListenerC1158n dialogInterfaceOnKeyListenerC1158n = new DialogInterfaceOnKeyListenerC1158n();
        dialogInterfaceOnKeyListenerC1158n.f6022c = subMenuC1150f0;
        C0683m c0683m = new C0683m(context);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        C1153i c1153i = new C1153i(c0765d.f4840a);
        dialogInterfaceOnKeyListenerC1158n.f6024e = c1153i;
        c1153i.f5989g = dialogInterfaceOnKeyListenerC1158n;
        subMenuC1150f0.m3027b(c1153i, context);
        C1153i c1153i2 = dialogInterfaceOnKeyListenerC1158n.f6024e;
        if (c1153i2.f5990h == null) {
            c1153i2.f5990h = new C1152h(c1153i2);
        }
        c0765d.f4853n = c1153i2.f5990h;
        c0765d.f4854o = dialogInterfaceOnKeyListenerC1158n;
        View view = subMenuC1150f0.f6012o;
        if (view != null) {
            c0765d.f4845f = view;
        } else {
            c0765d.f4843d = subMenuC1150f0.f6011n;
            c0765d.f4844e = subMenuC1150f0.f6010m;
        }
        c0765d.f4852m = dialogInterfaceOnKeyListenerC1158n;
        DialogC0773h dialogC0773hM2192b = c0683m.m2192b();
        dialogInterfaceOnKeyListenerC1158n.f6023d = dialogC0773hM2192b;
        dialogC0773hM2192b.setOnDismissListener(dialogInterfaceOnKeyListenerC1158n);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC1158n.f6023d.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC1158n.f6023d.show();
        InterfaceC1169y interfaceC1169y = this.f5989g;
        if (interfaceC1169y == null) {
            return true;
        }
        interfaceC1169y.mo82j(subMenuC1150f0);
        return true;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: f */
    public final boolean mo3022f(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: g */
    public final void mo2997g(Parcelable parcelable) {
        SparseArray<Parcelable> sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f5988f.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // p080k.InterfaceC1170z
    public final int getId() {
        return 0;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: i */
    public final void mo2998i(InterfaceC1169y interfaceC1169y) {
        throw null;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        C1152h c1152h = this.f5990h;
        if (c1152h != null) {
            c1152h.notifyDataSetChanged();
        }
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: k */
    public final void mo3023k(Context context, MenuC1157m menuC1157m) {
        if (this.f5985c != null) {
            this.f5985c = context;
            if (this.f5986d == null) {
                this.f5986d = LayoutInflater.from(context);
            }
        }
        this.f5987e = menuC1157m;
        C1152h c1152h = this.f5990h;
        if (c1152h != null) {
            c1152h.notifyDataSetChanged();
        }
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: l */
    public final boolean mo3000l() {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: m */
    public final Parcelable mo3001m() {
        if (this.f5988f == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f5988f;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        this.f5987e.m3034q(this.f5990h.getItem(i7), this, 0);
    }
}

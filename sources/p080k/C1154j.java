package p080k;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.j */
/* loaded from: classes.dex */
public final class C1154j extends BaseAdapter {

    /* renamed from: c */
    public final MenuC1157m f5991c;

    /* renamed from: d */
    public int f5992d = -1;

    /* renamed from: e */
    public boolean f5993e;

    /* renamed from: f */
    public final boolean f5994f;

    /* renamed from: g */
    public final LayoutInflater f5995g;

    /* renamed from: h */
    public final int f5996h;

    public C1154j(MenuC1157m menuC1157m, LayoutInflater layoutInflater, boolean z6, int i7) {
        this.f5994f = z6;
        this.f5995g = layoutInflater;
        this.f5991c = menuC1157m;
        this.f5996h = i7;
        m3024a();
    }

    /* renamed from: a */
    public final void m3024a() {
        MenuC1157m menuC1157m = this.f5991c;
        C1159o c1159o = menuC1157m.f6019v;
        if (c1159o != null) {
            menuC1157m.m3031i();
            ArrayList arrayList = menuC1157m.f6007j;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (((C1159o) arrayList.get(i7)) == c1159o) {
                    this.f5992d = i7;
                    return;
                }
            }
        }
        this.f5992d = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1159o getItem(int i7) {
        ArrayList arrayListM3032l;
        boolean z6 = this.f5994f;
        MenuC1157m menuC1157m = this.f5991c;
        if (z6) {
            menuC1157m.m3031i();
            arrayListM3032l = menuC1157m.f6007j;
        } else {
            arrayListM3032l = menuC1157m.m3032l();
        }
        int i8 = this.f5992d;
        if (i8 >= 0 && i7 >= i8) {
            i7++;
        }
        return (C1159o) arrayListM3032l.get(i7);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM3032l;
        boolean z6 = this.f5994f;
        MenuC1157m menuC1157m = this.f5991c;
        if (z6) {
            menuC1157m.m3031i();
            arrayListM3032l = menuC1157m.f6007j;
        } else {
            arrayListM3032l = menuC1157m.m3032l();
        }
        return this.f5992d < 0 ? arrayListM3032l.size() : arrayListM3032l.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        boolean z6 = false;
        if (view == null) {
            view = this.f5995g.inflate(this.f5996h, viewGroup, false);
        }
        int i8 = getItem(i7).f6029b;
        int i9 = i7 - 1;
        int i10 = i9 >= 0 ? getItem(i9).f6029b : i8;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f5991c.mo3015m() && i8 != i10) {
            z6 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z6);
        InterfaceC1140a0 interfaceC1140a0 = (InterfaceC1140a0) view;
        if (this.f5993e) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC1140a0.mo183b(getItem(i7));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m3024a();
        super.notifyDataSetChanged();
    }
}

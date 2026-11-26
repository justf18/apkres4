package p080k;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.sekolah.cbt.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.h */
/* loaded from: classes.dex */
public final class C1152h extends BaseAdapter {

    /* renamed from: c */
    public int f5983c = -1;

    /* renamed from: d */
    public final /* synthetic */ C1153i f5984d;

    public C1152h(C1153i c1153i) {
        this.f5984d = c1153i;
        m3019a();
    }

    /* renamed from: a */
    public final void m3019a() {
        MenuC1157m menuC1157m = this.f5984d.f5987e;
        C1159o c1159o = menuC1157m.f6019v;
        if (c1159o != null) {
            menuC1157m.m3031i();
            ArrayList arrayList = menuC1157m.f6007j;
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                if (((C1159o) arrayList.get(i7)) == c1159o) {
                    this.f5983c = i7;
                    return;
                }
            }
        }
        this.f5983c = -1;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C1159o getItem(int i7) {
        C1153i c1153i = this.f5984d;
        MenuC1157m menuC1157m = c1153i.f5987e;
        menuC1157m.m3031i();
        ArrayList arrayList = menuC1157m.f6007j;
        c1153i.getClass();
        int i8 = this.f5983c;
        if (i8 >= 0 && i7 >= i8) {
            i7++;
        }
        return (C1159o) arrayList.get(i7);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C1153i c1153i = this.f5984d;
        MenuC1157m menuC1157m = c1153i.f5987e;
        menuC1157m.m3031i();
        int size = menuC1157m.f6007j.size();
        c1153i.getClass();
        return this.f5983c < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f5984d.f5986d.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC1140a0) view).mo183b(getItem(i7));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m3019a();
        super.notifyDataSetChanged();
    }
}

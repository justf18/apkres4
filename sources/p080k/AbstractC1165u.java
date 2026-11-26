package p080k;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.u */
/* loaded from: classes.dex */
public abstract class AbstractC1165u implements InterfaceC1146d0, InterfaceC1170z, AdapterView.OnItemClickListener {

    /* renamed from: c */
    public Rect f6063c;

    /* renamed from: o */
    public static int m3052o(ListAdapter listAdapter, Context context, int i7) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i8 = 0;
        int i9 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i10 = 0; i10 < count; i10++) {
            int itemViewType = listAdapter.getItemViewType(i10);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i10, view, frameLayout);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i7) {
                return i7;
            }
            if (measuredWidth > i8) {
                i8 = measuredWidth;
            }
        }
        return i8;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: c */
    public final boolean mo3021c(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: f */
    public final boolean mo3022f(C1159o c1159o) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    public final int getId() {
        return 0;
    }

    /* renamed from: n */
    public abstract void mo3002n(MenuC1157m menuC1157m);

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i7, long j7) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (C1154j) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C1154j) listAdapter).f5991c.m3034q((MenuItem) listAdapter.getItem(i7), this, !(this instanceof ViewOnKeyListenerC1151g) ? 0 : 4);
    }

    /* renamed from: p */
    public abstract void mo3003p(View view);

    /* renamed from: q */
    public abstract void mo3004q(boolean z6);

    /* renamed from: r */
    public abstract void mo3005r(int i7);

    /* renamed from: s */
    public abstract void mo3006s(int i7);

    /* renamed from: t */
    public abstract void mo3007t(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: u */
    public abstract void mo3008u(boolean z6);

    /* renamed from: v */
    public abstract void mo3009v(int i7);

    @Override // p080k.InterfaceC1170z
    /* renamed from: k */
    public final void mo3023k(Context context, MenuC1157m menuC1157m) {
    }
}

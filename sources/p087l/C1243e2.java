package p087l;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;
import p001a0.C0001a;
import p080k.C1154j;
import p080k.C1159o;
import p080k.MenuC1157m;
import p087l.AbstractC1238d2;
import p087l.InterfaceC1223a2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.e2 */
/* loaded from: classes.dex */
public final class C1243e2 extends C1340z1 implements InterfaceC1223a2 {

    /* renamed from: F */
    public static final Method f6235F;

    /* renamed from: E */
    public C0001a f6236E;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f6235F = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // p087l.InterfaceC1223a2
    /* renamed from: c */
    public final void mo76c(MenuC1157m menuC1157m, C1159o c1159o) {
        C0001a c0001a = this.f6236E;
        if (c0001a != null) {
            c0001a.mo76c(menuC1157m, c1159o);
        }
    }

    @Override // p087l.InterfaceC1223a2
    /* renamed from: f */
    public final void mo79f(MenuC1157m menuC1157m, MenuItem menuItem) {
        C0001a c0001a = this.f6236E;
        if (c0001a != null) {
            c0001a.mo79f(menuC1157m, menuItem);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView, l.n1] */
    @Override // p087l.C1340z1
    /* renamed from: q */
    public final C1287n1 mo3155q(final Context context, final boolean z6) {
        ?? r02 = new C1287n1(context, z6) { // from class: androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView

            /* renamed from: o */
            public final int f392o;

            /* renamed from: p */
            public final int f393p;

            /* renamed from: q */
            public InterfaceC1223a2 f394q;

            /* renamed from: r */
            public C1159o f395r;

            {
                super(context, z6);
                if (1 == AbstractC1238d2.m3150a(context.getResources().getConfiguration())) {
                    this.f392o = 21;
                    this.f393p = 22;
                } else {
                    this.f392o = 22;
                    this.f393p = 21;
                }
            }

            @Override // p087l.C1287n1, android.view.View
            public final boolean onHoverEvent(MotionEvent motionEvent) {
                C1154j c1154j;
                int headersCount;
                int iPointToPosition;
                int i7;
                if (this.f394q != null) {
                    ListAdapter adapter = getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        c1154j = (C1154j) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        c1154j = (C1154j) adapter;
                        headersCount = 0;
                    }
                    C1159o c1159oM3025b = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i7 = iPointToPosition - headersCount) < 0 || i7 >= c1154j.getCount()) ? null : c1154j.m3025b(i7);
                    C1159o c1159o = this.f395r;
                    if (c1159o != c1159oM3025b) {
                        MenuC1157m menuC1157m = c1154j.f5991c;
                        if (c1159o != null) {
                            this.f394q.mo79f(menuC1157m, c1159o);
                        }
                        this.f395r = c1159oM3025b;
                        if (c1159oM3025b != null) {
                            this.f394q.mo76c(menuC1157m, c1159oM3025b);
                        }
                    }
                }
                return super.onHoverEvent(motionEvent);
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
            public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
                ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
                if (listMenuItemView != null && i7 == this.f392o) {
                    if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                        performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                    }
                    return true;
                }
                if (listMenuItemView == null || i7 != this.f393p) {
                    return super.onKeyDown(i7, keyEvent);
                }
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (C1154j) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C1154j) adapter).f5991c.m3028c(false);
                return true;
            }

            public void setHoverListener(InterfaceC1223a2 interfaceC1223a2) {
                this.f394q = interfaceC1223a2;
            }

            @Override // p087l.C1287n1, android.widget.AbsListView
            public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
                super.setSelector(drawable);
            }
        };
        r02.setHoverListener(this);
        return r02;
    }
}

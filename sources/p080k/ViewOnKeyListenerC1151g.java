package p080k;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.sekolah.cbt.R;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p062h5.ViewOnAttachStateChangeListenerC0953m;
import p087l.AbstractC1228b2;
import p087l.C1243e2;
import p087l.C1287n1;
import p087l.C1334y;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.g */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1151g extends AbstractC1165u implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: A */
    public PopupWindow.OnDismissListener f5958A;

    /* renamed from: B */
    public boolean f5959B;

    /* renamed from: d */
    public final Context f5960d;

    /* renamed from: e */
    public final int f5961e;

    /* renamed from: f */
    public final int f5962f;

    /* renamed from: g */
    public final boolean f5963g;

    /* renamed from: h */
    public final Handler f5964h;

    /* renamed from: p */
    public View f5972p;

    /* renamed from: q */
    public View f5973q;

    /* renamed from: r */
    public int f5974r;

    /* renamed from: s */
    public boolean f5975s;

    /* renamed from: t */
    public boolean f5976t;

    /* renamed from: u */
    public int f5977u;

    /* renamed from: v */
    public int f5978v;

    /* renamed from: x */
    public boolean f5980x;

    /* renamed from: y */
    public InterfaceC1169y f5981y;

    /* renamed from: z */
    public ViewTreeObserver f5982z;

    /* renamed from: i */
    public final ArrayList f5965i = new ArrayList();

    /* renamed from: j */
    public final ArrayList f5966j = new ArrayList();

    /* renamed from: k */
    public final ViewTreeObserverOnGlobalLayoutListenerC1145d f5967k = new ViewTreeObserverOnGlobalLayoutListenerC1145d(0, this);

    /* renamed from: l */
    public final ViewOnAttachStateChangeListenerC0953m f5968l = new ViewOnAttachStateChangeListenerC0953m(1, this);

    /* renamed from: m */
    public final C0001a f5969m = new C0001a(16, this);

    /* renamed from: n */
    public int f5970n = 0;

    /* renamed from: o */
    public int f5971o = 0;

    /* renamed from: w */
    public boolean f5979w = false;

    public ViewOnKeyListenerC1151g(Context context, View view, int i7, boolean z6) {
        this.f5960d = context;
        this.f5972p = view;
        this.f5962f = i7;
        this.f5963g = z6;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        this.f5974r = AbstractC1893i0.m4298d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f5961e = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f5964h = new Handler();
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
        ArrayList arrayList = this.f5966j;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                i7 = -1;
                break;
            } else if (menuC1157m == ((C1149f) arrayList.get(i7)).f5954b) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 < 0) {
            return;
        }
        int i8 = i7 + 1;
        if (i8 < arrayList.size()) {
            ((C1149f) arrayList.get(i8)).f5954b.m3028c(false);
        }
        C1149f c1149f = (C1149f) arrayList.remove(i7);
        MenuC1157m menuC1157m2 = c1149f.f5954b;
        C1243e2 c1243e2 = c1149f.f5953a;
        C1334y c1334y = c1243e2.f6494B;
        menuC1157m2.m3035r(this);
        if (this.f5959B) {
            AbstractC1228b2.m3147b(c1334y, null);
            c1334y.setAnimationStyle(0);
        }
        c1243e2.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f5974r = ((C1149f) arrayList.get(size2 - 1)).f5955c;
        } else {
            View view = this.f5972p;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            this.f5974r = AbstractC1893i0.m4298d(view) == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z6) {
                ((C1149f) arrayList.get(0)).f5954b.m3028c(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC1169y interfaceC1169y = this.f5981y;
        if (interfaceC1169y != null) {
            interfaceC1169y.mo75a(menuC1157m, true);
        }
        ViewTreeObserver viewTreeObserver = this.f5982z;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f5982z.removeGlobalOnLayoutListener(this.f5967k);
            }
            this.f5982z = null;
        }
        this.f5973q.removeOnAttachStateChangeListener(this.f5968l);
        this.f5958A.onDismiss();
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: b */
    public final boolean mo2992b() {
        ArrayList arrayList = this.f5966j;
        return arrayList.size() > 0 && ((C1149f) arrayList.get(0)).f5953a.f6494B.isShowing();
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: d */
    public final boolean mo2996d(SubMenuC1150f0 subMenuC1150f0) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        ArrayList arrayList = this.f5966j;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C1149f c1149f = (C1149f) obj;
            if (subMenuC1150f0 == c1149f.f5954b) {
                c1149f.f5953a.f6497e.requestFocus();
                return true;
            }
        }
        if (!subMenuC1150f0.hasVisibleItems()) {
            return false;
        }
        mo3002n(subMenuC1150f0);
        InterfaceC1169y interfaceC1169y = this.f5981y;
        if (interfaceC1169y != null) {
            interfaceC1169y.mo82j(subMenuC1150f0);
        }
        return true;
    }

    @Override // p080k.InterfaceC1146d0
    public final void dismiss() {
        ArrayList arrayList = this.f5966j;
        int size = arrayList.size();
        if (size > 0) {
            C1149f[] c1149fArr = (C1149f[]) arrayList.toArray(new C1149f[size]);
            for (int i7 = size - 1; i7 >= 0; i7--) {
                C1149f c1149f = c1149fArr[i7];
                if (c1149f.f5953a.f6494B.isShowing()) {
                    c1149f.f5953a.dismiss();
                }
            }
        }
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: e */
    public final void mo2993e() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (mo2992b()) {
            return;
        }
        ArrayList arrayList = this.f5965i;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            m3018w((MenuC1157m) obj);
        }
        arrayList.clear();
        View view = this.f5972p;
        this.f5973q = view;
        if (view != null) {
            boolean z6 = this.f5982z == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f5982z = viewTreeObserver;
            if (z6) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f5967k);
            }
            this.f5973q.addOnAttachStateChangeListener(this.f5968l);
        }
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: h */
    public final C1287n1 mo2994h() {
        ArrayList arrayList = this.f5966j;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C1149f) arrayList.get(arrayList.size() - 1)).f5953a.f6497e;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: i */
    public final void mo2998i(InterfaceC1169y interfaceC1169y) {
        this.f5981y = interfaceC1169y;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        ArrayList arrayList = this.f5966j;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            ListAdapter adapter = ((C1149f) obj).f5953a.f6497e.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C1154j) adapter).notifyDataSetChanged();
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
        return null;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: n */
    public final void mo3002n(MenuC1157m menuC1157m) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        menuC1157m.m3027b(this, this.f5960d);
        if (mo2992b()) {
            m3018w(menuC1157m);
        } else {
            this.f5965i.add(menuC1157m);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C1149f c1149f;
        ArrayList arrayList = this.f5966j;
        int size = arrayList.size();
        int i7 = 0;
        while (true) {
            if (i7 >= size) {
                c1149f = null;
                break;
            }
            c1149f = (C1149f) arrayList.get(i7);
            if (!c1149f.f5953a.f6494B.isShowing()) {
                break;
            } else {
                i7++;
            }
        }
        if (c1149f != null) {
            c1149f.f5954b.m3028c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i7 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: p */
    public final void mo3003p(View view) {
        if (this.f5972p != view) {
            this.f5972p = view;
            int i7 = this.f5970n;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            this.f5971o = Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(view));
        }
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: q */
    public final void mo3004q(boolean z6) {
        this.f5979w = z6;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: r */
    public final void mo3005r(int i7) {
        if (this.f5970n != i7) {
            this.f5970n = i7;
            View view = this.f5972p;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            this.f5971o = Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(view));
        }
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: s */
    public final void mo3006s(int i7) {
        this.f5975s = true;
        this.f5977u = i7;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: t */
    public final void mo3007t(PopupWindow.OnDismissListener onDismissListener) {
        this.f5958A = onDismissListener;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: u */
    public final void mo3008u(boolean z6) {
        this.f5980x = z6;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: v */
    public final void mo3009v(int i7) {
        this.f5976t = true;
        this.f5978v = i7;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01cd  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3018w(p080k.MenuC1157m r18) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 553
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p080k.ViewOnKeyListenerC1151g.m3018w(k.m):void");
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: g */
    public final void mo2997g(Parcelable parcelable) {
    }
}

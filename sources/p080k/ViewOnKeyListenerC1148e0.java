package p080k;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p062h5.ViewOnAttachStateChangeListenerC0953m;
import p087l.C1243e2;
import p087l.C1287n1;
import p087l.C1334y;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.e0 */
/* loaded from: classes.dex */
public final class ViewOnKeyListenerC1148e0 extends AbstractC1165u implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: d */
    public final Context f5934d;

    /* renamed from: e */
    public final MenuC1157m f5935e;

    /* renamed from: f */
    public final C1154j f5936f;

    /* renamed from: g */
    public final boolean f5937g;

    /* renamed from: h */
    public final int f5938h;

    /* renamed from: i */
    public final int f5939i;

    /* renamed from: j */
    public final C1243e2 f5940j;

    /* renamed from: m */
    public PopupWindow.OnDismissListener f5943m;

    /* renamed from: n */
    public View f5944n;

    /* renamed from: o */
    public View f5945o;

    /* renamed from: p */
    public InterfaceC1169y f5946p;

    /* renamed from: q */
    public ViewTreeObserver f5947q;

    /* renamed from: r */
    public boolean f5948r;

    /* renamed from: s */
    public boolean f5949s;

    /* renamed from: t */
    public int f5950t;

    /* renamed from: v */
    public boolean f5952v;

    /* renamed from: k */
    public final ViewTreeObserverOnGlobalLayoutListenerC1145d f5941k = new ViewTreeObserverOnGlobalLayoutListenerC1145d(1, this);

    /* renamed from: l */
    public final ViewOnAttachStateChangeListenerC0953m f5942l = new ViewOnAttachStateChangeListenerC0953m(2, this);

    /* renamed from: u */
    public int f5951u = 0;

    public ViewOnKeyListenerC1148e0(Context context, MenuC1157m menuC1157m, View view, int i7, boolean z6) {
        this.f5934d = context;
        this.f5935e = menuC1157m;
        this.f5937g = z6;
        this.f5936f = new C1154j(menuC1157m, LayoutInflater.from(context), z6, R.layout.abc_popup_menu_item_layout);
        this.f5939i = i7;
        Resources resources = context.getResources();
        this.f5938h = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f5944n = view;
        this.f5940j = new C1243e2(context, null, i7, 0);
        menuC1157m.m3027b(this, context);
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
        if (menuC1157m != this.f5935e) {
            return;
        }
        dismiss();
        InterfaceC1169y interfaceC1169y = this.f5946p;
        if (interfaceC1169y != null) {
            interfaceC1169y.mo75a(menuC1157m, z6);
        }
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: b */
    public final boolean mo2992b() {
        return !this.f5948r && this.f5940j.f6494B.isShowing();
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: d */
    public final boolean mo2996d(SubMenuC1150f0 subMenuC1150f0) {
        boolean z6;
        if (subMenuC1150f0.hasVisibleItems()) {
            C1168x c1168x = new C1168x(this.f5934d, subMenuC1150f0, this.f5945o, this.f5937g, this.f5939i, 0);
            InterfaceC1169y interfaceC1169y = this.f5946p;
            c1168x.f6072h = interfaceC1169y;
            AbstractC1165u abstractC1165u = c1168x.f6073i;
            if (abstractC1165u != null) {
                abstractC1165u.mo2998i(interfaceC1169y);
            }
            int size = subMenuC1150f0.f6003f.size();
            int i7 = 0;
            while (true) {
                if (i7 >= size) {
                    z6 = false;
                    break;
                }
                MenuItem item = subMenuC1150f0.getItem(i7);
                if (item.isVisible() && item.getIcon() != null) {
                    z6 = true;
                    break;
                }
                i7++;
            }
            c1168x.f6071g = z6;
            AbstractC1165u abstractC1165u2 = c1168x.f6073i;
            if (abstractC1165u2 != null) {
                abstractC1165u2.mo3004q(z6);
            }
            c1168x.f6074j = this.f5943m;
            this.f5943m = null;
            this.f5935e.m3028c(false);
            C1243e2 c1243e2 = this.f5940j;
            int width = c1243e2.f6500h;
            int iM3283n = c1243e2.m3283n();
            int i8 = this.f5951u;
            View view = this.f5944n;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if ((Gravity.getAbsoluteGravity(i8, AbstractC1893i0.m4298d(view)) & 7) == 5) {
                width += this.f5944n.getWidth();
            }
            if (!c1168x.m3055b()) {
                if (c1168x.f6069e != null) {
                    c1168x.m3057d(width, iM3283n, true, true);
                }
            }
            InterfaceC1169y interfaceC1169y2 = this.f5946p;
            if (interfaceC1169y2 != null) {
                interfaceC1169y2.mo82j(subMenuC1150f0);
            }
            return true;
        }
        return false;
    }

    @Override // p080k.InterfaceC1146d0
    public final void dismiss() {
        if (mo2992b()) {
            this.f5940j.dismiss();
        }
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: e */
    public final void mo2993e() {
        View view;
        if (mo2992b()) {
            return;
        }
        if (this.f5948r || (view = this.f5944n) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f5945o = view;
        C1243e2 c1243e2 = this.f5940j;
        C1334y c1334y = c1243e2.f6494B;
        C1334y c1334y2 = c1243e2.f6494B;
        c1334y.setOnDismissListener(this);
        c1243e2.f6510r = this;
        c1243e2.f6493A = true;
        c1334y2.setFocusable(true);
        View view2 = this.f5945o;
        boolean z6 = this.f5947q == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f5947q = viewTreeObserver;
        if (z6) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f5941k);
        }
        view2.addOnAttachStateChangeListener(this.f5942l);
        c1243e2.f6509q = view2;
        c1243e2.f6506n = this.f5951u;
        boolean z7 = this.f5949s;
        Context context = this.f5934d;
        C1154j c1154j = this.f5936f;
        if (!z7) {
            this.f5950t = AbstractC1165u.m3052o(c1154j, context, this.f5938h);
            this.f5949s = true;
        }
        c1243e2.m3284r(this.f5950t);
        c1334y2.setInputMethodMode(2);
        Rect rect = this.f6063c;
        c1243e2.f6518z = rect != null ? new Rect(rect) : null;
        c1243e2.mo2993e();
        C1287n1 c1287n1 = c1243e2.f6497e;
        c1287n1.setOnKeyListener(this);
        if (this.f5952v) {
            MenuC1157m menuC1157m = this.f5935e;
            if (menuC1157m.f6010m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1287n1, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC1157m.f6010m);
                }
                frameLayout.setEnabled(false);
                c1287n1.addHeaderView(frameLayout, null, false);
            }
        }
        c1243e2.mo3172p(c1154j);
        c1243e2.mo2993e();
    }

    @Override // p080k.InterfaceC1146d0
    /* renamed from: h */
    public final C1287n1 mo2994h() {
        return this.f5940j.f6497e;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: i */
    public final void mo2998i(InterfaceC1169y interfaceC1169y) {
        this.f5946p = interfaceC1169y;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        this.f5949s = false;
        C1154j c1154j = this.f5936f;
        if (c1154j != null) {
            c1154j.notifyDataSetChanged();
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

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f5948r = true;
        this.f5935e.m3028c(true);
        ViewTreeObserver viewTreeObserver = this.f5947q;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f5947q = this.f5945o.getViewTreeObserver();
            }
            this.f5947q.removeGlobalOnLayoutListener(this.f5941k);
            this.f5947q = null;
        }
        this.f5945o.removeOnAttachStateChangeListener(this.f5942l);
        PopupWindow.OnDismissListener onDismissListener = this.f5943m;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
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
        this.f5944n = view;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: q */
    public final void mo3004q(boolean z6) {
        this.f5936f.f5993e = z6;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: r */
    public final void mo3005r(int i7) {
        this.f5951u = i7;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: s */
    public final void mo3006s(int i7) {
        this.f5940j.f6500h = i7;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: t */
    public final void mo3007t(PopupWindow.OnDismissListener onDismissListener) {
        this.f5943m = onDismissListener;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: u */
    public final void mo3008u(boolean z6) {
        this.f5952v = z6;
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: v */
    public final void mo3009v(int i7) {
        this.f5940j.m3281j(i7);
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: g */
    public final void mo2997g(Parcelable parcelable) {
    }

    @Override // p080k.AbstractC1165u
    /* renamed from: n */
    public final void mo3002n(MenuC1157m menuC1157m) {
    }
}

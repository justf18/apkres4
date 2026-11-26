package p080k;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.x */
/* loaded from: classes.dex */
public class C1168x {

    /* renamed from: a */
    public final Context f6065a;

    /* renamed from: b */
    public final MenuC1157m f6066b;

    /* renamed from: c */
    public final boolean f6067c;

    /* renamed from: d */
    public final int f6068d;

    /* renamed from: e */
    public View f6069e;

    /* renamed from: g */
    public boolean f6071g;

    /* renamed from: h */
    public InterfaceC1169y f6072h;

    /* renamed from: i */
    public AbstractC1165u f6073i;

    /* renamed from: j */
    public PopupWindow.OnDismissListener f6074j;

    /* renamed from: f */
    public int f6070f = 8388611;

    /* renamed from: k */
    public final C1166v f6075k = new C1166v(this);

    public C1168x(Context context, MenuC1157m menuC1157m, View view, boolean z6, int i7, int i8) {
        this.f6065a = context;
        this.f6066b = menuC1157m;
        this.f6069e = view;
        this.f6067c = z6;
        this.f6068d = i7;
    }

    /* renamed from: a */
    public final AbstractC1165u m3054a() {
        AbstractC1165u viewOnKeyListenerC1148e0;
        if (this.f6073i == null) {
            Context context = this.f6065a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            AbstractC1167w.m3053a(defaultDisplay, point);
            if (Math.min(point.x, point.y) >= context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width)) {
                viewOnKeyListenerC1148e0 = new ViewOnKeyListenerC1151g(context, this.f6069e, this.f6068d, this.f6067c);
            } else {
                viewOnKeyListenerC1148e0 = new ViewOnKeyListenerC1148e0(this.f6065a, this.f6066b, this.f6069e, this.f6068d, this.f6067c);
            }
            viewOnKeyListenerC1148e0.mo3002n(this.f6066b);
            viewOnKeyListenerC1148e0.mo3007t(this.f6075k);
            viewOnKeyListenerC1148e0.mo3003p(this.f6069e);
            viewOnKeyListenerC1148e0.mo2998i(this.f6072h);
            viewOnKeyListenerC1148e0.mo3004q(this.f6071g);
            viewOnKeyListenerC1148e0.mo3005r(this.f6070f);
            this.f6073i = viewOnKeyListenerC1148e0;
        }
        return this.f6073i;
    }

    /* renamed from: b */
    public final boolean m3055b() {
        AbstractC1165u abstractC1165u = this.f6073i;
        return abstractC1165u != null && abstractC1165u.mo2992b();
    }

    /* renamed from: c */
    public void mo3056c() {
        this.f6073i = null;
        PopupWindow.OnDismissListener onDismissListener = this.f6074j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* renamed from: d */
    public final void m3057d(int i7, int i8, boolean z6, boolean z7) {
        AbstractC1165u abstractC1165uM3054a = m3054a();
        abstractC1165uM3054a.mo3008u(z7);
        if (z6) {
            int i9 = this.f6070f;
            View view = this.f6069e;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if ((Gravity.getAbsoluteGravity(i9, AbstractC1893i0.m4298d(view)) & 7) == 5) {
                i7 -= this.f6069e.getWidth();
            }
            abstractC1165uM3054a.mo3006s(i7);
            abstractC1165uM3054a.mo3009v(i8);
            int i10 = (int) ((this.f6065a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC1165uM3054a.f6063c = new Rect(i7 - i10, i8 - i10, i7 + i10, i8 + i10);
        }
        abstractC1165uM3054a.mo2993e();
    }
}

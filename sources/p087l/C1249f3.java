package p087l;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import p072j.InterfaceC1086c;
import p080k.C1159o;
import p080k.InterfaceC1170z;
import p080k.MenuC1157m;
import p080k.SubMenuC1150f0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.f3 */
/* loaded from: classes.dex */
public final class C1249f3 implements InterfaceC1170z {

    /* renamed from: c */
    public MenuC1157m f6245c;

    /* renamed from: d */
    public C1159o f6246d;

    /* renamed from: e */
    public final /* synthetic */ Toolbar f6247e;

    public C1249f3(Toolbar toolbar) {
        this.f6247e = toolbar;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: c */
    public final boolean mo3021c(C1159o c1159o) {
        Toolbar toolbar = this.f6247e;
        toolbar.m252c();
        ViewParent parent = toolbar.f523j.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f523j);
            }
            toolbar.addView(toolbar.f523j);
        }
        View actionView = c1159o.getActionView();
        toolbar.f524k = actionView;
        this.f6246d = c1159o;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f524k);
            }
            C1254g3 c1254g3M246h = Toolbar.m246h();
            c1254g3M246h.f6261a = (toolbar.f529p & 112) | 8388611;
            c1254g3M246h.f6262b = 2;
            toolbar.f524k.setLayoutParams(c1254g3M246h);
            toolbar.addView(toolbar.f524k);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C1254g3) childAt.getLayoutParams()).f6262b != 2 && childAt != toolbar.f516c) {
                toolbar.removeViewAt(childCount);
                toolbar.f500G.add(childAt);
            }
        }
        toolbar.requestLayout();
        c1159o.f6027C = true;
        c1159o.f6041n.mo3033p(false);
        KeyEvent.Callback callback = toolbar.f524k;
        if (callback instanceof InterfaceC1086c) {
            ((InterfaceC1086c) callback).onActionViewExpanded();
        }
        toolbar.m268w();
        return true;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: d */
    public final boolean mo2996d(SubMenuC1150f0 subMenuC1150f0) {
        return false;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: f */
    public final boolean mo3022f(C1159o c1159o) {
        Toolbar toolbar = this.f6247e;
        KeyEvent.Callback callback = toolbar.f524k;
        if (callback instanceof InterfaceC1086c) {
            ((InterfaceC1086c) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f524k);
        toolbar.removeView(toolbar.f523j);
        toolbar.f524k = null;
        ArrayList arrayList = toolbar.f500G;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f6246d = null;
        toolbar.requestLayout();
        c1159o.f6027C = false;
        c1159o.f6041n.mo3033p(false);
        toolbar.m268w();
        return true;
    }

    @Override // p080k.InterfaceC1170z
    public final int getId() {
        return 0;
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: j */
    public final void mo2999j(boolean z6) {
        if (this.f6246d != null) {
            MenuC1157m menuC1157m = this.f6245c;
            if (menuC1157m != null) {
                int size = menuC1157m.f6003f.size();
                for (int i7 = 0; i7 < size; i7++) {
                    if (this.f6245c.getItem(i7) == this.f6246d) {
                        return;
                    }
                }
            }
            mo3022f(this.f6246d);
        }
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: k */
    public final void mo3023k(Context context, MenuC1157m menuC1157m) {
        C1159o c1159o;
        MenuC1157m menuC1157m2 = this.f6245c;
        if (menuC1157m2 != null && (c1159o = this.f6246d) != null) {
            menuC1157m2.mo3010d(c1159o);
        }
        this.f6245c = menuC1157m;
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

    @Override // p080k.InterfaceC1170z
    /* renamed from: g */
    public final void mo2997g(Parcelable parcelable) {
    }

    @Override // p080k.InterfaceC1170z
    /* renamed from: a */
    public final void mo2995a(MenuC1157m menuC1157m, boolean z6) {
    }
}

package p040f;

import android.content.Context;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.activity.RunnableC0071k;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p029d4.C0725b;
import p080k.C1159o;
import p087l.C1249f3;
import p087l.C1270k;
import p087l.C1274k3;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.i0 */
/* loaded from: classes.dex */
public final class C0776i0 extends AbstractC0759a {

    /* renamed from: a */
    public final C1274k3 f4905a;

    /* renamed from: b */
    public final Window.Callback f4906b;

    /* renamed from: c */
    public final C0774h0 f4907c;

    /* renamed from: d */
    public boolean f4908d;

    /* renamed from: e */
    public boolean f4909e;

    /* renamed from: f */
    public boolean f4910f;

    /* renamed from: g */
    public final ArrayList f4911g = new ArrayList();

    /* renamed from: h */
    public final RunnableC0071k f4912h = new RunnableC0071k(4, this);

    public C0776i0(Toolbar toolbar, CharSequence charSequence, WindowCallbackC0793u windowCallbackC0793u) {
        C0774h0 c0774h0 = new C0774h0(this);
        C1274k3 c1274k3 = new C1274k3(toolbar, false);
        this.f4905a = c1274k3;
        windowCallbackC0793u.getClass();
        this.f4906b = windowCallbackC0793u;
        c1274k3.f6334k = windowCallbackC0793u;
        toolbar.setOnMenuItemClickListener(c0774h0);
        if (!c1274k3.f6330g) {
            c1274k3.f6331h = charSequence;
            if ((c1274k3.f6325b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (c1274k3.f6330g) {
                    AbstractC1945z0.m4475q(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.f4907c = new C0774h0(this);
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: a */
    public final boolean mo2322a() {
        C1270k c1270k;
        ActionMenuView actionMenuView = this.f4905a.f6324a.f516c;
        return (actionMenuView == null || (c1270k = actionMenuView.f293v) == null || !c1270k.m3188e()) ? false : true;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: b */
    public final boolean mo2323b() {
        C1159o c1159o;
        C1249f3 c1249f3 = this.f4905a.f6324a.f508O;
        if (c1249f3 == null || (c1159o = c1249f3.f6246d) == null) {
            return false;
        }
        if (c1249f3 == null) {
            c1159o = null;
        }
        if (c1159o == null) {
            return true;
        }
        c1159o.collapseActionView();
        return true;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: c */
    public final void mo2324c(boolean z6) {
        if (z6 == this.f4910f) {
            return;
        }
        this.f4910f = z6;
        ArrayList arrayList = this.f4911g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: d */
    public final int mo2325d() {
        return this.f4905a.f6325b;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: e */
    public final Context mo2326e() {
        return this.f4905a.f6324a.getContext();
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: f */
    public final boolean mo2327f() {
        C1274k3 c1274k3 = this.f4905a;
        Toolbar toolbar = c1274k3.f6324a;
        RunnableC0071k runnableC0071k = this.f4912h;
        toolbar.removeCallbacks(runnableC0071k);
        Toolbar toolbar2 = c1274k3.f6324a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4282m(toolbar2, runnableC0071k);
        return true;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: h */
    public final void mo2329h() {
        this.f4905a.f6324a.removeCallbacks(this.f4912h);
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: i */
    public final boolean mo2330i(int i7, KeyEvent keyEvent) {
        Menu menuM2352p = m2352p();
        if (menuM2352p == null) {
            return false;
        }
        menuM2352p.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return menuM2352p.performShortcut(i7, keyEvent, 0);
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: j */
    public final boolean mo2331j(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            mo2332k();
        }
        return true;
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: k */
    public final boolean mo2332k() {
        return this.f4905a.f6324a.m267v();
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: n */
    public final void mo2335n(CharSequence charSequence) {
        C1274k3 c1274k3 = this.f4905a;
        if (c1274k3.f6330g) {
            return;
        }
        Toolbar toolbar = c1274k3.f6324a;
        c1274k3.f6331h = charSequence;
        if ((c1274k3.f6325b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (c1274k3.f6330g) {
                AbstractC1945z0.m4475q(toolbar.getRootView(), charSequence);
            }
        }
    }

    /* renamed from: p */
    public final Menu m2352p() {
        boolean z6 = this.f4909e;
        C1274k3 c1274k3 = this.f4905a;
        if (!z6) {
            c1274k3.f6324a.setMenuCallbacks(new C0725b(this), new C0774h0(this));
            this.f4909e = true;
        }
        return c1274k3.f6324a.getMenu();
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: g */
    public final void mo2328g() {
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: l */
    public final void mo2333l(boolean z6) {
    }

    @Override // p040f.AbstractC0759a
    /* renamed from: m */
    public final void mo2334m(boolean z6) {
    }
}

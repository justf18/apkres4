package androidx.compose.p008ui.platform;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;
import androidx.fragment.app.C0284s0;
import java.util.HashSet;
import p040f.C0795w;
import p040f.LayoutInflaterFactory2C0798z;
import p080k.MenuItemC1164t;
import p106n2.InterfaceMenuItemC1497a;
import p122p2.C1603f;
import p126q.C1673t;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.b */
/* loaded from: classes.dex */
public abstract class AbstractC0109b {

    /* renamed from: a */
    public Object f728a;

    /* renamed from: b */
    public Object f729b;

    public AbstractC0109b(Context context) {
        this.f728a = context;
    }

    /* renamed from: c */
    public void m363c() {
        C0795w c0795w = (C0795w) this.f728a;
        if (c0795w != null) {
            try {
                ((LayoutInflaterFactory2C0798z) this.f729b).f5037m.unregisterReceiver(c0795w);
            } catch (IllegalArgumentException unused) {
            }
            this.f728a = null;
        }
    }

    /* renamed from: d */
    public void m364d() {
        C0284s0 c0284s0 = (C0284s0) this.f728a;
        C1603f c1603f = (C1603f) this.f729b;
        HashSet hashSet = c0284s0.f1698e;
        if (hashSet.remove(c1603f) && hashSet.isEmpty()) {
            c0284s0.m1007b();
        }
    }

    /* renamed from: e */
    public abstract IntentFilter mo365e();

    /* renamed from: f */
    public abstract int[] mo366f(int i7);

    /* renamed from: g */
    public abstract int mo367g();

    /* renamed from: h */
    public MenuItem m368h(MenuItem menuItem) {
        if (!(menuItem instanceof InterfaceMenuItemC1497a)) {
            return menuItem;
        }
        InterfaceMenuItemC1497a interfaceMenuItemC1497a = (InterfaceMenuItemC1497a) menuItem;
        if (((C1673t) this.f729b) == null) {
            this.f729b = new C1673t(0);
        }
        MenuItem menuItem2 = (MenuItem) ((C1673t) this.f729b).get(interfaceMenuItemC1497a);
        if (menuItem2 != null) {
            return menuItem2;
        }
        MenuItemC1164t menuItemC1164t = new MenuItemC1164t((Context) this.f728a, interfaceMenuItemC1497a);
        ((C1673t) this.f729b).put(interfaceMenuItemC1497a, menuItemC1164t);
        return menuItemC1164t;
    }

    /* renamed from: i */
    public int[] m369i(int i7, int i8) {
        if (i7 < 0 || i8 < 0 || i7 == i8) {
            return null;
        }
        int[] iArr = (int[]) this.f729b;
        iArr[0] = i7;
        iArr[1] = i8;
        return iArr;
    }

    /* renamed from: j */
    public String m370j() {
        String str = (String) this.f728a;
        if (str != null) {
            return str;
        }
        AbstractC2326h.m5102h("text");
        throw null;
    }

    /* renamed from: k */
    public abstract void mo371k();

    /* renamed from: l */
    public abstract int[] mo372l(int i7);

    /* renamed from: m */
    public void m373m() {
        m363c();
        IntentFilter intentFilterMo365e = mo365e();
        if (intentFilterMo365e.countActions() == 0) {
            return;
        }
        if (((C0795w) this.f728a) == null) {
            this.f728a = new C0795w(this);
        }
        ((LayoutInflaterFactory2C0798z) this.f729b).f5037m.registerReceiver((C0795w) this.f728a, intentFilterMo365e);
    }

    public AbstractC0109b() {
        this.f729b = new int[2];
    }

    public AbstractC0109b(C0284s0 c0284s0, C1603f c1603f) {
        this.f728a = c0284s0;
        this.f729b = c1603f;
    }

    public AbstractC0109b(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z) {
        this.f729b = layoutInflaterFactory2C0798z;
    }
}

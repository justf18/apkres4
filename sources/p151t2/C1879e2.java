package p151t2;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;
import p090l2.C1353c;
import p144s2.AbstractC1841b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.e2 */
/* loaded from: classes.dex */
public final class C1879e2 {

    /* renamed from: b */
    public static final C1879e2 f7804b;

    /* renamed from: a */
    public final C1867b2 f7805a;

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f7804b = C1863a2.f7791q;
        } else {
            f7804b = C1867b2.f7793b;
        }
    }

    public C1879e2(WindowInsets windowInsets) {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            this.f7805a = new C1863a2(this, windowInsets);
            return;
        }
        if (i7 >= 29) {
            this.f7805a = new C1946z1(this, windowInsets);
        } else if (i7 >= 28) {
            this.f7805a = new C1943y1(this, windowInsets);
        } else {
            this.f7805a = new C1940x1(this, windowInsets);
        }
    }

    /* renamed from: e */
    public static C1353c m4253e(C1353c c1353c, int i7, int i8, int i9, int i10) {
        int iMax = Math.max(0, c1353c.f6529a - i7);
        int iMax2 = Math.max(0, c1353c.f6530b - i8);
        int iMax3 = Math.max(0, c1353c.f6531c - i9);
        int iMax4 = Math.max(0, c1353c.f6532d - i10);
        return (iMax == i7 && iMax2 == i8 && iMax3 == i9 && iMax4 == i10) ? c1353c : C1353c.m3332b(iMax, iMax2, iMax3, iMax4);
    }

    /* renamed from: h */
    public static C1879e2 m4254h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        C1879e2 c1879e2 = new C1879e2(windowInsets);
        if (view != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1900k0.m4315b(view)) {
                C1879e2 c1879e2M4365a = AbstractC1912o0.m4365a(view);
                C1867b2 c1867b2 = c1879e2.f7805a;
                c1867b2.mo4233p(c1879e2M4365a);
                c1867b2.mo4214d(view.getRootView());
            }
        }
        return c1879e2;
    }

    /* renamed from: a */
    public final int m4255a() {
        return this.f7805a.mo4227j().f6532d;
    }

    /* renamed from: b */
    public final int m4256b() {
        return this.f7805a.mo4227j().f6529a;
    }

    /* renamed from: c */
    public final int m4257c() {
        return this.f7805a.mo4227j().f6531c;
    }

    /* renamed from: d */
    public final int m4258d() {
        return this.f7805a.mo4227j().f6530b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1879e2) {
            return AbstractC1841b.m4190a(this.f7805a, ((C1879e2) obj).f7805a);
        }
        return false;
    }

    /* renamed from: f */
    public final C1879e2 m4259f(int i7, int i8, int i9, int i10) {
        int i11 = Build.VERSION.SDK_INT;
        AbstractC1934v1 c1931u1 = i11 >= 30 ? new C1931u1(this) : i11 >= 29 ? new C1928t1(this) : new C1925s1(this);
        c1931u1.mo4422g(C1353c.m3332b(i7, i8, i9, i10));
        return c1931u1.mo4420b();
    }

    /* renamed from: g */
    public final WindowInsets m4260g() {
        C1867b2 c1867b2 = this.f7805a;
        if (c1867b2 instanceof AbstractC1937w1) {
            return ((AbstractC1937w1) c1867b2).f7876c;
        }
        return null;
    }

    public final int hashCode() {
        C1867b2 c1867b2 = this.f7805a;
        if (c1867b2 == null) {
            return 0;
        }
        return c1867b2.hashCode();
    }

    public C1879e2() {
        this.f7805a = new C1867b2(this);
    }
}

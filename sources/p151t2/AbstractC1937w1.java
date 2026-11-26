package p151t2;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import p090l2.C1353c;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.w1 */
/* loaded from: classes.dex */
public abstract class AbstractC1937w1 extends C1867b2 {

    /* renamed from: h */
    public static boolean f7871h = false;

    /* renamed from: i */
    public static Method f7872i;

    /* renamed from: j */
    public static Class f7873j;

    /* renamed from: k */
    public static Field f7874k;

    /* renamed from: l */
    public static Field f7875l;

    /* renamed from: c */
    public final WindowInsets f7876c;

    /* renamed from: d */
    public C1353c[] f7877d;

    /* renamed from: e */
    public C1353c f7878e;

    /* renamed from: f */
    public C1879e2 f7879f;

    /* renamed from: g */
    public C1353c f7880g;

    public AbstractC1937w1(C1879e2 c1879e2, WindowInsets windowInsets) {
        super(c1879e2);
        this.f7878e = null;
        this.f7876c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: r */
    private C1353c m4451r(int i7, boolean z6) {
        C1353c c1353cM3331a = C1353c.f6528e;
        for (int i8 = 1; i8 <= 256; i8 <<= 1) {
            if ((i7 & i8) != 0) {
                c1353cM3331a = C1353c.m3331a(c1353cM3331a, m4455s(i8, z6));
            }
        }
        return c1353cM3331a;
    }

    /* renamed from: t */
    private C1353c m4452t() {
        C1879e2 c1879e2 = this.f7879f;
        return c1879e2 != null ? c1879e2.f7805a.mo4225h() : C1353c.f6528e;
    }

    /* renamed from: u */
    private C1353c m4453u(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 30) {
            throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
        }
        if (!f7871h) {
            m4454v();
        }
        Method method = f7872i;
        if (method != null && f7873j != null && f7874k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke != null) {
                    Rect rect = (Rect) f7874k.get(f7875l.get(objInvoke));
                    if (rect != null) {
                        return C1353c.m3332b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                }
            } catch (ReflectiveOperationException e7) {
                e7.getMessage();
            }
        }
        return null;
    }

    @SuppressLint({"PrivateApi"})
    /* renamed from: v */
    private static void m4454v() throws ClassNotFoundException, SecurityException {
        try {
            f7872i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f7873j = cls;
            f7874k = cls.getDeclaredField("mVisibleInsets");
            f7875l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f7874k.setAccessible(true);
            f7875l.setAccessible(true);
        } catch (ReflectiveOperationException e7) {
            e7.getMessage();
        }
        f7871h = true;
    }

    @Override // p151t2.C1867b2
    /* renamed from: d */
    public void mo4214d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
        C1353c c1353cM4453u = m4453u(view);
        if (c1353cM4453u == null) {
            c1353cM4453u = C1353c.f6528e;
        }
        m4456w(c1353cM4453u);
    }

    @Override // p151t2.C1867b2
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.f7880g, ((AbstractC1937w1) obj).f7880g);
        }
        return false;
    }

    @Override // p151t2.C1867b2
    /* renamed from: f */
    public C1353c mo4215f(int i7) {
        return m4451r(i7, false);
    }

    @Override // p151t2.C1867b2
    /* renamed from: j */
    public final C1353c mo4227j() {
        if (this.f7878e == null) {
            WindowInsets windowInsets = this.f7876c;
            this.f7878e = C1353c.m3332b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f7878e;
    }

    @Override // p151t2.C1867b2
    /* renamed from: l */
    public C1879e2 mo4229l(int i7, int i8, int i9, int i10) {
        C1879e2 c1879e2M4254h = C1879e2.m4254h(null, this.f7876c);
        int i11 = Build.VERSION.SDK_INT;
        AbstractC1934v1 c1931u1 = i11 >= 30 ? new C1931u1(c1879e2M4254h) : i11 >= 29 ? new C1928t1(c1879e2M4254h) : new C1925s1(c1879e2M4254h);
        c1931u1.mo4422g(C1879e2.m4253e(mo4227j(), i7, i8, i9, i10));
        c1931u1.mo4421e(C1879e2.m4253e(mo4225h(), i7, i8, i9, i10));
        return c1931u1.mo4420b();
    }

    @Override // p151t2.C1867b2
    /* renamed from: n */
    public boolean mo4231n() {
        return this.f7876c.isRound();
    }

    @Override // p151t2.C1867b2
    /* renamed from: o */
    public void mo4232o(C1353c[] c1353cArr) {
        this.f7877d = c1353cArr;
    }

    @Override // p151t2.C1867b2
    /* renamed from: p */
    public void mo4233p(C1879e2 c1879e2) {
        this.f7879f = c1879e2;
    }

    /* renamed from: s */
    public C1353c m4455s(int i7, boolean z6) {
        C1353c c1353cMo4225h;
        int i8;
        if (i7 == 1) {
            return z6 ? C1353c.m3332b(0, Math.max(m4452t().f6530b, mo4227j().f6530b), 0, 0) : C1353c.m3332b(0, mo4227j().f6530b, 0, 0);
        }
        if (i7 == 2) {
            if (z6) {
                C1353c c1353cM4452t = m4452t();
                C1353c c1353cMo4225h2 = mo4225h();
                return C1353c.m3332b(Math.max(c1353cM4452t.f6529a, c1353cMo4225h2.f6529a), 0, Math.max(c1353cM4452t.f6531c, c1353cMo4225h2.f6531c), Math.max(c1353cM4452t.f6532d, c1353cMo4225h2.f6532d));
            }
            C1353c c1353cMo4227j = mo4227j();
            C1879e2 c1879e2 = this.f7879f;
            c1353cMo4225h = c1879e2 != null ? c1879e2.f7805a.mo4225h() : null;
            int iMin = c1353cMo4227j.f6532d;
            if (c1353cMo4225h != null) {
                iMin = Math.min(iMin, c1353cMo4225h.f6532d);
            }
            return C1353c.m3332b(c1353cMo4227j.f6529a, 0, c1353cMo4227j.f6531c, iMin);
        }
        C1353c c1353c = C1353c.f6528e;
        if (i7 == 8) {
            C1353c[] c1353cArr = this.f7877d;
            c1353cMo4225h = c1353cArr != null ? c1353cArr[AbstractC1593j.m3756N(8)] : null;
            if (c1353cMo4225h != null) {
                return c1353cMo4225h;
            }
            C1353c c1353cMo4227j2 = mo4227j();
            C1353c c1353cM4452t2 = m4452t();
            int i9 = c1353cMo4227j2.f6532d;
            if (i9 > c1353cM4452t2.f6532d) {
                return C1353c.m3332b(0, 0, 0, i9);
            }
            C1353c c1353c2 = this.f7880g;
            return (c1353c2 == null || c1353c2.equals(c1353c) || (i8 = this.f7880g.f6532d) <= c1353cM4452t2.f6532d) ? c1353c : C1353c.m3332b(0, 0, 0, i8);
        }
        if (i7 == 16) {
            return mo4226i();
        }
        if (i7 == 32) {
            return mo4224g();
        }
        if (i7 == 64) {
            return mo4228k();
        }
        if (i7 != 128) {
            return c1353c;
        }
        C1879e2 c1879e22 = this.f7879f;
        C1896j c1896jMo4223e = c1879e22 != null ? c1879e22.f7805a.mo4223e() : mo4223e();
        if (c1896jMo4223e == null) {
            return c1353c;
        }
        int i10 = Build.VERSION.SDK_INT;
        return C1353c.m3332b(i10 >= 28 ? AbstractC1892i.m4292d(c1896jMo4223e.f7821a) : 0, i10 >= 28 ? AbstractC1892i.m4294f(c1896jMo4223e.f7821a) : 0, i10 >= 28 ? AbstractC1892i.m4293e(c1896jMo4223e.f7821a) : 0, i10 >= 28 ? AbstractC1892i.m4291c(c1896jMo4223e.f7821a) : 0);
    }

    /* renamed from: w */
    public void m4456w(C1353c c1353c) {
        this.f7880g = c1353c;
    }
}

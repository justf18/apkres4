package p182y1;

import p176x1.C2123c;
import p176x1.C2125e;
import p176x1.EnumC2124d;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.o */
/* loaded from: classes.dex */
public abstract class AbstractC2193o implements InterfaceC2182d {

    /* renamed from: a */
    public int f9030a;

    /* renamed from: b */
    public C2125e f9031b;

    /* renamed from: c */
    public C2190l f9032c;

    /* renamed from: d */
    public EnumC2124d f9033d;

    /* renamed from: e */
    public final C2185g f9034e = new C2185g(this);

    /* renamed from: f */
    public int f9035f = 0;

    /* renamed from: g */
    public boolean f9036g = false;

    /* renamed from: h */
    public final C2184f f9037h = new C2184f(this);

    /* renamed from: i */
    public final C2184f f9038i = new C2184f(this);

    /* renamed from: j */
    public int f9039j = 1;

    public AbstractC2193o(C2125e c2125e) {
        this.f9031b = c2125e;
    }

    /* renamed from: b */
    public static void m4869b(C2184f c2184f, C2184f c2184f2, int i7) {
        c2184f.f9016l.add(c2184f2);
        c2184f.f9010f = i7;
        c2184f2.f9015k.add(c2184f);
    }

    /* renamed from: h */
    public static C2184f m4870h(C2123c c2123c) {
        C2123c c2123c2 = c2123c.f8528f;
        if (c2123c2 == null) {
            return null;
        }
        C2125e c2125e = c2123c2.f8526d;
        int iM4899f = AbstractC2233g0.m4899f(c2123c2.f8527e);
        if (iM4899f == 1) {
            return c2125e.f8569d.f9037h;
        }
        if (iM4899f == 2) {
            return c2125e.f8571e.f9037h;
        }
        if (iM4899f == 3) {
            return c2125e.f8569d.f9038i;
        }
        if (iM4899f == 4) {
            return c2125e.f8571e.f9038i;
        }
        if (iM4899f != 5) {
            return null;
        }
        return c2125e.f8571e.f9022k;
    }

    /* renamed from: i */
    public static C2184f m4871i(C2123c c2123c, int i7) {
        C2123c c2123c2 = c2123c.f8528f;
        if (c2123c2 == null) {
            return null;
        }
        C2125e c2125e = c2123c2.f8526d;
        AbstractC2193o abstractC2193o = i7 == 0 ? c2125e.f8569d : c2125e.f8571e;
        int iM4899f = AbstractC2233g0.m4899f(c2123c2.f8527e);
        if (iM4899f == 1 || iM4899f == 2) {
            return abstractC2193o.f9037h;
        }
        if (iM4899f == 3 || iM4899f == 4) {
            return abstractC2193o.f9038i;
        }
        return null;
    }

    /* renamed from: c */
    public final void m4872c(C2184f c2184f, C2184f c2184f2, int i7, C2185g c2185g) {
        c2184f.f9016l.add(c2184f2);
        c2184f.f9016l.add(this.f9034e);
        c2184f.f9012h = i7;
        c2184f.f9013i = c2185g;
        c2184f2.f9015k.add(c2184f);
        c2185g.f9015k.add(c2184f);
    }

    /* renamed from: d */
    public abstract void mo4833d();

    /* renamed from: e */
    public abstract void mo4834e();

    /* renamed from: f */
    public abstract void mo4835f();

    /* renamed from: g */
    public final int m4873g(int i7, int i8) {
        if (i8 == 0) {
            C2125e c2125e = this.f9031b;
            int i9 = c2125e.f8604v;
            int iMax = Math.max(c2125e.f8603u, i7);
            if (i9 > 0) {
                iMax = Math.min(i9, i7);
            }
            if (iMax != i7) {
                return iMax;
            }
        } else {
            C2125e c2125e2 = this.f9031b;
            int i10 = c2125e2.f8607y;
            int iMax2 = Math.max(c2125e2.f8606x, i7);
            if (i10 > 0) {
                iMax2 = Math.min(i10, i7);
            }
            if (iMax2 != i7) {
                return iMax2;
            }
        }
        return i7;
    }

    /* renamed from: j */
    public long mo4836j() {
        if (this.f9034e.f9014j) {
            return r0.f9011g;
        }
        return 0L;
    }

    /* renamed from: k */
    public abstract boolean mo4837k();

    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4874l(p176x1.C2123c r13, p176x1.C2123c r14, int r15) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p182y1.AbstractC2193o.m4874l(x1.c, x1.c, int):void");
    }
}

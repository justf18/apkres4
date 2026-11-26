package p164v1;

import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import java.util.Arrays;
import p144s2.C1842c;
import p176x1.C2123c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: v1.c */
/* loaded from: classes.dex */
public final class C2026c {

    /* renamed from: p */
    public static boolean f8033p = false;

    /* renamed from: q */
    public static int f8034q = 1000;

    /* renamed from: c */
    public final C2027d f8037c;

    /* renamed from: f */
    public C2025b[] f8040f;

    /* renamed from: l */
    public final C0241u f8046l;

    /* renamed from: o */
    public C2025b f8049o;

    /* renamed from: a */
    public boolean f8035a = false;

    /* renamed from: b */
    public int f8036b = 0;

    /* renamed from: d */
    public int f8038d = 32;

    /* renamed from: e */
    public int f8039e = 32;

    /* renamed from: g */
    public boolean f8041g = false;

    /* renamed from: h */
    public boolean[] f8042h = new boolean[32];

    /* renamed from: i */
    public int f8043i = 1;

    /* renamed from: j */
    public int f8044j = 0;

    /* renamed from: k */
    public int f8045k = 32;

    /* renamed from: m */
    public C2028e[] f8047m = new C2028e[f8034q];

    /* renamed from: n */
    public int f8048n = 0;

    public C2026c() {
        this.f8040f = null;
        this.f8040f = new C2025b[32];
        m4587s();
        C0241u c0241u = new C0241u(12, false);
        c0241u.f1449d = new C1842c();
        c0241u.f1450e = new C1842c();
        c0241u.f1451f = new C2028e[32];
        this.f8046l = c0241u;
        C2027d c2027d = new C2027d(c0241u);
        c2027d.f8050f = new C2028e[128];
        c2027d.f8051g = new C2028e[128];
        c2027d.f8052h = 0;
        c2027d.f8053i = new C0170o2(27, c2027d);
        this.f8037c = c2027d;
        this.f8049o = new C2025b(c0241u);
    }

    /* renamed from: n */
    public static int m4569n(Object obj) {
        C2028e c2028e = ((C2123c) obj).f8531i;
        if (c2028e != null) {
            return (int) (c2028e.f8058g + 0.5f);
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* renamed from: a */
    public final C2028e m4570a(int i7) {
        C1842c c1842c = (C1842c) this.f8046l.f1450e;
        int i8 = c1842c.f7767b;
        C2028e c2028e = null;
        if (i8 > 0) {
            int i9 = i8 - 1;
            ?? r32 = c1842c.f7766a;
            ?? r42 = r32[i9];
            r32[i9] = 0;
            c1842c.f7767b = i9;
            c2028e = r42;
        }
        C2028e c2028e2 = c2028e;
        if (c2028e2 == null) {
            c2028e2 = new C2028e(i7);
            c2028e2.f8065n = i7;
        } else {
            c2028e2.m4593c();
            c2028e2.f8065n = i7;
        }
        int i10 = this.f8048n;
        int i11 = f8034q;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f8034q = i12;
            this.f8047m = (C2028e[]) Arrays.copyOf(this.f8047m, i12);
        }
        C2028e[] c2028eArr = this.f8047m;
        int i13 = this.f8048n;
        this.f8048n = i13 + 1;
        c2028eArr[i13] = c2028e2;
        return c2028e2;
    }

    /* renamed from: b */
    public final void m4571b(C2028e c2028e, C2028e c2028e2, int i7, float f7, C2028e c2028e3, C2028e c2028e4, int i8, int i9) {
        C2025b c2025bM4581l = m4581l();
        if (c2028e2 == c2028e3) {
            c2025bM4581l.f8031d.m4558g(c2028e, 1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e4, 1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e2, -2.0f);
        } else if (f7 == 0.5f) {
            c2025bM4581l.f8031d.m4558g(c2028e, 1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e2, -1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e3, -1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e4, 1.0f);
            if (i7 > 0 || i8 > 0) {
                c2025bM4581l.f8029b = (-i7) + i8;
            }
        } else if (f7 <= 0.0f) {
            c2025bM4581l.f8031d.m4558g(c2028e, -1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e2, 1.0f);
            c2025bM4581l.f8029b = i7;
        } else if (f7 >= 1.0f) {
            c2025bM4581l.f8031d.m4558g(c2028e4, -1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e3, 1.0f);
            c2025bM4581l.f8029b = -i8;
        } else {
            float f8 = 1.0f - f7;
            c2025bM4581l.f8031d.m4558g(c2028e, f8 * 1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e2, f8 * (-1.0f));
            c2025bM4581l.f8031d.m4558g(c2028e3, (-1.0f) * f7);
            c2025bM4581l.f8031d.m4558g(c2028e4, 1.0f * f7);
            if (i7 > 0 || i8 > 0) {
                c2025bM4581l.f8029b = (i8 * f7) + ((-i7) * f8);
            }
        }
        if (i9 != 8) {
            c2025bM4581l.m4560a(this, i9);
        }
        m4572c(c2025bM4581l);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4572c(p164v1.C2025b r18) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p164v1.C2026c.m4572c(v1.b):void");
    }

    /* renamed from: d */
    public final void m4573d(C2028e c2028e, int i7) {
        int i8 = c2028e.f8056e;
        if (i8 == -1) {
            c2028e.m4594d(this, i7);
            for (int i9 = 0; i9 < this.f8036b + 1; i9++) {
                C2028e c2028e2 = ((C2028e[]) this.f8046l.f1451f)[i9];
            }
            return;
        }
        if (i8 == -1) {
            C2025b c2025bM4581l = m4581l();
            c2025bM4581l.f8028a = c2028e;
            float f7 = i7;
            c2028e.f8058g = f7;
            c2025bM4581l.f8029b = f7;
            c2025bM4581l.f8032e = true;
            m4572c(c2025bM4581l);
            return;
        }
        C2025b c2025b = this.f8040f[i8];
        if (c2025b.f8032e) {
            c2025b.f8029b = i7;
            return;
        }
        if (c2025b.f8031d.m4555d() == 0) {
            c2025b.f8032e = true;
            c2025b.f8029b = i7;
            return;
        }
        C2025b c2025bM4581l2 = m4581l();
        if (i7 < 0) {
            c2025bM4581l2.f8029b = i7 * (-1);
            c2025bM4581l2.f8031d.m4558g(c2028e, 1.0f);
        } else {
            c2025bM4581l2.f8029b = i7;
            c2025bM4581l2.f8031d.m4558g(c2028e, -1.0f);
        }
        m4572c(c2025bM4581l2);
    }

    /* renamed from: e */
    public final void m4574e(C2028e c2028e, C2028e c2028e2, int i7, int i8) {
        if (i8 == 8 && c2028e2.f8059h && c2028e.f8056e == -1) {
            c2028e.m4594d(this, c2028e2.f8058g + i7);
            return;
        }
        C2025b c2025bM4581l = m4581l();
        boolean z6 = false;
        if (i7 != 0) {
            if (i7 < 0) {
                i7 *= -1;
                z6 = true;
            }
            c2025bM4581l.f8029b = i7;
        }
        if (z6) {
            c2025bM4581l.f8031d.m4558g(c2028e, 1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e2, -1.0f);
        } else {
            c2025bM4581l.f8031d.m4558g(c2028e, -1.0f);
            c2025bM4581l.f8031d.m4558g(c2028e2, 1.0f);
        }
        if (i8 != 8) {
            c2025bM4581l.m4560a(this, i8);
        }
        m4572c(c2025bM4581l);
    }

    /* renamed from: f */
    public final void m4575f(C2028e c2028e, C2028e c2028e2, int i7, int i8) {
        C2025b c2025bM4581l = m4581l();
        C2028e c2028eM4582m = m4582m();
        c2028eM4582m.f8057f = 0;
        c2025bM4581l.m4561b(c2028e, c2028e2, c2028eM4582m, i7);
        if (i8 != 8) {
            c2025bM4581l.f8031d.m4558g(m4579j(i8), (int) (c2025bM4581l.f8031d.m4554c(c2028eM4582m) * (-1.0f)));
        }
        m4572c(c2025bM4581l);
    }

    /* renamed from: g */
    public final void m4576g(C2028e c2028e, C2028e c2028e2, int i7, int i8) {
        C2025b c2025bM4581l = m4581l();
        C2028e c2028eM4582m = m4582m();
        c2028eM4582m.f8057f = 0;
        c2025bM4581l.m4562c(c2028e, c2028e2, c2028eM4582m, i7);
        if (i8 != 8) {
            c2025bM4581l.f8031d.m4558g(m4579j(i8), (int) (c2025bM4581l.f8031d.m4554c(c2028eM4582m) * (-1.0f)));
        }
        m4572c(c2025bM4581l);
    }

    /* renamed from: h */
    public final void m4577h(C2025b c2025b) {
        int i7;
        if (c2025b.f8032e) {
            c2025b.f8028a.m4594d(this, c2025b.f8029b);
        } else {
            C2025b[] c2025bArr = this.f8040f;
            int i8 = this.f8044j;
            c2025bArr[i8] = c2025b;
            C2028e c2028e = c2025b.f8028a;
            c2028e.f8056e = i8;
            this.f8044j = i8 + 1;
            c2028e.m4595e(this, c2025b);
        }
        if (this.f8035a) {
            int i9 = 0;
            while (i9 < this.f8044j) {
                if (this.f8040f[i9] == null) {
                    System.out.println("WTF");
                }
                C2025b c2025b2 = this.f8040f[i9];
                if (c2025b2 != null && c2025b2.f8032e) {
                    c2025b2.f8028a.m4594d(this, c2025b2.f8029b);
                    ((C1842c) this.f8046l.f1449d).m4193b(c2025b2);
                    this.f8040f[i9] = null;
                    int i10 = i9 + 1;
                    int i11 = i10;
                    while (true) {
                        i7 = this.f8044j;
                        if (i10 >= i7) {
                            break;
                        }
                        C2025b[] c2025bArr2 = this.f8040f;
                        int i12 = i10 - 1;
                        C2025b c2025b3 = c2025bArr2[i10];
                        c2025bArr2[i12] = c2025b3;
                        C2028e c2028e2 = c2025b3.f8028a;
                        if (c2028e2.f8056e == i10) {
                            c2028e2.f8056e = i12;
                        }
                        i11 = i10;
                        i10++;
                    }
                    if (i11 < i7) {
                        this.f8040f[i11] = null;
                    }
                    this.f8044j = i7 - 1;
                    i9--;
                }
                i9++;
            }
            this.f8035a = false;
        }
    }

    /* renamed from: i */
    public final void m4578i() {
        for (int i7 = 0; i7 < this.f8044j; i7++) {
            C2025b c2025b = this.f8040f[i7];
            c2025b.f8028a.f8058g = c2025b.f8029b;
        }
    }

    /* renamed from: j */
    public final C2028e m4579j(int i7) {
        if (this.f8043i + 1 >= this.f8039e) {
            m4583o();
        }
        C2028e c2028eM4570a = m4570a(4);
        float[] fArr = c2028eM4570a.f8061j;
        int i8 = this.f8036b + 1;
        this.f8036b = i8;
        this.f8043i++;
        c2028eM4570a.f8055d = i8;
        c2028eM4570a.f8057f = i7;
        ((C2028e[]) this.f8046l.f1451f)[i8] = c2028eM4570a;
        C2027d c2027d = this.f8037c;
        c2027d.f8053i.f862d = c2028eM4570a;
        Arrays.fill(fArr, 0.0f);
        fArr[c2028eM4570a.f8057f] = 1.0f;
        c2027d.m4589j(c2028eM4570a);
        return c2028eM4570a;
    }

    /* renamed from: k */
    public final C2028e m4580k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f8043i + 1 >= this.f8039e) {
            m4583o();
        }
        if (!(obj instanceof C2123c)) {
            return null;
        }
        C2123c c2123c = (C2123c) obj;
        C2028e c2028e = c2123c.f8531i;
        if (c2028e == null) {
            c2123c.m4686k();
            c2028e = c2123c.f8531i;
        }
        int i7 = c2028e.f8055d;
        C0241u c0241u = this.f8046l;
        if (i7 != -1 && i7 <= this.f8036b && ((C2028e[]) c0241u.f1451f)[i7] != null) {
            return c2028e;
        }
        if (i7 != -1) {
            c2028e.m4593c();
        }
        int i8 = this.f8036b + 1;
        this.f8036b = i8;
        this.f8043i++;
        c2028e.f8055d = i8;
        c2028e.f8065n = 1;
        ((C2028e[]) c0241u.f1451f)[i8] = c2028e;
        return c2028e;
    }

    /* renamed from: l */
    public final C2025b m4581l() {
        Object obj;
        C0241u c0241u = this.f8046l;
        C1842c c1842c = (C1842c) c0241u.f1449d;
        int i7 = c1842c.f7767b;
        if (i7 > 0) {
            int i8 = i7 - 1;
            Object[] objArr = c1842c.f7766a;
            obj = objArr[i8];
            objArr[i8] = null;
            c1842c.f7767b = i8;
        } else {
            obj = null;
        }
        C2025b c2025b = (C2025b) obj;
        if (c2025b == null) {
            return new C2025b(c0241u);
        }
        c2025b.f8028a = null;
        c2025b.f8031d.m4553b();
        c2025b.f8029b = 0.0f;
        c2025b.f8032e = false;
        return c2025b;
    }

    /* renamed from: m */
    public final C2028e m4582m() {
        if (this.f8043i + 1 >= this.f8039e) {
            m4583o();
        }
        C2028e c2028eM4570a = m4570a(3);
        int i7 = this.f8036b + 1;
        this.f8036b = i7;
        this.f8043i++;
        c2028eM4570a.f8055d = i7;
        ((C2028e[]) this.f8046l.f1451f)[i7] = c2028eM4570a;
        return c2028eM4570a;
    }

    /* renamed from: o */
    public final void m4583o() {
        int i7 = this.f8038d * 2;
        this.f8038d = i7;
        this.f8040f = (C2025b[]) Arrays.copyOf(this.f8040f, i7);
        C0241u c0241u = this.f8046l;
        c0241u.f1451f = (C2028e[]) Arrays.copyOf((C2028e[]) c0241u.f1451f, this.f8038d);
        int i8 = this.f8038d;
        this.f8042h = new boolean[i8];
        this.f8039e = i8;
        this.f8045k = i8;
    }

    /* renamed from: p */
    public final void m4584p() {
        C2027d c2027d = this.f8037c;
        if (c2027d.mo4564e()) {
            m4578i();
            return;
        }
        if (!this.f8041g) {
            m4585q(c2027d);
            return;
        }
        for (int i7 = 0; i7 < this.f8044j; i7++) {
            if (!this.f8040f[i7].f8032e) {
                m4585q(c2027d);
                return;
            }
        }
        m4578i();
    }

    /* renamed from: q */
    public final void m4585q(C2027d c2027d) {
        int i7 = 0;
        while (true) {
            if (i7 >= this.f8044j) {
                break;
            }
            C2025b c2025b = this.f8040f[i7];
            int i8 = 1;
            if (c2025b.f8028a.f8065n != 1) {
                float f7 = 0.0f;
                if (c2025b.f8029b < 0.0f) {
                    boolean z6 = false;
                    int i9 = 0;
                    while (!z6) {
                        i9 += i8;
                        float f8 = Float.MAX_VALUE;
                        int i10 = -1;
                        int i11 = -1;
                        int i12 = 0;
                        int i13 = 0;
                        while (i12 < this.f8044j) {
                            C2025b c2025b2 = this.f8040f[i12];
                            if (c2025b2.f8028a.f8065n != i8 && !c2025b2.f8032e && c2025b2.f8029b < f7) {
                                int iM4555d = c2025b2.f8031d.m4555d();
                                int i14 = 0;
                                while (i14 < iM4555d) {
                                    C2028e c2028eM4556e = c2025b2.f8031d.m4556e(i14);
                                    float fM4554c = c2025b2.f8031d.m4554c(c2028eM4556e);
                                    if (fM4554c > f7) {
                                        for (int i15 = 0; i15 < 9; i15++) {
                                            float f9 = c2028eM4556e.f8060i[i15] / fM4554c;
                                            if ((f9 < f8 && i15 == i13) || i15 > i13) {
                                                i13 = i15;
                                                i11 = c2028eM4556e.f8055d;
                                                i10 = i12;
                                                f8 = f9;
                                            }
                                        }
                                    }
                                    i14++;
                                    f7 = 0.0f;
                                }
                            }
                            i12++;
                            f7 = 0.0f;
                            i8 = 1;
                        }
                        if (i10 != -1) {
                            C2025b c2025b3 = this.f8040f[i10];
                            c2025b3.f8028a.f8056e = -1;
                            c2025b3.m4566g(((C2028e[]) this.f8046l.f1451f)[i11]);
                            C2028e c2028e = c2025b3.f8028a;
                            c2028e.f8056e = i10;
                            c2028e.m4595e(this, c2025b3);
                        } else {
                            z6 = true;
                        }
                        if (i9 > this.f8043i / 2) {
                            z6 = true;
                        }
                        f7 = 0.0f;
                        i8 = 1;
                    }
                }
            }
            i7++;
        }
        m4586r(c2027d);
        m4578i();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0092 A[SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4586r(p164v1.C2025b r17) {
        /*
            Method dump skipped, instructions count: 177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p164v1.C2026c.m4586r(v1.b):void");
    }

    /* renamed from: s */
    public final void m4587s() {
        for (int i7 = 0; i7 < this.f8044j; i7++) {
            C2025b c2025b = this.f8040f[i7];
            if (c2025b != null) {
                ((C1842c) this.f8046l.f1449d).m4193b(c2025b);
            }
            this.f8040f[i7] = null;
        }
    }

    /* renamed from: t */
    public final void m4588t() {
        C0241u c0241u;
        int i7 = 0;
        while (true) {
            c0241u = this.f8046l;
            C2028e[] c2028eArr = (C2028e[]) c0241u.f1451f;
            if (i7 >= c2028eArr.length) {
                break;
            }
            C2028e c2028e = c2028eArr[i7];
            if (c2028e != null) {
                c2028e.m4593c();
            }
            i7++;
        }
        C1842c c1842c = (C1842c) c0241u.f1450e;
        C2028e[] c2028eArr2 = this.f8047m;
        int length = this.f8048n;
        c1842c.getClass();
        if (length > c2028eArr2.length) {
            length = c2028eArr2.length;
        }
        for (int i8 = 0; i8 < length; i8++) {
            C2028e c2028e2 = c2028eArr2[i8];
            int i9 = c1842c.f7767b;
            Object[] objArr = c1842c.f7766a;
            if (i9 < objArr.length) {
                objArr[i9] = c2028e2;
                c1842c.f7767b = i9 + 1;
            }
        }
        this.f8048n = 0;
        Arrays.fill((C2028e[]) c0241u.f1451f, (Object) null);
        this.f8036b = 0;
        C2027d c2027d = this.f8037c;
        c2027d.f8052h = 0;
        c2027d.f8029b = 0.0f;
        this.f8043i = 1;
        for (int i10 = 0; i10 < this.f8044j; i10++) {
            C2025b c2025b = this.f8040f[i10];
        }
        m4587s();
        this.f8044j = 0;
        this.f8049o = new C2025b(c0241u);
    }
}

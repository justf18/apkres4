package p011b1;

import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.AbstractC0148j0;
import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.compose.p008ui.platform.C0191u;
import java.util.Arrays;
import java.util.List;
import p010b0.C0413e;
import p010b0.C0416h;
import p042f1.C0806f;
import p081k0.AbstractC1173c;
import p081k0.C1172b;
import p081k0.InterfaceC1174d;
import p087l.C1318u;
import p104n0.C1493g;
import p120p0.InterfaceC1571d;
import p121p1.C1584a;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p187z.AbstractC2233g0;
import p187z.InterfaceC2238i;
import p187z.InterfaceC2271t;
import p193z5.AbstractC2326h;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.s */
/* loaded from: classes.dex */
public final class C0453s implements InterfaceC2238i, InterfaceC0456t0 {

    /* renamed from: F */
    public static final C0447p f2469F = new C0447p();

    /* renamed from: G */
    public static final C0445o f2470G = new C0445o(0);

    /* renamed from: H */
    public static final C0191u f2471H = new C0191u(1);

    /* renamed from: A */
    public InterfaceC1174d f2472A;

    /* renamed from: B */
    public boolean f2473B;

    /* renamed from: C */
    public boolean f2474C;

    /* renamed from: D */
    public int f2475D;

    /* renamed from: E */
    public int f2476E;

    /* renamed from: c */
    public final boolean f2477c;

    /* renamed from: d */
    public final int f2478d;

    /* renamed from: e */
    public C0453s f2479e;

    /* renamed from: f */
    public int f2480f;

    /* renamed from: h */
    public C0416h f2482h;

    /* renamed from: i */
    public boolean f2483i;

    /* renamed from: j */
    public C0453s f2484j;

    /* renamed from: k */
    public InterfaceC0454s0 f2485k;

    /* renamed from: l */
    public int f2486l;

    /* renamed from: m */
    public boolean f2487m;

    /* renamed from: n */
    public C0806f f2488n;

    /* renamed from: v */
    public boolean f2496v;

    /* renamed from: w */
    public final C0434i0 f2497w;

    /* renamed from: x */
    public final C0418a0 f2498x;

    /* renamed from: y */
    public AbstractC0446o0 f2499y;

    /* renamed from: z */
    public boolean f2500z;

    /* renamed from: g */
    public final C0170o2 f2481g = new C0170o2(10, new C0416h(new C0453s[16]), new C0140h0(2, this));

    /* renamed from: o */
    public final C0416h f2489o = new C0416h(new C0453s[16]);

    /* renamed from: p */
    public boolean f2490p = true;

    /* renamed from: q */
    public AbstractC0459v f2491q = f2469F;

    /* renamed from: r */
    public final C0437k f2492r = new C0437k();

    /* renamed from: s */
    public InterfaceC1585b f2493s = AbstractC0459v.f2518a;

    /* renamed from: t */
    public final EnumC1594k f2494t = EnumC1594k.f7007c;

    /* renamed from: u */
    public final C0445o f2495u = f2470G;

    public C0453s(int i7, boolean z6) {
        this.f2477c = z6;
        this.f2478d = i7;
        InterfaceC2271t.f9323b.getClass();
        this.f2475D = 3;
        this.f2476E = 3;
        this.f2497w = new C0434i0(this);
        this.f2498x = new C0418a0(this);
        this.f2500z = true;
        this.f2472A = C1172b.f6078a;
    }

    /* renamed from: C */
    public static boolean m1546C(C0453s c0453s) {
        C0465y c0465y = c0453s.f2498x.f2345n;
        C1584a c1584a = c0465y.f2543k ? new C1584a(c0465y.f9365f) : null;
        if (c1584a == null) {
            c0453s.getClass();
            return false;
        }
        if (c0453s.f2475D == 3) {
            c0453s.m1558b();
        }
        return c0453s.f2498x.f2345n.m1618D(c1584a.f6985a);
    }

    /* renamed from: D */
    public static void m1547D(C0453s c0453s) {
        InterfaceC0454s0 interfaceC0454s0;
        if (c0453s.f2477c || (interfaceC0454s0 = c0453s.f2485k) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) interfaceC0454s0;
        if (androidComposeView.f578K.m1480l(c0453s, false)) {
            androidComposeView.m306x(null);
        }
    }

    /* renamed from: E */
    public static void m1548E(C0453s c0453s, boolean z6, int i7) {
        InterfaceC0454s0 interfaceC0454s0;
        C0453s c0453sM1566m;
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        if (c0453s.f2479e == null) {
            throw new IllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
        }
        InterfaceC0454s0 interfaceC0454s02 = c0453s.f2485k;
        if (interfaceC0454s02 == null || c0453s.f2487m || c0453s.f2477c) {
            return;
        }
        ((AndroidComposeView) interfaceC0454s02).m303u(c0453s, true, z6);
        C0463x c0463x = c0453s.f2498x.f2346o;
        AbstractC2326h.m5096b(c0463x);
        C0418a0 c0418a0 = c0463x.f2536v;
        C0453s c0453sM1566m2 = c0418a0.f2332a.m1566m();
        int i8 = c0418a0.f2332a.f2475D;
        if (c0453sM1566m2 == null || i8 == 3) {
            return;
        }
        while (c0453sM1566m2.f2475D == i8 && (c0453sM1566m = c0453sM1566m2.m1566m()) != null) {
            c0453sM1566m2 = c0453sM1566m;
        }
        int iM4899f = AbstractC2233g0.m4899f(i8);
        if (iM4899f == 0) {
            if (c0453sM1566m2.f2479e != null) {
                m1548E(c0453sM1566m2, z6, 2);
                return;
            } else {
                m1549G(c0453sM1566m2, z6, 2);
                return;
            }
        }
        if (iM4899f != 1) {
            throw new IllegalStateException("Intrinsics isn't used by the parent");
        }
        if (c0453sM1566m2.f2479e == null) {
            c0453sM1566m2.m1553F(z6);
            return;
        }
        if (c0453sM1566m2.f2477c || (interfaceC0454s0 = c0453sM1566m2.f2485k) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) interfaceC0454s0;
        if (androidComposeView.f578K.m1480l(c0453sM1566m2, z6)) {
            androidComposeView.m306x(null);
        }
    }

    /* renamed from: G */
    public static void m1549G(C0453s c0453s, boolean z6, int i7) {
        InterfaceC0454s0 interfaceC0454s0;
        C0453s c0453sM1566m;
        if ((i7 & 1) != 0) {
            z6 = false;
        }
        if (c0453s.f2487m || c0453s.f2477c || (interfaceC0454s0 = c0453s.f2485k) == null) {
            return;
        }
        ((AndroidComposeView) interfaceC0454s0).m303u(c0453s, false, z6);
        C0453s c0453s2 = c0453s.f2498x.f2345n.f2539B.f2332a;
        C0453s c0453sM1566m2 = c0453s2.m1566m();
        int i8 = c0453s2.f2475D;
        if (c0453sM1566m2 == null || i8 == 3) {
            return;
        }
        while (c0453sM1566m2.f2475D == i8 && (c0453sM1566m = c0453sM1566m2.m1566m()) != null) {
            c0453sM1566m2 = c0453sM1566m;
        }
        int iM4899f = AbstractC2233g0.m4899f(i8);
        if (iM4899f == 0) {
            m1549G(c0453sM1566m2, z6, 2);
        } else {
            if (iM4899f != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            c0453sM1566m2.m1553F(z6);
        }
    }

    /* renamed from: H */
    public static void m1550H(C0453s c0453s) {
        InterfaceC0454s0 interfaceC0454s0;
        C0418a0 c0418a0 = c0453s.f2498x;
        if (AbstractC0449q.f2463a[AbstractC2233g0.m4899f(c0418a0.f2333b)] != 1) {
            throw new IllegalStateException("Unexpected state ".concat(AbstractC0068h.m157q(c0418a0.f2333b)));
        }
        if (c0418a0.f2337f) {
            m1548E(c0453s, true, 2);
            return;
        }
        if (c0418a0.f2338g && !c0453s.f2477c && (interfaceC0454s0 = c0453s.f2485k) != null) {
            AndroidComposeView androidComposeView = (AndroidComposeView) interfaceC0454s0;
            if (androidComposeView.f578K.m1480l(c0453s, true)) {
                androidComposeView.m306x(null);
            }
        }
        if (c0418a0.f2334c) {
            m1549G(c0453s, true, 2);
        } else if (c0418a0.f2335d) {
            c0453s.m1553F(true);
        }
    }

    /* renamed from: A */
    public final void m1551A(C0453s c0453s) {
        if (c0453s.f2498x.f2344m > 0) {
            this.f2498x.m1445b(r0.f2344m - 1);
        }
        if (this.f2485k != null) {
            c0453s.m1561h();
        }
        c0453s.f2484j = null;
        c0453s.f2497w.f2398c.f2448m = null;
        if (c0453s.f2477c) {
            this.f2480f--;
            C0416h c0416h = (C0416h) c0453s.f2481g.f862d;
            int i7 = c0416h.f2331e;
            if (i7 > 0) {
                Object[] objArr = c0416h.f2329c;
                int i8 = 0;
                do {
                    ((C0453s) objArr[i8]).f2497w.f2398c.f2448m = null;
                    i8++;
                } while (i8 < i7);
            }
        }
        m1576w();
        m1552B();
    }

    /* renamed from: B */
    public final void m1552B() {
        if (!this.f2477c) {
            this.f2490p = true;
            return;
        }
        C0453s c0453sM1566m = m1566m();
        if (c0453sM1566m != null) {
            c0453sM1566m.m1552B();
        }
    }

    /* renamed from: F */
    public final void m1553F(boolean z6) {
        InterfaceC0454s0 interfaceC0454s0;
        if (this.f2477c || (interfaceC0454s0 = this.f2485k) == null) {
            return;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) interfaceC0454s0;
        if (androidComposeView.f578K.m1482n(this, z6)) {
            androidComposeView.m306x(null);
        }
    }

    /* renamed from: I */
    public final void m1554I() {
        C0416h c0416hM1570q = m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s = (C0453s) objArr[i8];
                int i9 = c0453s.f2476E;
                c0453s.f2475D = i9;
                if (i9 != 3) {
                    c0453s.m1554I();
                }
                i8++;
            } while (i8 < i7);
        }
    }

    /* renamed from: J */
    public final void m1555J(C0453s c0453s) {
        if (AbstractC2326h.m5095a(c0453s, this.f2479e)) {
            return;
        }
        this.f2479e = c0453s;
        if (c0453s != null) {
            C0418a0 c0418a0 = this.f2498x;
            if (c0418a0.f2346o == null) {
                c0418a0.f2346o = new C0463x(c0418a0);
            }
            C0434i0 c0434i0 = this.f2497w;
            AbstractC0446o0 abstractC0446o0 = c0434i0.f2397b.f2447l;
            for (AbstractC0446o0 abstractC0446o02 = c0434i0.f2398c; !AbstractC2326h.m5095a(abstractC0446o02, abstractC0446o0) && abstractC0446o02 != null; abstractC0446o02 = abstractC0446o02.f2447l) {
                abstractC0446o02.mo1492P();
            }
        }
        m1574u();
    }

    /* renamed from: K */
    public final void m1556K() {
        if (this.f2480f <= 0 || !this.f2483i) {
            return;
        }
        int i7 = 0;
        this.f2483i = false;
        C0416h c0416h = this.f2482h;
        if (c0416h == null) {
            c0416h = new C0416h(new C0453s[16]);
            this.f2482h = c0416h;
        }
        c0416h.m1431f();
        C0416h c0416h2 = (C0416h) this.f2481g.f862d;
        int i8 = c0416h2.f2331e;
        if (i8 > 0) {
            Object[] objArr = c0416h2.f2329c;
            do {
                C0453s c0453s = (C0453s) objArr[i7];
                if (c0453s.f2477c) {
                    c0416h.m1428c(c0416h.f2331e, c0453s.m1570q());
                } else {
                    c0416h.m1427b(c0453s);
                }
                i7++;
            } while (i7 < i8);
        }
        C0418a0 c0418a0 = this.f2498x;
        c0418a0.f2345n.f2552t = true;
        C0463x c0463x = c0418a0.f2346o;
        if (c0463x != null) {
            c0463x.f2533s = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m1557a(InterfaceC0454s0 interfaceC0454s0) {
        C0453s c0453s;
        if (this.f2485k != null) {
            throw new IllegalStateException(("Cannot attach " + this + " as it already is attached.  Tree: " + m1560g(0)).toString());
        }
        C0453s c0453s2 = this.f2484j;
        if (c0453s2 != null && !AbstractC2326h.m5095a(c0453s2.f2485k, interfaceC0454s0)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(interfaceC0454s0);
            sb.append(") than the parent's owner(");
            C0453s c0453sM1566m = m1566m();
            sb.append(c0453sM1566m != null ? c0453sM1566m.f2485k : null);
            sb.append("). This tree: ");
            sb.append(m1560g(0));
            sb.append(" Parent tree: ");
            C0453s c0453s3 = this.f2484j;
            sb.append(c0453s3 != null ? c0453s3.m1560g(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        C0453s c0453sM1566m2 = m1566m();
        C0418a0 c0418a0 = this.f2498x;
        if (c0453sM1566m2 == null) {
            c0418a0.f2345n.f2548p = true;
            C0463x c0463x = c0418a0.f2346o;
            if (c0463x != null) {
                c0463x.f2530p = true;
            }
        }
        C0434i0 c0434i0 = this.f2497w;
        c0434i0.f2398c.f2448m = c0453sM1566m2 != null ? c0453sM1566m2.f2497w.f2397b : null;
        this.f2485k = interfaceC0454s0;
        this.f2486l = (c0453sM1566m2 != null ? c0453sM1566m2.f2486l : -1) + 1;
        if (c0434i0.m1501d(8)) {
            m1575v();
        }
        interfaceC0454s0.getClass();
        C0453s c0453s4 = this.f2484j;
        if (c0453s4 == null || (c0453s = c0453s4.f2479e) == null) {
            c0453s = this.f2479e;
        }
        m1555J(c0453s);
        if (!this.f2474C) {
            for (AbstractC1173c abstractC1173c = c0434i0.f2400e; abstractC1173c != null; abstractC1173c = abstractC1173c.f6083g) {
                abstractC1173c.m3059c();
            }
        }
        C0416h c0416h = (C0416h) this.f2481g.f862d;
        int i7 = c0416h.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416h.f2329c;
            int i8 = 0;
            do {
                ((C0453s) objArr[i8]).m1557a(interfaceC0454s0);
                i8++;
            } while (i8 < i7);
        }
        if (!this.f2474C) {
            for (AbstractC1173c abstractC1173c2 = c0434i0.f2400e; abstractC1173c2 != null; abstractC1173c2 = abstractC1173c2.f6083g) {
                abstractC1173c2.m3062i();
                if (abstractC1173c2.f6086j) {
                    AbstractC0459v.m1597e(abstractC1173c2);
                }
                if (abstractC1173c2.f6087k) {
                    AbstractC0459v.m1599g(abstractC1173c2);
                }
                abstractC1173c2.f6086j = false;
                abstractC1173c2.f6087k = false;
            }
        }
        m1574u();
        if (c0453sM1566m2 != null) {
            c0453sM1566m2.m1574u();
        }
        AbstractC0446o0 abstractC0446o0 = c0434i0.f2397b.f2447l;
        for (AbstractC0446o0 abstractC0446o02 = c0434i0.f2398c; !AbstractC2326h.m5095a(abstractC0446o02, abstractC0446o0) && abstractC0446o02 != null; abstractC0446o02 = abstractC0446o02.f2447l) {
            abstractC0446o02.m1539l0(abstractC0446o02.f2450o, true);
            InterfaceC0452r0 interfaceC0452r0 = abstractC0446o02.f2445A;
            if (interfaceC0452r0 != null) {
                interfaceC0452r0.invalidate();
            }
        }
        c0418a0.m1448e();
        if (this.f2474C) {
            return;
        }
        AbstractC1173c abstractC1173c3 = c0434i0.f2400e;
        if ((abstractC1173c3.f6081e & 7168) != 0) {
            while (abstractC1173c3 != null) {
                int i9 = abstractC1173c3.f6080d;
                if ((((i9 & 4096) != 0) | ((((i9 & 1024) != 0) | ((i9 & 2048) != 0)) == true ? 1 : 0)) != false) {
                    AbstractC0459v.m1597e(abstractC1173c3);
                }
                abstractC1173c3 = abstractC1173c3.f6083g;
            }
        }
    }

    /* renamed from: b */
    public final void m1558b() {
        this.f2476E = this.f2475D;
        this.f2475D = 3;
        C0416h c0416hM1570q = m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s = (C0453s) objArr[i8];
                if (c0453s.f2475D != 3) {
                    c0453s.m1558b();
                }
                i8++;
            } while (i8 < i7);
        }
    }

    @Override // p187z.InterfaceC2238i
    /* renamed from: c */
    public final void mo671c() {
        C0434i0 c0434i0 = this.f2497w;
        AbstractC0446o0 abstractC0446o0 = c0434i0.f2397b.f2447l;
        for (AbstractC0446o0 abstractC0446o02 = c0434i0.f2398c; !AbstractC2326h.m5095a(abstractC0446o02, abstractC0446o0) && abstractC0446o02 != null; abstractC0446o02 = abstractC0446o02.f2447l) {
            abstractC0446o02.f2449n = true;
            abstractC0446o02.f2460y.invoke();
            if (abstractC0446o02.f2445A != null) {
                abstractC0446o02.m1539l0(null, false);
            }
        }
    }

    @Override // p187z.InterfaceC2238i
    /* renamed from: d */
    public final void mo672d() {
        int i7;
        this.f2474C = true;
        C0434i0 c0434i0 = this.f2497w;
        AbstractC1173c abstractC1173c = c0434i0.f2399d;
        for (AbstractC1173c abstractC1173c2 = c0434i0.f2399d; abstractC1173c2 != null; abstractC1173c2 = abstractC1173c2.f6082f) {
            boolean z6 = abstractC1173c2.f6090n;
            if (z6) {
                if (!z6) {
                    throw new IllegalStateException("reset() called on an unattached node");
                }
                abstractC1173c2.mo3061h();
            }
        }
        C0416h c0416h = c0434i0.f2401f;
        if (c0416h != null && (i7 = c0416h.f2331e) > 0) {
            Object[] objArr = c0416h.f2329c;
            int i8 = 0;
            do {
                i8++;
            } while (i8 < i7);
        }
        for (AbstractC1173c abstractC1173c3 = abstractC1173c; abstractC1173c3 != null; abstractC1173c3 = abstractC1173c3.f6082f) {
            if (abstractC1173c3.f6090n) {
                abstractC1173c3.m3063j();
            }
        }
        while (abstractC1173c != null) {
            if (abstractC1173c.f6090n) {
                abstractC1173c.m3060d();
            }
            abstractC1173c = abstractC1173c.f6082f;
        }
        if (m1577x()) {
            m1575v();
        }
    }

    /* renamed from: e */
    public final void m1559e() {
        this.f2476E = this.f2475D;
        this.f2475D = 3;
        C0416h c0416hM1570q = m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s = (C0453s) objArr[i8];
                if (c0453s.f2475D == 2) {
                    c0453s.m1559e();
                }
                i8++;
            } while (i8 < i7);
        }
    }

    @Override // p011b1.InterfaceC0456t0
    /* renamed from: f */
    public final boolean mo362f() {
        return m1577x();
    }

    /* renamed from: g */
    public final String m1560g(int i7) {
        StringBuilder sb = new StringBuilder();
        for (int i8 = 0; i8 < i7; i8++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        C0416h c0416hM1570q = m1570q();
        int i9 = c0416hM1570q.f2331e;
        if (i9 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i10 = 0;
            do {
                sb.append(((C0453s) objArr[i10]).m1560g(i7 + 1));
                i10++;
            } while (i10 < i9);
        }
        String string = sb.toString();
        if (i7 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        return strSubstring;
    }

    /* renamed from: h */
    public final void m1561h() {
        C0455t c0455t;
        InterfaceC0454s0 interfaceC0454s0 = this.f2485k;
        if (interfaceC0454s0 == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            C0453s c0453sM1566m = m1566m();
            sb.append(c0453sM1566m != null ? c0453sM1566m.m1560g(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        C0434i0 c0434i0 = this.f2497w;
        AbstractC1173c abstractC1173c = c0434i0.f2400e;
        AbstractC1173c abstractC1173c2 = c0434i0.f2399d;
        if ((abstractC1173c.f6081e & 1024) != 0) {
            for (AbstractC1173c abstractC1173c3 = abstractC1173c2; abstractC1173c3 != null; abstractC1173c3 = abstractC1173c3.f6082f) {
                if ((abstractC1173c3.f6080d & 1024) != 0) {
                    for (AbstractC1173c abstractC1173c4 = abstractC1173c3; abstractC1173c4 != null; abstractC1173c4 = null) {
                        if (abstractC1173c4 instanceof C1493g) {
                            C1493g c1493g = (C1493g) abstractC1173c4;
                            if (c1493g.m3587m().m3584a()) {
                                ((C1318u) AbstractC0459v.m1608q(this).getFocusOwner()).m3243b(true, false);
                                c1493g.m3589o();
                            }
                        }
                    }
                }
            }
        }
        C0453s c0453sM1566m2 = m1566m();
        C0418a0 c0418a0 = this.f2498x;
        if (c0453sM1566m2 != null) {
            c0453sM1566m2.m1572s();
            c0453sM1566m2.m1574u();
            c0418a0.f2345n.f2545m = 3;
            C0463x c0463x = c0418a0.f2346o;
            if (c0463x != null) {
                c0463x.f2525k = 3;
            }
        }
        C0455t c0455t2 = c0418a0.f2345n.f2550r;
        c0455t2.f2502b = true;
        c0455t2.f2503c = false;
        c0455t2.f2504d = false;
        c0455t2.f2505e = false;
        c0455t2.f2506f = null;
        C0463x c0463x2 = c0418a0.f2346o;
        if (c0463x2 != null && (c0455t = c0463x2.f2531q) != null) {
            c0455t.f2502b = true;
            c0455t.f2503c = false;
            c0455t.f2504d = false;
            c0455t.f2505e = false;
            c0455t.f2506f = null;
        }
        if (c0434i0.m1501d(8)) {
            m1575v();
        }
        for (AbstractC1173c abstractC1173c5 = abstractC1173c2; abstractC1173c5 != null; abstractC1173c5 = abstractC1173c5.f6082f) {
            if (abstractC1173c5.f6090n) {
                abstractC1173c5.m3063j();
            }
        }
        this.f2487m = true;
        C0416h c0416h = (C0416h) this.f2481g.f862d;
        int i7 = c0416h.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416h.f2329c;
            int i8 = 0;
            do {
                ((C0453s) objArr[i8]).m1561h();
                i8++;
            } while (i8 < i7);
        }
        this.f2487m = false;
        while (abstractC1173c2 != null) {
            if (abstractC1173c2.f6090n) {
                abstractC1173c2.m3060d();
            }
            abstractC1173c2 = abstractC1173c2.f6082f;
        }
        AndroidComposeView androidComposeView = (AndroidComposeView) interfaceC0454s0;
        C0170o2 c0170o2 = androidComposeView.f578K.f2376b;
        ((C0170o2) c0170o2.f862d).m588T(this);
        ((C0170o2) c0170o2.f863e).m588T(this);
        androidComposeView.f569B = true;
        this.f2485k = null;
        m1555J(null);
        this.f2486l = 0;
        C0465y c0465y = c0418a0.f2345n;
        c0465y.f2542j = Integer.MAX_VALUE;
        c0465y.f2541i = Integer.MAX_VALUE;
        c0465y.f2548p = false;
        C0463x c0463x3 = c0418a0.f2346o;
        if (c0463x3 != null) {
            c0463x3.f2524j = Integer.MAX_VALUE;
            c0463x3.f2523i = Integer.MAX_VALUE;
            c0463x3.f2530p = false;
        }
    }

    /* renamed from: i */
    public final void m1562i(InterfaceC1571d interfaceC1571d) {
        this.f2497w.f2398c.m1517M(interfaceC1571d);
    }

    /* renamed from: j */
    public final List m1563j() {
        return m1570q().m1430e();
    }

    /* renamed from: k */
    public final C0806f m1564k() {
        if (!this.f2497w.m1501d(8) || this.f2488n != null) {
            return this.f2488n;
        }
        C2331m c2331m = new C2331m();
        c2331m.f9483c = new C0806f();
        C0458u0 snapshotObserver = AbstractC0459v.m1608q(this).getSnapshotObserver();
        snapshotObserver.m1592a(this, snapshotObserver.f2513d, new C0451r(0, this, c2331m));
        C0806f c0806f = (C0806f) c2331m.f9483c;
        this.f2488n = c0806f;
        return c0806f;
    }

    /* renamed from: l */
    public final int m1565l() {
        int i7;
        C0463x c0463x = this.f2498x.f2346o;
        if (c0463x == null || (i7 = c0463x.f2525k) == 0) {
            return 3;
        }
        return i7;
    }

    /* renamed from: m */
    public final C0453s m1566m() {
        C0453s c0453s = this.f2484j;
        while (c0453s != null && c0453s.f2477c) {
            c0453s = c0453s.f2484j;
        }
        return c0453s;
    }

    /* renamed from: n */
    public final int m1567n() {
        return this.f2498x.f2345n.f2542j;
    }

    /* renamed from: o */
    public final float m1568o() {
        return this.f2498x.f2345n.f2555w;
    }

    /* renamed from: p */
    public final C0416h m1569p() {
        boolean z6 = this.f2490p;
        C0416h c0416h = this.f2489o;
        if (z6) {
            c0416h.m1431f();
            c0416h.m1428c(c0416h.f2331e, m1570q());
            Arrays.sort(c0416h.f2329c, 0, c0416h.f2331e, f2471H);
            this.f2490p = false;
        }
        return c0416h;
    }

    /* renamed from: q */
    public final C0416h m1570q() {
        m1556K();
        if (this.f2480f == 0) {
            return (C0416h) this.f2481g.f862d;
        }
        C0416h c0416h = this.f2482h;
        AbstractC2326h.m5096b(c0416h);
        return c0416h;
    }

    /* renamed from: r */
    public final void m1571r(long j7, C0429g c0429g, boolean z6, boolean z7) {
        C0434i0 c0434i0 = this.f2497w;
        c0434i0.f2398c.m1526Y(AbstractC0446o0.f2443D, c0434i0.f2398c.m1521R(j7), c0429g, z6, z7);
    }

    /* renamed from: s */
    public final void m1572s() {
        if (this.f2500z) {
            C0434i0 c0434i0 = this.f2497w;
            AbstractC0446o0 abstractC0446o0 = c0434i0.f2397b;
            AbstractC0446o0 abstractC0446o02 = c0434i0.f2398c.f2448m;
            this.f2499y = null;
            while (true) {
                if (AbstractC2326h.m5095a(abstractC0446o0, abstractC0446o02)) {
                    break;
                }
                if ((abstractC0446o0 != null ? abstractC0446o0.f2445A : null) != null) {
                    this.f2499y = abstractC0446o0;
                    break;
                }
                abstractC0446o0 = abstractC0446o0 != null ? abstractC0446o0.f2448m : null;
            }
        }
        AbstractC0446o0 abstractC0446o03 = this.f2499y;
        if (abstractC0446o03 != null && abstractC0446o03.f2445A == null) {
            throw new IllegalStateException("layer was not set");
        }
        if (abstractC0446o03 != null) {
            abstractC0446o03.m1527a0();
            return;
        }
        C0453s c0453sM1566m = m1566m();
        if (c0453sM1566m != null) {
            c0453sM1566m.m1572s();
        }
    }

    /* renamed from: t */
    public final void m1573t() {
        C0434i0 c0434i0 = this.f2497w;
        AbstractC0446o0 abstractC0446o0 = c0434i0.f2398c;
        C0433i c0433i = c0434i0.f2397b;
        while (abstractC0446o0 != c0433i) {
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator", abstractC0446o0);
            C0443n c0443n = (C0443n) abstractC0446o0;
            InterfaceC0452r0 interfaceC0452r0 = c0443n.f2445A;
            if (interfaceC0452r0 != null) {
                interfaceC0452r0.invalidate();
            }
            abstractC0446o0 = c0443n.f2447l;
        }
        InterfaceC0452r0 interfaceC0452r02 = c0434i0.f2397b.f2445A;
        if (interfaceC0452r02 != null) {
            interfaceC0452r02.invalidate();
        }
    }

    public final String toString() {
        return AbstractC0148j0.m461j(this) + " children: " + ((C0413e) m1563j()).f2323c.f2331e + " measurePolicy: " + this.f2491q;
    }

    /* renamed from: u */
    public final void m1574u() {
        if (this.f2479e != null) {
            m1548E(this, false, 3);
        } else {
            m1549G(this, false, 3);
        }
    }

    /* renamed from: v */
    public final void m1575v() {
        this.f2488n = null;
        ((AndroidComposeView) AbstractC0459v.m1608q(this)).m304v();
    }

    /* renamed from: w */
    public final void m1576w() {
        C0453s c0453s;
        if (this.f2480f > 0) {
            this.f2483i = true;
        }
        if (!this.f2477c || (c0453s = this.f2484j) == null) {
            return;
        }
        c0453s.m1576w();
    }

    /* renamed from: x */
    public final boolean m1577x() {
        return this.f2485k != null;
    }

    /* renamed from: y */
    public final boolean m1578y() {
        return this.f2498x.f2345n.f2548p;
    }

    /* renamed from: z */
    public final Boolean m1579z() {
        C0463x c0463x = this.f2498x.f2346o;
        if (c0463x != null) {
            return Boolean.valueOf(c0463x.f2530p);
        }
        return null;
    }
}

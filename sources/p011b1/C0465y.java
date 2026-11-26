package p011b1;

import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0172p0;
import p010b0.C0416h;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1591h;
import p121p1.AbstractC1593j;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2233g0;
import p188z0.AbstractC2297f;
import p188z0.AbstractC2298g;
import p188z0.InterfaceC2296e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.y */
/* loaded from: classes.dex */
public final class C0465y extends AbstractC2298g implements InterfaceC2296e, InterfaceC0417a {

    /* renamed from: A */
    public final C0451r f2538A;

    /* renamed from: B */
    public final /* synthetic */ C0418a0 f2539B;

    /* renamed from: h */
    public boolean f2540h;

    /* renamed from: k */
    public boolean f2543k;

    /* renamed from: l */
    public boolean f2544l;

    /* renamed from: n */
    public long f2546n;

    /* renamed from: o */
    public InterfaceC2210c f2547o;

    /* renamed from: p */
    public boolean f2548p;

    /* renamed from: q */
    public boolean f2549q;

    /* renamed from: r */
    public final C0455t f2550r;

    /* renamed from: s */
    public final C0416h f2551s;

    /* renamed from: t */
    public boolean f2552t;

    /* renamed from: u */
    public boolean f2553u;

    /* renamed from: v */
    public final C0140h0 f2554v;

    /* renamed from: w */
    public float f2555w;

    /* renamed from: x */
    public boolean f2556x;

    /* renamed from: y */
    public InterfaceC2210c f2557y;

    /* renamed from: z */
    public long f2558z;

    /* renamed from: i */
    public int f2541i = Integer.MAX_VALUE;

    /* renamed from: j */
    public int f2542j = Integer.MAX_VALUE;

    /* renamed from: m */
    public int f2545m = 3;

    public C0465y(C0418a0 c0418a0) {
        this.f2539B = c0418a0;
        long j7 = AbstractC1591h.f6995a;
        this.f2546n = j7;
        this.f2550r = new C0455t(this, 0);
        this.f2551s = new C0416h(new C0465y[16]);
        this.f2552t = true;
        this.f2554v = new C0140h0(3, this);
        this.f2558z = j7;
        this.f2538A = new C0451r(1, c0418a0, this);
    }

    /* renamed from: A */
    public final void m1615A() {
        C0416h c0416hM1570q;
        int i7;
        C0418a0 c0418a0 = this.f2539B;
        if (c0418a0.f2344m <= 0 || (i7 = (c0416hM1570q = c0418a0.f2332a.m1570q()).f2331e) <= 0) {
            return;
        }
        Object[] objArr = c0416hM1570q.f2329c;
        int i8 = 0;
        do {
            C0453s c0453s = (C0453s) objArr[i8];
            C0418a0 c0418a02 = c0453s.f2498x;
            if ((c0418a02.f2342k || c0418a02.f2343l) && !c0418a02.f2335d) {
                c0453s.m1553F(false);
            }
            c0418a02.f2345n.m1615A();
            i8++;
        } while (i8 < i7);
    }

    /* renamed from: B */
    public final void m1616B() {
        this.f2556x = true;
        C0453s c0453s = this.f2539B.f2332a;
        C0453s c0453sM1566m = c0453s.m1566m();
        mo1437g().getClass();
        C0434i0 c0434i0 = c0453s.f2497w;
        C0433i c0433i = c0434i0.f2397b;
        for (AbstractC0446o0 abstractC0446o0 = c0434i0.f2398c; abstractC0446o0 != c0433i; abstractC0446o0 = ((C0443n) abstractC0446o0).f2447l) {
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator", abstractC0446o0);
        }
        if (0.0f != this.f2555w) {
            this.f2555w = 0.0f;
            if (c0453sM1566m != null) {
                c0453sM1566m.m1552B();
            }
            if (c0453sM1566m != null) {
                c0453sM1566m.m1572s();
            }
        }
        if (!this.f2548p) {
            if (c0453sM1566m != null) {
                c0453sM1566m.m1572s();
            }
            m1619y();
            if (this.f2540h && c0453sM1566m != null) {
                c0453sM1566m.m1553F(false);
            }
        }
        if (c0453sM1566m == null) {
            this.f2542j = 0;
        } else if (!this.f2540h) {
            C0418a0 c0418a0 = c0453sM1566m.f2498x;
            if (c0418a0.f2333b == 3) {
                if (this.f2542j != Integer.MAX_VALUE) {
                    throw new IllegalStateException("Place was called on a node which was placed already");
                }
                int i7 = c0418a0.f2341j;
                this.f2542j = i7;
                c0418a0.f2341j = i7 + 1;
            }
        }
        mo1439j();
    }

    /* renamed from: C */
    public final void m1617C(long j7, InterfaceC2210c interfaceC2210c) {
        C0418a0 c0418a0 = this.f2539B;
        C0453s c0453s = c0418a0.f2332a;
        if (c0453s.f2474C) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        c0418a0.f2333b = 3;
        this.f2546n = j7;
        this.f2547o = interfaceC2210c;
        this.f2544l = true;
        this.f2556x = false;
        InterfaceC0454s0 interfaceC0454s0M1608q = AbstractC0459v.m1608q(c0453s);
        if (c0418a0.f2335d || !this.f2548p) {
            this.f2550r.f2505e = false;
            c0418a0.m1446c(false);
            this.f2557y = interfaceC2210c;
            this.f2558z = j7;
            C0458u0 snapshotObserver = interfaceC0454s0M1608q.getSnapshotObserver();
            snapshotObserver.m1592a(c0453s, snapshotObserver.f2515f, this.f2538A);
            this.f2557y = null;
        } else {
            AbstractC0446o0 abstractC0446o0M1444a = c0418a0.m1444a();
            long j8 = abstractC0446o0M1444a.f9366g;
            int i7 = AbstractC1591h.f6996b;
            abstractC0446o0M1444a.m1535h0(AbstractC1445k.m3507f(((int) (j7 >> 32)) + ((int) (j8 >> 32)), ((int) (j7 & 4294967295L)) + ((int) (j8 & 4294967295L))), interfaceC2210c);
            m1616B();
        }
        c0418a0.f2333b = 5;
    }

    /* renamed from: D */
    public final boolean m1618D(long j7) {
        C0418a0 c0418a0 = this.f2539B;
        C0453s c0453s = c0418a0.f2332a;
        if (c0453s.f2474C) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        InterfaceC0454s0 interfaceC0454s0M1608q = AbstractC0459v.m1608q(c0453s);
        C0453s c0453sM1566m = c0453s.m1566m();
        boolean z6 = true;
        c0453s.f2496v = c0453s.f2496v || (c0453sM1566m != null && c0453sM1566m.f2496v);
        if (!c0453s.f2498x.f2334c && this.f9365f == j7) {
            ((AndroidComposeView) interfaceC0454s0M1608q).m293i(c0453s, false);
            c0453s.m1554I();
            return false;
        }
        this.f2550r.f2504d = false;
        C0416h c0416hM1570q = c0453s.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                ((C0453s) objArr[i8]).f2498x.f2345n.f2550r.getClass();
                i8++;
            } while (i8 < i7);
        }
        this.f2543k = true;
        long j8 = c0418a0.m1444a().f9364e;
        m5072x(j7);
        if (c0418a0.f2333b != 5) {
            throw new IllegalStateException("layout state is not idle before measure starts");
        }
        c0418a0.f2333b = 1;
        c0418a0.f2334c = false;
        c0418a0.f2347p = j7;
        C0458u0 snapshotObserver = AbstractC0459v.m1608q(c0453s).getSnapshotObserver();
        snapshotObserver.m1592a(c0453s, snapshotObserver.f2512c, c0418a0.f2348q);
        if (c0418a0.f2333b == 1) {
            c0418a0.f2335d = true;
            c0418a0.f2336e = true;
            c0418a0.f2333b = 5;
        }
        if (c0418a0.m1444a().f9364e == j8 && c0418a0.m1444a().f9362c == this.f9362c && c0418a0.m1444a().f9363d == this.f9363d) {
            z6 = false;
        }
        m5071w(AbstractC1593j.m3768d(c0418a0.m1444a().f9362c, c0418a0.m1444a().f9363d));
        return z6;
    }

    @Override // p188z0.InterfaceC2296e
    /* renamed from: a */
    public final AbstractC2298g mo1490a(long j7) {
        int i7;
        C0418a0 c0418a0 = this.f2539B;
        C0453s c0453s = c0418a0.f2332a;
        if (c0453s.f2475D == 3) {
            c0453s.m1558b();
        }
        if (AbstractC0459v.m1604l(c0453s)) {
            C0463x c0463x = c0418a0.f2346o;
            AbstractC2326h.m5096b(c0463x);
            c0463x.f2525k = 3;
            c0463x.mo1490a(j7);
        }
        C0453s c0453sM1566m = c0453s.m1566m();
        if (c0453sM1566m != null) {
            C0418a0 c0418a02 = c0453sM1566m.f2498x;
            if (this.f2545m != 3 && !c0453s.f2496v) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iM4899f = AbstractC2233g0.m4899f(c0418a02.f2333b);
            if (iM4899f != 0) {
                i7 = 2;
                if (iM4899f != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0068h.m157q(c0418a02.f2333b)));
                }
            } else {
                i7 = 1;
            }
            this.f2545m = i7;
        } else {
            this.f2545m = 3;
        }
        m1618D(j7);
        return this;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: g */
    public final C0433i mo1437g() {
        return this.f2539B.f2332a.f2497w.f2397b;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: i */
    public final InterfaceC0417a mo1438i() {
        C0418a0 c0418a0;
        C0453s c0453sM1566m = this.f2539B.f2332a.m1566m();
        if (c0453sM1566m == null || (c0418a0 = c0453sM1566m.f2498x) == null) {
            return null;
        }
        return c0418a0.f2345n;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: j */
    public final void mo1439j() {
        C0416h c0416hM1570q;
        int i7;
        this.f2553u = true;
        C0455t c0455t = this.f2550r;
        c0455t.m1587h();
        C0418a0 c0418a0 = this.f2539B;
        C0453s c0453s = c0418a0.f2332a;
        if (c0418a0.f2335d && (i7 = (c0416hM1570q = c0453s.m1570q()).f2331e) > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                C0418a0 c0418a02 = c0453s2.f2498x;
                if (c0418a02.f2334c && c0418a02.f2345n.f2545m == 1 && C0453s.m1546C(c0453s2)) {
                    C0453s.m1549G(c0453s, false, 3);
                }
                i8++;
            } while (i8 < i7);
        }
        if (c0418a0.f2336e || (!mo1437g().f2355i && c0418a0.f2335d)) {
            c0418a0.f2335d = false;
            int i9 = c0418a0.f2333b;
            c0418a0.f2333b = 3;
            c0418a0.m1447d(false);
            C0458u0 snapshotObserver = AbstractC0459v.m1608q(c0453s).getSnapshotObserver();
            snapshotObserver.m1592a(c0453s, snapshotObserver.f2514e, this.f2554v);
            c0418a0.f2333b = i9;
            if (mo1437g().f2355i && c0418a0.f2342k) {
                requestLayout();
            }
            c0418a0.f2336e = false;
        }
        if (c0455t.f2502b && c0455t.m1584e()) {
            c0455t.m1586g();
        }
        this.f2553u = false;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: k */
    public final boolean mo1440k() {
        return this.f2548p;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: l */
    public final void mo1441l(C0172p0 c0172p0) {
        C0416h c0416hM1570q = this.f2539B.f2332a.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                c0172p0.invoke(((C0453s) objArr[i8]).f2498x.f2345n);
                i8++;
            } while (i8 < i7);
        }
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: q */
    public final C0455t mo1442q() {
        return this.f2550r;
    }

    @Override // p011b1.InterfaceC0417a
    public final void requestLayout() {
        this.f2539B.f2332a.m1553F(false);
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: s */
    public final void mo1443s() {
        C0453s.m1549G(this.f2539B.f2332a, false, 3);
    }

    @Override // p188z0.AbstractC2298g
    /* renamed from: v */
    public final void mo1467v(long j7, InterfaceC2210c interfaceC2210c) {
        AbstractC2297f placementScope;
        C0418a0 c0418a0 = this.f2539B;
        C0453s c0453s = c0418a0.f2332a;
        this.f2549q = true;
        long j8 = this.f2546n;
        int i7 = AbstractC1591h.f6996b;
        if (j7 != j8) {
            if (c0418a0.f2343l || c0418a0.f2342k) {
                c0418a0.f2335d = true;
            }
            m1615A();
        }
        if (AbstractC0459v.m1604l(c0453s)) {
            AbstractC0446o0 abstractC0446o0 = c0418a0.m1444a().f2448m;
            if (abstractC0446o0 == null || (placementScope = abstractC0446o0.f2356j) == null) {
                placementScope = AbstractC0459v.m1608q(c0453s).getPlacementScope();
            }
            C0463x c0463x = c0418a0.f2346o;
            AbstractC2326h.m5096b(c0463x);
            C0453s c0453sM1566m = c0453s.m1566m();
            if (c0453sM1566m != null) {
                c0453sM1566m.f2498x.f2340i = 0;
            }
            c0463x.f2524j = Integer.MAX_VALUE;
            placementScope.getClass();
            long jM3507f = AbstractC1445k.m3507f((int) (j7 >> 32), (int) (j7 & 4294967295L));
            long j9 = c0463x.f9366g;
            c0463x.mo1467v(AbstractC1445k.m3507f(((int) (jM3507f >> 32)) + ((int) (j9 >> 32)), ((int) (jM3507f & 4294967295L)) + ((int) (j9 & 4294967295L))), null);
        }
        C0463x c0463x2 = c0418a0.f2346o;
        if (c0463x2 != null && !c0463x2.f2526l) {
            throw new IllegalArgumentException("Error: Placement happened before lookahead.");
        }
        m1617C(j7, interfaceC2210c);
    }

    /* renamed from: y */
    public final void m1619y() {
        boolean z6 = this.f2548p;
        this.f2548p = true;
        C0453s c0453s = this.f2539B.f2332a;
        if (!z6) {
            C0418a0 c0418a0 = c0453s.f2498x;
            if (c0418a0.f2334c) {
                C0453s.m1549G(c0453s, true, 2);
            } else if (c0418a0.f2337f) {
                C0453s.m1548E(c0453s, true, 2);
            }
        }
        C0434i0 c0434i0 = c0453s.f2497w;
        AbstractC0446o0 abstractC0446o0 = c0434i0.f2397b.f2447l;
        for (AbstractC0446o0 abstractC0446o02 = c0434i0.f2398c; !AbstractC2326h.m5095a(abstractC0446o02, abstractC0446o0) && abstractC0446o02 != null; abstractC0446o02 = abstractC0446o02.f2447l) {
            if (abstractC0446o02.f2461z) {
                abstractC0446o02.m1527a0();
            }
        }
        C0416h c0416hM1570q = c0453s.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                if (c0453s2.m1567n() != Integer.MAX_VALUE) {
                    c0453s2.f2498x.f2345n.m1619y();
                    C0453s.m1550H(c0453s2);
                }
                i8++;
            } while (i8 < i7);
        }
    }

    /* renamed from: z */
    public final void m1620z() {
        if (this.f2548p) {
            int i7 = 0;
            this.f2548p = false;
            C0416h c0416hM1570q = this.f2539B.f2332a.m1570q();
            int i8 = c0416hM1570q.f2331e;
            if (i8 > 0) {
                Object[] objArr = c0416hM1570q.f2329c;
                do {
                    ((C0453s) objArr[i7]).f2498x.f2345n.m1620z();
                    i7++;
                } while (i7 < i8);
            }
        }
    }
}

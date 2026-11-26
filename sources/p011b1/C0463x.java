package p011b1;

import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0132f2;
import androidx.compose.p008ui.platform.C0172p0;
import p010b0.C0416h;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1591h;
import p121p1.AbstractC1593j;
import p121p1.C1584a;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2233g0;
import p188z0.AbstractC2298g;
import p188z0.InterfaceC2296e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.x */
/* loaded from: classes.dex */
public final class C0463x extends AbstractC2298g implements InterfaceC2296e, InterfaceC0417a {

    /* renamed from: h */
    public boolean f2522h;

    /* renamed from: l */
    public boolean f2526l;

    /* renamed from: m */
    public boolean f2527m;

    /* renamed from: n */
    public C1584a f2528n;

    /* renamed from: p */
    public boolean f2530p;

    /* renamed from: t */
    public boolean f2534t;

    /* renamed from: u */
    public boolean f2535u;

    /* renamed from: v */
    public final /* synthetic */ C0418a0 f2536v;

    /* renamed from: i */
    public int f2523i = Integer.MAX_VALUE;

    /* renamed from: j */
    public int f2524j = Integer.MAX_VALUE;

    /* renamed from: k */
    public int f2525k = 3;

    /* renamed from: o */
    public long f2529o = AbstractC1591h.f6995a;

    /* renamed from: q */
    public final C0455t f2531q = new C0455t(this, 1);

    /* renamed from: r */
    public final C0416h f2532r = new C0416h(new C0463x[16]);

    /* renamed from: s */
    public boolean f2533s = true;

    public C0463x(C0418a0 c0418a0) {
        this.f2536v = c0418a0;
        c0418a0.f2345n.getClass();
    }

    /* renamed from: A */
    public final void m1610A() {
        C0416h c0416hM1570q;
        int i7;
        C0418a0 c0418a0 = this.f2536v;
        if (c0418a0.f2344m <= 0 || (i7 = (c0416hM1570q = c0418a0.f2332a.m1570q()).f2331e) <= 0) {
            return;
        }
        Object[] objArr = c0416hM1570q.f2329c;
        int i8 = 0;
        do {
            C0453s c0453s = (C0453s) objArr[i8];
            C0418a0 c0418a02 = c0453s.f2498x;
            if ((c0418a02.f2342k || c0418a02.f2343l) && !c0418a02.f2335d) {
                C0453s.m1547D(c0453s);
            }
            C0463x c0463x = c0418a02.f2346o;
            if (c0463x != null) {
                c0463x.m1610A();
            }
            i8++;
        } while (i8 < i7);
    }

    /* renamed from: B */
    public final void m1611B() {
        C0418a0 c0418a0;
        int i7;
        this.f2535u = true;
        C0453s c0453sM1566m = this.f2536v.f2332a.m1566m();
        if (!this.f2530p) {
            m1613y();
            if (this.f2522h && c0453sM1566m != null) {
                C0453s.m1547D(c0453sM1566m);
            }
        }
        if (c0453sM1566m == null) {
            this.f2524j = 0;
        } else if (!this.f2522h && ((i7 = (c0418a0 = c0453sM1566m.f2498x).f2333b) == 3 || i7 == 4)) {
            if (this.f2524j != Integer.MAX_VALUE) {
                throw new IllegalStateException("Place was called on a node which was placed already");
            }
            int i8 = c0418a0.f2340i;
            this.f2524j = i8;
            c0418a0.f2340i = i8 + 1;
        }
        mo1439j();
    }

    /* renamed from: C */
    public final boolean m1612C(long j7) {
        C1584a c1584a;
        C0418a0 c0418a0 = this.f2536v;
        C0453s c0453s = c0418a0.f2332a;
        C0453s c0453s2 = c0418a0.f2332a;
        if (c0453s.f2474C) {
            throw new IllegalArgumentException("measure is called on a deactivated node");
        }
        C0453s c0453sM1566m = c0453s.m1566m();
        c0453s2.f2496v = c0453s2.f2496v || (c0453sM1566m != null && c0453sM1566m.f2496v);
        if (!c0453s2.f2498x.f2337f && (c1584a = this.f2528n) != null && c1584a.f6985a == j7) {
            InterfaceC0454s0 interfaceC0454s0 = c0453s2.f2485k;
            if (interfaceC0454s0 != null) {
                ((AndroidComposeView) interfaceC0454s0).m293i(c0453s2, true);
            }
            c0453s2.m1554I();
            return false;
        }
        this.f2528n = new C1584a(j7);
        m5072x(j7);
        this.f2531q.f2504d = false;
        C0416h c0416hM1570q = c0453s2.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0463x c0463x = ((C0453s) objArr[i8]).f2498x.f2346o;
                AbstractC2326h.m5096b(c0463x);
                c0463x.f2531q.getClass();
                i8++;
            } while (i8 < i7);
        }
        long jM3768d = this.f2527m ? this.f9364e : AbstractC1593j.m3768d(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f2527m = true;
        AbstractC0424d0 abstractC0424d0Mo1493S = c0418a0.m1444a().mo1493S();
        if (abstractC0424d0Mo1493S == null) {
            throw new IllegalStateException("Lookahead result from lookaheadRemeasure cannot be null");
        }
        c0418a0.f2333b = 2;
        c0418a0.f2337f = false;
        C0458u0 snapshotObserver = AbstractC0459v.m1608q(c0453s2).getSnapshotObserver();
        C0467z c0467z = new C0467z(c0418a0, j7);
        snapshotObserver.getClass();
        if (c0453s2.f2479e != null) {
            snapshotObserver.m1592a(c0453s2, snapshotObserver.f2511b, c0467z);
        } else {
            snapshotObserver.m1592a(c0453s2, snapshotObserver.f2512c, c0467z);
        }
        c0418a0.f2338g = true;
        c0418a0.f2339h = true;
        if (AbstractC0459v.m1604l(c0453s2)) {
            c0418a0.f2335d = true;
            c0418a0.f2336e = true;
        } else {
            c0418a0.f2334c = true;
        }
        c0418a0.f2333b = 5;
        m5071w(AbstractC1593j.m3768d(abstractC0424d0Mo1493S.f9362c, abstractC0424d0Mo1493S.f9363d));
        return (((int) (jM3768d >> 32)) == abstractC0424d0Mo1493S.f9362c && ((int) (4294967295L & jM3768d)) == abstractC0424d0Mo1493S.f9363d) ? false : true;
    }

    @Override // p188z0.InterfaceC2296e
    /* renamed from: a */
    public final AbstractC2298g mo1490a(long j7) {
        C0418a0 c0418a0 = this.f2536v;
        C0453s c0453s = c0418a0.f2332a;
        C0453s c0453s2 = c0418a0.f2332a;
        C0453s c0453sM1566m = c0453s.m1566m();
        int i7 = 2;
        if ((c0453sM1566m != null ? c0453sM1566m.f2498x.f2333b : 0) != 2) {
            C0453s c0453sM1566m2 = c0453s2.m1566m();
            if (c0453sM1566m2 != null) {
                int i8 = c0453sM1566m2.f2498x.f2333b;
            }
        }
        C0453s c0453sM1566m3 = c0453s2.m1566m();
        if (c0453sM1566m3 != null) {
            C0418a0 c0418a02 = c0453sM1566m3.f2498x;
            if (this.f2525k != 3 && !c0453s2.f2496v) {
                throw new IllegalStateException("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int iM4899f = AbstractC2233g0.m4899f(c0418a02.f2333b);
            if (iM4899f == 0 || iM4899f == 1) {
                i7 = 1;
            } else if (iM4899f != 2 && iM4899f != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0068h.m157q(c0418a02.f2333b)));
            }
            this.f2525k = i7;
        } else {
            this.f2525k = 3;
        }
        if (c0453s2.f2475D == 3) {
            c0453s2.m1558b();
        }
        m1612C(j7);
        return this;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: g */
    public final C0433i mo1437g() {
        return this.f2536v.f2332a.f2497w.f2397b;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: i */
    public final InterfaceC0417a mo1438i() {
        C0418a0 c0418a0;
        C0453s c0453sM1566m = this.f2536v.f2332a.m1566m();
        if (c0453sM1566m == null || (c0418a0 = c0453sM1566m.f2498x) == null) {
            return null;
        }
        return c0418a0.f2346o;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: j */
    public final void mo1439j() {
        C0416h c0416hM1570q;
        int i7;
        this.f2534t = true;
        C0455t c0455t = this.f2531q;
        c0455t.m1587h();
        C0418a0 c0418a0 = this.f2536v;
        boolean z6 = c0418a0.f2338g;
        C0453s c0453s = c0418a0.f2332a;
        if (z6 && (i7 = (c0416hM1570q = c0453s.m1570q()).f2331e) > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                C0418a0 c0418a02 = c0453s2.f2498x;
                if (c0418a02.f2337f && c0453s2.m1565l() == 1) {
                    C0463x c0463x = c0418a02.f2346o;
                    AbstractC2326h.m5096b(c0463x);
                    C0463x c0463x2 = c0418a02.f2346o;
                    C1584a c1584a = c0463x2 != null ? c0463x2.f2528n : null;
                    AbstractC2326h.m5096b(c1584a);
                    if (c0463x.m1612C(c1584a.f6985a)) {
                        C0453s.m1548E(c0453s, false, 3);
                    }
                }
                i8++;
            } while (i8 < i7);
        }
        C0431h c0431h = mo1437g().f2395G;
        AbstractC2326h.m5096b(c0431h);
        if (c0418a0.f2339h || (!c0431h.f2355i && c0418a0.f2338g)) {
            c0418a0.f2338g = false;
            int i9 = c0418a0.f2333b;
            c0418a0.f2333b = 4;
            InterfaceC0454s0 interfaceC0454s0M1608q = AbstractC0459v.m1608q(c0453s);
            c0418a0.m1447d(false);
            C0458u0 snapshotObserver = interfaceC0454s0M1608q.getSnapshotObserver();
            C0132f2 c0132f2 = new C0132f2(this, c0431h, c0418a0, 1);
            snapshotObserver.getClass();
            if (c0453s.f2479e != null) {
                snapshotObserver.m1592a(c0453s, snapshotObserver.f2517h, c0132f2);
            } else {
                snapshotObserver.m1592a(c0453s, snapshotObserver.f2514e, c0132f2);
            }
            c0418a0.f2333b = i9;
            if (c0418a0.f2342k && c0431h.f2355i) {
                requestLayout();
            }
            c0418a0.f2339h = false;
        }
        if (c0455t.f2502b && c0455t.m1584e()) {
            c0455t.m1586g();
        }
        this.f2534t = false;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: k */
    public final boolean mo1440k() {
        return this.f2530p;
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: l */
    public final void mo1441l(C0172p0 c0172p0) {
        C0416h c0416hM1570q = this.f2536v.f2332a.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0463x c0463x = ((C0453s) objArr[i8]).f2498x.f2346o;
                AbstractC2326h.m5096b(c0463x);
                c0172p0.invoke(c0463x);
                i8++;
            } while (i8 < i7);
        }
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: q */
    public final C0455t mo1442q() {
        return this.f2531q;
    }

    @Override // p011b1.InterfaceC0417a
    public final void requestLayout() {
        C0453s.m1547D(this.f2536v.f2332a);
    }

    @Override // p011b1.InterfaceC0417a
    /* renamed from: s */
    public final void mo1443s() {
        C0453s.m1548E(this.f2536v.f2332a, false, 3);
    }

    @Override // p188z0.AbstractC2298g
    /* renamed from: v */
    public final void mo1467v(long j7, InterfaceC2210c interfaceC2210c) {
        C0418a0 c0418a0 = this.f2536v;
        C0453s c0453s = c0418a0.f2332a;
        C0453s c0453s2 = c0418a0.f2332a;
        if (c0453s.f2474C) {
            throw new IllegalArgumentException("place is called on a deactivated node");
        }
        c0418a0.f2333b = 4;
        this.f2526l = true;
        this.f2535u = false;
        long j8 = this.f2529o;
        int i7 = AbstractC1591h.f6996b;
        if (j7 != j8) {
            if (c0418a0.f2343l || c0418a0.f2342k) {
                c0418a0.f2338g = true;
            }
            m1610A();
        }
        InterfaceC0454s0 interfaceC0454s0M1608q = AbstractC0459v.m1608q(c0453s2);
        if (c0418a0.f2338g || !this.f2530p) {
            c0418a0.m1446c(false);
            this.f2531q.f2505e = false;
            C0458u0 snapshotObserver = interfaceC0454s0M1608q.getSnapshotObserver();
            C0461w c0461w = new C0461w(c0418a0, interfaceC0454s0M1608q, j7);
            snapshotObserver.getClass();
            if (c0453s2.f2479e != null) {
                snapshotObserver.m1592a(c0453s2, snapshotObserver.f2516g, c0461w);
            } else {
                snapshotObserver.m1592a(c0453s2, snapshotObserver.f2515f, c0461w);
            }
        } else {
            AbstractC0424d0 abstractC0424d0Mo1493S = c0418a0.m1444a().mo1493S();
            AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
            long j9 = abstractC0424d0Mo1493S.f9366g;
            long jM3507f = AbstractC1445k.m3507f(((int) (j7 >> 32)) + ((int) (j9 >> 32)), ((int) (j7 & 4294967295L)) + ((int) (j9 & 4294967295L)));
            AbstractC0446o0 abstractC0446o0 = abstractC0424d0Mo1493S.f2358k;
            if (abstractC0424d0Mo1493S.f2359l != jM3507f) {
                abstractC0424d0Mo1493S.f2359l = jM3507f;
                C0463x c0463x = abstractC0446o0.f2446k.f2498x.f2346o;
                if (c0463x != null) {
                    c0463x.m1610A();
                }
                AbstractC0422c0.m1454F(abstractC0446o0);
            }
            m1611B();
        }
        this.f2529o = j7;
        c0418a0.f2333b = 5;
    }

    /* renamed from: y */
    public final void m1613y() {
        boolean z6 = this.f2530p;
        this.f2530p = true;
        C0418a0 c0418a0 = this.f2536v;
        if (!z6 && c0418a0.f2337f) {
            C0453s.m1548E(c0418a0.f2332a, true, 2);
        }
        C0416h c0416hM1570q = c0418a0.f2332a.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s = (C0453s) objArr[i8];
                if (c0453s.m1567n() != Integer.MAX_VALUE) {
                    C0463x c0463x = c0453s.f2498x.f2346o;
                    AbstractC2326h.m5096b(c0463x);
                    c0463x.m1613y();
                    C0453s.m1550H(c0453s);
                }
                i8++;
            } while (i8 < i7);
        }
    }

    /* renamed from: z */
    public final void m1614z() {
        if (this.f2530p) {
            int i7 = 0;
            this.f2530p = false;
            C0416h c0416hM1570q = this.f2536v.f2332a.m1570q();
            int i8 = c0416hM1570q.f2331e;
            if (i8 > 0) {
                Object[] objArr = c0416hM1570q.f2329c;
                do {
                    C0463x c0463x = ((C0453s) objArr[i7]).f2498x.f2346o;
                    AbstractC2326h.m5096b(c0463x);
                    c0463x.m1614z();
                    i7++;
                } while (i7 < i8);
            }
        }
    }
}

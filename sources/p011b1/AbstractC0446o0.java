package p011b1;

import androidx.compose.p008ui.platform.AndroidComposeView;
import androidx.compose.p008ui.platform.C0140h0;
import androidx.compose.p008ui.platform.C0172p0;
import java.util.LinkedHashMap;
import p001a0.C0001a;
import p081k0.AbstractC1173c;
import p091l3.C1372i;
import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p112o0.C1534b;
import p112o0.C1535c;
import p112o0.C1536d;
import p120p0.AbstractC1575h;
import p120p0.AbstractC1579l;
import p120p0.AbstractC1583p;
import p120p0.C1573f;
import p120p0.C1581n;
import p120p0.InterfaceC1571d;
import p121p1.AbstractC1589f;
import p121p1.AbstractC1591h;
import p121p1.C1586c;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p134r.C1732b;
import p135r0.C1733a;
import p186y5.InterfaceC2210c;
import p188z0.C2295d;
import p188z0.InterfaceC2293b;
import p188z0.InterfaceC2296e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.o0 */
/* loaded from: classes.dex */
public abstract class AbstractC0446o0 extends AbstractC0422c0 implements InterfaceC2296e, InterfaceC2293b, InterfaceC0456t0 {

    /* renamed from: B */
    public static final C1581n f2441B;

    /* renamed from: C */
    public static final C0439l f2442C;

    /* renamed from: D */
    public static final C0445o f2443D;

    /* renamed from: E */
    public static final C0445o f2444E;

    /* renamed from: A */
    public InterfaceC0452r0 f2445A;

    /* renamed from: k */
    public final C0453s f2446k;

    /* renamed from: l */
    public AbstractC0446o0 f2447l;

    /* renamed from: m */
    public AbstractC0446o0 f2448m;

    /* renamed from: n */
    public boolean f2449n;

    /* renamed from: o */
    public InterfaceC2210c f2450o;

    /* renamed from: p */
    public InterfaceC1585b f2451p;

    /* renamed from: q */
    public EnumC1594k f2452q;

    /* renamed from: s */
    public C0420b0 f2454s;

    /* renamed from: t */
    public LinkedHashMap f2455t;

    /* renamed from: v */
    public C1534b f2457v;

    /* renamed from: w */
    public C0439l f2458w;

    /* renamed from: x */
    public final C0172p0 f2459x;

    /* renamed from: y */
    public final C0140h0 f2460y;

    /* renamed from: z */
    public boolean f2461z;

    /* renamed from: r */
    public float f2453r = 0.8f;

    /* renamed from: u */
    public long f2456u = AbstractC1591h.f6995a;

    static {
        C1581n c1581n = new C1581n();
        long j7 = AbstractC1575h.f6966a;
        c1581n.f6974d = j7;
        c1581n.f6975e = j7;
        c1581n.f6976f = 8.0f;
        c1581n.f6977g = AbstractC1583p.f6980a;
        c1581n.f6978h = AbstractC1579l.f6969a;
        int i7 = AbstractC1538f.f6922c;
        c1581n.f6979i = new C1586c(1.0f, 1.0f);
        f2441B = c1581n;
        f2442C = new C0439l();
        f2443D = new C0445o(1);
        f2444E = new C0445o(2);
    }

    public AbstractC0446o0(C0453s c0453s) {
        this.f2446k = c0453s;
        this.f2451p = c0453s.f2493s;
        this.f2452q = c0453s.f2494t;
        int i7 = 5;
        this.f2459x = new C0172p0(i7, this);
        this.f2460y = new C0140h0(i7, this);
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: A */
    public final AbstractC0422c0 mo1456A() {
        return this.f2447l;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: B */
    public final boolean mo1457B() {
        return this.f2454s != null;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: C */
    public final EnumC1594k mo1458C() {
        return this.f2446k.f2494t;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: D */
    public final C0420b0 mo1459D() {
        C0420b0 c0420b0 = this.f2454s;
        if (c0420b0 != null) {
            return c0420b0;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: E */
    public final long mo1460E() {
        return this.f2456u;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: H */
    public final void mo1461H() {
        mo1467v(this.f2456u, this.f2450o);
    }

    /* renamed from: I */
    public final void m1513I(AbstractC0446o0 abstractC0446o0, C1534b c1534b, boolean z6) {
        if (abstractC0446o0 == this) {
            return;
        }
        AbstractC0446o0 abstractC0446o02 = this.f2448m;
        if (abstractC0446o02 != null) {
            abstractC0446o02.m1513I(abstractC0446o0, c1534b, z6);
        }
        long j7 = this.f2456u;
        int i7 = AbstractC1591h.f6996b;
        float f7 = (int) (j7 >> 32);
        c1534b.f6898a -= f7;
        c1534b.f6900c -= f7;
        float f8 = (int) (j7 & 4294967295L);
        c1534b.f6899b -= f8;
        c1534b.f6901d -= f8;
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 != null) {
            interfaceC0452r0.mo353h(c1534b, true);
        }
    }

    /* renamed from: J */
    public final long m1514J(AbstractC0446o0 abstractC0446o0, long j7) {
        if (abstractC0446o0 == this) {
            return j7;
        }
        AbstractC0446o0 abstractC0446o02 = this.f2448m;
        return (abstractC0446o02 == null || AbstractC2326h.m5095a(abstractC0446o0, abstractC0446o02)) ? m1521R(j7) : m1521R(abstractC0446o02.m1514J(abstractC0446o0, j7));
    }

    /* renamed from: K */
    public final long m1515K(long j7) {
        return AbstractC1445k.m3509h(Math.max(0.0f, (AbstractC1538f.m3669b(j7) - m5069t()) / 2.0f), Math.max(0.0f, (AbstractC1538f.m3668a(j7) - ((int) (this.f9364e & 4294967295L))) / 2.0f));
    }

    /* renamed from: L */
    public final float m1516L(long j7, long j8) {
        if (m5069t() >= AbstractC1538f.m3669b(j8) && ((int) (this.f9364e & 4294967295L)) >= AbstractC1538f.m3668a(j8)) {
            return Float.POSITIVE_INFINITY;
        }
        long jM1515K = m1515K(j8);
        float fM3669b = AbstractC1538f.m3669b(jM1515K);
        float fM3668a = AbstractC1538f.m3668a(jM1515K);
        float fM3660b = C1535c.m3660b(j7);
        float fMax = Math.max(0.0f, fM3660b < 0.0f ? -fM3660b : fM3660b - m5069t());
        float fM3661c = C1535c.m3661c(j7);
        long jM3508g = AbstractC1445k.m3508g(fMax, Math.max(0.0f, fM3661c < 0.0f ? -fM3661c : fM3661c - ((int) (4294967295L & this.f9364e))));
        if ((fM3669b > 0.0f || fM3668a > 0.0f) && C1535c.m3660b(jM3508g) <= fM3669b && C1535c.m3661c(jM3508g) <= fM3668a) {
            return (C1535c.m3661c(jM3508g) * C1535c.m3661c(jM3508g)) + (C1535c.m3660b(jM3508g) * C1535c.m3660b(jM3508g));
        }
        return Float.POSITIVE_INFINITY;
    }

    /* renamed from: M */
    public final void m1517M(InterfaceC1571d interfaceC1571d) {
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 != null) {
            interfaceC0452r0.mo352g(interfaceC1571d);
            return;
        }
        long j7 = this.f2456u;
        int i7 = AbstractC1591h.f6996b;
        float f7 = (int) (j7 >> 32);
        float f8 = (int) (j7 & 4294967295L);
        interfaceC1571d.mo3717b(f7, f8);
        m1519O(interfaceC1571d);
        interfaceC1571d.mo3717b(-f7, -f8);
    }

    /* renamed from: N */
    public final void m1518N(InterfaceC1571d interfaceC1571d, C0001a c0001a) {
        long j7 = this.f9364e;
        interfaceC1571d.getClass();
        interfaceC1571d.mo3724i(0.5f, 0.5f, ((int) (j7 >> 32)) - 0.5f, ((int) (j7 & 4294967295L)) - 0.5f, c0001a);
    }

    /* renamed from: O */
    public final void m1519O(InterfaceC1571d interfaceC1571d) {
        AbstractC1173c abstractC1173cM1524W = m1524W(4);
        if (abstractC1173cM1524W == null) {
            mo1496g0(interfaceC1571d);
            return;
        }
        C0453s c0453s = this.f2446k;
        c0453s.getClass();
        C0457u sharedDrawScope = AbstractC0459v.m1608q(c0453s).getSharedDrawScope();
        long j7 = this.f9364e;
        long jM3509h = AbstractC1445k.m3509h((int) (j7 >> 32), (int) (j7 & 4294967295L));
        sharedDrawScope.getClass();
        while (abstractC1173cM1524W != null) {
            if (abstractC1173cM1524W instanceof C0419b) {
                C1732b c1732b = sharedDrawScope.f2509c;
                EnumC1594k enumC1594k = c0453s.f2494t;
                C1733a c1733a = (C1733a) c1732b.f7427d;
                InterfaceC1585b interfaceC1585b = c1733a.f7428a;
                c1733a.f7428a = this;
                c1733a.f7429b = enumC1594k;
                c1733a.f7430c = interfaceC1571d;
                c1733a.f7431d = jM3509h;
                interfaceC1571d.mo3719d();
                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.draw.DrawModifier", ((C0419b) abstractC1173cM1524W).f2349o);
                throw new ClassCastException();
            }
            abstractC1173cM1524W = null;
        }
    }

    /* renamed from: P */
    public abstract void mo1492P();

    /* renamed from: Q */
    public final AbstractC0446o0 m1520Q(AbstractC0446o0 abstractC0446o0) {
        C0453s c0453sM1566m = abstractC0446o0.f2446k;
        C0453s c0453s = this.f2446k;
        if (c0453sM1566m == c0453s) {
            AbstractC1173c abstractC1173cMo1494V = abstractC0446o0.mo1494V();
            AbstractC1173c abstractC1173c = mo1494V().f6079c;
            if (!abstractC1173c.f6090n) {
                throw new IllegalStateException("visitLocalAncestors called on an unattached node");
            }
            for (AbstractC1173c abstractC1173c2 = abstractC1173c.f6082f; abstractC1173c2 != null; abstractC1173c2 = abstractC1173c2.f6082f) {
                if ((abstractC1173c2.f6080d & 2) != 0 && abstractC1173c2 == abstractC1173cMo1494V) {
                    return abstractC0446o0;
                }
            }
            return this;
        }
        while (c0453sM1566m.f2486l > c0453s.f2486l) {
            c0453sM1566m = c0453sM1566m.m1566m();
            AbstractC2326h.m5096b(c0453sM1566m);
        }
        C0453s c0453sM1566m2 = c0453s;
        while (c0453sM1566m2.f2486l > c0453sM1566m.f2486l) {
            c0453sM1566m2 = c0453sM1566m2.m1566m();
            AbstractC2326h.m5096b(c0453sM1566m2);
        }
        while (c0453sM1566m != c0453sM1566m2) {
            c0453sM1566m = c0453sM1566m.m1566m();
            c0453sM1566m2 = c0453sM1566m2.m1566m();
            if (c0453sM1566m == null || c0453sM1566m2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (c0453sM1566m2 != c0453s) {
            if (c0453sM1566m != abstractC0446o0.f2446k) {
                return c0453sM1566m.f2497w.f2397b;
            }
            return abstractC0446o0;
        }
        return this;
    }

    /* renamed from: R */
    public final long m1521R(long j7) {
        long j8 = this.f2456u;
        float fM3660b = C1535c.m3660b(j7);
        int i7 = AbstractC1591h.f6996b;
        long jM3508g = AbstractC1445k.m3508g(fM3660b - ((int) (j8 >> 32)), C1535c.m3661c(j7) - ((int) (j8 & 4294967295L)));
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        return interfaceC0452r0 != null ? interfaceC0452r0.mo346a(jM3508g, true) : jM3508g;
    }

    /* renamed from: S */
    public abstract AbstractC0424d0 mo1493S();

    /* renamed from: T */
    public final long m1522T() {
        InterfaceC1585b interfaceC1585b = this.f2451p;
        this.f2446k.f2495u.getClass();
        return interfaceC1585b.mo1590n(AbstractC1589f.f6991a);
    }

    /* renamed from: U */
    public final Object m1523U() {
        C0453s c0453s = this.f2446k;
        if (c0453s.f2497w.m1501d(64)) {
            mo1494V();
            for (AbstractC1173c abstractC1173c = c0453s.f2497w.f2399d; abstractC1173c != null; abstractC1173c = abstractC1173c.f6082f) {
                if ((abstractC1173c.f6080d & 64) != 0) {
                    for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
                        if (abstractC1173c2 instanceof C0419b) {
                            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.layout.ParentDataModifier", ((C0419b) abstractC1173c2).f2349o);
                            throw new ClassCastException();
                        }
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: V */
    public abstract AbstractC1173c mo1494V();

    /* renamed from: W */
    public final AbstractC1173c m1524W(int i7) {
        boolean zM1602j = AbstractC0459v.m1602j(i7);
        AbstractC1173c abstractC1173cMo1494V = mo1494V();
        if (!zM1602j && (abstractC1173cMo1494V = abstractC1173cMo1494V.f6082f) == null) {
            return null;
        }
        for (AbstractC1173c abstractC1173cM1525X = m1525X(zM1602j); abstractC1173cM1525X != null && (abstractC1173cM1525X.f6081e & i7) != 0; abstractC1173cM1525X = abstractC1173cM1525X.f6083g) {
            if ((abstractC1173cM1525X.f6080d & i7) != 0) {
                return abstractC1173cM1525X;
            }
            if (abstractC1173cM1525X == abstractC1173cMo1494V) {
                return null;
            }
        }
        return null;
    }

    /* renamed from: X */
    public final AbstractC1173c m1525X(boolean z6) {
        AbstractC1173c abstractC1173cMo1494V;
        C0434i0 c0434i0 = this.f2446k.f2497w;
        if (c0434i0.f2398c == this) {
            return c0434i0.f2400e;
        }
        if (!z6) {
            AbstractC0446o0 abstractC0446o0 = this.f2448m;
            if (abstractC0446o0 != null) {
                return abstractC0446o0.mo1494V();
            }
            return null;
        }
        AbstractC0446o0 abstractC0446o02 = this.f2448m;
        if (abstractC0446o02 == null || (abstractC1173cMo1494V = abstractC0446o02.mo1494V()) == null) {
            return null;
        }
        return abstractC1173cMo1494V.f6083g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d7, code lost:
    
        if (p011b1.AbstractC0459v.m1600h(r18.m1485a(), p011b1.AbstractC0459v.m1593a(r9, r20)) > 0) goto L48;
     */
    /* renamed from: Y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1526Y(p011b1.C0445o r15, long r16, p011b1.C0429g r18, boolean r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.AbstractC0446o0.m1526Y(b1.o, long, b1.g, boolean, boolean):void");
    }

    /* renamed from: Z */
    public void mo1495Z(C0445o c0445o, long j7, C0429g c0429g, boolean z6, boolean z7) {
        AbstractC0446o0 abstractC0446o0 = this.f2447l;
        if (abstractC0446o0 != null) {
            abstractC0446o0.m1526Y(c0445o, abstractC0446o0.m1521R(j7), c0429g, z6, z7);
        }
    }

    /* renamed from: a0 */
    public final void m1527a0() {
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 != null) {
            interfaceC0452r0.invalidate();
            return;
        }
        AbstractC0446o0 abstractC0446o0 = this.f2448m;
        if (abstractC0446o0 != null) {
            abstractC0446o0.m1527a0();
        }
    }

    @Override // p121p1.InterfaceC1585b
    /* renamed from: b */
    public final float mo1466b() {
        return this.f2446k.f2493s.mo1466b();
    }

    /* renamed from: b0 */
    public final boolean m1528b0() {
        if (this.f2445A != null && this.f2453r <= 0.0f) {
            return true;
        }
        AbstractC0446o0 abstractC0446o0 = this.f2448m;
        if (abstractC0446o0 != null) {
            return abstractC0446o0.m1528b0();
        }
        return false;
    }

    @Override // p188z0.InterfaceC2293b
    /* renamed from: c */
    public final long mo1529c(long j7) {
        long jM1532d0 = m1532d0(j7);
        AndroidComposeView androidComposeView = (AndroidComposeView) AbstractC0459v.m1608q(this.f2446k);
        androidComposeView.m305w();
        return AbstractC1579l.m3742f(androidComposeView.f582O, jM1532d0);
    }

    /* renamed from: c0 */
    public final long m1530c0(InterfaceC2293b interfaceC2293b, long j7) {
        AbstractC0446o0 abstractC0446o0;
        boolean z6 = interfaceC2293b instanceof C2295d;
        if (z6) {
            long jM5066a = ((C2295d) interfaceC2293b).m5066a(this, AbstractC1445k.m3508g(-C1535c.m3660b(j7), -C1535c.m3661c(j7)));
            return AbstractC1445k.m3508g(-C1535c.m3660b(jM5066a), -C1535c.m3661c(jM5066a));
        }
        C2295d c2295d = z6 ? (C2295d) interfaceC2293b : null;
        if (c2295d == null || (abstractC0446o0 = c2295d.f9361c.f2358k) == null) {
            AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator", interfaceC2293b);
            abstractC0446o0 = (AbstractC0446o0) interfaceC2293b;
        }
        abstractC0446o0.m1533e0();
        AbstractC0446o0 abstractC0446o0M1520Q = m1520Q(abstractC0446o0);
        while (abstractC0446o0 != abstractC0446o0M1520Q) {
            j7 = abstractC0446o0.m1538k0(j7);
            abstractC0446o0 = abstractC0446o0.f2448m;
            AbstractC2326h.m5096b(abstractC0446o0);
        }
        return m1514J(abstractC0446o0M1520Q, j7);
    }

    @Override // p188z0.InterfaceC2293b
    /* renamed from: d */
    public final InterfaceC2293b mo1531d() {
        if (!mo1494V().f6090n) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m1533e0();
        return this.f2446k.f2497w.f2398c.f2448m;
    }

    /* renamed from: d0 */
    public final long m1532d0(long j7) {
        if (!mo1494V().f6090n) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        m1533e0();
        for (AbstractC0446o0 abstractC0446o0 = this; abstractC0446o0 != null; abstractC0446o0 = abstractC0446o0.f2448m) {
            j7 = abstractC0446o0.m1538k0(j7);
        }
        return j7;
    }

    /* renamed from: e0 */
    public final void m1533e0() {
        C0418a0 c0418a0 = this.f2446k.f2498x;
        int i7 = c0418a0.f2332a.f2498x.f2333b;
        if (i7 == 3 || i7 == 4) {
            if (c0418a0.f2345n.f2553u) {
                c0418a0.m1447d(true);
            } else {
                c0418a0.m1446c(true);
            }
        }
        if (i7 == 4) {
            C0463x c0463x = c0418a0.f2346o;
            if (c0463x == null || !c0463x.f2534t) {
                c0418a0.m1446c(true);
            } else {
                c0418a0.m1447d(true);
            }
        }
    }

    @Override // p011b1.InterfaceC0456t0
    /* renamed from: f */
    public final boolean mo362f() {
        return (this.f2445A == null || this.f2449n || !this.f2446k.m1577x()) ? false : true;
    }

    /* renamed from: f0 */
    public final void m1534f0() {
        boolean zM1602j = AbstractC0459v.m1602j(128);
        AbstractC1173c abstractC1173cMo1494V = mo1494V();
        if (!zM1602j && (abstractC1173cMo1494V = abstractC1173cMo1494V.f6082f) == null) {
            return;
        }
        for (AbstractC1173c abstractC1173cM1525X = m1525X(zM1602j); abstractC1173cM1525X != null && (abstractC1173cM1525X.f6081e & 128) != 0; abstractC1173cM1525X = abstractC1173cM1525X.f6083g) {
            if ((abstractC1173cM1525X.f6080d & 128) != 0) {
                for (AbstractC1173c abstractC1173c = abstractC1173cM1525X; abstractC1173c != null; abstractC1173c = null) {
                    if (abstractC1173c instanceof C0419b) {
                    }
                }
            }
            if (abstractC1173cM1525X == abstractC1173cMo1494V) {
                return;
            }
        }
    }

    /* renamed from: g0 */
    public abstract void mo1496g0(InterfaceC1571d interfaceC1571d);

    @Override // p121p1.InterfaceC1585b
    public final float getDensity() {
        return this.f2446k.f2493s.getDensity();
    }

    /* renamed from: h0 */
    public final void m1535h0(long j7, InterfaceC2210c interfaceC2210c) {
        m1539l0(interfaceC2210c, false);
        long j8 = this.f2456u;
        int i7 = AbstractC1591h.f6996b;
        if (j8 == j7) {
            return;
        }
        this.f2456u = j7;
        C0453s c0453s = this.f2446k;
        c0453s.f2498x.f2345n.m1615A();
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 != null) {
            interfaceC0452r0.mo350e(j7);
        } else {
            AbstractC0446o0 abstractC0446o0 = this.f2448m;
            if (abstractC0446o0 != null) {
                abstractC0446o0.m1527a0();
            }
        }
        AbstractC0422c0.m1454F(this);
        InterfaceC0454s0 interfaceC0454s0 = c0453s.f2485k;
        if (interfaceC0454s0 != null) {
            ((AndroidComposeView) interfaceC0454s0).m302t(c0453s);
        }
    }

    /* renamed from: i0 */
    public final void m1536i0(C1534b c1534b, boolean z6, boolean z7) {
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 != null) {
            interfaceC0452r0.mo353h(c1534b, false);
        }
        long j7 = this.f2456u;
        int i7 = AbstractC1591h.f6996b;
        float f7 = (int) (j7 >> 32);
        c1534b.f6898a += f7;
        c1534b.f6900c += f7;
        float f8 = (int) (j7 & 4294967295L);
        c1534b.f6899b += f8;
        c1534b.f6901d += f8;
    }

    /* renamed from: j0 */
    public final void m1537j0(AbstractC1173c abstractC1173c, C0445o c0445o, long j7, C0429g c0429g, boolean z6, boolean z7, float f7) {
        if (abstractC1173c == null) {
            mo1495Z(c0445o, j7, c0429g, z6, z7);
            return;
        }
        switch (c0445o.f2440a) {
            case 1:
                for (AbstractC1173c abstractC1173c2 = abstractC1173c; abstractC1173c2 != null; abstractC1173c2 = null) {
                    if (abstractC1173c2 instanceof C0419b) {
                        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.input.pointer.PointerInputModifier", ((C0419b) abstractC1173c2).f2349o);
                        throw new ClassCastException();
                    }
                }
                break;
        }
        m1537j0(AbstractC0459v.m1596d(abstractC1173c, c0445o.m1512a()), c0445o, j7, c0429g, z6, z7, f7);
    }

    /* renamed from: k0 */
    public final long m1538k0(long j7) {
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 != null) {
            j7 = interfaceC0452r0.mo346a(j7, false);
        }
        long j8 = this.f2456u;
        float fM3660b = C1535c.m3660b(j7);
        int i7 = AbstractC1591h.f6996b;
        return AbstractC1445k.m3508g(fM3660b + ((int) (j8 >> 32)), C1535c.m3661c(j7) + ((int) (j8 & 4294967295L)));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x006c A[SYNTHETIC] */
    /* renamed from: l0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1539l0(p186y5.InterfaceC2210c r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.AbstractC0446o0.m1539l0(y5.c, boolean):void");
    }

    @Override // p188z0.InterfaceC2293b
    /* renamed from: m */
    public final boolean mo1540m() {
        return mo1494V().f6090n;
    }

    /* renamed from: m0 */
    public final void m1541m0(boolean z6) {
        InterfaceC0454s0 interfaceC0454s0;
        InterfaceC0452r0 interfaceC0452r0 = this.f2445A;
        if (interfaceC0452r0 == null) {
            if (this.f2450o != null) {
                throw new IllegalStateException("null layer with a non-null layerBlock");
            }
            return;
        }
        InterfaceC2210c interfaceC2210c = this.f2450o;
        if (interfaceC2210c == null) {
            throw new IllegalStateException("updateLayerParameters requires a non-null layerBlock");
        }
        C1581n c1581n = f2441B;
        c1581n.getClass();
        long j7 = AbstractC1575h.f6966a;
        if (!C1573f.m3729c(c1581n.f6974d, j7)) {
            c1581n.f6973c |= 64;
            c1581n.f6974d = j7;
        }
        if (!C1573f.m3729c(c1581n.f6975e, j7)) {
            c1581n.f6973c |= 128;
            c1581n.f6975e = j7;
        }
        if (c1581n.f6976f != 8.0f) {
            c1581n.f6973c |= 2048;
            c1581n.f6976f = 8.0f;
        }
        long j8 = AbstractC1583p.f6980a;
        if (c1581n.f6977g != j8) {
            c1581n.f6973c |= 4096;
            c1581n.f6977g = j8;
        }
        C1372i c1372i = c1581n.f6978h;
        C1372i c1372i2 = AbstractC1579l.f6969a;
        if (!AbstractC2326h.m5095a(c1372i, c1372i2)) {
            c1581n.f6973c |= 8192;
            c1581n.f6978h = c1372i2;
        }
        int i7 = AbstractC1538f.f6922c;
        c1581n.f6973c = 0;
        C0453s c0453s = this.f2446k;
        c1581n.f6979i = c0453s.f2493s;
        long j9 = this.f9364e;
        AbstractC1445k.m3509h((int) (j9 >> 32), (int) (j9 & 4294967295L));
        AbstractC0459v.m1608q(c0453s).getSnapshotObserver().m1592a(this, C0440l0.f2411e, new C0140h0(6, interfaceC2210c));
        C0439l c0439l = this.f2458w;
        if (c0439l == null) {
            c0439l = new C0439l();
            this.f2458w = c0439l;
        }
        c0439l.f2408a = c1581n.f6976f;
        c0439l.f2409b = c1581n.f6977g;
        interfaceC0452r0.mo348c(c1581n, c0453s.f2494t, c0453s.f2493s);
        this.f2453r = 1.0f;
        if (!z6 || (interfaceC0454s0 = c0453s.f2485k) == null) {
            return;
        }
        ((AndroidComposeView) interfaceC0454s0).m302t(c0453s);
    }

    /* renamed from: n0 */
    public final boolean m1542n0(long j7) {
        float fM3660b = C1535c.m3660b(j7);
        if (Float.isInfinite(fM3660b) || Float.isNaN(fM3660b)) {
            return false;
        }
        float fM3661c = C1535c.m3661c(j7);
        return (Float.isInfinite(fM3661c) || Float.isNaN(fM3661c)) ? false : true;
    }

    @Override // p188z0.InterfaceC2293b
    /* renamed from: p */
    public final long mo1543p() {
        return this.f9364e;
    }

    @Override // p188z0.InterfaceC2293b
    /* renamed from: r */
    public final C1536d mo1544r(InterfaceC2293b interfaceC2293b, boolean z6) {
        AbstractC0446o0 abstractC0446o0;
        if (!mo1494V().f6090n) {
            throw new IllegalStateException("LayoutCoordinate operations are only valid when isAttached is true");
        }
        if (!interfaceC2293b.mo1540m()) {
            throw new IllegalStateException(("LayoutCoordinates " + interfaceC2293b + " is not attached!").toString());
        }
        C2295d c2295d = interfaceC2293b instanceof C2295d ? (C2295d) interfaceC2293b : null;
        if (c2295d == null || (abstractC0446o0 = c2295d.f9361c.f2358k) == null) {
            abstractC0446o0 = (AbstractC0446o0) interfaceC2293b;
        }
        abstractC0446o0.m1533e0();
        AbstractC0446o0 abstractC0446o0M1520Q = m1520Q(abstractC0446o0);
        C1534b c1534b = this.f2457v;
        if (c1534b == null) {
            c1534b = new C1534b();
            c1534b.f6898a = 0.0f;
            c1534b.f6899b = 0.0f;
            c1534b.f6900c = 0.0f;
            c1534b.f6901d = 0.0f;
            this.f2457v = c1534b;
        }
        c1534b.f6898a = 0.0f;
        c1534b.f6899b = 0.0f;
        c1534b.f6900c = (int) (interfaceC2293b.mo1543p() >> 32);
        c1534b.f6901d = (int) (interfaceC2293b.mo1543p() & 4294967295L);
        while (abstractC0446o0 != abstractC0446o0M1520Q) {
            abstractC0446o0.m1536i0(c1534b, z6, false);
            if (c1534b.m3658a()) {
                return C1536d.f6907e;
            }
            abstractC0446o0 = abstractC0446o0.f2448m;
            AbstractC2326h.m5096b(abstractC0446o0);
        }
        m1513I(abstractC0446o0M1520Q, c1534b, z6);
        return new C1536d(c1534b.f6898a, c1534b.f6899b, c1534b.f6900c, c1534b.f6901d);
    }
}

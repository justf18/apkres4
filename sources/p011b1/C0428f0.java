package p011b1;

import androidx.compose.p008ui.platform.C0170o2;
import androidx.fragment.app.C0277p;
import p010b0.C0416h;
import p081k0.AbstractC1173c;
import p101m5.AbstractC1445k;
import p120p0.C1581n;
import p121p1.AbstractC1591h;
import p121p1.C1584a;
import p121p1.EnumC1594k;
import p186y5.InterfaceC2208a;
import p187z.AbstractC2233g0;
import p188z0.AbstractC2297f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.f0 */
/* loaded from: classes.dex */
public final class C0428f0 {

    /* renamed from: a */
    public final C0453s f2375a;

    /* renamed from: c */
    public boolean f2377c;

    /* renamed from: h */
    public C1584a f2382h;

    /* renamed from: b */
    public final C0170o2 f2376b = new C0170o2(9);

    /* renamed from: d */
    public final C0170o2 f2378d = new C0170o2(11);

    /* renamed from: e */
    public final C0416h f2379e = new C0416h(new C0453s[16]);

    /* renamed from: f */
    public final long f2380f = 1;

    /* renamed from: g */
    public final C0416h f2381g = new C0416h(new C0426e0[16]);

    public C0428f0(C0453s c0453s) {
        this.f2375a = c0453s;
    }

    /* renamed from: f */
    public static boolean m1469f(C0453s c0453s) {
        C0465y c0465y = c0453s.f2498x.f2345n;
        return c0465y.f2545m == 1 || c0465y.f2550r.m1584e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1470a(boolean r7) {
        /*
            r6 = this;
            r0 = 1
            androidx.compose.ui.platform.o2 r1 = r6.f2378d
            if (r7 == 0) goto L13
            java.lang.Object r7 = r1.f862d
            b0.h r7 = (p010b0.C0416h) r7
            r7.m1431f()
            b1.s r2 = r6.f2375a
            r7.m1427b(r2)
            r2.f2473B = r0
        L13:
            java.lang.Object r7 = r1.f862d
            b0.h r7 = (p010b0.C0416h) r7
            java.lang.Object[] r2 = r7.f2329c
            int r3 = r7.f2331e
            r4 = 0
            b1.q0 r5 = p011b1.C0450q0.f2464b
            java.util.Arrays.sort(r2, r4, r3, r5)
            int r2 = r7.f2331e
            java.lang.Object r3 = r1.f863e
            b1.s[] r3 = (p011b1.C0453s[]) r3
            if (r3 == 0) goto L2c
            int r5 = r3.length
            if (r5 >= r2) goto L34
        L2c:
            r3 = 16
            int r3 = java.lang.Math.max(r3, r2)
            b1.s[] r3 = new p011b1.C0453s[r3]
        L34:
            r5 = 0
            r1.f863e = r5
        L37:
            if (r4 >= r2) goto L42
            java.lang.Object[] r5 = r7.f2329c
            r5 = r5[r4]
            r3[r4] = r5
            int r4 = r4 + 1
            goto L37
        L42:
            r7.m1431f()
            int r2 = r2 - r0
        L46:
            r7 = -1
            if (r7 >= r2) goto L58
            r7 = r3[r2]
            p193z5.AbstractC2326h.m5096b(r7)
            boolean r0 = r7.f2473B
            if (r0 == 0) goto L55
            androidx.compose.p008ui.platform.C0170o2.m569t(r7)
        L55:
            int r2 = r2 + (-1)
            goto L46
        L58:
            r1.f863e = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0428f0.m1470a(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1471b(p011b1.C0453s r6, p121p1.C1584a r7) {
        /*
            r5 = this;
            b1.s r0 = r6.f2479e
            b1.a0 r1 = r6.f2498x
            r2 = 0
            if (r0 != 0) goto L8
            return r2
        L8:
            if (r7 == 0) goto L1a
            if (r0 == 0) goto L18
            b1.x r0 = r1.f2346o
            p193z5.AbstractC2326h.m5096b(r0)
            long r3 = r7.f6985a
            boolean r7 = r0.m1612C(r3)
            goto L2f
        L18:
            r7 = r2
            goto L2f
        L1a:
            b1.x r7 = r1.f2346o
            if (r7 == 0) goto L21
            p1.a r1 = r7.f2528n
            goto L22
        L21:
            r1 = 0
        L22:
            if (r1 == 0) goto L18
            if (r0 == 0) goto L18
            p193z5.AbstractC2326h.m5096b(r7)
            long r0 = r1.f6985a
            boolean r7 = r7.m1612C(r0)
        L2f:
            b1.s r0 = r6.m1566m()
            if (r7 == 0) goto L54
            if (r0 == 0) goto L54
            b1.s r1 = r0.f2479e
            if (r1 != 0) goto L3f
            r5.m1483o(r0, r2)
            return r7
        L3f:
            int r1 = r6.m1565l()
            r3 = 1
            if (r1 != r3) goto L4a
            r5.m1481m(r0, r2)
            return r7
        L4a:
            int r6 = r6.m1565l()
            r1 = 2
            if (r6 != r1) goto L54
            r5.m1480l(r0, r2)
        L54:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0428f0.m1471b(b1.s, p1.a):boolean");
    }

    /* renamed from: c */
    public final boolean m1472c(C0453s c0453s, C1584a c1584a) {
        boolean zM1546C;
        if (c1584a != null) {
            if (c0453s.f2475D == 3) {
                c0453s.m1558b();
            }
            zM1546C = c0453s.f2498x.f2345n.m1618D(c1584a.f6985a);
        } else {
            zM1546C = C0453s.m1546C(c0453s);
        }
        C0453s c0453sM1566m = c0453s.m1566m();
        if (zM1546C && c0453sM1566m != null) {
            int i7 = c0453s.f2498x.f2345n.f2545m;
            if (i7 == 1) {
                m1483o(c0453sM1566m, false);
                return zM1546C;
            }
            if (i7 == 2) {
                m1482n(c0453sM1566m, false);
            }
        }
        return zM1546C;
    }

    /* renamed from: d */
    public final void m1473d(C0453s c0453s, boolean z6) {
        C0170o2 c0170o2 = this.f2376b;
        if (((C0468z0) ((C0170o2) (z6 ? c0170o2.f862d : c0170o2.f863e)).f863e).isEmpty()) {
            return;
        }
        if (!this.f2377c) {
            throw new IllegalStateException("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        C0418a0 c0418a0 = c0453s.f2498x;
        if (z6 ? c0418a0.f2337f : c0418a0.f2334c) {
            throw new IllegalArgumentException("node not yet measured");
        }
        m1474e(c0453s, z6);
    }

    /* renamed from: e */
    public final void m1474e(C0453s c0453s, boolean z6) {
        C0463x c0463x;
        C0455t c0455t;
        C0416h c0416hM1570q = c0453s.m1570q();
        int i7 = c0416hM1570q.f2331e;
        C0170o2 c0170o2 = this.f2376b;
        boolean z7 = true;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                if ((!z6 && m1469f(c0453s2)) || (z6 && (c0453s2.m1565l() == 1 || ((c0463x = c0453s2.f2498x.f2346o) != null && (c0455t = c0463x.f2531q) != null && c0455t.m1584e())))) {
                    boolean zM1604l = AbstractC0459v.m1604l(c0453s2);
                    C0418a0 c0418a0 = c0453s2.f2498x;
                    if (zM1604l && !z6) {
                        if (c0418a0.f2337f && ((C0468z0) ((C0170o2) c0170o2.f862d).f863e).contains(c0453s2)) {
                            m1477i(c0453s2, true, false);
                        } else {
                            m1473d(c0453s2, true);
                        }
                    }
                    if (z6 ? c0418a0.f2337f : c0418a0.f2334c) {
                        boolean zContains = ((C0468z0) ((C0170o2) c0170o2.f862d).f863e).contains(c0453s2);
                        if (!z6) {
                            zContains = zContains || ((C0468z0) ((C0170o2) c0170o2.f863e).f863e).contains(c0453s2);
                        }
                        if (zContains) {
                            m1477i(c0453s2, z6, false);
                        }
                    }
                    if (!(z6 ? c0418a0.f2337f : c0418a0.f2334c)) {
                        m1474e(c0453s2, z6);
                    }
                }
                i8++;
            } while (i8 < i7);
        }
        C0418a0 c0418a02 = c0453s.f2498x;
        if (z6 ? c0418a02.f2337f : c0418a02.f2334c) {
            boolean zContains2 = ((C0468z0) ((C0170o2) c0170o2.f862d).f863e).contains(c0453s);
            if (z6) {
                z7 = zContains2;
            } else if (!zContains2 && !((C0468z0) ((C0170o2) c0170o2.f863e).f863e).contains(c0453s)) {
                z7 = false;
            }
            if (z7) {
                m1477i(c0453s, z6, false);
            }
        }
    }

    /* renamed from: g */
    public final boolean m1475g(InterfaceC2208a interfaceC2208a) {
        boolean z6;
        AbstractC1173c abstractC1173c;
        C0453s c0453s;
        C0170o2 c0170o2 = this.f2376b;
        C0453s c0453s2 = this.f2375a;
        if (!c0453s2.m1577x()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
        }
        if (!c0453s2.m1578y()) {
            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
        }
        if (this.f2377c) {
            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
        }
        int i7 = 0;
        if (this.f2382h != null) {
            this.f2377c = true;
            try {
                if (c0170o2.m581M()) {
                    z6 = false;
                    while (true) {
                        boolean zM581M = c0170o2.m581M();
                        C0170o2 c0170o22 = (C0170o2) c0170o2.f862d;
                        if (!zM581M) {
                            break;
                        }
                        boolean zIsEmpty = ((C0468z0) c0170o22.f863e).isEmpty();
                        boolean z7 = !zIsEmpty;
                        if (zIsEmpty) {
                            C0170o2 c0170o23 = (C0170o2) c0170o2.f863e;
                            C0453s c0453s3 = (C0453s) ((C0468z0) c0170o23.f863e).first();
                            c0170o23.m588T(c0453s3);
                            c0453s = c0453s3;
                        } else {
                            c0453s = (C0453s) ((C0468z0) c0170o22.f863e).first();
                            c0170o22.m588T(c0453s);
                        }
                        boolean zM1477i = m1477i(c0453s, z7, true);
                        if (c0453s == c0453s2 && zM1477i) {
                            z6 = true;
                        }
                    }
                    if (interfaceC2208a != null) {
                        interfaceC2208a.invoke();
                    }
                } else {
                    z6 = false;
                }
                this.f2377c = false;
            } catch (Throwable th) {
                this.f2377c = false;
                throw th;
            }
        } else {
            z6 = false;
        }
        C0416h c0416h = this.f2379e;
        int i8 = c0416h.f2331e;
        if (i8 > 0) {
            Object[] objArr = c0416h.f2329c;
            do {
                C0433i c0433i = ((C0453s) objArr[i7]).f2497w.f2397b;
                boolean zM1602j = AbstractC0459v.m1602j(128);
                if (zM1602j) {
                    abstractC1173c = c0433i.f2394F;
                } else {
                    abstractC1173c = c0433i.f2394F.f6082f;
                    if (abstractC1173c != null) {
                    }
                    i7++;
                }
                C1581n c1581n = AbstractC0446o0.f2441B;
                for (AbstractC1173c abstractC1173cM1525X = c0433i.m1525X(zM1602j); abstractC1173cM1525X != null && (abstractC1173cM1525X.f6081e & 128) != 0; abstractC1173cM1525X = abstractC1173cM1525X.f6083g) {
                    if ((abstractC1173cM1525X.f6080d & 128) != 0) {
                        for (AbstractC1173c abstractC1173c2 = abstractC1173cM1525X; abstractC1173c2 != null; abstractC1173c2 = null) {
                            if (abstractC1173c2 instanceof C0419b) {
                            }
                        }
                    }
                    if (abstractC1173cM1525X == abstractC1173c) {
                        break;
                    }
                }
                i7++;
            } while (i7 < i8);
        }
        c0416h.m1431f();
        return z6;
    }

    /* renamed from: h */
    public final void m1476h() {
        C0170o2 c0170o2 = this.f2376b;
        if (c0170o2.m581M()) {
            C0453s c0453s = this.f2375a;
            if (!c0453s.m1577x()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unattached root");
            }
            if (!c0453s.m1578y()) {
                throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root");
            }
            if (this.f2377c) {
                throw new IllegalArgumentException("performMeasureAndLayout called during measure layout");
            }
            if (this.f2382h != null) {
                this.f2377c = true;
                try {
                    if (!((C0468z0) ((C0170o2) c0170o2.f862d).f863e).isEmpty()) {
                        if (c0453s.f2479e != null) {
                            m1479k(c0453s, true);
                        } else {
                            m1478j(c0453s);
                        }
                    }
                    m1479k(c0453s, false);
                    this.f2377c = false;
                } catch (Throwable th) {
                    this.f2377c = false;
                    throw th;
                }
            }
        }
    }

    /* renamed from: i */
    public final boolean m1477i(C0453s c0453s, boolean z6, boolean z7) {
        C1584a c1584a;
        boolean zM1471b;
        boolean zM1472c;
        C0453s c0453sM1566m;
        C0453s c0453sM1566m2;
        AbstractC2297f placementScope;
        C0433i c0433i;
        C0453s c0453sM1566m3;
        C0463x c0463x;
        C0455t c0455t;
        C0463x c0463x2;
        C0455t c0455t2;
        boolean z8 = c0453s.f2474C;
        C0418a0 c0418a0 = c0453s.f2498x;
        int i7 = 0;
        byte b6 = 0;
        byte b7 = 0;
        if (z8 || (!c0453s.m1578y() && !c0418a0.f2345n.f2549q && ((!c0418a0.f2334c || !m1469f(c0453s)) && !AbstractC2326h.m5095a(c0453s.m1579z(), Boolean.TRUE) && ((!c0418a0.f2337f || (c0453s.m1565l() != 1 && ((c0463x2 = c0418a0.f2346o) == null || (c0455t2 = c0463x2.f2531q) == null || !c0455t2.m1584e()))) && !c0418a0.f2345n.f2550r.m1584e() && ((c0463x = c0418a0.f2346o) == null || (c0455t = c0463x.f2531q) == null || !c0455t.m1584e()))))) {
            return false;
        }
        boolean z9 = c0418a0.f2337f;
        C0465y c0465y = c0418a0.f2345n;
        C0453s c0453s2 = this.f2375a;
        if (z9 || c0418a0.f2334c) {
            if (c0453s == c0453s2) {
                c1584a = this.f2382h;
                AbstractC2326h.m5096b(c1584a);
            } else {
                c1584a = null;
            }
            zM1471b = (c0418a0.f2337f && z6) ? m1471b(c0453s, c1584a) : false;
            zM1472c = m1472c(c0453s, c1584a);
        } else {
            zM1472c = false;
            zM1471b = false;
        }
        if (z7) {
            if ((zM1471b || c0418a0.f2338g) && AbstractC2326h.m5095a(c0453s.m1579z(), Boolean.TRUE) && z6) {
                if (c0453s.f2475D == 3) {
                    c0453s.m1559e();
                }
                C0463x c0463x3 = c0418a0.f2346o;
                AbstractC2326h.m5096b(c0463x3);
                try {
                    c0463x3.f2522h = true;
                    if (!c0463x3.f2526l) {
                        throw new IllegalStateException("replace() called on item that was not placed");
                    }
                    c0463x3.f2535u = false;
                    boolean z10 = c0463x3.f2530p;
                    c0463x3.mo1467v(c0463x3.f2529o, null);
                    if (z10 && !c0463x3.f2535u && (c0453sM1566m = c0463x3.f2536v.f2332a.m1566m()) != null) {
                        C0453s.m1547D(c0453sM1566m);
                    }
                } finally {
                    c0463x3.f2522h = false;
                }
            }
            if (c0418a0.f2335d && (c0453s == c0453s2 || ((c0453sM1566m3 = c0453s.m1566m()) != null && c0453sM1566m3.m1578y() && c0418a0.f2345n.f2549q))) {
                if (c0453s == c0453s2) {
                    if (c0453s.f2475D == 3) {
                        c0453s.m1559e();
                    }
                    C0453s c0453sM1566m4 = c0453s.m1566m();
                    if (c0453sM1566m4 == null || (c0433i = c0453sM1566m4.f2497w.f2397b) == null || (placementScope = c0433i.f2356j) == null) {
                        placementScope = AbstractC0459v.m1608q(c0453s).getPlacementScope();
                    }
                    placementScope.getClass();
                    long jM3507f = AbstractC1445k.m3507f(0, 0);
                    if (placementScope.mo5064a() == EnumC1594k.f7007c || placementScope.mo5065b() == 0) {
                        long j7 = c0465y.f9366g;
                        int i8 = AbstractC1591h.f6996b;
                        c0465y.mo1467v(AbstractC1445k.m3507f(((int) (jM3507f >> 32)) + ((int) (j7 >> 32)), ((int) (jM3507f & 4294967295L)) + ((int) (j7 & 4294967295L))), null);
                    } else {
                        int iMo5065b = placementScope.mo5065b() - c0465y.f9362c;
                        int i9 = AbstractC1591h.f6996b;
                        long jM3507f2 = AbstractC1445k.m3507f(iMo5065b - ((int) (jM3507f >> 32)), (int) (jM3507f & 4294967295L));
                        long j8 = c0465y.f9366g;
                        c0465y.mo1467v(AbstractC1445k.m3507f(((int) (jM3507f2 >> 32)) + ((int) (j8 >> 32)), ((int) (jM3507f2 & 4294967295L)) + ((int) (j8 & 4294967295L))), null);
                    }
                } else {
                    if (c0453s.f2475D == 3) {
                        c0453s.m1559e();
                    }
                    c0465y.getClass();
                    try {
                        c0465y.f2540h = true;
                        if (!c0465y.f2544l) {
                            throw new IllegalStateException("replace called on unplaced item");
                        }
                        boolean z11 = c0465y.f2548p;
                        c0465y.m1617C(c0465y.f2546n, c0465y.f2547o);
                        if (z11 && !c0465y.f2556x && (c0453sM1566m2 = c0465y.f2539B.f2332a.m1566m()) != null) {
                            c0453sM1566m2.m1553F(false);
                        }
                    } finally {
                        c0465y.f2540h = false;
                    }
                }
                ((C0416h) this.f2378d.f862d).m1427b(c0453s);
                c0453s.f2473B = true;
            }
        }
        C0416h c0416h = this.f2381g;
        if (c0416h.m1434i()) {
            int i10 = c0416h.f2331e;
            if (i10 > 0) {
                Object[] objArr = c0416h.f2329c;
                do {
                    C0426e0 c0426e0 = (C0426e0) objArr[i7];
                    C0453s c0453s3 = c0426e0.f2369a;
                    boolean z12 = c0426e0.f2371c;
                    if (c0453s3.m1577x()) {
                        if (c0426e0.f2370b) {
                            m1481m(c0453s3, z12);
                        } else {
                            m1483o(c0453s3, z12);
                        }
                    }
                    i7++;
                } while (i7 < i10);
            }
            c0416h.m1431f();
        }
        return zM1472c;
    }

    /* renamed from: j */
    public final void m1478j(C0453s c0453s) {
        C0416h c0416hM1570q = c0453s.m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1570q.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                if (m1469f(c0453s2)) {
                    if (AbstractC0459v.m1604l(c0453s2)) {
                        m1479k(c0453s2, true);
                    } else {
                        m1478j(c0453s2);
                    }
                }
                i8++;
            } while (i8 < i7);
        }
    }

    /* renamed from: k */
    public final void m1479k(C0453s c0453s, boolean z6) {
        C1584a c1584a;
        if (c0453s == this.f2375a) {
            c1584a = this.f2382h;
            AbstractC2326h.m5096b(c1584a);
        } else {
            c1584a = null;
        }
        if (z6) {
            m1471b(c0453s, c1584a);
        } else {
            m1472c(c0453s, c1584a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1480l(p011b1.C0453s r6, boolean r7) {
        /*
            r5 = this;
            b1.a0 r0 = r6.f2498x
            int r1 = r0.f2333b
            int r1 = p187z.AbstractC2233g0.m4899f(r1)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L7e
            r4 = 2
            if (r1 == r4) goto L1e
            r4 = 3
            if (r1 == r4) goto L7e
            r4 = 4
            if (r1 != r4) goto L18
            goto L1e
        L18:
            androidx.fragment.app.p r6 = new androidx.fragment.app.p
            r6.<init>()
            throw r6
        L1e:
            boolean r1 = r0.f2337f
            if (r1 != 0) goto L26
            boolean r1 = r0.f2338g
            if (r1 == 0) goto L29
        L26:
            if (r7 != 0) goto L29
            goto L7e
        L29:
            r0.f2338g = r3
            r0.f2339h = r3
            r0.f2335d = r3
            r0.f2336e = r3
            boolean r7 = r6.f2474C
            if (r7 == 0) goto L36
            goto L7e
        L36:
            b1.s r7 = r6.m1566m()
            java.lang.Boolean r0 = r6.m1579z()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = p193z5.AbstractC2326h.m5095a(r0, r1)
            androidx.compose.ui.platform.o2 r1 = r5.f2376b
            if (r0 == 0) goto L5e
            if (r7 == 0) goto L51
            b1.a0 r0 = r7.f2498x
            boolean r0 = r0.f2337f
            if (r0 != r3) goto L51
            goto L5e
        L51:
            if (r7 == 0) goto L5a
            b1.a0 r0 = r7.f2498x
            boolean r0 = r0.f2338g
            if (r0 != r3) goto L5a
            goto L5e
        L5a:
            r1.m604p(r6, r3)
            goto L79
        L5e:
            boolean r0 = r6.m1578y()
            if (r0 == 0) goto L79
            if (r7 == 0) goto L6d
            b1.a0 r0 = r7.f2498x
            boolean r0 = r0.f2335d
            if (r0 != r3) goto L6d
            goto L79
        L6d:
            if (r7 == 0) goto L76
            b1.a0 r7 = r7.f2498x
            boolean r7 = r7.f2334c
            if (r7 != r3) goto L76
            goto L79
        L76:
            r1.m604p(r6, r2)
        L79:
            boolean r6 = r5.f2377c
            if (r6 != 0) goto L7e
            return r3
        L7e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0428f0.m1480l(b1.s, boolean):boolean");
    }

    /* renamed from: m */
    public final boolean m1481m(C0453s c0453s, boolean z6) {
        C0453s c0453sM1566m;
        C0453s c0453sM1566m2;
        C0463x c0463x;
        C0455t c0455t;
        C0453s c0453s2 = c0453s.f2479e;
        C0418a0 c0418a0 = c0453s.f2498x;
        if (c0453s2 == null) {
            throw new IllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iM4899f = AbstractC2233g0.m4899f(c0418a0.f2333b);
        if (iM4899f != 0) {
            if (iM4899f != 1) {
                if (iM4899f != 2 && iM4899f != 3) {
                    if (iM4899f != 4) {
                        throw new C0277p();
                    }
                    if (!c0418a0.f2337f || z6) {
                        c0418a0.f2337f = true;
                        c0418a0.f2334c = true;
                        if (!c0453s.f2474C) {
                            boolean zM5095a = AbstractC2326h.m5095a(c0453s.m1579z(), Boolean.TRUE);
                            C0170o2 c0170o2 = this.f2376b;
                            if ((zM5095a || (c0418a0.f2337f && (c0453s.m1565l() == 1 || !((c0463x = c0418a0.f2346o) == null || (c0455t = c0463x.f2531q) == null || !c0455t.m1584e())))) && ((c0453sM1566m = c0453s.m1566m()) == null || !c0453sM1566m.f2498x.f2337f)) {
                                c0170o2.m604p(c0453s, true);
                            } else if ((c0453s.m1578y() || (c0418a0.f2334c && m1469f(c0453s))) && ((c0453sM1566m2 = c0453s.m1566m()) == null || !c0453sM1566m2.f2498x.f2334c)) {
                                c0170o2.m604p(c0453s, false);
                            }
                            if (!this.f2377c) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }
        this.f2381g.m1427b(new C0426e0(c0453s, true, z6));
        return false;
    }

    /* renamed from: n */
    public final boolean m1482n(C0453s c0453s, boolean z6) {
        C0453s c0453sM1566m;
        C0418a0 c0418a0 = c0453s.f2498x;
        int iM4899f = AbstractC2233g0.m4899f(c0418a0.f2333b);
        if (iM4899f != 0 && iM4899f != 1 && iM4899f != 2 && iM4899f != 3) {
            if (iM4899f != 4) {
                throw new C0277p();
            }
            if (z6 || c0453s.m1578y() != c0418a0.f2345n.f2549q || (!c0418a0.f2334c && !c0418a0.f2335d)) {
                c0418a0.f2335d = true;
                c0418a0.f2336e = true;
                if (!c0453s.f2474C) {
                    if (c0418a0.f2345n.f2549q && (((c0453sM1566m = c0453s.m1566m()) == null || !c0453sM1566m.f2498x.f2335d) && (c0453sM1566m == null || !c0453sM1566m.f2498x.f2334c))) {
                        this.f2376b.m604p(c0453s, false);
                    }
                    if (!this.f2377c) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: o */
    public final boolean m1483o(C0453s c0453s, boolean z6) {
        C0453s c0453sM1566m;
        C0418a0 c0418a0 = c0453s.f2498x;
        C0418a0 c0418a02 = c0453s.f2498x;
        int iM4899f = AbstractC2233g0.m4899f(c0418a0.f2333b);
        if (iM4899f != 0 && iM4899f != 1) {
            if (iM4899f == 2 || iM4899f == 3) {
                this.f2381g.m1427b(new C0426e0(c0453s, false, z6));
            } else {
                if (iM4899f != 4) {
                    throw new C0277p();
                }
                if (!c0418a02.f2334c || z6) {
                    c0418a02.f2334c = true;
                    if (!c0453s.f2474C) {
                        if ((c0453s.m1578y() || (c0418a02.f2334c && m1469f(c0453s))) && ((c0453sM1566m = c0453s.m1566m()) == null || !c0453sM1566m.f2498x.f2334c)) {
                            this.f2376b.m604p(c0453s, false);
                        }
                        if (!this.f2377c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* renamed from: p */
    public final void m1484p(long j7) {
        C1584a c1584a = this.f2382h;
        if (c1584a != null && c1584a.f6985a == j7) {
            return;
        }
        if (this.f2377c) {
            throw new IllegalArgumentException("updateRootConstraints called while measuring");
        }
        this.f2382h = new C1584a(j7);
        C0453s c0453s = this.f2375a;
        C0453s c0453s2 = c0453s.f2479e;
        C0418a0 c0418a0 = c0453s.f2498x;
        if (c0453s2 != null) {
            c0418a0.f2337f = true;
        }
        c0418a0.f2334c = true;
        this.f2376b.m604p(c0453s, c0453s2 != null);
    }
}

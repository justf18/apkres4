package p011b1;

import java.util.LinkedHashSet;
import java.util.List;
import p010b0.C0416h;
import p012b2.C0482g0;
import p081k0.AbstractC1173c;
import p087l.C1318u;
import p104n0.C1493g;
import p121p1.AbstractC1591h;
import p121p1.C1586c;
import p188z0.AbstractC2292a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.v */
/* loaded from: classes.dex */
public abstract class AbstractC0459v {

    /* renamed from: a */
    public static final C1586c f2518a = new C1586c(1.0f, 1.0f);

    /* renamed from: a */
    public static final long m1593a(float f7, boolean z6) {
        return ((z6 ? 1L : 0L) & 4294967295L) | (Float.floatToIntBits(f7) << 32);
    }

    /* renamed from: b */
    public static final void m1594b(C0416h c0416h, AbstractC1173c abstractC1173c) {
        C0416h c0416hM1570q = m1606o(abstractC1173c).m1570q();
        int i7 = c0416hM1570q.f2331e;
        if (i7 > 0) {
            int i8 = i7 - 1;
            Object[] objArr = c0416hM1570q.f2329c;
            do {
                c0416h.m1427b(((C0453s) objArr[i8]).f2497w.f2400e);
                i8--;
            } while (i8 >= 0);
        }
    }

    /* renamed from: c */
    public static final int m1595c(AbstractC0422c0 abstractC0422c0, AbstractC2292a abstractC2292a) {
        long j7;
        AbstractC0422c0 abstractC0422c0Mo1456A = abstractC0422c0.mo1456A();
        if (abstractC0422c0Mo1456A == null) {
            throw new IllegalStateException(("Child of " + abstractC0422c0 + " cannot be null when calculating alignment line").toString());
        }
        abstractC0422c0.mo1459D();
        int iM1463z = abstractC0422c0Mo1456A.m1463z(abstractC2292a);
        if (iM1463z == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        abstractC0422c0Mo1456A.f2354h = true;
        abstractC0422c0.f2355i = true;
        abstractC0422c0.mo1461H();
        abstractC0422c0Mo1456A.f2354h = false;
        abstractC0422c0.f2355i = false;
        if (abstractC2292a instanceof AbstractC2292a) {
            long jMo1460E = abstractC0422c0Mo1456A.mo1460E();
            int i7 = AbstractC1591h.f6996b;
            j7 = jMo1460E & 4294967295L;
        } else {
            long jMo1460E2 = abstractC0422c0Mo1456A.mo1460E();
            int i8 = AbstractC1591h.f6996b;
            j7 = jMo1460E2 >> 32;
        }
        return iM1463z + ((int) j7);
    }

    /* renamed from: d */
    public static final AbstractC1173c m1596d(InterfaceC0421c interfaceC0421c, int i7) {
        AbstractC1173c abstractC1173c = ((AbstractC1173c) interfaceC0421c).f6079c.f6083g;
        if (abstractC1173c == null || (abstractC1173c.f6081e & i7) == 0) {
            return null;
        }
        while (abstractC1173c != null) {
            int i8 = abstractC1173c.f6080d;
            if ((i8 & 2) != 0) {
                return null;
            }
            if ((i8 & i7) != 0) {
                return abstractC1173c;
            }
            abstractC1173c = abstractC1173c.f6083g;
        }
        return null;
    }

    /* renamed from: e */
    public static final void m1597e(AbstractC1173c abstractC1173c) {
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("autoInvalidateInsertedNode called on unattached node");
        }
        m1598f(abstractC1173c, abstractC1173c.f6080d, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public static final void m1598f(AbstractC1173c abstractC1173c, int i7, int i8) {
        if (i8 == 0) {
            abstractC1173c.getClass();
        }
        if ((i7 & 2) != 0 && (abstractC1173c instanceof C0419b)) {
            m1606o((C0419b) abstractC1173c).m1574u();
            if (i8 == 2) {
                AbstractC0446o0 abstractC0446o0M1605n = m1605n(abstractC1173c, 2);
                abstractC0446o0M1605n.f2449n = true;
                abstractC0446o0M1605n.f2460y.invoke();
                if (abstractC0446o0M1605n.f2445A != null) {
                    abstractC0446o0M1605n.m1539l0(null, false);
                }
            }
        }
        if ((i7 & 256) != 0 && (abstractC1173c instanceof C0419b)) {
            m1606o(abstractC1173c).m1574u();
        }
        if ((i7 & 4) != 0 && (abstractC1173c instanceof C0419b)) {
            m1603k((C0419b) abstractC1173c);
        }
        if ((i7 & 8) != 0 && (abstractC1173c instanceof InterfaceC0462w0)) {
            m1606o((InterfaceC0462w0) abstractC1173c).m1575v();
        }
        if ((i7 & 64) != 0 && (abstractC1173c instanceof C0419b)) {
            m1606o((C0419b) abstractC1173c).f2498x.f2345n.getClass();
        }
        if ((i7 & 1024) != 0 && (abstractC1173c instanceof C1493g)) {
            if (i8 == 2) {
                abstractC1173c.mo3061h();
            } else {
                C0482g0 c0482g0 = (C0482g0) ((C1318u) m1607p(abstractC1173c).getFocusOwner()).f6439b;
                c0482g0.m1656f((LinkedHashSet) c0482g0.f2675c, (C1493g) abstractC1173c);
            }
        }
        if ((i7 & 2048) != 0 && (abstractC1173c instanceof C0419b)) {
            ((C0419b) abstractC1173c).getClass();
            throw new IllegalStateException("applyFocusProperties called on wrong node");
        }
        if ((i7 & 4096) == 0 || !(abstractC1173c instanceof C0419b)) {
            return;
        }
        C0419b c0419b = (C0419b) abstractC1173c;
        C0482g0 c0482g02 = (C0482g0) ((C1318u) m1607p(c0419b).getFocusOwner()).f6439b;
        c0482g02.m1656f((LinkedHashSet) c0482g02.f2676d, c0419b);
    }

    /* renamed from: g */
    public static final void m1599g(AbstractC1173c abstractC1173c) {
        if (!abstractC1173c.f6090n) {
            throw new IllegalStateException("autoInvalidateUpdatedNode called on unattached node");
        }
        m1598f(abstractC1173c, abstractC1173c.f6080d, 0);
    }

    /* renamed from: h */
    public static final int m1600h(long j7, long j8) {
        boolean z6 = ((int) (j7 & 4294967295L)) != 0;
        return z6 != (((int) (4294967295L & j8)) != 0) ? z6 ? -1 : 1 : (int) Math.signum(Float.intBitsToFloat((int) (j7 >> 32)) - Float.intBitsToFloat((int) (j8 >> 32)));
    }

    /* renamed from: i */
    public static final int m1601i(int[] iArr) {
        return Math.min(iArr[2] - iArr[0], iArr[3] - iArr[1]);
    }

    /* renamed from: j */
    public static final boolean m1602j(int i7) {
        return (i7 & 128) != 0;
    }

    /* renamed from: k */
    public static final void m1603k(C0419b c0419b) {
        if (c0419b.f6079c.f6090n) {
            m1605n(c0419b, 1).m1527a0();
        }
    }

    /* renamed from: l */
    public static final boolean m1604l(C0453s c0453s) {
        if (c0453s.f2479e == null) {
            return false;
        }
        C0453s c0453sM1566m = c0453s.m1566m();
        if ((c0453sM1566m != null ? c0453sM1566m.f2479e : null) == null) {
            return true;
        }
        c0453s.f2498x.getClass();
        return false;
    }

    /* renamed from: n */
    public static final AbstractC0446o0 m1605n(InterfaceC0421c interfaceC0421c, int i7) {
        AbstractC0446o0 abstractC0446o0 = ((AbstractC1173c) interfaceC0421c).f6079c.f6085i;
        AbstractC2326h.m5096b(abstractC0446o0);
        if (abstractC0446o0.mo1494V() != interfaceC0421c || !m1602j(i7)) {
            return abstractC0446o0;
        }
        AbstractC0446o0 abstractC0446o02 = abstractC0446o0.f2447l;
        AbstractC2326h.m5096b(abstractC0446o02);
        return abstractC0446o02;
    }

    /* renamed from: o */
    public static final C0453s m1606o(InterfaceC0421c interfaceC0421c) {
        AbstractC0446o0 abstractC0446o0 = ((AbstractC1173c) interfaceC0421c).f6079c.f6085i;
        if (abstractC0446o0 != null) {
            return abstractC0446o0.f2446k;
        }
        throw new IllegalStateException("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    /* renamed from: p */
    public static final InterfaceC0454s0 m1607p(InterfaceC0421c interfaceC0421c) {
        InterfaceC0454s0 interfaceC0454s0 = m1606o(interfaceC0421c).f2485k;
        if (interfaceC0454s0 != null) {
            return interfaceC0454s0;
        }
        throw new IllegalStateException("This node does not have an owner.");
    }

    /* renamed from: q */
    public static final InterfaceC0454s0 m1608q(C0453s c0453s) {
        InterfaceC0454s0 interfaceC0454s0 = c0453s.f2485k;
        if (interfaceC0454s0 != null) {
            return interfaceC0454s0;
        }
        throw new IllegalStateException("LayoutNode should be attached to an owner");
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x001a, code lost:
    
        continue;
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m1609r(p096m0.C1424d r4, p186y5.InterfaceC2210c r5) {
        /*
            k0.c r4 = r4.f6079c
            boolean r0 = r4.f6090n
            if (r0 == 0) goto L69
            b0.h r0 = new b0.h
            r1 = 16
            k0.c[] r1 = new p081k0.AbstractC1173c[r1]
            r0.<init>(r1)
            k0.c r1 = r4.f6083g
            if (r1 != 0) goto L17
            m1594b(r0, r4)
            goto L1a
        L17:
            r0.m1427b(r1)
        L1a:
            boolean r4 = r0.m1434i()
            if (r4 == 0) goto L68
            int r4 = r0.f2331e
            r1 = 1
            int r4 = r4 - r1
            java.lang.Object r4 = r0.m1435j(r4)
            k0.c r4 = (p081k0.AbstractC1173c) r4
            int r2 = r4.f6081e
            r3 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r3
            if (r2 != 0) goto L35
            m1594b(r0, r4)
            goto L1a
        L35:
            if (r4 == 0) goto L1a
            int r2 = r4.f6080d
            r2 = r2 & r3
            if (r2 == 0) goto L65
        L3c:
            if (r4 == 0) goto L1a
            boolean r2 = r4 instanceof p096m0.C1424d
            if (r2 == 0) goto L63
            m0.d r4 = (p096m0.C1424d) r4
            m0.b r2 = p096m0.C1422b.f6700a
            boolean r2 = r2.equals(r2)
            if (r2 == 0) goto L5f
            java.lang.Class<m0.d> r2 = p096m0.C1424d.class
            java.lang.Class r3 = r4.getClass()
            if (r2 != r3) goto L5f
            java.lang.Object r4 = r5.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            goto L60
        L5f:
            r4 = r1
        L60:
            if (r4 != 0) goto L63
            goto L68
        L63:
            r4 = 0
            goto L3c
        L65:
            k0.c r4 = r4.f6083g
            goto L35
        L68:
            return
        L69:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "visitChildren called on an unattached node"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.AbstractC0459v.m1609r(m0.d, y5.c):void");
    }

    /* renamed from: m */
    public abstract C0420b0 mo1545m(AbstractC0422c0 abstractC0422c0, List list, long j7);
}

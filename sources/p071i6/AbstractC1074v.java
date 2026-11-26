package p071i6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p048g.AbstractC0836a;
import p079j6.C1137c;
import p093l5.AbstractC1383f;
import p093l5.C1386i;
import p101m5.AbstractC1445k;
import p110n6.AbstractC1507a;
import p110n6.C1510d;
import p110n6.C1513g;
import p110n6.C1525s;
import p121p1.AbstractC1593j;
import p124p5.C1635e;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1636f;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1639i;
import p125p6.C1644d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;
import p139r5.InterfaceC1798d;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.v */
/* loaded from: classes.dex */
public abstract class AbstractC1074v {

    /* renamed from: a */
    public static final C0239s f5752a = new C0239s("RESUME_TOKEN", 1);

    /* renamed from: b */
    public static final C0239s f5753b = new C0239s("REMOVED_TASK", 1);

    /* renamed from: c */
    public static final C0239s f5754c = new C0239s("CLOSED_EMPTY", 1);

    /* renamed from: d */
    public static final C0239s f5755d = new C0239s("COMPLETING_ALREADY", 1);

    /* renamed from: e */
    public static final C0239s f5756e = new C0239s("COMPLETING_WAITING_CHILDREN", 1);

    /* renamed from: f */
    public static final C0239s f5757f = new C0239s("COMPLETING_RETRY", 1);

    /* renamed from: g */
    public static final C0239s f5758g = new C0239s("TOO_LATE_TO_CANCEL", 1);

    /* renamed from: h */
    public static final C0239s f5759h = new C0239s("SEALED", 1);

    /* renamed from: i */
    public static final C1032e0 f5760i = new C1032e0(false);

    /* renamed from: j */
    public static final C1032e0 f5761j = new C1032e0(true);

    /* renamed from: a */
    public static final C1510d m2908a(InterfaceC1639i interfaceC1639i) {
        if (interfaceC1639i.mo358l(C1066r.f5748d) == null) {
            interfaceC1639i = interfaceC1639i.mo360q(new C1071t0(null));
        }
        return new C1510d(interfaceC1639i);
    }

    /* renamed from: b */
    public static final Object m2909b(InterfaceC2212e interfaceC2212e, AbstractC1797c abstractC1797c) throws Throwable {
        C1525s c1525s = new C1525s(abstractC1797c.mo2561d(), abstractC1797c);
        Object objM3496O = AbstractC1445k.m3496O(c1525s, c1525s, interfaceC2212e);
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        return objM3496O;
    }

    /* renamed from: c */
    public static final Object m2910c(long j7, AbstractC1797c abstractC1797c) {
        if (j7 > 0) {
            C1034f c1034f = new C1034f(1, AbstractC1593j.m3757O(abstractC1797c));
            c1034f.m2873r();
            if (j7 < Long.MAX_VALUE) {
                InterfaceC1637g interfaceC1637gMo358l = c1034f.f5707g.mo358l(C1635e.f7130c);
                InterfaceC1080y interfaceC1080y = interfaceC1637gMo358l instanceof InterfaceC1080y ? (InterfaceC1080y) interfaceC1637gMo358l : null;
                if (interfaceC1080y == null) {
                    interfaceC1080y = AbstractC1078x.f5772a;
                }
                interfaceC1080y.mo2891i(j7, c1034f);
            }
            Object objM2872q = c1034f.m2872q();
            if (objM2872q == EnumC1729a.f7419c) {
                return objM2872q;
            }
        }
        return C1386i.f6605a;
    }

    /* renamed from: d */
    public static final void m2911d(InterfaceC1639i interfaceC1639i) {
        InterfaceC1065q0 interfaceC1065q0 = (InterfaceC1065q0) interfaceC1639i.mo358l(C1066r.f5748d);
        if (interfaceC1065q0 != null && !interfaceC1065q0.mo2902b()) {
            throw ((C1081y0) interfaceC1065q0).m2953x();
        }
    }

    /* renamed from: e */
    public static final InterfaceC1639i m2912e(InterfaceC1639i interfaceC1639i, InterfaceC1639i interfaceC1639i2, boolean z6) {
        Boolean bool = Boolean.FALSE;
        C1058n c1058n = C1058n.f5736e;
        boolean zBooleanValue = ((Boolean) interfaceC1639i.mo359p(bool, c1058n)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) interfaceC1639i2.mo359p(bool, c1058n)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return interfaceC1639i.mo360q(interfaceC1639i2);
        }
        C1058n c1058n2 = new C1058n(2, 2);
        C1640j c1640j = C1640j.f7131c;
        InterfaceC1639i interfaceC1639i3 = (InterfaceC1639i) interfaceC1639i.mo359p(c1640j, c1058n2);
        Object objMo359p = interfaceC1639i2;
        if (zBooleanValue2) {
            objMo359p = interfaceC1639i2.mo359p(c1640j, C1058n.f5735d);
        }
        return interfaceC1639i3.mo360q((InterfaceC1639i) objMo359p);
    }

    /* renamed from: f */
    public static final String m2913f(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* renamed from: g */
    public static final C1034f m2914g(InterfaceC1634d interfaceC1634d) {
        C1034f c1034f;
        C1034f c1034f2;
        if (!(interfaceC1634d instanceof C1513g)) {
            return new C1034f(1, interfaceC1634d);
        }
        C1513g c1513g = (C1513g) interfaceC1634d;
        C0239s c0239s = AbstractC1507a.f6847d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1513g.f6856j;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c1513g);
            c1034f = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(c1513g, c0239s);
                c1034f2 = null;
                break;
            }
            if (obj instanceof C1034f) {
                while (!atomicReferenceFieldUpdater.compareAndSet(c1513g, obj, c0239s)) {
                    if (atomicReferenceFieldUpdater.get(c1513g) != obj) {
                        break;
                    }
                }
                c1034f2 = (C1034f) obj;
                break loop0;
            }
            if (obj != c0239s && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c1034f2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1034f.f5704i;
            Object obj2 = atomicReferenceFieldUpdater2.get(c1034f2);
            if (!(obj2 instanceof C1049k) || ((C1049k) obj2).f5728d == null) {
                C1034f.f5703h.set(c1034f2, 536870911);
                atomicReferenceFieldUpdater2.set(c1034f2, C1022b.f5693c);
                c1034f = c1034f2;
            } else {
                c1034f2.m2870o();
            }
            if (c1034f != null) {
                return c1034f;
            }
        }
        return new C1034f(2, interfaceC1634d);
    }

    /* renamed from: h */
    public static final void m2915h(Throwable th, InterfaceC1639i interfaceC1639i) {
        try {
            InterfaceC1068s interfaceC1068s = (InterfaceC1068s) interfaceC1639i.mo358l(C1066r.f5747c);
            if (interfaceC1068s != null) {
                interfaceC1068s.mo2904D(th);
            } else {
                AbstractC1507a.m3614c(th, interfaceC1639i);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                AbstractC0836a.m2488f(runtimeException, th);
                th = runtimeException;
            }
            AbstractC1507a.m3614c(th, interfaceC1639i);
        }
    }

    /* renamed from: j */
    public static C1033e1 m2917j(InterfaceC1070t interfaceC1070t, C1137c c1137c, InterfaceC2212e interfaceC2212e, int i7) {
        InterfaceC1639i interfaceC1639i = c1137c;
        if ((i7 & 1) != 0) {
            interfaceC1639i = C1640j.f7131c;
        }
        int i8 = (i7 & 2) != 0 ? 1 : 4;
        InterfaceC1639i interfaceC1639iM2912e = m2912e(interfaceC1070t.mo1014f(), interfaceC1639i, true);
        C1644d c1644d = AbstractC1023b0.f5694a;
        if (interfaceC1639iM2912e != c1644d && interfaceC1639iM2912e.mo358l(C1635e.f7130c) == null) {
            interfaceC1639iM2912e = interfaceC1639iM2912e.mo360q(c1644d);
        }
        C1033e1 c1083z0 = i8 == 2 ? new C1083z0(interfaceC1639iM2912e, interfaceC2212e) : new C1033e1(interfaceC1639iM2912e, true);
        c1083z0.m2845V(i8, c1083z0, interfaceC2212e);
        return c1083z0;
    }

    /* renamed from: k */
    public static final Object m2918k(Object obj) {
        return obj instanceof C1052l ? AbstractC0836a.m2506t(((C1052l) obj).f5732a) : obj;
    }

    /* renamed from: l */
    public static final void m2919l(C1034f c1034f, InterfaceC1634d interfaceC1634d, boolean z6) {
        Object obj = C1034f.f5704i.get(c1034f);
        Throwable thMo2849f = c1034f.mo2849f(obj);
        Object objM2506t = thMo2849f != null ? AbstractC0836a.m2506t(thMo2849f) : c1034f.mo2850h(obj);
        if (!z6) {
            interfaceC1634d.mo2562g(objM2506t);
            return;
        }
        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>", interfaceC1634d);
        C1513g c1513g = (C1513g) interfaceC1634d;
        AbstractC1797c abstractC1797c = c1513g.f6858g;
        Object obj2 = c1513g.f6860i;
        InterfaceC1639i interfaceC1639iMo2561d = abstractC1797c.mo2561d();
        Object objM3623l = AbstractC1507a.m3623l(interfaceC1639iMo2561d, obj2);
        C1051k1 c1051k1M2923p = objM3623l != AbstractC1507a.f6849f ? m2923p(abstractC1797c, interfaceC1639iMo2561d, objM3623l) : null;
        try {
            abstractC1797c.mo2562g(objM2506t);
            if (c1051k1M2923p == null || c1051k1M2923p.m2898W()) {
                AbstractC1507a.m3617f(interfaceC1639iMo2561d, objM3623l);
            }
        } catch (Throwable th) {
            if (c1051k1M2923p == null || c1051k1M2923p.m2898W()) {
                AbstractC1507a.m3617f(interfaceC1639iMo2561d, objM3623l);
            }
            throw th;
        }
    }

    /* renamed from: m */
    public static final Object m2920m(C1137c c1137c, InterfaceC2212e interfaceC2212e) throws Throwable {
        AbstractC1047j0 abstractC1047j0M2885a;
        InterfaceC1639i interfaceC1639iM2912e;
        Thread threadCurrentThread = Thread.currentThread();
        C1635e c1635e = C1635e.f7130c;
        InterfaceC1636f interfaceC1636f = (InterfaceC1636f) c1137c.mo358l(c1635e);
        C1640j c1640j = C1640j.f7131c;
        if (interfaceC1636f == null) {
            abstractC1047j0M2885a = AbstractC1042h1.m2885a();
            interfaceC1639iM2912e = m2912e(c1640j, AbstractC1593j.m3766Z(c1137c, abstractC1047j0M2885a), true);
            C1644d c1644d = AbstractC1023b0.f5694a;
            if (interfaceC1639iM2912e != c1644d && interfaceC1639iM2912e.mo358l(c1635e) == null) {
                interfaceC1639iM2912e = interfaceC1639iM2912e.mo360q(c1644d);
            }
        } else {
            if (interfaceC1636f instanceof AbstractC1047j0) {
            }
            abstractC1047j0M2885a = (AbstractC1047j0) AbstractC1042h1.f5715a.get();
            interfaceC1639iM2912e = m2912e(c1640j, c1137c, true);
            C1644d c1644d2 = AbstractC1023b0.f5694a;
            if (interfaceC1639iM2912e != c1644d2 && interfaceC1639iM2912e.mo358l(c1635e) == null) {
                interfaceC1639iM2912e = interfaceC1639iM2912e.mo360q(c1644d2);
            }
        }
        C1025c c1025c = new C1025c(interfaceC1639iM2912e, threadCurrentThread, abstractC1047j0M2885a);
        c1025c.m2845V(1, c1025c, interfaceC2212e);
        AbstractC1047j0 abstractC1047j0 = c1025c.f5698g;
        if (abstractC1047j0 != null) {
            int i7 = AbstractC1047j0.f5720h;
            abstractC1047j0.m2894M(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jMo2886N = abstractC1047j0 != null ? abstractC1047j0.mo2886N() : Long.MAX_VALUE;
                if (!(c1025c.m2936E() instanceof InterfaceC1056m0)) {
                    if (abstractC1047j0 != null) {
                        int i8 = AbstractC1047j0.f5720h;
                        abstractC1047j0.m2892J(false);
                    }
                    Object objM2922o = m2922o(c1025c.m2936E());
                    C1052l c1052l = objM2922o instanceof C1052l ? (C1052l) objM2922o : null;
                    if (c1052l == null) {
                        return objM2922o;
                    }
                    throw c1052l.f5732a;
                }
                LockSupport.parkNanos(c1025c, jMo2886N);
            } catch (Throwable th) {
                if (abstractC1047j0 != null) {
                    int i9 = AbstractC1047j0.f5720h;
                    abstractC1047j0.m2892J(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c1025c.m2947n(interruptedException);
        throw interruptedException;
    }

    /* renamed from: n */
    public static final String m2921n(InterfaceC1634d interfaceC1634d) {
        Object objM2506t;
        if (interfaceC1634d instanceof C1513g) {
            return interfaceC1634d.toString();
        }
        try {
            objM2506t = interfaceC1634d + '@' + m2913f(interfaceC1634d);
        } catch (Throwable th) {
            objM2506t = AbstractC0836a.m2506t(th);
        }
        if (AbstractC1383f.m3392a(objM2506t) != null) {
            objM2506t = interfaceC1634d.getClass().getName() + '@' + m2913f(interfaceC1634d);
        }
        return (String) objM2506t;
    }

    /* renamed from: o */
    public static final Object m2922o(Object obj) {
        InterfaceC1056m0 interfaceC1056m0;
        C1059n0 c1059n0 = obj instanceof C1059n0 ? (C1059n0) obj : null;
        return (c1059n0 == null || (interfaceC1056m0 = c1059n0.f5738a) == null) ? obj : interfaceC1056m0;
    }

    /* renamed from: p */
    public static final C1051k1 m2923p(InterfaceC1634d interfaceC1634d, InterfaceC1639i interfaceC1639i, Object obj) {
        C1051k1 c1051k1 = null;
        if ((interfaceC1634d instanceof InterfaceC1798d) && interfaceC1639i.mo358l(C1054l1.f5734c) != null) {
            InterfaceC1798d interfaceC1798dMo2864a = (InterfaceC1798d) interfaceC1634d;
            while (true) {
                if ((interfaceC1798dMo2864a instanceof C1082z) || (interfaceC1798dMo2864a = interfaceC1798dMo2864a.mo2864a()) == null) {
                    break;
                }
                if (interfaceC1798dMo2864a instanceof C1051k1) {
                    c1051k1 = (C1051k1) interfaceC1798dMo2864a;
                    break;
                }
            }
            if (c1051k1 != null) {
                c1051k1.m2899X(interfaceC1639i, obj);
            }
        }
        return c1051k1;
    }

    /* renamed from: q */
    public static final Object m2924q(InterfaceC1639i interfaceC1639i, InterfaceC2212e interfaceC2212e, AbstractC1797c abstractC1797c) throws Throwable {
        Object objM2922o;
        InterfaceC1639i interfaceC1639iMo2561d = abstractC1797c.mo2561d();
        InterfaceC1639i interfaceC1639iMo360q = !((Boolean) interfaceC1639i.mo359p(Boolean.FALSE, C1058n.f5736e)).booleanValue() ? interfaceC1639iMo2561d.mo360q(interfaceC1639i) : m2912e(interfaceC1639iMo2561d, interfaceC1639i, false);
        m2911d(interfaceC1639iMo360q);
        if (interfaceC1639iMo360q == interfaceC1639iMo2561d) {
            C1525s c1525s = new C1525s(interfaceC1639iMo360q, abstractC1797c);
            objM2922o = AbstractC1445k.m3496O(c1525s, c1525s, interfaceC2212e);
        } else {
            C1635e c1635e = C1635e.f7130c;
            if (AbstractC2326h.m5095a(interfaceC1639iMo360q.mo358l(c1635e), interfaceC1639iMo2561d.mo358l(c1635e))) {
                C1051k1 c1051k1 = new C1051k1(interfaceC1639iMo360q, abstractC1797c);
                InterfaceC1639i interfaceC1639i2 = c1051k1.f5691e;
                Object objM3623l = AbstractC1507a.m3623l(interfaceC1639i2, null);
                try {
                    Object objM3496O = AbstractC1445k.m3496O(c1051k1, c1051k1, interfaceC2212e);
                    AbstractC1507a.m3617f(interfaceC1639i2, objM3623l);
                    objM2922o = objM3496O;
                } catch (Throwable th) {
                    AbstractC1507a.m3617f(interfaceC1639i2, objM3623l);
                    throw th;
                }
            } else {
                C1082z c1082z = new C1082z(interfaceC1639iMo360q, abstractC1797c);
                AbstractC1445k.m3495N(interfaceC2212e, c1082z, c1082z);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C1082z.f5779g;
                while (true) {
                    int i7 = atomicIntegerFieldUpdater.get(c1082z);
                    if (i7 != 0) {
                        if (i7 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        objM2922o = m2922o(c1082z.m2936E());
                        if (objM2922o instanceof C1052l) {
                            throw ((C1052l) objM2922o).f5732a;
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(c1082z, 0, 1)) {
                        objM2922o = EnumC1729a.f7419c;
                        break;
                    }
                }
            }
        }
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        return objM2922o;
    }
}

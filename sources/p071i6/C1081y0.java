package p071i6;

import androidx.fragment.app.C0277p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p048g.AbstractC0836a;
import p110n6.AbstractC1522p;
import p110n6.C1516j;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.y0 */
/* loaded from: classes.dex */
public class C1081y0 implements InterfaceC1065q0, InterfaceC1030d1 {

    /* renamed from: c */
    public static final AtomicReferenceFieldUpdater f5777c = AtomicReferenceFieldUpdater.newUpdater(C1081y0.class, Object.class, "_state");

    /* renamed from: d */
    public static final AtomicReferenceFieldUpdater f5778d = AtomicReferenceFieldUpdater.newUpdater(C1081y0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public C1081y0(boolean z6) {
        this._state = z6 ? AbstractC1074v.f5761j : AbstractC1074v.f5760i;
    }

    /* renamed from: L */
    public static C1046j m2933L(C1516j c1516j) {
        while (c1516j.mo2855j()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1516j.f6869d;
            C1516j c1516jM3632f = c1516j.m3632f();
            if (c1516jM3632f == null) {
                Object obj = atomicReferenceFieldUpdater.get(c1516j);
                while (true) {
                    c1516j = (C1516j) obj;
                    if (!c1516j.mo2855j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c1516j);
                }
            } else {
                c1516j = c1516jM3632f;
            }
        }
        while (true) {
            c1516j = c1516j.m3635i();
            if (!c1516j.mo2855j()) {
                if (c1516j instanceof C1046j) {
                    return (C1046j) c1516j;
                }
                if (c1516j instanceof C1021a1) {
                    return null;
                }
            }
        }
    }

    /* renamed from: R */
    public static String m2934R(Object obj) {
        if (!(obj instanceof C1077w0)) {
            return obj instanceof InterfaceC1056m0 ? ((InterfaceC1056m0) obj).mo2853b() ? "Active" : "New" : obj instanceof C1052l ? "Cancelled" : "Completed";
        }
        C1077w0 c1077w0 = (C1077w0) obj;
        return c1077w0.m2928d() ? "Cancelling" : c1077w0.m2929f() ? "Completing" : "Active";
    }

    /* renamed from: A */
    public boolean mo2905A() {
        return true;
    }

    /* renamed from: B */
    public boolean mo2906B() {
        return false;
    }

    /* renamed from: C */
    public final C1021a1 m2935C(InterfaceC1056m0 interfaceC1056m0) {
        C1021a1 c1021a1Mo2854e = interfaceC1056m0.mo2854e();
        if (c1021a1Mo2854e != null) {
            return c1021a1Mo2854e;
        }
        if (interfaceC1056m0 instanceof C1032e0) {
            return new C1021a1();
        }
        if (interfaceC1056m0 instanceof AbstractC1073u0) {
            m2943P((AbstractC1073u0) interfaceC1056m0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC1056m0).toString());
    }

    /* renamed from: E */
    public final Object m2936E() {
        while (true) {
            Object obj = f5777c.get(this);
            if (!(obj instanceof AbstractC1522p)) {
                return obj;
            }
            ((AbstractC1522p) obj).mo3624a(this);
        }
    }

    /* renamed from: F */
    public boolean mo2861F(Throwable th) {
        return false;
    }

    /* renamed from: H */
    public final void m2937H(InterfaceC1065q0 interfaceC1065q0) {
        int iM2944Q;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5778d;
        C1024b1 c1024b1 = C1024b1.f5696c;
        if (interfaceC1065q0 == null) {
            atomicReferenceFieldUpdater.set(this, c1024b1);
            return;
        }
        C1081y0 c1081y0 = (C1081y0) interfaceC1065q0;
        do {
            iM2944Q = c1081y0.m2944Q(c1081y0.m2936E());
            if (iM2944Q == 0) {
                break;
            }
        } while (iM2944Q != 1);
        InterfaceC1043i interfaceC1043i = (InterfaceC1043i) c1081y0.m2938I((2 & 1) == 0, (2 & 2) != 0, new C1046j(this));
        atomicReferenceFieldUpdater.set(this, interfaceC1043i);
        if (m2936E() instanceof InterfaceC1056m0) {
            return;
        }
        interfaceC1043i.mo2856a();
        atomicReferenceFieldUpdater.set(this, c1024b1);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00b4 A[SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p071i6.InterfaceC1026c0 m2938I(boolean r9, boolean r10, p186y5.InterfaceC2210c r11) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.C1081y0.m2938I(boolean, boolean, y5.c):i6.c0");
    }

    /* renamed from: J */
    public boolean mo2939J() {
        return this instanceof C1025c;
    }

    /* renamed from: K */
    public final Object m2940K(Object obj) {
        Object objM2945S;
        do {
            objM2945S = m2945S(m2936E(), obj);
            if (objM2945S == AbstractC1074v.f5755d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C1052l c1052l = obj instanceof C1052l ? (C1052l) obj : null;
                throw new IllegalStateException(str, c1052l != null ? c1052l.f5732a : null);
            }
        } while (objM2945S == AbstractC1074v.f5757f);
        return objM2945S;
    }

    /* renamed from: M */
    public final void m2941M(C1021a1 c1021a1, Throwable th) {
        Object objM3634h = c1021a1.m3634h();
        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", objM3634h);
        C0277p c0277p = null;
        for (C1516j c1516jM3635i = (C1516j) objM3634h; !c1516jM3635i.equals(c1021a1); c1516jM3635i = c1516jM3635i.m3635i()) {
            if (c1516jM3635i instanceof AbstractC1069s0) {
                AbstractC1073u0 abstractC1073u0 = (AbstractC1073u0) c1516jM3635i;
                try {
                    abstractC1073u0.mo2884l(th);
                } catch (Throwable th2) {
                    if (c0277p != null) {
                        AbstractC0836a.m2488f(c0277p, th2);
                    } else {
                        c0277p = new C0277p("Exception in completion handler " + abstractC1073u0 + " for " + this, th2);
                    }
                }
            }
        }
        if (c0277p != null) {
            mo2841G(c0277p);
        }
        m2949r(th);
    }

    /* renamed from: P */
    public final void m2943P(AbstractC1073u0 abstractC1073u0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C1021a1 c1021a1 = new C1021a1();
        abstractC1073u0.getClass();
        C1516j.f6869d.lazySet(c1021a1, abstractC1073u0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1516j.f6868c;
        atomicReferenceFieldUpdater2.lazySet(c1021a1, abstractC1073u0);
        loop0: while (true) {
            if (abstractC1073u0.m3634h() == abstractC1073u0) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC1073u0, abstractC1073u0, c1021a1)) {
                    if (atomicReferenceFieldUpdater2.get(abstractC1073u0) != abstractC1073u0) {
                        break;
                    }
                }
                c1021a1.m3633g(abstractC1073u0);
                break loop0;
            }
            break;
        }
        C1516j c1516jM3635i = abstractC1073u0.m3635i();
        do {
            atomicReferenceFieldUpdater = f5777c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC1073u0, c1516jM3635i)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC1073u0);
    }

    /* renamed from: Q */
    public final int m2944Q(Object obj) {
        boolean z6 = obj instanceof C1032e0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5777c;
        if (z6) {
            if (((C1032e0) obj).f5702c) {
                return 0;
            }
            C1032e0 c1032e0 = AbstractC1074v.f5761j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1032e0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            mo2942O();
            return 1;
        }
        if (!(obj instanceof C1053l0)) {
            return 0;
        }
        C1021a1 c1021a1 = ((C1053l0) obj).f5733c;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1021a1)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        mo2942O();
        return 1;
    }

    /* renamed from: S */
    public final Object m2945S(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC1056m0)) {
            return AbstractC1074v.f5755d;
        }
        if (((obj instanceof C1032e0) || (obj instanceof AbstractC1073u0)) && !(obj instanceof C1046j) && !(obj2 instanceof C1052l)) {
            InterfaceC1056m0 interfaceC1056m0 = (InterfaceC1056m0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5777c;
            Object c1059n0 = obj2 instanceof InterfaceC1056m0 ? new C1059n0((InterfaceC1056m0) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC1056m0, c1059n0)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC1056m0) {
                    return AbstractC1074v.f5757f;
                }
            }
            mo2842N(obj2);
            m2950u(interfaceC1056m0, obj2);
            return obj2;
        }
        InterfaceC1056m0 interfaceC1056m02 = (InterfaceC1056m0) obj;
        C1021a1 c1021a1M2935C = m2935C(interfaceC1056m02);
        if (c1021a1M2935C == null) {
            return AbstractC1074v.f5757f;
        }
        C1046j c1046jM2933L = null;
        C1077w0 c1077w0 = interfaceC1056m02 instanceof C1077w0 ? (C1077w0) interfaceC1056m02 : null;
        if (c1077w0 == null) {
            c1077w0 = new C1077w0(c1021a1M2935C, null);
        }
        synchronized (c1077w0) {
            if (c1077w0.m2929f()) {
                return AbstractC1074v.f5755d;
            }
            C1077w0.f5768d.set(c1077w0, 1);
            if (c1077w0 != interfaceC1056m02) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f5777c;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC1056m02, c1077w0)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC1056m02) {
                        return AbstractC1074v.f5757f;
                    }
                }
            }
            boolean zM2928d = c1077w0.m2928d();
            C1052l c1052l = obj2 instanceof C1052l ? (C1052l) obj2 : null;
            if (c1052l != null) {
                c1077w0.m2926a(c1052l.f5732a);
            }
            Throwable thM2927c = c1077w0.m2927c();
            if (zM2928d) {
                thM2927c = null;
            }
            if (thM2927c != null) {
                m2941M(c1021a1M2935C, thM2927c);
            }
            C1046j c1046j = interfaceC1056m02 instanceof C1046j ? (C1046j) interfaceC1056m02 : null;
            if (c1046j == null) {
                C1021a1 c1021a1Mo2854e = interfaceC1056m02.mo2854e();
                if (c1021a1Mo2854e != null) {
                    c1046jM2933L = m2933L(c1021a1Mo2854e);
                }
            } else {
                c1046jM2933L = c1046j;
            }
            if (c1046jM2933L != null) {
                while (c1046jM2933L.f5719g.m2938I((2 & 1) == 0, (2 & 2) != 0, new C1075v0(this, c1077w0, c1046jM2933L, obj2)) == C1024b1.f5696c) {
                    c1046jM2933L = m2933L(c1046jM2933L);
                    if (c1046jM2933L == null) {
                    }
                }
                return AbstractC1074v.f5756e;
            }
            return m2952w(c1077w0, obj2);
        }
    }

    @Override // p071i6.InterfaceC1065q0
    /* renamed from: b */
    public boolean mo2902b() {
        Object objM2936E = m2936E();
        return (objM2936E instanceof InterfaceC1056m0) && ((InterfaceC1056m0) objM2936E).mo2853b();
    }

    @Override // p071i6.InterfaceC1065q0
    /* renamed from: c */
    public void mo2903c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C1067r0(mo2846s(), null, this);
        }
        mo2948o(cancellationException);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3762T(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1637g
    public final InterfaceC1638h getKey() {
        return C1066r.f5748d;
    }

    /* renamed from: j */
    public final boolean m2946j(InterfaceC1056m0 interfaceC1056m0, C1021a1 c1021a1, AbstractC1073u0 abstractC1073u0) {
        C1516j c1516jM3632f;
        C1079x0 c1079x0 = new C1079x0(abstractC1073u0, this, interfaceC1056m0);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1516j.f6869d;
            c1516jM3632f = c1021a1.m3632f();
            if (c1516jM3632f == null) {
                Object obj = atomicReferenceFieldUpdater.get(c1021a1);
                while (true) {
                    c1516jM3632f = (C1516j) obj;
                    if (!c1516jM3632f.mo2855j()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c1516jM3632f);
                }
            }
            C1516j.f6869d.lazySet(abstractC1073u0, c1516jM3632f);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C1516j.f6868c;
            atomicReferenceFieldUpdater2.lazySet(abstractC1073u0, c1021a1);
            c1079x0.f5774c = c1021a1;
            while (!atomicReferenceFieldUpdater2.compareAndSet(c1516jM3632f, c1021a1, c1079x0)) {
                if (atomicReferenceFieldUpdater2.get(c1516jM3632f) != c1021a1) {
                    break;
                }
            }
        }
        return c1079x0.mo3624a(c1516jM3632f) == null;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3791u(this, interfaceC1638h);
    }

    /* renamed from: m */
    public void mo2900m(Object obj) {
        mo2858k(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003a A[PHI: r0
  0x003a: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v12 java.lang.Object) binds: [B:3:0x0008, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2947n(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.C1081y0.m2947n(java.lang.Object):boolean");
    }

    /* renamed from: o */
    public void mo2948o(CancellationException cancellationException) {
        m2947n(cancellationException);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        return interfaceC2212e.invoke(obj, this);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        return AbstractC1593j.m3766Z(this, interfaceC1639i);
    }

    /* renamed from: r */
    public final boolean m2949r(Throwable th) {
        if (mo2939J()) {
            return true;
        }
        boolean z6 = th instanceof CancellationException;
        InterfaceC1043i interfaceC1043i = (InterfaceC1043i) f5778d.get(this);
        return (interfaceC1043i == null || interfaceC1043i == C1024b1.f5696c) ? z6 : interfaceC1043i.mo2857d(th) || z6;
    }

    /* renamed from: s */
    public String mo2846s() {
        return "Job was cancelled";
    }

    /* renamed from: t */
    public boolean mo2881t(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return m2947n(th) && mo2905A();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + m2934R(m2936E()) + '}');
        sb.append('@');
        sb.append(AbstractC1074v.m2913f(this));
        return sb.toString();
    }

    /* renamed from: u */
    public final void m2950u(InterfaceC1056m0 interfaceC1056m0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5778d;
        InterfaceC1043i interfaceC1043i = (InterfaceC1043i) atomicReferenceFieldUpdater.get(this);
        if (interfaceC1043i != null) {
            interfaceC1043i.mo2856a();
            atomicReferenceFieldUpdater.set(this, C1024b1.f5696c);
        }
        C0277p c0277p = null;
        C1052l c1052l = obj instanceof C1052l ? (C1052l) obj : null;
        Throwable th = c1052l != null ? c1052l.f5732a : null;
        if (interfaceC1056m0 instanceof AbstractC1073u0) {
            try {
                ((AbstractC1073u0) interfaceC1056m0).mo2884l(th);
                return;
            } catch (Throwable th2) {
                mo2841G(new C0277p("Exception in completion handler " + interfaceC1056m0 + " for " + this, th2));
                return;
            }
        }
        C1021a1 c1021a1Mo2854e = interfaceC1056m0.mo2854e();
        if (c1021a1Mo2854e != null) {
            Object objM3634h = c1021a1Mo2854e.m3634h();
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }", objM3634h);
            for (C1516j c1516jM3635i = (C1516j) objM3634h; !c1516jM3635i.equals(c1021a1Mo2854e); c1516jM3635i = c1516jM3635i.m3635i()) {
                if (c1516jM3635i instanceof AbstractC1073u0) {
                    AbstractC1073u0 abstractC1073u0 = (AbstractC1073u0) c1516jM3635i;
                    try {
                        abstractC1073u0.mo2884l(th);
                    } catch (Throwable th3) {
                        if (c0277p != null) {
                            AbstractC0836a.m2488f(c0277p, th3);
                        } else {
                            c0277p = new C0277p("Exception in completion handler " + abstractC1073u0 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0277p != null) {
                mo2841G(c0277p);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* renamed from: v */
    public final Throwable m2951v(Object obj) {
        CancellationException cancellationExceptionM2927c;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        C1081y0 c1081y0 = (C1081y0) ((InterfaceC1030d1) obj);
        Object objM2936E = c1081y0.m2936E();
        if (objM2936E instanceof C1077w0) {
            cancellationExceptionM2927c = ((C1077w0) objM2936E).m2927c();
        } else if (objM2936E instanceof C1052l) {
            cancellationExceptionM2927c = ((C1052l) objM2936E).f5732a;
        } else {
            if (objM2936E instanceof InterfaceC1056m0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM2936E).toString());
            }
            cancellationExceptionM2927c = null;
        }
        CancellationException cancellationException = cancellationExceptionM2927c instanceof CancellationException ? cancellationExceptionM2927c : null;
        return cancellationException == null ? new C1067r0("Parent job is ".concat(m2934R(objM2936E)), cancellationExceptionM2927c, c1081y0) : cancellationException;
    }

    /* renamed from: w */
    public final Object m2952w(C1077w0 c1077w0, Object obj) {
        Throwable thM2954z;
        C1052l c1052l = obj instanceof C1052l ? (C1052l) obj : null;
        Throwable th = c1052l != null ? c1052l.f5732a : null;
        synchronized (c1077w0) {
            c1077w0.m2928d();
            ArrayList arrayListM2930g = c1077w0.m2930g(th);
            thM2954z = m2954z(c1077w0, arrayListM2930g);
            if (thM2954z != null && arrayListM2930g.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListM2930g.size()));
                int size = arrayListM2930g.size();
                int i7 = 0;
                while (i7 < size) {
                    Object obj2 = arrayListM2930g.get(i7);
                    i7++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thM2954z && th2 != thM2954z && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        AbstractC0836a.m2488f(thM2954z, th2);
                    }
                }
            }
        }
        if (thM2954z != null && thM2954z != th) {
            obj = new C1052l(thM2954z, false);
        }
        if (thM2954z != null && (m2949r(thM2954z) || mo2861F(thM2954z))) {
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally", obj);
            C1052l.f5731b.compareAndSet((C1052l) obj, 0, 1);
        }
        mo2842N(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5777c;
        Object c1059n0 = obj instanceof InterfaceC1056m0 ? new C1059n0((InterfaceC1056m0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c1077w0, c1059n0) && atomicReferenceFieldUpdater.get(this) == c1077w0) {
        }
        m2950u(c1077w0, obj);
        return obj;
    }

    /* renamed from: x */
    public final CancellationException m2953x() {
        CancellationException cancellationException;
        Object objM2936E = m2936E();
        if (!(objM2936E instanceof C1077w0)) {
            if (objM2936E instanceof InterfaceC1056m0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objM2936E instanceof C1052l)) {
                return new C1067r0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C1052l) objM2936E).f5732a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new C1067r0(mo2846s(), th, this) : cancellationException;
        }
        Throwable thM2927c = ((C1077w0) objM2936E).m2927c();
        if (thM2927c == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thM2927c instanceof CancellationException ? (CancellationException) thM2927c : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = mo2846s();
        }
        return new C1067r0(strConcat, thM2927c, this);
    }

    /* renamed from: z */
    public final Throwable m2954z(C1077w0 c1077w0, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (c1077w0.m2928d()) {
                return new C1067r0(mo2846s(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i8);
            i8++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof AbstractC1045i1) {
            int size2 = arrayList.size();
            while (true) {
                if (i7 >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i7);
                i7++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof AbstractC1045i1)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    /* renamed from: O */
    public void mo2942O() {
    }

    /* renamed from: G */
    public void mo2841G(C0277p c0277p) {
        throw c0277p;
    }

    /* renamed from: N */
    public void mo2842N(Object obj) {
    }

    /* renamed from: k */
    public void mo2858k(Object obj) {
    }
}

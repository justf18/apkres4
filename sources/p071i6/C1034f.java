package p071i6;

import androidx.emoji2.text.C0239s;
import androidx.fragment.app.C0277p;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p086k6.C1211j;
import p093l5.AbstractC1383f;
import p093l5.C1386i;
import p110n6.AbstractC1507a;
import p110n6.AbstractC1526t;
import p110n6.C1513g;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p139r5.InterfaceC1798d;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.f */
/* loaded from: classes.dex */
public final class C1034f extends AbstractC1020a0 implements InterfaceC1031e, InterfaceC1798d, InterfaceC1057m1 {

    /* renamed from: h */
    public static final AtomicIntegerFieldUpdater f5703h = AtomicIntegerFieldUpdater.newUpdater(C1034f.class, "_decisionAndIndex");

    /* renamed from: i */
    public static final AtomicReferenceFieldUpdater f5704i = AtomicReferenceFieldUpdater.newUpdater(C1034f.class, Object.class, "_state");

    /* renamed from: j */
    public static final AtomicReferenceFieldUpdater f5705j = AtomicReferenceFieldUpdater.newUpdater(C1034f.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* renamed from: f */
    public final InterfaceC1634d f5706f;

    /* renamed from: g */
    public final InterfaceC1639i f5707g;

    public C1034f(int i7, InterfaceC1634d interfaceC1634d) {
        super(i7);
        this.f5706f = interfaceC1634d;
        this.f5707g = interfaceC1634d.mo2561d();
        this._decisionAndIndex = 536870911;
        this._state = C1022b.f5693c;
    }

    /* renamed from: A */
    public static Object m2862A(InterfaceC1027c1 interfaceC1027c1, Object obj, int i7, InterfaceC2210c interfaceC2210c) {
        if (obj instanceof C1052l) {
            return obj;
        }
        if (i7 != 1 && i7 != 2) {
            return obj;
        }
        if (interfaceC2210c != null || (interfaceC1027c1 instanceof C1029d0)) {
            return new C1049k(obj, interfaceC1027c1 instanceof C1029d0 ? (C1029d0) interfaceC1027c1 : null, interfaceC2210c, (CancellationException) null, 16);
        }
        return obj;
    }

    /* renamed from: w */
    public static void m2863w(InterfaceC1027c1 interfaceC1027c1, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + interfaceC1027c1 + ", already has " + obj).toString());
    }

    @Override // p139r5.InterfaceC1798d
    /* renamed from: a */
    public final InterfaceC1798d mo2864a() {
        InterfaceC1634d interfaceC1634d = this.f5706f;
        if (interfaceC1634d instanceof InterfaceC1798d) {
            return (InterfaceC1798d) interfaceC1634d;
        }
        return null;
    }

    @Override // p071i6.InterfaceC1057m1
    /* renamed from: b */
    public final void mo2865b(C1211j c1211j, int i7) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i8;
        do {
            atomicIntegerFieldUpdater = f5703h;
            i8 = atomicIntegerFieldUpdater.get(this);
            if ((i8 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, ((i8 >> 29) << 29) + i7));
        m2876u(c1211j);
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: c */
    public final void mo2847c(Object obj, CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5704i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC1027c1) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C1052l) {
                return;
            }
            if (!(obj2 instanceof C1049k)) {
                cancellationException2 = cancellationException;
                C1049k c1049k = new C1049k(obj2, (C1029d0) null, (InterfaceC2210c) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c1049k)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                return;
            }
            C1049k c1049k2 = (C1049k) obj2;
            if (c1049k2.f5729e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C1049k c1049kM2897a = C1049k.m2897a(c1049k2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c1049kM2897a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    cancellationException2 = cancellationException;
                }
            }
            C1029d0 c1029d0 = c1049k2.f5726b;
            if (c1029d0 != null) {
                m2866k(c1029d0, cancellationException);
            }
            InterfaceC2210c interfaceC2210c = c1049k2.f5727c;
            if (interfaceC2210c != null) {
                m2867l(interfaceC2210c, cancellationException);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        return this.f5707g;
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: e */
    public final InterfaceC1634d mo2848e() {
        return this.f5706f;
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: f */
    public final Throwable mo2849f(Object obj) {
        Throwable thMo2849f = super.mo2849f(obj);
        if (thMo2849f != null) {
            return thMo2849f;
        }
        return null;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: g */
    public final void mo2562g(Object obj) {
        Throwable thM3392a = AbstractC1383f.m3392a(obj);
        if (thM3392a != null) {
            obj = new C1052l(thM3392a, false);
        }
        m2879y(obj, this.f5692e, null);
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: h */
    public final Object mo2850h(Object obj) {
        return obj instanceof C1049k ? ((C1049k) obj).f5725a : obj;
    }

    @Override // p071i6.AbstractC1020a0
    /* renamed from: j */
    public final Object mo2852j() {
        return f5704i.get(this);
    }

    /* renamed from: k */
    public final void m2866k(C1029d0 c1029d0, Throwable th) {
        try {
            c1029d0.m2860a(th);
        } catch (Throwable th2) {
            AbstractC1074v.m2915h(new C0277p("Exception in invokeOnCancellation handler for " + this, th2), this.f5707g);
        }
    }

    /* renamed from: l */
    public final void m2867l(InterfaceC2210c interfaceC2210c, Throwable th) {
        try {
            interfaceC2210c.invoke(th);
        } catch (Throwable th2) {
            AbstractC1074v.m2915h(new C0277p("Exception in resume onCancellation handler for " + this, th2), this.f5707g);
        }
    }

    /* renamed from: m */
    public final void m2868m(AbstractC1526t abstractC1526t, Throwable th) {
        InterfaceC1639i interfaceC1639i = this.f5707g;
        int i7 = f5703h.get(this) & 536870911;
        if (i7 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            abstractC1526t.mo3122g(i7, interfaceC1639i);
        } catch (Throwable th2) {
            AbstractC1074v.m2915h(new C0277p("Exception in invokeOnCancellation handler for " + this, th2), interfaceC1639i);
        }
    }

    /* renamed from: n */
    public final boolean m2869n(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5704i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC1027c1)) {
                return false;
            }
            C1037g c1037g = new C1037g(this, th, (obj instanceof C1029d0) || (obj instanceof AbstractC1526t));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1037g)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC1027c1 interfaceC1027c1 = (InterfaceC1027c1) obj;
            if (interfaceC1027c1 instanceof C1029d0) {
                m2866k((C1029d0) obj, th);
            } else if (interfaceC1027c1 instanceof AbstractC1526t) {
                m2868m((AbstractC1526t) obj, th);
            }
            if (!m2877v()) {
                m2870o();
            }
            m2871p(this.f5692e);
            return true;
        }
    }

    /* renamed from: o */
    public final void m2870o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5705j;
        InterfaceC1026c0 interfaceC1026c0 = (InterfaceC1026c0) atomicReferenceFieldUpdater.get(this);
        if (interfaceC1026c0 == null) {
            return;
        }
        interfaceC1026c0.mo2856a();
        atomicReferenceFieldUpdater.set(this, C1024b1.f5696c);
    }

    /* renamed from: p */
    public final void m2871p(int i7) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i8;
        do {
            atomicIntegerFieldUpdater = f5703h;
            i8 = atomicIntegerFieldUpdater.get(this);
            int i9 = i8 >> 29;
            if (i9 != 0) {
                if (i9 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z6 = i7 == 4;
                InterfaceC1634d interfaceC1634d = this.f5706f;
                if (!z6 && (interfaceC1634d instanceof C1513g)) {
                    boolean z7 = i7 == 1 || i7 == 2;
                    int i10 = this.f5692e;
                    if (z7 == (i10 == 1 || i10 == 2)) {
                        C1513g c1513g = (C1513g) interfaceC1634d;
                        AbstractC1064q abstractC1064q = c1513g.f6857f;
                        InterfaceC1639i interfaceC1639iMo2561d = c1513g.f6858g.mo2561d();
                        if (abstractC1064q.mo2901I()) {
                            abstractC1064q.mo665H(interfaceC1639iMo2561d, this);
                            return;
                        }
                        AbstractC1047j0 abstractC1047j0M2885a = AbstractC1042h1.m2885a();
                        if (abstractC1047j0M2885a.f5721e >= 4294967296L) {
                            abstractC1047j0M2885a.m2893K(this);
                            return;
                        }
                        abstractC1047j0M2885a.m2894M(true);
                        try {
                            AbstractC1074v.m2919l(this, interfaceC1634d, true);
                            do {
                            } while (abstractC1047j0M2885a.m2895O());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                AbstractC1074v.m2919l(this, interfaceC1634d, z6);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i8, 1073741824 + (536870911 & i8)));
    }

    /* renamed from: q */
    public final Object m2872q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        InterfaceC1065q0 interfaceC1065q0;
        boolean zM2877v = m2877v();
        do {
            atomicIntegerFieldUpdater = f5703h;
            i7 = atomicIntegerFieldUpdater.get(this);
            int i8 = i7 >> 29;
            if (i8 != 0) {
                if (i8 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zM2877v) {
                    m2878x();
                }
                Object obj = f5704i.get(this);
                if (obj instanceof C1052l) {
                    throw ((C1052l) obj).f5732a;
                }
                int i9 = this.f5692e;
                if ((i9 != 1 && i9 != 2) || (interfaceC1065q0 = (InterfaceC1065q0) this.f5707g.mo358l(C1066r.f5748d)) == null || interfaceC1065q0.mo2902b()) {
                    return mo2850h(obj);
                }
                CancellationException cancellationExceptionM2953x = ((C1081y0) interfaceC1065q0).m2953x();
                mo2847c(obj, cancellationExceptionM2953x);
                throw cancellationExceptionM2953x;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, 536870912 + (536870911 & i7)));
        if (((InterfaceC1026c0) f5705j.get(this)) == null) {
            m2874s();
        }
        if (zM2877v) {
            m2878x();
        }
        return EnumC1729a.f7419c;
    }

    /* renamed from: r */
    public final void m2873r() {
        InterfaceC1026c0 interfaceC1026c0M2874s = m2874s();
        if (interfaceC1026c0M2874s == null || (f5704i.get(this) instanceof InterfaceC1027c1)) {
            return;
        }
        interfaceC1026c0M2874s.mo2856a();
        f5705j.set(this, C1024b1.f5696c);
    }

    /* renamed from: s */
    public final InterfaceC1026c0 m2874s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC1065q0 interfaceC1065q0 = (InterfaceC1065q0) this.f5707g.mo358l(C1066r.f5748d);
        if (interfaceC1065q0 == null) {
            return null;
        }
        InterfaceC1026c0 interfaceC1026c0M2938I = ((C1081y0) interfaceC1065q0).m2938I((2 & 1) == 0, (2 & 2) != 0, new C1040h(this));
        do {
            atomicReferenceFieldUpdater = f5705j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, interfaceC1026c0M2938I)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return interfaceC1026c0M2938I;
    }

    /* renamed from: t */
    public final void m2875t(InterfaceC2210c interfaceC2210c) {
        m2876u(interfaceC2210c instanceof C1029d0 ? (C1029d0) interfaceC2210c : new C1029d0(1, interfaceC2210c));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(AbstractC1074v.m2921n(this.f5706f));
        sb.append("){");
        Object obj = f5704i.get(this);
        sb.append(obj instanceof InterfaceC1027c1 ? "Active" : obj instanceof C1037g ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(AbstractC1074v.m2913f(this));
        return sb.toString();
    }

    /* renamed from: u */
    public final void m2876u(InterfaceC1027c1 interfaceC1027c1) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5704i;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C1022b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, interfaceC1027c1)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            boolean z6 = true;
            if (obj instanceof C1029d0 ? true : obj instanceof AbstractC1526t) {
                m2863w(interfaceC1027c1, obj);
                throw null;
            }
            if (obj instanceof C1052l) {
                C1052l c1052l = (C1052l) obj;
                if (!C1052l.f5731b.compareAndSet(c1052l, 0, 1)) {
                    m2863w(interfaceC1027c1, obj);
                    throw null;
                }
                if (obj instanceof C1037g) {
                    Throwable th = c1052l.f5732a;
                    if (interfaceC1027c1 instanceof C1029d0) {
                        m2866k((C1029d0) interfaceC1027c1, th);
                        return;
                    } else {
                        m2868m((AbstractC1526t) interfaceC1027c1, th);
                        return;
                    }
                }
                return;
            }
            if (obj instanceof C1049k) {
                C1049k c1049k = (C1049k) obj;
                if (c1049k.f5726b != null) {
                    m2863w(interfaceC1027c1, obj);
                    throw null;
                }
                if (interfaceC1027c1 instanceof AbstractC1526t) {
                    return;
                }
                C1029d0 c1029d0 = (C1029d0) interfaceC1027c1;
                Throwable th2 = c1049k.f5729e;
                if (th2 != null) {
                    m2866k(c1029d0, th2);
                    return;
                }
                C1049k c1049kM2897a = C1049k.m2897a(c1049k, c1029d0, null, 29);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c1049kM2897a)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z6 = false;
                        break;
                    }
                }
                if (z6) {
                    return;
                }
            } else {
                if (interfaceC1027c1 instanceof AbstractC1526t) {
                    return;
                }
                C1049k c1049k2 = new C1049k(obj, (C1029d0) interfaceC1027c1, (InterfaceC2210c) null, (CancellationException) null, 28);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c1049k2)) {
                        break;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                        z6 = false;
                        break;
                    }
                }
                if (z6) {
                    return;
                }
            }
        }
    }

    /* renamed from: v */
    public final boolean m2877v() {
        if (this.f5692e != 2) {
            return false;
        }
        InterfaceC1634d interfaceC1634d = this.f5706f;
        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", interfaceC1634d);
        return C1513g.f6856j.get((C1513g) interfaceC1634d) != null;
    }

    /* renamed from: x */
    public final void m2878x() {
        InterfaceC1634d interfaceC1634d = this.f5706f;
        Throwable th = null;
        C1513g c1513g = interfaceC1634d instanceof C1513g ? (C1513g) interfaceC1634d : null;
        if (c1513g != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1513g.f6856j;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c1513g);
                C0239s c0239s = AbstractC1507a.f6847d;
                if (obj == c0239s) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c1513g, c0239s, this)) {
                        if (atomicReferenceFieldUpdater.get(c1513g) != c0239s) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c1513g, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c1513g) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            m2870o();
            m2869n(th);
        }
    }

    /* renamed from: y */
    public final void m2879y(Object obj, int i7, InterfaceC2210c interfaceC2210c) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5704i;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof InterfaceC1027c1) {
                Object objM2862A = m2862A((InterfaceC1027c1) obj2, obj, i7, interfaceC2210c);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objM2862A)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!m2877v()) {
                    m2870o();
                }
                m2871p(i7);
                return;
            }
            if (obj2 instanceof C1037g) {
                C1037g c1037g = (C1037g) obj2;
                if (C1037g.f5710c.compareAndSet(c1037g, 0, 1)) {
                    if (interfaceC2210c != null) {
                        m2867l(interfaceC2210c, c1037g.f5732a);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    /* renamed from: z */
    public final void m2880z(AbstractC1064q abstractC1064q) {
        InterfaceC1634d interfaceC1634d = this.f5706f;
        C1513g c1513g = interfaceC1634d instanceof C1513g ? (C1513g) interfaceC1634d : null;
        m2879y(C1386i.f6605a, (c1513g != null ? c1513g.f6857f : null) == abstractC1064q ? 4 : this.f5692e, null);
    }
}

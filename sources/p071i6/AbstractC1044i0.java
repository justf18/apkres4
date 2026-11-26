package p071i6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p110n6.C1519m;
import p110n6.C1530x;
import p124p5.InterfaceC1639i;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC1044i0 extends AbstractC1047j0 implements InterfaceC1080y {

    /* renamed from: i */
    public static final AtomicReferenceFieldUpdater f5716i = AtomicReferenceFieldUpdater.newUpdater(AbstractC1044i0.class, Object.class, "_queue");

    /* renamed from: j */
    public static final AtomicReferenceFieldUpdater f5717j = AtomicReferenceFieldUpdater.newUpdater(AbstractC1044i0.class, Object.class, "_delayed");

    /* renamed from: k */
    public static final AtomicIntegerFieldUpdater f5718k = AtomicIntegerFieldUpdater.newUpdater(AbstractC1044i0.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // p071i6.AbstractC1064q
    /* renamed from: H */
    public final void mo665H(InterfaceC1639i interfaceC1639i, Runnable runnable) {
        mo2887Q(runnable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        r7 = null;
     */
    @Override // p071i6.AbstractC1047j0
    /* renamed from: N */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo2886N() {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.AbstractC1044i0.mo2886N():long");
    }

    /* renamed from: Q */
    public void mo2887Q(Runnable runnable) {
        if (!m2888R(runnable)) {
            RunnableC1076w.f5766l.mo2887Q(runnable);
            return;
        }
        Thread threadMo2859L = mo2859L();
        if (Thread.currentThread() != threadMo2859L) {
            LockSupport.unpark(threadMo2859L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        return false;
     */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2888R(java.lang.Runnable r7) {
        /*
            r6 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p071i6.AbstractC1044i0.f5716i
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = p071i6.AbstractC1044i0.f5718k
            int r2 = r2.get(r6)
            r3 = 0
            if (r2 == 0) goto L10
            return r3
        L10:
            r2 = 1
            if (r1 != 0) goto L22
        L13:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L1b
            goto L62
        L1b:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L13
            goto L0
        L22:
            boolean r4 = r1 instanceof p110n6.C1519m
            if (r4 == 0) goto L47
            r4 = r1
            n6.m r4 = (p110n6.C1519m) r4
            int r5 = r4.m3640a(r7)
            if (r5 == 0) goto L62
            if (r5 == r2) goto L35
            r0 = 2
            if (r5 == r0) goto L4b
            goto L0
        L35:
            n6.m r3 = r4.m3642c()
        L39:
            boolean r2 = r0.compareAndSet(r6, r1, r3)
            if (r2 == 0) goto L40
            goto L0
        L40:
            java.lang.Object r2 = r0.get(r6)
            if (r2 == r1) goto L39
            goto L0
        L47:
            androidx.emoji2.text.s r4 = p071i6.AbstractC1074v.f5754c
            if (r1 != r4) goto L4c
        L4b:
            return r3
        L4c:
            n6.m r3 = new n6.m
            r4 = 8
            r3.<init>(r4, r2)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r3.m3640a(r4)
            r3.m3640a(r7)
        L5c:
            boolean r4 = r0.compareAndSet(r6, r1, r3)
            if (r4 == 0) goto L63
        L62:
            return r2
        L63:
            java.lang.Object r4 = r0.get(r6)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.AbstractC1044i0.m2888R(java.lang.Runnable):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2889S() {
        /*
            r7 = this;
            m5.i r0 = r7.f5723g
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p071i6.AbstractC1044i0.f5717j
            java.lang.Object r0 = r0.get(r7)
            i6.h0 r0 = (p071i6.C1041h0) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = p110n6.C1530x.f6891b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = p071i6.AbstractC1044i0.f5716i
            java.lang.Object r0 = r0.get(r7)
            if (r0 != 0) goto L30
            goto L53
        L30:
            boolean r3 = r0 instanceof p110n6.C1519m
            if (r3 == 0) goto L4f
            n6.m r0 = (p110n6.C1519m) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = p110n6.C1519m.f6874f
            long r3 = r3.get(r0)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r0 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r5 = 30
            long r3 = r3 >> r5
            int r3 = (int) r3
            if (r0 != r3) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            androidx.emoji2.text.s r3 = p071i6.AbstractC1074v.f5754c
            if (r0 != r3) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p071i6.AbstractC1044i0.m2889S():boolean");
    }

    /* renamed from: T */
    public final void m2890T(long j7, AbstractRunnableC1038g0 abstractRunnableC1038g0) {
        int iM2882b;
        Thread threadMo2859L;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5717j;
        if (f5718k.get(this) != 0) {
            iM2882b = 1;
        } else {
            C1041h0 c1041h0 = (C1041h0) atomicReferenceFieldUpdater.get(this);
            if (c1041h0 == null) {
                C1041h0 c1041h02 = new C1041h0();
                c1041h02.f5714c = j7;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c1041h02) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                AbstractC2326h.m5096b(obj);
                c1041h0 = (C1041h0) obj;
            }
            iM2882b = abstractRunnableC1038g0.m2882b(j7, c1041h0, this);
        }
        if (iM2882b != 0) {
            if (iM2882b == 1) {
                mo2896P(j7, abstractRunnableC1038g0);
                return;
            } else {
                if (iM2882b != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        C1041h0 c1041h03 = (C1041h0) atomicReferenceFieldUpdater.get(this);
        if (c1041h03 != null) {
            synchronized (c1041h03) {
                AbstractRunnableC1038g0[] abstractRunnableC1038g0Arr = c1041h03.f6892a;
                abstractRunnableC1038g0 = abstractRunnableC1038g0Arr != null ? abstractRunnableC1038g0Arr[0] : null;
            }
        }
        if (abstractRunnableC1038g0 != abstractRunnableC1038g0 || Thread.currentThread() == (threadMo2859L = mo2859L())) {
            return;
        }
        LockSupport.unpark(threadMo2859L);
    }

    @Override // p071i6.InterfaceC1080y
    /* renamed from: i */
    public final void mo2891i(long j7, C1034f c1034f) {
        long j8 = j7 > 0 ? j7 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j7 : 0L;
        if (j8 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            C1035f0 c1035f0 = new C1035f0(this, j8 + jNanoTime, c1034f);
            m2890T(jNanoTime, c1035f0);
            c1034f.m2875t(new C1029d0(0, c1035f0));
        }
    }

    @Override // p071i6.AbstractC1047j0
    public void shutdown() {
        AbstractRunnableC1038g0 abstractRunnableC1038g0M3651b;
        AbstractC1042h1.f5715a.set(null);
        f5718k.set(this, 1);
        C0239s c0239s = AbstractC1074v.f5754c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5716i;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof C1519m)) {
                    if (obj != c0239s) {
                        C1519m c1519m = new C1519m(8, true);
                        c1519m.m3640a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c1519m)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((C1519m) obj).m3641b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c0239s)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (mo2886N() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            C1041h0 c1041h0 = (C1041h0) f5717j.get(this);
            if (c1041h0 == null) {
                return;
            }
            synchronized (c1041h0) {
                abstractRunnableC1038g0M3651b = C1530x.f6891b.get(c1041h0) > 0 ? c1041h0.m3651b(0) : null;
            }
            if (abstractRunnableC1038g0M3651b == null) {
                return;
            } else {
                mo2896P(jNanoTime, abstractRunnableC1038g0M3651b);
            }
        }
    }
}

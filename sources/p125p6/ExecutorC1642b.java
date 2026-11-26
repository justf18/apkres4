package p125p6;

import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.C0239s;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p071i6.AbstractC1074v;
import p110n6.C1524r;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.b */
/* loaded from: classes.dex */
public final class ExecutorC1642b implements Executor, Closeable {

    /* renamed from: j */
    public static final AtomicLongFieldUpdater f7141j = AtomicLongFieldUpdater.newUpdater(ExecutorC1642b.class, "parkedWorkersStack");

    /* renamed from: k */
    public static final AtomicLongFieldUpdater f7142k = AtomicLongFieldUpdater.newUpdater(ExecutorC1642b.class, "controlState");

    /* renamed from: l */
    public static final AtomicIntegerFieldUpdater f7143l = AtomicIntegerFieldUpdater.newUpdater(ExecutorC1642b.class, "_isTerminated");

    /* renamed from: m */
    public static final C0239s f7144m = new C0239s("NOT_IN_STACK", 1);
    private volatile int _isTerminated;

    /* renamed from: c */
    public final int f7145c;
    private volatile long controlState;

    /* renamed from: d */
    public final int f7146d;

    /* renamed from: e */
    public final long f7147e;

    /* renamed from: f */
    public final String f7148f;

    /* renamed from: g */
    public final C1645e f7149g;

    /* renamed from: h */
    public final C1645e f7150h;

    /* renamed from: i */
    public final C1524r f7151i;
    private volatile long parkedWorkersStack;

    public ExecutorC1642b(int i7, int i8, long j7, String str) {
        this.f7145c = i7;
        this.f7146d = i8;
        this.f7147e = j7;
        this.f7148f = str;
        if (i7 < 1) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("Core pool size ", i7, " should be at least 1").toString());
        }
        if (i8 < i7) {
            throw new IllegalArgumentException(AbstractC0068h.m151k("Max pool size ", " should be greater than or equals to core pool size ", i8, i7).toString());
        }
        if (i8 > 2097150) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("Max pool size ", i8, " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j7 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j7 + " must be positive").toString());
        }
        this.f7149g = new C1645e();
        this.f7150h = new C1645e();
        this.f7151i = new C1524r((i7 + 1) * 2);
        this.controlState = i7 << 42;
        this._isTerminated = 0;
    }

    /* renamed from: e */
    public static /* synthetic */ void m3874e(ExecutorC1642b executorC1642b, Runnable runnable, int i7) {
        executorC1642b.m3876c(runnable, AbstractC1651k.f7167g, (i7 & 4) == 0);
    }

    /* renamed from: b */
    public final int m3875b() {
        synchronized (this.f7151i) {
            try {
                if (f7143l.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f7142k;
                long j7 = atomicLongFieldUpdater.get(this);
                int i7 = (int) (j7 & 2097151);
                int i8 = i7 - ((int) ((j7 & 4398044413952L) >> 21));
                if (i8 < 0) {
                    i8 = 0;
                }
                if (i8 >= this.f7145c) {
                    return 0;
                }
                if (i7 >= this.f7146d) {
                    return 0;
                }
                int i9 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i9 <= 0 || this.f7151i.m3645b(i9) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                C1641a c1641a = new C1641a(this, i9);
                this.f7151i.m3646c(i9, c1641a);
                if (i9 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i10 = i8 + 1;
                c1641a.start();
                return i10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public final void m3876c(Runnable runnable, C1649i c1649i, boolean z6) {
        AbstractRunnableC1648h c1650j;
        int i7;
        AbstractC1651k.f7166f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof AbstractRunnableC1648h) {
            c1650j = (AbstractRunnableC1648h) runnable;
            c1650j.f7157c = jNanoTime;
            c1650j.f7158d = c1649i;
        } else {
            c1650j = new C1650j(runnable, jNanoTime, c1649i);
        }
        boolean z7 = false;
        boolean z8 = c1650j.f7158d.f7159a == 1;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f7142k;
        long jAddAndGet = z8 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        C1641a c1641a = threadCurrentThread instanceof C1641a ? (C1641a) threadCurrentThread : null;
        if (c1641a == null || !AbstractC2326h.m5095a(c1641a.f7140j, this)) {
            c1641a = null;
        }
        if (c1641a != null && (i7 = c1641a.f7135e) != 5 && (c1650j.f7158d.f7159a != 0 || i7 != 2)) {
            c1641a.f7139i = true;
            C1653m c1653m = c1641a.f7133c;
            if (z6) {
                c1650j = c1653m.m3880a(c1650j);
            } else {
                c1653m.getClass();
                AbstractRunnableC1648h abstractRunnableC1648h = (AbstractRunnableC1648h) C1653m.f7170b.getAndSet(c1653m, c1650j);
                c1650j = abstractRunnableC1648h == null ? null : c1653m.m3880a(abstractRunnableC1648h);
            }
        }
        if (c1650j != null) {
            if (!(c1650j.f7158d.f7159a == 1 ? this.f7150h.m3636a(c1650j) : this.f7149g.m3636a(c1650j))) {
                throw new RejectedExecutionException(AbstractC0068h.m152l(new StringBuilder(), this.f7148f, " was terminated"));
            }
        }
        if (z6 && c1641a != null) {
            z7 = true;
        }
        if (z8) {
            if (z7 || m3879p() || m3878l(jAddAndGet)) {
                return;
            }
            m3879p();
            return;
        }
        if (z7 || m3879p() || m3878l(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m3879p();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0088  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void close() throws java.lang.InterruptedException {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p125p6.ExecutorC1642b.f7143l
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof p125p6.C1641a
            r3 = 0
            if (r1 == 0) goto L17
            p6.a r0 = (p125p6.C1641a) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            p6.b r1 = r0.f7140j
            boolean r1 = p193z5.AbstractC2326h.m5095a(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            n6.r r1 = r8.f7151i
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = p125p6.ExecutorC1642b.f7142k     // Catch: java.lang.Throwable -> Lc0
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc0
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L76
            r1 = r2
        L36:
            n6.r r5 = r8.f7151i
            java.lang.Object r5 = r5.m3645b(r1)
            p193z5.AbstractC2326h.m5096b(r5)
            p6.a r5 = (p125p6.C1641a) r5
            if (r5 == r0) goto L71
        L43:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L52
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L43
        L52:
            p6.m r5 = r5.f7133c
            p6.e r6 = r8.f7150h
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = p125p6.C1653m.f7170b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            p6.h r7 = (p125p6.AbstractRunnableC1648h) r7
            if (r7 == 0) goto L66
            r6.m3636a(r7)
        L66:
            p6.h r7 = r5.m3881b()
            if (r7 != 0) goto L6d
            goto L71
        L6d:
            r6.m3636a(r7)
            goto L66
        L71:
            if (r1 == r4) goto L76
            int r1 = r1 + 1
            goto L36
        L76:
            p6.e r1 = r8.f7150h
            r1.m3637b()
            p6.e r1 = r8.f7149g
            r1.m3637b()
        L80:
            if (r0 == 0) goto L88
            p6.h r1 = r0.m3865a(r2)
            if (r1 != 0) goto Laf
        L88:
            p6.e r1 = r8.f7149g
            java.lang.Object r1 = r1.m3639d()
            p6.h r1 = (p125p6.AbstractRunnableC1648h) r1
            if (r1 != 0) goto Laf
            p6.e r1 = r8.f7150h
            java.lang.Object r1 = r1.m3639d()
            p6.h r1 = (p125p6.AbstractRunnableC1648h) r1
            if (r1 != 0) goto Laf
            if (r0 == 0) goto La2
            r1 = 5
            r0.m3872h(r1)
        La2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p125p6.ExecutorC1642b.f7141j
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p125p6.ExecutorC1642b.f7142k
            r0.set(r8, r1)
            return
        Laf:
            r1.run()     // Catch: java.lang.Throwable -> Lb3
            goto L80
        Lb3:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L80
        Lc0:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p125p6.ExecutorC1642b.close():void");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        m3874e(this, runnable, 6);
    }

    /* renamed from: i */
    public final void m3877i(C1641a c1641a, int i7, int i8) {
        while (true) {
            long j7 = f7141j.get(this);
            int i9 = (int) (2097151 & j7);
            long j8 = (2097152 + j7) & (-2097152);
            if (i9 == i7) {
                if (i8 == 0) {
                    Object objM3867c = c1641a.m3867c();
                    while (true) {
                        if (objM3867c == f7144m) {
                            i9 = -1;
                            break;
                        }
                        if (objM3867c == null) {
                            i9 = 0;
                            break;
                        }
                        C1641a c1641a2 = (C1641a) objM3867c;
                        int iM3866b = c1641a2.m3866b();
                        if (iM3866b != 0) {
                            i9 = iM3866b;
                            break;
                        }
                        objM3867c = c1641a2.m3867c();
                    }
                } else {
                    i9 = i8;
                }
            }
            if (i9 >= 0) {
                if (f7141j.compareAndSet(this, j7, i9 | j8)) {
                    return;
                }
            }
        }
    }

    /* renamed from: l */
    public final boolean m3878l(long j7) {
        int i7 = ((int) (2097151 & j7)) - ((int) ((j7 & 4398044413952L) >> 21));
        if (i7 < 0) {
            i7 = 0;
        }
        int i8 = this.f7145c;
        if (i7 < i8) {
            int iM3875b = m3875b();
            if (iM3875b == 1 && i8 > 1) {
                m3875b();
            }
            if (iM3875b > 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public final boolean m3879p() {
        C0239s c0239s;
        int iM3866b;
        while (true) {
            long j7 = f7141j.get(this);
            C1641a c1641a = (C1641a) this.f7151i.m3645b((int) (2097151 & j7));
            if (c1641a == null) {
                c1641a = null;
            } else {
                long j8 = (2097152 + j7) & (-2097152);
                Object objM3867c = c1641a.m3867c();
                while (true) {
                    c0239s = f7144m;
                    if (objM3867c == c0239s) {
                        iM3866b = -1;
                        break;
                    }
                    if (objM3867c == null) {
                        iM3866b = 0;
                        break;
                    }
                    C1641a c1641a2 = (C1641a) objM3867c;
                    iM3866b = c1641a2.m3866b();
                    if (iM3866b != 0) {
                        break;
                    }
                    objM3867c = c1641a2.m3867c();
                }
                if (iM3866b >= 0) {
                    if (f7141j.compareAndSet(this, j7, iM3866b | j8)) {
                        c1641a.m3871g(c0239s);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (c1641a == null) {
                return false;
            }
            if (C1641a.f7132k.compareAndSet(c1641a, -1, 0)) {
                LockSupport.unpark(c1641a);
                return true;
            }
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        C1524r c1524r = this.f7151i;
        int iM3644a = c1524r.m3644a();
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 1; i12 < iM3644a; i12++) {
            C1641a c1641a = (C1641a) c1524r.m3645b(i12);
            if (c1641a != null) {
                C1653m c1653m = c1641a.f7133c;
                c1653m.getClass();
                int i13 = C1653m.f7170b.get(c1653m) != null ? (C1653m.f7171c.get(c1653m) - C1653m.f7172d.get(c1653m)) + 1 : C1653m.f7171c.get(c1653m) - C1653m.f7172d.get(c1653m);
                int iM4899f = AbstractC2233g0.m4899f(c1641a.f7135e);
                if (iM4899f == 0) {
                    i7++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i13);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (iM4899f == 1) {
                    i8++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i13);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (iM4899f == 2) {
                    i9++;
                } else if (iM4899f == 3) {
                    i10++;
                    if (i13 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i13);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else if (iM4899f == 4) {
                    i11++;
                }
            }
        }
        long j7 = f7142k.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f7148f);
        sb4.append('@');
        sb4.append(AbstractC1074v.m2913f(this));
        sb4.append("[Pool Size {core = ");
        int i14 = this.f7145c;
        sb4.append(i14);
        sb4.append(", max = ");
        sb4.append(this.f7146d);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i7);
        sb4.append(", blocking = ");
        sb4.append(i8);
        sb4.append(", parked = ");
        sb4.append(i9);
        sb4.append(", dormant = ");
        sb4.append(i10);
        sb4.append(", terminated = ");
        sb4.append(i11);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.f7149g.m3638c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f7150h.m3638c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j7));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j7) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i14 - ((int) ((j7 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}

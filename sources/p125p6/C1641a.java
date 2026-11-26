package p125p6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p022c6.AbstractC0567d;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.a */
/* loaded from: classes.dex */
public final class C1641a extends Thread {

    /* renamed from: k */
    public static final AtomicIntegerFieldUpdater f7132k = AtomicIntegerFieldUpdater.newUpdater(C1641a.class, "workerCtl");

    /* renamed from: c */
    public final C1653m f7133c;

    /* renamed from: d */
    public final C2331m f7134d;

    /* renamed from: e */
    public int f7135e;

    /* renamed from: f */
    public long f7136f;

    /* renamed from: g */
    public long f7137g;

    /* renamed from: h */
    public int f7138h;

    /* renamed from: i */
    public boolean f7139i;
    private volatile int indexInArray;

    /* renamed from: j */
    public final /* synthetic */ ExecutorC1642b f7140j;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public C1641a(ExecutorC1642b executorC1642b, int i7) {
        this.f7140j = executorC1642b;
        setDaemon(true);
        this.f7133c = new C1653m();
        this.f7134d = new C2331m();
        this.f7135e = 4;
        this.nextParkedWorker = ExecutorC1642b.f7144m;
        this.f7138h = AbstractC0567d.f3050d.mo1792b();
        m3870f(i7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0041, code lost:
    
        r11 = p125p6.C1653m.f7172d.get(r9);
        r0 = p125p6.C1653m.f7171c.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r11 == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (p125p6.C1653m.f7173e.get(r9) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r0 = r0 - 1;
        r1 = r9.m3882c(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if (r1 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        r7 = r1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p125p6.AbstractRunnableC1648h m3865a(boolean r11) {
        /*
            r10 = this;
            int r0 = r10.f7135e
            p6.b r2 = r10.f7140j
            r7 = 0
            r8 = 1
            p6.m r9 = r10.f7133c
            if (r0 != r8) goto Lc
            goto L84
        Lc:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p125p6.ExecutorC1642b.f7142k
        Le:
            long r3 = r0.get(r2)
            r5 = 9223367638808264704(0x7ffffc0000000000, double:NaN)
            long r5 = r5 & r3
            r1 = 42
            long r5 = r5 >> r1
            int r1 = (int) r5
            if (r1 != 0) goto L73
            r9.getClass()
        L21:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = p125p6.C1653m.f7170b
            java.lang.Object r0 = r11.get(r9)
            p6.h r0 = (p125p6.AbstractRunnableC1648h) r0
            if (r0 != 0) goto L2c
            goto L41
        L2c:
            p6.i r1 = r0.f7158d
            int r1 = r1.f7159a
            if (r1 != r8) goto L41
        L32:
            boolean r1 = r11.compareAndSet(r9, r0, r7)
            if (r1 == 0) goto L3a
            r7 = r0
            goto L61
        L3a:
            java.lang.Object r1 = r11.get(r9)
            if (r1 == r0) goto L32
            goto L21
        L41:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r11 = p125p6.C1653m.f7172d
            int r11 = r11.get(r9)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = p125p6.C1653m.f7171c
            int r0 = r0.get(r9)
        L4d:
            if (r11 == r0) goto L61
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = p125p6.C1653m.f7173e
            int r1 = r1.get(r9)
            if (r1 != 0) goto L58
            goto L61
        L58:
            int r0 = r0 + (-1)
            p6.h r1 = r9.m3882c(r0, r8)
            if (r1 == 0) goto L4d
            r7 = r1
        L61:
            if (r7 != 0) goto L72
            p6.e r11 = r2.f7150h
            java.lang.Object r11 = r11.m3639d()
            p6.h r11 = (p125p6.AbstractRunnableC1648h) r11
            if (r11 != 0) goto L71
            p6.h r11 = r10.m3873i(r8)
        L71:
            return r11
        L72:
            return r7
        L73:
            r5 = 4398046511104(0x40000000000, double:2.1729236899484E-311)
            long r5 = r3 - r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = p125p6.ExecutorC1642b.f7142k
            boolean r1 = r1.compareAndSet(r2, r3, r5)
            if (r1 == 0) goto Le
            r10.f7135e = r8
        L84:
            if (r11 == 0) goto Lb8
            int r11 = r2.f7145c
            int r11 = r11 * 2
            int r11 = r10.m3868d(r11)
            if (r11 != 0) goto L91
            goto L92
        L91:
            r8 = 0
        L92:
            if (r8 == 0) goto L9b
            p6.h r11 = r10.m3869e()
            if (r11 == 0) goto L9b
            return r11
        L9b:
            r9.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r11 = p125p6.C1653m.f7170b
            java.lang.Object r11 = r11.getAndSet(r9, r7)
            p6.h r11 = (p125p6.AbstractRunnableC1648h) r11
            if (r11 != 0) goto Lac
            p6.h r11 = r9.m3881b()
        Lac:
            if (r11 == 0) goto Laf
            return r11
        Laf:
            if (r8 != 0) goto Lbf
            p6.h r11 = r10.m3869e()
            if (r11 == 0) goto Lbf
            return r11
        Lb8:
            p6.h r11 = r10.m3869e()
            if (r11 == 0) goto Lbf
            return r11
        Lbf:
            r11 = 3
            p6.h r11 = r10.m3873i(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p125p6.C1641a.m3865a(boolean):p6.h");
    }

    /* renamed from: b */
    public final int m3866b() {
        return this.indexInArray;
    }

    /* renamed from: c */
    public final Object m3867c() {
        return this.nextParkedWorker;
    }

    /* renamed from: d */
    public final int m3868d(int i7) {
        int i8 = this.f7138h;
        int i9 = i8 ^ (i8 << 13);
        int i10 = i9 ^ (i9 >> 17);
        int i11 = i10 ^ (i10 << 5);
        this.f7138h = i11;
        int i12 = i7 - 1;
        return (i12 & i7) == 0 ? i11 & i12 : (i11 & Integer.MAX_VALUE) % i7;
    }

    /* renamed from: e */
    public final AbstractRunnableC1648h m3869e() {
        int iM3868d = m3868d(2);
        ExecutorC1642b executorC1642b = this.f7140j;
        if (iM3868d == 0) {
            AbstractRunnableC1648h abstractRunnableC1648h = (AbstractRunnableC1648h) executorC1642b.f7149g.m3639d();
            return abstractRunnableC1648h != null ? abstractRunnableC1648h : (AbstractRunnableC1648h) executorC1642b.f7150h.m3639d();
        }
        AbstractRunnableC1648h abstractRunnableC1648h2 = (AbstractRunnableC1648h) executorC1642b.f7150h.m3639d();
        return abstractRunnableC1648h2 != null ? abstractRunnableC1648h2 : (AbstractRunnableC1648h) executorC1642b.f7149g.m3639d();
    }

    /* renamed from: f */
    public final void m3870f(int i7) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f7140j.f7148f);
        sb.append("-worker-");
        sb.append(i7 == 0 ? "TERMINATED" : String.valueOf(i7));
        setName(sb.toString());
        this.indexInArray = i7;
    }

    /* renamed from: g */
    public final void m3871g(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* renamed from: h */
    public final boolean m3872h(int i7) {
        int i8 = this.f7135e;
        boolean z6 = i8 == 1;
        if (z6) {
            ExecutorC1642b.f7142k.addAndGet(this.f7140j, 4398046511104L);
        }
        if (i8 != i7) {
            this.f7135e = i7;
        }
        return z6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        r7 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        r7 = -2;
        r5 = r4;
     */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p125p6.AbstractRunnableC1648h m3873i(int r26) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p125p6.C1641a.m3873i(int):p6.h");
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p125p6.C1641a.run():void");
    }
}

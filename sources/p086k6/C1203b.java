package p086k6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p048g.AbstractC0836a;
import p071i6.C1034f;
import p071i6.InterfaceC1031e;
import p071i6.InterfaceC1057m1;
import p093l5.C1386i;
import p110n6.AbstractC1507a;
import p110n6.AbstractC1526t;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p186y5.InterfaceC2210c;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.b */
/* loaded from: classes.dex */
public class C1203b implements InterfaceC1207f {

    /* renamed from: d */
    public static final AtomicLongFieldUpdater f6161d = AtomicLongFieldUpdater.newUpdater(C1203b.class, "sendersAndCloseStatus");

    /* renamed from: e */
    public static final AtomicLongFieldUpdater f6162e = AtomicLongFieldUpdater.newUpdater(C1203b.class, "receivers");

    /* renamed from: f */
    public static final AtomicLongFieldUpdater f6163f = AtomicLongFieldUpdater.newUpdater(C1203b.class, "bufferEnd");

    /* renamed from: g */
    public static final AtomicLongFieldUpdater f6164g = AtomicLongFieldUpdater.newUpdater(C1203b.class, "completedExpandBuffersAndPauseFlag");

    /* renamed from: h */
    public static final AtomicReferenceFieldUpdater f6165h = AtomicReferenceFieldUpdater.newUpdater(C1203b.class, Object.class, "sendSegment");

    /* renamed from: i */
    public static final AtomicReferenceFieldUpdater f6166i = AtomicReferenceFieldUpdater.newUpdater(C1203b.class, Object.class, "receiveSegment");

    /* renamed from: j */
    public static final AtomicReferenceFieldUpdater f6167j = AtomicReferenceFieldUpdater.newUpdater(C1203b.class, Object.class, "bufferEndSegment");

    /* renamed from: k */
    public static final AtomicReferenceFieldUpdater f6168k = AtomicReferenceFieldUpdater.newUpdater(C1203b.class, Object.class, "_closeCause");

    /* renamed from: l */
    public static final AtomicReferenceFieldUpdater f6169l = AtomicReferenceFieldUpdater.newUpdater(C1203b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* renamed from: c */
    public final int f6170c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public C1203b(int i7) {
        this.f6170c = i7;
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC2233g0.m4894a("Invalid channel capacity: ", i7, ", should be >=0").toString());
        }
        C1211j c1211j = AbstractC1205d.f6172a;
        this.bufferEnd = i7 != 0 ? i7 != Integer.MAX_VALUE ? i7 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f6163f.get(this);
        C1211j c1211j2 = new C1211j(0L, null, this, 3);
        this.sendSegment = c1211j2;
        this.receiveSegment = c1211j2;
        if (m3113t()) {
            c1211j2 = AbstractC1205d.f6172a;
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>", c1211j2);
        }
        this.bufferEndSegment = c1211j2;
        this._closeCause = AbstractC1205d.f6190s;
    }

    /* renamed from: a */
    public static final C1211j m3092a(C1203b c1203b, long j7, C1211j c1211j) {
        Object objM3612a;
        C1203b c1203b2;
        C1211j c1211j2 = AbstractC1205d.f6172a;
        C1204c c1204c = C1204c.f6171k;
        loop0: while (true) {
            objM3612a = AbstractC1507a.m3612a(j7, c1211j);
            if (!AbstractC1507a.m3615d(objM3612a)) {
                AbstractC1526t abstractC1526tM3613b = AbstractC1507a.m3613b(objM3612a);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6165h;
                    AbstractC1526t abstractC1526t = (AbstractC1526t) atomicReferenceFieldUpdater.get(c1203b);
                    if (abstractC1526t.f6884e >= abstractC1526tM3613b.f6884e) {
                        break loop0;
                    }
                    if (!abstractC1526tM3613b.m3649i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c1203b, abstractC1526t, abstractC1526tM3613b)) {
                        if (atomicReferenceFieldUpdater.get(c1203b) != abstractC1526t) {
                            if (abstractC1526tM3613b.m3647e()) {
                                abstractC1526tM3613b.m3628d();
                            }
                        }
                    }
                    if (abstractC1526t.m3647e()) {
                        abstractC1526t.m3628d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zM3615d = AbstractC1507a.m3615d(objM3612a);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6162e;
        if (zM3615d) {
            c1203b.m3104j();
            if (c1211j.f6884e * AbstractC1205d.f6173b < atomicLongFieldUpdater.get(c1203b)) {
                c1211j.m3625a();
                return null;
            }
        } else {
            C1211j c1211j3 = (C1211j) AbstractC1507a.m3613b(objM3612a);
            long j8 = c1211j3.f6884e;
            if (j8 <= j7) {
                return c1211j3;
            }
            long j9 = AbstractC1205d.f6173b * j8;
            while (true) {
                long j10 = f6161d.get(c1203b);
                long j11 = 1152921504606846975L & j10;
                if (j11 >= j9) {
                    c1203b2 = c1203b;
                    break;
                }
                c1203b2 = c1203b;
                if (f6161d.compareAndSet(c1203b2, j10, (((int) (j10 >> 60)) << 60) + j11)) {
                    break;
                }
                c1203b = c1203b2;
            }
            if (j8 * AbstractC1205d.f6173b < atomicLongFieldUpdater.get(c1203b2)) {
                c1211j3.m3625a();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final void m3093b(C1203b c1203b, Object obj, C1034f c1034f) {
        c1034f.mo2562g(AbstractC0836a.m2506t(c1203b.m3109o()));
    }

    /* renamed from: d */
    public static final int m3094d(C1203b c1203b, C1211j c1211j, int i7, Object obj, long j7, Object obj2, boolean z6) {
        c1211j.m3126m(i7, obj);
        if (z6) {
            return c1203b.m3097A(c1211j, i7, obj, j7, obj2, z6);
        }
        Object objM3124k = c1211j.m3124k(i7);
        if (objM3124k == null) {
            if (c1203b.m3099e(j7)) {
                if (c1211j.m3123j(i7, null, AbstractC1205d.f6175d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (c1211j.m3123j(i7, null, obj2)) {
                    return 2;
                }
            }
        } else if (objM3124k instanceof InterfaceC1057m1) {
            c1211j.m3126m(i7, null);
            if (c1203b.m3117x(objM3124k, obj)) {
                c1211j.m3127n(i7, AbstractC1205d.f6180i);
                return 0;
            }
            C0239s c0239s = AbstractC1205d.f6182k;
            if (c1211j.f6197h.getAndSet((i7 * 2) + 1, c0239s) == c0239s) {
                return 5;
            }
            c1211j.m3125l(i7, true);
            return 5;
        }
        return c1203b.m3097A(c1211j, i7, obj, j7, obj2, z6);
    }

    /* renamed from: q */
    public static void m3095q(C1203b c1203b) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6164g;
        if ((atomicLongFieldUpdater.addAndGet(c1203b, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(c1203b) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* renamed from: y */
    public static boolean m3096y(Object obj) {
        if (obj instanceof InterfaceC1031e) {
            return AbstractC1205d.m3119a((InterfaceC1031e) obj, C1386i.f6605a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    /* renamed from: A */
    public final int m3097A(C1211j c1211j, int i7, Object obj, long j7, Object obj2, boolean z6) {
        while (true) {
            Object objM3124k = c1211j.m3124k(i7);
            if (objM3124k == null) {
                if (!m3099e(j7) || z6) {
                    if (z6) {
                        if (c1211j.m3123j(i7, null, AbstractC1205d.f6181j)) {
                            c1211j.m3648h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (c1211j.m3123j(i7, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (c1211j.m3123j(i7, null, AbstractC1205d.f6175d)) {
                    break;
                }
            } else {
                if (objM3124k != AbstractC1205d.f6176e) {
                    C0239s c0239s = AbstractC1205d.f6182k;
                    if (objM3124k == c0239s) {
                        c1211j.m3126m(i7, null);
                        return 5;
                    }
                    if (objM3124k == AbstractC1205d.f6179h) {
                        c1211j.m3126m(i7, null);
                        return 5;
                    }
                    if (objM3124k == AbstractC1205d.f6183l) {
                        c1211j.m3126m(i7, null);
                        m3104j();
                        return 4;
                    }
                    c1211j.m3126m(i7, null);
                    if (objM3124k instanceof C1219r) {
                        objM3124k = ((C1219r) objM3124k).f6200a;
                    }
                    if (m3117x(objM3124k, obj)) {
                        c1211j.m3127n(i7, AbstractC1205d.f6180i);
                        return 0;
                    }
                    if (c1211j.f6197h.getAndSet((i7 * 2) + 1, c0239s) != c0239s) {
                        c1211j.m3125l(i7, true);
                    }
                    return 5;
                }
                if (c1211j.m3123j(i7, objM3124k, AbstractC1205d.f6175d)) {
                    break;
                }
            }
        }
        return 1;
    }

    @Override // p086k6.InterfaceC1217p
    /* renamed from: c */
    public final void mo3098c(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        m3100f(cancellationException, true);
    }

    /* renamed from: e */
    public final boolean m3099e(long j7) {
        return j7 < f6163f.get(this) || j7 < f6162e.get(this) + ((long) this.f6170c);
    }

    /* renamed from: f */
    public final boolean m3100f(Throwable th, boolean z6) {
        C1203b c1203b;
        boolean z7;
        long j7;
        long j8;
        long j9;
        Object obj;
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6161d;
        if (!z6) {
            c1203b = this;
            break;
        }
        do {
            j11 = atomicLongFieldUpdater.get(this);
            if (((int) (j11 >> 60)) != 0) {
                c1203b = this;
                break;
            }
            C1211j c1211j = AbstractC1205d.f6172a;
            c1203b = this;
        } while (!atomicLongFieldUpdater.compareAndSet(c1203b, j11, (j11 & 1152921504606846975L) + (1 << 60)));
        C0239s c0239s = AbstractC1205d.f6190s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6168k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0239s, th)) {
                z7 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != c0239s) {
                z7 = false;
                break;
            }
        }
        if (z6) {
            do {
                j10 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(c1203b, j10, (3 << 60) + (j10 & 1152921504606846975L)));
        } else {
            do {
                j7 = atomicLongFieldUpdater.get(this);
                int i7 = (int) (j7 >> 60);
                if (i7 == 0) {
                    j8 = j7 & 1152921504606846975L;
                    j9 = 2;
                } else {
                    if (i7 != 1) {
                        break;
                    }
                    j8 = j7 & 1152921504606846975L;
                    j9 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(c1203b, j7, (j9 << 60) + j8));
        }
        m3104j();
        if (z7) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6169l;
                obj = atomicReferenceFieldUpdater2.get(this);
                C0239s c0239s2 = obj == null ? AbstractC1205d.f6188q : AbstractC1205d.f6189r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, c0239s2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                AbstractC2334p.m5110d(1, obj);
                ((InterfaceC2210c) obj).invoke(m3108n());
                return z7;
            }
        }
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008d, code lost:
    
        r1 = (p086k6.C1211j) ((p110n6.AbstractC1509c) p110n6.AbstractC1509c.f6852d.get(r1));
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p086k6.C1211j m3101g(long r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.m3101g(long):k6.j");
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0189, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        m3093b(r1, r4, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0173 A[RETURN] */
    @Override // p086k6.InterfaceC1218q
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo3102h(java.lang.Object r24, p124p5.InterfaceC1634d r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.mo3102h(java.lang.Object, p5.d):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00be A[SYNTHETIC] */
    @Override // p086k6.InterfaceC1218q
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo3103i(java.lang.Object r16) {
        /*
            r15 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = p086k6.C1203b.f6161d
            long r1 = r8.get(r15)
            r9 = 0
            boolean r3 = r15.m3111r(r1, r9)
            r10 = 1
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r3 == 0) goto L15
            r1 = r9
            goto L1b
        L15:
            long r1 = r1 & r11
            boolean r1 = r15.m3099e(r1)
            r1 = r1 ^ r10
        L1b:
            k6.h r13 = p086k6.AbstractC1210i.f6195a
            if (r1 == 0) goto L20
            return r13
        L20:
            androidx.emoji2.text.s r6 = p086k6.AbstractC1205d.f6181j
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = p086k6.C1203b.f6165h
            java.lang.Object r1 = r1.get(r15)
            k6.j r1 = (p086k6.C1211j) r1
        L2a:
            long r2 = r8.getAndIncrement(r15)
            long r4 = r2 & r11
            boolean r7 = r15.m3111r(r2, r9)
            int r14 = p086k6.AbstractC1205d.f6173b
            long r2 = (long) r14
            long r11 = r4 / r2
            long r2 = r4 % r2
            int r2 = (int) r2
            long r9 = r1.f6884e
            int r3 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r3 == 0) goto L5d
            k6.j r3 = m3092a(r15, r11, r1)
            if (r3 != 0) goto L5c
            if (r7 == 0) goto L54
            java.lang.Throwable r1 = r15.m3109o()
            k6.g r2 = new k6.g
            r2.<init>(r1)
            return r2
        L54:
            r9 = 0
            r10 = 1
        L56:
            r11 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            goto L2a
        L5c:
            r1 = r3
        L5d:
            r0 = r15
            r3 = r16
            int r9 = m3094d(r0, r1, r2, r3, r4, r6, r7)
            l5.i r3 = p093l5.C1386i.f6605a
            if (r9 == 0) goto Lbe
            r10 = 1
            if (r9 == r10) goto Lbd
            r3 = 2
            if (r9 == r3) goto L9c
            r2 = 3
            if (r9 == r2) goto L94
            r2 = 4
            if (r9 == r2) goto L7d
            r2 = 5
            if (r9 == r2) goto L78
            goto L7b
        L78:
            r1.m3625a()
        L7b:
            r9 = 0
            goto L56
        L7d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = p086k6.C1203b.f6162e
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r1.m3625a()
        L8a:
            java.lang.Throwable r1 = r15.m3109o()
            k6.g r2 = new k6.g
            r2.<init>(r1)
            return r2
        L94:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "unexpected"
            r1.<init>(r2)
            throw r1
        L9c:
            if (r7 == 0) goto Lab
            r1.m3648h()
            java.lang.Throwable r1 = r15.m3109o()
            k6.g r2 = new k6.g
            r2.<init>(r1)
            return r2
        Lab:
            boolean r3 = r6 instanceof p071i6.InterfaceC1057m1
            if (r3 == 0) goto Lb2
            i6.m1 r6 = (p071i6.InterfaceC1057m1) r6
            goto Lb3
        Lb2:
            r6 = 0
        Lb3:
            if (r6 == 0) goto Lb9
            int r2 = r2 + r14
            r6.mo2865b(r1, r2)
        Lb9:
            r1.m3648h()
            return r13
        Lbd:
            return r3
        Lbe:
            r1.m3625a()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.mo3103i(java.lang.Object):java.lang.Object");
    }

    /* renamed from: j */
    public final void m3104j() {
        m3111r(f6161d.get(this), false);
    }

    /* renamed from: k */
    public final void m3105k(long j7) {
        C1211j c1211j = (C1211j) f6166i.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6162e;
            long j8 = atomicLongFieldUpdater.get(this);
            if (j7 < Math.max(this.f6170c + j8, f6163f.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j8, 1 + j8)) {
                long j9 = AbstractC1205d.f6173b;
                long j10 = j8 / j9;
                int i7 = (int) (j8 % j9);
                if (c1211j.f6884e != j10) {
                    C1211j c1211jM3107m = m3107m(j10, c1211j);
                    if (c1211jM3107m != null) {
                        c1211j = c1211jM3107m;
                    }
                }
                C1211j c1211j2 = c1211j;
                if (m3118z(c1211j2, i7, j8, null) != AbstractC1205d.f6186o || j8 < m3110p()) {
                    c1211j2.m3625a();
                }
                c1211j = c1211j2;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x018e, code lost:
    
        m3095q(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0191, code lost:
    
        return;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3106l() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.m3106l():void");
    }

    /* renamed from: m */
    public final C1211j m3107m(long j7, C1211j c1211j) {
        Object objM3612a;
        long j8;
        C1211j c1211j2 = AbstractC1205d.f6172a;
        C1204c c1204c = C1204c.f6171k;
        loop0: while (true) {
            objM3612a = AbstractC1507a.m3612a(j7, c1211j);
            if (!AbstractC1507a.m3615d(objM3612a)) {
                AbstractC1526t abstractC1526tM3613b = AbstractC1507a.m3613b(objM3612a);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6166i;
                    AbstractC1526t abstractC1526t = (AbstractC1526t) atomicReferenceFieldUpdater.get(this);
                    if (abstractC1526t.f6884e >= abstractC1526tM3613b.f6884e) {
                        break loop0;
                    }
                    if (!abstractC1526tM3613b.m3649i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, abstractC1526t, abstractC1526tM3613b)) {
                        if (atomicReferenceFieldUpdater.get(this) != abstractC1526t) {
                            if (abstractC1526tM3613b.m3647e()) {
                                abstractC1526tM3613b.m3628d();
                            }
                        }
                    }
                    if (abstractC1526t.m3647e()) {
                        abstractC1526t.m3628d();
                    }
                }
            } else {
                break;
            }
        }
        if (AbstractC1507a.m3615d(objM3612a)) {
            m3104j();
            if (c1211j.f6884e * AbstractC1205d.f6173b < m3110p()) {
                c1211j.m3625a();
                return null;
            }
        } else {
            C1211j c1211j3 = (C1211j) AbstractC1507a.m3613b(objM3612a);
            long j9 = c1211j3.f6884e;
            if (!m3113t() && j7 <= f6163f.get(this) / AbstractC1205d.f6173b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6167j;
                    AbstractC1526t abstractC1526t2 = (AbstractC1526t) atomicReferenceFieldUpdater2.get(this);
                    if (abstractC1526t2.f6884e >= j9 || !c1211j3.m3649i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, abstractC1526t2, c1211j3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != abstractC1526t2) {
                            if (c1211j3.m3647e()) {
                                c1211j3.m3628d();
                            }
                        }
                    }
                    if (abstractC1526t2.m3647e()) {
                        abstractC1526t2.m3628d();
                    }
                }
            }
            if (j9 <= j7) {
                return c1211j3;
            }
            long j10 = j9 * AbstractC1205d.f6173b;
            do {
                j8 = f6162e.get(this);
                if (j8 >= j10) {
                    break;
                }
            } while (!f6162e.compareAndSet(this, j8, j10));
            if (j9 * AbstractC1205d.f6173b < m3110p()) {
                c1211j3.m3625a();
            }
        }
        return null;
    }

    /* renamed from: n */
    public final Throwable m3108n() {
        return (Throwable) f6168k.get(this);
    }

    /* renamed from: o */
    public final Throwable m3109o() {
        Throwable thM3108n = m3108n();
        return thM3108n == null ? new C1213l("Channel was closed") : thM3108n;
    }

    /* renamed from: p */
    public final long m3110p() {
        return f6161d.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00a2, code lost:
    
        r0 = (p086k6.C1211j) ((p110n6.AbstractC1509c) p110n6.AbstractC1509c.f6852d.get(r0));
     */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m3111r(long r14, boolean r16) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.m3111r(long, boolean):boolean");
    }

    /* renamed from: s */
    public boolean mo3112s() {
        return false;
    }

    /* renamed from: t */
    public final boolean m3113t() {
        long j7 = f6163f.get(this);
        return j7 == 0 || j7 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x01aa, code lost:
    
        r16 = r7;
        r3 = (p086k6.C1211j) r3.m3626b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01b3, code lost:
    
        if (r3 != null) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 497
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.toString():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m3114u(long r5, p086k6.C1211j r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f6884e
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            n6.c r0 = r7.m3626b()
            k6.j r0 = (p086k6.C1211j) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.mo3627c()
            if (r5 == 0) goto L22
            n6.c r5 = r7.m3626b()
            k6.j r5 = (p086k6.C1211j) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = p086k6.C1203b.f6167j
            java.lang.Object r6 = r5.get(r4)
            n6.t r6 = (p110n6.AbstractC1526t) r6
            long r0 = r6.f6884e
            long r2 = r7.f6884e
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.m3649i()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r5 = r6.m3647e()
            if (r5 == 0) goto L49
            r6.m3628d()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.m3647e()
            if (r5 == 0) goto L22
            r7.m3628d()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: p086k6.C1203b.m3114u(long, k6.j):void");
    }

    /* renamed from: v */
    public final Object m3115v(Object obj, InterfaceC1634d interfaceC1634d) {
        C1034f c1034f = new C1034f(1, AbstractC1593j.m3757O(interfaceC1634d));
        c1034f.m2873r();
        c1034f.mo2562g(AbstractC0836a.m2506t(m3109o()));
        Object objM2872q = c1034f.m2872q();
        return objM2872q == EnumC1729a.f7419c ? objM2872q : C1386i.f6605a;
    }

    /* renamed from: w */
    public final void m3116w(InterfaceC1057m1 interfaceC1057m1, boolean z6) {
        Throwable thM3109o;
        if (interfaceC1057m1 instanceof InterfaceC1031e) {
            InterfaceC1634d interfaceC1634d = (InterfaceC1634d) interfaceC1057m1;
            if (z6) {
                thM3109o = m3108n();
                if (thM3109o == null) {
                    thM3109o = new C1212k("Channel was closed");
                }
            } else {
                thM3109o = m3109o();
            }
            interfaceC1634d.mo2562g(AbstractC0836a.m2506t(thM3109o));
            return;
        }
        if (!(interfaceC1057m1 instanceof C1202a)) {
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC1057m1).toString());
        }
        C1202a c1202a = (C1202a) interfaceC1057m1;
        C1034f c1034f = c1202a.f6159d;
        AbstractC2326h.m5096b(c1034f);
        c1202a.f6159d = null;
        c1202a.f6158c = AbstractC1205d.f6183l;
        Throwable thM3108n = c1202a.f6160e.m3108n();
        if (thM3108n == null) {
            c1034f.mo2562g(Boolean.FALSE);
        } else {
            c1034f.mo2562g(AbstractC0836a.m2506t(thM3108n));
        }
    }

    /* renamed from: x */
    public final boolean m3117x(Object obj, Object obj2) {
        if (!(obj instanceof C1202a)) {
            if (obj instanceof InterfaceC1031e) {
                return AbstractC1205d.m3119a((InterfaceC1031e) obj, obj2, null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        C1202a c1202a = (C1202a) obj;
        C1034f c1034f = c1202a.f6159d;
        AbstractC2326h.m5096b(c1034f);
        c1202a.f6159d = null;
        c1202a.f6158c = obj2;
        Boolean bool = Boolean.TRUE;
        c1202a.f6160e.getClass();
        return AbstractC1205d.m3119a(c1034f, bool, null);
    }

    /* renamed from: z */
    public final Object m3118z(C1211j c1211j, int i7, long j7, C1202a c1202a) {
        AtomicReferenceArray atomicReferenceArray = c1211j.f6197h;
        Object objM3124k = c1211j.m3124k(i7);
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6161d;
        if (objM3124k == null) {
            if (j7 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (c1202a == null) {
                    return AbstractC1205d.f6185n;
                }
                if (c1211j.m3123j(i7, objM3124k, c1202a)) {
                    m3106l();
                    return AbstractC1205d.f6184m;
                }
            }
        } else if (objM3124k == AbstractC1205d.f6175d && c1211j.m3123j(i7, objM3124k, AbstractC1205d.f6180i)) {
            m3106l();
            Object obj = atomicReferenceArray.get(i7 * 2);
            c1211j.m3126m(i7, null);
            return obj;
        }
        while (true) {
            Object objM3124k2 = c1211j.m3124k(i7);
            if (objM3124k2 == null || objM3124k2 == AbstractC1205d.f6176e) {
                if (j7 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (c1211j.m3123j(i7, objM3124k2, AbstractC1205d.f6179h)) {
                        m3106l();
                        return AbstractC1205d.f6186o;
                    }
                } else {
                    if (c1202a == null) {
                        return AbstractC1205d.f6185n;
                    }
                    if (c1211j.m3123j(i7, objM3124k2, c1202a)) {
                        m3106l();
                        return AbstractC1205d.f6184m;
                    }
                }
            } else if (objM3124k2 != AbstractC1205d.f6175d) {
                C0239s c0239s = AbstractC1205d.f6181j;
                if (objM3124k2 == c0239s) {
                    return AbstractC1205d.f6186o;
                }
                if (objM3124k2 == AbstractC1205d.f6179h) {
                    return AbstractC1205d.f6186o;
                }
                if (objM3124k2 == AbstractC1205d.f6183l) {
                    m3106l();
                    return AbstractC1205d.f6186o;
                }
                if (objM3124k2 != AbstractC1205d.f6178g && c1211j.m3123j(i7, objM3124k2, AbstractC1205d.f6177f)) {
                    boolean z6 = objM3124k2 instanceof C1219r;
                    if (z6) {
                        objM3124k2 = ((C1219r) objM3124k2).f6200a;
                    }
                    if (m3096y(objM3124k2)) {
                        c1211j.m3127n(i7, AbstractC1205d.f6180i);
                        m3106l();
                        Object obj2 = atomicReferenceArray.get(i7 * 2);
                        c1211j.m3126m(i7, null);
                        return obj2;
                    }
                    c1211j.m3127n(i7, c0239s);
                    c1211j.m3648h();
                    if (z6) {
                        m3106l();
                    }
                    return AbstractC1205d.f6186o;
                }
            } else if (c1211j.m3123j(i7, objM3124k2, AbstractC1205d.f6180i)) {
                m3106l();
                Object obj3 = atomicReferenceArray.get(i7 * 2);
                c1211j.m3126m(i7, null);
                return obj3;
            }
        }
    }
}

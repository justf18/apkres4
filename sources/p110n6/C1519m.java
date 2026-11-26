package p110n6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.m */
/* loaded from: classes.dex */
public final class C1519m {

    /* renamed from: e */
    public static final AtomicReferenceFieldUpdater f6873e = AtomicReferenceFieldUpdater.newUpdater(C1519m.class, Object.class, "_next");

    /* renamed from: f */
    public static final AtomicLongFieldUpdater f6874f = AtomicLongFieldUpdater.newUpdater(C1519m.class, "_state");

    /* renamed from: g */
    public static final C0239s f6875g = new C0239s("REMOVE_FROZEN", 1);
    private volatile Object _next;
    private volatile long _state;

    /* renamed from: a */
    public final int f6876a;

    /* renamed from: b */
    public final boolean f6877b;

    /* renamed from: c */
    public final int f6878c;

    /* renamed from: d */
    public final AtomicReferenceArray f6879d;

    public C1519m(int i7, boolean z6) {
        this.f6876a = i7;
        this.f6877b = z6;
        int i8 = i7 - 1;
        this.f6878c = i8;
        this.f6879d = new AtomicReferenceArray(i7);
        if (i8 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i7 & i8) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* renamed from: a */
    public final int m3640a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6874f;
            long j7 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j7) != 0) {
                return (2305843009213693952L & j7) != 0 ? 2 : 1;
            }
            int i7 = (int) (1073741823 & j7);
            int i8 = (int) ((1152921503533105152L & j7) >> 30);
            int i9 = this.f6878c;
            if (((i8 + 2) & i9) == (i7 & i9)) {
                return 1;
            }
            boolean z6 = this.f6877b;
            AtomicReferenceArray atomicReferenceArray = this.f6879d;
            if (z6 || atomicReferenceArray.get(i8 & i9) == null) {
                if (f6874f.compareAndSet(this, j7, ((-1152921503533105153L) & j7) | (((i8 + 1) & 1073741823) << 30))) {
                    atomicReferenceArray.set(i8 & i9, obj);
                    C1519m c1519mM3642c = this;
                    while ((atomicLongFieldUpdater.get(c1519mM3642c) & 1152921504606846976L) != 0) {
                        c1519mM3642c = c1519mM3642c.m3642c();
                        AtomicReferenceArray atomicReferenceArray2 = c1519mM3642c.f6879d;
                        int i10 = c1519mM3642c.f6878c & i8;
                        Object obj2 = atomicReferenceArray2.get(i10);
                        if ((obj2 instanceof C1518l) && ((C1518l) obj2).f6872a == i8) {
                            atomicReferenceArray2.set(i10, obj);
                        } else {
                            c1519mM3642c = null;
                        }
                        if (c1519mM3642c == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i11 = this.f6876a;
                if (i11 < 1024 || ((i8 - i7) & 1073741823) > (i11 >> 1)) {
                    return 1;
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m3641b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j7;
        do {
            atomicLongFieldUpdater = f6874f;
            j7 = atomicLongFieldUpdater.get(this);
            if ((j7 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j7) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j7, 2305843009213693952L | j7));
        return true;
    }

    /* renamed from: c */
    public final C1519m m3642c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j7;
        C1519m c1519m;
        while (true) {
            atomicLongFieldUpdater = f6874f;
            j7 = atomicLongFieldUpdater.get(this);
            if ((j7 & 1152921504606846976L) != 0) {
                c1519m = this;
                break;
            }
            long j8 = 1152921504606846976L | j7;
            c1519m = this;
            if (atomicLongFieldUpdater.compareAndSet(c1519m, j7, j8)) {
                j7 = j8;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6873e;
            C1519m c1519m2 = (C1519m) atomicReferenceFieldUpdater.get(this);
            if (c1519m2 != null) {
                return c1519m2;
            }
            C1519m c1519m3 = new C1519m(c1519m.f6876a * 2, c1519m.f6877b);
            int i7 = (int) (1073741823 & j7);
            int i8 = (int) ((1152921503533105152L & j7) >> 30);
            while (true) {
                int i9 = c1519m.f6878c;
                int i10 = i7 & i9;
                if (i10 == (i9 & i8)) {
                    break;
                }
                Object c1518l = c1519m.f6879d.get(i10);
                if (c1518l == null) {
                    c1518l = new C1518l(i7);
                }
                c1519m3.f6879d.set(c1519m3.f6878c & i7, c1518l);
                i7++;
            }
            atomicLongFieldUpdater.set(c1519m3, (-1152921504606846977L) & j7);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, c1519m3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        return null;
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m3643d() {
        /*
            r30 = this;
            r1 = r30
        L2:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = p110n6.C1519m.f6874f
            long r2 = r6.get(r1)
            r7 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r7
            r9 = 0
            int r0 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r0 == 0) goto L15
            androidx.emoji2.text.s r0 = p110n6.C1519m.f6875g
            return r0
        L15:
            r11 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r2 & r11
            int r0 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r13 = 30
            long r4 = r4 >> r13
            int r4 = (int) r4
            int r5 = r1.f6878c
            r4 = r4 & r5
            r13 = r0 & r5
            r14 = 0
            if (r4 != r13) goto L2e
            goto L41
        L2e:
            java.util.concurrent.atomic.AtomicReferenceArray r15 = r1.f6879d
            java.lang.Object r4 = r15.get(r13)
            boolean r5 = r1.f6877b
            if (r4 != 0) goto L3b
            if (r5 == 0) goto L2
            goto L41
        L3b:
            r16 = r7
            boolean r7 = r4 instanceof p110n6.C1518l
            if (r7 == 0) goto L42
        L41:
            return r14
        L42:
            int r0 = r0 + 1
            r7 = 1073741823(0x3fffffff, float:1.9999999)
            r0 = r0 & r7
            r7 = -1073741824(0xffffffffc0000000, double:NaN)
            long r18 = r2 & r7
            r20 = r7
            long r7 = (long) r0
            long r18 = r18 | r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p110n6.C1519m.f6874f
            r28 = r18
            r18 = r4
            r19 = r5
            r4 = r28
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L66
            r15.set(r13, r14)
            return r18
        L66:
            r1 = r30
            if (r19 == 0) goto L2
        L6a:
            long r24 = r6.get(r1)
            long r2 = r24 & r11
            int r0 = (int) r2
            long r2 = r24 & r16
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 == 0) goto L7d
            n6.m r0 = r1.m3642c()
            r1 = r0
            goto L96
        L7d:
            long r2 = r24 & r20
            long r26 = r2 | r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r22 = p110n6.C1519m.f6874f
            r23 = r1
            boolean r1 = r22.compareAndSet(r23, r24, r26)
            r2 = r23
            if (r1 == 0) goto L99
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r2.f6879d
            int r2 = r2.f6878c
            r0 = r0 & r2
            r1.set(r0, r14)
            r1 = r14
        L96:
            if (r1 != 0) goto L6a
            return r18
        L99:
            r1 = r2
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: p110n6.C1519m.m3643d():java.lang.Object");
    }
}

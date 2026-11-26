package p110n6;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p071i6.AbstractRunnableC1038g0;
import p071i6.C1041h0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.x */
/* loaded from: classes.dex */
public class C1530x {

    /* renamed from: b */
    public static final AtomicIntegerFieldUpdater f6891b = AtomicIntegerFieldUpdater.newUpdater(C1530x.class, "_size");
    private volatile int _size;

    /* renamed from: a */
    public AbstractRunnableC1038g0[] f6892a;

    /* renamed from: a */
    public final void m3650a(AbstractRunnableC1038g0 abstractRunnableC1038g0) {
        abstractRunnableC1038g0.m2883c((C1041h0) this);
        AbstractRunnableC1038g0[] abstractRunnableC1038g0Arr = this.f6892a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6891b;
        if (abstractRunnableC1038g0Arr == null) {
            abstractRunnableC1038g0Arr = new AbstractRunnableC1038g0[4];
            this.f6892a = abstractRunnableC1038g0Arr;
        } else if (atomicIntegerFieldUpdater.get(this) >= abstractRunnableC1038g0Arr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(abstractRunnableC1038g0Arr, atomicIntegerFieldUpdater.get(this) * 2);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            abstractRunnableC1038g0Arr = (AbstractRunnableC1038g0[]) objArrCopyOf;
            this.f6892a = abstractRunnableC1038g0Arr;
        }
        int i7 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i7 + 1);
        abstractRunnableC1038g0Arr[i7] = abstractRunnableC1038g0;
        abstractRunnableC1038g0.f5712d = i7;
        m3652c(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p071i6.AbstractRunnableC1038g0 m3651b(int r9) {
        /*
            r8 = this;
            i6.g0[] r0 = r8.f6892a
            p193z5.AbstractC2326h.m5096b(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = p110n6.C1530x.f6891b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.m3653d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            p193z5.AbstractC2326h.m5096b(r4)
            r5 = r0[r2]
            p193z5.AbstractC2326h.m5096b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.m3653d(r9, r2)
            r8.m3652c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            i6.g0[] r5 = r8.f6892a
            p193z5.AbstractC2326h.m5096b(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            p193z5.AbstractC2326h.m5096b(r6)
            r7 = r5[r4]
            p193z5.AbstractC2326h.m5096b(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            p193z5.AbstractC2326h.m5096b(r4)
            r5 = r5[r2]
            p193z5.AbstractC2326h.m5096b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.m3653d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            p193z5.AbstractC2326h.m5096b(r9)
            r2 = 0
            r9.m2883c(r2)
            r9.f5712d = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p110n6.C1530x.m3651b(int):i6.g0");
    }

    /* renamed from: c */
    public final void m3652c(int i7) {
        while (i7 > 0) {
            AbstractRunnableC1038g0[] abstractRunnableC1038g0Arr = this.f6892a;
            AbstractC2326h.m5096b(abstractRunnableC1038g0Arr);
            int i8 = (i7 - 1) / 2;
            AbstractRunnableC1038g0 abstractRunnableC1038g0 = abstractRunnableC1038g0Arr[i8];
            AbstractC2326h.m5096b(abstractRunnableC1038g0);
            AbstractRunnableC1038g0 abstractRunnableC1038g02 = abstractRunnableC1038g0Arr[i7];
            AbstractC2326h.m5096b(abstractRunnableC1038g02);
            if (abstractRunnableC1038g0.compareTo(abstractRunnableC1038g02) <= 0) {
                return;
            }
            m3653d(i7, i8);
            i7 = i8;
        }
    }

    /* renamed from: d */
    public final void m3653d(int i7, int i8) {
        AbstractRunnableC1038g0[] abstractRunnableC1038g0Arr = this.f6892a;
        AbstractC2326h.m5096b(abstractRunnableC1038g0Arr);
        AbstractRunnableC1038g0 abstractRunnableC1038g0 = abstractRunnableC1038g0Arr[i8];
        AbstractC2326h.m5096b(abstractRunnableC1038g0);
        AbstractRunnableC1038g0 abstractRunnableC1038g02 = abstractRunnableC1038g0Arr[i7];
        AbstractC2326h.m5096b(abstractRunnableC1038g02);
        abstractRunnableC1038g0Arr[i7] = abstractRunnableC1038g0;
        abstractRunnableC1038g0Arr[i8] = abstractRunnableC1038g02;
        abstractRunnableC1038g0.f5712d = i7;
        abstractRunnableC1038g02.f5712d = i8;
    }
}

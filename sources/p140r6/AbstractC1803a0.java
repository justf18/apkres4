package p140r6;

import java.util.concurrent.atomic.AtomicReference;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC1803a0 {

    /* renamed from: a */
    public static final C1835z f7700a = new C1835z(new byte[0], 0, 0, false, false);

    /* renamed from: b */
    public static final int f7701b;

    /* renamed from: c */
    public static final AtomicReference[] f7702c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f7701b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i7 = 0; i7 < iHighestOneBit; i7++) {
            atomicReferenceArr[i7] = new AtomicReference();
        }
        f7702c = atomicReferenceArr;
    }

    /* renamed from: a */
    public static final void m4107a(C1835z c1835z) {
        AbstractC2326h.m5099e("segment", c1835z);
        if (c1835z.f7761f != null || c1835z.f7762g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c1835z.f7759d) {
            return;
        }
        AtomicReference atomicReference = f7702c[(int) (Thread.currentThread().getId() & (f7701b - 1))];
        C1835z c1835z2 = f7700a;
        C1835z c1835z3 = (C1835z) atomicReference.getAndSet(c1835z2);
        if (c1835z3 == c1835z2) {
            return;
        }
        int i7 = c1835z3 != null ? c1835z3.f7758c : 0;
        if (i7 >= 65536) {
            atomicReference.set(c1835z3);
            return;
        }
        c1835z.f7761f = c1835z3;
        c1835z.f7757b = 0;
        c1835z.f7758c = i7 + 8192;
        atomicReference.set(c1835z);
    }

    /* renamed from: b */
    public static final C1835z m4108b() {
        AtomicReference atomicReference = f7702c[(int) (Thread.currentThread().getId() & (f7701b - 1))];
        C1835z c1835z = f7700a;
        C1835z c1835z2 = (C1835z) atomicReference.getAndSet(c1835z);
        if (c1835z2 == c1835z) {
            return new C1835z();
        }
        if (c1835z2 == null) {
            atomicReference.set(null);
            return new C1835z();
        }
        atomicReference.set(c1835z2.f7761f);
        c1835z2.f7761f = null;
        c1835z2.f7758c = 0;
        return c1835z2;
    }
}

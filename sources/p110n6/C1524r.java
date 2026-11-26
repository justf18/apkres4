package p110n6;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p125p6.C1641a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.r */
/* loaded from: classes.dex */
public final class C1524r {
    private volatile AtomicReferenceArray<Object> array;

    public C1524r(int i7) {
        this.array = new AtomicReferenceArray<>(i7);
    }

    /* renamed from: a */
    public final int m3644a() {
        return this.array.length();
    }

    /* renamed from: b */
    public final Object m3645b(int i7) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i7 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i7);
        }
        return null;
    }

    /* renamed from: c */
    public final void m3646c(int i7, C1641a c1641a) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i7 < length) {
            atomicReferenceArray.set(i7, c1641a);
            return;
        }
        int i8 = i7 + 1;
        int i9 = length * 2;
        if (i8 < i9) {
            i8 = i9;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i8);
        for (int i10 = 0; i10 < length; i10++) {
            atomicReferenceArray2.set(i10, atomicReferenceArray.get(i10));
        }
        atomicReferenceArray2.set(i7, c1641a);
        this.array = atomicReferenceArray2;
    }
}

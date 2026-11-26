package p058h1;

import java.util.ArrayList;
import java.util.List;
import p101m5.C1454t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.c */
/* loaded from: classes.dex */
public abstract class AbstractC0895c {
    static {
        int i7 = 6 & 2;
        C1454t c1454t = C1454t.f6719c;
        C1454t c1454t2 = i7 != 0 ? c1454t : null;
        C1454t c1454t3 = (6 & 4) != 0 ? c1454t : null;
        c1454t2.getClass();
        c1454t3.getClass();
    }

    /* renamed from: a */
    public static final ArrayList m2566a(int i7, int i8, List list) {
        if (i7 > i8) {
            throw new IllegalArgumentException(("start (" + i7 + ") should be less than or equal to end (" + i8 + ')').toString());
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            Object obj = list.get(i9);
            C0893a c0893a = (C0893a) obj;
            if (m2567b(i7, i8, c0893a.f5331b, c0893a.f5332c)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i10 = 0; i10 < size2; i10++) {
            C0893a c0893a2 = (C0893a) arrayList.get(i10);
            arrayList2.add(new C0893a(c0893a2.f5333d, Math.max(i7, c0893a2.f5331b) - i7, Math.min(i8, c0893a2.f5332c) - i7, c0893a2.f5330a));
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001f  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean m2567b(int r4, int r5, int r6, int r7) {
        /*
            int r0 = java.lang.Math.max(r4, r6)
            int r1 = java.lang.Math.min(r5, r7)
            r2 = 1
            if (r0 < r1) goto L33
            r0 = 0
            if (r4 > r6) goto L1f
            if (r7 > r5) goto L1f
            if (r5 != r7) goto L33
            if (r6 != r7) goto L16
            r1 = r2
            goto L17
        L16:
            r1 = r0
        L17:
            if (r4 != r5) goto L1b
            r3 = r2
            goto L1c
        L1b:
            r3 = r0
        L1c:
            if (r1 != r3) goto L1f
            goto L33
        L1f:
            if (r6 > r4) goto L32
            if (r5 > r7) goto L32
            if (r7 != r5) goto L33
            if (r4 != r5) goto L29
            r4 = r2
            goto L2a
        L29:
            r4 = r0
        L2a:
            if (r6 != r7) goto L2e
            r5 = r2
            goto L2f
        L2e:
            r5 = r0
        L2f:
            if (r4 != r5) goto L32
            goto L33
        L32:
            return r0
        L33:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p058h1.AbstractC0895c.m2567b(int, int, int, int):boolean");
    }
}

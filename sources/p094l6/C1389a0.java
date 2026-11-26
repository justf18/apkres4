package p094l6;

import p101m5.AbstractC1446l;
import p109n5.C1506a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.a0 */
/* loaded from: classes.dex */
public final class C1389a0 {
    public final boolean equals(Object obj) {
        return obj instanceof C1389a0;
    }

    public final int hashCode() {
        return Long.hashCode(Long.MAX_VALUE) + (Long.hashCode(0L) * 31);
    }

    public final String toString() {
        C1506a c1506a = new C1506a(2);
        if (c1506a.f6842g != null) {
            throw new IllegalStateException();
        }
        c1506a.m3607g();
        c1506a.f6841f = true;
        if (c1506a.f6840e <= 0) {
            c1506a = C1506a.f6837i;
        }
        return "SharingStarted.WhileSubscribed(" + AbstractC1446l.m3535i0(c1506a, null, null, null, 63) + ')';
    }
}

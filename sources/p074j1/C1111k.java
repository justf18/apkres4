package p074j1;

import androidx.activity.AbstractC0068h;
import p101m5.AbstractC1447m;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j1.k */
/* loaded from: classes.dex */
public final class C1111k implements Comparable {

    /* renamed from: d */
    public static final C1111k f5858d;

    /* renamed from: e */
    public static final C1111k f5859e;

    /* renamed from: f */
    public static final C1111k f5860f;

    /* renamed from: c */
    public final int f5861c;

    static {
        C1111k c1111k = new C1111k(100);
        C1111k c1111k2 = new C1111k(200);
        C1111k c1111k3 = new C1111k(300);
        C1111k c1111k4 = new C1111k(400);
        C1111k c1111k5 = new C1111k(500);
        C1111k c1111k6 = new C1111k(600);
        f5858d = c1111k6;
        C1111k c1111k7 = new C1111k(700);
        C1111k c1111k8 = new C1111k(800);
        C1111k c1111k9 = new C1111k(900);
        f5859e = c1111k4;
        f5860f = c1111k5;
        AbstractC1447m.m3544V(c1111k, c1111k2, c1111k3, c1111k4, c1111k5, c1111k6, c1111k7, c1111k8, c1111k9);
    }

    public C1111k(int i7) {
        this.f5861c = i7;
        if (1 > i7 || i7 >= 1001) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return AbstractC2326h.m5100f(this.f5861c, ((C1111k) obj).f5861c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1111k) {
            return this.f5861c == ((C1111k) obj).f5861c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5861c;
    }

    public final String toString() {
        return "FontWeight(weight=" + this.f5861c + ')';
    }
}

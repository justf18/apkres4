package p090l2;

import android.graphics.Insets;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l2.c */
/* loaded from: classes.dex */
public final class C1353c {

    /* renamed from: e */
    public static final C1353c f6528e = new C1353c(0, 0, 0, 0);

    /* renamed from: a */
    public final int f6529a;

    /* renamed from: b */
    public final int f6530b;

    /* renamed from: c */
    public final int f6531c;

    /* renamed from: d */
    public final int f6532d;

    public C1353c(int i7, int i8, int i9, int i10) {
        this.f6529a = i7;
        this.f6530b = i8;
        this.f6531c = i9;
        this.f6532d = i10;
    }

    /* renamed from: a */
    public static C1353c m3331a(C1353c c1353c, C1353c c1353c2) {
        return m3332b(Math.max(c1353c.f6529a, c1353c2.f6529a), Math.max(c1353c.f6530b, c1353c2.f6530b), Math.max(c1353c.f6531c, c1353c2.f6531c), Math.max(c1353c.f6532d, c1353c2.f6532d));
    }

    /* renamed from: b */
    public static C1353c m3332b(int i7, int i8, int i9, int i10) {
        return (i7 == 0 && i8 == 0 && i9 == 0 && i10 == 0) ? f6528e : new C1353c(i7, i8, i9, i10);
    }

    /* renamed from: c */
    public static C1353c m3333c(Insets insets) {
        return m3332b(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* renamed from: d */
    public final Insets m3334d() {
        return AbstractC1352b.m3330a(this.f6529a, this.f6530b, this.f6531c, this.f6532d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1353c.class != obj.getClass()) {
            return false;
        }
        C1353c c1353c = (C1353c) obj;
        return this.f6532d == c1353c.f6532d && this.f6529a == c1353c.f6529a && this.f6531c == c1353c.f6531c && this.f6530b == c1353c.f6530b;
    }

    public final int hashCode() {
        return (((((this.f6529a * 31) + this.f6530b) * 31) + this.f6531c) * 31) + this.f6532d;
    }

    public final String toString() {
        return "Insets{left=" + this.f6529a + ", top=" + this.f6530b + ", right=" + this.f6531c + ", bottom=" + this.f6532d + '}';
    }
}

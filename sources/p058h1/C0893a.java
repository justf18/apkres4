package p058h1;

import androidx.activity.AbstractC0068h;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.a */
/* loaded from: classes.dex */
public final class C0893a {

    /* renamed from: a */
    public final Object f5330a;

    /* renamed from: b */
    public final int f5331b;

    /* renamed from: c */
    public final int f5332c;

    /* renamed from: d */
    public final String f5333d;

    public C0893a(String str, int i7, int i8, Object obj) {
        this.f5330a = obj;
        this.f5331b = i7;
        this.f5332c = i8;
        this.f5333d = str;
        if (i7 > i8) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0893a)) {
            return false;
        }
        C0893a c0893a = (C0893a) obj;
        return AbstractC2326h.m5095a(this.f5330a, c0893a.f5330a) && this.f5331b == c0893a.f5331b && this.f5332c == c0893a.f5332c && AbstractC2326h.m5095a(this.f5333d, c0893a.f5333d);
    }

    public final int hashCode() {
        Object obj = this.f5330a;
        return this.f5333d.hashCode() + AbstractC0068h.m146f(this.f5332c, AbstractC0068h.m146f(this.f5331b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.f5330a + ", start=" + this.f5331b + ", end=" + this.f5332c + ", tag=" + this.f5333d + ')';
    }
}

package androidx.recyclerview.widget;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
public final class C0340a {

    /* renamed from: a */
    public int f1934a;

    /* renamed from: b */
    public int f1935b;

    /* renamed from: c */
    public Object f1936c;

    /* renamed from: d */
    public int f1937d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || C0340a.class != obj.getClass()) {
                return false;
            }
            C0340a c0340a = (C0340a) obj;
            int i7 = this.f1934a;
            if (i7 != c0340a.f1934a) {
                return false;
            }
            if (i7 != 8 || Math.abs(this.f1937d - this.f1935b) != 1 || this.f1937d != c0340a.f1935b || this.f1935b != c0340a.f1937d) {
                if (this.f1937d != c0340a.f1937d || this.f1935b != c0340a.f1935b) {
                    return false;
                }
                Object obj2 = this.f1936c;
                if (obj2 != null) {
                    if (!obj2.equals(c0340a.f1936c)) {
                        return false;
                    }
                } else if (c0340a.f1936c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f1934a * 31) + this.f1935b) * 31) + this.f1937d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i7 = this.f1934a;
        sb.append(i7 != 1 ? i7 != 2 ? i7 != 4 ? i7 != 8 ? "??" : "mv" : "up" : "rm" : "add");
        sb.append(",s:");
        sb.append(this.f1935b);
        sb.append("c:");
        sb.append(this.f1937d);
        sb.append(",p:");
        sb.append(this.f1936c);
        sb.append("]");
        return sb.toString();
    }
}

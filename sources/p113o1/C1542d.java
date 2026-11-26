package p113o1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: o1.d */
/* loaded from: classes.dex */
public final class C1542d {

    /* renamed from: a */
    public final float f6928a;

    static {
        float f7 = AbstractC1541c.f6925a;
        float f8 = AbstractC1541c.f6925a;
    }

    public C1542d(float f7) {
        this.f6928a = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1542d)) {
            return false;
        }
        float f7 = ((C1542d) obj).f6928a;
        float f8 = AbstractC1541c.f6925a;
        return Float.compare(this.f6928a, f7) == 0;
    }

    public final int hashCode() {
        float f7 = AbstractC1541c.f6925a;
        return Integer.hashCode(0) + (Float.hashCode(this.f6928a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("LineHeightStyle(alignment=");
        float f7 = this.f6928a;
        if (f7 == 0.0f) {
            float f8 = AbstractC1541c.f6925a;
            str = "LineHeightStyle.Alignment.Top";
        } else if (f7 == AbstractC1541c.f6925a) {
            str = "LineHeightStyle.Alignment.Center";
        } else if (f7 == AbstractC1541c.f6926b) {
            str = "LineHeightStyle.Alignment.Proportional";
        } else if (f7 == AbstractC1541c.f6927c) {
            str = "LineHeightStyle.Alignment.Bottom";
        } else {
            str = "LineHeightStyle.Alignment(topPercentage = " + f7 + ')';
        }
        sb.append((Object) str);
        sb.append(", trim=");
        sb.append((Object) "LineHeightStyle.Trim.None");
        sb.append(')');
        return sb.toString();
    }
}

package p074j1;

import androidx.activity.AbstractC0068h;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j1.p */
/* loaded from: classes.dex */
public final class C1116p {

    /* renamed from: a */
    public final AbstractC1115o f5865a;

    /* renamed from: b */
    public final C1111k f5866b;

    /* renamed from: c */
    public final int f5867c;

    /* renamed from: d */
    public final int f5868d;

    /* renamed from: e */
    public final Object f5869e;

    public C1116p(AbstractC1115o abstractC1115o, C1111k c1111k, int i7, int i8, Object obj) {
        this.f5865a = abstractC1115o;
        this.f5866b = c1111k;
        this.f5867c = i7;
        this.f5868d = i8;
        this.f5869e = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1116p)) {
            return false;
        }
        C1116p c1116p = (C1116p) obj;
        return AbstractC2326h.m5095a(this.f5865a, c1116p.f5865a) && AbstractC2326h.m5095a(this.f5866b, c1116p.f5866b) && this.f5867c == c1116p.f5867c && this.f5868d == c1116p.f5868d && AbstractC2326h.m5095a(this.f5869e, c1116p.f5869e);
    }

    public final int hashCode() {
        AbstractC1115o abstractC1115o = this.f5865a;
        int iM146f = AbstractC0068h.m146f(this.f5868d, AbstractC0068h.m146f(this.f5867c, (((abstractC1115o == null ? 0 : abstractC1115o.hashCode()) * 31) + this.f5866b.f5861c) * 31, 31), 31);
        Object obj = this.f5869e;
        return iM146f + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TypefaceRequest(fontFamily=");
        sb.append(this.f5865a);
        sb.append(", fontWeight=");
        sb.append(this.f5866b);
        sb.append(", fontStyle=");
        String str = "Invalid";
        int i7 = this.f5867c;
        sb.append((Object) (i7 == 0 ? "Normal" : i7 == 1 ? "Italic" : "Invalid"));
        sb.append(", fontSynthesis=");
        int i8 = this.f5868d;
        if (i8 == 0) {
            str = "None";
        } else if (i8 == 1) {
            str = "All";
        } else if (i8 == 2) {
            str = "Weight";
        } else if (i8 == 3) {
            str = "Style";
        }
        sb.append((Object) str);
        sb.append(", resourceLoaderCacheKey=");
        sb.append(this.f5869e);
        sb.append(')');
        return sb.toString();
    }
}

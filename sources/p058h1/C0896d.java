package p058h1;

import androidx.activity.AbstractC0068h;
import p101m5.AbstractC1445k;
import p113o1.C1542d;
import p121p1.AbstractC1596m;
import p121p1.C1597n;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.d */
/* loaded from: classes.dex */
public final class C0896d {

    /* renamed from: a */
    public final int f5338a;

    /* renamed from: b */
    public final int f5339b;

    /* renamed from: c */
    public final long f5340c;

    /* renamed from: d */
    public final C0898f f5341d;

    /* renamed from: e */
    public final C1542d f5342e;

    /* renamed from: f */
    public final int f5343f;

    /* renamed from: g */
    public final int f5344g;

    public C0896d(int i7, int i8, long j7, AbstractC1445k abstractC1445k, C0898f c0898f, C1542d c1542d, int i9, int i10) {
        this.f5338a = i7;
        this.f5339b = i8;
        this.f5340c = j7;
        this.f5341d = c0898f;
        this.f5342e = c1542d;
        this.f5343f = i9;
        this.f5344g = i10;
        if (AbstractC1596m.m3817a(j7, AbstractC1596m.f7012b) || AbstractC1596m.m3819c(j7) >= 0.0f) {
            return;
        }
        throw new IllegalStateException(("lineHeight can't be negative (" + AbstractC1596m.m3819c(j7) + ')').toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0896d)) {
            return false;
        }
        C0896d c0896d = (C0896d) obj;
        return this.f5338a == c0896d.f5338a && this.f5339b == c0896d.f5339b && AbstractC1596m.m3817a(this.f5340c, c0896d.f5340c) && AbstractC2326h.m5095a(null, null) && AbstractC2326h.m5095a(this.f5341d, c0896d.f5341d) && AbstractC2326h.m5095a(this.f5342e, c0896d.f5342e) && this.f5343f == c0896d.f5343f && this.f5344g == c0896d.f5344g;
    }

    public final int hashCode() {
        int iM146f = AbstractC0068h.m146f(this.f5339b, Integer.hashCode(this.f5338a) * 31, 31);
        C1597n[] c1597nArr = AbstractC1596m.f7011a;
        int iHashCode = (((Long.hashCode(this.f5340c) + iM146f) * 31) + 0) * 31;
        C0898f c0898f = this.f5341d;
        int iHashCode2 = (iHashCode + (c0898f != null ? c0898f.hashCode() : 0)) * 31;
        C1542d c1542d = this.f5342e;
        return AbstractC0068h.m146f(this.f5344g, AbstractC0068h.m146f(this.f5343f, (iHashCode2 + (c1542d != null ? c1542d.hashCode() : 0)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphStyle(textAlign=");
        sb.append((Object) AbstractC1445k.m3498Q(this.f5338a));
        sb.append(", textDirection=");
        sb.append((Object) AbstractC1445k.m3499R(this.f5339b));
        sb.append(", lineHeight=");
        sb.append((Object) AbstractC1596m.m3820d(this.f5340c));
        sb.append(", textIndent=");
        sb.append((Object) null);
        sb.append(", platformStyle=");
        sb.append(this.f5341d);
        sb.append(", lineHeightStyle=");
        sb.append(this.f5342e);
        sb.append(", lineBreak=");
        sb.append((Object) AbstractC1445k.m3497P(this.f5343f));
        sb.append(", hyphens=");
        int i7 = this.f5344g;
        sb.append((Object) (i7 == 1 ? "Hyphens.None" : i7 == 2 ? "Hyphens.Auto" : i7 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid"));
        sb.append(", textMotion=null)");
        return sb.toString();
    }
}

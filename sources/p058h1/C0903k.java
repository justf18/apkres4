package p058h1;

import androidx.activity.AbstractC0068h;
import p074j1.AbstractC1115o;
import p074j1.C1111k;
import p101m5.AbstractC1445k;
import p113o1.C1540b;
import p113o1.C1542d;
import p113o1.C1543e;
import p113o1.InterfaceC1544f;
import p120p0.C1573f;
import p121p1.AbstractC1596m;
import p175x.AbstractC2110e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.k */
/* loaded from: classes.dex */
public final class C0903k {

    /* renamed from: d */
    public static final C0903k f5357d = new C0903k(0, null, 0, 0, 16777215);

    /* renamed from: a */
    public final C0900h f5358a;

    /* renamed from: b */
    public final C0896d f5359b;

    /* renamed from: c */
    public final C0899g f5360c;

    public C0903k(C0900h c0900h, C0896d c0896d, C0899g c0899g) {
        this.f5358a = c0900h;
        this.f5359b = c0896d;
        this.f5360c = c0899g;
    }

    /* renamed from: a */
    public static C0903k m2569a(C0903k c0903k, long j7, C1111k c1111k, AbstractC1115o abstractC1115o, long j8, long j9, C1542d c1542d, int i7) {
        long jMo3670a = c0903k.f5358a.f5347a.mo3670a();
        long j10 = (i7 & 2) != 0 ? c0903k.f5358a.f5348b : j7;
        C1111k c1111k2 = (i7 & 4) != 0 ? c0903k.f5358a.f5349c : c1111k;
        c0903k.f5358a.getClass();
        c0903k.f5358a.getClass();
        AbstractC1115o abstractC1115o2 = (i7 & 32) != 0 ? c0903k.f5358a.f5350d : abstractC1115o;
        C0900h c0900h = c0903k.f5358a;
        String str = c0900h.f5351e;
        long j11 = (i7 & 128) != 0 ? c0900h.f5352f : j8;
        long j12 = c0900h.f5353g;
        C0896d c0896d = c0903k.f5359b;
        int i8 = c0896d.f5338a;
        int i9 = c0896d.f5339b;
        long j13 = (i7 & 131072) != 0 ? c0896d.f5340c : j9;
        C0899g c0899g = (i7 & 524288) != 0 ? c0903k.f5360c : AbstractC2110e.f8422a;
        long j14 = j13;
        C1542d c1542d2 = (i7 & 1048576) != 0 ? c0896d.f5342e : c1542d;
        int i10 = c0896d.f5343f;
        int i11 = c0896d.f5344g;
        C0900h c0900h2 = c0903k.f5358a;
        return new C0903k(new C0900h(C1573f.m3729c(jMo3670a, c0900h2.f5347a.mo3670a()) ? c0900h2.f5347a : jMo3670a != C1573f.f6961e ? new C1540b(jMo3670a) : C1543e.f6929a, j10, c1111k2, abstractC1115o2, str, j11, null, null, null, j12, null, null), new C0896d(i8, i9, j14, null, c0899g != null ? c0899g.f5346a : null, c1542d2, i10, i11), c0899g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0903k)) {
            return false;
        }
        C0903k c0903k = (C0903k) obj;
        return AbstractC2326h.m5095a(this.f5358a, c0903k.f5358a) && AbstractC2326h.m5095a(this.f5359b, c0903k.f5359b) && AbstractC2326h.m5095a(this.f5360c, c0903k.f5360c);
    }

    public final int hashCode() {
        int iHashCode = (this.f5359b.hashCode() + (this.f5358a.hashCode() * 31)) * 31;
        C0899g c0899g = this.f5360c;
        return iHashCode + (c0899g != null ? c0899g.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        C0900h c0900h = this.f5358a;
        sb.append((Object) C1573f.m3734h(c0900h.f5347a.mo3670a()));
        sb.append(", brush=null, alpha=");
        InterfaceC1544f interfaceC1544f = c0900h.f5347a;
        interfaceC1544f.getClass();
        sb.append(interfaceC1544f.mo3671c());
        sb.append(", fontSize=");
        sb.append((Object) AbstractC1596m.m3820d(c0900h.f5348b));
        sb.append(", fontWeight=");
        sb.append(c0900h.f5349c);
        sb.append(", fontStyle=null, fontSynthesis=null, fontFamily=");
        sb.append(c0900h.f5350d);
        sb.append(", fontFeatureSettings=");
        sb.append(c0900h.f5351e);
        sb.append(", letterSpacing=");
        sb.append((Object) AbstractC1596m.m3820d(c0900h.f5352f));
        sb.append(", baselineShift=");
        sb.append((Object) null);
        sb.append(", textGeometricTransform=");
        sb.append((Object) null);
        sb.append(", localeList=");
        sb.append((Object) null);
        sb.append(", background=");
        AbstractC0068h.m154n(c0900h.f5353g, sb, ", textDecoration=");
        sb.append((Object) null);
        sb.append(", shadow=");
        sb.append((Object) null);
        sb.append(", drawStyle=null, textAlign=");
        C0896d c0896d = this.f5359b;
        sb.append((Object) AbstractC1445k.m3498Q(c0896d.f5338a));
        sb.append(", textDirection=");
        sb.append((Object) AbstractC1445k.m3499R(c0896d.f5339b));
        sb.append(", lineHeight=");
        sb.append((Object) AbstractC1596m.m3820d(c0896d.f5340c));
        sb.append(", textIndent=");
        sb.append((Object) null);
        sb.append(", platformStyle=");
        sb.append(this.f5360c);
        sb.append(", lineHeightStyle=");
        sb.append(c0896d.f5342e);
        sb.append(", lineBreak=");
        sb.append((Object) AbstractC1445k.m3497P(c0896d.f5343f));
        sb.append(", hyphens=");
        int i7 = c0896d.f5344g;
        sb.append((Object) (i7 == 1 ? "Hyphens.None" : i7 == 2 ? "Hyphens.Auto" : i7 == Integer.MIN_VALUE ? "Hyphens.Unspecified" : "Invalid"));
        sb.append(", textMotion=null)");
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0903k(long j7, C1111k c1111k, long j8, long j9, int i7) {
        long j10 = C1573f.f6961e;
        this(new C0900h(j10 != C1573f.f6961e ? new C1540b(j10) : C1543e.f6929a, (i7 & 2) != 0 ? AbstractC1596m.f7012b : j7, (i7 & 4) != 0 ? null : c1111k, (i7 & 32) != 0 ? null : AbstractC1115o.f5863a, null, (i7 & 128) != 0 ? AbstractC1596m.f7012b : j8, null, null, null, j10, null, null), new C0896d(Integer.MIN_VALUE, Integer.MIN_VALUE, (i7 & 131072) != 0 ? AbstractC1596m.f7012b : j9, null, null, null, 0, Integer.MIN_VALUE), null);
    }
}

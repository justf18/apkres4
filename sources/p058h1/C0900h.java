package p058h1;

import androidx.activity.AbstractC0068h;
import p074j1.AbstractC1115o;
import p074j1.C1111k;
import p089l1.AbstractC1350b;
import p101m5.AbstractC1445k;
import p113o1.InterfaceC1544f;
import p120p0.AbstractC1579l;
import p120p0.C1573f;
import p121p1.AbstractC1596m;
import p121p1.C1597n;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.h */
/* loaded from: classes.dex */
public final class C0900h {

    /* renamed from: a */
    public final InterfaceC1544f f5347a;

    /* renamed from: b */
    public final long f5348b;

    /* renamed from: c */
    public final C1111k f5349c;

    /* renamed from: d */
    public final AbstractC1115o f5350d;

    /* renamed from: e */
    public final String f5351e;

    /* renamed from: f */
    public final long f5352f;

    /* renamed from: g */
    public final long f5353g;

    public C0900h(InterfaceC1544f interfaceC1544f, long j7, C1111k c1111k, AbstractC1115o abstractC1115o, String str, long j8, AbstractC1445k abstractC1445k, AbstractC1445k abstractC1445k2, AbstractC1350b abstractC1350b, long j9, AbstractC1445k abstractC1445k3, AbstractC1579l abstractC1579l) {
        this.f5347a = interfaceC1544f;
        this.f5348b = j7;
        this.f5349c = c1111k;
        this.f5350d = abstractC1115o;
        this.f5351e = str;
        this.f5352f = j8;
        this.f5353g = j9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0900h)) {
            return false;
        }
        C0900h c0900h = (C0900h) obj;
        return (this == c0900h || (AbstractC1596m.m3817a(this.f5348b, c0900h.f5348b) && AbstractC2326h.m5095a(this.f5349c, c0900h.f5349c) && AbstractC2326h.m5095a(this.f5350d, c0900h.f5350d) && AbstractC2326h.m5095a(this.f5351e, c0900h.f5351e) && AbstractC1596m.m3817a(this.f5352f, c0900h.f5352f) && AbstractC2326h.m5095a(null, null) && AbstractC2326h.m5095a(null, null) && AbstractC2326h.m5095a(null, null) && C1573f.m3729c(this.f5353g, c0900h.f5353g))) && AbstractC2326h.m5095a(this.f5347a, c0900h.f5347a) && AbstractC2326h.m5095a(null, null) && AbstractC2326h.m5095a(null, null);
    }

    public final int hashCode() {
        InterfaceC1544f interfaceC1544f = this.f5347a;
        long jMo3670a = interfaceC1544f.mo3670a();
        int i7 = C1573f.f6962f;
        int iHashCode = (Float.hashCode(interfaceC1544f.mo3671c()) + (Long.hashCode(jMo3670a) * 961)) * 31;
        C1597n[] c1597nArr = AbstractC1596m.f7011a;
        int iHashCode2 = (Long.hashCode(this.f5348b) + iHashCode) * 31;
        C1111k c1111k = this.f5349c;
        int i8 = (iHashCode2 + (c1111k != null ? c1111k.f5861c : 0)) * 29791;
        AbstractC1115o abstractC1115o = this.f5350d;
        int iHashCode3 = (i8 + (abstractC1115o != null ? abstractC1115o.hashCode() : 0)) * 31;
        String str = this.f5351e;
        return (((((Long.hashCode(this.f5353g) + ((((((((Long.hashCode(this.f5352f) + ((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31)) * 31) + 0) * 31) + 0) * 31) + 0) * 31)) * 31) + 0) * 31) + 0) * 961;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        InterfaceC1544f interfaceC1544f = this.f5347a;
        sb.append((Object) C1573f.m3734h(interfaceC1544f.mo3670a()));
        sb.append(", brush=null, alpha=");
        sb.append(interfaceC1544f.mo3671c());
        sb.append(", fontSize=");
        sb.append((Object) AbstractC1596m.m3820d(this.f5348b));
        sb.append(", fontWeight=");
        sb.append(this.f5349c);
        sb.append(", fontStyle=null, fontSynthesis=null, fontFamily=");
        sb.append(this.f5350d);
        sb.append(", fontFeatureSettings=");
        sb.append(this.f5351e);
        sb.append(", letterSpacing=");
        sb.append((Object) AbstractC1596m.m3820d(this.f5352f));
        sb.append(", baselineShift=");
        sb.append((Object) null);
        sb.append(", textGeometricTransform=");
        sb.append((Object) null);
        sb.append(", localeList=");
        sb.append((Object) null);
        sb.append(", background=");
        AbstractC0068h.m154n(this.f5353g, sb, ", textDecoration=");
        sb.append((Object) null);
        sb.append(", shadow=");
        sb.append((Object) null);
        sb.append(", platformStyle=null, drawStyle=null)");
        return sb.toString();
    }
}

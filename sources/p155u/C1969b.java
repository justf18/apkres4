package p155u;

import p101m5.AbstractC1445k;
import p112o0.AbstractC1538f;
import p112o0.C1535c;
import p112o0.C1536d;
import p112o0.C1537e;
import p120p0.AbstractC1579l;
import p120p0.C1576i;
import p120p0.C1577j;
import p120p0.InterfaceC1582o;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u.b */
/* loaded from: classes.dex */
public final class C1969b implements InterfaceC1582o {

    /* renamed from: a */
    public final C1968a f7933a;

    /* renamed from: b */
    public final C1968a f7934b;

    /* renamed from: c */
    public final C1968a f7935c;

    /* renamed from: d */
    public final C1968a f7936d;

    public C1969b(C1968a c1968a, C1968a c1968a2, C1968a c1968a3, C1968a c1968a4) {
        this.f7933a = c1968a;
        this.f7934b = c1968a2;
        this.f7935c = c1968a3;
        this.f7936d = c1968a4;
    }

    @Override // p120p0.InterfaceC1582o
    /* renamed from: a */
    public final AbstractC1579l mo3382a(long j7, EnumC1594k enumC1594k, InterfaceC1585b interfaceC1585b) {
        float fM4486a = this.f7933a.m4486a(j7, interfaceC1585b);
        float fM4486a2 = this.f7934b.m4486a(j7, interfaceC1585b);
        float fM4486a3 = this.f7935c.m4486a(j7, interfaceC1585b);
        float fM4486a4 = this.f7936d.m4486a(j7, interfaceC1585b);
        float fMin = Math.min(Math.abs(AbstractC1538f.m3669b(j7)), Math.abs(AbstractC1538f.m3668a(j7)));
        float f7 = fM4486a + fM4486a4;
        if (f7 > fMin) {
            float f8 = fMin / f7;
            fM4486a *= f8;
            fM4486a4 *= f8;
        }
        float f9 = fM4486a2 + fM4486a3;
        if (f9 > fMin) {
            float f10 = fMin / f9;
            fM4486a2 *= f10;
            fM4486a3 *= f10;
        }
        if (fM4486a < 0.0f || fM4486a2 < 0.0f || fM4486a3 < 0.0f || fM4486a4 < 0.0f) {
            throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fM4486a + ", topEnd = " + fM4486a2 + ", bottomEnd = " + fM4486a3 + ", bottomStart = " + fM4486a4 + ")!").toString());
        }
        if (fM4486a + fM4486a2 + fM4486a3 + fM4486a4 == 0.0f) {
            long j8 = C1535c.f6902b;
            return new C1576i(new C1536d(C1535c.m3660b(j8), C1535c.m3661c(j8), AbstractC1538f.m3669b(j7) + C1535c.m3660b(j8), AbstractC1538f.m3668a(j7) + C1535c.m3661c(j8)));
        }
        long j9 = C1535c.f6902b;
        float fM3660b = C1535c.m3660b(j9);
        float fM3661c = C1535c.m3661c(j9);
        float fM3669b = AbstractC1538f.m3669b(j7) + C1535c.m3660b(j9);
        float fM3668a = AbstractC1538f.m3668a(j7) + C1535c.m3661c(j9);
        EnumC1594k enumC1594k2 = EnumC1594k.f7007c;
        long jM3504c = AbstractC1445k.m3504c(enumC1594k == enumC1594k2 ? fM4486a : fM4486a2);
        if (enumC1594k == enumC1594k2) {
            fM4486a = fM4486a2;
        }
        long jM3504c2 = AbstractC1445k.m3504c(fM4486a);
        long jM3504c3 = AbstractC1445k.m3504c(enumC1594k == enumC1594k2 ? fM4486a3 : fM4486a4);
        if (enumC1594k != enumC1594k2) {
            fM4486a4 = fM4486a3;
        }
        return new C1577j(new C1537e(fM3660b, fM3661c, fM3669b, fM3668a, jM3504c, jM3504c2, jM3504c3, AbstractC1445k.m3504c(fM4486a4)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1969b)) {
            return false;
        }
        C1969b c1969b = (C1969b) obj;
        return AbstractC2326h.m5095a(this.f7933a, c1969b.f7933a) && AbstractC2326h.m5095a(this.f7934b, c1969b.f7934b) && AbstractC2326h.m5095a(this.f7935c, c1969b.f7935c) && AbstractC2326h.m5095a(this.f7936d, c1969b.f7936d);
    }

    public final int hashCode() {
        return this.f7936d.hashCode() + ((this.f7935c.hashCode() + ((this.f7934b.hashCode() + (this.f7933a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f7933a + ", topEnd = " + this.f7934b + ", bottomEnd = " + this.f7935c + ", bottomStart = " + this.f7936d + ')';
    }
}

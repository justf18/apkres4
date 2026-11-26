package p175x;

import p155u.C1969b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x.j */
/* loaded from: classes.dex */
public final class C2115j {

    /* renamed from: a */
    public final C1969b f8437a;

    /* renamed from: b */
    public final C1969b f8438b;

    /* renamed from: c */
    public final C1969b f8439c;

    /* renamed from: d */
    public final C1969b f8440d;

    /* renamed from: e */
    public final C1969b f8441e;

    public C2115j() {
        C1969b c1969b = AbstractC2114i.f8432a;
        C1969b c1969b2 = AbstractC2114i.f8433b;
        C1969b c1969b3 = AbstractC2114i.f8434c;
        C1969b c1969b4 = AbstractC2114i.f8435d;
        C1969b c1969b5 = AbstractC2114i.f8436e;
        this.f8437a = c1969b;
        this.f8438b = c1969b2;
        this.f8439c = c1969b3;
        this.f8440d = c1969b4;
        this.f8441e = c1969b5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2115j)) {
            return false;
        }
        C2115j c2115j = (C2115j) obj;
        return AbstractC2326h.m5095a(this.f8437a, c2115j.f8437a) && AbstractC2326h.m5095a(this.f8438b, c2115j.f8438b) && AbstractC2326h.m5095a(this.f8439c, c2115j.f8439c) && AbstractC2326h.m5095a(this.f8440d, c2115j.f8440d) && AbstractC2326h.m5095a(this.f8441e, c2115j.f8441e);
    }

    public final int hashCode() {
        return this.f8441e.hashCode() + ((this.f8440d.hashCode() + ((this.f8439c.hashCode() + ((this.f8438b.hashCode() + (this.f8437a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f8437a + ", small=" + this.f8438b + ", medium=" + this.f8439c + ", large=" + this.f8440d + ", extraLarge=" + this.f8441e + ')';
    }
}

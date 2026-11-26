package p082k1;

import p000a.AbstractC0000a;
import p048g.AbstractC0836a;
import p058h1.AbstractC0902j;
import p058h1.C0894b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k1.b */
/* loaded from: classes.dex */
public final class C1177b {

    /* renamed from: a */
    public final C0894b f6092a;

    /* renamed from: b */
    public final long f6093b;

    public C1177b(C0894b c0894b, long j7) {
        this.f6092a = c0894b;
        int length = c0894b.f5334c.length();
        int i7 = AbstractC0902j.f5356b;
        int i8 = (int) (j7 >> 32);
        int iM33r = AbstractC0000a.m33r(i8, 0, length);
        int i9 = (int) (4294967295L & j7);
        int iM33r2 = AbstractC0000a.m33r(i9, 0, length);
        this.f6093b = (iM33r == i8 && iM33r2 == i9) ? j7 : AbstractC0836a.m2478a(iM33r, iM33r2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1177b)) {
            return false;
        }
        C1177b c1177b = (C1177b) obj;
        long j7 = c1177b.f6093b;
        int i7 = AbstractC0902j.f5356b;
        return this.f6093b == j7 && AbstractC2326h.m5095a(null, null) && AbstractC2326h.m5095a(this.f6092a, c1177b.f6092a);
    }

    public final int hashCode() {
        int iHashCode = this.f6092a.hashCode() * 31;
        int i7 = AbstractC0902j.f5356b;
        return ((Long.hashCode(this.f6093b) + iHashCode) * 31) + 0;
    }

    public final String toString() {
        return "TextFieldValue(text='" + ((Object) this.f6092a) + "', selection=" + ((Object) AbstractC0902j.m2568a(this.f6093b)) + ", composition=" + ((Object) null) + ')';
    }
}

package p187z;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.h0 */
/* loaded from: classes.dex */
public final class C2236h0 {

    /* renamed from: a */
    public final Integer f9148a;

    /* renamed from: b */
    public final Object f9149b;

    public C2236h0(Integer num, Object obj) {
        this.f9148a = num;
        this.f9149b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2236h0)) {
            return false;
        }
        C2236h0 c2236h0 = (C2236h0) obj;
        return this.f9148a.equals(c2236h0.f9148a) && AbstractC2326h.m5095a(this.f9149b, c2236h0.f9149b);
    }

    public final int hashCode() {
        int iHashCode = this.f9148a.hashCode() * 31;
        Object obj = this.f9149b;
        return (obj instanceof Enum ? ((Enum) obj).ordinal() : obj != null ? obj.hashCode() : 0) + iHashCode;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f9148a + ", right=" + this.f9149b + ')';
    }
}

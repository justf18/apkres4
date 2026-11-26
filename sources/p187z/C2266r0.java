package p187z;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.r0 */
/* loaded from: classes.dex */
public final class C2266r0 {

    /* renamed from: a */
    public final String f9298a;

    public C2266r0(String str) {
        this.f9298a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2266r0) && AbstractC2326h.m5095a(this.f9298a, ((C2266r0) obj).f9298a);
    }

    public final int hashCode() {
        return this.f9298a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.f9298a + ')';
    }
}

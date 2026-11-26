package p058h1;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h1.g */
/* loaded from: classes.dex */
public final class C0899g {

    /* renamed from: a */
    public final C0898f f5346a;

    public C0899g(C0898f c0898f) {
        this.f5346a = c0898f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0899g) {
            return AbstractC2326h.m5095a(this.f5346a, ((C0899g) obj).f5346a);
        }
        return false;
    }

    public final int hashCode() {
        C0898f c0898f = this.f5346a;
        if (c0898f != null) {
            return c0898f.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.f5346a + ')';
    }
}

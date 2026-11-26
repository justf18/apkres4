package p149t0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t0.a */
/* loaded from: classes.dex */
public final class C1854a {

    /* renamed from: a */
    public final int f7786a;

    public final boolean equals(Object obj) {
        if (obj instanceof C1854a) {
            return this.f7786a == ((C1854a) obj).f7786a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f7786a);
    }

    public final String toString() {
        int i7 = this.f7786a;
        return i7 == 1 ? "Touch" : i7 == 2 ? "Keyboard" : "Error";
    }
}

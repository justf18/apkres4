package p074j1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j1.a */
/* loaded from: classes.dex */
public final class C1101a implements InterfaceC1114n {

    /* renamed from: c */
    public final int f5849c;

    public C1101a(int i7) {
        this.f5849c = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1101a) && this.f5849c == ((C1101a) obj).f5849c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5849c);
    }

    public final String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f5849c + ')';
    }
}

package p071i6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.e0 */
/* loaded from: classes.dex */
public final class C1032e0 implements InterfaceC1056m0 {

    /* renamed from: c */
    public final boolean f5702c;

    public C1032e0(boolean z6) {
        this.f5702c = z6;
    }

    @Override // p071i6.InterfaceC1056m0
    /* renamed from: b */
    public final boolean mo2853b() {
        return this.f5702c;
    }

    @Override // p071i6.InterfaceC1056m0
    /* renamed from: e */
    public final C1021a1 mo2854e() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f5702c ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}

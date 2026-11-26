package p081k0;

import androidx.compose.p008ui.platform.C0172p0;
import okhttp3.HttpUrl;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k0.a */
/* loaded from: classes.dex */
public final class C1171a implements InterfaceC1174d {

    /* renamed from: a */
    public final InterfaceC1174d f6076a;

    /* renamed from: b */
    public final InterfaceC1174d f6077b;

    public C1171a(InterfaceC1174d interfaceC1174d, InterfaceC1174d interfaceC1174d2) {
        this.f6076a = interfaceC1174d;
        this.f6077b = interfaceC1174d2;
    }

    @Override // p081k0.InterfaceC1174d
    /* renamed from: b */
    public final boolean mo1488b(C0172p0 c0172p0) {
        return this.f6076a.mo1488b(c0172p0) && this.f6077b.mo1488b(c0172p0);
    }

    @Override // p081k0.InterfaceC1174d
    /* renamed from: c */
    public final Object mo1489c(Object obj) {
        return this.f6077b.mo1489c(this.f6076a.mo1489c(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1171a)) {
            return false;
        }
        C1171a c1171a = (C1171a) obj;
        return AbstractC2326h.m5095a(this.f6076a, c1171a.f6076a) && AbstractC2326h.m5095a(this.f6077b, c1171a.f6077b);
    }

    public final int hashCode() {
        return (this.f6077b.hashCode() * 31) + this.f6076a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) mo1489c(HttpUrl.FRAGMENT_ENCODE_SET)) + ']';
    }
}

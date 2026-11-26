package p042f1;

import p093l5.InterfaceC1378a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f1.a */
/* loaded from: classes.dex */
public final class C0801a {

    /* renamed from: a */
    public final String f5053a;

    /* renamed from: b */
    public final InterfaceC1378a f5054b;

    public C0801a(String str, InterfaceC1378a interfaceC1378a) {
        this.f5053a = str;
        this.f5054b = interfaceC1378a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0801a)) {
            return false;
        }
        C0801a c0801a = (C0801a) obj;
        return AbstractC2326h.m5095a(this.f5053a, c0801a.f5053a) && AbstractC2326h.m5095a(this.f5054b, c0801a.f5054b);
    }

    public final int hashCode() {
        String str = this.f5053a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC1378a interfaceC1378a = this.f5054b;
        return iHashCode + (interfaceC1378a != null ? interfaceC1378a.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f5053a + ", action=" + this.f5054b + ')';
    }
}

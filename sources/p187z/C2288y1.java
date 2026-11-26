package p187z;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.y1 */
/* loaded from: classes.dex */
public final class C2288y1 implements InterfaceC2282w1 {

    /* renamed from: c */
    public final Object f9357c;

    public C2288y1(Object obj) {
        this.f9357c = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2288y1) && AbstractC2326h.m5095a(this.f9357c, ((C2288y1) obj).f9357c);
    }

    @Override // p187z.InterfaceC2282w1
    public final Object getValue() {
        return this.f9357c;
    }

    public final int hashCode() {
        Object obj = this.f9357c;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f9357c + ')';
    }
}

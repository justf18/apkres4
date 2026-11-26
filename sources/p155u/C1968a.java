package p155u;

import p121p1.InterfaceC1585b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u.a */
/* loaded from: classes.dex */
public final class C1968a {

    /* renamed from: a */
    public final float f7932a;

    public C1968a(float f7) {
        this.f7932a = f7;
    }

    /* renamed from: a */
    public final float m4486a(long j7, InterfaceC1585b interfaceC1585b) {
        return interfaceC1585b.mo1588e(this.f7932a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1968a) && Float.compare(this.f7932a, ((C1968a) obj).f7932a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7932a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f7932a + ".dp)";
    }
}

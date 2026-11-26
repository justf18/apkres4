package p121p1;

import p128q1.InterfaceC1692a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.l */
/* loaded from: classes.dex */
public final class C1595l implements InterfaceC1692a {

    /* renamed from: a */
    public final float f7010a;

    public C1595l(float f7) {
        this.f7010a = f7;
    }

    @Override // p128q1.InterfaceC1692a
    /* renamed from: a */
    public final float mo3816a(float f7) {
        return f7 * this.f7010a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1595l) && Float.compare(this.f7010a, ((C1595l) obj).f7010a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7010a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f7010a + ')';
    }
}

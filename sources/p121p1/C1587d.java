package p121p1;

import androidx.activity.AbstractC0068h;
import p128q1.InterfaceC1692a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.d */
/* loaded from: classes.dex */
public final class C1587d implements InterfaceC1585b {

    /* renamed from: c */
    public final float f6988c;

    /* renamed from: d */
    public final float f6989d;

    /* renamed from: e */
    public final InterfaceC1692a f6990e;

    public C1587d(float f7, float f8, InterfaceC1692a interfaceC1692a) {
        this.f6988c = f7;
        this.f6989d = f8;
        this.f6990e = interfaceC1692a;
    }

    @Override // p121p1.InterfaceC1585b
    /* renamed from: b */
    public final float mo1466b() {
        return this.f6989d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1587d)) {
            return false;
        }
        C1587d c1587d = (C1587d) obj;
        return Float.compare(this.f6988c, c1587d.f6988c) == 0 && Float.compare(this.f6989d, c1587d.f6989d) == 0 && AbstractC2326h.m5095a(this.f6990e, c1587d.f6990e);
    }

    @Override // p121p1.InterfaceC1585b
    public final float getDensity() {
        return this.f6988c;
    }

    @Override // p121p1.InterfaceC1585b
    /* renamed from: h */
    public final float mo1589h(long j7) {
        if (C1597n.m3821a(AbstractC1596m.m3818b(j7), 4294967296L)) {
            return this.f6990e.mo3816a(AbstractC1596m.m3819c(j7));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public final int hashCode() {
        return this.f6990e.hashCode() + AbstractC0068h.m145e(Float.hashCode(this.f6988c) * 31, this.f6989d, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f6988c + ", fontScale=" + this.f6989d + ", converter=" + this.f6990e + ')';
    }
}

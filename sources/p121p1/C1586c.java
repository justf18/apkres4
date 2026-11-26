package p121p1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p1.c */
/* loaded from: classes.dex */
public final class C1586c implements InterfaceC1585b {

    /* renamed from: c */
    public final float f6986c;

    /* renamed from: d */
    public final float f6987d;

    public C1586c(float f7, float f8) {
        this.f6986c = f7;
        this.f6987d = f8;
    }

    @Override // p121p1.InterfaceC1585b
    /* renamed from: b */
    public final float mo1466b() {
        return this.f6987d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1586c)) {
            return false;
        }
        C1586c c1586c = (C1586c) obj;
        return Float.compare(this.f6986c, c1586c.f6986c) == 0 && Float.compare(this.f6987d, c1586c.f6987d) == 0;
    }

    @Override // p121p1.InterfaceC1585b
    public final float getDensity() {
        return this.f6986c;
    }

    public final int hashCode() {
        return Float.hashCode(this.f6987d) + (Float.hashCode(this.f6986c) * 31);
    }

    public final String toString() {
        return "DensityImpl(density=" + this.f6986c + ", fontScale=" + this.f6987d + ')';
    }
}

package p127q0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.q */
/* loaded from: classes.dex */
public final class C1691q {

    /* renamed from: a */
    public final float f7299a;

    /* renamed from: b */
    public final float f7300b;

    public C1691q(float f7, float f8) {
        this.f7299a = f7;
        this.f7300b = f8;
    }

    /* renamed from: a */
    public final float[] m3965a() {
        float f7 = this.f7299a;
        float f8 = this.f7300b;
        return new float[]{f7 / f8, 1.0f, ((1.0f - f7) - f8) / f8};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1691q)) {
            return false;
        }
        C1691q c1691q = (C1691q) obj;
        return Float.compare(this.f7299a, c1691q.f7299a) == 0 && Float.compare(this.f7300b, c1691q.f7300b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f7300b) + (Float.hashCode(this.f7299a) * 31);
    }

    public final String toString() {
        return "WhitePoint(x=" + this.f7299a + ", y=" + this.f7300b + ')';
    }
}

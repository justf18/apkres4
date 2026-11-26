package p039e6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e6.d */
/* loaded from: classes.dex */
public final class C0758d extends C0756b {

    /* renamed from: f */
    public static final C0758d f4824f = new C0758d(1, 0, 1);

    @Override // p039e6.C0756b
    public final boolean equals(Object obj) {
        if (!(obj instanceof C0758d)) {
            return false;
        }
        if (isEmpty() && ((C0758d) obj).isEmpty()) {
            return true;
        }
        C0758d c0758d = (C0758d) obj;
        return this.f4817c == c0758d.f4817c && this.f4818d == c0758d.f4818d;
    }

    @Override // p039e6.C0756b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f4817c * 31) + this.f4818d;
    }

    @Override // p039e6.C0756b
    public final boolean isEmpty() {
        return this.f4817c > this.f4818d;
    }

    @Override // p039e6.C0756b
    public final String toString() {
        return this.f4817c + ".." + this.f4818d;
    }
}

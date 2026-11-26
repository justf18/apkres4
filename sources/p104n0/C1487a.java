package p104n0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n0.a */
/* loaded from: classes.dex */
public final class C1487a {

    /* renamed from: a */
    public final int f6788a;

    /* renamed from: a */
    public static String m3583a(int i7) {
        return i7 == 1 ? "Next" : i7 == 2 ? "Previous" : i7 == 3 ? "Left" : i7 == 4 ? "Right" : i7 == 5 ? "Up" : i7 == 6 ? "Down" : i7 == 7 ? "Enter" : i7 == 8 ? "Exit" : "Invalid FocusDirection";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1487a) {
            return this.f6788a == ((C1487a) obj).f6788a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6788a);
    }

    public final String toString() {
        return m3583a(this.f6788a);
    }
}

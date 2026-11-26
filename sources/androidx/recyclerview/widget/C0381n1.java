package androidx.recyclerview.widget;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.n1 */
/* loaded from: classes.dex */
public final class C0381n1 {

    /* renamed from: a */
    public int f2073a;

    /* renamed from: b */
    public int f2074b;

    /* renamed from: c */
    public int f2075c;

    /* renamed from: d */
    public int f2076d;

    /* renamed from: e */
    public int f2077e;

    /* renamed from: a */
    public final boolean m1330a() {
        int i7 = this.f2073a;
        int i8 = 2;
        if ((i7 & 7) != 0) {
            int i9 = this.f2076d;
            int i10 = this.f2074b;
            if (((i9 > i10 ? 1 : i9 == i10 ? 2 : 4) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 112) != 0) {
            int i11 = this.f2076d;
            int i12 = this.f2075c;
            if ((((i11 > i12 ? 1 : i11 == i12 ? 2 : 4) << 4) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 1792) != 0) {
            int i13 = this.f2077e;
            int i14 = this.f2074b;
            if ((((i13 > i14 ? 1 : i13 == i14 ? 2 : 4) << 8) & i7) == 0) {
                return false;
            }
        }
        if ((i7 & 28672) != 0) {
            int i15 = this.f2077e;
            int i16 = this.f2075c;
            if (i15 > i16) {
                i8 = 1;
            } else if (i15 != i16) {
                i8 = 4;
            }
            if ((i7 & (i8 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}

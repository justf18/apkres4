package p086k6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k6.i */
/* loaded from: classes.dex */
public abstract class AbstractC1210i {

    /* renamed from: a */
    public static final C1209h f6195a = new C1209h();

    /* renamed from: a */
    public static C1203b m3120a(int i7, int i8, int i9) {
        if ((i9 & 2) != 0) {
            i8 = 1;
        }
        if (i7 == -2) {
            if (i8 != 1) {
                return new C1214m(1, i8);
            }
            InterfaceC1207f.f6193a.getClass();
            return new C1203b(C1206e.f6192b);
        }
        if (i7 != -1) {
            return i7 != 0 ? i7 != Integer.MAX_VALUE ? i8 == 1 ? new C1203b(i7) : new C1214m(i7, i8) : new C1203b(Integer.MAX_VALUE) : i8 == 1 ? new C1203b(0) : new C1214m(1, i8);
        }
        if (i8 == 1) {
            return new C1214m(1, 2);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }
}

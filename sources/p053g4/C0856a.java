package p053g4;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g4.a */
/* loaded from: classes.dex */
public final class C0856a {

    /* renamed from: a */
    public final int f5240a;

    /* renamed from: b */
    public final float f5241b;

    /* renamed from: c */
    public int f5242c;

    /* renamed from: d */
    public int f5243d;

    /* renamed from: e */
    public final float f5244e;

    /* renamed from: f */
    public final float f5245f;

    /* renamed from: g */
    public final int f5246g;

    /* renamed from: h */
    public final float f5247h;

    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C0856a(int r4, float r5, float r6, float r7, int r8, float r9, int r10, float r11, int r12, float r13) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p053g4.C0856a.<init>(int, float, float, float, int, float, int, float, int, float):void");
    }

    /* renamed from: a */
    public static C0856a m2533a(float f7, float f8, float f9, float f10, int[] iArr, float f11, int[] iArr2, float f12, int[] iArr3) {
        C0856a c0856a = null;
        int i7 = 1;
        for (int i8 : iArr3) {
            int length = iArr2.length;
            int i9 = 0;
            while (i9 < length) {
                int i10 = iArr2[i9];
                int length2 = iArr.length;
                int i11 = 0;
                while (i11 < length2) {
                    int i12 = length;
                    int i13 = i9;
                    int i14 = i7;
                    int i15 = length2;
                    int i16 = i11;
                    C0856a c0856a2 = new C0856a(i14, f8, f9, f10, iArr[i11], f11, i10, f12, i8, f7);
                    float f13 = c0856a2.f5247h;
                    if (c0856a == null || f13 < c0856a.f5247h) {
                        if (f13 == 0.0f) {
                            return c0856a2;
                        }
                        c0856a = c0856a2;
                    }
                    int i17 = i14 + 1;
                    i11 = i16 + 1;
                    i9 = i13;
                    i7 = i17;
                    length = i12;
                    length2 = i15;
                }
                i9++;
                i7 = i7;
                length = length;
            }
        }
        return c0856a;
    }

    public final String toString() {
        return "Arrangement [priority=" + this.f5240a + ", smallCount=" + this.f5242c + ", smallSize=" + this.f5241b + ", mediumCount=" + this.f5243d + ", mediumSize=" + this.f5244e + ", largeCount=" + this.f5246g + ", largeSize=" + this.f5245f + ", cost=" + this.f5247h + "]";
    }
}

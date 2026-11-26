package p022c6;

import p031d6.C0734a;
import p168v5.AbstractC2045a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c6.d */
/* loaded from: classes.dex */
public abstract class AbstractC0567d {

    /* renamed from: c */
    public static final C0566c f3049c = new C0566c();

    /* renamed from: d */
    public static final AbstractC0564a f3050d;

    static {
        Integer num = AbstractC2045a.f8094a;
        f3050d = (num == null || num.intValue() >= 34) ? new C0734a() : new C0565b();
    }

    /* renamed from: a */
    public abstract int mo1791a(int i7);

    /* renamed from: b */
    public abstract int mo1792b();

    /* renamed from: c */
    public int mo1794c(int i7, int i8) {
        int iMo1792b;
        int i9;
        int iMo1791a;
        if (i8 <= i7) {
            throw new IllegalArgumentException(("Random range is empty: [" + Integer.valueOf(i7) + ", " + Integer.valueOf(i8) + ").").toString());
        }
        int i10 = i8 - i7;
        if (i10 > 0 || i10 == Integer.MIN_VALUE) {
            if (((-i10) & i10) == i10) {
                iMo1791a = mo1791a(31 - Integer.numberOfLeadingZeros(i10));
            } else {
                do {
                    iMo1792b = mo1792b() >>> 1;
                    i9 = iMo1792b % i10;
                } while ((i10 - 1) + (iMo1792b - i9) < 0);
                iMo1791a = i9;
            }
            return i7 + iMo1791a;
        }
        while (true) {
            int iMo1792b2 = mo1792b();
            if (i7 <= iMo1792b2 && iMo1792b2 < i8) {
                return iMo1792b2;
            }
        }
    }
}

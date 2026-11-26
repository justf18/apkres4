package p120p0;

import p091l3.C1372i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p0.g */
/* loaded from: classes.dex */
public abstract class AbstractC1574g implements Comparable {

    /* renamed from: c */
    public static final C1372i f6964c = new C1372i(4);

    /* renamed from: d */
    public static final float f6965d;

    static {
        m3735a(1.0f);
        m3735a(-1.0f);
        f6965d = Float.intBitsToFloat(1056964608);
    }

    /* renamed from: a */
    public static short m3735a(float f7) {
        int i7;
        f6964c.getClass();
        int iFloatToRawIntBits = Float.floatToRawIntBits(f7);
        int i8 = iFloatToRawIntBits >>> 31;
        int i9 = (iFloatToRawIntBits >>> 23) & 255;
        int i10 = 8388607 & iFloatToRawIntBits;
        int i11 = 31;
        int i12 = 0;
        if (i9 != 255) {
            int i13 = i9 - 112;
            if (i13 >= 31) {
                i11 = 49;
            } else if (i13 > 0) {
                i12 = i10 >> 13;
                if ((iFloatToRawIntBits & 4096) != 0) {
                    i7 = (((i13 << 10) | i12) + 1) | (i8 << 15);
                    return (short) i7;
                }
                i11 = i13;
            } else if (i13 >= -10) {
                int i14 = (8388608 | i10) >> (1 - i13);
                if ((i14 & 4096) != 0) {
                    i14 += 8192;
                }
                i11 = 0;
                i12 = i14 >> 13;
            } else {
                i11 = 0;
            }
        } else if (i10 != 0) {
            i12 = 512;
        }
        i7 = (i8 << 15) | (i11 << 10) | i12;
        return (short) i7;
    }

    /* renamed from: b */
    public static final float m3736b(short s4) {
        int i7;
        int i8;
        int i9;
        int i10 = Short.MIN_VALUE & s4;
        int i11 = ((65535 & s4) >>> 10) & 31;
        int i12 = s4 & 1023;
        if (i11 != 0) {
            int i13 = i12 << 13;
            if (i11 == 31) {
                i7 = 255;
                if (i13 != 0) {
                    i13 |= 4194304;
                }
            } else {
                i7 = i11 + 112;
            }
            int i14 = i7;
            i8 = i13;
            i9 = i14;
        } else {
            if (i12 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i12 + 1056964608) - f6965d;
                return i10 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i9 = 0;
            i8 = 0;
        }
        return Float.intBitsToFloat((i9 << 23) | (i10 << 16) | i8);
    }
}

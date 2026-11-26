package p128q1;

import java.util.Arrays;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q1.c */
/* loaded from: classes.dex */
public final class C1694c implements InterfaceC1692a {

    /* renamed from: a */
    public final float[] f7304a;

    /* renamed from: b */
    public final float[] f7305b;

    public C1694c(float[] fArr, float[] fArr2) {
        if (fArr.length != fArr2.length || fArr.length == 0) {
            throw new IllegalArgumentException("Array lengths must match and be nonzero");
        }
        this.f7304a = fArr;
        this.f7305b = fArr2;
    }

    @Override // p128q1.InterfaceC1692a
    /* renamed from: a */
    public final float mo3816a(float f7) {
        float f8;
        float f9;
        float f10;
        float f11;
        float fAbs = Math.abs(f7);
        float fSignum = Math.signum(f7);
        float[] fArr = this.f7304a;
        int iBinarySearch = Arrays.binarySearch(fArr, fAbs);
        float[] fArr2 = this.f7305b;
        if (iBinarySearch >= 0) {
            f7 = fArr2[iBinarySearch];
        } else {
            int i7 = -(iBinarySearch + 1);
            int i8 = i7 - 1;
            if (i8 < fArr.length - 1) {
                if (i8 == -1) {
                    float f12 = fArr[0];
                    f10 = fArr2[0];
                    f11 = f12;
                    f9 = 0.0f;
                    f8 = 0.0f;
                } else {
                    float f13 = fArr[i8];
                    float f14 = fArr[i7];
                    f8 = fArr2[i8];
                    f9 = f13;
                    f10 = fArr2[i7];
                    f11 = f14;
                }
                return (((f10 - f8) * Math.max(0.0f, Math.min(1.0f, f9 == f11 ? 0.0f : (fAbs - f9) / (f11 - f9)))) + f8) * fSignum;
            }
            float f15 = fArr[fArr.length - 1];
            float f16 = fArr2[fArr.length - 1];
            if (f15 == 0.0f) {
                return 0.0f;
            }
            fSignum = f16 / f15;
        }
        return fSignum * f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1694c)) {
            return false;
        }
        C1694c c1694c = (C1694c) obj;
        return Arrays.equals(this.f7304a, c1694c.f7304a) && Arrays.equals(this.f7305b, c1694c.f7305b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7305b) + (Arrays.hashCode(this.f7304a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FontScaleConverter{fromSpValues=");
        String string = Arrays.toString(this.f7304a);
        AbstractC2326h.m5098d("toString(this)", string);
        sb.append(string);
        sb.append(", toDpValues=");
        String string2 = Arrays.toString(this.f7305b);
        AbstractC2326h.m5098d("toString(this)", string2);
        sb.append(string2);
        sb.append('}');
        return sb.toString();
    }
}

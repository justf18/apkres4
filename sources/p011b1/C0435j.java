package p011b1;

import java.util.Arrays;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.j */
/* loaded from: classes.dex */
public final class C0435j {

    /* renamed from: a */
    public int[] f2404a;

    /* renamed from: b */
    public int f2405b;

    public C0435j() {
        this.f2404a = new int[10];
    }

    /* renamed from: a */
    public int m1503a(int i7) {
        int i8 = this.f2405b;
        return i8 > 0 ? this.f2404a[i8 - 1] : i7;
    }

    /* renamed from: b */
    public int m1504b() {
        int[] iArr = this.f2404a;
        int i7 = this.f2405b - 1;
        this.f2405b = i7;
        return iArr[i7];
    }

    /* renamed from: c */
    public void m1505c(int i7) {
        int i8 = this.f2405b;
        int[] iArr = this.f2404a;
        if (i8 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f2404a = iArrCopyOf;
        }
        int[] iArr2 = this.f2404a;
        int i9 = this.f2405b;
        this.f2405b = i9 + 1;
        iArr2[i9] = i7;
    }

    /* renamed from: d */
    public void m1506d(int i7, int i8, int i9) {
        int i10 = this.f2405b;
        int i11 = i10 + 3;
        int[] iArr = this.f2404a;
        if (i11 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f2404a = iArrCopyOf;
        }
        int[] iArr2 = this.f2404a;
        iArr2[i10] = i7 + i9;
        iArr2[i10 + 1] = i8 + i9;
        iArr2[i10 + 2] = i9;
        this.f2405b = i11;
    }

    /* renamed from: e */
    public void m1507e(int i7, int i8, int i9, int i10) {
        int i11 = this.f2405b;
        int i12 = i11 + 4;
        int[] iArr = this.f2404a;
        if (i12 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f2404a = iArrCopyOf;
        }
        int[] iArr2 = this.f2404a;
        iArr2[i11] = i7;
        iArr2[i11 + 1] = i8;
        iArr2[i11 + 2] = i9;
        iArr2[i11 + 3] = i10;
        this.f2405b = i12;
    }

    /* renamed from: f */
    public void m1508f(int i7, int i8) {
        if (i7 < i8) {
            int i9 = i7 - 3;
            for (int i10 = i7; i10 < i8; i10 += 3) {
                int[] iArr = this.f2404a;
                int i11 = iArr[i10];
                int i12 = iArr[i8];
                if (i11 < i12 || (i11 == i12 && iArr[i10 + 1] <= iArr[i8 + 1])) {
                    i9 += 3;
                    m1509g(i9, i10);
                }
            }
            m1509g(i9 + 3, i8);
            m1508f(i7, i9);
            m1508f(i9 + 6, i8);
        }
    }

    /* renamed from: g */
    public void m1509g(int i7, int i8) {
        int[] iArr = this.f2404a;
        int i9 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = i9;
        int i10 = i7 + 1;
        int i11 = i8 + 1;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
        int i13 = i7 + 2;
        int i14 = i8 + 2;
        int i15 = iArr[i13];
        iArr[i13] = iArr[i14];
        iArr[i14] = i15;
    }

    public C0435j(int i7) {
        this.f2404a = new int[i7];
    }
}

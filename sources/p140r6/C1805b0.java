package p140r6;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p101m5.AbstractC1444j;
import p147s6.AbstractC1850b;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.b0 */
/* loaded from: classes.dex */
public final class C1805b0 extends C1823n {

    /* renamed from: g */
    public final transient byte[][] f7704g;

    /* renamed from: h */
    public final transient int[] f7705h;

    public C1805b0(byte[][] bArr, int[] iArr) {
        super(C1823n.f7724f.f7725c);
        this.f7704g = bArr;
        this.f7705h = iArr;
    }

    @Override // p140r6.C1823n
    /* renamed from: a */
    public final String mo4118a() {
        return new C1823n(m4128l()).mo4118a();
    }

    @Override // p140r6.C1823n
    /* renamed from: b */
    public final C1823n mo4119b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f7704g;
        int length = bArr.length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            int[] iArr = this.f7705h;
            int i9 = iArr[length + i7];
            int i10 = iArr[i7];
            messageDigest.update(bArr[i7], i9, i10 - i8);
            i7++;
            i8 = i10;
        }
        byte[] bArrDigest = messageDigest.digest();
        AbstractC2326h.m5096b(bArrDigest);
        return new C1823n(bArrDigest);
    }

    @Override // p140r6.C1823n
    /* renamed from: c */
    public final int mo4120c() {
        return this.f7705h[this.f7704g.length - 1];
    }

    @Override // p140r6.C1823n
    /* renamed from: d */
    public final String mo4121d() {
        return new C1823n(m4128l()).mo4121d();
    }

    @Override // p140r6.C1823n
    /* renamed from: e */
    public final byte[] mo4122e() {
        return m4128l();
    }

    @Override // p140r6.C1823n
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1823n)) {
            return false;
        }
        C1823n c1823n = (C1823n) obj;
        return c1823n.mo4120c() == mo4120c() && mo4125h(c1823n, mo4120c());
    }

    @Override // p140r6.C1823n
    /* renamed from: f */
    public final byte mo4123f(int i7) {
        byte[][] bArr = this.f7704g;
        int length = bArr.length - 1;
        int[] iArr = this.f7705h;
        AbstractC1804b.m4113e(iArr[length], i7, 1L);
        int iM4208b = AbstractC1850b.m4208b(this, i7);
        return bArr[iM4208b][(i7 - (iM4208b == 0 ? 0 : iArr[iM4208b - 1])) + iArr[bArr.length + iM4208b]];
    }

    @Override // p140r6.C1823n
    /* renamed from: g */
    public final boolean mo4124g(int i7, byte[] bArr, int i8, int i9) {
        AbstractC2326h.m5099e("other", bArr);
        if (i7 < 0 || i7 > mo4120c() - i9 || i8 < 0 || i8 > bArr.length - i9) {
            return false;
        }
        int i10 = i9 + i7;
        int iM4208b = AbstractC1850b.m4208b(this, i7);
        while (i7 < i10) {
            int[] iArr = this.f7705h;
            int i11 = iM4208b == 0 ? 0 : iArr[iM4208b - 1];
            int i12 = iArr[iM4208b] - i11;
            byte[][] bArr2 = this.f7704g;
            int i13 = iArr[bArr2.length + iM4208b];
            int iMin = Math.min(i10, i12 + i11) - i7;
            if (!AbstractC1804b.m4109a((i7 - i11) + i13, i8, iMin, bArr2[iM4208b], bArr)) {
                return false;
            }
            i8 += iMin;
            i7 += iMin;
            iM4208b++;
        }
        return true;
    }

    @Override // p140r6.C1823n
    /* renamed from: h */
    public final boolean mo4125h(C1823n c1823n, int i7) {
        AbstractC2326h.m5099e("other", c1823n);
        if (mo4120c() - i7 >= 0) {
            int iM4208b = AbstractC1850b.m4208b(this, 0);
            int i8 = 0;
            int i9 = 0;
            while (i8 < i7) {
                int[] iArr = this.f7705h;
                int i10 = iM4208b == 0 ? 0 : iArr[iM4208b - 1];
                int i11 = iArr[iM4208b] - i10;
                byte[][] bArr = this.f7704g;
                int i12 = iArr[bArr.length + iM4208b];
                int iMin = Math.min(i7, i11 + i10) - i8;
                if (c1823n.mo4124g(i9, bArr[iM4208b], (i8 - i10) + i12, iMin)) {
                    i9 += iMin;
                    i8 += iMin;
                    iM4208b++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // p140r6.C1823n
    public final int hashCode() {
        int i7 = this.f7726d;
        if (i7 != 0) {
            return i7;
        }
        byte[][] bArr = this.f7704g;
        int length = bArr.length;
        int i8 = 0;
        int i9 = 1;
        int i10 = 0;
        while (i8 < length) {
            int[] iArr = this.f7705h;
            int i11 = iArr[length + i8];
            int i12 = iArr[i8];
            byte[] bArr2 = bArr[i8];
            int i13 = (i12 - i10) + i11;
            while (i11 < i13) {
                i9 = (i9 * 31) + bArr2[i11];
                i11++;
            }
            i8++;
            i10 = i12;
        }
        this.f7726d = i9;
        return i9;
    }

    @Override // p140r6.C1823n
    /* renamed from: i */
    public final C1823n mo4126i() {
        return new C1823n(m4128l()).mo4126i();
    }

    @Override // p140r6.C1823n
    /* renamed from: k */
    public final void mo4127k(int i7, C1820k c1820k) {
        int iM4208b = AbstractC1850b.m4208b(this, 0);
        int i8 = 0;
        while (i8 < i7) {
            int[] iArr = this.f7705h;
            int i9 = iM4208b == 0 ? 0 : iArr[iM4208b - 1];
            int i10 = iArr[iM4208b] - i9;
            byte[][] bArr = this.f7704g;
            int i11 = iArr[bArr.length + iM4208b];
            int iMin = Math.min(i7, i10 + i9) - i8;
            int i12 = (i8 - i9) + i11;
            C1835z c1835z = new C1835z(bArr[iM4208b], i12, i12 + iMin, true, false);
            C1835z c1835z2 = c1820k.f7722c;
            if (c1835z2 == null) {
                c1835z.f7762g = c1835z;
                c1835z.f7761f = c1835z;
                c1820k.f7722c = c1835z;
            } else {
                C1835z c1835z3 = c1835z2.f7762g;
                AbstractC2326h.m5096b(c1835z3);
                c1835z3.m4187b(c1835z);
            }
            i8 += iMin;
            iM4208b++;
        }
        c1820k.f7723d += i7;
    }

    /* renamed from: l */
    public final byte[] m4128l() {
        byte[] bArr = new byte[mo4120c()];
        byte[][] bArr2 = this.f7704g;
        int length = bArr2.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < length) {
            int[] iArr = this.f7705h;
            int i10 = iArr[length + i7];
            int i11 = iArr[i7];
            int i12 = i11 - i8;
            AbstractC1444j.m3471W(i9, i10, i10 + i12, bArr2[i7], bArr);
            i9 += i12;
            i7++;
            i8 = i11;
        }
        return bArr;
    }

    @Override // p140r6.C1823n
    public final String toString() {
        return new C1823n(m4128l()).toString();
    }
}

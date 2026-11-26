package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.Closeable;
import java.util.Arrays;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.i */
/* loaded from: classes.dex */
public final class C1818i implements Closeable {

    /* renamed from: c */
    public C1820k f7713c;

    /* renamed from: d */
    public boolean f7714d;

    /* renamed from: e */
    public C1835z f7715e;

    /* renamed from: g */
    public byte[] f7717g;

    /* renamed from: f */
    public long f7716f = -1;

    /* renamed from: h */
    public int f7718h = -1;

    /* renamed from: i */
    public int f7719i = -1;

    /* renamed from: b */
    public final void m4130b(long j7) {
        C1820k c1820k = this.f7713c;
        if (c1820k == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (!this.f7714d) {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
        }
        long j8 = c1820k.f7723d;
        if (j7 <= j8) {
            if (j7 < 0) {
                throw new IllegalArgumentException(AbstractC0068h.m149i("newSize < 0: ", j7).toString());
            }
            long j9 = j8 - j7;
            while (true) {
                if (j9 <= 0) {
                    break;
                }
                C1835z c1835z = c1820k.f7722c;
                AbstractC2326h.m5096b(c1835z);
                C1835z c1835z2 = c1835z.f7762g;
                AbstractC2326h.m5096b(c1835z2);
                int i7 = c1835z2.f7758c;
                long j10 = i7 - c1835z2.f7757b;
                if (j10 > j9) {
                    c1835z2.f7758c = i7 - ((int) j9);
                    break;
                } else {
                    c1820k.f7722c = c1835z2.m4186a();
                    AbstractC1803a0.m4107a(c1835z2);
                    j9 -= j10;
                }
            }
            this.f7715e = null;
            this.f7716f = j7;
            this.f7717g = null;
            this.f7718h = -1;
            this.f7719i = -1;
        } else if (j7 > j8) {
            long j11 = j7 - j8;
            int i8 = 1;
            boolean z6 = true;
            for (long j12 = 0; j11 > j12; j12 = 0) {
                C1835z c1835zM4141I = c1820k.m4141I(i8);
                int iMin = (int) Math.min(j11, 8192 - c1835zM4141I.f7758c);
                int i9 = c1835zM4141I.f7758c + iMin;
                c1835zM4141I.f7758c = i9;
                j11 -= iMin;
                if (z6) {
                    this.f7715e = c1835zM4141I;
                    this.f7716f = j8;
                    this.f7717g = c1835zM4141I.f7756a;
                    this.f7718h = i9 - iMin;
                    this.f7719i = i9;
                    z6 = false;
                }
                i8 = 1;
            }
        }
        c1820k.f7723d = j7;
    }

    /* renamed from: c */
    public final int m4131c(long j7) {
        C1820k c1820k = this.f7713c;
        if (c1820k == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        if (j7 >= -1) {
            long j8 = c1820k.f7723d;
            if (j7 <= j8) {
                if (j7 == -1 || j7 == j8) {
                    this.f7715e = null;
                    this.f7716f = j7;
                    this.f7717g = null;
                    this.f7718h = -1;
                    this.f7719i = -1;
                    return -1;
                }
                C1835z c1835z = c1820k.f7722c;
                C1835z c1835z2 = this.f7715e;
                long j9 = 0;
                if (c1835z2 != null) {
                    long j10 = this.f7716f - (this.f7718h - c1835z2.f7757b);
                    if (j10 > j7) {
                        c1835z2 = c1835z;
                        c1835z = c1835z2;
                        j8 = j10;
                    } else {
                        j9 = j10;
                    }
                } else {
                    c1835z2 = c1835z;
                }
                if (j8 - j7 > j7 - j9) {
                    while (true) {
                        AbstractC2326h.m5096b(c1835z2);
                        long j11 = (c1835z2.f7758c - c1835z2.f7757b) + j9;
                        if (j7 < j11) {
                            break;
                        }
                        c1835z2 = c1835z2.f7761f;
                        j9 = j11;
                    }
                } else {
                    while (j8 > j7) {
                        AbstractC2326h.m5096b(c1835z);
                        c1835z = c1835z.f7762g;
                        AbstractC2326h.m5096b(c1835z);
                        j8 -= c1835z.f7758c - c1835z.f7757b;
                    }
                    c1835z2 = c1835z;
                    j9 = j8;
                }
                if (this.f7714d) {
                    AbstractC2326h.m5096b(c1835z2);
                    if (c1835z2.f7759d) {
                        byte[] bArr = c1835z2.f7756a;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        AbstractC2326h.m5098d("copyOf(this, size)", bArrCopyOf);
                        C1835z c1835z3 = new C1835z(bArrCopyOf, c1835z2.f7757b, c1835z2.f7758c, false, true);
                        if (c1820k.f7722c == c1835z2) {
                            c1820k.f7722c = c1835z3;
                        }
                        c1835z2.m4187b(c1835z3);
                        C1835z c1835z4 = c1835z3.f7762g;
                        AbstractC2326h.m5096b(c1835z4);
                        c1835z4.m4186a();
                        c1835z2 = c1835z3;
                    }
                }
                this.f7715e = c1835z2;
                this.f7716f = j7;
                AbstractC2326h.m5096b(c1835z2);
                this.f7717g = c1835z2.f7756a;
                int i7 = c1835z2.f7757b + ((int) (j7 - j9));
                this.f7718h = i7;
                int i8 = c1835z2.f7758c;
                this.f7719i = i8;
                return i8 - i7;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j7 + " > size=" + c1820k.f7723d);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f7713c == null) {
            throw new IllegalStateException("not attached to a buffer");
        }
        this.f7713c = null;
        this.f7715e = null;
        this.f7716f = -1L;
        this.f7717g = null;
        this.f7718h = -1;
        this.f7719i = -1;
    }
}

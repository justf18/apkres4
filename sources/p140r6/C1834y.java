package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p048g.AbstractC0836a;
import p147s6.AbstractC1849a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.y */
/* loaded from: classes.dex */
public final class C1834y implements InterfaceC1822m {

    /* renamed from: c */
    public final InterfaceC1811e0 f7753c;

    /* renamed from: d */
    public final C1820k f7754d;

    /* renamed from: e */
    public boolean f7755e;

    public C1834y(InterfaceC1811e0 interfaceC1811e0) {
        AbstractC2326h.m5099e("source", interfaceC1811e0);
        this.f7753c = interfaceC1811e0;
        this.f7754d = new C1820k();
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: B */
    public final int mo4134B(C1831v c1831v) throws EOFException {
        AbstractC2326h.m5099e("options", c1831v);
        if (this.f7755e) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            C1820k c1820k = this.f7754d;
            int iM4206c = AbstractC1849a.m4206c(c1820k, c1831v, true);
            if (iM4206c != -2) {
                if (iM4206c != -1) {
                    c1820k.skip(c1831v.f7742c[iM4206c].mo4120c());
                    return iM4206c;
                }
            } else if (this.f7753c.read(c1820k, 8192L) == -1) {
                break;
            }
        }
        return -1;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: E */
    public final long mo4137E() throws EOFException {
        C1820k c1820k;
        byte bM4161i;
        mo4178z(1L);
        int i7 = 0;
        while (true) {
            int i8 = i7 + 1;
            boolean zMo4163k = mo4163k(i8);
            c1820k = this.f7754d;
            if (!zMo4163k) {
                break;
            }
            bM4161i = c1820k.m4161i(i7);
            if ((bM4161i < 48 || bM4161i > 57) && ((bM4161i < 97 || bM4161i > 102) && (bM4161i < 65 || bM4161i > 70))) {
                break;
            }
            i7 = i8;
        }
        if (i7 == 0) {
            AbstractC0836a.m2496j(16);
            AbstractC0836a.m2496j(16);
            String string = Integer.toString(bM4161i, 16);
            AbstractC2326h.m5098d("toString(this, checkRadix(radix))", string);
            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(string));
        }
        return c1820k.mo4137E();
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: F */
    public final String mo4138F(Charset charset) {
        AbstractC2326h.m5099e("charset", charset);
        InterfaceC1811e0 interfaceC1811e0 = this.f7753c;
        C1820k c1820k = this.f7754d;
        c1820k.mo4171s(interfaceC1811e0);
        return c1820k.mo4138F(charset);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: G */
    public final InputStream mo4139G() {
        return new C1819j(this, 1);
    }

    @Override // p140r6.InterfaceC1822m, p140r6.InterfaceC1821l
    /* renamed from: a */
    public final C1820k mo4153a() {
        return this.f7754d;
    }

    /* renamed from: b */
    public final long m4184b(byte b6, long j7, long j8) {
        if (this.f7755e) {
            throw new IllegalStateException("closed");
        }
        if (0 > j8) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("fromIndex=0 toIndex=", j8).toString());
        }
        long jMax = 0;
        while (jMax < j8) {
            C1820k c1820k = this.f7754d;
            byte b7 = b6;
            long j9 = j8;
            long jM4164l = c1820k.m4164l(b7, jMax, j9);
            if (jM4164l != -1) {
                return jM4164l;
            }
            long j10 = c1820k.f7723d;
            if (j10 >= j9 || this.f7753c.read(c1820k, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, j10);
            b6 = b7;
            j8 = j9;
        }
        return -1L;
    }

    /* renamed from: c */
    public final int m4185c() throws EOFException {
        mo4178z(4L);
        int i7 = this.f7754d.readInt();
        return ((i7 & 255) << 24) | (((-16777216) & i7) >>> 24) | ((16711680 & i7) >>> 8) | ((65280 & i7) << 8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() throws IOException {
        if (this.f7755e) {
            return;
        }
        this.f7755e = true;
        this.f7753c.close();
        this.f7754d.m4154b();
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: g */
    public final C1823n mo4159g() {
        InterfaceC1811e0 interfaceC1811e0 = this.f7753c;
        C1820k c1820k = this.f7754d;
        c1820k.mo4171s(interfaceC1811e0);
        return c1820k.mo4160h(c1820k.f7723d);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: h */
    public final C1823n mo4160h(long j7) throws EOFException {
        mo4178z(j7);
        return this.f7754d.mo4160h(j7);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f7755e;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: k */
    public final boolean mo4163k(long j7) {
        C1820k c1820k;
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
        }
        if (this.f7755e) {
            throw new IllegalStateException("closed");
        }
        do {
            c1820k = this.f7754d;
            if (c1820k.f7723d >= j7) {
                return true;
            }
        } while (this.f7753c.read(c1820k, 8192L) != -1);
        return false;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: n */
    public final String mo4166n() {
        return mo4174v(Long.MAX_VALUE);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: o */
    public final byte[] mo4167o() {
        InterfaceC1811e0 interfaceC1811e0 = this.f7753c;
        C1820k c1820k = this.f7754d;
        c1820k.mo4171s(interfaceC1811e0);
        return c1820k.m4169q(c1820k.f7723d);
    }

    @Override // p140r6.InterfaceC1822m
    public final C1834y peek() {
        return AbstractC1804b.m4111c(new C1832w(this));
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: r */
    public final boolean mo4170r() {
        if (this.f7755e) {
            throw new IllegalStateException("closed");
        }
        C1820k c1820k = this.f7754d;
        return c1820k.mo4170r() && this.f7753c.read(c1820k, 8192L) == -1;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC2326h.m5099e("sink", byteBuffer);
        C1820k c1820k = this.f7754d;
        if (c1820k.f7723d == 0 && this.f7753c.read(c1820k, 8192L) == -1) {
            return -1;
        }
        return c1820k.read(byteBuffer);
    }

    @Override // p140r6.InterfaceC1822m
    public final byte readByte() throws EOFException {
        mo4178z(1L);
        return this.f7754d.readByte();
    }

    @Override // p140r6.InterfaceC1822m
    public final void readFully(byte[] bArr) throws EOFException {
        C1820k c1820k = this.f7754d;
        AbstractC2326h.m5099e("sink", bArr);
        try {
            mo4178z(bArr.length);
            c1820k.readFully(bArr);
        } catch (EOFException e7) {
            int i7 = 0;
            while (true) {
                long j7 = c1820k.f7723d;
                if (j7 <= 0) {
                    throw e7;
                }
                int i8 = c1820k.read(bArr, i7, (int) j7);
                if (i8 == -1) {
                    throw new AssertionError();
                }
                i7 += i8;
            }
        }
    }

    @Override // p140r6.InterfaceC1822m
    public final int readInt() throws EOFException {
        mo4178z(4L);
        return this.f7754d.readInt();
    }

    @Override // p140r6.InterfaceC1822m
    public final long readLong() throws EOFException {
        mo4178z(8L);
        return this.f7754d.readLong();
    }

    @Override // p140r6.InterfaceC1822m
    public final short readShort() throws EOFException {
        mo4178z(2L);
        return this.f7754d.readShort();
    }

    @Override // p140r6.InterfaceC1822m
    public final void skip(long j7) throws EOFException {
        if (this.f7755e) {
            throw new IllegalStateException("closed");
        }
        while (j7 > 0) {
            C1820k c1820k = this.f7754d;
            if (c1820k.f7723d == 0 && this.f7753c.read(c1820k, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j7, c1820k.f7723d);
            c1820k.skip(jMin);
            j7 -= jMin;
        }
    }

    @Override // p140r6.InterfaceC1811e0
    public final C1817h0 timeout() {
        return this.f7753c.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f7753c + ')';
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: u */
    public final long mo4173u() throws EOFException {
        C1820k c1820k;
        byte bM4161i;
        mo4178z(1L);
        long j7 = 0;
        while (true) {
            long j8 = j7 + 1;
            boolean zMo4163k = mo4163k(j8);
            c1820k = this.f7754d;
            if (!zMo4163k) {
                break;
            }
            bM4161i = c1820k.m4161i(j7);
            if ((bM4161i < 48 || bM4161i > 57) && !(j7 == 0 && bM4161i == 45)) {
                break;
            }
            j7 = j8;
        }
        if (j7 == 0) {
            AbstractC0836a.m2496j(16);
            AbstractC0836a.m2496j(16);
            String string = Integer.toString(bM4161i, 16);
            AbstractC2326h.m5098d("toString(this, checkRadix(radix))", string);
            throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(string));
        }
        return c1820k.mo4173u();
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: v */
    public final String mo4174v(long j7) throws EOFException {
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("limit < 0: ", j7).toString());
        }
        long j8 = j7 == Long.MAX_VALUE ? Long.MAX_VALUE : j7 + 1;
        long jM4184b = m4184b((byte) 10, 0L, j8);
        C1820k c1820k = this.f7754d;
        if (jM4184b != -1) {
            return AbstractC1849a.m4205b(c1820k, jM4184b);
        }
        if (j8 < Long.MAX_VALUE && mo4163k(j8) && c1820k.m4161i(j8 - 1) == 13 && mo4163k(j8 + 1) && c1820k.m4161i(j8) == 10) {
            return AbstractC1849a.m4205b(c1820k, j8);
        }
        C1820k c1820k2 = new C1820k();
        c1820k.m4157e(0L, c1820k2, Math.min(32, c1820k.f7723d));
        throw new EOFException("\\n not found: limit=" + Math.min(c1820k.f7723d, j7) + " content=" + c1820k2.mo4160h(c1820k2.f7723d).mo4121d() + (char) 8230);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: w */
    public final void mo4175w(C1820k c1820k, long j7) throws EOFException {
        C1820k c1820k2 = this.f7754d;
        AbstractC2326h.m5099e("sink", c1820k);
        try {
            mo4178z(j7);
            c1820k2.mo4175w(c1820k, j7);
        } catch (EOFException e7) {
            c1820k.mo4171s(c1820k2);
            throw e7;
        }
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: x */
    public final boolean mo4176x(long j7, C1823n c1823n) {
        AbstractC2326h.m5099e("bytes", c1823n);
        int iMo4120c = c1823n.mo4120c();
        if (this.f7755e) {
            throw new IllegalStateException("closed");
        }
        if (iMo4120c >= 0 && c1823n.mo4120c() >= iMo4120c) {
            for (int i7 = 0; i7 < iMo4120c; i7++) {
                long j8 = i7;
                if (mo4163k(1 + j8) && this.f7754d.m4161i(j8) == c1823n.mo4123f(i7)) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: z */
    public final void mo4178z(long j7) throws EOFException {
        if (!mo4163k(j7)) {
            throw new EOFException();
        }
    }

    @Override // p140r6.InterfaceC1811e0
    public final long read(C1820k c1820k, long j7) {
        AbstractC2326h.m5099e("sink", c1820k);
        if (j7 >= 0) {
            if (!this.f7755e) {
                C1820k c1820k2 = this.f7754d;
                if (c1820k2.f7723d == 0 && this.f7753c.read(c1820k2, 8192L) == -1) {
                    return -1L;
                }
                return c1820k2.read(c1820k, Math.min(j7, c1820k2.f7723d));
            }
            throw new IllegalStateException("closed");
        }
        throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
    }
}

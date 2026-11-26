package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.s */
/* loaded from: classes.dex */
public final class C1828s implements InterfaceC1811e0 {

    /* renamed from: c */
    public byte f7732c;

    /* renamed from: d */
    public final C1834y f7733d;

    /* renamed from: e */
    public final Inflater f7734e;

    /* renamed from: f */
    public final C1829t f7735f;

    /* renamed from: g */
    public final CRC32 f7736g;

    public C1828s(InterfaceC1811e0 interfaceC1811e0) {
        AbstractC2326h.m5099e("source", interfaceC1811e0);
        C1834y c1834y = new C1834y(interfaceC1811e0);
        this.f7733d = c1834y;
        Inflater inflater = new Inflater(true);
        this.f7734e = inflater;
        this.f7735f = new C1829t(c1834y, inflater);
        this.f7736g = new CRC32();
    }

    /* renamed from: b */
    public static void m4181b(int i7, int i8, String str) throws IOException {
        if (i8 != i7) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i8), Integer.valueOf(i7)}, 3)));
        }
    }

    /* renamed from: c */
    public final void m4182c(long j7, C1820k c1820k, long j8) {
        C1835z c1835z = c1820k.f7722c;
        AbstractC2326h.m5096b(c1835z);
        while (true) {
            int i7 = c1835z.f7758c;
            int i8 = c1835z.f7757b;
            if (j7 < i7 - i8) {
                break;
            }
            j7 -= i7 - i8;
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
        }
        while (j8 > 0) {
            int iMin = (int) Math.min(c1835z.f7758c - r5, j8);
            this.f7736g.update(c1835z.f7756a, (int) (c1835z.f7757b + j7), iMin);
            j8 -= iMin;
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
            j7 = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f7735f.close();
    }

    @Override // p140r6.InterfaceC1811e0
    public final long read(C1820k c1820k, long j7) throws DataFormatException, IOException {
        long j8;
        C1828s c1828s = this;
        AbstractC2326h.m5099e("sink", c1820k);
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
        }
        if (j7 == 0) {
            return 0L;
        }
        byte b6 = c1828s.f7732c;
        CRC32 crc32 = c1828s.f7736g;
        C1834y c1834y = c1828s.f7733d;
        if (b6 == 0) {
            c1834y.mo4178z(10L);
            C1820k c1820k2 = c1834y.f7754d;
            byte bM4161i = c1820k2.m4161i(3L);
            boolean z6 = ((bM4161i >> 1) & 1) == 1;
            if (z6) {
                c1828s.m4182c(0L, c1820k2, 10L);
            }
            m4181b(8075, c1834y.readShort(), "ID1ID2");
            c1834y.skip(8L);
            if (((bM4161i >> 2) & 1) == 1) {
                c1834y.mo4178z(2L);
                if (z6) {
                    m4182c(0L, c1820k2, 2L);
                }
                short s4 = c1820k2.readShort();
                long j9 = ((short) (((s4 & 255) << 8) | ((s4 & 65280) >>> 8))) & 65535;
                c1834y.mo4178z(j9);
                if (z6) {
                    m4182c(0L, c1820k2, j9);
                }
                c1834y.skip(j9);
            }
            if (((bM4161i >> 3) & 1) == 1) {
                long jM4184b = c1834y.m4184b((byte) 0, 0L, Long.MAX_VALUE);
                if (jM4184b == -1) {
                    throw new EOFException();
                }
                if (z6) {
                    j8 = 2;
                    m4182c(0L, c1820k2, jM4184b + 1);
                } else {
                    j8 = 2;
                }
                c1834y.skip(jM4184b + 1);
            } else {
                j8 = 2;
            }
            if (((bM4161i >> 4) & 1) == 1) {
                long j10 = j8;
                long jM4184b2 = c1834y.m4184b((byte) 0, 0L, Long.MAX_VALUE);
                if (jM4184b2 == -1) {
                    throw new EOFException();
                }
                j8 = j10;
                if (z6) {
                    c1828s = this;
                    c1828s.m4182c(0L, c1820k2, jM4184b2 + 1);
                } else {
                    c1828s = this;
                }
                c1834y.skip(jM4184b2 + 1);
            } else {
                c1828s = this;
            }
            if (z6) {
                c1834y.mo4178z(j8);
                short s7 = c1820k2.readShort();
                m4181b((short) (((s7 & 255) << 8) | ((s7 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                crc32.reset();
            }
            c1828s.f7732c = (byte) 1;
        }
        if (c1828s.f7732c == 1) {
            long j11 = c1820k.f7723d;
            long j12 = c1828s.f7735f.read(c1820k, j7);
            if (j12 != -1) {
                c1828s.m4182c(j11, c1820k, j12);
                return j12;
            }
            c1828s.f7732c = (byte) 2;
        }
        if (c1828s.f7732c == 2) {
            m4181b(c1834y.m4185c(), (int) crc32.getValue(), "CRC");
            m4181b(c1834y.m4185c(), (int) c1828s.f7734e.getBytesWritten(), "ISIZE");
            c1828s.f7732c = (byte) 3;
            if (!c1834y.mo4170r()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // p140r6.InterfaceC1811e0
    public final C1817h0 timeout() {
        return this.f7733d.f7753c.timeout();
    }
}

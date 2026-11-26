package p140r6;

import java.io.IOException;
import java.io.InputStream;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.j */
/* loaded from: classes.dex */
public final class C1819j extends InputStream {

    /* renamed from: c */
    public final /* synthetic */ int f7720c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC1822m f7721d;

    public /* synthetic */ C1819j(InterfaceC1822m interfaceC1822m, int i7) {
        this.f7720c = i7;
        this.f7721d = interfaceC1822m;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long jMin;
        switch (this.f7720c) {
            case 0:
                jMin = Math.min(((C1820k) this.f7721d).f7723d, Integer.MAX_VALUE);
                break;
            default:
                C1834y c1834y = (C1834y) this.f7721d;
                if (!c1834y.f7755e) {
                    jMin = Math.min(c1834y.f7754d.f7723d, Integer.MAX_VALUE);
                    break;
                } else {
                    throw new IOException("closed");
                }
        }
        return (int) jMin;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f7720c) {
            case 0:
                break;
            default:
                ((C1834y) this.f7721d).close();
                break;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        switch (this.f7720c) {
            case 0:
                C1820k c1820k = (C1820k) this.f7721d;
                if (c1820k.f7723d > 0) {
                    return c1820k.readByte() & 255;
                }
                return -1;
            default:
                C1834y c1834y = (C1834y) this.f7721d;
                C1820k c1820k2 = c1834y.f7754d;
                if (c1834y.f7755e) {
                    throw new IOException("closed");
                }
                if (c1820k2.f7723d == 0 && c1834y.f7753c.read(c1820k2, 8192L) == -1) {
                    return -1;
                }
                return c1820k2.readByte() & 255;
        }
    }

    public final String toString() {
        switch (this.f7720c) {
            case 0:
                return ((C1820k) this.f7721d) + ".inputStream()";
            default:
                return ((C1834y) this.f7721d) + ".inputStream()";
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i7, int i8) throws IOException {
        switch (this.f7720c) {
            case 0:
                AbstractC2326h.m5099e("sink", bArr);
                return ((C1820k) this.f7721d).read(bArr, i7, i8);
            default:
                AbstractC2326h.m5099e("data", bArr);
                C1834y c1834y = (C1834y) this.f7721d;
                C1820k c1820k = c1834y.f7754d;
                if (!c1834y.f7755e) {
                    AbstractC1804b.m4113e(bArr.length, i7, i8);
                    if (c1820k.f7723d == 0 && c1834y.f7753c.read(c1820k, 8192L) == -1) {
                        return -1;
                    }
                    return c1820k.read(bArr, i7, i8);
                }
                throw new IOException("closed");
        }
    }

    /* renamed from: b */
    private final void m4132b() {
    }
}

package p140r6;

import java.io.IOException;
import java.io.OutputStream;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.e */
/* loaded from: classes.dex */
public final class C1810e implements InterfaceC1807c0 {

    /* renamed from: c */
    public final /* synthetic */ int f7707c;

    /* renamed from: d */
    public final Object f7708d;

    /* renamed from: e */
    public final Object f7709e;

    public /* synthetic */ C1810e(int i7, Object obj, Object obj2) {
        this.f7707c = i7;
        this.f7708d = obj;
        this.f7709e = obj2;
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f7707c) {
            case 0:
                C1814g c1814g = (C1814g) this.f7708d;
                InterfaceC1807c0 interfaceC1807c0 = (InterfaceC1807c0) this.f7709e;
                c1814g.enter();
                try {
                    interfaceC1807c0.close();
                    if (c1814g.exit()) {
                        throw c1814g.access$newTimeoutException(null);
                    }
                    return;
                } catch (IOException e7) {
                    if (!c1814g.exit()) {
                        throw e7;
                    }
                    throw c1814g.access$newTimeoutException(e7);
                } finally {
                    c1814g.exit();
                }
            default:
                ((OutputStream) this.f7708d).close();
                return;
        }
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Flushable
    public final void flush() throws IOException {
        switch (this.f7707c) {
            case 0:
                C1814g c1814g = (C1814g) this.f7708d;
                InterfaceC1807c0 interfaceC1807c0 = (InterfaceC1807c0) this.f7709e;
                c1814g.enter();
                try {
                    interfaceC1807c0.flush();
                    if (c1814g.exit()) {
                        throw c1814g.access$newTimeoutException(null);
                    }
                    return;
                } catch (IOException e7) {
                    if (!c1814g.exit()) {
                        throw e7;
                    }
                    throw c1814g.access$newTimeoutException(e7);
                } finally {
                    c1814g.exit();
                }
            default:
                ((OutputStream) this.f7708d).flush();
                return;
        }
    }

    @Override // p140r6.InterfaceC1807c0
    public final C1817h0 timeout() {
        switch (this.f7707c) {
            case 0:
                return (C1814g) this.f7708d;
            default:
                return (C1817h0) this.f7709e;
        }
    }

    public final String toString() {
        switch (this.f7707c) {
            case 0:
                return "AsyncTimeout.sink(" + ((InterfaceC1807c0) this.f7709e) + ')';
            default:
                return "sink(" + ((OutputStream) this.f7708d) + ')';
        }
    }

    @Override // p140r6.InterfaceC1807c0
    public final void write(C1820k c1820k, long j7) throws IOException {
        switch (this.f7707c) {
            case 0:
                AbstractC2326h.m5099e("source", c1820k);
                AbstractC1804b.m4113e(c1820k.f7723d, 0L, j7);
                long j8 = j7;
                while (true) {
                    long j9 = 0;
                    if (j8 <= 0) {
                        return;
                    }
                    C1835z c1835z = c1820k.f7722c;
                    AbstractC2326h.m5096b(c1835z);
                    while (true) {
                        if (j9 < 65536) {
                            j9 += c1835z.f7758c - c1835z.f7757b;
                            if (j9 >= j8) {
                                j9 = j8;
                            } else {
                                c1835z = c1835z.f7761f;
                                AbstractC2326h.m5096b(c1835z);
                            }
                        }
                    }
                    C1814g c1814g = (C1814g) this.f7708d;
                    InterfaceC1807c0 interfaceC1807c0 = (InterfaceC1807c0) this.f7709e;
                    c1814g.enter();
                    try {
                        try {
                            interfaceC1807c0.write(c1820k, j9);
                            if (c1814g.exit()) {
                                throw c1814g.access$newTimeoutException(null);
                            }
                            j8 -= j9;
                        } catch (IOException e7) {
                            if (!c1814g.exit()) {
                                throw e7;
                            }
                            throw c1814g.access$newTimeoutException(e7);
                        }
                    } catch (Throwable th) {
                        c1814g.exit();
                        throw th;
                    }
                }
            default:
                AbstractC2326h.m5099e("source", c1820k);
                AbstractC1804b.m4113e(c1820k.f7723d, 0L, j7);
                while (j7 > 0) {
                    ((C1817h0) this.f7709e).throwIfReached();
                    C1835z c1835z2 = c1820k.f7722c;
                    AbstractC2326h.m5096b(c1835z2);
                    int iMin = (int) Math.min(j7, c1835z2.f7758c - c1835z2.f7757b);
                    ((OutputStream) this.f7708d).write(c1835z2.f7756a, c1835z2.f7757b, iMin);
                    int i7 = c1835z2.f7757b + iMin;
                    c1835z2.f7757b = i7;
                    long j10 = iMin;
                    j7 -= j10;
                    c1820k.f7723d -= j10;
                    if (i7 == c1835z2.f7758c) {
                        c1820k.f7722c = c1835z2.m4186a();
                        AbstractC1803a0.m4107a(c1835z2);
                    }
                }
                return;
        }
    }
}

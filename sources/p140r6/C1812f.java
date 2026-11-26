package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.IOException;
import java.io.InputStream;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.f */
/* loaded from: classes.dex */
public final class C1812f implements InterfaceC1811e0 {

    /* renamed from: c */
    public final /* synthetic */ int f7710c = 1;

    /* renamed from: d */
    public final Object f7711d;

    /* renamed from: e */
    public final Object f7712e;

    public C1812f(InputStream inputStream, C1817h0 c1817h0) {
        AbstractC2326h.m5099e("timeout", c1817h0);
        this.f7711d = inputStream;
        this.f7712e = c1817h0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f7710c) {
            case 0:
                C1814g c1814g = (C1814g) this.f7711d;
                InterfaceC1811e0 interfaceC1811e0 = (InterfaceC1811e0) this.f7712e;
                c1814g.enter();
                try {
                    interfaceC1811e0.close();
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
                ((InputStream) this.f7711d).close();
                return;
        }
    }

    @Override // p140r6.InterfaceC1811e0
    public final long read(C1820k c1820k, long j7) throws IOException {
        switch (this.f7710c) {
            case 0:
                AbstractC2326h.m5099e("sink", c1820k);
                C1814g c1814g = (C1814g) this.f7711d;
                InterfaceC1811e0 interfaceC1811e0 = (InterfaceC1811e0) this.f7712e;
                c1814g.enter();
                try {
                    long j8 = interfaceC1811e0.read(c1820k, j7);
                    if (c1814g.exit()) {
                        throw c1814g.access$newTimeoutException(null);
                    }
                    return j8;
                } catch (IOException e7) {
                    if (c1814g.exit()) {
                        throw c1814g.access$newTimeoutException(e7);
                    }
                    throw e7;
                } finally {
                    c1814g.exit();
                }
            default:
                AbstractC2326h.m5099e("sink", c1820k);
                if (j7 == 0) {
                    return 0L;
                }
                if (j7 < 0) {
                    throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
                }
                try {
                    ((C1817h0) this.f7712e).throwIfReached();
                    C1835z c1835zM4141I = c1820k.m4141I(1);
                    int i7 = ((InputStream) this.f7711d).read(c1835zM4141I.f7756a, c1835zM4141I.f7758c, (int) Math.min(j7, 8192 - c1835zM4141I.f7758c));
                    if (i7 == -1) {
                        if (c1835zM4141I.f7757b == c1835zM4141I.f7758c) {
                            c1820k.f7722c = c1835zM4141I.m4186a();
                            AbstractC1803a0.m4107a(c1835zM4141I);
                        }
                        return -1L;
                    }
                    c1835zM4141I.f7758c += i7;
                    long j9 = i7;
                    c1820k.f7723d += j9;
                    return j9;
                } catch (AssertionError e8) {
                    if (AbstractC1804b.m4114f(e8)) {
                        throw new IOException(e8);
                    }
                    throw e8;
                }
        }
    }

    @Override // p140r6.InterfaceC1811e0
    public final C1817h0 timeout() {
        switch (this.f7710c) {
            case 0:
                return (C1814g) this.f7711d;
            default:
                return (C1817h0) this.f7712e;
        }
    }

    public final String toString() {
        switch (this.f7710c) {
            case 0:
                return "AsyncTimeout.source(" + ((InterfaceC1811e0) this.f7712e) + ')';
            default:
                return "source(" + ((InputStream) this.f7711d) + ')';
        }
    }

    public C1812f(C1814g c1814g, InterfaceC1811e0 interfaceC1811e0) {
        this.f7711d = c1814g;
        this.f7712e = interfaceC1811e0;
    }
}

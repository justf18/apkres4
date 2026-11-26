package p140r6;

import java.io.IOException;
import java.util.zip.Deflater;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.o */
/* loaded from: classes.dex */
public final class C1824o implements InterfaceC1807c0 {

    /* renamed from: c */
    public final C1833x f7728c;

    /* renamed from: d */
    public final Deflater f7729d;

    /* renamed from: e */
    public boolean f7730e;

    public C1824o(C1820k c1820k, Deflater deflater) {
        this.f7728c = AbstractC1804b.m4110b(c1820k);
        this.f7729d = deflater;
    }

    /* renamed from: b */
    public final void m4180b(boolean z6) throws IOException {
        C1835z c1835zM4141I;
        int iDeflate;
        C1833x c1833x = this.f7728c;
        C1820k c1820k = c1833x.f7751d;
        while (true) {
            c1835zM4141I = c1820k.m4141I(1);
            byte[] bArr = c1835zM4141I.f7756a;
            Deflater deflater = this.f7729d;
            if (z6) {
                try {
                    int i7 = c1835zM4141I.f7758c;
                    iDeflate = deflater.deflate(bArr, i7, 8192 - i7, 2);
                } catch (NullPointerException e7) {
                    throw new IOException("Deflater already closed", e7);
                }
            } else {
                int i8 = c1835zM4141I.f7758c;
                iDeflate = deflater.deflate(bArr, i8, 8192 - i8);
            }
            if (iDeflate > 0) {
                c1835zM4141I.f7758c += iDeflate;
                c1820k.f7723d += iDeflate;
                c1833x.mo4172t();
            } else if (deflater.needsInput()) {
                break;
            }
        }
        if (c1835zM4141I.f7757b == c1835zM4141I.f7758c) {
            c1820k.f7722c = c1835zM4141I.m4186a();
            AbstractC1803a0.m4107a(c1835zM4141I);
        }
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        Deflater deflater = this.f7729d;
        if (this.f7730e) {
            return;
        }
        try {
            deflater.finish();
            m4180b(false);
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            deflater.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f7728c.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f7730e = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Flushable
    public final void flush() throws IOException {
        m4180b(true);
        this.f7728c.flush();
    }

    @Override // p140r6.InterfaceC1807c0
    public final C1817h0 timeout() {
        return this.f7728c.f7750c.timeout();
    }

    public final String toString() {
        return "DeflaterSink(" + this.f7728c + ')';
    }

    @Override // p140r6.InterfaceC1807c0
    public final void write(C1820k c1820k, long j7) throws IOException {
        AbstractC2326h.m5099e("source", c1820k);
        AbstractC1804b.m4113e(c1820k.f7723d, 0L, j7);
        while (j7 > 0) {
            C1835z c1835z = c1820k.f7722c;
            AbstractC2326h.m5096b(c1835z);
            int iMin = (int) Math.min(j7, c1835z.f7758c - c1835z.f7757b);
            this.f7729d.setInput(c1835z.f7756a, c1835z.f7757b, iMin);
            m4180b(false);
            long j8 = iMin;
            c1820k.f7723d -= j8;
            int i7 = c1835z.f7757b + iMin;
            c1835z.f7757b = i7;
            if (i7 == c1835z.f7758c) {
                c1820k.f7722c = c1835z.m4186a();
                AbstractC1803a0.m4107a(c1835z);
            }
            j7 -= j8;
        }
    }
}

package okhttp3.internal.p118ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import p140r6.AbstractC1804b;
import p140r6.C1818i;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.C1824o;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MessageDeflater implements Closeable {
    private final C1820k deflatedBytes;
    private final Deflater deflater;
    private final C1824o deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z6) {
        this.noContextTakeover = z6;
        C1820k c1820k = new C1820k();
        this.deflatedBytes = c1820k;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new C1824o(c1820k, deflater);
    }

    private final boolean endsWith(C1820k c1820k, C1823n c1823n) {
        return c1820k.mo4176x(c1820k.f7723d - c1823n.mo4120c(), c1823n);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.deflaterSink.close();
    }

    public final void deflate(C1820k c1820k) throws IOException {
        AbstractC2326h.m5099e("buffer", c1820k);
        if (this.deflatedBytes.f7723d != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.deflater.reset();
        }
        this.deflaterSink.write(c1820k, c1820k.f7723d);
        this.deflaterSink.flush();
        if (endsWith(this.deflatedBytes, MessageDeflaterKt.EMPTY_DEFLATE_BLOCK)) {
            C1820k c1820k2 = this.deflatedBytes;
            long j7 = c1820k2.f7723d - 4;
            C1818i c1818iM4168p = c1820k2.m4168p(AbstractC1804b.f7703a);
            try {
                c1818iM4168p.m4130b(j7);
                c1818iM4168p.close();
            } finally {
            }
        } else {
            this.deflatedBytes.m4143K(0);
        }
        C1820k c1820k3 = this.deflatedBytes;
        c1820k.write(c1820k3, c1820k3.f7723d);
    }
}

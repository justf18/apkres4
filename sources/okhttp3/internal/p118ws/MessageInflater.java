package okhttp3.internal.p118ws;

import java.io.Closeable;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okhttp3.internal.http2.Settings;
import p140r6.AbstractC1804b;
import p140r6.C1820k;
import p140r6.C1829t;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MessageInflater implements Closeable {
    private final C1820k deflatedBytes;
    private final Inflater inflater;
    private final C1829t inflaterSource;
    private final boolean noContextTakeover;

    public MessageInflater(boolean z6) {
        this.noContextTakeover = z6;
        C1820k c1820k = new C1820k();
        this.deflatedBytes = c1820k;
        Inflater inflater = new Inflater(true);
        this.inflater = inflater;
        this.inflaterSource = new C1829t(AbstractC1804b.m4111c(c1820k), inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.inflaterSource.close();
    }

    public final void inflate(C1820k c1820k) throws DataFormatException, IOException {
        AbstractC2326h.m5099e("buffer", c1820k);
        if (this.deflatedBytes.f7723d != 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.noContextTakeover) {
            this.inflater.reset();
        }
        this.deflatedBytes.mo4171s(c1820k);
        this.deflatedBytes.m4146N(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        long bytesRead = this.inflater.getBytesRead() + this.deflatedBytes.f7723d;
        do {
            this.inflaterSource.m4183b(c1820k, Long.MAX_VALUE);
        } while (this.inflater.getBytesRead() < bytesRead);
    }
}

package okhttp3.internal.http2;

import androidx.activity.AbstractC0068h;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import p140r6.C1820k;
import p140r6.InterfaceC1821l;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Http2Writer implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger = Logger.getLogger(Http2.class.getName());
    private final boolean client;
    private boolean closed;
    private final C1820k hpackBuffer;
    private final Hpack.Writer hpackWriter;
    private int maxFrameSize;
    private final InterfaceC1821l sink;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        private Companion() {
        }
    }

    public Http2Writer(InterfaceC1821l interfaceC1821l, boolean z6) {
        AbstractC2326h.m5099e("sink", interfaceC1821l);
        this.sink = interfaceC1821l;
        this.client = z6;
        C1820k c1820k = new C1820k();
        this.hpackBuffer = c1820k;
        this.maxFrameSize = Http2.INITIAL_MAX_FRAME_SIZE;
        this.hpackWriter = new Hpack.Writer(0, false, c1820k, 3, null);
    }

    private final void writeContinuationFrames(int i7, long j7) {
        while (j7 > 0) {
            long jMin = Math.min(this.maxFrameSize, j7);
            j7 -= jMin;
            frameHeader(i7, (int) jMin, 9, j7 == 0 ? 4 : 0);
            this.sink.write(this.hpackBuffer, jMin);
        }
    }

    public final synchronized void applyAndAckSettings(Settings settings) {
        try {
            AbstractC2326h.m5099e("peerSettings", settings);
            if (this.closed) {
                throw new IOException("closed");
            }
            this.maxFrameSize = settings.getMaxFrameSize(this.maxFrameSize);
            if (settings.getHeaderTableSize() != -1) {
                this.hpackWriter.resizeHeaderTable(settings.getHeaderTableSize());
            }
            frameHeader(0, 0, 4, 1);
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.closed = true;
        this.sink.close();
    }

    public final synchronized void connectionPreface() {
        try {
            if (this.closed) {
                throw new IOException("closed");
            }
            if (this.client) {
                Logger logger2 = logger;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine(Util.format(">> CONNECTION " + Http2.CONNECTION_PREFACE.mo4121d(), new Object[0]));
                }
                this.sink.mo4156d(Http2.CONNECTION_PREFACE);
                this.sink.flush();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void data(boolean z6, int i7, C1820k c1820k, int i8) {
        if (this.closed) {
            throw new IOException("closed");
        }
        dataFrame(i7, z6 ? 1 : 0, c1820k, i8);
    }

    public final void dataFrame(int i7, int i8, C1820k c1820k, int i9) {
        frameHeader(i7, i9, 0, i8);
        if (i9 > 0) {
            InterfaceC1821l interfaceC1821l = this.sink;
            AbstractC2326h.m5096b(c1820k);
            interfaceC1821l.write(c1820k, i9);
        }
    }

    public final synchronized void flush() {
        if (this.closed) {
            throw new IOException("closed");
        }
        this.sink.flush();
    }

    public final void frameHeader(int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            i11 = i7;
            i12 = i8;
            i13 = i9;
            i14 = i10;
            logger2.fine(Http2.INSTANCE.frameLog(false, i11, i12, i13, i14));
        } else {
            i11 = i7;
            i12 = i8;
            i13 = i9;
            i14 = i10;
        }
        if (i12 > this.maxFrameSize) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.maxFrameSize + ": " + i12).toString());
        }
        if ((Integer.MIN_VALUE & i11) != 0) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i11, "reserved bit set: ").toString());
        }
        Util.writeMedium(this.sink, i12);
        this.sink.writeByte(i13 & 255);
        this.sink.writeByte(i14 & 255);
        this.sink.writeInt(Integer.MAX_VALUE & i11);
    }

    public final Hpack.Writer getHpackWriter() {
        return this.hpackWriter;
    }

    public final synchronized void goAway(int i7, ErrorCode errorCode, byte[] bArr) {
        AbstractC2326h.m5099e("errorCode", errorCode);
        AbstractC2326h.m5099e("debugData", bArr);
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        frameHeader(0, bArr.length + 8, 7, 0);
        this.sink.writeInt(i7);
        this.sink.writeInt(errorCode.getHttpCode());
        if (bArr.length != 0) {
            this.sink.write(bArr);
        }
        this.sink.flush();
    }

    public final synchronized void headers(boolean z6, int i7, List<Header> list) {
        AbstractC2326h.m5099e("headerBlock", list);
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(list);
        long j7 = this.hpackBuffer.f7723d;
        long jMin = Math.min(this.maxFrameSize, j7);
        int i8 = j7 == jMin ? 4 : 0;
        if (z6) {
            i8 |= 1;
        }
        frameHeader(i7, (int) jMin, 1, i8);
        this.sink.write(this.hpackBuffer, jMin);
        if (j7 > jMin) {
            writeContinuationFrames(i7, j7 - jMin);
        }
    }

    public final int maxDataLength() {
        return this.maxFrameSize;
    }

    public final synchronized void ping(boolean z6, int i7, int i8) {
        if (this.closed) {
            throw new IOException("closed");
        }
        frameHeader(0, 8, 6, z6 ? 1 : 0);
        this.sink.writeInt(i7);
        this.sink.writeInt(i8);
        this.sink.flush();
    }

    public final synchronized void pushPromise(int i7, int i8, List<Header> list) {
        AbstractC2326h.m5099e("requestHeaders", list);
        if (this.closed) {
            throw new IOException("closed");
        }
        this.hpackWriter.writeHeaders(list);
        long j7 = this.hpackBuffer.f7723d;
        int iMin = (int) Math.min(this.maxFrameSize - 4, j7);
        long j8 = iMin;
        frameHeader(i7, iMin + 4, 5, j7 == j8 ? 4 : 0);
        this.sink.writeInt(i8 & Integer.MAX_VALUE);
        this.sink.write(this.hpackBuffer, j8);
        if (j7 > j8) {
            writeContinuationFrames(i7, j7 - j8);
        }
    }

    public final synchronized void rstStream(int i7, ErrorCode errorCode) {
        AbstractC2326h.m5099e("errorCode", errorCode);
        if (this.closed) {
            throw new IOException("closed");
        }
        if (errorCode.getHttpCode() == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        frameHeader(i7, 4, 3, 0);
        this.sink.writeInt(errorCode.getHttpCode());
        this.sink.flush();
    }

    public final synchronized void settings(Settings settings) {
        try {
            AbstractC2326h.m5099e("settings", settings);
            if (this.closed) {
                throw new IOException("closed");
            }
            int i7 = 0;
            frameHeader(0, settings.size() * 6, 4, 0);
            while (i7 < 10) {
                if (settings.isSet(i7)) {
                    this.sink.writeShort(i7 != 4 ? i7 != 7 ? i7 : 4 : 3);
                    this.sink.writeInt(settings.get(i7));
                }
                i7++;
            }
            this.sink.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void windowUpdate(int i7, long j7) {
        if (this.closed) {
            throw new IOException("closed");
        }
        if (j7 == 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j7).toString());
        }
        frameHeader(i7, 4, 8, 0);
        this.sink.writeInt((int) j7);
        this.sink.flush();
    }
}

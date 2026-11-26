package okhttp3.internal.http2;

import androidx.activity.AbstractC0068h;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Hpack;
import p000a.AbstractC0000a;
import p039e6.C0756b;
import p140r6.C1817h0;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1811e0;
import p140r6.InterfaceC1822m;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class Http2Reader implements Closeable {
    public static final Companion Companion = new Companion(null);
    private static final Logger logger;
    private final boolean client;
    private final ContinuationSource continuation;
    private final Hpack.Reader hpackReader;
    private final InterfaceC1822m source;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class Companion {
        public /* synthetic */ Companion(AbstractC2323e abstractC2323e) {
            this();
        }

        public final Logger getLogger() {
            return Http2Reader.logger;
        }

        public final int lengthWithoutPadding(int i7, int i8, int i9) throws IOException {
            if ((i8 & 8) != 0) {
                i7--;
            }
            if (i9 <= i7) {
                return i7 - i9;
            }
            throw new IOException(AbstractC0068h.m151k("PROTOCOL_ERROR padding ", " > remaining length ", i9, i7));
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public interface Handler {
        void ackSettings();

        void alternateService(int i7, String str, C1823n c1823n, String str2, int i8, long j7);

        void data(boolean z6, int i7, InterfaceC1822m interfaceC1822m, int i8);

        void goAway(int i7, ErrorCode errorCode, C1823n c1823n);

        void headers(boolean z6, int i7, int i8, List<Header> list);

        void ping(boolean z6, int i7, int i8);

        void priority(int i7, int i8, int i9, boolean z6);

        void pushPromise(int i7, int i8, List<Header> list);

        void rstStream(int i7, ErrorCode errorCode);

        void settings(boolean z6, Settings settings);

        void windowUpdate(int i7, long j7);
    }

    static {
        Logger logger2 = Logger.getLogger(Http2.class.getName());
        AbstractC2326h.m5098d("getLogger(Http2::class.java.name)", logger2);
        logger = logger2;
    }

    public Http2Reader(InterfaceC1822m interfaceC1822m, boolean z6) {
        AbstractC2326h.m5099e("source", interfaceC1822m);
        this.source = interfaceC1822m;
        this.client = z6;
        ContinuationSource continuationSource = new ContinuationSource(interfaceC1822m);
        this.continuation = continuationSource;
        this.hpackReader = new Hpack.Reader(continuationSource, 4096, 0, 4, null);
    }

    private final void readData(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i9 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z6 = (i8 & 1) != 0;
        if ((i8 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iAnd = (i8 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.data(z6, i9, this.source, Companion.lengthWithoutPadding(i7, i8, iAnd));
        this.source.skip(iAnd);
    }

    private final void readGoAway(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i7 < 8) {
            throw new IOException(AbstractC0068h.m148h(i7, "TYPE_GOAWAY length < 8: "));
        }
        if (i9 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i10 = this.source.readInt();
        int i11 = this.source.readInt();
        int i12 = i7 - 8;
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i11);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(AbstractC0068h.m148h(i11, "TYPE_GOAWAY unexpected error code: "));
        }
        C1823n c1823nMo4160h = C1823n.f7724f;
        if (i12 > 0) {
            c1823nMo4160h = this.source.mo4160h(i12);
        }
        handler.goAway(i10, errorCodeFromHttp2, c1823nMo4160h);
    }

    private final List<Header> readHeaderBlock(int i7, int i8, int i9, int i10) throws IOException {
        this.continuation.setLeft(i7);
        ContinuationSource continuationSource = this.continuation;
        continuationSource.setLength(continuationSource.getLeft());
        this.continuation.setPadding(i8);
        this.continuation.setFlags(i9);
        this.continuation.setStreamId(i10);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i9 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z6 = (i8 & 1) != 0;
        int iAnd = (i8 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        if ((i8 & 32) != 0) {
            readPriority(handler, i9);
            i7 -= 5;
        }
        handler.headers(z6, i9, -1, readHeaderBlock(Companion.lengthWithoutPadding(i7, i8, iAnd), iAnd, i8, i9));
    }

    private final void readPing(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i7 != 8) {
            throw new IOException(AbstractC0068h.m148h(i7, "TYPE_PING length != 8: "));
        }
        if (i9 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        handler.ping((i8 & 1) != 0, this.source.readInt(), this.source.readInt());
    }

    private final void readPriority(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i7 != 5) {
            throw new IOException(AbstractC2233g0.m4894a("TYPE_PRIORITY length: ", i7, " != 5"));
        }
        if (i9 == 0) {
            throw new IOException("TYPE_PRIORITY streamId == 0");
        }
        readPriority(handler, i9);
    }

    private final void readPushPromise(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i9 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iAnd = (i8 & 8) != 0 ? Util.and(this.source.readByte(), 255) : 0;
        handler.pushPromise(i9, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(i7 - 4, i8, iAnd), iAnd, i8, i9));
    }

    private final void readRstStream(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i7 != 4) {
            throw new IOException(AbstractC2233g0.m4894a("TYPE_RST_STREAM length: ", i7, " != 4"));
        }
        if (i9 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i10 = this.source.readInt();
        ErrorCode errorCodeFromHttp2 = ErrorCode.Companion.fromHttp2(i10);
        if (errorCodeFromHttp2 == null) {
            throw new IOException(AbstractC0068h.m148h(i10, "TYPE_RST_STREAM unexpected error code: "));
        }
        handler.rstStream(i9, errorCodeFromHttp2);
    }

    private final void readSettings(Handler handler, int i7, int i8, int i9) throws IOException {
        int i10;
        if (i9 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i8 & 1) != 0) {
            if (i7 != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            handler.ackSettings();
            return;
        }
        if (i7 % 6 != 0) {
            throw new IOException(AbstractC0068h.m148h(i7, "TYPE_SETTINGS length % 6 != 0: "));
        }
        Settings settings = new Settings();
        C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, i7), 6);
        int i11 = c0756bM37t0.f4817c;
        int i12 = c0756bM37t0.f4818d;
        int i13 = c0756bM37t0.f4819e;
        if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
            while (true) {
                int iAnd = Util.and(this.source.readShort(), Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                i10 = this.source.readInt();
                if (iAnd != 2) {
                    if (iAnd == 3) {
                        iAnd = 4;
                    } else if (iAnd != 4) {
                        if (iAnd == 5 && (i10 < 16384 || i10 > 16777215)) {
                            break;
                        }
                    } else {
                        if (i10 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                        iAnd = 7;
                    }
                } else if (i10 != 0 && i10 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                settings.set(iAnd, i10);
                if (i11 == i12) {
                    break;
                } else {
                    i11 += i13;
                }
            }
            throw new IOException(AbstractC0068h.m148h(i10, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
        }
        handler.settings(false, settings);
    }

    private final void readWindowUpdate(Handler handler, int i7, int i8, int i9) throws IOException {
        if (i7 != 4) {
            throw new IOException(AbstractC0068h.m148h(i7, "TYPE_WINDOW_UPDATE length !=4: "));
        }
        long jAnd = Util.and(this.source.readInt(), 2147483647L);
        if (jAnd == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        handler.windowUpdate(i9, jAnd);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final boolean nextFrame(boolean z6, Handler handler) throws IOException {
        AbstractC2326h.m5099e("handler", handler);
        try {
            this.source.mo4178z(9L);
            int medium = Util.readMedium(this.source);
            if (medium > 16384) {
                throw new IOException(AbstractC0068h.m148h(medium, "FRAME_SIZE_ERROR: "));
            }
            int iAnd = Util.and(this.source.readByte(), 255);
            int iAnd2 = Util.and(this.source.readByte(), 255);
            int i7 = this.source.readInt() & Integer.MAX_VALUE;
            Logger logger2 = logger;
            if (logger2.isLoggable(Level.FINE)) {
                logger2.fine(Http2.INSTANCE.frameLog(true, i7, medium, iAnd, iAnd2));
            }
            if (z6 && iAnd != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + Http2.INSTANCE.formattedType$okhttp(iAnd));
            }
            switch (iAnd) {
                case 0:
                    readData(handler, medium, iAnd2, i7);
                    return true;
                case 1:
                    readHeaders(handler, medium, iAnd2, i7);
                    return true;
                case 2:
                    readPriority(handler, medium, iAnd2, i7);
                    return true;
                case 3:
                    readRstStream(handler, medium, iAnd2, i7);
                    return true;
                case 4:
                    readSettings(handler, medium, iAnd2, i7);
                    return true;
                case 5:
                    readPushPromise(handler, medium, iAnd2, i7);
                    return true;
                case 6:
                    readPing(handler, medium, iAnd2, i7);
                    return true;
                case 7:
                    readGoAway(handler, medium, iAnd2, i7);
                    return true;
                case 8:
                    readWindowUpdate(handler, medium, iAnd2, i7);
                    return true;
                default:
                    this.source.skip(medium);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void readConnectionPreface(Handler handler) throws IOException {
        AbstractC2326h.m5099e("handler", handler);
        if (this.client) {
            if (!nextFrame(true, handler)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        InterfaceC1822m interfaceC1822m = this.source;
        C1823n c1823n = Http2.CONNECTION_PREFACE;
        C1823n c1823nMo4160h = interfaceC1822m.mo4160h(c1823n.mo4120c());
        Logger logger2 = logger;
        if (logger2.isLoggable(Level.FINE)) {
            logger2.fine(Util.format("<< CONNECTION " + c1823nMo4160h.mo4121d(), new Object[0]));
        }
        if (!c1823n.equals(c1823nMo4160h)) {
            throw new IOException("Expected a connection header but was ".concat(c1823nMo4160h.m4179j()));
        }
    }

    private final void readPriority(Handler handler, int i7) {
        int i8 = this.source.readInt();
        handler.priority(i7, i8 & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, (Integer.MIN_VALUE & i8) != 0);
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class ContinuationSource implements InterfaceC1811e0 {
        private int flags;
        private int left;
        private int length;
        private int padding;
        private final InterfaceC1822m source;
        private int streamId;

        public ContinuationSource(InterfaceC1822m interfaceC1822m) {
            AbstractC2326h.m5099e("source", interfaceC1822m);
            this.source = interfaceC1822m;
        }

        private final void readContinuationHeader() throws IOException {
            int i7 = this.streamId;
            int medium = Util.readMedium(this.source);
            this.left = medium;
            this.length = medium;
            int iAnd = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            Companion companion = Http2Reader.Companion;
            if (companion.getLogger().isLoggable(Level.FINE)) {
                companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, iAnd, this.flags));
            }
            int i8 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = i8;
            if (iAnd == 9) {
                if (i8 != i7) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iAnd + " != TYPE_CONTINUATION");
            }
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // p140r6.InterfaceC1811e0
        public long read(C1820k c1820k, long j7) throws IOException {
            AbstractC2326h.m5099e("sink", c1820k);
            while (true) {
                int i7 = this.left;
                if (i7 != 0) {
                    long j8 = this.source.read(c1820k, Math.min(j7, i7));
                    if (j8 == -1) {
                        return -1L;
                    }
                    this.left -= (int) j8;
                    return j8;
                }
                this.source.skip(this.padding);
                this.padding = 0;
                if ((this.flags & 4) != 0) {
                    return -1L;
                }
                readContinuationHeader();
            }
        }

        public final void setFlags(int i7) {
            this.flags = i7;
        }

        public final void setLeft(int i7) {
            this.left = i7;
        }

        public final void setLength(int i7) {
            this.length = i7;
        }

        public final void setPadding(int i7) {
            this.padding = i7;
        }

        public final void setStreamId(int i7) {
            this.streamId = i7;
        }

        @Override // p140r6.InterfaceC1811e0
        public C1817h0 timeout() {
            return this.source.timeout();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }
}

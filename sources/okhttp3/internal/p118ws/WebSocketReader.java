package okhttp3.internal.p118ws;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import java.util.zip.DataFormatException;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Settings;
import p140r6.C1818i;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1822m;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class WebSocketReader implements Closeable {
    private boolean closed;
    private final C1820k controlFrameBuffer;
    private final FrameCallback frameCallback;
    private long frameLength;
    private final boolean isClient;
    private boolean isControlFrame;
    private boolean isFinalFrame;
    private final C1818i maskCursor;
    private final byte[] maskKey;
    private final C1820k messageFrameBuffer;
    private MessageInflater messageInflater;
    private final boolean noContextTakeover;
    private int opcode;
    private final boolean perMessageDeflate;
    private boolean readingCompressedMessage;
    private final InterfaceC1822m source;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public interface FrameCallback {
        void onReadClose(int i7, String str);

        void onReadMessage(String str);

        void onReadMessage(C1823n c1823n);

        void onReadPing(C1823n c1823n);

        void onReadPong(C1823n c1823n);
    }

    public WebSocketReader(boolean z6, InterfaceC1822m interfaceC1822m, FrameCallback frameCallback, boolean z7, boolean z8) {
        AbstractC2326h.m5099e("source", interfaceC1822m);
        AbstractC2326h.m5099e("frameCallback", frameCallback);
        this.isClient = z6;
        this.source = interfaceC1822m;
        this.frameCallback = frameCallback;
        this.perMessageDeflate = z7;
        this.noContextTakeover = z8;
        this.controlFrameBuffer = new C1820k();
        this.messageFrameBuffer = new C1820k();
        this.maskKey = z6 ? null : new byte[4];
        this.maskCursor = z6 ? null : new C1818i();
    }

    private final void readControlFrame() throws ProtocolException, EOFException {
        short s4;
        String strM4136D;
        long j7 = this.frameLength;
        if (j7 > 0) {
            this.source.mo4175w(this.controlFrameBuffer, j7);
            if (!this.isClient) {
                C1820k c1820k = this.controlFrameBuffer;
                C1818i c1818i = this.maskCursor;
                AbstractC2326h.m5096b(c1818i);
                c1820k.m4168p(c1818i);
                this.maskCursor.m4131c(0L);
                WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                C1818i c1818i2 = this.maskCursor;
                byte[] bArr = this.maskKey;
                AbstractC2326h.m5096b(bArr);
                webSocketProtocol.toggleMask(c1818i2, bArr);
                this.maskCursor.close();
            }
        }
        switch (this.opcode) {
            case 8:
                C1820k c1820k2 = this.controlFrameBuffer;
                long j8 = c1820k2.f7723d;
                if (j8 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (j8 != 0) {
                    s4 = c1820k2.readShort();
                    strM4136D = this.controlFrameBuffer.m4136D();
                    String strCloseCodeExceptionMessage = WebSocketProtocol.INSTANCE.closeCodeExceptionMessage(s4);
                    if (strCloseCodeExceptionMessage != null) {
                        throw new ProtocolException(strCloseCodeExceptionMessage);
                    }
                } else {
                    s4 = 1005;
                    strM4136D = HttpUrl.FRAGMENT_ENCODE_SET;
                }
                this.frameCallback.onReadClose(s4, strM4136D);
                this.closed = true;
                return;
            case 9:
                FrameCallback frameCallback = this.frameCallback;
                C1820k c1820k3 = this.controlFrameBuffer;
                frameCallback.onReadPing(c1820k3.mo4160h(c1820k3.f7723d));
                return;
            case 10:
                FrameCallback frameCallback2 = this.frameCallback;
                C1820k c1820k4 = this.controlFrameBuffer;
                frameCallback2.onReadPong(c1820k4.mo4160h(c1820k4.f7723d));
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + Util.toHexString(this.opcode));
        }
    }

    private final void readHeader() throws IOException {
        boolean z6;
        if (this.closed) {
            throw new IOException("closed");
        }
        long jTimeoutNanos = this.source.timeout().timeoutNanos();
        this.source.timeout().clearTimeout();
        try {
            int iAnd = Util.and(this.source.readByte(), 255);
            this.source.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            int i7 = iAnd & 15;
            this.opcode = i7;
            boolean z7 = (iAnd & 128) != 0;
            this.isFinalFrame = z7;
            boolean z8 = (iAnd & 8) != 0;
            this.isControlFrame = z8;
            if (z8 && !z7) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z9 = (iAnd & 64) != 0;
            if (i7 == 1 || i7 == 2) {
                if (!z9) {
                    z6 = false;
                } else {
                    if (!this.perMessageDeflate) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z6 = true;
                }
                this.readingCompressedMessage = z6;
            } else if (z9) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iAnd & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iAnd & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iAnd2 = Util.and(this.source.readByte(), 255);
            boolean z10 = (iAnd2 & 128) != 0;
            if (z10 == this.isClient) {
                throw new ProtocolException(this.isClient ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j7 = iAnd2 & 127;
            this.frameLength = j7;
            if (j7 == 126) {
                this.frameLength = Util.and(this.source.readShort(), Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            } else if (j7 == 127) {
                long j8 = this.source.readLong();
                this.frameLength = j8;
                if (j8 < 0) {
                    throw new ProtocolException("Frame length 0x" + Util.toHexString(this.frameLength) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.isControlFrame && this.frameLength > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z10) {
                InterfaceC1822m interfaceC1822m = this.source;
                byte[] bArr = this.maskKey;
                AbstractC2326h.m5096b(bArr);
                interfaceC1822m.readFully(bArr);
            }
        } catch (Throwable th) {
            this.source.timeout().timeout(jTimeoutNanos, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void readMessage() throws IOException {
        while (!this.closed) {
            long j7 = this.frameLength;
            if (j7 > 0) {
                this.source.mo4175w(this.messageFrameBuffer, j7);
                if (!this.isClient) {
                    C1820k c1820k = this.messageFrameBuffer;
                    C1818i c1818i = this.maskCursor;
                    AbstractC2326h.m5096b(c1818i);
                    c1820k.m4168p(c1818i);
                    this.maskCursor.m4131c(this.messageFrameBuffer.f7723d - this.frameLength);
                    WebSocketProtocol webSocketProtocol = WebSocketProtocol.INSTANCE;
                    C1818i c1818i2 = this.maskCursor;
                    byte[] bArr = this.maskKey;
                    AbstractC2326h.m5096b(bArr);
                    webSocketProtocol.toggleMask(c1818i2, bArr);
                    this.maskCursor.close();
                }
            }
            if (this.isFinalFrame) {
                return;
            }
            readUntilNonControlFrame();
            if (this.opcode != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + Util.toHexString(this.opcode));
            }
        }
        throw new IOException("closed");
    }

    private final void readMessageFrame() throws DataFormatException, IOException {
        int i7 = this.opcode;
        if (i7 != 1 && i7 != 2) {
            throw new ProtocolException("Unknown opcode: " + Util.toHexString(i7));
        }
        readMessage();
        if (this.readingCompressedMessage) {
            MessageInflater messageInflater = this.messageInflater;
            if (messageInflater == null) {
                messageInflater = new MessageInflater(this.noContextTakeover);
                this.messageInflater = messageInflater;
            }
            messageInflater.inflate(this.messageFrameBuffer);
        }
        if (i7 == 1) {
            this.frameCallback.onReadMessage(this.messageFrameBuffer.m4136D());
            return;
        }
        FrameCallback frameCallback = this.frameCallback;
        C1820k c1820k = this.messageFrameBuffer;
        frameCallback.onReadMessage(c1820k.mo4160h(c1820k.f7723d));
    }

    private final void readUntilNonControlFrame() throws IOException {
        while (!this.closed) {
            readHeader();
            if (!this.isControlFrame) {
                return;
            } else {
                readControlFrame();
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        MessageInflater messageInflater = this.messageInflater;
        if (messageInflater != null) {
            messageInflater.close();
        }
    }

    public final InterfaceC1822m getSource() {
        return this.source;
    }

    public final void processNextFrame() {
        readHeader();
        if (this.isControlFrame) {
            readControlFrame();
        } else {
            readMessageFrame();
        }
    }
}

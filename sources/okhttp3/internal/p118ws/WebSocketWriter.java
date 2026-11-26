package okhttp3.internal.p118ws;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Random;
import p140r6.C1818i;
import p140r6.C1820k;
import p140r6.C1823n;
import p140r6.InterfaceC1821l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class WebSocketWriter implements Closeable {
    private final boolean isClient;
    private final C1818i maskCursor;
    private final byte[] maskKey;
    private final C1820k messageBuffer;
    private MessageDeflater messageDeflater;
    private final long minimumDeflateSize;
    private final boolean noContextTakeover;
    private final boolean perMessageDeflate;
    private final Random random;
    private final InterfaceC1821l sink;
    private final C1820k sinkBuffer;
    private boolean writerClosed;

    public WebSocketWriter(boolean z6, InterfaceC1821l interfaceC1821l, Random random, boolean z7, boolean z8, long j7) {
        AbstractC2326h.m5099e("sink", interfaceC1821l);
        AbstractC2326h.m5099e("random", random);
        this.isClient = z6;
        this.sink = interfaceC1821l;
        this.random = random;
        this.perMessageDeflate = z7;
        this.noContextTakeover = z8;
        this.minimumDeflateSize = j7;
        this.messageBuffer = new C1820k();
        this.sinkBuffer = interfaceC1821l.mo4153a();
        this.maskKey = z6 ? new byte[4] : null;
        this.maskCursor = z6 ? new C1818i() : null;
    }

    private final void writeControlFrame(int i7, C1823n c1823n) throws IOException {
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        int iMo4120c = c1823n.mo4120c();
        if (iMo4120c > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.sinkBuffer.m4143K(i7 | 128);
        if (this.isClient) {
            this.sinkBuffer.m4143K(iMo4120c | 128);
            Random random = this.random;
            byte[] bArr = this.maskKey;
            AbstractC2326h.m5096b(bArr);
            random.nextBytes(bArr);
            this.sinkBuffer.m5259write(this.maskKey);
            if (iMo4120c > 0) {
                C1820k c1820k = this.sinkBuffer;
                long j7 = c1820k.f7723d;
                c1820k.m4142J(c1823n);
                C1820k c1820k2 = this.sinkBuffer;
                C1818i c1818i = this.maskCursor;
                AbstractC2326h.m5096b(c1818i);
                c1820k2.m4168p(c1818i);
                this.maskCursor.m4131c(j7);
                WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        } else {
            this.sinkBuffer.m4143K(iMo4120c);
            this.sinkBuffer.m4142J(c1823n);
        }
        this.sink.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        MessageDeflater messageDeflater = this.messageDeflater;
        if (messageDeflater != null) {
            messageDeflater.close();
        }
    }

    public final Random getRandom() {
        return this.random;
    }

    public final InterfaceC1821l getSink() {
        return this.sink;
    }

    public final void writeClose(int i7, C1823n c1823n) throws EOFException {
        C1823n c1823nMo4160h = C1823n.f7724f;
        if (i7 != 0 || c1823n != null) {
            if (i7 != 0) {
                WebSocketProtocol.INSTANCE.validateCloseCode(i7);
            }
            C1820k c1820k = new C1820k();
            c1820k.m4148P(i7);
            if (c1823n != null) {
                c1820k.m4142J(c1823n);
            }
            c1823nMo4160h = c1820k.mo4160h(c1820k.f7723d);
        }
        try {
            writeControlFrame(8, c1823nMo4160h);
        } finally {
            this.writerClosed = true;
        }
    }

    public final void writeMessageFrame(int i7, C1823n c1823n) throws IOException {
        AbstractC2326h.m5099e("data", c1823n);
        if (this.writerClosed) {
            throw new IOException("closed");
        }
        this.messageBuffer.m4142J(c1823n);
        int i8 = i7 | 128;
        if (this.perMessageDeflate && c1823n.mo4120c() >= this.minimumDeflateSize) {
            MessageDeflater messageDeflater = this.messageDeflater;
            if (messageDeflater == null) {
                messageDeflater = new MessageDeflater(this.noContextTakeover);
                this.messageDeflater = messageDeflater;
            }
            messageDeflater.deflate(this.messageBuffer);
            i8 = i7 | 192;
        }
        long j7 = this.messageBuffer.f7723d;
        this.sinkBuffer.m4143K(i8);
        int i9 = this.isClient ? 128 : 0;
        if (j7 <= 125) {
            this.sinkBuffer.m4143K(i9 | ((int) j7));
        } else if (j7 <= WebSocketProtocol.PAYLOAD_SHORT_MAX) {
            this.sinkBuffer.m4143K(i9 | WebSocketProtocol.PAYLOAD_SHORT);
            this.sinkBuffer.m4148P((int) j7);
        } else {
            this.sinkBuffer.m4143K(i9 | 127);
            this.sinkBuffer.m4147O(j7);
        }
        if (this.isClient) {
            Random random = this.random;
            byte[] bArr = this.maskKey;
            AbstractC2326h.m5096b(bArr);
            random.nextBytes(bArr);
            this.sinkBuffer.m5259write(this.maskKey);
            if (j7 > 0) {
                C1820k c1820k = this.messageBuffer;
                C1818i c1818i = this.maskCursor;
                AbstractC2326h.m5096b(c1818i);
                c1820k.m4168p(c1818i);
                this.maskCursor.m4131c(0L);
                WebSocketProtocol.INSTANCE.toggleMask(this.maskCursor, this.maskKey);
                this.maskCursor.close();
            }
        }
        this.sinkBuffer.write(this.messageBuffer, j7);
        this.sink.mo4162j();
    }

    public final void writePing(C1823n c1823n) throws IOException {
        AbstractC2326h.m5099e("payload", c1823n);
        writeControlFrame(9, c1823n);
    }

    public final void writePong(C1823n c1823n) throws IOException {
        AbstractC2326h.m5099e("payload", c1823n);
        writeControlFrame(10, c1823n);
    }
}

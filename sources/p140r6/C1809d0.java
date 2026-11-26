package p140r6;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.d0 */
/* loaded from: classes.dex */
public final class C1809d0 extends C1814g {

    /* renamed from: a */
    public final Socket f7706a;

    public C1809d0(Socket socket) {
        AbstractC2326h.m5099e("socket", socket);
        this.f7706a = socket;
    }

    @Override // p140r6.C1814g
    public final IOException newTimeoutException(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // p140r6.C1814g
    public final void timedOut() throws IOException {
        Socket socket = this.f7706a;
        try {
            socket.close();
        } catch (AssertionError e7) {
            if (!AbstractC1804b.m4114f(e7)) {
                throw e7;
            }
            AbstractC1830u.f7741a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e7);
        } catch (Exception e8) {
            AbstractC1830u.f7741a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e8);
        }
    }
}

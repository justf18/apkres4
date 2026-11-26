package okhttp3.internal.cache;

import java.io.EOFException;
import java.io.IOException;
import p140r6.AbstractC1825p;
import p140r6.C1820k;
import p140r6.InterfaceC1807c0;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class FaultHidingSink extends AbstractC1825p {
    private boolean hasErrors;
    private final InterfaceC2210c onException;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaultHidingSink(InterfaceC1807c0 interfaceC1807c0, InterfaceC2210c interfaceC2210c) {
        super(interfaceC1807c0);
        AbstractC2326h.m5099e("delegate", interfaceC1807c0);
        AbstractC2326h.m5099e("onException", interfaceC2210c);
        this.onException = interfaceC2210c;
    }

    @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.close();
        } catch (IOException e7) {
            this.hasErrors = true;
            this.onException.invoke(e7);
        }
    }

    @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0, java.io.Flushable
    public void flush() {
        if (this.hasErrors) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e7) {
            this.hasErrors = true;
            this.onException.invoke(e7);
        }
    }

    public final InterfaceC2210c getOnException() {
        return this.onException;
    }

    @Override // p140r6.AbstractC1825p, p140r6.InterfaceC1807c0
    public void write(C1820k c1820k, long j7) throws EOFException {
        AbstractC2326h.m5099e("source", c1820k);
        if (this.hasErrors) {
            c1820k.skip(j7);
            return;
        }
        try {
            super.write(c1820k, j7);
        } catch (IOException e7) {
            this.hasErrors = true;
            this.onException.invoke(e7);
        }
    }
}

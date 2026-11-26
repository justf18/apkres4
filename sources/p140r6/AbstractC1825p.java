package p140r6;

import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.p */
/* loaded from: classes.dex */
public abstract class AbstractC1825p implements InterfaceC1807c0 {
    private final InterfaceC1807c0 delegate;

    public AbstractC1825p(InterfaceC1807c0 interfaceC1807c0) {
        AbstractC2326h.m5099e("delegate", interfaceC1807c0);
        this.delegate = interfaceC1807c0;
    }

    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC1807c0 m5261deprecated_delegate() {
        return this.delegate;
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final InterfaceC1807c0 delegate() {
        return this.delegate;
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // p140r6.InterfaceC1807c0
    public C1817h0 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // p140r6.InterfaceC1807c0
    public void write(C1820k c1820k, long j7) {
        AbstractC2326h.m5099e("source", c1820k);
        this.delegate.write(c1820k, j7);
    }
}

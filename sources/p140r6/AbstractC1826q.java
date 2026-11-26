package p140r6;

import java.io.IOException;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.q */
/* loaded from: classes.dex */
public abstract class AbstractC1826q implements InterfaceC1811e0 {
    private final InterfaceC1811e0 delegate;

    public AbstractC1826q(InterfaceC1811e0 interfaceC1811e0) {
        AbstractC2326h.m5099e("delegate", interfaceC1811e0);
        this.delegate = interfaceC1811e0;
    }

    /* renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC1811e0 m5262deprecated_delegate() {
        return this.delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.delegate.close();
    }

    public final InterfaceC1811e0 delegate() {
        return this.delegate;
    }

    @Override // p140r6.InterfaceC1811e0
    public long read(C1820k c1820k, long j7) {
        AbstractC2326h.m5099e("sink", c1820k);
        return this.delegate.read(c1820k, j7);
    }

    @Override // p140r6.InterfaceC1811e0
    public C1817h0 timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}

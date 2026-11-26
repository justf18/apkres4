package p140r6;

import java.io.EOFException;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.h */
/* loaded from: classes.dex */
public final class C1816h implements InterfaceC1807c0 {
    @Override // p140r6.InterfaceC1807c0
    public final C1817h0 timeout() {
        return C1817h0.NONE;
    }

    @Override // p140r6.InterfaceC1807c0
    public final void write(C1820k c1820k, long j7) throws EOFException {
        AbstractC2326h.m5099e("source", c1820k);
        c1820k.skip(j7);
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Flushable
    public final void flush() {
    }
}

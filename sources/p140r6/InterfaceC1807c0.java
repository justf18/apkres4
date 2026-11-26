package p140r6;

import java.io.Closeable;
import java.io.Flushable;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.c0 */
/* loaded from: classes.dex */
public interface InterfaceC1807c0 extends Closeable, Flushable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    C1817h0 timeout();

    void write(C1820k c1820k, long j7);
}

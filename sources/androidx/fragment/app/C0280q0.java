package androidx.fragment.app;

import java.io.Writer;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.q0 */
/* loaded from: classes.dex */
public final class C0280q0 extends Writer {

    /* renamed from: c */
    public final StringBuilder f1688c = new StringBuilder(128);

    /* renamed from: b */
    public final void m1005b() {
        StringBuilder sb = this.f1688c;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m1005b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m1005b();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i7, int i8) {
        for (int i9 = 0; i9 < i8; i9++) {
            char c7 = cArr[i7 + i9];
            if (c7 == '\n') {
                m1005b();
            } else {
                this.f1688c.append(c7);
            }
        }
    }
}

package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.t */
/* loaded from: classes.dex */
public final class C1829t implements InterfaceC1811e0 {

    /* renamed from: c */
    public final C1834y f7737c;

    /* renamed from: d */
    public final Inflater f7738d;

    /* renamed from: e */
    public int f7739e;

    /* renamed from: f */
    public boolean f7740f;

    public C1829t(C1834y c1834y, Inflater inflater) {
        this.f7737c = c1834y;
        this.f7738d = inflater;
    }

    /* renamed from: b */
    public final long m4183b(C1820k c1820k, long j7) throws DataFormatException, IOException {
        Inflater inflater = this.f7738d;
        AbstractC2326h.m5099e("sink", c1820k);
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
        }
        if (this.f7740f) {
            throw new IllegalStateException("closed");
        }
        if (j7 != 0) {
            try {
                C1835z c1835zM4141I = c1820k.m4141I(1);
                int iMin = (int) Math.min(j7, 8192 - c1835zM4141I.f7758c);
                boolean zNeedsInput = inflater.needsInput();
                C1834y c1834y = this.f7737c;
                if (zNeedsInput && !c1834y.mo4170r()) {
                    C1835z c1835z = c1834y.f7754d.f7722c;
                    AbstractC2326h.m5096b(c1835z);
                    int i7 = c1835z.f7758c;
                    int i8 = c1835z.f7757b;
                    int i9 = i7 - i8;
                    this.f7739e = i9;
                    inflater.setInput(c1835z.f7756a, i8, i9);
                }
                int iInflate = inflater.inflate(c1835zM4141I.f7756a, c1835zM4141I.f7758c, iMin);
                int i10 = this.f7739e;
                if (i10 != 0) {
                    int remaining = i10 - inflater.getRemaining();
                    this.f7739e -= remaining;
                    c1834y.skip(remaining);
                }
                if (iInflate > 0) {
                    c1835zM4141I.f7758c += iInflate;
                    long j8 = iInflate;
                    c1820k.f7723d += j8;
                    return j8;
                }
                if (c1835zM4141I.f7757b == c1835zM4141I.f7758c) {
                    c1820k.f7722c = c1835zM4141I.m4186a();
                    AbstractC1803a0.m4107a(c1835zM4141I);
                }
            } catch (DataFormatException e7) {
                throw new IOException(e7);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f7740f) {
            return;
        }
        this.f7738d.end();
        this.f7740f = true;
        this.f7737c.close();
    }

    @Override // p140r6.InterfaceC1811e0
    public final long read(C1820k c1820k, long j7) throws DataFormatException, IOException {
        AbstractC2326h.m5099e("sink", c1820k);
        do {
            long jM4183b = m4183b(c1820k, j7);
            if (jM4183b > 0) {
                return jM4183b;
            }
            Inflater inflater = this.f7738d;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f7737c.mo4170r());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // p140r6.InterfaceC1811e0
    public final C1817h0 timeout() {
        return this.f7737c.f7753c.timeout();
    }
}

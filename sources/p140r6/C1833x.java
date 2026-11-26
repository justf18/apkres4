package p140r6;

import java.io.IOException;
import java.nio.ByteBuffer;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.x */
/* loaded from: classes.dex */
public final class C1833x implements InterfaceC1821l {

    /* renamed from: c */
    public final InterfaceC1807c0 f7750c;

    /* renamed from: d */
    public final C1820k f7751d;

    /* renamed from: e */
    public boolean f7752e;

    public C1833x(InterfaceC1807c0 interfaceC1807c0) {
        AbstractC2326h.m5099e("sink", interfaceC1807c0);
        this.f7750c = interfaceC1807c0;
        this.f7751d = new C1820k();
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: A */
    public final InterfaceC1821l mo4133A(String str) {
        AbstractC2326h.m5099e("string", str);
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4151S(str);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: C */
    public final InterfaceC1821l mo4135C(long j7) {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4144L(j7);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: a */
    public final C1820k mo4153a() {
        return this.f7751d;
    }

    @Override // p140r6.InterfaceC1807c0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        InterfaceC1807c0 interfaceC1807c0 = this.f7750c;
        if (this.f7752e) {
            return;
        }
        try {
            C1820k c1820k = this.f7751d;
            long j7 = c1820k.f7723d;
            if (j7 > 0) {
                interfaceC1807c0.write(c1820k, j7);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            interfaceC1807c0.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f7752e = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: d */
    public final InterfaceC1821l mo4156d(C1823n c1823n) {
        AbstractC2326h.m5099e("byteString", c1823n);
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4142J(c1823n);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: f */
    public final InterfaceC1821l mo4158f(long j7) {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4145M(j7);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1821l, p140r6.InterfaceC1807c0, java.io.Flushable
    public final void flush() {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        C1820k c1820k = this.f7751d;
        long j7 = c1820k.f7723d;
        InterfaceC1807c0 interfaceC1807c0 = this.f7750c;
        if (j7 > 0) {
            interfaceC1807c0.write(c1820k, j7);
        }
        interfaceC1807c0.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f7752e;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: j */
    public final InterfaceC1821l mo4162j() {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        C1820k c1820k = this.f7751d;
        long j7 = c1820k.f7723d;
        if (j7 > 0) {
            this.f7750c.write(c1820k, j7);
        }
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: s */
    public final long mo4171s(InterfaceC1811e0 interfaceC1811e0) throws IOException {
        long j7 = 0;
        while (true) {
            long j8 = ((C1812f) interfaceC1811e0).read(this.f7751d, 8192L);
            if (j8 == -1) {
                return j7;
            }
            j7 += j8;
            mo4172t();
        }
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: t */
    public final InterfaceC1821l mo4172t() {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        C1820k c1820k = this.f7751d;
        long j7 = c1820k.f7723d;
        if (j7 == 0) {
            j7 = 0;
        } else {
            C1835z c1835z = c1820k.f7722c;
            AbstractC2326h.m5096b(c1835z);
            C1835z c1835z2 = c1835z.f7762g;
            AbstractC2326h.m5096b(c1835z2);
            if (c1835z2.f7758c < 8192 && c1835z2.f7760e) {
                j7 -= r6 - c1835z2.f7757b;
            }
        }
        if (j7 > 0) {
            this.f7750c.write(c1820k, j7);
        }
        return this;
    }

    @Override // p140r6.InterfaceC1807c0
    public final C1817h0 timeout() {
        return this.f7750c.timeout();
    }

    public final String toString() {
        return "buffer(" + this.f7750c + ')';
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC2326h.m5099e("source", byteBuffer);
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f7751d.write(byteBuffer);
        mo4172t();
        return iWrite;
    }

    @Override // p140r6.InterfaceC1821l
    public final InterfaceC1821l writeByte(int i7) {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4143K(i7);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    public final InterfaceC1821l writeInt(int i7) {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4146N(i7);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    public final InterfaceC1821l writeShort(int i7) {
        if (this.f7752e) {
            throw new IllegalStateException("closed");
        }
        this.f7751d.m4148P(i7);
        mo4172t();
        return this;
    }

    @Override // p140r6.InterfaceC1807c0
    public final void write(C1820k c1820k, long j7) {
        AbstractC2326h.m5099e("source", c1820k);
        if (!this.f7752e) {
            this.f7751d.write(c1820k, j7);
            mo4172t();
            return;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p140r6.InterfaceC1821l
    public final InterfaceC1821l write(byte[] bArr) {
        AbstractC2326h.m5099e("source", bArr);
        if (!this.f7752e) {
            this.f7751d.m5259write(bArr);
            mo4172t();
            return this;
        }
        throw new IllegalStateException("closed");
    }

    @Override // p140r6.InterfaceC1821l
    public final InterfaceC1821l write(byte[] bArr, int i7, int i8) {
        AbstractC2326h.m5099e("source", bArr);
        if (!this.f7752e) {
            this.f7751d.m5260write(bArr, i7, i8);
            mo4172t();
            return this;
        }
        throw new IllegalStateException("closed");
    }
}

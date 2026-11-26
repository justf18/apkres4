package p140r6;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.m */
/* loaded from: classes.dex */
public interface InterfaceC1822m extends InterfaceC1811e0, ReadableByteChannel {
    /* renamed from: B */
    int mo4134B(C1831v c1831v);

    /* renamed from: E */
    long mo4137E();

    /* renamed from: F */
    String mo4138F(Charset charset);

    /* renamed from: G */
    InputStream mo4139G();

    /* renamed from: a */
    C1820k mo4153a();

    /* renamed from: g */
    C1823n mo4159g();

    /* renamed from: h */
    C1823n mo4160h(long j7);

    /* renamed from: k */
    boolean mo4163k(long j7);

    /* renamed from: n */
    String mo4166n();

    /* renamed from: o */
    byte[] mo4167o();

    C1834y peek();

    /* renamed from: r */
    boolean mo4170r();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    void skip(long j7);

    /* renamed from: u */
    long mo4173u();

    /* renamed from: v */
    String mo4174v(long j7);

    /* renamed from: w */
    void mo4175w(C1820k c1820k, long j7);

    /* renamed from: x */
    boolean mo4176x(long j7, C1823n c1823n);

    /* renamed from: z */
    void mo4178z(long j7);
}

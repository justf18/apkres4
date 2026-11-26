package p140r6;

import java.nio.channels.WritableByteChannel;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.l */
/* loaded from: classes.dex */
public interface InterfaceC1821l extends InterfaceC1807c0, WritableByteChannel {
    /* renamed from: A */
    InterfaceC1821l mo4133A(String str);

    /* renamed from: C */
    InterfaceC1821l mo4135C(long j7);

    /* renamed from: a */
    C1820k mo4153a();

    /* renamed from: d */
    InterfaceC1821l mo4156d(C1823n c1823n);

    /* renamed from: f */
    InterfaceC1821l mo4158f(long j7);

    @Override // p140r6.InterfaceC1807c0, java.io.Flushable
    void flush();

    /* renamed from: j */
    InterfaceC1821l mo4162j();

    /* renamed from: s */
    long mo4171s(InterfaceC1811e0 interfaceC1811e0);

    /* renamed from: t */
    InterfaceC1821l mo4172t();

    InterfaceC1821l write(byte[] bArr);

    InterfaceC1821l write(byte[] bArr, int i7, int i8);

    InterfaceC1821l writeByte(int i7);

    InterfaceC1821l writeInt(int i7);

    InterfaceC1821l writeShort(int i7);
}

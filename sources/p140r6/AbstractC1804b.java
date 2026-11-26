package p140r6;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Logger;
import p063h6.AbstractC0970d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.b */
/* loaded from: classes.dex */
public abstract class AbstractC1804b {

    /* renamed from: a */
    public static final C1818i f7703a = new C1818i();

    /* renamed from: a */
    public static final boolean m4109a(int i7, int i8, int i9, byte[] bArr, byte[] bArr2) {
        AbstractC2326h.m5099e("a", bArr);
        AbstractC2326h.m5099e("b", bArr2);
        for (int i10 = 0; i10 < i9; i10++) {
            if (bArr[i10 + i7] != bArr2[i10 + i8]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public static final C1833x m4110b(InterfaceC1807c0 interfaceC1807c0) {
        AbstractC2326h.m5099e("<this>", interfaceC1807c0);
        return new C1833x(interfaceC1807c0);
    }

    /* renamed from: c */
    public static final C1834y m4111c(InterfaceC1811e0 interfaceC1811e0) {
        AbstractC2326h.m5099e("<this>", interfaceC1811e0);
        return new C1834y(interfaceC1811e0);
    }

    /* renamed from: d */
    public static void m4112d(long j7, C1820k c1820k, int i7, ArrayList arrayList, int i8, int i9, ArrayList arrayList2) {
        int i10;
        int i11;
        ArrayList arrayList3;
        long j8;
        int i12;
        int i13 = i7;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i8 >= i9) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i14 = i8; i14 < i9; i14++) {
            if (((C1823n) arrayList4.get(i14)).mo4120c() < i13) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        C1823n c1823n = (C1823n) arrayList.get(i8);
        C1823n c1823n2 = (C1823n) arrayList4.get(i9 - 1);
        if (i13 == c1823n.mo4120c()) {
            int iIntValue = ((Number) arrayList5.get(i8)).intValue();
            int i15 = i8 + 1;
            C1823n c1823n3 = (C1823n) arrayList4.get(i15);
            i10 = i15;
            i11 = iIntValue;
            c1823n = c1823n3;
        } else {
            i10 = i8;
            i11 = -1;
        }
        if (c1823n.mo4123f(i13) == c1823n2.mo4123f(i13)) {
            int iMin = Math.min(c1823n.mo4120c(), c1823n2.mo4120c());
            int i16 = 0;
            for (int i17 = i13; i17 < iMin && c1823n.mo4123f(i17) == c1823n2.mo4123f(i17); i17++) {
                i16++;
            }
            long j9 = 4;
            long j10 = (c1820k.f7723d / j9) + j7 + 2 + i16 + 1;
            c1820k.m4146N(-i16);
            c1820k.m4146N(i11);
            int i18 = i13 + i16;
            while (i13 < i18) {
                c1820k.m4146N(c1823n.mo4123f(i13) & 255);
                i13++;
            }
            if (i10 + 1 == i9) {
                if (i18 != ((C1823n) arrayList4.get(i10)).mo4120c()) {
                    throw new IllegalStateException("Check failed.");
                }
                c1820k.m4146N(((Number) arrayList5.get(i10)).intValue());
                return;
            } else {
                C1820k c1820k2 = new C1820k();
                c1820k.m4146N(((int) ((c1820k2.f7723d / j9) + j10)) * (-1));
                m4112d(j10, c1820k2, i18, arrayList4, i10, i9, arrayList5);
                c1820k.mo4171s(c1820k2);
                return;
            }
        }
        int i19 = 1;
        for (int i20 = i10 + 1; i20 < i9; i20++) {
            if (((C1823n) arrayList4.get(i20 - 1)).mo4123f(i13) != ((C1823n) arrayList4.get(i20)).mo4123f(i13)) {
                i19++;
            }
        }
        long j11 = 4;
        long j12 = (c1820k.f7723d / j11) + j7 + 2 + (i19 * 2);
        c1820k.m4146N(i19);
        c1820k.m4146N(i11);
        for (int i21 = i10; i21 < i9; i21++) {
            int iMo4123f = ((C1823n) arrayList4.get(i21)).mo4123f(i13);
            if (i21 == i10 || iMo4123f != ((C1823n) arrayList4.get(i21 - 1)).mo4123f(i13)) {
                c1820k.m4146N(iMo4123f & 255);
            }
        }
        C1820k c1820k3 = new C1820k();
        int i22 = i10;
        while (i22 < i9) {
            byte bMo4123f = ((C1823n) arrayList4.get(i22)).mo4123f(i13);
            int i23 = i22 + 1;
            int i24 = i23;
            while (true) {
                if (i24 >= i9) {
                    i24 = i9;
                    break;
                } else if (bMo4123f != ((C1823n) arrayList4.get(i24)).mo4123f(i13)) {
                    break;
                } else {
                    i24++;
                }
            }
            if (i23 == i24 && i13 + 1 == ((C1823n) arrayList4.get(i22)).mo4120c()) {
                c1820k.m4146N(((Number) arrayList5.get(i22)).intValue());
                arrayList3 = arrayList5;
                j8 = j12;
                i12 = i24;
            } else {
                c1820k.m4146N(((int) ((c1820k3.f7723d / j11) + j12)) * (-1));
                arrayList3 = arrayList5;
                j8 = j12;
                i12 = i24;
                m4112d(j8, c1820k3, i13 + 1, arrayList, i22, i12, arrayList3);
                arrayList4 = arrayList;
            }
            j12 = j8;
            i22 = i12;
            arrayList5 = arrayList3;
        }
        c1820k.mo4171s(c1820k3);
    }

    /* renamed from: e */
    public static final void m4113e(long j7, long j8, long j9) {
        if ((j8 | j9) < 0 || j8 > j7 || j7 - j8 < j9) {
            throw new ArrayIndexOutOfBoundsException("size=" + j7 + " offset=" + j8 + " byteCount=" + j9);
        }
    }

    /* renamed from: f */
    public static final boolean m4114f(AssertionError assertionError) {
        Logger logger = AbstractC1830u.f7741a;
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? AbstractC0970d.m2716u0(message, "getsockname failed", false) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0140, code lost:
    
        continue;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p140r6.C1831v m4115g(p140r6.C1823n... r14) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p140r6.AbstractC1804b.m4115g(r6.n[]):r6.v");
    }

    /* renamed from: h */
    public static final InterfaceC1807c0 m4116h(Socket socket) throws IOException {
        Logger logger = AbstractC1830u.f7741a;
        AbstractC2326h.m5099e("<this>", socket);
        C1809d0 c1809d0 = new C1809d0(socket);
        OutputStream outputStream = socket.getOutputStream();
        AbstractC2326h.m5098d("getOutputStream(...)", outputStream);
        return c1809d0.sink(new C1810e(1, outputStream, c1809d0));
    }

    /* renamed from: i */
    public static final InterfaceC1811e0 m4117i(Socket socket) throws IOException {
        Logger logger = AbstractC1830u.f7741a;
        AbstractC2326h.m5099e("<this>", socket);
        C1809d0 c1809d0 = new C1809d0(socket);
        InputStream inputStream = socket.getInputStream();
        AbstractC2326h.m5098d("getInputStream(...)", inputStream);
        return c1809d0.source(new C1812f(inputStream, c1809d0));
    }
}

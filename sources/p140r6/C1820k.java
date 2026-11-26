package p140r6;

import androidx.activity.AbstractC0068h;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import okhttp3.HttpUrl;
import okhttp3.internal.connection.RealConnection;
import p063h6.AbstractC0967a;
import p101m5.AbstractC1444j;
import p147s6.AbstractC1849a;
import p147s6.AbstractC1850b;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.k */
/* loaded from: classes.dex */
public final class C1820k implements InterfaceC1822m, InterfaceC1821l, Cloneable, ByteChannel {

    /* renamed from: c */
    public C1835z f7722c;

    /* renamed from: d */
    public long f7723d;

    @Override // p140r6.InterfaceC1821l
    /* renamed from: A */
    public final /* bridge */ /* synthetic */ InterfaceC1821l mo4133A(String str) {
        m4151S(str);
        return this;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: B */
    public final int mo4134B(C1831v c1831v) throws EOFException {
        AbstractC2326h.m5099e("options", c1831v);
        int iM4206c = AbstractC1849a.m4206c(this, c1831v, false);
        if (iM4206c == -1) {
            return -1;
        }
        skip(c1831v.f7742c[iM4206c].mo4120c());
        return iM4206c;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: C */
    public final /* bridge */ /* synthetic */ InterfaceC1821l mo4135C(long j7) {
        m4144L(j7);
        return this;
    }

    /* renamed from: D */
    public final String m4136D() {
        return m4177y(this.f7723d, AbstractC0967a.f5515a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[EDGE_INSN: B:44:0x00a2->B:38:0x00a2 BREAK  A[LOOP:0: B:5:0x000c->B:46:?], SYNTHETIC] */
    @Override // p140r6.InterfaceC1822m
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo4137E() throws java.io.EOFException {
        /*
            r15 = this;
            long r0 = r15.f7723d
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto La9
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            r6.z r7 = r15.f7722c
            p193z5.AbstractC2326h.m5096b(r7)
            byte[] r8 = r7.f7756a
            int r9 = r7.f7757b
            int r10 = r7.f7758c
        L17:
            if (r9 >= r10) goto L8e
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L66
            r12 = 70
            if (r11 > r12) goto L66
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            r6.k r0 = new r6.k
            r0.<init>()
            r0.m4145M(r4)
            r0.m4143K(r11)
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            java.lang.String r0 = r0.m4136D()
            java.lang.String r2 = "Number too large: "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L66:
            r6 = 1
            if (r1 == 0) goto L6a
            goto L8e
        L6a:
            java.lang.NumberFormatException r1 = new java.lang.NumberFormatException
            int r2 = r11 >> 4
            r2 = r2 & 15
            char[] r3 = p147s6.AbstractC1850b.f7782a
            char r2 = r3[r2]
            r4 = r11 & 15
            char r3 = r3[r4]
            r4 = 2
            char[] r4 = new char[r4]
            r4[r0] = r2
            r4[r6] = r3
            java.lang.String r0 = new java.lang.String
            r0.<init>(r4)
            java.lang.String r2 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L8e:
            if (r9 != r10) goto L9a
            r6.z r8 = r7.m4186a()
            r15.f7722c = r8
            p140r6.AbstractC1803a0.m4107a(r7)
            goto L9c
        L9a:
            r7.f7757b = r9
        L9c:
            if (r6 != 0) goto La2
            r6.z r7 = r15.f7722c
            if (r7 != 0) goto Lc
        La2:
            long r2 = r15.f7723d
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.f7723d = r2
            return r4
        La9:
            java.io.EOFException r0 = new java.io.EOFException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p140r6.C1820k.mo4137E():long");
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: F */
    public final String mo4138F(Charset charset) {
        AbstractC2326h.m5099e("charset", charset);
        return m4177y(this.f7723d, charset);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: G */
    public final InputStream mo4139G() {
        return new C1819j(this, 0);
    }

    /* renamed from: H */
    public final C1823n m4140H(int i7) {
        if (i7 == 0) {
            return C1823n.f7724f;
        }
        AbstractC1804b.m4113e(this.f7723d, 0L, i7);
        C1835z c1835z = this.f7722c;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i9 < i7) {
            AbstractC2326h.m5096b(c1835z);
            int i11 = c1835z.f7758c;
            int i12 = c1835z.f7757b;
            if (i11 == i12) {
                throw new AssertionError("s.limit == s.pos");
            }
            i9 += i11 - i12;
            i10++;
            c1835z = c1835z.f7761f;
        }
        byte[][] bArr = new byte[i10][];
        int[] iArr = new int[i10 * 2];
        C1835z c1835z2 = this.f7722c;
        int i13 = 0;
        while (i8 < i7) {
            AbstractC2326h.m5096b(c1835z2);
            bArr[i13] = c1835z2.f7756a;
            i8 += c1835z2.f7758c - c1835z2.f7757b;
            iArr[i13] = Math.min(i8, i7);
            iArr[i13 + i10] = c1835z2.f7757b;
            c1835z2.f7759d = true;
            i13++;
            c1835z2 = c1835z2.f7761f;
        }
        return new C1805b0(bArr, iArr);
    }

    /* renamed from: I */
    public final C1835z m4141I(int i7) {
        if (i7 < 1 || i7 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C1835z c1835z = this.f7722c;
        if (c1835z == null) {
            C1835z c1835zM4108b = AbstractC1803a0.m4108b();
            this.f7722c = c1835zM4108b;
            c1835zM4108b.f7762g = c1835zM4108b;
            c1835zM4108b.f7761f = c1835zM4108b;
            return c1835zM4108b;
        }
        C1835z c1835z2 = c1835z.f7762g;
        AbstractC2326h.m5096b(c1835z2);
        if (c1835z2.f7758c + i7 <= 8192 && c1835z2.f7760e) {
            return c1835z2;
        }
        C1835z c1835zM4108b2 = AbstractC1803a0.m4108b();
        c1835z2.m4187b(c1835zM4108b2);
        return c1835zM4108b2;
    }

    /* renamed from: J */
    public final void m4142J(C1823n c1823n) {
        AbstractC2326h.m5099e("byteString", c1823n);
        c1823n.mo4127k(c1823n.mo4120c(), this);
    }

    /* renamed from: K */
    public final void m4143K(int i7) {
        C1835z c1835zM4141I = m4141I(1);
        byte[] bArr = c1835zM4141I.f7756a;
        int i8 = c1835zM4141I.f7758c;
        c1835zM4141I.f7758c = i8 + 1;
        bArr[i8] = (byte) i7;
        this.f7723d++;
    }

    /* renamed from: L */
    public final void m4144L(long j7) {
        boolean z6;
        if (j7 == 0) {
            m4143K(48);
            return;
        }
        int i7 = 1;
        if (j7 < 0) {
            j7 = -j7;
            if (j7 < 0) {
                m4151S("-9223372036854775808");
                return;
            }
            z6 = true;
        } else {
            z6 = false;
        }
        if (j7 >= 100000000) {
            i7 = j7 < 1000000000000L ? j7 < RealConnection.IDLE_CONNECTION_HEALTHY_NS ? j7 < 1000000000 ? 9 : 10 : j7 < 100000000000L ? 11 : 12 : j7 < 1000000000000000L ? j7 < 10000000000000L ? 13 : j7 < 100000000000000L ? 14 : 15 : j7 < 100000000000000000L ? j7 < 10000000000000000L ? 16 : 17 : j7 < 1000000000000000000L ? 18 : 19;
        } else if (j7 >= 10000) {
            i7 = j7 < 1000000 ? j7 < 100000 ? 5 : 6 : j7 < 10000000 ? 7 : 8;
        } else if (j7 >= 100) {
            i7 = j7 < 1000 ? 3 : 4;
        } else if (j7 >= 10) {
            i7 = 2;
        }
        if (z6) {
            i7++;
        }
        C1835z c1835zM4141I = m4141I(i7);
        byte[] bArr = c1835zM4141I.f7756a;
        int i8 = c1835zM4141I.f7758c + i7;
        while (j7 != 0) {
            long j8 = 10;
            i8--;
            bArr[i8] = AbstractC1849a.f7781a[(int) (j7 % j8)];
            j7 /= j8;
        }
        if (z6) {
            bArr[i8 - 1] = 45;
        }
        c1835zM4141I.f7758c += i7;
        this.f7723d += i7;
    }

    /* renamed from: M */
    public final void m4145M(long j7) {
        if (j7 == 0) {
            m4143K(48);
            return;
        }
        long j8 = (j7 >>> 1) | j7;
        long j9 = j8 | (j8 >>> 2);
        long j10 = j9 | (j9 >>> 4);
        long j11 = j10 | (j10 >>> 8);
        long j12 = j11 | (j11 >>> 16);
        long j13 = j12 | (j12 >>> 32);
        long j14 = j13 - ((j13 >>> 1) & 6148914691236517205L);
        long j15 = ((j14 >>> 2) & 3689348814741910323L) + (j14 & 3689348814741910323L);
        long j16 = ((j15 >>> 4) + j15) & 1085102592571150095L;
        long j17 = j16 + (j16 >>> 8);
        long j18 = j17 + (j17 >>> 16);
        int i7 = (int) ((((j18 & 63) + ((j18 >>> 32) & 63)) + 3) / 4);
        C1835z c1835zM4141I = m4141I(i7);
        byte[] bArr = c1835zM4141I.f7756a;
        int i8 = c1835zM4141I.f7758c;
        for (int i9 = (i8 + i7) - 1; i9 >= i8; i9--) {
            bArr[i9] = AbstractC1849a.f7781a[(int) (15 & j7)];
            j7 >>>= 4;
        }
        c1835zM4141I.f7758c += i7;
        this.f7723d += i7;
    }

    /* renamed from: N */
    public final void m4146N(int i7) {
        C1835z c1835zM4141I = m4141I(4);
        byte[] bArr = c1835zM4141I.f7756a;
        int i8 = c1835zM4141I.f7758c;
        bArr[i8] = (byte) ((i7 >>> 24) & 255);
        bArr[i8 + 1] = (byte) ((i7 >>> 16) & 255);
        bArr[i8 + 2] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 3] = (byte) (i7 & 255);
        c1835zM4141I.f7758c = i8 + 4;
        this.f7723d += 4;
    }

    /* renamed from: O */
    public final void m4147O(long j7) {
        C1835z c1835zM4141I = m4141I(8);
        byte[] bArr = c1835zM4141I.f7756a;
        int i7 = c1835zM4141I.f7758c;
        bArr[i7] = (byte) ((j7 >>> 56) & 255);
        bArr[i7 + 1] = (byte) ((j7 >>> 48) & 255);
        bArr[i7 + 2] = (byte) ((j7 >>> 40) & 255);
        bArr[i7 + 3] = (byte) ((j7 >>> 32) & 255);
        bArr[i7 + 4] = (byte) ((j7 >>> 24) & 255);
        bArr[i7 + 5] = (byte) ((j7 >>> 16) & 255);
        bArr[i7 + 6] = (byte) ((j7 >>> 8) & 255);
        bArr[i7 + 7] = (byte) (j7 & 255);
        c1835zM4141I.f7758c = i7 + 8;
        this.f7723d += 8;
    }

    /* renamed from: P */
    public final void m4148P(int i7) {
        C1835z c1835zM4141I = m4141I(2);
        byte[] bArr = c1835zM4141I.f7756a;
        int i8 = c1835zM4141I.f7758c;
        bArr[i8] = (byte) ((i7 >>> 8) & 255);
        bArr[i8 + 1] = (byte) (i7 & 255);
        c1835zM4141I.f7758c = i8 + 2;
        this.f7723d += 2;
    }

    /* renamed from: Q */
    public final void m4149Q(String str, int i7, int i8, Charset charset) {
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "beginIndex < 0: ").toString());
        }
        if (i8 < i7) {
            throw new IllegalArgumentException(AbstractC0068h.m151k("endIndex < beginIndex: ", " < ", i8, i7).toString());
        }
        if (i8 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + str.length()).toString());
        }
        if (charset.equals(AbstractC0967a.f5515a)) {
            m4150R(i7, i8, str);
            return;
        }
        String strSubstring = str.substring(i7, i8);
        AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
        byte[] bytes = strSubstring.getBytes(charset);
        AbstractC2326h.m5098d("this as java.lang.String).getBytes(charset)", bytes);
        m5260write(bytes, 0, bytes.length);
    }

    /* renamed from: R */
    public final void m4150R(int i7, int i8, String str) {
        char cCharAt;
        AbstractC2326h.m5099e("string", str);
        if (i7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "beginIndex < 0: ").toString());
        }
        if (i8 < i7) {
            throw new IllegalArgumentException(AbstractC0068h.m151k("endIndex < beginIndex: ", " < ", i8, i7).toString());
        }
        if (i8 > str.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i8 + " > " + str.length()).toString());
        }
        while (i7 < i8) {
            char cCharAt2 = str.charAt(i7);
            if (cCharAt2 < 128) {
                C1835z c1835zM4141I = m4141I(1);
                byte[] bArr = c1835zM4141I.f7756a;
                int i9 = c1835zM4141I.f7758c - i7;
                int iMin = Math.min(i8, 8192 - i9);
                int i10 = i7 + 1;
                bArr[i7 + i9] = (byte) cCharAt2;
                while (true) {
                    i7 = i10;
                    if (i7 >= iMin || (cCharAt = str.charAt(i7)) >= 128) {
                        break;
                    }
                    i10 = i7 + 1;
                    bArr[i7 + i9] = (byte) cCharAt;
                }
                int i11 = c1835zM4141I.f7758c;
                int i12 = (i9 + i7) - i11;
                c1835zM4141I.f7758c = i11 + i12;
                this.f7723d += i12;
            } else {
                if (cCharAt2 < 2048) {
                    C1835z c1835zM4141I2 = m4141I(2);
                    byte[] bArr2 = c1835zM4141I2.f7756a;
                    int i13 = c1835zM4141I2.f7758c;
                    bArr2[i13] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i13 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c1835zM4141I2.f7758c = i13 + 2;
                    this.f7723d += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C1835z c1835zM4141I3 = m4141I(3);
                    byte[] bArr3 = c1835zM4141I3.f7756a;
                    int i14 = c1835zM4141I3.f7758c;
                    bArr3[i14] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i14 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i14 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c1835zM4141I3.f7758c = i14 + 3;
                    this.f7723d += 3;
                } else {
                    int i15 = i7 + 1;
                    char cCharAt3 = i15 < i8 ? str.charAt(i15) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m4143K(63);
                        i7 = i15;
                    } else {
                        int i16 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C1835z c1835zM4141I4 = m4141I(4);
                        byte[] bArr4 = c1835zM4141I4.f7756a;
                        int i17 = c1835zM4141I4.f7758c;
                        bArr4[i17] = (byte) ((i16 >> 18) | 240);
                        bArr4[i17 + 1] = (byte) (((i16 >> 12) & 63) | 128);
                        bArr4[i17 + 2] = (byte) (((i16 >> 6) & 63) | 128);
                        bArr4[i17 + 3] = (byte) ((i16 & 63) | 128);
                        c1835zM4141I4.f7758c = i17 + 4;
                        this.f7723d += 4;
                        i7 += 2;
                    }
                }
                i7++;
            }
        }
    }

    /* renamed from: S */
    public final void m4151S(String str) {
        AbstractC2326h.m5099e("string", str);
        m4150R(0, str.length(), str);
    }

    /* renamed from: T */
    public final void m4152T(int i7) {
        String str;
        if (i7 < 128) {
            m4143K(i7);
            return;
        }
        if (i7 < 2048) {
            C1835z c1835zM4141I = m4141I(2);
            byte[] bArr = c1835zM4141I.f7756a;
            int i8 = c1835zM4141I.f7758c;
            bArr[i8] = (byte) ((i7 >> 6) | 192);
            bArr[i8 + 1] = (byte) ((i7 & 63) | 128);
            c1835zM4141I.f7758c = i8 + 2;
            this.f7723d += 2;
            return;
        }
        if (55296 <= i7 && i7 < 57344) {
            m4143K(63);
            return;
        }
        if (i7 < 65536) {
            C1835z c1835zM4141I2 = m4141I(3);
            byte[] bArr2 = c1835zM4141I2.f7756a;
            int i9 = c1835zM4141I2.f7758c;
            bArr2[i9] = (byte) ((i7 >> 12) | 224);
            bArr2[i9 + 1] = (byte) (((i7 >> 6) & 63) | 128);
            bArr2[i9 + 2] = (byte) ((i7 & 63) | 128);
            c1835zM4141I2.f7758c = i9 + 3;
            this.f7723d += 3;
            return;
        }
        if (i7 <= 1114111) {
            C1835z c1835zM4141I3 = m4141I(4);
            byte[] bArr3 = c1835zM4141I3.f7756a;
            int i10 = c1835zM4141I3.f7758c;
            bArr3[i10] = (byte) ((i7 >> 18) | 240);
            bArr3[i10 + 1] = (byte) (((i7 >> 12) & 63) | 128);
            bArr3[i10 + 2] = (byte) (((i7 >> 6) & 63) | 128);
            bArr3[i10 + 3] = (byte) ((i7 & 63) | 128);
            c1835zM4141I3.f7758c = i10 + 4;
            this.f7723d += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i7 != 0) {
            char[] cArr = AbstractC1850b.f7782a;
            char[] cArr2 = {cArr[(i7 >> 28) & 15], cArr[(i7 >> 24) & 15], cArr[(i7 >> 20) & 15], cArr[(i7 >> 16) & 15], cArr[(i7 >> 12) & 15], cArr[(i7 >> 8) & 15], cArr[(i7 >> 4) & 15], cArr[i7 & 15]};
            int i11 = 0;
            while (i11 < 8 && cArr2[i11] == '0') {
                i11++;
            }
            if (i11 < 0) {
                throw new IndexOutOfBoundsException(AbstractC2233g0.m4894a("startIndex: ", i11, ", endIndex: 8, size: 8"));
            }
            if (i11 > 8) {
                throw new IllegalArgumentException(AbstractC2233g0.m4894a("startIndex: ", i11, " > endIndex: 8"));
            }
            str = new String(cArr2, i11, 8 - i11);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    /* renamed from: b */
    public final void m4154b() throws EOFException {
        skip(this.f7723d);
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C1820k clone() {
        C1820k c1820k = new C1820k();
        if (this.f7723d == 0) {
            return c1820k;
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        C1835z c1835zM4188c = c1835z.m4188c();
        c1820k.f7722c = c1835zM4188c;
        c1835zM4188c.f7762g = c1835zM4188c;
        c1835zM4188c.f7761f = c1835zM4188c;
        for (C1835z c1835z2 = c1835z.f7761f; c1835z2 != c1835z; c1835z2 = c1835z2.f7761f) {
            C1835z c1835z3 = c1835zM4188c.f7762g;
            AbstractC2326h.m5096b(c1835z3);
            AbstractC2326h.m5096b(c1835z2);
            c1835z3.m4187b(c1835z2.m4188c());
        }
        c1820k.f7723d = this.f7723d;
        return c1820k;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ InterfaceC1821l mo4156d(C1823n c1823n) {
        m4142J(c1823n);
        return this;
    }

    /* renamed from: e */
    public final void m4157e(long j7, C1820k c1820k, long j8) {
        AbstractC2326h.m5099e("out", c1820k);
        long j9 = j7;
        AbstractC1804b.m4113e(this.f7723d, j9, j8);
        if (j8 == 0) {
            return;
        }
        c1820k.f7723d += j8;
        C1835z c1835z = this.f7722c;
        while (true) {
            AbstractC2326h.m5096b(c1835z);
            long j10 = c1835z.f7758c - c1835z.f7757b;
            if (j9 < j10) {
                break;
            }
            j9 -= j10;
            c1835z = c1835z.f7761f;
        }
        C1835z c1835z2 = c1835z;
        long j11 = j8;
        while (j11 > 0) {
            AbstractC2326h.m5096b(c1835z2);
            C1835z c1835zM4188c = c1835z2.m4188c();
            int i7 = c1835zM4188c.f7757b + ((int) j9);
            c1835zM4188c.f7757b = i7;
            c1835zM4188c.f7758c = Math.min(i7 + ((int) j11), c1835zM4188c.f7758c);
            C1835z c1835z3 = c1820k.f7722c;
            if (c1835z3 == null) {
                c1835zM4188c.f7762g = c1835zM4188c;
                c1835zM4188c.f7761f = c1835zM4188c;
                c1820k.f7722c = c1835zM4188c;
            } else {
                C1835z c1835z4 = c1835z3.f7762g;
                AbstractC2326h.m5096b(c1835z4);
                c1835z4.m4187b(c1835zM4188c);
            }
            j11 -= c1835zM4188c.f7758c - c1835zM4188c.f7757b;
            c1835z2 = c1835z2.f7761f;
            j9 = 0;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1820k)) {
            return false;
        }
        long j7 = this.f7723d;
        C1820k c1820k = (C1820k) obj;
        if (j7 != c1820k.f7723d) {
            return false;
        }
        if (j7 == 0) {
            return true;
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        C1835z c1835z2 = c1820k.f7722c;
        AbstractC2326h.m5096b(c1835z2);
        int i7 = c1835z.f7757b;
        int i8 = c1835z2.f7757b;
        long j8 = 0;
        while (j8 < this.f7723d) {
            long jMin = Math.min(c1835z.f7758c - i7, c1835z2.f7758c - i8);
            long j9 = 0;
            while (j9 < jMin) {
                int i9 = i7 + 1;
                int i10 = i8 + 1;
                if (c1835z.f7756a[i7] != c1835z2.f7756a[i8]) {
                    return false;
                }
                j9++;
                i7 = i9;
                i8 = i10;
            }
            if (i7 == c1835z.f7758c) {
                c1835z = c1835z.f7761f;
                AbstractC2326h.m5096b(c1835z);
                i7 = c1835z.f7757b;
            }
            if (i8 == c1835z2.f7758c) {
                c1835z2 = c1835z2.f7761f;
                AbstractC2326h.m5096b(c1835z2);
                i8 = c1835z2.f7757b;
            }
            j8 += jMin;
        }
        return true;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ InterfaceC1821l mo4158f(long j7) {
        m4145M(j7);
        return this;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: g */
    public final C1823n mo4159g() {
        return mo4160h(this.f7723d);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: h */
    public final C1823n mo4160h(long j7) throws EOFException {
        if (j7 < 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount: ", j7).toString());
        }
        if (this.f7723d < j7) {
            throw new EOFException();
        }
        if (j7 < 4096) {
            return new C1823n(m4169q(j7));
        }
        C1823n c1823nM4140H = m4140H((int) j7);
        skip(j7);
        return c1823nM4140H;
    }

    public final int hashCode() {
        C1835z c1835z = this.f7722c;
        if (c1835z == null) {
            return 0;
        }
        int i7 = 1;
        do {
            int i8 = c1835z.f7758c;
            for (int i9 = c1835z.f7757b; i9 < i8; i9++) {
                i7 = (i7 * 31) + c1835z.f7756a[i9];
            }
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
        } while (c1835z != this.f7722c);
        return i7;
    }

    /* renamed from: i */
    public final byte m4161i(long j7) {
        AbstractC1804b.m4113e(this.f7723d, j7, 1L);
        C1835z c1835z = this.f7722c;
        if (c1835z == null) {
            AbstractC2326h.m5096b(null);
            throw null;
        }
        long j8 = this.f7723d;
        if (j8 - j7 < j7) {
            while (j8 > j7) {
                c1835z = c1835z.f7762g;
                AbstractC2326h.m5096b(c1835z);
                j8 -= c1835z.f7758c - c1835z.f7757b;
            }
            return c1835z.f7756a[(int) ((c1835z.f7757b + j7) - j8)];
        }
        long j9 = 0;
        while (true) {
            int i7 = c1835z.f7758c;
            int i8 = c1835z.f7757b;
            long j10 = (i7 - i8) + j9;
            if (j10 > j7) {
                return c1835z.f7756a[(int) ((i8 + j7) - j9)];
            }
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
            j9 = j10;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: k */
    public final boolean mo4163k(long j7) {
        return this.f7723d >= j7;
    }

    /* renamed from: l */
    public final long m4164l(byte b6, long j7, long j8) {
        C1835z c1835z;
        long j9 = 0;
        if (0 > j7 || j7 > j8) {
            throw new IllegalArgumentException(("size=" + this.f7723d + " fromIndex=" + j7 + " toIndex=" + j8).toString());
        }
        long j10 = this.f7723d;
        if (j8 > j10) {
            j8 = j10;
        }
        if (j7 == j8 || (c1835z = this.f7722c) == null) {
            return -1L;
        }
        if (j10 - j7 < j7) {
            while (j10 > j7) {
                c1835z = c1835z.f7762g;
                AbstractC2326h.m5096b(c1835z);
                j10 -= c1835z.f7758c - c1835z.f7757b;
            }
            while (j10 < j8) {
                byte[] bArr = c1835z.f7756a;
                int iMin = (int) Math.min(c1835z.f7758c, (c1835z.f7757b + j8) - j10);
                for (int i7 = (int) ((c1835z.f7757b + j7) - j10); i7 < iMin; i7++) {
                    if (bArr[i7] == b6) {
                        return (i7 - c1835z.f7757b) + j10;
                    }
                }
                j10 += c1835z.f7758c - c1835z.f7757b;
                c1835z = c1835z.f7761f;
                AbstractC2326h.m5096b(c1835z);
                j7 = j10;
            }
            return -1L;
        }
        while (true) {
            long j11 = (c1835z.f7758c - c1835z.f7757b) + j9;
            if (j11 > j7) {
                break;
            }
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
            j9 = j11;
        }
        while (j9 < j8) {
            byte[] bArr2 = c1835z.f7756a;
            int iMin2 = (int) Math.min(c1835z.f7758c, (c1835z.f7757b + j8) - j9);
            for (int i8 = (int) ((c1835z.f7757b + j7) - j9); i8 < iMin2; i8++) {
                if (bArr2[i8] == b6) {
                    return (i8 - c1835z.f7757b) + j9;
                }
            }
            j9 += c1835z.f7758c - c1835z.f7757b;
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
            j7 = j9;
        }
        return -1L;
    }

    /* renamed from: m */
    public final long m4165m(C1823n c1823n) {
        int i7;
        int i8;
        AbstractC2326h.m5099e("targetBytes", c1823n);
        C1835z c1835z = this.f7722c;
        if (c1835z == null) {
            return -1L;
        }
        long j7 = this.f7723d;
        long j8 = 0;
        if (j7 < 0) {
            while (j7 > 0) {
                c1835z = c1835z.f7762g;
                AbstractC2326h.m5096b(c1835z);
                j7 -= c1835z.f7758c - c1835z.f7757b;
            }
            if (c1823n.mo4120c() == 2) {
                byte bMo4123f = c1823n.mo4123f(0);
                byte bMo4123f2 = c1823n.mo4123f(1);
                while (j7 < this.f7723d) {
                    byte[] bArr = c1835z.f7756a;
                    i7 = (int) ((c1835z.f7757b + j8) - j7);
                    int i9 = c1835z.f7758c;
                    while (i7 < i9) {
                        byte b6 = bArr[i7];
                        if (b6 == bMo4123f || b6 == bMo4123f2) {
                            i8 = c1835z.f7757b;
                        } else {
                            i7++;
                        }
                    }
                    j8 = (c1835z.f7758c - c1835z.f7757b) + j7;
                    c1835z = c1835z.f7761f;
                    AbstractC2326h.m5096b(c1835z);
                    j7 = j8;
                }
                return -1L;
            }
            byte[] bArrMo4122e = c1823n.mo4122e();
            while (j7 < this.f7723d) {
                byte[] bArr2 = c1835z.f7756a;
                i7 = (int) ((c1835z.f7757b + j8) - j7);
                int i10 = c1835z.f7758c;
                while (i7 < i10) {
                    byte b7 = bArr2[i7];
                    for (byte b8 : bArrMo4122e) {
                        if (b7 == b8) {
                            i8 = c1835z.f7757b;
                        }
                    }
                    i7++;
                }
                j8 = (c1835z.f7758c - c1835z.f7757b) + j7;
                c1835z = c1835z.f7761f;
                AbstractC2326h.m5096b(c1835z);
                j7 = j8;
            }
            return -1L;
        }
        j7 = 0;
        while (true) {
            long j9 = (c1835z.f7758c - c1835z.f7757b) + j7;
            if (j9 > 0) {
                break;
            }
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
            j7 = j9;
        }
        if (c1823n.mo4120c() == 2) {
            byte bMo4123f3 = c1823n.mo4123f(0);
            byte bMo4123f4 = c1823n.mo4123f(1);
            while (j7 < this.f7723d) {
                byte[] bArr3 = c1835z.f7756a;
                i7 = (int) ((c1835z.f7757b + j8) - j7);
                int i11 = c1835z.f7758c;
                while (i7 < i11) {
                    byte b9 = bArr3[i7];
                    if (b9 == bMo4123f3 || b9 == bMo4123f4) {
                        i8 = c1835z.f7757b;
                    } else {
                        i7++;
                    }
                }
                j8 = (c1835z.f7758c - c1835z.f7757b) + j7;
                c1835z = c1835z.f7761f;
                AbstractC2326h.m5096b(c1835z);
                j7 = j8;
            }
            return -1L;
        }
        byte[] bArrMo4122e2 = c1823n.mo4122e();
        while (j7 < this.f7723d) {
            byte[] bArr4 = c1835z.f7756a;
            i7 = (int) ((c1835z.f7757b + j8) - j7);
            int i12 = c1835z.f7758c;
            while (i7 < i12) {
                byte b10 = bArr4[i7];
                for (byte b11 : bArrMo4122e2) {
                    if (b10 == b11) {
                        i8 = c1835z.f7757b;
                    }
                }
                i7++;
            }
            j8 = (c1835z.f7758c - c1835z.f7757b) + j7;
            c1835z = c1835z.f7761f;
            AbstractC2326h.m5096b(c1835z);
            j7 = j8;
        }
        return -1L;
        return (i7 - i8) + j7;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: n */
    public final String mo4166n() {
        return mo4174v(Long.MAX_VALUE);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: o */
    public final byte[] mo4167o() {
        return m4169q(this.f7723d);
    }

    /* renamed from: p */
    public final C1818i m4168p(C1818i c1818i) {
        AbstractC2326h.m5099e("unsafeCursor", c1818i);
        byte[] bArr = AbstractC1849a.f7781a;
        if (c1818i == AbstractC1804b.f7703a) {
            c1818i = new C1818i();
        }
        if (c1818i.f7713c != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        c1818i.f7713c = this;
        c1818i.f7714d = true;
        return c1818i;
    }

    @Override // p140r6.InterfaceC1822m
    public final C1834y peek() {
        return AbstractC1804b.m4111c(new C1832w(this));
    }

    /* renamed from: q */
    public final byte[] m4169q(long j7) throws EOFException {
        if (j7 < 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount: ", j7).toString());
        }
        if (this.f7723d < j7) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j7];
        readFully(bArr);
        return bArr;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: r */
    public final boolean mo4170r() {
        return this.f7723d == 0;
    }

    @Override // p140r6.InterfaceC1811e0
    public final long read(C1820k c1820k, long j7) {
        AbstractC2326h.m5099e("sink", c1820k);
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount < 0: ", j7).toString());
        }
        long j8 = this.f7723d;
        if (j8 == 0) {
            return -1L;
        }
        if (j7 > j8) {
            j7 = j8;
        }
        c1820k.write(this, j7);
        return j7;
    }

    @Override // p140r6.InterfaceC1822m
    public final byte readByte() throws EOFException {
        if (this.f7723d == 0) {
            throw new EOFException();
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        int i7 = c1835z.f7757b;
        int i8 = c1835z.f7758c;
        int i9 = i7 + 1;
        byte b6 = c1835z.f7756a[i7];
        this.f7723d--;
        if (i9 != i8) {
            c1835z.f7757b = i9;
            return b6;
        }
        this.f7722c = c1835z.m4186a();
        AbstractC1803a0.m4107a(c1835z);
        return b6;
    }

    @Override // p140r6.InterfaceC1822m
    public final void readFully(byte[] bArr) throws EOFException {
        AbstractC2326h.m5099e("sink", bArr);
        int i7 = 0;
        while (i7 < bArr.length) {
            int i8 = read(bArr, i7, bArr.length - i7);
            if (i8 == -1) {
                throw new EOFException();
            }
            i7 += i8;
        }
    }

    @Override // p140r6.InterfaceC1822m
    public final int readInt() throws EOFException {
        if (this.f7723d < 4) {
            throw new EOFException();
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        int i7 = c1835z.f7757b;
        int i8 = c1835z.f7758c;
        if (i8 - i7 < 4) {
            return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
        }
        byte[] bArr = c1835z.f7756a;
        int i9 = i7 + 3;
        int i10 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24) | ((bArr[i7 + 2] & 255) << 8);
        int i11 = i7 + 4;
        int i12 = (bArr[i9] & 255) | i10;
        this.f7723d -= 4;
        if (i11 != i8) {
            c1835z.f7757b = i11;
            return i12;
        }
        this.f7722c = c1835z.m4186a();
        AbstractC1803a0.m4107a(c1835z);
        return i12;
    }

    @Override // p140r6.InterfaceC1822m
    public final long readLong() throws EOFException {
        if (this.f7723d < 8) {
            throw new EOFException();
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        int i7 = c1835z.f7757b;
        int i8 = c1835z.f7758c;
        if (i8 - i7 < 8) {
            return ((readInt() & 4294967295L) << 32) | (4294967295L & readInt());
        }
        byte[] bArr = c1835z.f7756a;
        int i9 = i7 + 7;
        long j7 = ((bArr[i7] & 255) << 56) | ((bArr[i7 + 1] & 255) << 48) | ((bArr[i7 + 2] & 255) << 40) | ((bArr[i7 + 3] & 255) << 32) | ((bArr[i7 + 4] & 255) << 24) | ((bArr[i7 + 5] & 255) << 16) | ((bArr[i7 + 6] & 255) << 8);
        int i10 = i7 + 8;
        long j8 = j7 | (bArr[i9] & 255);
        this.f7723d -= 8;
        if (i10 != i8) {
            c1835z.f7757b = i10;
            return j8;
        }
        this.f7722c = c1835z.m4186a();
        AbstractC1803a0.m4107a(c1835z);
        return j8;
    }

    @Override // p140r6.InterfaceC1822m
    public final short readShort() throws EOFException {
        if (this.f7723d < 2) {
            throw new EOFException();
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        int i7 = c1835z.f7757b;
        int i8 = c1835z.f7758c;
        if (i8 - i7 < 2) {
            return (short) (((readByte() & 255) << 8) | (readByte() & 255));
        }
        byte[] bArr = c1835z.f7756a;
        int i9 = i7 + 1;
        int i10 = (bArr[i7] & 255) << 8;
        int i11 = i7 + 2;
        int i12 = (bArr[i9] & 255) | i10;
        this.f7723d -= 2;
        if (i11 == i8) {
            this.f7722c = c1835z.m4186a();
            AbstractC1803a0.m4107a(c1835z);
        } else {
            c1835z.f7757b = i11;
        }
        return (short) i12;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: s */
    public final long mo4171s(InterfaceC1811e0 interfaceC1811e0) {
        AbstractC2326h.m5099e("source", interfaceC1811e0);
        long j7 = 0;
        while (true) {
            long j8 = interfaceC1811e0.read(this, 8192L);
            if (j8 == -1) {
                return j7;
            }
            j7 += j8;
        }
    }

    @Override // p140r6.InterfaceC1822m
    public final void skip(long j7) throws EOFException {
        while (j7 > 0) {
            C1835z c1835z = this.f7722c;
            if (c1835z == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j7, c1835z.f7758c - c1835z.f7757b);
            long j8 = iMin;
            this.f7723d -= j8;
            j7 -= j8;
            int i7 = c1835z.f7757b + iMin;
            c1835z.f7757b = i7;
            if (i7 == c1835z.f7758c) {
                this.f7722c = c1835z.m4186a();
                AbstractC1803a0.m4107a(c1835z);
            }
        }
    }

    @Override // p140r6.InterfaceC1811e0
    public final C1817h0 timeout() {
        return C1817h0.NONE;
    }

    public final String toString() {
        long j7 = this.f7723d;
        if (j7 <= 2147483647L) {
            return m4140H((int) j7).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f7723d).toString());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        r2 = new p140r6.C1820k();
        r2.m4144L(r7);
        r2.m4143K(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (r9 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
    
        r2.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: ".concat(r2.m4136D()));
     */
    @Override // p140r6.InterfaceC1822m
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long mo4173u() throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p140r6.C1820k.mo4173u():long");
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: v */
    public final String mo4174v(long j7) throws EOFException {
        if (j7 < 0) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("limit < 0: ", j7).toString());
        }
        long j8 = j7 != Long.MAX_VALUE ? j7 + 1 : Long.MAX_VALUE;
        long jM4164l = m4164l((byte) 10, 0L, j8);
        if (jM4164l != -1) {
            return AbstractC1849a.m4205b(this, jM4164l);
        }
        if (j8 < this.f7723d && m4161i(j8 - 1) == 13 && m4161i(j8) == 10) {
            return AbstractC1849a.m4205b(this, j8);
        }
        C1820k c1820k = new C1820k();
        m4157e(0L, c1820k, Math.min(32, this.f7723d));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f7723d, j7) + " content=" + c1820k.mo4160h(c1820k.f7723d).mo4121d() + (char) 8230);
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: w */
    public final void mo4175w(C1820k c1820k, long j7) throws EOFException {
        AbstractC2326h.m5099e("sink", c1820k);
        long j8 = this.f7723d;
        if (j8 >= j7) {
            c1820k.write(this, j7);
        } else {
            c1820k.write(this, j8);
            throw new EOFException();
        }
    }

    @Override // p140r6.InterfaceC1821l
    public final /* bridge */ /* synthetic */ InterfaceC1821l write(byte[] bArr) {
        m5259write(bArr);
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    public final /* bridge */ /* synthetic */ InterfaceC1821l writeByte(int i7) {
        m4143K(i7);
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    public final /* bridge */ /* synthetic */ InterfaceC1821l writeInt(int i7) {
        m4146N(i7);
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    public final /* bridge */ /* synthetic */ InterfaceC1821l writeShort(int i7) {
        m4148P(i7);
        return this;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: x */
    public final boolean mo4176x(long j7, C1823n c1823n) {
        AbstractC2326h.m5099e("bytes", c1823n);
        int iMo4120c = c1823n.mo4120c();
        if (j7 >= 0 && iMo4120c >= 0 && this.f7723d - j7 >= iMo4120c && c1823n.mo4120c() >= iMo4120c) {
            for (int i7 = 0; i7 < iMo4120c; i7++) {
                if (m4161i(i7 + j7) == c1823n.mo4123f(i7)) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: y */
    public final String m4177y(long j7, Charset charset) throws EOFException {
        AbstractC2326h.m5099e("charset", charset);
        if (j7 < 0 || j7 > 2147483647L) {
            throw new IllegalArgumentException(AbstractC0068h.m149i("byteCount: ", j7).toString());
        }
        if (this.f7723d < j7) {
            throw new EOFException();
        }
        if (j7 == 0) {
            return HttpUrl.FRAGMENT_ENCODE_SET;
        }
        C1835z c1835z = this.f7722c;
        AbstractC2326h.m5096b(c1835z);
        int i7 = c1835z.f7757b;
        if (i7 + j7 > c1835z.f7758c) {
            return new String(m4169q(j7), charset);
        }
        int i8 = (int) j7;
        String str = new String(c1835z.f7756a, i7, i8, charset);
        int i9 = c1835z.f7757b + i8;
        c1835z.f7757b = i9;
        this.f7723d -= j7;
        if (i9 == c1835z.f7758c) {
            this.f7722c = c1835z.m4186a();
            AbstractC1803a0.m4107a(c1835z);
        }
        return str;
    }

    @Override // p140r6.InterfaceC1822m
    /* renamed from: z */
    public final void mo4178z(long j7) throws EOFException {
        if (this.f7723d < j7) {
            throw new EOFException();
        }
    }

    @Override // p140r6.InterfaceC1821l
    public final /* bridge */ /* synthetic */ InterfaceC1821l write(byte[] bArr, int i7, int i8) {
        m5260write(bArr, i7, i8);
        return this;
    }

    @Override // p140r6.InterfaceC1807c0
    public final void write(C1820k c1820k, long j7) {
        C1835z c1835zM4108b;
        AbstractC2326h.m5099e("source", c1820k);
        if (c1820k != this) {
            AbstractC1804b.m4113e(c1820k.f7723d, 0L, j7);
            while (j7 > 0) {
                C1835z c1835z = c1820k.f7722c;
                AbstractC2326h.m5096b(c1835z);
                int i7 = c1835z.f7758c;
                C1835z c1835z2 = c1820k.f7722c;
                AbstractC2326h.m5096b(c1835z2);
                long j8 = i7 - c1835z2.f7757b;
                int i8 = 0;
                if (j7 < j8) {
                    C1835z c1835z3 = this.f7722c;
                    C1835z c1835z4 = c1835z3 != null ? c1835z3.f7762g : null;
                    if (c1835z4 != null && c1835z4.f7760e) {
                        if ((c1835z4.f7758c + j7) - (c1835z4.f7759d ? 0 : c1835z4.f7757b) <= 8192) {
                            C1835z c1835z5 = c1820k.f7722c;
                            AbstractC2326h.m5096b(c1835z5);
                            c1835z5.m4189d(c1835z4, (int) j7);
                            c1820k.f7723d -= j7;
                            this.f7723d += j7;
                            return;
                        }
                    }
                    C1835z c1835z6 = c1820k.f7722c;
                    AbstractC2326h.m5096b(c1835z6);
                    int i9 = (int) j7;
                    if (i9 > 0 && i9 <= c1835z6.f7758c - c1835z6.f7757b) {
                        if (i9 >= 1024) {
                            c1835zM4108b = c1835z6.m4188c();
                        } else {
                            c1835zM4108b = AbstractC1803a0.m4108b();
                            byte[] bArr = c1835z6.f7756a;
                            byte[] bArr2 = c1835zM4108b.f7756a;
                            int i10 = c1835z6.f7757b;
                            AbstractC1444j.m3471W(0, i10, i10 + i9, bArr, bArr2);
                        }
                        c1835zM4108b.f7758c = c1835zM4108b.f7757b + i9;
                        c1835z6.f7757b += i9;
                        C1835z c1835z7 = c1835z6.f7762g;
                        AbstractC2326h.m5096b(c1835z7);
                        c1835z7.m4187b(c1835zM4108b);
                        c1820k.f7722c = c1835zM4108b;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range");
                    }
                }
                C1835z c1835z8 = c1820k.f7722c;
                AbstractC2326h.m5096b(c1835z8);
                long j9 = c1835z8.f7758c - c1835z8.f7757b;
                c1820k.f7722c = c1835z8.m4186a();
                C1835z c1835z9 = this.f7722c;
                if (c1835z9 == null) {
                    this.f7722c = c1835z8;
                    c1835z8.f7762g = c1835z8;
                    c1835z8.f7761f = c1835z8;
                } else {
                    C1835z c1835z10 = c1835z9.f7762g;
                    AbstractC2326h.m5096b(c1835z10);
                    c1835z10.m4187b(c1835z8);
                    C1835z c1835z11 = c1835z8.f7762g;
                    if (c1835z11 != c1835z8) {
                        AbstractC2326h.m5096b(c1835z11);
                        if (c1835z11.f7760e) {
                            int i11 = c1835z8.f7758c - c1835z8.f7757b;
                            C1835z c1835z12 = c1835z8.f7762g;
                            AbstractC2326h.m5096b(c1835z12);
                            int i12 = 8192 - c1835z12.f7758c;
                            C1835z c1835z13 = c1835z8.f7762g;
                            AbstractC2326h.m5096b(c1835z13);
                            if (!c1835z13.f7759d) {
                                C1835z c1835z14 = c1835z8.f7762g;
                                AbstractC2326h.m5096b(c1835z14);
                                i8 = c1835z14.f7757b;
                            }
                            if (i11 <= i12 + i8) {
                                C1835z c1835z15 = c1835z8.f7762g;
                                AbstractC2326h.m5096b(c1835z15);
                                c1835z8.m4189d(c1835z15, i11);
                                c1835z8.m4186a();
                                AbstractC1803a0.m4107a(c1835z8);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact");
                    }
                }
                c1820k.f7723d -= j9;
                this.f7723d += j9;
                j7 -= j9;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        AbstractC2326h.m5099e("sink", byteBuffer);
        C1835z c1835z = this.f7722c;
        if (c1835z == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c1835z.f7758c - c1835z.f7757b);
        byteBuffer.put(c1835z.f7756a, c1835z.f7757b, iMin);
        int i7 = c1835z.f7757b + iMin;
        c1835z.f7757b = i7;
        this.f7723d -= iMin;
        if (i7 == c1835z.f7758c) {
            this.f7722c = c1835z.m4186a();
            AbstractC1803a0.m4107a(c1835z);
        }
        return iMin;
    }

    public final int read(byte[] bArr, int i7, int i8) {
        AbstractC2326h.m5099e("sink", bArr);
        AbstractC1804b.m4113e(bArr.length, i7, i8);
        C1835z c1835z = this.f7722c;
        if (c1835z == null) {
            return -1;
        }
        int iMin = Math.min(i8, c1835z.f7758c - c1835z.f7757b);
        byte[] bArr2 = c1835z.f7756a;
        int i9 = c1835z.f7757b;
        AbstractC1444j.m3471W(i7, i9, i9 + iMin, bArr2, bArr);
        int i10 = c1835z.f7757b + iMin;
        c1835z.f7757b = i10;
        this.f7723d -= iMin;
        if (i10 == c1835z.f7758c) {
            this.f7722c = c1835z.m4186a();
            AbstractC1803a0.m4107a(c1835z);
        }
        return iMin;
    }

    @Override // p140r6.InterfaceC1822m, p140r6.InterfaceC1821l
    /* renamed from: a */
    public final C1820k mo4153a() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p140r6.InterfaceC1807c0
    public final void close() {
    }

    @Override // p140r6.InterfaceC1821l, p140r6.InterfaceC1807c0, java.io.Flushable
    public final void flush() {
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: j */
    public final InterfaceC1821l mo4162j() {
        return this;
    }

    @Override // p140r6.InterfaceC1821l
    /* renamed from: t */
    public final InterfaceC1821l mo4172t() {
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        AbstractC2326h.m5099e("source", byteBuffer);
        int iRemaining = byteBuffer.remaining();
        int i7 = iRemaining;
        while (i7 > 0) {
            C1835z c1835zM4141I = m4141I(1);
            int iMin = Math.min(i7, 8192 - c1835zM4141I.f7758c);
            byteBuffer.get(c1835zM4141I.f7756a, c1835zM4141I.f7758c, iMin);
            i7 -= iMin;
            c1835zM4141I.f7758c += iMin;
        }
        this.f7723d += iRemaining;
        return iRemaining;
    }

    /* renamed from: write, reason: collision with other method in class */
    public final void m5259write(byte[] bArr) {
        AbstractC2326h.m5099e("source", bArr);
        m5260write(bArr, 0, bArr.length);
    }

    /* renamed from: write, reason: collision with other method in class */
    public final void m5260write(byte[] bArr, int i7, int i8) {
        AbstractC2326h.m5099e("source", bArr);
        long j7 = i8;
        AbstractC1804b.m4113e(bArr.length, i7, j7);
        int i9 = i8 + i7;
        while (i7 < i9) {
            C1835z c1835zM4141I = m4141I(1);
            int iMin = Math.min(i9 - i7, 8192 - c1835zM4141I.f7758c);
            int i10 = i7 + iMin;
            AbstractC1444j.m3471W(c1835zM4141I.f7758c, i7, i10, bArr, c1835zM4141I.f7756a);
            c1835zM4141I.f7758c += iMin;
            i7 = i10;
        }
        this.f7723d += j7;
    }
}

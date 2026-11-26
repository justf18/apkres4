package p140r6;

import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import p063h6.AbstractC0967a;
import p063h6.AbstractC0978l;
import p101m5.AbstractC1445k;
import p147s6.AbstractC1850b;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: r6.n */
/* loaded from: classes.dex */
public class C1823n implements Serializable, Comparable {

    /* renamed from: f */
    public static final C1823n f7724f = new C1823n(new byte[0]);

    /* renamed from: c */
    public final byte[] f7725c;

    /* renamed from: d */
    public transient int f7726d;

    /* renamed from: e */
    public transient String f7727e;

    public C1823n(byte[] bArr) {
        AbstractC2326h.m5099e("data", bArr);
        this.f7725c = bArr;
    }

    /* renamed from: a */
    public String mo4118a() {
        byte[] bArr = AbstractC1802a.f7699a;
        byte[] bArr2 = this.f7725c;
        AbstractC2326h.m5099e("<this>", bArr2);
        AbstractC2326h.m5099e("map", bArr);
        byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
        int length = bArr2.length - (bArr2.length % 3);
        int i7 = 0;
        int i8 = 0;
        while (i7 < length) {
            byte b6 = bArr2[i7];
            int i9 = i7 + 2;
            byte b7 = bArr2[i7 + 1];
            i7 += 3;
            byte b8 = bArr2[i9];
            bArr3[i8] = bArr[(b6 & 255) >> 2];
            bArr3[i8 + 1] = bArr[((b6 & 3) << 4) | ((b7 & 255) >> 4)];
            int i10 = i8 + 3;
            bArr3[i8 + 2] = bArr[((b7 & 15) << 2) | ((b8 & 255) >> 6)];
            i8 += 4;
            bArr3[i10] = bArr[b8 & 63];
        }
        int length2 = bArr2.length - length;
        if (length2 == 1) {
            byte b9 = bArr2[i7];
            bArr3[i8] = bArr[(b9 & 255) >> 2];
            bArr3[i8 + 1] = bArr[(b9 & 3) << 4];
            bArr3[i8 + 2] = 61;
            bArr3[i8 + 3] = 61;
        } else if (length2 == 2) {
            int i11 = i7 + 1;
            byte b10 = bArr2[i7];
            byte b11 = bArr2[i11];
            bArr3[i8] = bArr[(b10 & 255) >> 2];
            bArr3[i8 + 1] = bArr[((b10 & 3) << 4) | ((b11 & 255) >> 4)];
            bArr3[i8 + 2] = bArr[(b11 & 15) << 2];
            bArr3[i8 + 3] = 61;
        }
        return new String(bArr3, AbstractC0967a.f5515a);
    }

    /* renamed from: b */
    public C1823n mo4119b(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        messageDigest.update(this.f7725c, 0, mo4120c());
        byte[] bArrDigest = messageDigest.digest();
        AbstractC2326h.m5096b(bArrDigest);
        return new C1823n(bArrDigest);
    }

    /* renamed from: c */
    public int mo4120c() {
        return this.f7725c.length;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        C1823n c1823n = (C1823n) obj;
        AbstractC2326h.m5099e("other", c1823n);
        int iMo4120c = mo4120c();
        int iMo4120c2 = c1823n.mo4120c();
        int iMin = Math.min(iMo4120c, iMo4120c2);
        for (int i7 = 0; i7 < iMin; i7++) {
            int iMo4123f = mo4123f(i7) & 255;
            int iMo4123f2 = c1823n.mo4123f(i7) & 255;
            if (iMo4123f != iMo4123f2) {
                return iMo4123f < iMo4123f2 ? -1 : 1;
            }
        }
        if (iMo4120c == iMo4120c2) {
            return 0;
        }
        return iMo4120c < iMo4120c2 ? -1 : 1;
    }

    /* renamed from: d */
    public String mo4121d() {
        byte[] bArr = this.f7725c;
        char[] cArr = new char[bArr.length * 2];
        int i7 = 0;
        for (byte b6 : bArr) {
            int i8 = i7 + 1;
            char[] cArr2 = AbstractC1850b.f7782a;
            cArr[i7] = cArr2[(b6 >> 4) & 15];
            i7 += 2;
            cArr[i8] = cArr2[b6 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: e */
    public byte[] mo4122e() {
        return this.f7725c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C1823n) {
            C1823n c1823n = (C1823n) obj;
            int iMo4120c = c1823n.mo4120c();
            byte[] bArr = this.f7725c;
            if (iMo4120c == bArr.length && c1823n.mo4124g(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public byte mo4123f(int i7) {
        return this.f7725c[i7];
    }

    /* renamed from: g */
    public boolean mo4124g(int i7, byte[] bArr, int i8, int i9) {
        AbstractC2326h.m5099e("other", bArr);
        if (i7 < 0) {
            return false;
        }
        byte[] bArr2 = this.f7725c;
        return i7 <= bArr2.length - i9 && i8 >= 0 && i8 <= bArr.length - i9 && AbstractC1804b.m4109a(i7, i8, i9, bArr2, bArr);
    }

    /* renamed from: h */
    public boolean mo4125h(C1823n c1823n, int i7) {
        AbstractC2326h.m5099e("other", c1823n);
        return c1823n.mo4124g(0, this.f7725c, 0, i7);
    }

    public int hashCode() {
        int i7 = this.f7726d;
        if (i7 != 0) {
            return i7;
        }
        int iHashCode = Arrays.hashCode(this.f7725c);
        this.f7726d = iHashCode;
        return iHashCode;
    }

    /* renamed from: i */
    public C1823n mo4126i() {
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f7725c;
            if (i7 >= bArr.length) {
                return this;
            }
            byte b6 = bArr[i7];
            if (b6 >= 65 && b6 <= 90) {
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                AbstractC2326h.m5098d("copyOf(this, size)", bArrCopyOf);
                bArrCopyOf[i7] = (byte) (b6 + 32);
                for (int i8 = i7 + 1; i8 < bArrCopyOf.length; i8++) {
                    byte b7 = bArrCopyOf[i8];
                    if (b7 >= 65 && b7 <= 90) {
                        bArrCopyOf[i8] = (byte) (b7 + 32);
                    }
                }
                return new C1823n(bArrCopyOf);
            }
            i7++;
        }
    }

    /* renamed from: j */
    public final String m4179j() {
        String str = this.f7727e;
        if (str != null) {
            return str;
        }
        byte[] bArrMo4122e = mo4122e();
        AbstractC2326h.m5099e("<this>", bArrMo4122e);
        String str2 = new String(bArrMo4122e, AbstractC0967a.f5515a);
        this.f7727e = str2;
        return str2;
    }

    /* renamed from: k */
    public void mo4127k(int i7, C1820k c1820k) {
        c1820k.m5260write(this.f7725c, 0, i7);
    }

    public String toString() {
        C1823n c1823n;
        byte b6;
        int i7;
        byte[] bArr = this.f7725c;
        if (bArr.length == 0) {
            return "[size=0]";
        }
        int length = bArr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        loop0: while (true) {
            if (i8 >= length) {
                break;
            }
            byte b7 = bArr[i8];
            if (b7 >= 0) {
                int i11 = i10 + 1;
                if (i10 == 64) {
                    break;
                }
                if ((b7 != 10 && b7 != 13 && ((b7 >= 0 && b7 < 32) || (127 <= b7 && b7 < 160))) || b7 == 65533) {
                    break;
                }
                i9 += b7 < 65536 ? 1 : 2;
                i8++;
                while (true) {
                    i10 = i11;
                    if (i8 < length && (b6 = bArr[i8]) >= 0) {
                        i8++;
                        i11 = i10 + 1;
                        if (i10 == 64) {
                            break loop0;
                        }
                        if ((b6 != 10 && b6 != 13 && ((b6 >= 0 && b6 < 32) || (127 <= b6 && b6 < 160))) || b6 == 65533) {
                            break loop0;
                        }
                        i9 += b6 < 65536 ? 1 : 2;
                    } else {
                        break;
                    }
                }
            } else if ((b7 >> 5) == -2) {
                int i12 = i8 + 1;
                if (length > i12) {
                    byte b8 = bArr[i12];
                    if ((b8 & 192) == 128) {
                        int i13 = (b8 ^ 3968) ^ (b7 << 6);
                        if (i13 >= 128) {
                            i7 = i10 + 1;
                            if (i10 == 64) {
                                break;
                            }
                            if ((i13 != 10 && i13 != 13 && ((i13 >= 0 && i13 < 32) || (127 <= i13 && i13 < 160))) || i13 == 65533) {
                                break;
                            }
                            i9 += i13 < 65536 ? 1 : 2;
                            i8 += 2;
                            i10 = i7;
                        } else if (i10 != 64) {
                            break;
                        }
                    } else if (i10 != 64) {
                        break;
                    }
                } else if (i10 != 64) {
                    break;
                }
            } else if ((b7 >> 4) == -2) {
                int i14 = i8 + 2;
                if (length > i14) {
                    byte b9 = bArr[i8 + 1];
                    if ((b9 & 192) == 128) {
                        byte b10 = bArr[i14];
                        if ((b10 & 192) == 128) {
                            int i15 = ((b10 ^ (-123008)) ^ (b9 << 6)) ^ (b7 << 12);
                            if (i15 < 2048) {
                                if (i10 != 64) {
                                    break;
                                }
                            } else if (55296 > i15 || i15 >= 57344) {
                                i7 = i10 + 1;
                                if (i10 == 64) {
                                    break;
                                }
                                if ((i15 != 10 && i15 != 13 && ((i15 >= 0 && i15 < 32) || (127 <= i15 && i15 < 160))) || i15 == 65533) {
                                    break;
                                }
                                i9 += i15 < 65536 ? 1 : 2;
                                i8 += 3;
                                i10 = i7;
                            } else if (i10 != 64) {
                                break;
                            }
                        } else if (i10 != 64) {
                            break;
                        }
                    } else if (i10 != 64) {
                        break;
                    }
                } else if (i10 != 64) {
                    break;
                }
            } else if ((b7 >> 3) == -2) {
                int i16 = i8 + 3;
                if (length > i16) {
                    byte b11 = bArr[i8 + 1];
                    if ((b11 & 192) == 128) {
                        byte b12 = bArr[i8 + 2];
                        if ((b12 & 192) == 128) {
                            byte b13 = bArr[i16];
                            if ((b13 & 192) == 128) {
                                int i17 = (((b13 ^ 3678080) ^ (b12 << 6)) ^ (b11 << 12)) ^ (b7 << 18);
                                if (i17 > 1114111) {
                                    if (i10 != 64) {
                                        break;
                                    }
                                } else if (55296 > i17 || i17 >= 57344) {
                                    if (i17 >= 65536) {
                                        i7 = i10 + 1;
                                        if (i10 == 64) {
                                            break;
                                        }
                                        if ((i17 != 10 && i17 != 13 && ((i17 >= 0 && i17 < 32) || (127 <= i17 && i17 < 160))) || i17 == 65533) {
                                            break;
                                        }
                                        i9 += i17 < 65536 ? 1 : 2;
                                        i8 += 4;
                                        i10 = i7;
                                    } else if (i10 != 64) {
                                        break;
                                    }
                                } else if (i10 != 64) {
                                    break;
                                }
                            } else if (i10 != 64) {
                                break;
                            }
                        } else if (i10 != 64) {
                            break;
                        }
                    } else if (i10 != 64) {
                        break;
                    }
                } else if (i10 != 64) {
                    break;
                }
            } else if (i10 != 64) {
                break;
            }
        }
        i9 = -1;
        if (i9 != -1) {
            String strM4179j = m4179j();
            String strSubstring = strM4179j.substring(0, i9);
            AbstractC2326h.m5098d("this as java.lang.String…ing(startIndex, endIndex)", strSubstring);
            String strM2729r0 = AbstractC0978l.m2729r0(AbstractC0978l.m2729r0(AbstractC0978l.m2729r0(strSubstring, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
            if (i9 < strM4179j.length()) {
                return AbstractC2233g0.m4896c(new StringBuilder("[size="), bArr.length, " text=", strM2729r0, "…]");
            }
            return "[text=" + strM2729r0 + ']';
        }
        if (bArr.length <= 64) {
            return "[hex=" + mo4121d() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(bArr.length);
        sb.append(" hex=");
        if (64 > bArr.length) {
            throw new IllegalArgumentException(("endIndex > length(" + bArr.length + ')').toString());
        }
        if (64 == bArr.length) {
            c1823n = this;
        } else {
            AbstractC1445k.m3517p(64, bArr.length);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 64);
            AbstractC2326h.m5098d("copyOfRange(...)", bArrCopyOfRange);
            c1823n = new C1823n(bArrCopyOfRange);
        }
        sb.append(c1823n.mo4121d());
        sb.append("…]");
        return sb.toString();
    }
}

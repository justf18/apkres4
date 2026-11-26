package p025d0;

import java.util.Arrays;
import p000a.AbstractC0000a;
import p039e6.C0756b;
import p041f0.C0799a;
import p041f0.C0800b;
import p049g0.C0840d;
import p101m5.AbstractC1444j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.n */
/* loaded from: classes.dex */
public final class C0684n {

    /* renamed from: e */
    public static final C0684n f4318e = new C0684n(0, 0, new Object[0], null);

    /* renamed from: a */
    public int f4319a;

    /* renamed from: b */
    public int f4320b;

    /* renamed from: c */
    public final C0800b f4321c;

    /* renamed from: d */
    public Object[] f4322d;

    public C0684n(int i7, int i8, Object[] objArr, C0800b c0800b) {
        this.f4319a = i7;
        this.f4320b = i8;
        this.f4321c = c0800b;
        this.f4322d = objArr;
    }

    /* renamed from: j */
    public static C0684n m2195j(int i7, Object obj, Object obj2, int i8, Object obj3, Object obj4, int i9, C0800b c0800b) {
        if (i9 > 30) {
            return new C0684n(0, 0, new Object[]{obj, obj2, obj3, obj4}, c0800b);
        }
        int iM7Q = AbstractC0000a.m7Q(i7, i9);
        int iM7Q2 = AbstractC0000a.m7Q(i8, i9);
        if (iM7Q != iM7Q2) {
            return new C0684n((1 << iM7Q) | (1 << iM7Q2), 0, iM7Q < iM7Q2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c0800b);
        }
        return new C0684n(0, 1 << iM7Q, new Object[]{m2195j(i7, obj, obj2, i8, obj3, obj4, i9 + 5, c0800b)}, c0800b);
    }

    /* renamed from: a */
    public final Object[] m2196a(int i7, int i8, int i9, Object obj, Object obj2, int i10, C0800b c0800b) {
        Object obj3 = this.f4322d[i7];
        C0684n c0684nM2195j = m2195j(obj3 != null ? obj3.hashCode() : 0, obj3, m2218x(i7), i9, obj, obj2, i10 + 5, c0800b);
        int iM2214t = m2214t(i8);
        int i11 = iM2214t + 1;
        Object[] objArr = this.f4322d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC1444j.m3475a0(objArr, objArr2, 0, i7, 6);
        AbstractC1444j.m3473Y(objArr, objArr2, i7, i7 + 2, i11);
        objArr2[iM2214t - 1] = c0684nM2195j;
        AbstractC1444j.m3473Y(objArr, objArr2, iM2214t, i11, objArr.length);
        return objArr2;
    }

    /* renamed from: b */
    public final int m2197b() {
        if (this.f4320b == 0) {
            return this.f4322d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f4319a);
        int length = this.f4322d.length;
        for (int i7 = iBitCount * 2; i7 < length; i7++) {
            iBitCount += m2213s(i7).m2197b();
        }
        return iBitCount;
    }

    /* renamed from: c */
    public final boolean m2198c(Object obj) {
        C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, this.f4322d.length), 2);
        int i7 = c0756bM37t0.f4817c;
        int i8 = c0756bM37t0.f4818d;
        int i9 = c0756bM37t0.f4819e;
        if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
            while (!AbstractC2326h.m5095a(obj, this.f4322d[i7])) {
                if (i7 != i8) {
                    i7 += i9;
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m2199d(int i7, int i8, Object obj) {
        int iM7Q = 1 << AbstractC0000a.m7Q(i7, i8);
        if (m2203h(iM7Q)) {
            return AbstractC2326h.m5095a(obj, this.f4322d[m2201f(iM7Q)]);
        }
        if (!m2204i(iM7Q)) {
            return false;
        }
        C0684n c0684nM2213s = m2213s(m2214t(iM7Q));
        return i8 == 30 ? c0684nM2213s.m2198c(obj) : c0684nM2213s.m2199d(i7, i8 + 5, obj);
    }

    /* renamed from: e */
    public final boolean m2200e(C0684n c0684n) {
        if (this == c0684n) {
            return true;
        }
        if (this.f4320b == c0684n.f4320b && this.f4319a == c0684n.f4319a) {
            int length = this.f4322d.length;
            for (int i7 = 0; i7 < length; i7++) {
                if (this.f4322d[i7] == c0684n.f4322d[i7]) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: f */
    public final int m2201f(int i7) {
        return Integer.bitCount((i7 - 1) & this.f4319a) * 2;
    }

    /* renamed from: g */
    public final Object m2202g(int i7, int i8, Object obj) {
        int iM7Q = 1 << AbstractC0000a.m7Q(i7, i8);
        if (m2203h(iM7Q)) {
            int iM2201f = m2201f(iM7Q);
            if (AbstractC2326h.m5095a(obj, this.f4322d[iM2201f])) {
                return m2218x(iM2201f);
            }
            return null;
        }
        if (!m2204i(iM7Q)) {
            return null;
        }
        C0684n c0684nM2213s = m2213s(m2214t(iM7Q));
        if (i8 != 30) {
            return c0684nM2213s.m2202g(i7, i8 + 5, obj);
        }
        C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, c0684nM2213s.f4322d.length), 2);
        int i9 = c0756bM37t0.f4817c;
        int i10 = c0756bM37t0.f4818d;
        int i11 = c0756bM37t0.f4819e;
        if ((i11 <= 0 || i9 > i10) && (i11 >= 0 || i10 > i9)) {
            return null;
        }
        while (!AbstractC2326h.m5095a(obj, c0684nM2213s.f4322d[i9])) {
            if (i9 == i10) {
                return null;
            }
            i9 += i11;
        }
        return c0684nM2213s.m2218x(i9);
    }

    /* renamed from: h */
    public final boolean m2203h(int i7) {
        return (i7 & this.f4319a) != 0;
    }

    /* renamed from: i */
    public final boolean m2204i(int i7) {
        return (i7 & this.f4320b) != 0;
    }

    /* renamed from: k */
    public final C0684n m2205k(int i7, C0840d c0840d) {
        c0840d.m2526e(c0840d.f5204g - 1);
        c0840d.f5202e = m2218x(i7);
        Object[] objArr = this.f4322d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f4321c != c0840d.f5200c) {
            return new C0684n(0, 0, AbstractC0000a.m15f(objArr, i7), c0840d.f5200c);
        }
        this.f4322d = AbstractC0000a.m15f(objArr, i7);
        return this;
    }

    /* renamed from: l */
    public final C0684n m2206l(int i7, Object obj, Object obj2, int i8, C0840d c0840d) {
        C0840d c0840d2;
        C0684n c0684nM2206l;
        int iM7Q = 1 << AbstractC0000a.m7Q(i7, i8);
        boolean zM2203h = m2203h(iM7Q);
        C0800b c0800b = this.f4321c;
        if (zM2203h) {
            int iM2201f = m2201f(iM7Q);
            if (!AbstractC2326h.m5095a(obj, this.f4322d[iM2201f])) {
                c0840d.m2526e(c0840d.f5204g + 1);
                C0800b c0800b2 = c0840d.f5200c;
                if (c0800b != c0800b2) {
                    return new C0684n(this.f4319a ^ iM7Q, this.f4320b | iM7Q, m2196a(iM2201f, iM7Q, i7, obj, obj2, i8, c0800b2), c0800b2);
                }
                this.f4322d = m2196a(iM2201f, iM7Q, i7, obj, obj2, i8, c0800b2);
                this.f4319a ^= iM7Q;
                this.f4320b |= iM7Q;
                return this;
            }
            c0840d.f5202e = m2218x(iM2201f);
            if (m2218x(iM2201f) == obj2) {
                return this;
            }
            if (c0800b == c0840d.f5200c) {
                this.f4322d[iM2201f + 1] = obj2;
                return this;
            }
            c0840d.f5203f++;
            Object[] objArr = this.f4322d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            AbstractC2326h.m5098d("copyOf(this, size)", objArrCopyOf);
            objArrCopyOf[iM2201f + 1] = obj2;
            return new C0684n(this.f4319a, this.f4320b, objArrCopyOf, c0840d.f5200c);
        }
        if (!m2204i(iM7Q)) {
            c0840d.m2526e(c0840d.f5204g + 1);
            C0800b c0800b3 = c0840d.f5200c;
            int iM2201f2 = m2201f(iM7Q);
            if (c0800b != c0800b3) {
                return new C0684n(this.f4319a | iM7Q, this.f4320b, AbstractC0000a.m14e(this.f4322d, iM2201f2, obj, obj2), c0800b3);
            }
            this.f4322d = AbstractC0000a.m14e(this.f4322d, iM2201f2, obj, obj2);
            this.f4319a |= iM7Q;
            return this;
        }
        int iM2214t = m2214t(iM7Q);
        C0684n c0684nM2213s = m2213s(iM2214t);
        if (i8 == 30) {
            C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, c0684nM2213s.f4322d.length), 2);
            int i9 = c0756bM37t0.f4817c;
            int i10 = c0756bM37t0.f4818d;
            int i11 = c0756bM37t0.f4819e;
            if ((i11 <= 0 || i9 > i10) && (i11 >= 0 || i10 > i9)) {
                c0840d.m2526e(c0840d.f5204g + 1);
                c0684nM2206l = new C0684n(0, 0, AbstractC0000a.m14e(c0684nM2213s.f4322d, 0, obj, obj2), c0840d.f5200c);
                c0840d2 = c0840d;
            } else {
                while (!AbstractC2326h.m5095a(obj, c0684nM2213s.f4322d[i9])) {
                    if (i9 == i10) {
                        c0840d.m2526e(c0840d.f5204g + 1);
                        c0684nM2206l = new C0684n(0, 0, AbstractC0000a.m14e(c0684nM2213s.f4322d, 0, obj, obj2), c0840d.f5200c);
                        break;
                    }
                    i9 += i11;
                }
                c0840d.f5202e = c0684nM2213s.m2218x(i9);
                if (c0684nM2213s.f4321c == c0840d.f5200c) {
                    c0684nM2213s.f4322d[i9 + 1] = obj2;
                    c0684nM2206l = c0684nM2213s;
                } else {
                    c0840d.f5203f++;
                    Object[] objArr2 = c0684nM2213s.f4322d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    AbstractC2326h.m5098d("copyOf(this, size)", objArrCopyOf2);
                    objArrCopyOf2[i9 + 1] = obj2;
                    c0684nM2206l = new C0684n(0, 0, objArrCopyOf2, c0840d.f5200c);
                }
                c0840d2 = c0840d;
            }
        } else {
            c0840d2 = c0840d;
            c0684nM2206l = c0684nM2213s.m2206l(i7, obj, obj2, i8 + 5, c0840d2);
        }
        return c0684nM2213s == c0684nM2206l ? this : m2212r(iM2214t, c0684nM2206l, c0840d2.f5200c);
    }

    /* renamed from: m */
    public final C0684n m2207m(C0684n c0684n, int i7, C0799a c0799a, C0840d c0840d) {
        Object[] objArr;
        C0684n c0684nM2195j;
        if (this == c0684n) {
            c0799a.f5051a += m2197b();
            return this;
        }
        int i8 = 0;
        if (i7 > 30) {
            C0800b c0800b = c0840d.f5200c;
            int i9 = c0684n.f4320b;
            Object[] objArr2 = this.f4322d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + c0684n.f4322d.length);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            int length = this.f4322d.length;
            C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, c0684n.f4322d.length), 2);
            int i10 = c0756bM37t0.f4817c;
            int i11 = c0756bM37t0.f4818d;
            int i12 = c0756bM37t0.f4819e;
            if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                while (true) {
                    if (m2198c(c0684n.f4322d[i10])) {
                        c0799a.f5051a++;
                    } else {
                        Object[] objArr3 = c0684n.f4322d;
                        objArrCopyOf[length] = objArr3[i10];
                        objArrCopyOf[length + 1] = objArr3[i10 + 1];
                        length += 2;
                    }
                    if (i10 == i11) {
                        break;
                    }
                    i10 += i12;
                }
            }
            if (length != this.f4322d.length) {
                if (length == c0684n.f4322d.length) {
                    return c0684n;
                }
                if (length == objArrCopyOf.length) {
                    return new C0684n(0, 0, objArrCopyOf, c0800b);
                }
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
                AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf2);
                return new C0684n(0, 0, objArrCopyOf2, c0800b);
            }
        } else {
            int i13 = this.f4320b | c0684n.f4320b;
            int i14 = this.f4319a;
            int i15 = c0684n.f4319a;
            int i16 = (i14 ^ i15) & (~i13);
            int i17 = i14 & i15;
            int i18 = i16;
            while (i17 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i17);
                if (AbstractC2326h.m5095a(this.f4322d[m2201f(iLowestOneBit)], c0684n.f4322d[c0684n.m2201f(iLowestOneBit)])) {
                    i18 |= iLowestOneBit;
                } else {
                    i13 |= iLowestOneBit;
                }
                i17 ^= iLowestOneBit;
            }
            if ((i13 & i18) != 0) {
                throw new IllegalStateException("Check failed.");
            }
            C0684n c0684n2 = (AbstractC2326h.m5095a(this.f4321c, c0840d.f5200c) && this.f4319a == i18 && this.f4320b == i13) ? this : new C0684n(i18, i13, new Object[Integer.bitCount(i13) + (Integer.bitCount(i18) * 2)], null);
            int i19 = i13;
            int i20 = 0;
            while (i19 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i19);
                Object[] objArr4 = c0684n2.f4322d;
                int length2 = (objArr4.length - 1) - i20;
                if (m2204i(iLowestOneBit2)) {
                    c0684nM2195j = m2213s(m2214t(iLowestOneBit2));
                    if (c0684n.m2204i(iLowestOneBit2)) {
                        c0684nM2195j = c0684nM2195j.m2207m(c0684n.m2213s(c0684n.m2214t(iLowestOneBit2)), i7 + 5, c0799a, c0840d);
                        objArr = objArr4;
                    } else if (c0684n.m2203h(iLowestOneBit2)) {
                        int iM2201f = c0684n.m2201f(iLowestOneBit2);
                        Object obj = c0684n.f4322d[iM2201f];
                        Object objM2218x = c0684n.m2218x(iM2201f);
                        int i21 = c0840d.f5204g;
                        objArr = objArr4;
                        c0684nM2195j = c0684nM2195j.m2206l(obj != null ? obj.hashCode() : i8, obj, objM2218x, i7 + 5, c0840d);
                        if (c0840d.f5204g == i21) {
                            c0799a.f5051a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (c0684n.m2204i(iLowestOneBit2)) {
                        C0684n c0684nM2213s = c0684n.m2213s(c0684n.m2214t(iLowestOneBit2));
                        if (m2203h(iLowestOneBit2)) {
                            int iM2201f2 = m2201f(iLowestOneBit2);
                            Object obj2 = this.f4322d[iM2201f2];
                            int i22 = i7 + 5;
                            if (c0684nM2213s.m2199d(obj2 != null ? obj2.hashCode() : 0, i22, obj2)) {
                                c0799a.f5051a++;
                                c0684nM2195j = c0684nM2213s;
                            } else {
                                c0684nM2195j = c0684nM2213s.m2206l(obj2 != null ? obj2.hashCode() : 0, obj2, m2218x(iM2201f2), i22, c0840d);
                            }
                        } else {
                            c0684nM2195j = c0684nM2213s;
                        }
                    } else {
                        int iM2201f3 = m2201f(iLowestOneBit2);
                        Object obj3 = this.f4322d[iM2201f3];
                        Object objM2218x2 = m2218x(iM2201f3);
                        int iM2201f4 = c0684n.m2201f(iLowestOneBit2);
                        Object obj4 = c0684n.f4322d[iM2201f4];
                        c0684nM2195j = m2195j(obj3 != null ? obj3.hashCode() : 0, obj3, objM2218x2, obj4 != null ? obj4.hashCode() : 0, obj4, c0684n.m2218x(iM2201f4), i7 + 5, c0840d.f5200c);
                    }
                }
                objArr[length2] = c0684nM2195j;
                i20++;
                i19 ^= iLowestOneBit2;
                i8 = 0;
            }
            int i23 = 0;
            while (i18 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i18);
                int i24 = i23 * 2;
                if (c0684n.m2203h(iLowestOneBit3)) {
                    int iM2201f5 = c0684n.m2201f(iLowestOneBit3);
                    Object[] objArr5 = c0684n2.f4322d;
                    objArr5[i24] = c0684n.f4322d[iM2201f5];
                    objArr5[i24 + 1] = c0684n.m2218x(iM2201f5);
                    if (m2203h(iLowestOneBit3)) {
                        c0799a.f5051a++;
                    }
                } else {
                    int iM2201f6 = m2201f(iLowestOneBit3);
                    Object[] objArr6 = c0684n2.f4322d;
                    objArr6[i24] = this.f4322d[iM2201f6];
                    objArr6[i24 + 1] = m2218x(iM2201f6);
                }
                i23++;
                i18 ^= iLowestOneBit3;
            }
            if (!m2200e(c0684n2)) {
                return c0684n.m2200e(c0684n2) ? c0684n : c0684n2;
            }
        }
        return this;
    }

    /* renamed from: n */
    public final C0684n m2208n(int i7, Object obj, int i8, C0840d c0840d) {
        C0684n c0684nM2208n;
        int iM7Q = 1 << AbstractC0000a.m7Q(i7, i8);
        if (m2203h(iM7Q)) {
            int iM2201f = m2201f(iM7Q);
            if (AbstractC2326h.m5095a(obj, this.f4322d[iM2201f])) {
                return m2210p(iM2201f, iM7Q, c0840d);
            }
        } else if (m2204i(iM7Q)) {
            int iM2214t = m2214t(iM7Q);
            C0684n c0684nM2213s = m2213s(iM2214t);
            if (i8 == 30) {
                C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, c0684nM2213s.f4322d.length), 2);
                int i9 = c0756bM37t0.f4817c;
                int i10 = c0756bM37t0.f4818d;
                int i11 = c0756bM37t0.f4819e;
                if ((i11 <= 0 || i9 > i10) && (i11 >= 0 || i10 > i9)) {
                    c0684nM2208n = c0684nM2213s;
                    break;
                }
                while (!AbstractC2326h.m5095a(obj, c0684nM2213s.f4322d[i9])) {
                    if (i9 == i10) {
                        c0684nM2208n = c0684nM2213s;
                        break;
                    }
                    i9 += i11;
                }
                c0684nM2208n = c0684nM2213s.m2205k(i9, c0840d);
            } else {
                c0684nM2208n = c0684nM2213s.m2208n(i7, obj, i8 + 5, c0840d);
            }
            return m2211q(c0684nM2213s, c0684nM2208n, iM2214t, iM7Q, c0840d.f5200c);
        }
        return this;
    }

    /* renamed from: o */
    public final C0684n m2209o(int i7, Object obj, Object obj2, int i8, C0840d c0840d) {
        C0684n c0684n;
        C0684n c0684nM2209o;
        int iM7Q = 1 << AbstractC0000a.m7Q(i7, i8);
        if (m2203h(iM7Q)) {
            int iM2201f = m2201f(iM7Q);
            if (AbstractC2326h.m5095a(obj, this.f4322d[iM2201f]) && AbstractC2326h.m5095a(obj2, m2218x(iM2201f))) {
                return m2210p(iM2201f, iM7Q, c0840d);
            }
        } else if (m2204i(iM7Q)) {
            int iM2214t = m2214t(iM7Q);
            C0684n c0684nM2213s = m2213s(iM2214t);
            if (i8 == 30) {
                C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, c0684nM2213s.f4322d.length), 2);
                int i9 = c0756bM37t0.f4817c;
                int i10 = c0756bM37t0.f4818d;
                int i11 = c0756bM37t0.f4819e;
                if ((i11 <= 0 || i9 > i10) && (i11 >= 0 || i10 > i9)) {
                    c0684nM2209o = c0684nM2213s;
                    c0684n = c0684nM2213s;
                } else {
                    while (true) {
                        if (!AbstractC2326h.m5095a(obj, c0684nM2213s.f4322d[i9]) || !AbstractC2326h.m5095a(obj2, c0684nM2213s.m2218x(i9))) {
                            if (i9 == i10) {
                                break;
                            }
                            i9 += i11;
                        } else {
                            c0684nM2209o = c0684nM2213s.m2205k(i9, c0840d);
                            break;
                        }
                    }
                    c0684nM2209o = c0684nM2213s;
                    c0684n = c0684nM2213s;
                }
            } else {
                c0684n = c0684nM2213s;
                c0684nM2209o = c0684n.m2209o(i7, obj, obj2, i8 + 5, c0840d);
            }
            return m2211q(c0684n, c0684nM2209o, iM2214t, iM7Q, c0840d.f5200c);
        }
        return this;
    }

    /* renamed from: p */
    public final C0684n m2210p(int i7, int i8, C0840d c0840d) {
        c0840d.m2526e(c0840d.f5204g - 1);
        c0840d.f5202e = m2218x(i7);
        Object[] objArr = this.f4322d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f4321c != c0840d.f5200c) {
            return new C0684n(i8 ^ this.f4319a, this.f4320b, AbstractC0000a.m15f(objArr, i7), c0840d.f5200c);
        }
        this.f4322d = AbstractC0000a.m15f(objArr, i7);
        this.f4319a ^= i8;
        return this;
    }

    /* renamed from: q */
    public final C0684n m2211q(C0684n c0684n, C0684n c0684n2, int i7, int i8, C0800b c0800b) {
        C0800b c0800b2 = this.f4321c;
        if (c0684n2 != null) {
            return (c0800b2 == c0800b || c0684n != c0684n2) ? m2212r(i7, c0684n2, c0800b) : this;
        }
        Object[] objArr = this.f4322d;
        if (objArr.length == 1) {
            return null;
        }
        if (c0800b2 != c0800b) {
            return new C0684n(this.f4319a, i8 ^ this.f4320b, AbstractC0000a.m16g(objArr, i7), c0800b);
        }
        this.f4322d = AbstractC0000a.m16g(objArr, i7);
        this.f4320b ^= i8;
        return this;
    }

    /* renamed from: r */
    public final C0684n m2212r(int i7, C0684n c0684n, C0800b c0800b) {
        Object[] objArr = this.f4322d;
        if (objArr.length == 1 && c0684n.f4322d.length == 2 && c0684n.f4320b == 0) {
            c0684n.f4319a = this.f4320b;
            return c0684n;
        }
        if (this.f4321c == c0800b) {
            objArr[i7] = c0684n;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC2326h.m5098d("copyOf(this, size)", objArrCopyOf);
        objArrCopyOf[i7] = c0684n;
        return new C0684n(this.f4319a, this.f4320b, objArrCopyOf, c0800b);
    }

    /* renamed from: s */
    public final C0684n m2213s(int i7) {
        Object obj = this.f4322d[i7];
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>", obj);
        return (C0684n) obj;
    }

    /* renamed from: t */
    public final int m2214t(int i7) {
        return (this.f4322d.length - 1) - Integer.bitCount((i7 - 1) & this.f4320b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d1, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dd, code lost:
    
        r14.f4317d = m2217w(r12, r4, (p025d0.C0684n) r14.f4317d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e7, code lost:
    
        return r14;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p025d0.C0683m m2215u(int r12, int r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p025d0.C0684n.m2215u(int, int, java.lang.Object, java.lang.Object):d0.m");
    }

    /* renamed from: v */
    public final C0684n m2216v(int i7, int i8, Object obj) {
        C0684n c0684nM2216v;
        int iM7Q = 1 << AbstractC0000a.m7Q(i7, i8);
        if (m2203h(iM7Q)) {
            int iM2201f = m2201f(iM7Q);
            if (AbstractC2326h.m5095a(obj, this.f4322d[iM2201f])) {
                Object[] objArr = this.f4322d;
                if (objArr.length != 2) {
                    return new C0684n(this.f4319a ^ iM7Q, this.f4320b, AbstractC0000a.m15f(objArr, iM2201f), null);
                }
                return null;
            }
            return this;
        }
        if (m2204i(iM7Q)) {
            int iM2214t = m2214t(iM7Q);
            C0684n c0684nM2213s = m2213s(iM2214t);
            if (i8 == 30) {
                C0756b c0756bM37t0 = AbstractC0000a.m37t0(AbstractC0000a.m40v0(0, c0684nM2213s.f4322d.length), 2);
                int i9 = c0756bM37t0.f4817c;
                int i10 = c0756bM37t0.f4818d;
                int i11 = c0756bM37t0.f4819e;
                if ((i11 > 0 && i9 <= i10) || (i11 < 0 && i10 <= i9)) {
                    while (!AbstractC2326h.m5095a(obj, c0684nM2213s.f4322d[i9])) {
                        if (i9 != i10) {
                            i9 += i11;
                        }
                    }
                    Object[] objArr2 = c0684nM2213s.f4322d;
                    c0684nM2216v = objArr2.length == 2 ? null : new C0684n(0, 0, AbstractC0000a.m15f(objArr2, i9), null);
                }
                c0684nM2216v = c0684nM2213s;
                break;
            }
            c0684nM2216v = c0684nM2213s.m2216v(i7, i8 + 5, obj);
            if (c0684nM2216v == null) {
                Object[] objArr3 = this.f4322d;
                if (objArr3.length != 1) {
                    return new C0684n(this.f4319a, iM7Q ^ this.f4320b, AbstractC0000a.m16g(objArr3, iM2214t), null);
                }
                return null;
            }
            if (c0684nM2213s != c0684nM2216v) {
                return m2217w(iM2214t, iM7Q, c0684nM2216v);
            }
        }
        return this;
    }

    /* renamed from: w */
    public final C0684n m2217w(int i7, int i8, C0684n c0684n) {
        Object[] objArr = c0684n.f4322d;
        if (objArr.length != 2 || c0684n.f4320b != 0) {
            Object[] objArr2 = this.f4322d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            objArrCopyOf[i7] = c0684n;
            return new C0684n(this.f4319a, this.f4320b, objArrCopyOf, null);
        }
        if (this.f4322d.length == 1) {
            c0684n.f4319a = this.f4320b;
            return c0684n;
        }
        int iM2201f = m2201f(i8);
        Object[] objArr3 = this.f4322d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf2);
        AbstractC1444j.m3473Y(objArrCopyOf2, objArrCopyOf2, i7 + 2, i7 + 1, objArr3.length);
        AbstractC1444j.m3473Y(objArrCopyOf2, objArrCopyOf2, iM2201f + 2, iM2201f, i7);
        objArrCopyOf2[iM2201f] = obj;
        objArrCopyOf2[iM2201f + 1] = obj2;
        return new C0684n(this.f4319a ^ i8, i8 ^ this.f4320b, objArrCopyOf2, null);
    }

    /* renamed from: x */
    public final Object m2218x(int i7) {
        return this.f4322d[i7 + 1];
    }
}

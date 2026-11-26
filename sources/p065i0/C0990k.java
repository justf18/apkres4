package p065i0;

import java.util.ArrayList;
import java.util.Iterator;
import okhttp3.HttpUrl;
import p007a6.InterfaceC0051a;
import p048g.AbstractC0836a;
import p055g6.C0883h;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1448n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.k */
/* loaded from: classes.dex */
public final class C0990k implements Iterable, InterfaceC0051a {

    /* renamed from: g */
    public static final C0990k f5556g = new C0990k(0, 0, 0, null);

    /* renamed from: c */
    public final long f5557c;

    /* renamed from: d */
    public final long f5558d;

    /* renamed from: e */
    public final int f5559e;

    /* renamed from: f */
    public final int[] f5560f;

    public C0990k(long j7, long j8, int i7, int[] iArr) {
        this.f5557c = j7;
        this.f5558d = j8;
        this.f5559e = i7;
        this.f5560f = iArr;
    }

    /* renamed from: a */
    public final C0990k m2759a(C0990k c0990k) {
        C0990k c0990k2 = f5556g;
        if (c0990k == c0990k2) {
            return this;
        }
        if (this == c0990k2) {
            return c0990k2;
        }
        int i7 = c0990k.f5559e;
        int i8 = this.f5559e;
        if (i7 == i8) {
            int[] iArr = c0990k.f5560f;
            int[] iArr2 = this.f5560f;
            if (iArr == iArr2) {
                return new C0990k((~c0990k.f5557c) & this.f5557c, (~c0990k.f5558d) & this.f5558d, i8, iArr2);
            }
        }
        Iterator it = c0990k.iterator();
        C0990k c0990kM2760b = this;
        while (it.hasNext()) {
            c0990kM2760b = c0990kM2760b.m2760b(((Number) it.next()).intValue());
        }
        return c0990kM2760b;
    }

    /* renamed from: b */
    public final C0990k m2760b(int i7) {
        int[] iArr;
        int iM2494i;
        int i8 = this.f5559e;
        int i9 = i7 - i8;
        if (i9 >= 0 && i9 < 64) {
            long j7 = 1 << i9;
            long j8 = this.f5558d;
            if ((j8 & j7) != 0) {
                return new C0990k(this.f5557c, j8 & (~j7), i8, this.f5560f);
            }
        } else if (i9 >= 64 && i9 < 128) {
            long j9 = 1 << (i9 - 64);
            long j10 = this.f5557c;
            if ((j10 & j9) != 0) {
                return new C0990k((~j9) & j10, this.f5558d, i8, this.f5560f);
            }
        } else if (i9 < 0 && (iArr = this.f5560f) != null && (iM2494i = AbstractC0836a.m2494i(iArr, i7)) >= 0) {
            int length = iArr.length;
            int i10 = length - 1;
            if (i10 == 0) {
                return new C0990k(this.f5557c, this.f5558d, this.f5559e, null);
            }
            int[] iArr2 = new int[i10];
            if (iM2494i > 0) {
                AbstractC1444j.m3472X(0, 0, iM2494i, iArr, iArr2);
            }
            if (iM2494i < i10) {
                AbstractC1444j.m3472X(iM2494i, iM2494i + 1, length, iArr, iArr2);
            }
            return new C0990k(this.f5557c, this.f5558d, this.f5559e, iArr2);
        }
        return this;
    }

    /* renamed from: c */
    public final boolean m2761c(int i7) {
        int[] iArr;
        int i8 = i7 - this.f5559e;
        return (i8 < 0 || i8 >= 64) ? (i8 < 64 || i8 >= 128) ? i8 <= 0 && (iArr = this.f5560f) != null && AbstractC0836a.m2494i(iArr, i7) >= 0 : ((1 << (i8 - 64)) & this.f5557c) != 0 : ((1 << i8) & this.f5558d) != 0;
    }

    /* renamed from: d */
    public final C0990k m2762d(C0990k c0990k) {
        C0990k c0990k2 = f5556g;
        if (c0990k == c0990k2) {
            return this;
        }
        if (this == c0990k2) {
            return c0990k;
        }
        int i7 = c0990k.f5559e;
        int i8 = this.f5559e;
        if (i7 == i8) {
            int[] iArr = c0990k.f5560f;
            int[] iArr2 = this.f5560f;
            if (iArr == iArr2) {
                return new C0990k(this.f5557c | c0990k.f5557c, this.f5558d | c0990k.f5558d, i8, iArr2);
            }
        }
        if (this.f5560f == null) {
            Iterator it = iterator();
            while (it.hasNext()) {
                c0990k = c0990k.m2763e(((Number) it.next()).intValue());
            }
            return c0990k;
        }
        Iterator it2 = c0990k.iterator();
        C0990k c0990kM2763e = this;
        while (it2.hasNext()) {
            c0990kM2763e = c0990kM2763e.m2763e(((Number) it2.next()).intValue());
        }
        return c0990kM2763e;
    }

    /* renamed from: e */
    public final C0990k m2763e(int i7) {
        long j7;
        int i8;
        int[] iArr;
        long j8;
        int i9 = this.f5559e;
        int i10 = i7 - i9;
        long j9 = this.f5557c;
        long j10 = this.f5558d;
        int[] iArr2 = this.f5560f;
        long j11 = 1;
        if (i10 >= 0 && i10 < 64) {
            long j12 = 1 << i10;
            if ((j10 & j12) == 0) {
                return new C0990k(j9, j10 | j12, i9, iArr2);
            }
        } else if (i10 < 64 || i10 >= 128) {
            int i11 = 0;
            if (i10 < 128) {
                if (iArr2 == null) {
                    return new C0990k(j9, j10, i9, new int[]{i7});
                }
                int iM2494i = AbstractC0836a.m2494i(iArr2, i7);
                if (iM2494i < 0) {
                    int i12 = -(iM2494i + 1);
                    int length = iArr2.length;
                    int[] iArr3 = new int[length + 1];
                    AbstractC1444j.m3472X(0, 0, i12, iArr2, iArr3);
                    AbstractC1444j.m3472X(i12 + 1, i12, length, iArr2, iArr3);
                    iArr3[i12] = i7;
                    return new C0990k(this.f5557c, this.f5558d, this.f5559e, iArr3);
                }
            } else if (!m2761c(i7)) {
                int i13 = ((i7 + 1) / 64) * 64;
                int i14 = this.f5559e;
                ArrayList arrayList = null;
                long j13 = j9;
                while (true) {
                    if (i14 >= i13) {
                        j7 = j10;
                        i8 = i14;
                        break;
                    }
                    if (j10 != 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            if (iArr2 != null) {
                                int length2 = iArr2.length;
                                int i15 = 0;
                                while (i15 < length2) {
                                    arrayList.add(Integer.valueOf(iArr2[i15]));
                                    i15++;
                                    j11 = j11;
                                }
                            }
                        }
                        j8 = j11;
                        for (int i16 = 0; i16 < 64; i16++) {
                            if (((j8 << i16) & j10) != 0) {
                                arrayList.add(Integer.valueOf(i16 + i14));
                            }
                        }
                    } else {
                        j8 = j11;
                    }
                    if (j13 == 0) {
                        i8 = i13;
                        j7 = 0;
                        break;
                    }
                    i14 += 64;
                    j10 = j13;
                    j11 = j8;
                    j13 = 0;
                }
                if (arrayList != null) {
                    int[] iArr4 = new int[arrayList.size()];
                    int size = arrayList.size();
                    int i17 = 0;
                    while (i17 < size) {
                        Object obj = arrayList.get(i17);
                        i17++;
                        iArr4[i11] = ((Number) obj).intValue();
                        i11++;
                    }
                    iArr = iArr4;
                } else {
                    iArr = iArr2;
                }
                return new C0990k(j13, j7, i8, iArr).m2763e(i7);
            }
        } else {
            long j14 = 1 << (i10 - 64);
            if ((j9 & j14) == 0) {
                return new C0990k(j14 | j9, j10, i9, iArr2);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        C0989j c0989j = new C0989j(this, null);
        C0883h c0883h = new C0883h();
        c0883h.f5311e = c0989j.mo380e(c0883h, c0883h);
        return c0883h;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(AbstractC1448n.m3547Y(this));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        int size = arrayList.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            Object obj = arrayList.get(i8);
            i7++;
            if (i7 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) HttpUrl.FRAGMENT_ENCODE_SET);
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}

package p126q;

import androidx.activity.AbstractC0068h;
import java.util.Arrays;
import p101m5.AbstractC1444j;
import p134r.AbstractC1731a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.j */
/* loaded from: classes.dex */
public final class C1663j implements Cloneable {

    /* renamed from: c */
    public /* synthetic */ boolean f7195c;

    /* renamed from: d */
    public /* synthetic */ long[] f7196d;

    /* renamed from: e */
    public /* synthetic */ Object[] f7197e;

    /* renamed from: f */
    public /* synthetic */ int f7198f;

    public C1663j(int i7) {
        if (i7 == 0) {
            this.f7196d = AbstractC1731a.f7424b;
            this.f7197e = AbstractC1731a.f7425c;
            return;
        }
        int i8 = i7 * 8;
        int i9 = 4;
        while (true) {
            if (i9 >= 32) {
                break;
            }
            int i10 = (1 << i9) - 12;
            if (i8 <= i10) {
                i8 = i10;
                break;
            }
            i9++;
        }
        int i11 = i8 / 8;
        this.f7196d = new long[i11];
        this.f7197e = new Object[i11];
    }

    /* renamed from: a */
    public final void m3886a() {
        int i7 = this.f7198f;
        Object[] objArr = this.f7197e;
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = null;
        }
        this.f7198f = 0;
        this.f7195c = false;
    }

    /* renamed from: b */
    public final Object m3887b(long j7) {
        Object obj;
        int iM4023b = AbstractC1731a.m4023b(this.f7196d, this.f7198f, j7);
        if (iM4023b < 0 || (obj = this.f7197e[iM4023b]) == AbstractC1664k.f7199a) {
            return null;
        }
        return obj;
    }

    /* renamed from: c */
    public final int m3888c(long j7) {
        if (this.f7195c) {
            int i7 = this.f7198f;
            long[] jArr = this.f7196d;
            Object[] objArr = this.f7197e;
            int i8 = 0;
            for (int i9 = 0; i9 < i7; i9++) {
                Object obj = objArr[i9];
                if (obj != AbstractC1664k.f7199a) {
                    if (i9 != i8) {
                        jArr[i8] = jArr[i9];
                        objArr[i8] = obj;
                        objArr[i9] = null;
                    }
                    i8++;
                }
            }
            this.f7195c = false;
            this.f7198f = i8;
        }
        return AbstractC1731a.m4023b(this.f7196d, this.f7198f, j7);
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>", objClone);
        C1663j c1663j = (C1663j) objClone;
        c1663j.f7196d = (long[]) this.f7196d.clone();
        c1663j.f7197e = (Object[]) this.f7197e.clone();
        return c1663j;
    }

    /* renamed from: d */
    public final long m3889d(int i7) {
        int i8;
        if (i7 < 0 || i7 >= (i8 = this.f7198f)) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f7195c) {
            long[] jArr = this.f7196d;
            Object[] objArr = this.f7197e;
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != AbstractC1664k.f7199a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f7195c = false;
            this.f7198f = i9;
        }
        return this.f7196d[i7];
    }

    /* renamed from: e */
    public final void m3890e(long j7, Object obj) {
        Object obj2 = AbstractC1664k.f7199a;
        int iM4023b = AbstractC1731a.m4023b(this.f7196d, this.f7198f, j7);
        if (iM4023b >= 0) {
            this.f7197e[iM4023b] = obj;
            return;
        }
        int i7 = ~iM4023b;
        int i8 = this.f7198f;
        if (i7 < i8) {
            Object[] objArr = this.f7197e;
            if (objArr[i7] == obj2) {
                this.f7196d[i7] = j7;
                objArr[i7] = obj;
                return;
            }
        }
        if (this.f7195c) {
            long[] jArr = this.f7196d;
            if (i8 >= jArr.length) {
                Object[] objArr2 = this.f7197e;
                int i9 = 0;
                for (int i10 = 0; i10 < i8; i10++) {
                    Object obj3 = objArr2[i10];
                    if (obj3 != obj2) {
                        if (i10 != i9) {
                            jArr[i9] = jArr[i10];
                            objArr2[i9] = obj3;
                            objArr2[i10] = null;
                        }
                        i9++;
                    }
                }
                this.f7195c = false;
                this.f7198f = i9;
                i7 = ~AbstractC1731a.m4023b(this.f7196d, i9, j7);
            }
        }
        int i11 = this.f7198f;
        if (i11 >= this.f7196d.length) {
            int i12 = (i11 + 1) * 8;
            int i13 = 4;
            while (true) {
                if (i13 >= 32) {
                    break;
                }
                int i14 = (1 << i13) - 12;
                if (i12 <= i14) {
                    i12 = i14;
                    break;
                }
                i13++;
            }
            int i15 = i12 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f7196d, i15);
            AbstractC2326h.m5098d("copyOf(this, newSize)", jArrCopyOf);
            this.f7196d = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7197e, i15);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f7197e = objArrCopyOf;
        }
        int i16 = this.f7198f - i7;
        if (i16 != 0) {
            long[] jArr2 = this.f7196d;
            int i17 = i7 + 1;
            AbstractC2326h.m5099e("<this>", jArr2);
            System.arraycopy(jArr2, i7, jArr2, i17, i16);
            Object[] objArr3 = this.f7197e;
            AbstractC1444j.m3473Y(objArr3, objArr3, i17, i7, this.f7198f);
        }
        this.f7196d[i7] = j7;
        this.f7197e[i7] = obj;
        this.f7198f++;
    }

    /* renamed from: f */
    public final int m3891f() {
        if (this.f7195c) {
            int i7 = this.f7198f;
            long[] jArr = this.f7196d;
            Object[] objArr = this.f7197e;
            int i8 = 0;
            for (int i9 = 0; i9 < i7; i9++) {
                Object obj = objArr[i9];
                if (obj != AbstractC1664k.f7199a) {
                    if (i9 != i8) {
                        jArr[i8] = jArr[i9];
                        objArr[i8] = obj;
                        objArr[i9] = null;
                    }
                    i8++;
                }
            }
            this.f7195c = false;
            this.f7198f = i8;
        }
        return this.f7198f;
    }

    /* renamed from: g */
    public final Object m3892g(int i7) {
        int i8;
        if (i7 < 0 || i7 >= (i8 = this.f7198f)) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Expected index to be within 0..size()-1, but was ").toString());
        }
        if (this.f7195c) {
            long[] jArr = this.f7196d;
            Object[] objArr = this.f7197e;
            int i9 = 0;
            for (int i10 = 0; i10 < i8; i10++) {
                Object obj = objArr[i10];
                if (obj != AbstractC1664k.f7199a) {
                    if (i10 != i9) {
                        jArr[i9] = jArr[i10];
                        objArr[i9] = obj;
                        objArr[i10] = null;
                    }
                    i9++;
                }
            }
            this.f7195c = false;
            this.f7198f = i9;
        }
        return this.f7197e[i7];
    }

    public final String toString() {
        if (m3891f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f7198f * 28);
        sb.append('{');
        int i7 = this.f7198f;
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            sb.append(m3889d(i8));
            sb.append('=');
            Object objM3892g = m3892g(i8);
            if (objM3892g != sb) {
                sb.append(objM3892g);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder(capacity).…builderAction).toString()", string);
        return string;
    }

    public /* synthetic */ C1663j(Object obj) {
        this(10);
    }
}

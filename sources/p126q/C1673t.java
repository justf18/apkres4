package p126q;

import androidx.activity.AbstractC0068h;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p101m5.AbstractC1444j;
import p134r.AbstractC1731a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.t */
/* loaded from: classes.dex */
public class C1673t {

    /* renamed from: c */
    public int[] f7232c;

    /* renamed from: d */
    public Object[] f7233d;

    /* renamed from: e */
    public int f7234e;

    public C1673t(int i7) {
        this.f7232c = i7 == 0 ? AbstractC1731a.f7423a : new int[i7];
        this.f7233d = i7 == 0 ? AbstractC1731a.f7425c : new Object[i7 << 1];
    }

    /* renamed from: a */
    public final int m3932a(Object obj) {
        int i7 = this.f7234e * 2;
        Object[] objArr = this.f7233d;
        if (obj == null) {
            for (int i8 = 1; i8 < i7; i8 += 2) {
                if (objArr[i8] == null) {
                    return i8 >> 1;
                }
            }
            return -1;
        }
        for (int i9 = 1; i9 < i7; i9 += 2) {
            if (obj.equals(objArr[i9])) {
                return i9 >> 1;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public final void m3933b(int i7) {
        int i8 = this.f7234e;
        int[] iArr = this.f7232c;
        if (iArr.length < i7) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, i7);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f7232c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7233d, i7 * 2);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f7233d = objArrCopyOf;
        }
        if (this.f7234e != i8) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: c */
    public final int m3934c(int i7, Object obj) {
        int i8 = this.f7234e;
        if (i8 == 0) {
            return -1;
        }
        int iM4022a = AbstractC1731a.m4022a(i8, i7, this.f7232c);
        if (iM4022a < 0 || AbstractC2326h.m5095a(obj, this.f7233d[iM4022a << 1])) {
            return iM4022a;
        }
        int i9 = iM4022a + 1;
        while (i9 < i8 && this.f7232c[i9] == i7) {
            if (AbstractC2326h.m5095a(obj, this.f7233d[i9 << 1])) {
                return i9;
            }
            i9++;
        }
        for (int i10 = iM4022a - 1; i10 >= 0 && this.f7232c[i10] == i7; i10--) {
            if (AbstractC2326h.m5095a(obj, this.f7233d[i10 << 1])) {
                return i10;
            }
        }
        return ~i9;
    }

    public final void clear() {
        if (this.f7234e > 0) {
            this.f7232c = AbstractC1731a.f7423a;
            this.f7233d = AbstractC1731a.f7425c;
            this.f7234e = 0;
        }
        if (this.f7234e > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return m3935d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return m3932a(obj) >= 0;
    }

    /* renamed from: d */
    public final int m3935d(Object obj) {
        return obj == null ? m3936e() : m3934c(obj.hashCode(), obj);
    }

    /* renamed from: e */
    public final int m3936e() {
        int i7 = this.f7234e;
        if (i7 == 0) {
            return -1;
        }
        int iM4022a = AbstractC1731a.m4022a(i7, 0, this.f7232c);
        if (iM4022a < 0 || this.f7233d[iM4022a << 1] == null) {
            return iM4022a;
        }
        int i8 = iM4022a + 1;
        while (i8 < i7 && this.f7232c[i8] == 0) {
            if (this.f7233d[i8 << 1] == null) {
                return i8;
            }
            i8++;
        }
        for (int i9 = iM4022a - 1; i9 >= 0 && this.f7232c[i9] == 0; i9--) {
            if (this.f7233d[i9 << 1] == null) {
                return i9;
            }
        }
        return ~i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1673t) {
                int i7 = this.f7234e;
                if (i7 != ((C1673t) obj).f7234e) {
                    return false;
                }
                C1673t c1673t = (C1673t) obj;
                for (int i8 = 0; i8 < i7; i8++) {
                    Object objM3937f = m3937f(i8);
                    Object objM3940i = m3940i(i8);
                    Object obj2 = c1673t.get(objM3937f);
                    if (objM3940i == null) {
                        if (obj2 != null || !c1673t.containsKey(objM3937f)) {
                            return false;
                        }
                    } else if (!objM3940i.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f7234e != ((Map) obj).size()) {
                return false;
            }
            int i9 = this.f7234e;
            for (int i10 = 0; i10 < i9; i10++) {
                Object objM3937f2 = m3937f(i10);
                Object objM3940i2 = m3940i(i10);
                Object obj3 = ((Map) obj).get(objM3937f2);
                if (objM3940i2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objM3937f2)) {
                        return false;
                    }
                } else if (!objM3940i2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    /* renamed from: f */
    public final Object m3937f(int i7) {
        if (i7 < 0 || i7 >= this.f7234e) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f7233d[i7 << 1];
    }

    /* renamed from: g */
    public final Object m3938g(int i7) {
        int i8;
        if (i7 < 0 || i7 >= (i8 = this.f7234e)) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.f7233d;
        int i9 = i7 << 1;
        Object obj = objArr[i9 + 1];
        if (i8 <= 1) {
            clear();
            return obj;
        }
        int i10 = i8 - 1;
        int[] iArr = this.f7232c;
        if (iArr.length <= 8 || i8 >= iArr.length / 3) {
            if (i7 < i10) {
                int i11 = i7 + 1;
                AbstractC1444j.m3472X(i7, i11, i8, iArr, iArr);
                Object[] objArr2 = this.f7233d;
                AbstractC1444j.m3473Y(objArr2, objArr2, i9, i11 << 1, i8 << 1);
            }
            Object[] objArr3 = this.f7233d;
            int i12 = i10 << 1;
            objArr3[i12] = null;
            objArr3[i12 + 1] = null;
        } else {
            int i13 = i8 > 8 ? i8 + (i8 >> 1) : 8;
            int[] iArrCopyOf = Arrays.copyOf(iArr, i13);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f7232c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7233d, i13 << 1);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f7233d = objArrCopyOf;
            if (i8 != this.f7234e) {
                throw new ConcurrentModificationException();
            }
            if (i7 > 0) {
                AbstractC1444j.m3472X(0, 0, i7, iArr, this.f7232c);
                AbstractC1444j.m3473Y(objArr, this.f7233d, 0, 0, i9);
            }
            if (i7 < i10) {
                int i14 = i7 + 1;
                AbstractC1444j.m3472X(i7, i14, i8, iArr, this.f7232c);
                AbstractC1444j.m3473Y(objArr, this.f7233d, i9, i14 << 1, i8 << 1);
            }
        }
        if (i8 != this.f7234e) {
            throw new ConcurrentModificationException();
        }
        this.f7234e = i10;
        return obj;
    }

    public Object get(Object obj) {
        int iM3935d = m3935d(obj);
        if (iM3935d >= 0) {
            return this.f7233d[(iM3935d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iM3935d = m3935d(obj);
        return iM3935d >= 0 ? this.f7233d[(iM3935d << 1) + 1] : obj2;
    }

    /* renamed from: h */
    public final Object m3939h(int i7, Object obj) {
        if (i7 < 0 || i7 >= this.f7234e) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i8 = (i7 << 1) + 1;
        Object[] objArr = this.f7233d;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.f7232c;
        Object[] objArr = this.f7233d;
        int i7 = this.f7234e;
        int i8 = 1;
        int i9 = 0;
        int iHashCode = 0;
        while (i9 < i7) {
            Object obj = objArr[i8];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i9];
            i9++;
            i8 += 2;
        }
        return iHashCode;
    }

    /* renamed from: i */
    public final Object m3940i(int i7) {
        if (i7 < 0 || i7 >= this.f7234e) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Expected index to be within 0..size()-1, but was ").toString());
        }
        return this.f7233d[(i7 << 1) + 1];
    }

    public final boolean isEmpty() {
        return this.f7234e <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i7 = this.f7234e;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iM3934c = obj != null ? m3934c(iHashCode, obj) : m3936e();
        if (iM3934c >= 0) {
            int i8 = (iM3934c << 1) + 1;
            Object[] objArr = this.f7233d;
            Object obj3 = objArr[i8];
            objArr[i8] = obj2;
            return obj3;
        }
        int i9 = ~iM3934c;
        int[] iArr = this.f7232c;
        if (i7 >= iArr.length) {
            int i10 = 8;
            if (i7 >= 8) {
                i10 = (i7 >> 1) + i7;
            } else if (i7 < 4) {
                i10 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i10);
            AbstractC2326h.m5098d("copyOf(this, newSize)", iArrCopyOf);
            this.f7232c = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f7233d, i10 << 1);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f7233d = objArrCopyOf;
            if (i7 != this.f7234e) {
                throw new ConcurrentModificationException();
            }
        }
        if (i9 < i7) {
            int[] iArr2 = this.f7232c;
            int i11 = i9 + 1;
            AbstractC1444j.m3472X(i11, i9, i7, iArr2, iArr2);
            Object[] objArr2 = this.f7233d;
            AbstractC1444j.m3473Y(objArr2, objArr2, i11 << 1, i9 << 1, this.f7234e << 1);
        }
        int i12 = this.f7234e;
        if (i7 == i12) {
            int[] iArr3 = this.f7232c;
            if (i9 < iArr3.length) {
                iArr3[i9] = iHashCode;
                Object[] objArr3 = this.f7233d;
                int i13 = i9 << 1;
                objArr3[i13] = obj;
                objArr3[i13 + 1] = obj2;
                this.f7234e = i12 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iM3935d = m3935d(obj);
        if (iM3935d >= 0) {
            return m3938g(iM3935d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iM3935d = m3935d(obj);
        if (iM3935d >= 0) {
            return m3939h(iM3935d, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f7234e;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f7234e * 28);
        sb.append('{');
        int i7 = this.f7234e;
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            Object objM3937f = m3937f(i8);
            if (objM3937f != sb) {
                sb.append(objM3937f);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objM3940i = m3940i(i8);
            if (objM3940i != sb) {
                sb.append(objM3940i);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder(capacity).…builderAction).toString()", string);
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iM3935d = m3935d(obj);
        if (iM3935d < 0 || !AbstractC2326h.m5095a(obj2, m3940i(iM3935d))) {
            return false;
        }
        m3938g(iM3935d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iM3935d = m3935d(obj);
        if (iM3935d < 0 || !AbstractC2326h.m5095a(obj2, m3940i(iM3935d))) {
            return false;
        }
        m3939h(iM3935d, obj3);
        return true;
    }
}

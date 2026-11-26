package p010b0;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1447m;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b0.h */
/* loaded from: classes.dex */
public final class C0416h implements RandomAccess {

    /* renamed from: c */
    public Object[] f2329c;

    /* renamed from: d */
    public C0413e f2330d;

    /* renamed from: e */
    public int f2331e = 0;

    public C0416h(Object[] objArr) {
        this.f2329c = objArr;
    }

    /* renamed from: a */
    public final void m1426a(int i7, Object obj) {
        m1433h(this.f2331e + 1);
        Object[] objArr = this.f2329c;
        int i8 = this.f2331e;
        if (i7 != i8) {
            AbstractC1444j.m3473Y(objArr, objArr, i7 + 1, i7, i8);
        }
        objArr[i7] = obj;
        this.f2331e++;
    }

    /* renamed from: b */
    public final void m1427b(Object obj) {
        m1433h(this.f2331e + 1);
        Object[] objArr = this.f2329c;
        int i7 = this.f2331e;
        objArr[i7] = obj;
        this.f2331e = i7 + 1;
    }

    /* renamed from: c */
    public final void m1428c(int i7, C0416h c0416h) {
        int i8 = c0416h.f2331e;
        if (i8 == 0) {
            return;
        }
        m1433h(this.f2331e + i8);
        Object[] objArr = this.f2329c;
        int i9 = this.f2331e;
        if (i7 != i9) {
            AbstractC1444j.m3473Y(objArr, objArr, c0416h.f2331e + i7, i7, i9);
        }
        AbstractC1444j.m3473Y(c0416h.f2329c, objArr, i7, 0, c0416h.f2331e);
        this.f2331e += c0416h.f2331e;
    }

    /* renamed from: d */
    public final boolean m1429d(int i7, Collection collection) {
        int i8 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        m1433h(collection.size() + this.f2331e);
        Object[] objArr = this.f2329c;
        if (i7 != this.f2331e) {
            AbstractC1444j.m3473Y(objArr, objArr, collection.size() + i7, i7, this.f2331e);
        }
        for (Object obj : collection) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                AbstractC1447m.m3546X();
                throw null;
            }
            objArr[i8 + i7] = obj;
            i8 = i9;
        }
        this.f2331e = collection.size() + this.f2331e;
        return true;
    }

    /* renamed from: e */
    public final List m1430e() {
        C0413e c0413e = this.f2330d;
        if (c0413e != null) {
            return c0413e;
        }
        C0413e c0413e2 = new C0413e(this);
        this.f2330d = c0413e2;
        return c0413e2;
    }

    /* renamed from: f */
    public final void m1431f() {
        Object[] objArr = this.f2329c;
        int i7 = this.f2331e;
        while (true) {
            i7--;
            if (-1 >= i7) {
                this.f2331e = 0;
                return;
            }
            objArr[i7] = null;
        }
    }

    /* renamed from: g */
    public final boolean m1432g(Object obj) {
        int i7 = this.f2331e - 1;
        if (i7 >= 0) {
            for (int i8 = 0; !AbstractC2326h.m5095a(this.f2329c[i8], obj); i8++) {
                if (i8 != i7) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public final void m1433h(int i7) {
        Object[] objArr = this.f2329c;
        if (objArr.length < i7) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i7, objArr.length * 2));
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f2329c = objArrCopyOf;
        }
    }

    /* renamed from: i */
    public final boolean m1434i() {
        return this.f2331e != 0;
    }

    /* renamed from: j */
    public final Object m1435j(int i7) {
        Object[] objArr = this.f2329c;
        Object obj = objArr[i7];
        int i8 = this.f2331e;
        if (i7 != i8 - 1) {
            AbstractC1444j.m3473Y(objArr, objArr, i7, i7 + 1, i8);
        }
        int i9 = this.f2331e - 1;
        this.f2331e = i9;
        objArr[i9] = null;
        return obj;
    }

    /* renamed from: k */
    public final void m1436k(int i7, int i8) {
        if (i8 > i7) {
            int i9 = this.f2331e;
            if (i8 < i9) {
                Object[] objArr = this.f2329c;
                AbstractC1444j.m3473Y(objArr, objArr, i7, i8, i9);
            }
            int i10 = this.f2331e;
            int i11 = i10 - (i8 - i7);
            int i12 = i10 - 1;
            if (i11 <= i12) {
                int i13 = i11;
                while (true) {
                    this.f2329c[i13] = null;
                    if (i13 == i12) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
            this.f2331e = i11;
        }
    }
}

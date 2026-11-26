package p010b0;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p007a6.InterfaceC0051a;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1446l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b0.d */
/* loaded from: classes.dex */
public final class C0412d implements Set, InterfaceC0051a {

    /* renamed from: c */
    public int f2321c;

    /* renamed from: d */
    public Object[] f2322d = new Object[16];

    /* renamed from: a */
    public final void m1423a(Collection collection) {
        Object[] objArr;
        int i7;
        Object obj;
        if (collection.isEmpty()) {
            return;
        }
        if (!(collection instanceof C0412d)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                add(it.next());
            }
            return;
        }
        Object[] objArr2 = this.f2322d;
        C0412d c0412d = (C0412d) collection;
        Object[] objArr3 = c0412d.f2322d;
        int i8 = this.f2321c;
        int i9 = c0412d.f2321c;
        int i10 = i8 + i9;
        boolean z6 = objArr2.length < i10;
        boolean z7 = i8 == 0 || System.identityHashCode(objArr2[i8 + (-1)]) < System.identityHashCode(objArr3[0]);
        if (!z6 && z7) {
            AbstractC1444j.m3473Y(objArr3, objArr2, i8, 0, i9);
            this.f2321c += i9;
            return;
        }
        if (z6) {
            objArr = new Object[i8 > i9 ? i8 * 2 : i9 * 2];
        } else {
            objArr = objArr2;
        }
        int i11 = i8 - 1;
        int i12 = i9 - 1;
        int i13 = i10 - 1;
        while (true) {
            if (i11 < 0 && i12 < 0) {
                break;
            }
            if (i11 < 0) {
                i7 = i12 - 1;
                obj = objArr3[i12];
            } else if (i12 < 0) {
                i7 = i12;
                obj = objArr2[i11];
                i11--;
            } else {
                Object obj2 = objArr2[i11];
                Object obj3 = objArr3[i12];
                int iIdentityHashCode = System.identityHashCode(obj2);
                int iIdentityHashCode2 = System.identityHashCode(obj3);
                if (iIdentityHashCode > iIdentityHashCode2) {
                    i11--;
                } else {
                    if (iIdentityHashCode >= iIdentityHashCode2) {
                        if (obj2 != obj3) {
                            int i14 = i11 - 1;
                            while (i14 >= 0) {
                                int i15 = i14 - 1;
                                Object obj4 = objArr2[i14];
                                if (System.identityHashCode(obj4) != iIdentityHashCode2) {
                                    break;
                                }
                                if (obj3 == obj4) {
                                    i12--;
                                    break;
                                }
                                i14 = i15;
                            }
                        } else {
                            i11--;
                            i12--;
                        }
                    }
                    i7 = i12 - 1;
                    obj = obj3;
                }
                i7 = i12;
                obj = obj2;
            }
            objArr[i13] = obj;
            i12 = i7;
            i13--;
        }
        if (i13 >= 0) {
            AbstractC1444j.m3473Y(objArr, objArr, 0, i13 + 1, i10);
        }
        int i16 = i10 - (i13 + 1);
        AbstractC1444j.m3476b0(objArr, i16, i10);
        this.f2322d = objArr;
        this.f2321c = i16;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int iM1424b;
        int i7 = this.f2321c;
        Object[] objArr = this.f2322d;
        if (i7 > 0) {
            iM1424b = m1424b(obj);
            if (iM1424b >= 0) {
                return false;
            }
        } else {
            iM1424b = -1;
        }
        int i8 = -(iM1424b + 1);
        if (i7 == objArr.length) {
            Object[] objArr2 = new Object[objArr.length * 2];
            AbstractC1444j.m3473Y(objArr, objArr2, i8 + 1, i8, i7);
            AbstractC1444j.m3475a0(objArr, objArr2, 0, i8, 6);
            this.f2322d = objArr2;
        } else {
            AbstractC1444j.m3473Y(objArr, objArr, i8 + 1, i8, i7);
        }
        this.f2322d[i8] = obj;
        this.f2321c++;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: b */
    public final int m1424b(Object obj) {
        Object obj2;
        int i7 = this.f2321c - 1;
        int iIdentityHashCode = System.identityHashCode(obj);
        Object[] objArr = this.f2322d;
        int i8 = 0;
        while (i8 <= i7) {
            int i9 = (i8 + i7) >>> 1;
            Object obj3 = objArr[i9];
            int iIdentityHashCode2 = System.identityHashCode(obj3);
            if (iIdentityHashCode2 < iIdentityHashCode) {
                i8 = i9 + 1;
            } else {
                if (iIdentityHashCode2 <= iIdentityHashCode) {
                    if (obj3 == obj) {
                        return i9;
                    }
                    Object[] objArr2 = this.f2322d;
                    int i10 = this.f2321c;
                    for (int i11 = i9 - 1; -1 < i11; i11--) {
                        Object obj4 = objArr2[i11];
                        if (obj4 == obj) {
                            return i11;
                        }
                        if (System.identityHashCode(obj4) != iIdentityHashCode) {
                            break;
                        }
                    }
                    do {
                        i9++;
                        if (i9 >= i10) {
                            return -(i10 + 1);
                        }
                        obj2 = objArr2[i9];
                        if (obj2 == obj) {
                            return i9;
                        }
                    } while (System.identityHashCode(obj2) == iIdentityHashCode);
                    return -(i9 + 1);
                }
                i7 = i9 - 1;
            }
        }
        return -(i8 + 1);
    }

    /* renamed from: c */
    public final boolean m1425c() {
        return this.f2321c > 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        Object[] objArr = this.f2322d;
        AbstractC1444j.m3476b0(objArr, 0, objArr.length);
        this.f2321c = 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return obj != null && m1424b(obj) >= 0;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f2321c == 0;
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0410b(0, this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        if (obj == null) {
            return false;
        }
        int iM1424b = m1424b(obj);
        Object[] objArr = this.f2322d;
        int i7 = this.f2321c;
        if (iM1424b < 0) {
            return false;
        }
        int i8 = i7 - 1;
        if (iM1424b < i8) {
            AbstractC1444j.m3473Y(objArr, objArr, iM1424b, iM1424b + 1, i7);
        }
        objArr[i8] = null;
        this.f2321c--;
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f2321c;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC2326h.m5103i(this);
    }

    public final String toString() {
        return AbstractC1446l.m3535i0(this, "[", "]", C0411c.f2320c, 25);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC2326h.m5104j(this, objArr);
    }
}

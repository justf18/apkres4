package p109n5;

import androidx.activity.AbstractC0068h;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p011b1.C0425e;
import p048g.AbstractC0836a;
import p101m5.AbstractC1440f;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n5.a */
/* loaded from: classes.dex */
public final class C1506a extends AbstractC1440f implements RandomAccess, Serializable {

    /* renamed from: i */
    public static final C1506a f6837i;

    /* renamed from: c */
    public Object[] f6838c;

    /* renamed from: d */
    public final int f6839d;

    /* renamed from: e */
    public int f6840e;

    /* renamed from: f */
    public boolean f6841f;

    /* renamed from: g */
    public final C1506a f6842g;

    /* renamed from: h */
    public final C1506a f6843h;

    static {
        C1506a c1506a = new C1506a(0);
        c1506a.f6841f = true;
        f6837i = c1506a;
    }

    public C1506a(Object[] objArr, int i7, int i8, boolean z6, C1506a c1506a, C1506a c1506a2) {
        this.f6838c = objArr;
        this.f6839d = i7;
        this.f6840e = i8;
        this.f6841f = z6;
        this.f6842g = c1506a;
        this.f6843h = c1506a2;
        if (c1506a != null) {
            ((AbstractList) this).modCount = ((AbstractList) c1506a).modCount;
        }
    }

    @Override // p101m5.AbstractC1440f
    /* renamed from: a */
    public final int mo3463a() {
        m3606f();
        return this.f6840e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m3607g();
        m3606f();
        m3605e(this.f6839d + this.f6840e, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        m3607g();
        m3606f();
        int size = collection.size();
        m3604d(this.f6839d + this.f6840e, collection, size);
        return size > 0;
    }

    @Override // p101m5.AbstractC1440f
    /* renamed from: b */
    public final Object mo3464b(int i7) {
        m3607g();
        m3606f();
        int i8 = this.f6840e;
        if (i7 < 0 || i7 >= i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        return m3609i(this.f6839d + i7);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        m3607g();
        m3606f();
        m3610j(this.f6839d, this.f6840e);
    }

    /* renamed from: d */
    public final void m3604d(int i7, Collection collection, int i8) {
        ((AbstractList) this).modCount++;
        C1506a c1506a = this.f6842g;
        if (c1506a != null) {
            c1506a.m3604d(i7, collection, i8);
            this.f6838c = c1506a.f6838c;
            this.f6840e += i8;
        } else {
            m3608h(i7, i8);
            Iterator it = collection.iterator();
            for (int i9 = 0; i9 < i8; i9++) {
                this.f6838c[i7 + i9] = it.next();
            }
        }
    }

    /* renamed from: e */
    public final void m3605e(int i7, Object obj) {
        ((AbstractList) this).modCount++;
        C1506a c1506a = this.f6842g;
        if (c1506a == null) {
            m3608h(i7, 1);
            this.f6838c[i7] = obj;
        } else {
            c1506a.m3605e(i7, obj);
            this.f6838c = c1506a.f6838c;
            this.f6840e++;
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        m3606f();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.f6838c;
            int i7 = this.f6840e;
            if (i7 == list.size()) {
                for (int i8 = 0; i8 < i7; i8++) {
                    if (AbstractC2326h.m5095a(objArr[this.f6839d + i8], list.get(i8))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m3606f() {
        C1506a c1506a = this.f6843h;
        if (c1506a != null && ((AbstractList) c1506a).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    /* renamed from: g */
    public final void m3607g() {
        C1506a c1506a;
        if (this.f6841f || ((c1506a = this.f6843h) != null && c1506a.f6841f)) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        m3606f();
        int i8 = this.f6840e;
        if (i7 < 0 || i7 >= i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        return this.f6838c[this.f6839d + i7];
    }

    /* renamed from: h */
    public final void m3608h(int i7, int i8) {
        int i9 = this.f6840e + i8;
        if (i9 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.f6838c;
        if (i9 > objArr.length) {
            int length = objArr.length;
            int i10 = length + (length >> 1);
            if (i10 - i9 < 0) {
                i10 = i9;
            }
            if (i10 - 2147483639 > 0) {
                i10 = i9 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i10);
            AbstractC2326h.m5098d("copyOf(...)", objArrCopyOf);
            this.f6838c = objArrCopyOf;
        }
        Object[] objArr2 = this.f6838c;
        AbstractC1444j.m3473Y(objArr2, objArr2, i7 + i8, i7, this.f6839d + this.f6840e);
        this.f6840e += i8;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        m3606f();
        Object[] objArr = this.f6838c;
        int i7 = this.f6840e;
        int iHashCode = 1;
        for (int i8 = 0; i8 < i7; i8++) {
            Object obj = objArr[this.f6839d + i8];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    /* renamed from: i */
    public final Object m3609i(int i7) {
        ((AbstractList) this).modCount++;
        C1506a c1506a = this.f6842g;
        if (c1506a != null) {
            this.f6840e--;
            return c1506a.m3609i(i7);
        }
        Object[] objArr = this.f6838c;
        Object obj = objArr[i7];
        int i8 = this.f6840e;
        int i9 = this.f6839d;
        AbstractC1444j.m3473Y(objArr, objArr, i7, i7 + 1, i8 + i9);
        Object[] objArr2 = this.f6838c;
        int i10 = (i9 + this.f6840e) - 1;
        AbstractC2326h.m5099e("<this>", objArr2);
        objArr2[i10] = null;
        this.f6840e--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        m3606f();
        for (int i7 = 0; i7 < this.f6840e; i7++) {
            if (AbstractC2326h.m5095a(this.f6838c[this.f6839d + i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        m3606f();
        return this.f6840e == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    /* renamed from: j */
    public final void m3610j(int i7, int i8) {
        if (i8 > 0) {
            ((AbstractList) this).modCount++;
        }
        C1506a c1506a = this.f6842g;
        if (c1506a != null) {
            c1506a.m3610j(i7, i8);
        } else {
            Object[] objArr = this.f6838c;
            AbstractC1444j.m3473Y(objArr, objArr, i7, i7 + i8, this.f6840e);
            Object[] objArr2 = this.f6838c;
            int i9 = this.f6840e;
            AbstractC2326h.m5099e("<this>", objArr2);
            for (int i10 = i9 - i8; i10 < i9; i10++) {
                objArr2[i10] = null;
            }
        }
        this.f6840e -= i8;
    }

    /* renamed from: k */
    public final int m3611k(int i7, int i8, Collection collection, boolean z6) {
        int iM3611k;
        C1506a c1506a = this.f6842g;
        if (c1506a != null) {
            iM3611k = c1506a.m3611k(i7, i8, collection, z6);
        } else {
            int i9 = 0;
            int i10 = 0;
            while (i9 < i8) {
                int i11 = i7 + i9;
                if (collection.contains(this.f6838c[i11]) == z6) {
                    Object[] objArr = this.f6838c;
                    i9++;
                    objArr[i10 + i7] = objArr[i11];
                    i10++;
                } else {
                    i9++;
                }
            }
            int i12 = i8 - i10;
            Object[] objArr2 = this.f6838c;
            AbstractC1444j.m3473Y(objArr2, objArr2, i7 + i10, i8 + i7, this.f6840e);
            Object[] objArr3 = this.f6838c;
            int i13 = this.f6840e;
            AbstractC2326h.m5099e("<this>", objArr3);
            for (int i14 = i13 - i12; i14 < i13; i14++) {
                objArr3[i14] = null;
            }
            iM3611k = i12;
        }
        if (iM3611k > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f6840e -= iM3611k;
        return iM3611k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        m3606f();
        for (int i7 = this.f6840e - 1; i7 >= 0; i7--) {
            if (AbstractC2326h.m5095a(this.f6838c[this.f6839d + i7], obj)) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        m3607g();
        m3606f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            mo3464b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        m3607g();
        m3606f();
        return m3611k(this.f6839d, this.f6840e, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        m3607g();
        m3606f();
        return m3611k(this.f6839d, this.f6840e, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        m3607g();
        m3606f();
        int i8 = this.f6840e;
        if (i7 < 0 || i7 >= i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        Object[] objArr = this.f6838c;
        int i9 = this.f6839d;
        Object obj2 = objArr[i9 + i7];
        objArr[i9 + i7] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i7, int i8) {
        AbstractC0836a.m2497k(i7, i8, this.f6840e);
        Object[] objArr = this.f6838c;
        int i9 = this.f6839d + i7;
        int i10 = i8 - i7;
        boolean z6 = this.f6841f;
        C1506a c1506a = this.f6843h;
        return new C1506a(objArr, i9, i10, z6, this, c1506a == null ? this : c1506a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        AbstractC2326h.m5099e("destination", objArr);
        m3606f();
        int length = objArr.length;
        int i7 = this.f6840e;
        int i8 = this.f6839d;
        if (length < i7) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f6838c, i8, i7 + i8, objArr.getClass());
            AbstractC2326h.m5098d("copyOfRange(...)", objArrCopyOfRange);
            return objArrCopyOfRange;
        }
        AbstractC1444j.m3473Y(this.f6838c, objArr, 0, i8, i7 + i8);
        int i9 = this.f6840e;
        if (i9 < objArr.length) {
            objArr[i9] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m3606f();
        Object[] objArr = this.f6838c;
        int i7 = this.f6840e;
        StringBuilder sb = new StringBuilder((i7 * 3) + 2);
        sb.append("[");
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[this.f6839d + i8];
            if (obj == this) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string);
        return string;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        m3606f();
        int i8 = this.f6840e;
        if (i7 < 0 || i7 > i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        return new C0425e(this, i7);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        m3607g();
        m3606f();
        int i8 = this.f6840e;
        if (i7 >= 0 && i7 <= i8) {
            m3605e(this.f6839d + i7, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        m3607g();
        m3606f();
        int i8 = this.f6840e;
        if (i7 >= 0 && i7 <= i8) {
            int size = collection.size();
            m3604d(this.f6839d + i7, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        m3606f();
        Object[] objArr = this.f6838c;
        int i7 = this.f6840e;
        int i8 = this.f6839d;
        int i9 = i7 + i8;
        AbstractC2326h.m5099e("<this>", objArr);
        AbstractC1445k.m3517p(i9, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i8, i9);
        AbstractC2326h.m5098d("copyOfRange(...)", objArrCopyOfRange);
        return objArrCopyOfRange;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1506a(int i7) {
        this(new Object[i7], 0, 0, false, null, null);
        if (i7 >= 0) {
            return;
        }
        throw new IllegalArgumentException("capacity must be non-negative.");
    }
}

package p101m5;

import androidx.activity.AbstractC0068h;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.i */
/* loaded from: classes.dex */
public final class C1443i extends AbstractC1440f {

    /* renamed from: f */
    public static final Object[] f6714f = new Object[0];

    /* renamed from: c */
    public int f6715c;

    /* renamed from: d */
    public Object[] f6716d = f6714f;

    /* renamed from: e */
    public int f6717e;

    @Override // p101m5.AbstractC1440f
    /* renamed from: a */
    public final int mo3463a() {
        return this.f6717e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int length;
        int i8 = this.f6717e;
        if (i7 < 0 || i7 > i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        if (i7 == i8) {
            addLast(obj);
            return;
        }
        if (i7 == 0) {
            m3466d(i8 + 1);
            int length2 = this.f6715c;
            if (length2 == 0) {
                Object[] objArr = this.f6716d;
                AbstractC2326h.m5099e("<this>", objArr);
                length2 = objArr.length;
            }
            int i9 = length2 - 1;
            this.f6715c = i9;
            this.f6716d[i9] = obj;
            this.f6717e++;
            return;
        }
        m3466d(i8 + 1);
        int iM3468f = m3468f(this.f6715c + i7);
        int i10 = this.f6717e;
        if (i7 < ((i10 + 1) >> 1)) {
            if (iM3468f == 0) {
                Object[] objArr2 = this.f6716d;
                AbstractC2326h.m5099e("<this>", objArr2);
                length = objArr2.length - 1;
            } else {
                length = iM3468f - 1;
            }
            int length3 = this.f6715c;
            if (length3 == 0) {
                Object[] objArr3 = this.f6716d;
                AbstractC2326h.m5099e("<this>", objArr3);
                length3 = objArr3.length;
            }
            int i11 = length3 - 1;
            int i12 = this.f6715c;
            if (length >= i12) {
                Object[] objArr4 = this.f6716d;
                objArr4[i11] = objArr4[i12];
                AbstractC1444j.m3473Y(objArr4, objArr4, i12, i12 + 1, length + 1);
            } else {
                Object[] objArr5 = this.f6716d;
                AbstractC1444j.m3473Y(objArr5, objArr5, i12 - 1, i12, objArr5.length);
                Object[] objArr6 = this.f6716d;
                objArr6[objArr6.length - 1] = objArr6[0];
                AbstractC1444j.m3473Y(objArr6, objArr6, 0, 1, length + 1);
            }
            this.f6716d[length] = obj;
            this.f6715c = i11;
        } else {
            int iM3468f2 = m3468f(i10 + this.f6715c);
            if (iM3468f < iM3468f2) {
                Object[] objArr7 = this.f6716d;
                AbstractC1444j.m3473Y(objArr7, objArr7, iM3468f + 1, iM3468f, iM3468f2);
            } else {
                Object[] objArr8 = this.f6716d;
                AbstractC1444j.m3473Y(objArr8, objArr8, 1, 0, iM3468f2);
                Object[] objArr9 = this.f6716d;
                objArr9[0] = objArr9[objArr9.length - 1];
                AbstractC1444j.m3473Y(objArr9, objArr9, iM3468f + 1, iM3468f, objArr9.length - 1);
            }
            this.f6716d[iM3468f] = obj;
        }
        this.f6717e++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i7, Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        int i8 = this.f6717e;
        if (i7 < 0 || i7 > i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        if (collection.isEmpty()) {
            return false;
        }
        int i9 = this.f6717e;
        if (i7 == i9) {
            return addAll(collection);
        }
        m3466d(collection.size() + i9);
        int iM3468f = m3468f(this.f6717e + this.f6715c);
        int iM3468f2 = m3468f(this.f6715c + i7);
        int size = collection.size();
        if (i7 >= ((this.f6717e + 1) >> 1)) {
            int i10 = iM3468f2 + size;
            if (iM3468f2 < iM3468f) {
                int i11 = size + iM3468f;
                Object[] objArr = this.f6716d;
                if (i11 <= objArr.length) {
                    AbstractC1444j.m3473Y(objArr, objArr, i10, iM3468f2, iM3468f);
                } else if (i10 >= objArr.length) {
                    AbstractC1444j.m3473Y(objArr, objArr, i10 - objArr.length, iM3468f2, iM3468f);
                } else {
                    int length = iM3468f - (i11 - objArr.length);
                    AbstractC1444j.m3473Y(objArr, objArr, 0, length, iM3468f);
                    Object[] objArr2 = this.f6716d;
                    AbstractC1444j.m3473Y(objArr2, objArr2, i10, iM3468f2, length);
                }
            } else {
                Object[] objArr3 = this.f6716d;
                AbstractC1444j.m3473Y(objArr3, objArr3, size, 0, iM3468f);
                Object[] objArr4 = this.f6716d;
                if (i10 >= objArr4.length) {
                    AbstractC1444j.m3473Y(objArr4, objArr4, i10 - objArr4.length, iM3468f2, objArr4.length);
                } else {
                    AbstractC1444j.m3473Y(objArr4, objArr4, 0, objArr4.length - size, objArr4.length);
                    Object[] objArr5 = this.f6716d;
                    AbstractC1444j.m3473Y(objArr5, objArr5, i10, iM3468f2, objArr5.length - size);
                }
            }
            m3465c(iM3468f2, collection);
            return true;
        }
        int i12 = this.f6715c;
        int length2 = i12 - size;
        if (iM3468f2 < i12) {
            Object[] objArr6 = this.f6716d;
            AbstractC1444j.m3473Y(objArr6, objArr6, length2, i12, objArr6.length);
            if (size >= iM3468f2) {
                Object[] objArr7 = this.f6716d;
                AbstractC1444j.m3473Y(objArr7, objArr7, objArr7.length - size, 0, iM3468f2);
            } else {
                Object[] objArr8 = this.f6716d;
                AbstractC1444j.m3473Y(objArr8, objArr8, objArr8.length - size, 0, size);
                Object[] objArr9 = this.f6716d;
                AbstractC1444j.m3473Y(objArr9, objArr9, 0, size, iM3468f2);
            }
        } else if (length2 >= 0) {
            Object[] objArr10 = this.f6716d;
            AbstractC1444j.m3473Y(objArr10, objArr10, length2, i12, iM3468f2);
        } else {
            Object[] objArr11 = this.f6716d;
            length2 += objArr11.length;
            int i13 = iM3468f2 - i12;
            int length3 = objArr11.length - length2;
            if (length3 >= i13) {
                AbstractC1444j.m3473Y(objArr11, objArr11, length2, i12, iM3468f2);
            } else {
                AbstractC1444j.m3473Y(objArr11, objArr11, length2, i12, i12 + length3);
                Object[] objArr12 = this.f6716d;
                AbstractC1444j.m3473Y(objArr12, objArr12, 0, this.f6715c + length3, iM3468f2);
            }
        }
        this.f6715c = length2;
        int length4 = iM3468f2 - size;
        if (length4 < 0) {
            length4 += this.f6716d.length;
        }
        m3465c(length4, collection);
        return true;
    }

    public final void addLast(Object obj) {
        m3466d(mo3463a() + 1);
        this.f6716d[m3468f(mo3463a() + this.f6715c)] = obj;
        this.f6717e = mo3463a() + 1;
    }

    @Override // p101m5.AbstractC1440f
    /* renamed from: b */
    public final Object mo3464b(int i7) {
        int i8 = this.f6717e;
        if (i7 < 0 || i7 >= i8) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, i8));
        }
        if (i7 == AbstractC1447m.m3543U(this)) {
            if (isEmpty()) {
                throw new NoSuchElementException("ArrayDeque is empty.");
            }
            int iM3468f = m3468f(AbstractC1447m.m3543U(this) + this.f6715c);
            Object[] objArr = this.f6716d;
            Object obj = objArr[iM3468f];
            objArr[iM3468f] = null;
            this.f6717e--;
            return obj;
        }
        if (i7 == 0) {
            return removeFirst();
        }
        int iM3468f2 = m3468f(this.f6715c + i7);
        Object[] objArr2 = this.f6716d;
        Object obj2 = objArr2[iM3468f2];
        if (i7 < (this.f6717e >> 1)) {
            int i9 = this.f6715c;
            if (iM3468f2 >= i9) {
                AbstractC1444j.m3473Y(objArr2, objArr2, i9 + 1, i9, iM3468f2);
            } else {
                AbstractC1444j.m3473Y(objArr2, objArr2, 1, 0, iM3468f2);
                Object[] objArr3 = this.f6716d;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i10 = this.f6715c;
                AbstractC1444j.m3473Y(objArr3, objArr3, i10 + 1, i10, objArr3.length - 1);
            }
            Object[] objArr4 = this.f6716d;
            int i11 = this.f6715c;
            objArr4[i11] = null;
            this.f6715c = m3467e(i11);
        } else {
            int iM3468f3 = m3468f(AbstractC1447m.m3543U(this) + this.f6715c);
            if (iM3468f2 <= iM3468f3) {
                Object[] objArr5 = this.f6716d;
                AbstractC1444j.m3473Y(objArr5, objArr5, iM3468f2, iM3468f2 + 1, iM3468f3 + 1);
            } else {
                Object[] objArr6 = this.f6716d;
                AbstractC1444j.m3473Y(objArr6, objArr6, iM3468f2, iM3468f2 + 1, objArr6.length);
                Object[] objArr7 = this.f6716d;
                objArr7[objArr7.length - 1] = objArr7[0];
                AbstractC1444j.m3473Y(objArr7, objArr7, 0, 1, iM3468f3 + 1);
            }
            this.f6716d[iM3468f3] = null;
        }
        this.f6717e--;
        return obj2;
    }

    /* renamed from: c */
    public final void m3465c(int i7, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f6716d.length;
        while (i7 < length && it.hasNext()) {
            this.f6716d[i7] = it.next();
            i7++;
        }
        int i8 = this.f6715c;
        for (int i9 = 0; i9 < i8 && it.hasNext(); i9++) {
            this.f6716d[i9] = it.next();
        }
        this.f6717e = collection.size() + this.f6717e;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iM3468f = m3468f(this.f6717e + this.f6715c);
        int i7 = this.f6715c;
        if (i7 < iM3468f) {
            AbstractC1444j.m3476b0(this.f6716d, i7, iM3468f);
        } else if (!isEmpty()) {
            Object[] objArr = this.f6716d;
            AbstractC1444j.m3476b0(objArr, this.f6715c, objArr.length);
            AbstractC1444j.m3476b0(this.f6716d, 0, iM3468f);
        }
        this.f6715c = 0;
        this.f6717e = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* renamed from: d */
    public final void m3466d(int i7) {
        if (i7 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f6716d;
        if (i7 <= objArr.length) {
            return;
        }
        if (objArr == f6714f) {
            if (i7 < 10) {
                i7 = 10;
            }
            this.f6716d = new Object[i7];
            return;
        }
        int length = objArr.length;
        int i8 = length + (length >> 1);
        if (i8 - i7 < 0) {
            i8 = i7;
        }
        if (i8 - 2147483639 > 0) {
            i8 = i7 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i8];
        AbstractC1444j.m3473Y(objArr, objArr2, 0, this.f6715c, objArr.length);
        Object[] objArr3 = this.f6716d;
        int length2 = objArr3.length;
        int i9 = this.f6715c;
        AbstractC1444j.m3473Y(objArr3, objArr2, length2 - i9, 0, i9);
        this.f6715c = 0;
        this.f6716d = objArr2;
    }

    /* renamed from: e */
    public final int m3467e(int i7) {
        AbstractC2326h.m5099e("<this>", this.f6716d);
        if (i7 == r0.length - 1) {
            return 0;
        }
        return i7 + 1;
    }

    /* renamed from: f */
    public final int m3468f(int i7) {
        Object[] objArr = this.f6716d;
        return i7 >= objArr.length ? i7 - objArr.length : i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        int iMo3463a = mo3463a();
        if (i7 < 0 || i7 >= iMo3463a) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, iMo3463a));
        }
        return this.f6716d[m3468f(this.f6715c + i7)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i7;
        int iM3468f = m3468f(mo3463a() + this.f6715c);
        int length = this.f6715c;
        if (length < iM3468f) {
            while (length < iM3468f) {
                if (AbstractC2326h.m5095a(obj, this.f6716d[length])) {
                    i7 = this.f6715c;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM3468f) {
            return -1;
        }
        int length2 = this.f6716d.length;
        while (true) {
            if (length >= length2) {
                for (int i8 = 0; i8 < iM3468f; i8++) {
                    if (AbstractC2326h.m5095a(obj, this.f6716d[i8])) {
                        length = i8 + this.f6716d.length;
                        i7 = this.f6715c;
                    }
                }
                return -1;
            }
            if (AbstractC2326h.m5095a(obj, this.f6716d[length])) {
                i7 = this.f6715c;
                break;
            }
            length++;
        }
        return length - i7;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return mo3463a() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i7;
        int iM3468f = m3468f(this.f6717e + this.f6715c);
        int i8 = this.f6715c;
        if (i8 < iM3468f) {
            length = iM3468f - 1;
            if (i8 <= length) {
                while (!AbstractC2326h.m5095a(obj, this.f6716d[length])) {
                    if (length != i8) {
                        length--;
                    }
                }
                i7 = this.f6715c;
                return length - i7;
            }
            return -1;
        }
        if (i8 > iM3468f) {
            int i9 = iM3468f - 1;
            while (true) {
                if (-1 >= i9) {
                    Object[] objArr = this.f6716d;
                    AbstractC2326h.m5099e("<this>", objArr);
                    length = objArr.length - 1;
                    int i10 = this.f6715c;
                    if (i10 <= length) {
                        while (!AbstractC2326h.m5095a(obj, this.f6716d[length])) {
                            if (length != i10) {
                                length--;
                            }
                        }
                        i7 = this.f6715c;
                    }
                } else {
                    if (AbstractC2326h.m5095a(obj, this.f6716d[i9])) {
                        length = i9 + this.f6716d.length;
                        i7 = this.f6715c;
                        break;
                    }
                    i9--;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        mo3464b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iM3468f;
        AbstractC2326h.m5099e("elements", collection);
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.f6716d.length != 0) {
            int iM3468f2 = m3468f(this.f6717e + this.f6715c);
            int i7 = this.f6715c;
            if (i7 < iM3468f2) {
                iM3468f = i7;
                while (i7 < iM3468f2) {
                    Object obj = this.f6716d[i7];
                    if (collection.contains(obj)) {
                        z6 = true;
                    } else {
                        this.f6716d[iM3468f] = obj;
                        iM3468f++;
                    }
                    i7++;
                }
                AbstractC1444j.m3476b0(this.f6716d, iM3468f, iM3468f2);
            } else {
                int length = this.f6716d.length;
                boolean z7 = false;
                int i8 = i7;
                while (i7 < length) {
                    Object[] objArr = this.f6716d;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (collection.contains(obj2)) {
                        z7 = true;
                    } else {
                        this.f6716d[i8] = obj2;
                        i8++;
                    }
                    i7++;
                }
                iM3468f = m3468f(i8);
                for (int i9 = 0; i9 < iM3468f2; i9++) {
                    Object[] objArr2 = this.f6716d;
                    Object obj3 = objArr2[i9];
                    objArr2[i9] = null;
                    if (collection.contains(obj3)) {
                        z7 = true;
                    } else {
                        this.f6716d[iM3468f] = obj3;
                        iM3468f = m3467e(iM3468f);
                    }
                }
                z6 = z7;
            }
            if (z6) {
                int length2 = iM3468f - this.f6715c;
                if (length2 < 0) {
                    length2 += this.f6716d.length;
                }
                this.f6717e = length2;
            }
        }
        return z6;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f6716d;
        int i7 = this.f6715c;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f6715c = m3467e(i7);
        this.f6717e = mo3463a() - 1;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iM3468f;
        AbstractC2326h.m5099e("elements", collection);
        boolean z6 = false;
        z6 = false;
        z6 = false;
        if (!isEmpty() && this.f6716d.length != 0) {
            int iM3468f2 = m3468f(this.f6717e + this.f6715c);
            int i7 = this.f6715c;
            if (i7 < iM3468f2) {
                iM3468f = i7;
                while (i7 < iM3468f2) {
                    Object obj = this.f6716d[i7];
                    if (collection.contains(obj)) {
                        this.f6716d[iM3468f] = obj;
                        iM3468f++;
                    } else {
                        z6 = true;
                    }
                    i7++;
                }
                AbstractC1444j.m3476b0(this.f6716d, iM3468f, iM3468f2);
            } else {
                int length = this.f6716d.length;
                boolean z7 = false;
                int i8 = i7;
                while (i7 < length) {
                    Object[] objArr = this.f6716d;
                    Object obj2 = objArr[i7];
                    objArr[i7] = null;
                    if (collection.contains(obj2)) {
                        this.f6716d[i8] = obj2;
                        i8++;
                    } else {
                        z7 = true;
                    }
                    i7++;
                }
                iM3468f = m3468f(i8);
                for (int i9 = 0; i9 < iM3468f2; i9++) {
                    Object[] objArr2 = this.f6716d;
                    Object obj3 = objArr2[i9];
                    objArr2[i9] = null;
                    if (collection.contains(obj3)) {
                        this.f6716d[iM3468f] = obj3;
                        iM3468f = m3467e(iM3468f);
                    } else {
                        z7 = true;
                    }
                }
                z6 = z7;
            }
            if (z6) {
                int length2 = iM3468f - this.f6715c;
                if (length2 < 0) {
                    length2 += this.f6716d.length;
                }
                this.f6717e = length2;
            }
        }
        return z6;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        int iMo3463a = mo3463a();
        if (i7 < 0 || i7 >= iMo3463a) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, iMo3463a));
        }
        int iM3468f = m3468f(this.f6715c + i7);
        Object[] objArr = this.f6716d;
        Object obj2 = objArr[iM3468f];
        objArr[iM3468f] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo3463a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) throws NegativeArraySizeException {
        AbstractC2326h.m5099e("array", objArr);
        int length = objArr.length;
        int i7 = this.f6717e;
        if (length < i7) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i7);
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>", objNewInstance);
            objArr = (Object[]) objNewInstance;
        }
        int iM3468f = m3468f(this.f6717e + this.f6715c);
        int i8 = this.f6715c;
        if (i8 < iM3468f) {
            AbstractC1444j.m3475a0(this.f6716d, objArr, i8, iM3468f, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f6716d;
            AbstractC1444j.m3473Y(objArr2, objArr, 0, this.f6715c, objArr2.length);
            Object[] objArr3 = this.f6716d;
            AbstractC1444j.m3473Y(objArr3, objArr, objArr3.length - this.f6715c, 0, iM3468f);
        }
        int i9 = this.f6717e;
        if (i9 < objArr.length) {
            objArr[i9] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        if (collection.isEmpty()) {
            return false;
        }
        m3466d(collection.size() + mo3463a());
        m3465c(m3468f(mo3463a() + this.f6715c), collection);
        return true;
    }
}

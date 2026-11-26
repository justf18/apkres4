package p126q;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p007a6.InterfaceC0052b;
import p007a6.InterfaceC0055e;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1445k;
import p101m5.AbstractC1446l;
import p134r.AbstractC1731a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.g */
/* loaded from: classes.dex */
public final class C1660g implements Collection, Set, InterfaceC0052b, InterfaceC0055e {

    /* renamed from: c */
    public int[] f7190c = AbstractC1731a.f7423a;

    /* renamed from: d */
    public Object[] f7191d = AbstractC1731a.f7425c;

    /* renamed from: e */
    public int f7192e;

    public C1660g(int i7) {
        if (i7 > 0) {
            AbstractC1664k.m3893a(this, i7);
        }
    }

    /* renamed from: a */
    public final Object m3885a(int i7) {
        int i8 = this.f7192e;
        Object[] objArr = this.f7191d;
        Object obj = objArr[i7];
        if (i8 <= 1) {
            clear();
            return obj;
        }
        int i9 = i8 - 1;
        int[] iArr = this.f7190c;
        if (iArr.length <= 8 || i8 >= iArr.length / 3) {
            if (i7 < i9) {
                int i10 = i7 + 1;
                AbstractC1444j.m3472X(i7, i10, i8, iArr, iArr);
                Object[] objArr2 = this.f7191d;
                AbstractC1444j.m3473Y(objArr2, objArr2, i7, i10, i8);
            }
            this.f7191d[i9] = null;
        } else {
            int i11 = i8 > 8 ? i8 + (i8 >> 1) : 8;
            int[] iArr2 = new int[i11];
            this.f7190c = iArr2;
            this.f7191d = new Object[i11];
            if (i7 > 0) {
                AbstractC1444j.m3474Z(i7, 6, iArr, iArr2);
                AbstractC1444j.m3475a0(objArr, this.f7191d, 0, i7, 6);
            }
            if (i7 < i9) {
                int i12 = i7 + 1;
                AbstractC1444j.m3472X(i7, i12, i8, iArr, this.f7190c);
                AbstractC1444j.m3473Y(objArr, this.f7191d, i7, i12, i8);
            }
        }
        if (i8 != this.f7192e) {
            throw new ConcurrentModificationException();
        }
        this.f7192e = i9;
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i7;
        int iM3894b;
        int i8 = this.f7192e;
        if (obj == null) {
            iM3894b = AbstractC1664k.m3894b(this, null, 0);
            i7 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i7 = iHashCode;
            iM3894b = AbstractC1664k.m3894b(this, obj, iHashCode);
        }
        if (iM3894b >= 0) {
            return false;
        }
        int i9 = ~iM3894b;
        int[] iArr = this.f7190c;
        if (i8 >= iArr.length) {
            int i10 = 8;
            if (i8 >= 8) {
                i10 = (i8 >> 1) + i8;
            } else if (i8 < 4) {
                i10 = 4;
            }
            Object[] objArr = this.f7191d;
            int[] iArr2 = new int[i10];
            this.f7190c = iArr2;
            this.f7191d = new Object[i10];
            if (i8 != this.f7192e) {
                throw new ConcurrentModificationException();
            }
            if (iArr2.length != 0) {
                AbstractC1444j.m3474Z(iArr.length, 6, iArr, iArr2);
                AbstractC1444j.m3475a0(objArr, this.f7191d, 0, objArr.length, 6);
            }
        }
        if (i9 < i8) {
            int[] iArr3 = this.f7190c;
            int i11 = i9 + 1;
            AbstractC1444j.m3472X(i11, i9, i8, iArr3, iArr3);
            Object[] objArr2 = this.f7191d;
            AbstractC1444j.m3473Y(objArr2, objArr2, i11, i9, i8);
        }
        int i12 = this.f7192e;
        if (i8 == i12) {
            int[] iArr4 = this.f7190c;
            if (i9 < iArr4.length) {
                iArr4[i9] = i7;
                this.f7191d[i9] = obj;
                this.f7192e = i12 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        int size = collection.size() + this.f7192e;
        int i7 = this.f7192e;
        int[] iArr = this.f7190c;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f7191d;
            int[] iArr2 = new int[size];
            this.f7190c = iArr2;
            this.f7191d = new Object[size];
            if (i7 > 0) {
                AbstractC1444j.m3474Z(i7, 6, iArr, iArr2);
                AbstractC1444j.m3475a0(objArr, this.f7191d, 0, this.f7192e, 6);
            }
        }
        if (this.f7192e != i7) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f7192e != 0) {
            this.f7190c = AbstractC1731a.f7423a;
            this.f7191d = AbstractC1731a.f7425c;
            this.f7192e = 0;
        }
        if (this.f7192e != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? AbstractC1664k.m3894b(this, null, 0) : AbstractC1664k.m3894b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.f7192e != ((Set) obj).size()) {
            return false;
        }
        try {
            int i7 = this.f7192e;
            for (int i8 = 0; i8 < i7; i8++) {
                if (!((Set) obj).contains(this.f7191d[i8])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f7190c;
        int i7 = this.f7192e;
        int i8 = 0;
        for (int i9 = 0; i9 < i7; i9++) {
            i8 += iArr[i9];
        }
        return i8;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f7192e <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C1655b(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM3894b = obj == null ? AbstractC1664k.m3894b(this, null, 0) : AbstractC1664k.m3894b(this, obj, obj.hashCode());
        if (iM3894b < 0) {
            return false;
        }
        m3885a(iM3894b);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        AbstractC2326h.m5099e("elements", collection);
        boolean z6 = false;
        for (int i7 = this.f7192e - 1; -1 < i7; i7--) {
            if (!AbstractC1446l.m3528b0(collection, this.f7191d[i7])) {
                m3885a(i7);
                z6 = true;
            }
        }
        return z6;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f7192e;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.f7191d;
        int i7 = this.f7192e;
        AbstractC2326h.m5099e("<this>", objArr);
        AbstractC1445k.m3517p(i7, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, 0, i7);
        AbstractC2326h.m5098d("copyOfRange(...)", objArrCopyOfRange);
        return objArrCopyOfRange;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f7192e * 14);
        sb.append('{');
        int i7 = this.f7192e;
        for (int i8 = 0; i8 < i7; i8++) {
            if (i8 > 0) {
                sb.append(", ");
            }
            Object obj = this.f7191d[i8];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        AbstractC2326h.m5098d("StringBuilder(capacity).…builderAction).toString()", string);
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        AbstractC2326h.m5099e("array", objArr);
        int i7 = this.f7192e;
        if (objArr.length < i7) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i7);
        } else if (objArr.length > i7) {
            objArr[i7] = null;
        }
        AbstractC1444j.m3473Y(this.f7191d, objArr, 0, 0, this.f7192e);
        return objArr;
    }
}

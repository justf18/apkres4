package p010b0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p000a.AbstractC0000a;
import p007a6.InterfaceC0053c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b0.e */
/* loaded from: classes.dex */
public final class C0413e implements List, InterfaceC0053c {

    /* renamed from: c */
    public final C0416h f2323c;

    public C0413e(C0416h c0416h) {
        this.f2323c = c0416h;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f2323c.m1427b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        C0416h c0416h = this.f2323c;
        return c0416h.m1429d(c0416h.f2331e, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f2323c.m1431f();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2323c.m1432g(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        C0416h c0416h = this.f2323c;
        c0416h.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!c0416h.m1432g(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        AbstractC0000a.m12c(i7, this);
        return this.f2323c.f2329c[i7];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        C0416h c0416h = this.f2323c;
        int i7 = c0416h.f2331e;
        if (i7 <= 0) {
            return -1;
        }
        Object[] objArr = c0416h.f2329c;
        int i8 = 0;
        while (!AbstractC2326h.m5095a(obj, objArr[i8])) {
            i8++;
            if (i8 >= i7) {
                return -1;
            }
        }
        return i8;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2323c.f2331e == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0415g(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        C0416h c0416h = this.f2323c;
        int i7 = c0416h.f2331e;
        if (i7 <= 0) {
            return -1;
        }
        int i8 = i7 - 1;
        Object[] objArr = c0416h.f2329c;
        while (!AbstractC2326h.m5095a(obj, objArr[i8])) {
            i8--;
            if (i8 < 0) {
                return -1;
            }
        }
        return i8;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0415g(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i7;
        C0416h c0416h = this.f2323c;
        int i8 = c0416h.f2331e;
        if (i8 <= 0) {
            i7 = -1;
            break;
        }
        Object[] objArr = c0416h.f2329c;
        i7 = 0;
        while (!AbstractC2326h.m5095a(obj, objArr[i7])) {
            i7++;
            if (i7 >= i8) {
                i7 = -1;
                break;
            }
        }
        if (i7 < 0) {
            return false;
        }
        c0416h.m1435j(i7);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i7;
        if (!collection.isEmpty()) {
            C0416h c0416h = this.f2323c;
            int i8 = c0416h.f2331e;
            for (Object obj : collection) {
                int i9 = c0416h.f2331e;
                if (i9 <= 0) {
                    i7 = -1;
                    break;
                }
                Object[] objArr = c0416h.f2329c;
                i7 = 0;
                while (!AbstractC2326h.m5095a(obj, objArr[i7])) {
                    i7++;
                    if (i7 >= i9) {
                        i7 = -1;
                        break;
                    }
                }
                if (i7 >= 0) {
                    c0416h.m1435j(i7);
                }
            }
            if (i8 != c0416h.f2331e) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C0416h c0416h = this.f2323c;
        int i7 = c0416h.f2331e;
        for (int i8 = i7 - 1; -1 < i8; i8--) {
            if (!collection.contains(c0416h.f2329c[i8])) {
                c0416h.m1435j(i8);
            }
        }
        return i7 != c0416h.f2331e;
    }

    @Override // java.util.List
    public final Object set(int i7, Object obj) {
        AbstractC0000a.m12c(i7, this);
        Object[] objArr = this.f2323c.f2329c;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2323c.f2331e;
    }

    @Override // java.util.List
    public final List subList(int i7, int i8) {
        AbstractC0000a.m13d(i7, i8, this);
        return new C0414f(i7, i8, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC2326h.m5103i(this);
    }

    @Override // java.util.List
    public final void add(int i7, Object obj) {
        this.f2323c.m1426a(i7, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        return new C0415g(i7, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC2326h.m5104j(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        return this.f2323c.m1429d(i7, collection);
    }

    @Override // java.util.List
    public final Object remove(int i7) {
        AbstractC0000a.m12c(i7, this);
        return this.f2323c.m1435j(i7);
    }
}

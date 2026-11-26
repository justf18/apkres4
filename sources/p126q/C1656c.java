package p126q;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.c */
/* loaded from: classes.dex */
public final class C1656c implements Set {

    /* renamed from: c */
    public final /* synthetic */ C1659f f7181c;

    public C1656c(C1659f c1659f) {
        this.f7181c = c1659f;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f7181c.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f7181c.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f7181c.m3883j(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        C1659f c1659f = this.f7181c;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (c1659f.f7234e == set.size()) {
                return c1659f.m3883j(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        C1659f c1659f = this.f7181c;
        int iHashCode = 0;
        for (int i7 = c1659f.f7234e - 1; i7 >= 0; i7--) {
            Object objM3937f = c1659f.m3937f(i7);
            iHashCode += objM3937f == null ? 0 : objM3937f.hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f7181c.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1655b(this.f7181c, 0);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        C1659f c1659f = this.f7181c;
        int iM3935d = c1659f.m3935d(obj);
        if (iM3935d < 0) {
            return false;
        }
        c1659f.m3938g(iM3935d);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        return this.f7181c.m3884k(collection);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1659f c1659f = this.f7181c;
        int i7 = c1659f.f7234e;
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            if (!collection.contains(c1659f.m3937f(i8))) {
                c1659f.m3938g(i8);
            }
        }
        return i7 != c1659f.f7234e;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f7181c.f7234e;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        C1659f c1659f = this.f7181c;
        int i7 = c1659f.f7234e;
        Object[] objArr = new Object[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = c1659f.m3937f(i8);
        }
        return objArr;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1659f c1659f = this.f7181c;
        int i7 = c1659f.f7234e;
        if (objArr.length < i7) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i7);
        }
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = c1659f.m3937f(i8);
        }
        if (objArr.length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }
}

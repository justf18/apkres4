package p126q;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.e */
/* loaded from: classes.dex */
public final class C1658e implements Collection {

    /* renamed from: c */
    public final /* synthetic */ C1659f f7186c;

    public C1658e(C1659f c1659f) {
        this.f7186c = c1659f;
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final void clear() {
        this.f7186c.clear();
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        return this.f7186c.m3932a(obj) >= 0;
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f7186c.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C1655b(this.f7186c, 1);
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        C1659f c1659f = this.f7186c;
        int iM3932a = c1659f.m3932a(obj);
        if (iM3932a < 0) {
            return false;
        }
        c1659f.m3938g(iM3932a);
        return true;
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        C1659f c1659f = this.f7186c;
        int i7 = c1659f.f7234e;
        int i8 = 0;
        boolean z6 = false;
        while (i8 < i7) {
            if (collection.contains(c1659f.m3940i(i8))) {
                c1659f.m3938g(i8);
                i8--;
                i7--;
                z6 = true;
            }
            i8++;
        }
        return z6;
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        C1659f c1659f = this.f7186c;
        int i7 = c1659f.f7234e;
        int i8 = 0;
        boolean z6 = false;
        while (i8 < i7) {
            if (!collection.contains(c1659f.m3940i(i8))) {
                c1659f.m3938g(i8);
                i8--;
                i7--;
                z6 = true;
            }
            i8++;
        }
        return z6;
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f7186c.f7234e;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        C1659f c1659f = this.f7186c;
        int i7 = c1659f.f7234e;
        Object[] objArr = new Object[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = c1659f.m3940i(i8);
        }
        return objArr;
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        C1659f c1659f = this.f7186c;
        int i7 = c1659f.f7234e;
        if (objArr.length < i7) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i7);
        }
        for (int i8 = 0; i8 < i7; i8++) {
            objArr[i8] = c1659f.m3940i(i8);
        }
        if (objArr.length > i7) {
            objArr[i7] = null;
        }
        return objArr;
    }
}

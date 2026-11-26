package p010b0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p000a.AbstractC0000a;
import p007a6.InterfaceC0053c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b0.f */
/* loaded from: classes.dex */
public final class C0414f implements List, InterfaceC0053c {

    /* renamed from: c */
    public final Object f2324c;

    /* renamed from: d */
    public final int f2325d;

    /* renamed from: e */
    public int f2326e;

    public C0414f(int i7, int i8, List list) {
        this.f2324c = list;
        this.f2325d = i7;
        this.f2326e = i8;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i7 = this.f2326e;
        this.f2326e = i7 + 1;
        this.f2324c.add(i7, obj);
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        this.f2324c.addAll(i7 + this.f2325d, collection);
        this.f2326e = collection.size() + this.f2326e;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i7 = this.f2326e - 1;
        int i8 = this.f2325d;
        if (i8 <= i7) {
            while (true) {
                this.f2324c.remove(i7);
                if (i7 == i8) {
                    break;
                } else {
                    i7--;
                }
            }
        }
        this.f2326e = i8;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        int i7 = this.f2326e;
        for (int i8 = this.f2325d; i8 < i7; i8++) {
            if (AbstractC2326h.m5095a(this.f2324c.get(i8), obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object get(int i7) {
        AbstractC0000a.m12c(i7, this);
        return this.f2324c.get(i7 + this.f2325d);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int indexOf(Object obj) {
        int i7 = this.f2326e;
        int i8 = this.f2325d;
        for (int i9 = i8; i9 < i7; i9++) {
            if (AbstractC2326h.m5095a(this.f2324c.get(i9), obj)) {
                return i9 - i8;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2326e == this.f2325d;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0415g(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        int i7 = this.f2326e - 1;
        int i8 = this.f2325d;
        if (i8 > i7) {
            return -1;
        }
        while (!AbstractC2326h.m5095a(this.f2324c.get(i7), obj)) {
            if (i7 == i8) {
                return -1;
            }
            i7--;
        }
        return i7 - i8;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0415g(0, this);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i7 = this.f2326e;
        for (int i8 = this.f2325d; i8 < i7; i8++) {
            ?? r22 = this.f2324c;
            if (AbstractC2326h.m5095a(r22.get(i8), obj)) {
                r22.remove(i8);
                this.f2326e--;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i7 = this.f2326e;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return i7 != this.f2326e;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i7 = this.f2326e;
        int i8 = i7 - 1;
        int i9 = this.f2325d;
        if (i9 <= i8) {
            while (true) {
                ?? r32 = this.f2324c;
                if (!collection.contains(r32.get(i8))) {
                    r32.remove(i8);
                    this.f2326e--;
                }
                if (i8 == i9) {
                    break;
                }
                i8--;
            }
        }
        return i7 != this.f2326e;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object set(int i7, Object obj) {
        AbstractC0000a.m12c(i7, this);
        return this.f2324c.set(i7 + this.f2325d, obj);
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2326e - this.f2325d;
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

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final void add(int i7, Object obj) {
        this.f2324c.add(i7 + this.f2325d, obj);
        this.f2326e++;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        return new C0415g(i7, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC2326h.m5104j(this, objArr);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        this.f2324c.addAll(this.f2326e, collection);
        this.f2326e = collection.size() + this.f2326e;
        return collection.size() > 0;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.List
    public final Object remove(int i7) {
        AbstractC0000a.m12c(i7, this);
        this.f2326e--;
        return this.f2324c.remove(i7 + this.f2325d);
    }
}

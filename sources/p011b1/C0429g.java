package p011b1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p007a6.InterfaceC0051a;
import p081k0.AbstractC1173c;
import p101m5.AbstractC1447m;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.g */
/* loaded from: classes.dex */
public final class C0429g implements List, InterfaceC0051a {

    /* renamed from: c */
    public Object[] f2383c = new Object[16];

    /* renamed from: d */
    public long[] f2384d = new long[16];

    /* renamed from: e */
    public int f2385e = -1;

    /* renamed from: f */
    public int f2386f;

    /* renamed from: a */
    public final long m1485a() {
        long jM1593a = AbstractC0459v.m1593a(Float.POSITIVE_INFINITY, false);
        int i7 = this.f2385e + 1;
        int iM3543U = AbstractC1447m.m3543U(this);
        if (i7 <= iM3543U) {
            while (true) {
                long j7 = this.f2384d[i7];
                if (AbstractC0459v.m1600h(j7, jM1593a) < 0) {
                    jM1593a = j7;
                }
                if (Float.intBitsToFloat((int) (jM1593a >> 32)) < 0.0f && ((int) (4294967295L & jM1593a)) != 0) {
                    return jM1593a;
                }
                if (i7 == iM3543U) {
                    break;
                }
                i7++;
            }
        }
        return jM1593a;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i7, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i7, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* renamed from: b */
    public final void m1486b(AbstractC1173c abstractC1173c, float f7, boolean z6, InterfaceC2208a interfaceC2208a) {
        int i7 = this.f2385e;
        int i8 = i7 + 1;
        this.f2385e = i8;
        Object[] objArr = this.f2383c;
        if (i8 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
            this.f2383c = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f2384d, length);
            AbstractC2326h.m5098d("copyOf(this, newSize)", jArrCopyOf);
            this.f2384d = jArrCopyOf;
        }
        Object[] objArr2 = this.f2383c;
        int i9 = this.f2385e;
        objArr2[i9] = abstractC1173c;
        this.f2384d[i9] = AbstractC0459v.m1593a(f7, z6);
        m1487c();
        interfaceC2208a.invoke();
        this.f2385e = i7;
    }

    /* renamed from: c */
    public final void m1487c() {
        int i7 = this.f2385e + 1;
        int iM3543U = AbstractC1447m.m3543U(this);
        if (i7 <= iM3543U) {
            while (true) {
                this.f2383c[i7] = null;
                if (i7 == iM3543U) {
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.f2386f = this.f2385e + 1;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f2385e = -1;
        m1487c();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof AbstractC1173c) && indexOf((AbstractC1173c) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((AbstractC1173c) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i7) {
        Object obj = this.f2383c[i7];
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj);
        return (AbstractC1173c) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof AbstractC1173c)) {
            return -1;
        }
        AbstractC1173c abstractC1173c = (AbstractC1173c) obj;
        int iM3543U = AbstractC1447m.m3543U(this);
        if (iM3543U >= 0) {
            int i7 = 0;
            while (!AbstractC2326h.m5095a(this.f2383c[i7], abstractC1173c)) {
                if (i7 != iM3543U) {
                    i7++;
                }
            }
            return i7;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f2386f == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C0425e(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof AbstractC1173c)) {
            return -1;
        }
        AbstractC1173c abstractC1173c = (AbstractC1173c) obj;
        for (int iM3543U = AbstractC1447m.m3543U(this); -1 < iM3543U; iM3543U--) {
            if (AbstractC2326h.m5095a(this.f2383c[iM3543U], abstractC1173c)) {
                return iM3543U;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new C0425e(this, 0, 7);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f2386f;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i7, int i8) {
        return new C0427f(this, i7, i8);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return AbstractC2326h.m5103i(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i7) {
        return new C0425e(this, i7, 6);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return AbstractC2326h.m5104j(this, objArr);
    }
}

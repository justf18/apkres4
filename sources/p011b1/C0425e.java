package p011b1;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;
import p081k0.AbstractC1173c;
import p109n5.C1506a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.e */
/* loaded from: classes.dex */
public final class C0425e implements ListIterator, InterfaceC0051a {

    /* renamed from: c */
    public final /* synthetic */ int f2364c;

    /* renamed from: d */
    public int f2365d;

    /* renamed from: e */
    public int f2366e;

    /* renamed from: f */
    public int f2367f;

    /* renamed from: g */
    public final Object f2368g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0425e(C0429g c0429g, int i7, int i8) {
        this(c0429g, (i8 & 1) != 0 ? 0 : i7, 0, c0429g.f2386f);
        this.f2364c = 0;
    }

    /* renamed from: a */
    public void m1468a() {
        if (((AbstractList) ((C1506a) this.f2368g)).modCount != this.f2367f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f2364c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                m1468a();
                C1506a c1506a = (C1506a) this.f2368g;
                int i7 = this.f2365d;
                this.f2365d = i7 + 1;
                c1506a.add(i7, obj);
                this.f2366e = -1;
                this.f2367f = ((AbstractList) c1506a).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2364c) {
            case 0:
                if (this.f2365d < this.f2367f) {
                }
                break;
            default:
                if (this.f2365d < ((C1506a) this.f2368g).f6840e) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f2364c) {
            case 0:
                if (this.f2365d > this.f2366e) {
                }
                break;
            default:
                if (this.f2365d > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f2364c) {
            case 0:
                Object[] objArr = ((C0429g) this.f2368g).f2383c;
                int i7 = this.f2365d;
                this.f2365d = i7 + 1;
                Object obj = objArr[i7];
                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj);
                return (AbstractC1173c) obj;
            default:
                m1468a();
                int i8 = this.f2365d;
                C1506a c1506a = (C1506a) this.f2368g;
                if (i8 >= c1506a.f6840e) {
                    throw new NoSuchElementException();
                }
                this.f2365d = i8 + 1;
                this.f2366e = i8;
                return c1506a.f6838c[c1506a.f6839d + i8];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f2364c) {
            case 0:
                return this.f2365d - this.f2366e;
            default:
                return this.f2365d;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f2364c) {
            case 0:
                Object[] objArr = ((C0429g) this.f2368g).f2383c;
                int i7 = this.f2365d - 1;
                this.f2365d = i7;
                Object obj = objArr[i7];
                AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.Modifier.Node", obj);
                return (AbstractC1173c) obj;
            default:
                m1468a();
                int i8 = this.f2365d;
                if (i8 <= 0) {
                    throw new NoSuchElementException();
                }
                int i9 = i8 - 1;
                this.f2365d = i9;
                this.f2366e = i9;
                C1506a c1506a = (C1506a) this.f2368g;
                return c1506a.f6838c[c1506a.f6839d + i9];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i7;
        switch (this.f2364c) {
            case 0:
                i7 = this.f2365d - this.f2366e;
                break;
            default:
                i7 = this.f2365d;
                break;
        }
        return i7 - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f2364c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                C1506a c1506a = (C1506a) this.f2368g;
                m1468a();
                int i7 = this.f2366e;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                c1506a.mo3464b(i7);
                this.f2365d = this.f2366e;
                this.f2366e = -1;
                this.f2367f = ((AbstractList) c1506a).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f2364c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                m1468a();
                int i7 = this.f2366e;
                if (i7 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((C1506a) this.f2368g).set(i7, obj);
                return;
        }
    }

    public C0425e(C0429g c0429g, int i7, int i8, int i9) {
        this.f2364c = 0;
        this.f2368g = c0429g;
        this.f2365d = i7;
        this.f2366e = i8;
        this.f2367f = i9;
    }

    public C0425e(C1506a c1506a, int i7) {
        this.f2364c = 1;
        this.f2368g = c1506a;
        this.f2365d = i7;
        this.f2366e = -1;
        this.f2367f = ((AbstractList) c1506a).modCount;
    }
}

package p010b0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;
import p055g6.C0877b;
import p101m5.AbstractC1438d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b0.b */
/* loaded from: classes.dex */
public class C0410b implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final /* synthetic */ int f2317c;

    /* renamed from: d */
    public int f2318d;

    /* renamed from: e */
    public final Object f2319e;

    public /* synthetic */ C0410b(int i7, Object obj) {
        this.f2317c = i7;
        this.f2319e = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f2317c) {
            case 0:
                return this.f2318d < ((C0412d) this.f2319e).f2321c;
            case 1:
                Iterator it = (Iterator) this.f2319e;
                while (this.f2318d > 0 && it.hasNext()) {
                    it.next();
                    this.f2318d--;
                }
                return it.hasNext();
            case 2:
                return this.f2318d < ((AbstractC1438d) this.f2319e).mo2190a();
            default:
                return this.f2318d < ((Object[]) this.f2319e).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f2317c) {
            case 0:
                Object[] objArr = ((C0412d) this.f2319e).f2322d;
                int i7 = this.f2318d;
                this.f2318d = i7 + 1;
                Object obj = objArr[i7];
                AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj);
                return obj;
            case 1:
                Iterator it = (Iterator) this.f2319e;
                while (this.f2318d > 0 && it.hasNext()) {
                    it.next();
                    this.f2318d--;
                }
                return it.next();
            case 2:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                AbstractC1438d abstractC1438d = (AbstractC1438d) this.f2319e;
                int i8 = this.f2318d;
                this.f2318d = i8 + 1;
                return abstractC1438d.get(i8);
            default:
                try {
                    Object[] objArr2 = (Object[]) this.f2319e;
                    int i9 = this.f2318d;
                    this.f2318d = i9 + 1;
                    return objArr2[i9];
                } catch (ArrayIndexOutOfBoundsException e7) {
                    this.f2318d--;
                    throw new NoSuchElementException(e7.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f2317c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C0410b(Object[] objArr) {
        this.f2317c = 3;
        AbstractC2326h.m5099e("array", objArr);
        this.f2319e = objArr;
    }

    public C0410b(C0877b c0877b) {
        this.f2317c = 1;
        this.f2319e = c0877b.f5301a.iterator();
        this.f2318d = c0877b.f5302b;
    }
}

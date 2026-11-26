package p187z;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.d0 */
/* loaded from: classes.dex */
public final class C2224d0 implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final C2258o1 f9099c;

    /* renamed from: d */
    public final int f9100d;

    /* renamed from: e */
    public int f9101e;

    /* renamed from: f */
    public final int f9102f;

    public C2224d0(C2258o1 c2258o1, int i7, int i8) {
        this.f9099c = c2258o1;
        this.f9100d = i8;
        this.f9101e = i7;
        this.f9102f = c2258o1.f9270i;
        if (c2258o1.f9269h) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f9101e < this.f9100d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C2258o1 c2258o1 = this.f9099c;
        int i7 = c2258o1.f9270i;
        int i8 = this.f9102f;
        if (i7 != i8) {
            throw new ConcurrentModificationException();
        }
        int i9 = this.f9101e;
        this.f9101e = AbstractC2253n.m4964f(c2258o1.f9264c, i9) + i9;
        return new C2261p1(c2258o1, i9, i8);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

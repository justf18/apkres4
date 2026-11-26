package p187z;

import java.util.Iterator;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.q1 */
/* loaded from: classes.dex */
public final class C2264q1 implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final /* synthetic */ int f9277c = 0;

    /* renamed from: d */
    public int f9278d;

    /* renamed from: e */
    public int f9279e;

    /* renamed from: f */
    public final Object f9280f;

    public C2264q1(int i7, int i8, C2267r1 c2267r1) {
        this.f9279e = i8;
        this.f9280f = c2267r1;
        this.f9278d = i7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f9277c) {
            case 0:
                return this.f9278d < this.f9279e;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f9277c) {
            case 0:
                if (!hasNext()) {
                    return null;
                }
                C2267r1 c2267r1 = (C2267r1) this.f9280f;
                Object[] objArr = c2267r1.f9301c;
                int i7 = this.f9278d;
                this.f9278d = i7 + 1;
                return objArr[c2267r1.m5034g(i7)];
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f9277c) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C2264q1(C2258o1 c2258o1, AbstractC2227e0 abstractC2227e0) {
        this.f9280f = c2258o1;
        this.f9278d = c2258o1.f9270i;
    }
}

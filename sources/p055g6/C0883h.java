package p055g6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;
import p048g.AbstractC0836a;
import p065i0.C0989j;
import p093l5.C1386i;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.h */
/* loaded from: classes.dex */
public final class C0883h implements Iterator, InterfaceC1634d, InterfaceC0051a {

    /* renamed from: c */
    public int f5309c;

    /* renamed from: d */
    public Object f5310d;

    /* renamed from: e */
    public InterfaceC1634d f5311e;

    /* renamed from: a */
    public final RuntimeException m2559a() {
        int i7 = this.f5309c;
        if (i7 == 4) {
            return new NoSuchElementException();
        }
        if (i7 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f5309c);
    }

    /* renamed from: b */
    public final void m2560b(Object obj, C0989j c0989j) {
        this.f5310d = obj;
        this.f5309c = 3;
        this.f5311e = c0989j;
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        return C1640j.f7131c;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: g */
    public final void mo2562g(Object obj) {
        AbstractC0836a.m2485d0(obj);
        this.f5309c = 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7;
        while (true) {
            i7 = this.f5309c;
            if (i7 != 0) {
                break;
            }
            this.f5309c = 5;
            InterfaceC1634d interfaceC1634d = this.f5311e;
            AbstractC2326h.m5096b(interfaceC1634d);
            this.f5311e = null;
            interfaceC1634d.mo2562g(C1386i.f6605a);
        }
        if (i7 == 1) {
            AbstractC2326h.m5096b(null);
            throw null;
        }
        if (i7 == 2 || i7 == 3) {
            return true;
        }
        if (i7 == 4) {
            return false;
        }
        throw m2559a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i7 = this.f5309c;
        if (i7 == 0 || i7 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i7 == 2) {
            this.f5309c = 1;
            AbstractC2326h.m5096b(null);
            throw null;
        }
        if (i7 != 3) {
            throw m2559a();
        }
        this.f5309c = 0;
        Object obj = this.f5310d;
        this.f5310d = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

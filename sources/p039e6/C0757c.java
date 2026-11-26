package p039e6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e6.c */
/* loaded from: classes.dex */
public final class C0757c implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final int f4820c;

    /* renamed from: d */
    public final int f4821d;

    /* renamed from: e */
    public boolean f4822e;

    /* renamed from: f */
    public int f4823f;

    public C0757c(int i7, int i8, int i9) {
        this.f4820c = i9;
        this.f4821d = i8;
        boolean z6 = false;
        if (i9 <= 0 ? i7 >= i8 : i7 <= i8) {
            z6 = true;
        }
        this.f4822e = z6;
        this.f4823f = z6 ? i7 : i8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4822e;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i7 = this.f4823f;
        if (i7 != this.f4821d) {
            this.f4823f = this.f4820c + i7;
            return i7;
        }
        if (!this.f4822e) {
            throw new NoSuchElementException();
        }
        this.f4822e = false;
        return i7;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

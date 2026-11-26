package p025d0;

import java.util.Iterator;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.o */
/* loaded from: classes.dex */
public abstract class AbstractC0685o implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public Object[] f4323c = C0684n.f4318e.f4322d;

    /* renamed from: d */
    public int f4324d;

    /* renamed from: e */
    public int f4325e;

    /* renamed from: a */
    public final void m2219a(Object[] objArr, int i7, int i8) {
        this.f4323c = objArr;
        this.f4324d = i7;
        this.f4325e = i8;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4325e < this.f4324d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

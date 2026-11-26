package p055g6;

import java.util.Iterator;
import p007a6.InterfaceC0051a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g6.l */
/* loaded from: classes.dex */
public final class C0887l implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final Iterator f5314c;

    /* renamed from: d */
    public final /* synthetic */ C0881f f5315d;

    public C0887l(C0881f c0881f) {
        this.f5315d = c0881f;
        this.f5314c = ((InterfaceC0882g) c0881f.f5307b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5314c.hasNext();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [y5.c, z5.i] */
    @Override // java.util.Iterator
    public final Object next() {
        return ((AbstractC2327i) this.f5315d.f5308c).invoke(this.f5314c.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

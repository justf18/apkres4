package p025d0;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import p007a6.InterfaceC0052b;
import p049g0.C0840d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.i */
/* loaded from: classes.dex */
public final class C0679i extends AbstractCollection implements Collection, InterfaceC0052b {

    /* renamed from: c */
    public final C0840d f4312c;

    public C0679i(C0840d c0840d) {
        this.f4312c = c0840d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f4312c.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f4312c.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        AbstractC0685o[] abstractC0685oArr = new AbstractC0685o[8];
        for (int i7 = 0; i7 < 8; i7++) {
            abstractC0685oArr[i7] = new C0686p(2);
        }
        return new C0678h(this.f4312c, abstractC0685oArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        C0840d c0840d = this.f4312c;
        c0840d.getClass();
        return c0840d.f5204g;
    }
}

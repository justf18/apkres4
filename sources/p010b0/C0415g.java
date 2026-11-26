package p010b0;

import java.util.List;
import java.util.ListIterator;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b0.g */
/* loaded from: classes.dex */
public final class C0415g implements ListIterator, InterfaceC0051a {

    /* renamed from: c */
    public final Object f2327c;

    /* renamed from: d */
    public int f2328d;

    public C0415g(int i7, List list) {
        this.f2327c = list;
        this.f2328d = i7;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f2327c.add(this.f2328d, obj);
        this.f2328d++;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f2328d < this.f2327c.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2328d > 0;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i7 = this.f2328d;
        this.f2328d = i7 + 1;
        return this.f2327c.get(i7);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2328d;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i7 = this.f2328d - 1;
        this.f2328d = i7;
        return this.f2327c.get(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2328d - 1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i7 = this.f2328d - 1;
        this.f2328d = i7;
        this.f2327c.remove(i7);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f2327c.set(this.f2328d, obj);
    }
}

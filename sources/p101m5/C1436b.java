package p101m5;

import androidx.activity.AbstractC0068h;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p010b0.C0410b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m5.b */
/* loaded from: classes.dex */
public final class C1436b extends C0410b implements ListIterator {

    /* renamed from: f */
    public final /* synthetic */ AbstractC1438d f6708f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1436b(AbstractC1438d abstractC1438d, int i7) {
        super(2, abstractC1438d);
        this.f6708f = abstractC1438d;
        int iMo2190a = abstractC1438d.mo2190a();
        if (i7 < 0 || i7 > iMo2190a) {
            throw new IndexOutOfBoundsException(AbstractC0068h.m151k("index: ", ", size: ", i7, iMo2190a));
        }
        this.f2318d = i7;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f2318d > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f2318d;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f2318d - 1;
        this.f2318d = i7;
        return this.f6708f.get(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f2318d - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

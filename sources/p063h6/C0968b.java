package p063h6;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p000a.AbstractC0000a;
import p007a6.InterfaceC0051a;
import p039e6.C0758d;
import p055g6.C0881f;
import p093l5.C1381d;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h6.b */
/* loaded from: classes.dex */
public final class C0968b implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public int f5518c = -1;

    /* renamed from: d */
    public int f5519d;

    /* renamed from: e */
    public int f5520e;

    /* renamed from: f */
    public C0758d f5521f;

    /* renamed from: g */
    public final /* synthetic */ C0881f f5522g;

    public C0968b(C0881f c0881f) {
        this.f5522g = c0881f;
        int iM33r = AbstractC0000a.m33r(0, 0, ((CharSequence) c0881f.f5307b).length());
        this.f5519d = iM33r;
        this.f5520e = iM33r;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [y5.e, z5.i] */
    /* renamed from: a */
    public final void m2701a() {
        C1381d c1381d;
        C0881f c0881f = this.f5522g;
        CharSequence charSequence = (CharSequence) c0881f.f5307b;
        int i7 = this.f5520e;
        if (i7 < 0) {
            this.f5518c = 0;
            this.f5521f = null;
            return;
        }
        if (i7 <= charSequence.length() && (c1381d = (C1381d) ((AbstractC2327i) c0881f.f5308c).invoke(charSequence, Integer.valueOf(this.f5520e))) != null) {
            int iIntValue = ((Number) c1381d.f6598c).intValue();
            int iIntValue2 = ((Number) c1381d.f6599d).intValue();
            this.f5521f = AbstractC0000a.m40v0(this.f5519d, iIntValue);
            int i8 = iIntValue + iIntValue2;
            this.f5519d = i8;
            this.f5520e = i8 + (iIntValue2 == 0 ? 1 : 0);
        } else {
            this.f5521f = new C0758d(this.f5519d, AbstractC0970d.m2718w0(charSequence), 1);
            this.f5520e = -1;
        }
        this.f5518c = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5518c == -1) {
            m2701a();
        }
        return this.f5518c == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f5518c == -1) {
            m2701a();
        }
        if (this.f5518c == 0) {
            throw new NoSuchElementException();
        }
        C0758d c0758d = this.f5521f;
        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlin.ranges.IntRange", c0758d);
        this.f5521f = null;
        this.f5518c = -1;
        return c0758d;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

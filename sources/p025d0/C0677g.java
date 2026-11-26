package p025d0;

import java.util.Iterator;
import java.util.Map;
import p007a6.InterfaceC0051a;
import p049g0.C0840d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.g */
/* loaded from: classes.dex */
public final class C0677g implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public final C0675e f4311c;

    public C0677g(C0840d c0840d) {
        AbstractC0685o[] abstractC0685oArr = new AbstractC0685o[8];
        for (int i7 = 0; i7 < 8; i7++) {
            abstractC0685oArr[i7] = new C0687q(this);
        }
        this.f4311c = new C0675e(c0840d, abstractC0685oArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f4311c.f4304e;
    }

    @Override // java.util.Iterator
    public final Object next() {
        return (Map.Entry) this.f4311c.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f4311c.remove();
    }
}

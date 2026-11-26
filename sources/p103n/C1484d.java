package p103n;

import java.util.Iterator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n.d */
/* loaded from: classes.dex */
public final class C1484d extends AbstractC1485e implements Iterator {

    /* renamed from: c */
    public C1483c f6781c;

    /* renamed from: d */
    public boolean f6782d = true;

    /* renamed from: e */
    public final /* synthetic */ C1486f f6783e;

    public C1484d(C1486f c1486f) {
        this.f6783e = c1486f;
    }

    @Override // p103n.AbstractC1485e
    /* renamed from: a */
    public final void mo3581a(C1483c c1483c) {
        C1483c c1483c2 = this.f6781c;
        if (c1483c == c1483c2) {
            C1483c c1483c3 = c1483c2.f6780f;
            this.f6781c = c1483c3;
            this.f6782d = c1483c3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6782d) {
            return this.f6783e.f6784c != null;
        }
        C1483c c1483c = this.f6781c;
        return (c1483c == null || c1483c.f6779e == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f6782d) {
            this.f6782d = false;
            this.f6781c = this.f6783e.f6784c;
        } else {
            C1483c c1483c = this.f6781c;
            this.f6781c = c1483c != null ? c1483c.f6779e : null;
        }
        return this.f6781c;
    }
}

package p103n;

import java.util.Iterator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n.b */
/* loaded from: classes.dex */
public final class C1482b extends AbstractC1485e implements Iterator {

    /* renamed from: c */
    public C1483c f6774c;

    /* renamed from: d */
    public C1483c f6775d;

    /* renamed from: e */
    public final /* synthetic */ int f6776e;

    public C1482b(C1483c c1483c, C1483c c1483c2, int i7) {
        this.f6776e = i7;
        this.f6774c = c1483c2;
        this.f6775d = c1483c;
    }

    @Override // p103n.AbstractC1485e
    /* renamed from: a */
    public final void mo3581a(C1483c c1483c) {
        C1483c c1483c2;
        C1483c c1483cM3582b = null;
        if (this.f6774c == c1483c && c1483c == this.f6775d) {
            this.f6775d = null;
            this.f6774c = null;
        }
        C1483c c1483c3 = this.f6774c;
        if (c1483c3 == c1483c) {
            switch (this.f6776e) {
                case 0:
                    c1483c2 = c1483c3.f6780f;
                    break;
                default:
                    c1483c2 = c1483c3.f6779e;
                    break;
            }
            this.f6774c = c1483c2;
        }
        C1483c c1483c4 = this.f6775d;
        if (c1483c4 == c1483c) {
            C1483c c1483c5 = this.f6774c;
            if (c1483c4 != c1483c5 && c1483c5 != null) {
                c1483cM3582b = m3582b(c1483c4);
            }
            this.f6775d = c1483cM3582b;
        }
    }

    /* renamed from: b */
    public final C1483c m3582b(C1483c c1483c) {
        switch (this.f6776e) {
            case 0:
                return c1483c.f6779e;
            default:
                return c1483c.f6780f;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6775d != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C1483c c1483c = this.f6775d;
        C1483c c1483c2 = this.f6774c;
        this.f6775d = (c1483c == c1483c2 || c1483c2 == null) ? null : m3582b(c1483c);
        return c1483c;
    }
}

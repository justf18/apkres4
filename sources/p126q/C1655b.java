package p126q;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p007a6.InterfaceC0051a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.b */
/* loaded from: classes.dex */
public final class C1655b implements Iterator, InterfaceC0051a {

    /* renamed from: c */
    public int f7176c;

    /* renamed from: d */
    public int f7177d;

    /* renamed from: e */
    public boolean f7178e;

    /* renamed from: f */
    public final /* synthetic */ int f7179f;

    /* renamed from: g */
    public final /* synthetic */ Object f7180g;

    public C1655b(int i7) {
        this.f7176c = i7;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7177d < this.f7176c;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objM3937f;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f7177d;
        switch (this.f7179f) {
            case 0:
                objM3937f = ((C1659f) this.f7180g).m3937f(i7);
                break;
            case 1:
                objM3937f = ((C1659f) this.f7180g).m3940i(i7);
                break;
            default:
                objM3937f = ((C1660g) this.f7180g).f7191d[i7];
                break;
        }
        this.f7177d++;
        this.f7178e = true;
        return objM3937f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f7178e) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i7 = this.f7177d - 1;
        this.f7177d = i7;
        switch (this.f7179f) {
            case 0:
                ((C1659f) this.f7180g).m3938g(i7);
                break;
            case 1:
                ((C1659f) this.f7180g).m3938g(i7);
                break;
            default:
                ((C1660g) this.f7180g).m3885a(i7);
                break;
        }
        this.f7176c--;
        this.f7178e = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1655b(C1660g c1660g) {
        this(c1660g.f7192e);
        this.f7179f = 2;
        this.f7180g = c1660g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1655b(C1659f c1659f, int i7) {
        this(c1659f.f7234e);
        this.f7179f = i7;
        switch (i7) {
            case 1:
                this.f7180g = c1659f;
                this(c1659f.f7234e);
                break;
            default:
                this.f7180g = c1659f;
                break;
        }
    }
}

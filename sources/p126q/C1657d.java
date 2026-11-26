package p126q;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.d */
/* loaded from: classes.dex */
public final class C1657d implements Iterator, Map.Entry {

    /* renamed from: c */
    public int f7182c;

    /* renamed from: d */
    public int f7183d = -1;

    /* renamed from: e */
    public boolean f7184e;

    /* renamed from: f */
    public final /* synthetic */ C1659f f7185f;

    public C1657d(C1659f c1659f) {
        this.f7185f = c1659f;
        this.f7182c = c1659f.f7234e - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f7184e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i7 = this.f7183d;
        C1659f c1659f = this.f7185f;
        return AbstractC2326h.m5095a(key, c1659f.m3937f(i7)) && AbstractC2326h.m5095a(entry.getValue(), c1659f.m3940i(this.f7183d));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f7184e) {
            return this.f7185f.m3937f(this.f7183d);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f7184e) {
            return this.f7185f.m3940i(this.f7183d);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f7183d < this.f7182c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f7184e) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i7 = this.f7183d;
        C1659f c1659f = this.f7185f;
        Object objM3937f = c1659f.m3937f(i7);
        Object objM3940i = c1659f.m3940i(this.f7183d);
        return (objM3937f == null ? 0 : objM3937f.hashCode()) ^ (objM3940i != null ? objM3940i.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f7183d++;
        this.f7184e = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f7184e) {
            throw new IllegalStateException();
        }
        this.f7185f.m3938g(this.f7183d);
        this.f7183d--;
        this.f7182c--;
        this.f7184e = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f7184e) {
            return this.f7185f.m3939h(this.f7183d, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}

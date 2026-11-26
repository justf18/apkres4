package p103n;

import java.util.Map;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n.c */
/* loaded from: classes.dex */
public final class C1483c implements Map.Entry {

    /* renamed from: c */
    public final Object f6777c;

    /* renamed from: d */
    public final Object f6778d;

    /* renamed from: e */
    public C1483c f6779e;

    /* renamed from: f */
    public C1483c f6780f;

    public C1483c(Object obj, Object obj2) {
        this.f6777c = obj;
        this.f6778d = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1483c)) {
            return false;
        }
        C1483c c1483c = (C1483c) obj;
        return this.f6777c.equals(c1483c.f6777c) && this.f6778d.equals(c1483c.f6778d);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f6777c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6778d;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f6777c.hashCode() ^ this.f6778d.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f6777c + "=" + this.f6778d;
    }
}

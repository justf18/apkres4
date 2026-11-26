package p126q;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p101m5.AbstractC1444j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q.f */
/* loaded from: classes.dex */
public final class C1659f extends C1673t implements Map {

    /* renamed from: f */
    public C1654a f7187f;

    /* renamed from: g */
    public C1656c f7188g;

    /* renamed from: h */
    public C1658e f7189h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1659f(C1673t c1673t) {
        super(0);
        int i7 = c1673t.f7234e;
        m3933b(this.f7234e + i7);
        if (this.f7234e != 0) {
            for (int i8 = 0; i8 < i7; i8++) {
                put(c1673t.m3937f(i8), c1673t.m3940i(i8));
            }
        } else if (i7 > 0) {
            AbstractC1444j.m3472X(0, 0, i7, c1673t.f7232c, this.f7232c);
            AbstractC1444j.m3473Y(c1673t.f7233d, this.f7233d, 0, 0, i7 << 1);
            this.f7234e = i7;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C1654a c1654a = this.f7187f;
        if (c1654a != null) {
            return c1654a;
        }
        C1654a c1654a2 = new C1654a(this);
        this.f7187f = c1654a2;
        return c1654a2;
    }

    /* renamed from: j */
    public final boolean m3883j(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: k */
    public final boolean m3884k(Collection collection) {
        int i7 = this.f7234e;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i7 != this.f7234e;
    }

    @Override // java.util.Map
    public final Set keySet() {
        C1656c c1656c = this.f7188g;
        if (c1656c != null) {
            return c1656c;
        }
        C1656c c1656c2 = new C1656c(this);
        this.f7188g = c1656c2;
        return c1656c2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        m3933b(map.size() + this.f7234e);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        C1658e c1658e = this.f7189h;
        if (c1658e != null) {
            return c1658e;
        }
        C1658e c1658e2 = new C1658e(this);
        this.f7189h = c1658e2;
        return c1658e2;
    }
}

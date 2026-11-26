package p049g0;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p007a6.InterfaceC0054d;
import p025d0.C0673c;
import p025d0.C0676f;
import p025d0.C0679i;
import p025d0.C0684n;
import p041f0.C0799a;
import p041f0.C0800b;
import p187z.AbstractC2216a1;
import p187z.InterfaceC2282w1;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: g0.d */
/* loaded from: classes.dex */
public final class C0840d extends AbstractMap implements Map, InterfaceC0054d {

    /* renamed from: c */
    public C0800b f5200c = new C0800b();

    /* renamed from: d */
    public C0684n f5201d;

    /* renamed from: e */
    public Object f5202e;

    /* renamed from: f */
    public int f5203f;

    /* renamed from: g */
    public int f5204g;

    /* renamed from: h */
    public C0841e f5205h;

    public C0840d(C0841e c0841e) {
        this.f5201d = c0841e.f4300c;
        this.f5204g = c0841e.f4301d;
        this.f5205h = c0841e;
    }

    /* renamed from: a */
    public final C0841e m2522a() {
        C0684n c0684n = this.f5201d;
        C0841e c0841e = this.f5205h;
        if (c0684n != c0841e.f4300c) {
            this.f5200c = new C0800b();
            c0841e = new C0841e(this.f5201d, this.f5204g);
        }
        this.f5205h = c0841e;
        return c0841e;
    }

    /* renamed from: b */
    public final boolean m2523b(Object obj) {
        return this.f5201d.m2199d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    /* renamed from: c */
    public final Object m2524c(Object obj) {
        return this.f5201d.m2202g(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f5201d = C0684n.f4318e;
        m2526e(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof AbstractC2216a1) {
            return m2523b((AbstractC2216a1) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof InterfaceC2282w1) {
            return super.containsValue((InterfaceC2282w1) obj);
        }
        return false;
    }

    /* renamed from: d */
    public final Object m2525d(Object obj) {
        this.f5202e = null;
        C0684n c0684nM2208n = this.f5201d.m2208n(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c0684nM2208n == null) {
            c0684nM2208n = C0684n.f4318e;
        }
        this.f5201d = c0684nM2208n;
        return this.f5202e;
    }

    /* renamed from: e */
    public final void m2526e(int i7) {
        this.f5204g = i7;
        this.f5203f++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C0676f(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof AbstractC2216a1) {
            return (InterfaceC2282w1) m2524c((AbstractC2216a1) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof AbstractC2216a1) ? obj2 : (InterfaceC2282w1) super.getOrDefault((AbstractC2216a1) obj, (InterfaceC2282w1) obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C0676f(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f5202e = null;
        this.f5201d = this.f5201d.m2206l(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f5202e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [d0.c] */
    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        C0841e c0841eM2522a = null;
        C0841e c0841e = map instanceof C0673c ? (C0673c) map : null;
        if (c0841e == null) {
            C0840d c0840d = map instanceof C0840d ? (C0840d) map : null;
            if (c0840d != null) {
                c0841eM2522a = c0840d.m2522a();
            }
        } else {
            c0841eM2522a = c0841e;
        }
        if (c0841eM2522a == null) {
            super.putAll(map);
            return;
        }
        C0799a c0799a = new C0799a();
        c0799a.f5051a = 0;
        int i7 = this.f5204g;
        C0684n c0684n = this.f5201d;
        C0684n c0684n2 = c0841eM2522a.f4300c;
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>", c0684n2);
        this.f5201d = c0684n.m2207m(c0684n2, 0, c0799a, this);
        int i8 = (c0841eM2522a.f4301d + i7) - c0799a.f5051a;
        if (i7 != i8) {
            m2526e(i8);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i7 = this.f5204g;
        C0684n c0684nM2209o = this.f5201d.m2209o(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c0684nM2209o == null) {
            c0684nM2209o = C0684n.f4318e;
        }
        this.f5201d = c0684nM2209o;
        return i7 != this.f5204g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f5204g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C0679i(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof AbstractC2216a1) {
            return (InterfaceC2282w1) m2525d((AbstractC2216a1) obj);
        }
        return null;
    }
}

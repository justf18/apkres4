package p025d0;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p007a6.InterfaceC0055e;
import p049g0.C0840d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.f */
/* loaded from: classes.dex */
public final class C0676f extends AbstractSet implements Set, InterfaceC0055e {

    /* renamed from: c */
    public final /* synthetic */ int f4309c;

    /* renamed from: d */
    public final C0840d f4310d;

    public /* synthetic */ C0676f(int i7, C0840d c0840d) {
        this.f4309c = i7;
        this.f4310d = c0840d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f4309c) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f4309c) {
            case 0:
                this.f4310d.clear();
                break;
            default:
                this.f4310d.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f4309c) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C0840d c0840d = this.f4310d;
                Object obj2 = c0840d.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c0840d.containsKey(entry.getKey());
            default:
                return this.f4310d.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f4309c) {
            case 0:
                return new C0677g(this.f4310d);
            default:
                AbstractC0685o[] abstractC0685oArr = new AbstractC0685o[8];
                for (int i7 = 0; i7 < 8; i7++) {
                    abstractC0685oArr[i7] = new C0686p(1);
                }
                return new C0678h(this.f4310d, abstractC0685oArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f4309c) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f4310d.remove(entry.getKey(), entry.getValue());
            default:
                C0840d c0840d = this.f4310d;
                if (!c0840d.containsKey(obj)) {
                    return false;
                }
                c0840d.remove(obj);
                return true;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        switch (this.f4309c) {
            case 0:
                C0840d c0840d = this.f4310d;
                c0840d.getClass();
                return c0840d.f5204g;
            default:
                C0840d c0840d2 = this.f4310d;
                c0840d2.getClass();
                return c0840d2.f5204g;
        }
    }
}

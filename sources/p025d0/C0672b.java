package p025d0;

import java.util.NoSuchElementException;
import p049g0.C0840d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.b */
/* loaded from: classes.dex */
public final class C0672b extends C0671a {

    /* renamed from: e */
    public final C0677g f4297e;

    /* renamed from: f */
    public Object f4298f;

    public C0672b(C0677g c0677g, Object obj, Object obj2) {
        super(obj, obj2);
        this.f4297e = c0677g;
        this.f4298f = obj2;
    }

    @Override // p025d0.C0671a, java.util.Map.Entry
    public final Object getValue() {
        return this.f4298f;
    }

    @Override // p025d0.C0671a, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f4298f;
        this.f4298f = obj;
        C0675e c0675e = this.f4297e.f4311c;
        C0840d c0840d = c0675e.f4305f;
        Object obj3 = this.f4295c;
        if (!c0840d.containsKey(obj3)) {
            return obj2;
        }
        boolean z6 = c0675e.f4304e;
        if (!z6) {
            c0840d.put(obj3, obj);
        } else {
            if (!z6) {
                throw new NoSuchElementException();
            }
            AbstractC0685o abstractC0685o = c0675e.f4302c[c0675e.f4303d];
            Object obj4 = abstractC0685o.f4323c[abstractC0685o.f4325e];
            c0840d.put(obj3, obj);
            c0675e.m2189c(obj4 != null ? obj4.hashCode() : 0, c0840d.f5201d, obj4, 0);
        }
        c0675e.f4308i = c0840d.f5203f;
        return obj2;
    }
}

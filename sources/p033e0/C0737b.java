package p033e0;

import java.util.Iterator;
import p017c0.InterfaceC0548a;
import p025d0.C0673c;
import p041f0.C0800b;
import p101m5.AbstractC1441g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: e0.b */
/* loaded from: classes.dex */
public final class C0737b extends AbstractC1441g implements InterfaceC0548a {

    /* renamed from: f */
    public static final C0737b f4739f;

    /* renamed from: c */
    public final Object f4740c;

    /* renamed from: d */
    public final Object f4741d;

    /* renamed from: e */
    public final C0673c f4742e;

    static {
        C0800b c0800b = C0800b.f5052a;
        f4739f = new C0737b(c0800b, c0800b, C0673c.f4299e);
    }

    public C0737b(Object obj, Object obj2, C0673c c0673c) {
        this.f4740c = obj;
        this.f4741d = obj2;
        this.f4742e = c0673c;
    }

    @Override // p101m5.AbstractC1435a
    /* renamed from: a */
    public final int mo2190a() {
        C0673c c0673c = this.f4742e;
        c0673c.getClass();
        return c0673c.f4301d;
    }

    @Override // p101m5.AbstractC1435a, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f4742e.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0738c(this.f4740c, this.f4742e);
    }
}

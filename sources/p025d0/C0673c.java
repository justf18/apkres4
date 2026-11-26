package p025d0;

import p033e0.C0736a;
import p101m5.AbstractC1439e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.c */
/* loaded from: classes.dex */
public class C0673c extends AbstractC1439e {

    /* renamed from: e */
    public static final C0673c f4299e = new C0673c(C0684n.f4318e, 0);

    /* renamed from: c */
    public final C0684n f4300c;

    /* renamed from: d */
    public final int f4301d;

    public C0673c(C0684n c0684n, int i7) {
        this.f4300c = c0684n;
        this.f4301d = i7;
    }

    /* renamed from: a */
    public final C0673c m2186a(Object obj, C0736a c0736a) {
        C0683m c0683mM2215u = this.f4300c.m2215u(obj != null ? obj.hashCode() : 0, 0, obj, c0736a);
        return c0683mM2215u == null ? this : new C0673c((C0684n) c0683mM2215u.f4317d, this.f4301d + c0683mM2215u.f4316c);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f4300c.m2199d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f4300c.m2202g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}

package p071i6;

import p093l5.C1381d;
import p110n6.AbstractC1507a;
import p110n6.C1525s;
import p124p5.C1635e;
import p124p5.InterfaceC1639i;
import p139r5.AbstractC1797c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.k1 */
/* loaded from: classes.dex */
public final class C1051k1 extends C1525s {

    /* renamed from: g */
    public final ThreadLocal f5730g;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1051k1(InterfaceC1639i interfaceC1639i, AbstractC1797c abstractC1797c) {
        C1054l1 c1054l1 = C1054l1.f5734c;
        super(interfaceC1639i.mo358l(c1054l1) == null ? interfaceC1639i.mo360q(c1054l1) : interfaceC1639i, abstractC1797c);
        this.f5730g = new ThreadLocal();
        if (abstractC1797c.mo2561d().mo358l(C1635e.f7130c) instanceof AbstractC1064q) {
            return;
        }
        Object objM3623l = AbstractC1507a.m3623l(interfaceC1639i, null);
        AbstractC1507a.m3617f(interfaceC1639i, objM3623l);
        m2899X(interfaceC1639i, objM3623l);
    }

    /* renamed from: W */
    public final boolean m2898W() {
        boolean z6 = this.threadLocalIsSet && this.f5730g.get() == null;
        this.f5730g.remove();
        return !z6;
    }

    /* renamed from: X */
    public final void m2899X(InterfaceC1639i interfaceC1639i, Object obj) {
        this.threadLocalIsSet = true;
        this.f5730g.set(new C1381d(interfaceC1639i, obj));
    }

    @Override // p110n6.C1525s, p071i6.C1081y0
    /* renamed from: m */
    public final void mo2900m(Object obj) {
        if (this.threadLocalIsSet) {
            C1381d c1381d = (C1381d) this.f5730g.get();
            if (c1381d != null) {
                AbstractC1507a.m3617f((InterfaceC1639i) c1381d.f6598c, c1381d.f6599d);
            }
            this.f5730g.remove();
        }
        Object objM2918k = AbstractC1074v.m2918k(obj);
        AbstractC1797c abstractC1797c = this.f6882f;
        InterfaceC1639i interfaceC1639iMo2561d = abstractC1797c.mo2561d();
        Object objM3623l = AbstractC1507a.m3623l(interfaceC1639iMo2561d, null);
        C1051k1 c1051k1M2923p = objM3623l != AbstractC1507a.f6849f ? AbstractC1074v.m2923p(abstractC1797c, interfaceC1639iMo2561d, objM3623l) : null;
        try {
            this.f6882f.mo2562g(objM2918k);
            if (c1051k1M2923p == null || c1051k1M2923p.m2898W()) {
                AbstractC1507a.m3617f(interfaceC1639iMo2561d, objM3623l);
            }
        } catch (Throwable th) {
            if (c1051k1M2923p == null || c1051k1M2923p.m2898W()) {
                AbstractC1507a.m3617f(interfaceC1639iMo2561d, objM3623l);
            }
            throw th;
        }
    }
}

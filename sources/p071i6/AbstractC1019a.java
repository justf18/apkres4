package p071i6;

import androidx.fragment.app.C0277p;
import p048g.AbstractC0836a;
import p093l5.AbstractC1383f;
import p093l5.C1386i;
import p101m5.AbstractC1445k;
import p110n6.AbstractC1507a;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p139r5.AbstractC1795a;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2334p;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.a */
/* loaded from: classes.dex */
public abstract class AbstractC1019a extends C1081y0 implements InterfaceC1634d, InterfaceC1070t {

    /* renamed from: e */
    public final InterfaceC1639i f5691e;

    public AbstractC1019a(InterfaceC1639i interfaceC1639i, boolean z6) {
        super(z6);
        m2937H((InterfaceC1065q0) interfaceC1639i.mo358l(C1066r.f5748d));
        this.f5691e = interfaceC1639i.mo360q(this);
    }

    @Override // p071i6.C1081y0
    /* renamed from: G */
    public final void mo2841G(C0277p c0277p) {
        AbstractC1074v.m2915h(c0277p, this.f5691e);
    }

    @Override // p071i6.C1081y0
    /* renamed from: N */
    public final void mo2842N(Object obj) {
        if (!(obj instanceof C1052l)) {
            mo2844U(obj);
        } else {
            C1052l c1052l = (C1052l) obj;
            mo2843T(c1052l.f5732a, C1052l.f5731b.get(c1052l) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: V */
    public final void m2845V(int i7, AbstractC1019a abstractC1019a, InterfaceC2212e interfaceC2212e) {
        int iM4899f = AbstractC2233g0.m4899f(i7);
        if (iM4899f == 0) {
            AbstractC1445k.m3495N(interfaceC2212e, abstractC1019a, this);
            return;
        }
        if (iM4899f != 1) {
            if (iM4899f == 2) {
                AbstractC1593j.m3757O(((AbstractC1795a) interfaceC2212e).mo380e(abstractC1019a, this)).mo2562g(C1386i.f6605a);
                return;
            }
            if (iM4899f != 3) {
                throw new C0277p();
            }
            try {
                InterfaceC1639i interfaceC1639i = this.f5691e;
                Object objM3623l = AbstractC1507a.m3623l(interfaceC1639i, null);
                try {
                    AbstractC2334p.m5110d(2, interfaceC2212e);
                    Object objInvoke = interfaceC2212e.invoke(abstractC1019a, this);
                    if (objInvoke != EnumC1729a.f7419c) {
                        mo2562g(objInvoke);
                    }
                } finally {
                    AbstractC1507a.m3617f(interfaceC1639i, objM3623l);
                }
            } catch (Throwable th) {
                mo2562g(AbstractC0836a.m2506t(th));
            }
        }
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        return this.f5691e;
    }

    @Override // p071i6.InterfaceC1070t
    /* renamed from: f */
    public final InterfaceC1639i mo1014f() {
        return this.f5691e;
    }

    @Override // p124p5.InterfaceC1634d
    /* renamed from: g */
    public final void mo2562g(Object obj) {
        Throwable thM3392a = AbstractC1383f.m3392a(obj);
        if (thM3392a != null) {
            obj = new C1052l(thM3392a, false);
        }
        Object objM2940K = m2940K(obj);
        if (objM2940K == AbstractC1074v.f5756e) {
            return;
        }
        mo2900m(objM2940K);
    }

    @Override // p071i6.C1081y0
    /* renamed from: s */
    public final String mo2846s() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    /* renamed from: U */
    public void mo2844U(Object obj) {
    }

    /* renamed from: T */
    public void mo2843T(Throwable th, boolean z6) {
    }
}

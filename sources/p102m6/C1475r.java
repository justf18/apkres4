package p102m6;

import androidx.compose.p008ui.platform.C0104a;
import p063h6.AbstractC0971e;
import p071i6.AbstractC1074v;
import p093l5.AbstractC1383f;
import p093l5.C1386i;
import p094l6.InterfaceC1398f;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p124p5.InterfaceC1639i;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;
import p139r5.InterfaceC1798d;
import p186y5.InterfaceC2213f;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.r */
/* loaded from: classes.dex */
public final class C1475r extends AbstractC1797c implements InterfaceC1398f {

    /* renamed from: f */
    public final InterfaceC1398f f6758f;

    /* renamed from: g */
    public final InterfaceC1639i f6759g;

    /* renamed from: h */
    public final int f6760h;

    /* renamed from: i */
    public InterfaceC1639i f6761i;

    /* renamed from: j */
    public InterfaceC1634d f6762j;

    public C1475r(InterfaceC1398f interfaceC1398f, InterfaceC1639i interfaceC1639i) {
        super(C1472o.f6755c, C1640j.f7131c);
        this.f6758f = interfaceC1398f;
        this.f6759g = interfaceC1639i;
        this.f6760h = ((Number) interfaceC1639i.mo359p(0, C1474q.f6757c)).intValue();
    }

    @Override // p139r5.AbstractC1795a, p139r5.InterfaceC1798d
    /* renamed from: a */
    public final InterfaceC1798d mo2864a() {
        InterfaceC1634d interfaceC1634d = this.f6762j;
        if (interfaceC1634d instanceof InterfaceC1798d) {
            return (InterfaceC1798d) interfaceC1634d;
        }
        return null;
    }

    @Override // p094l6.InterfaceC1398f
    /* renamed from: b */
    public final Object mo662b(Object obj, InterfaceC1634d interfaceC1634d) {
        try {
            Object objM3563j = m3563j(interfaceC1634d, obj);
            return objM3563j == EnumC1729a.f7419c ? objM3563j : C1386i.f6605a;
        } catch (Throwable th) {
            this.f6761i = new C1470m(th, interfaceC1634d.mo2561d());
            throw th;
        }
    }

    @Override // p139r5.AbstractC1797c, p124p5.InterfaceC1634d
    /* renamed from: d */
    public final InterfaceC1639i mo2561d() {
        InterfaceC1639i interfaceC1639i = this.f6761i;
        return interfaceC1639i == null ? C1640j.f7131c : interfaceC1639i;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: f */
    public final StackTraceElement mo3562f() {
        return null;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        Throwable thM3392a = AbstractC1383f.m3392a(obj);
        if (thM3392a != null) {
            this.f6761i = new C1470m(thM3392a, mo2561d());
        }
        InterfaceC1634d interfaceC1634d = this.f6762j;
        if (interfaceC1634d != null) {
            interfaceC1634d.mo2562g(obj);
        }
        return EnumC1729a.f7419c;
    }

    /* renamed from: j */
    public final Object m3563j(InterfaceC1634d interfaceC1634d, Object obj) {
        InterfaceC1639i interfaceC1639iMo2561d = interfaceC1634d.mo2561d();
        AbstractC1074v.m2911d(interfaceC1639iMo2561d);
        InterfaceC1639i interfaceC1639i = this.f6761i;
        if (interfaceC1639i != interfaceC1639iMo2561d) {
            if (interfaceC1639i instanceof C1470m) {
                throw new IllegalStateException(AbstractC0971e.m2722k0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((C1470m) interfaceC1639i).f6753c + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) interfaceC1639iMo2561d.mo359p(0, new C0104a(5, this))).intValue() != this.f6760h) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f6759g + ",\n\t\tbut emission happened in " + interfaceC1639iMo2561d + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.f6761i = interfaceC1639iMo2561d;
        }
        this.f6762j = interfaceC1634d;
        InterfaceC2213f interfaceC2213f = AbstractC1477t.f6764a;
        InterfaceC1398f interfaceC1398f = this.f6758f;
        AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>", interfaceC1398f);
        Object objMo2521c = interfaceC2213f.mo2521c(interfaceC1398f, obj, this);
        if (!AbstractC2326h.m5095a(objMo2521c, EnumC1729a.f7419c)) {
            this.f6762j = null;
        }
        return objMo2521c;
    }
}

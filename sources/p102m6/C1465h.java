package p102m6;

import p048g.AbstractC0836a;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p094l6.InterfaceC1396e;
import p094l6.InterfaceC1398f;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.h */
/* loaded from: classes.dex */
public final class C1465h extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f6737g = 0;

    /* renamed from: h */
    public int f6738h;

    /* renamed from: i */
    public /* synthetic */ Object f6739i;

    /* renamed from: j */
    public final /* synthetic */ C1468k f6740j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC1398f f6741k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1465h(C1468k c1468k, InterfaceC1398f interfaceC1398f, Object obj, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f6740j = c1468k;
        this.f6741k = interfaceC1398f;
        this.f6739i = obj;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f6737g) {
            case 0:
                return new C1465h(this.f6740j, this.f6741k, this.f6739i, interfaceC1634d);
            default:
                C1465h c1465h = new C1465h(this.f6740j, this.f6741k, interfaceC1634d);
                c1465h.f6739i = obj;
                return c1465h;
        }
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [r5.g, y5.f] */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        switch (this.f6737g) {
            case 0:
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                int i7 = this.f6738h;
                if (i7 == 0) {
                    AbstractC0836a.m2485d0(obj);
                    ?? r8 = this.f6740j.f6751g;
                    Object obj2 = this.f6739i;
                    this.f6738h = 1;
                    if (r8.mo2521c(this.f6741k, obj2, this) == enumC1729a) {
                        return enumC1729a;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0836a.m2485d0(obj);
                }
                return C1386i.f6605a;
            default:
                EnumC1729a enumC1729a2 = EnumC1729a.f7419c;
                int i8 = this.f6738h;
                if (i8 == 0) {
                    AbstractC0836a.m2485d0(obj);
                    InterfaceC1070t interfaceC1070t = (InterfaceC1070t) this.f6739i;
                    C2331m c2331m = new C2331m();
                    C1468k c1468k = this.f6740j;
                    InterfaceC1396e interfaceC1396e = c1468k.f6736f;
                    C1467j c1467j = new C1467j(c2331m, interfaceC1070t, c1468k, this.f6741k);
                    this.f6738h = 1;
                    if (interfaceC1396e.mo81i(c1467j, this) == enumC1729a2) {
                        return enumC1729a2;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0836a.m2485d0(obj);
                }
                return C1386i.f6605a;
        }
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1070t interfaceC1070t = (InterfaceC1070t) obj;
        InterfaceC1634d interfaceC1634d = (InterfaceC1634d) obj2;
        switch (this.f6737g) {
        }
        return ((C1465h) mo380e(interfaceC1070t, interfaceC1634d)).mo381h(C1386i.f6605a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1465h(C1468k c1468k, InterfaceC1398f interfaceC1398f, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f6740j = c1468k;
        this.f6741k = interfaceC1398f;
    }
}

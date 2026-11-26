package p094l6;

import androidx.compose.p008ui.platform.C0170o2;
import p048g.AbstractC0836a;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p102m6.C1468k;
import p102m6.C1473p;
import p102m6.C1480w;
import p124p5.C1640j;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l6.o */
/* loaded from: classes.dex */
public final class C1407o extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f6661g = 1;

    /* renamed from: h */
    public int f6662h;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC1396e f6663i;

    /* renamed from: j */
    public final /* synthetic */ C1395d0 f6664j;

    /* renamed from: k */
    public final /* synthetic */ Float f6665k;

    /* renamed from: l */
    public /* synthetic */ Object f6666l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407o(InterfaceC1396e interfaceC1396e, C1395d0 c1395d0, Float f7, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f6663i = interfaceC1396e;
        this.f6664j = c1395d0;
        this.f6665k = f7;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f6661g) {
            case 0:
                C1407o c1407o = new C1407o(this.f6663i, this.f6664j, this.f6665k, interfaceC1634d);
                c1407o.f6666l = obj;
                return c1407o;
            default:
                return new C1407o((C1389a0) this.f6666l, this.f6663i, this.f6664j, this.f6665k, interfaceC1634d);
        }
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        int i7 = this.f6661g;
        Float f7 = this.f6665k;
        C1395d0 c1395d0 = this.f6664j;
        int i8 = 2;
        InterfaceC1396e interfaceC1396e = this.f6663i;
        InterfaceC1634d interfaceC1634d = null;
        C1386i c1386i = C1386i.f6605a;
        switch (i7) {
            case 0:
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                int i9 = this.f6662h;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0836a.m2485d0(obj);
                    return c1386i;
                }
                AbstractC0836a.m2485d0(obj);
                int iOrdinal = ((EnumC1414v) this.f6666l).ordinal();
                if (iOrdinal == 0) {
                    this.f6662h = 1;
                    return interfaceC1396e.mo81i(c1395d0, this) == enumC1729a ? enumC1729a : c1386i;
                }
                if (iOrdinal != 2) {
                    return c1386i;
                }
                if (f7 == AbstractC1412t.f6679a) {
                    throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                }
                c1395d0.m3396h(null, f7);
                return c1386i;
            default:
                EnumC1729a enumC1729a2 = EnumC1729a.f7419c;
                int i10 = this.f6662h;
                if (i10 != 0) {
                    if (i10 != 1) {
                        if (i10 == 2) {
                            AbstractC0836a.m2485d0(obj);
                        } else if (i10 != 3 && i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    AbstractC0836a.m2485d0(obj);
                    return c1386i;
                }
                AbstractC0836a.m2485d0(obj);
                C1389a0 c1389a0 = (C1389a0) this.f6666l;
                if (c1389a0 == C1415w.f6688a) {
                    this.f6662h = 1;
                    if (interfaceC1396e.mo81i(c1395d0, this) != enumC1729a2) {
                        return c1386i;
                    }
                } else if (c1389a0 == C1415w.f6689b) {
                    C1480w c1480wM3556f = c1395d0.m3556f();
                    C1406n c1406n = new C1406n(2, null);
                    this.f6662h = 2;
                    if (AbstractC1412t.m3402d(c1480wM3556f, c1406n, this) != enumC1729a2) {
                    }
                } else {
                    C1480w c1480wM3556f2 = c1395d0.m3556f();
                    C1417y c1417y = new C1417y(c1389a0, null);
                    int i11 = AbstractC1403k.f6649a;
                    C1640j c1640j = C1640j.f7131c;
                    InterfaceC1396e interfaceC1396eM3400b = AbstractC1412t.m3400b(AbstractC1412t.m3400b(new C0170o2(18, new C1468k(c1417y, c1480wM3556f2, c1640j, -2, 1), new C1418z(i8, interfaceC1634d, 0))));
                    C1407o c1407o = new C1407o(interfaceC1396e, c1395d0, f7, null);
                    this.f6662h = 4;
                    Object objMo81i = new C1468k(new C1402j(c1407o, null), interfaceC1396eM3400b, c1640j, -2, 1).mo3395g(c1640j, 0, 1).mo81i(C1473p.f6756c, this);
                    if (objMo81i != enumC1729a2) {
                        objMo81i = c1386i;
                    }
                    if (objMo81i != enumC1729a2) {
                        objMo81i = c1386i;
                    }
                    if (objMo81i != enumC1729a2) {
                        return c1386i;
                    }
                }
                return enumC1729a2;
                this.f6662h = 3;
                if (interfaceC1396e.mo81i(c1395d0, this) != enumC1729a2) {
                    return c1386i;
                }
                return enumC1729a2;
        }
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6661g) {
            case 0:
                return ((C1407o) mo380e((EnumC1414v) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
            default:
                return ((C1407o) mo380e((InterfaceC1070t) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1407o(C1389a0 c1389a0, InterfaceC1396e interfaceC1396e, C1395d0 c1395d0, Float f7, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f6666l = c1389a0;
        this.f6663i = interfaceC1396e;
        this.f6664j = c1395d0;
        this.f6665k = f7;
    }
}

package p102m6;

import p048g.AbstractC0836a;
import p086k6.InterfaceC1216o;
import p093l5.C1386i;
import p094l6.InterfaceC1398f;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.e */
/* loaded from: classes.dex */
public final class C1462e extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f6729g;

    /* renamed from: h */
    public int f6730h;

    /* renamed from: i */
    public /* synthetic */ Object f6731i;

    /* renamed from: j */
    public final /* synthetic */ AbstractC1463f f6732j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1462e(AbstractC1463f abstractC1463f, InterfaceC1634d interfaceC1634d, int i7) {
        super(2, interfaceC1634d);
        this.f6729g = i7;
        this.f6732j = abstractC1463f;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f6729g) {
            case 0:
                C1462e c1462e = new C1462e(this.f6732j, interfaceC1634d, 0);
                c1462e.f6731i = obj;
                return c1462e;
            default:
                C1462e c1462e2 = new C1462e(this.f6732j, interfaceC1634d, 1);
                c1462e2.f6731i = obj;
                return c1462e2;
        }
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        switch (this.f6729g) {
            case 0:
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                int i7 = this.f6730h;
                C1386i c1386i = C1386i.f6605a;
                if (i7 == 0) {
                    AbstractC0836a.m2485d0(obj);
                    InterfaceC1216o interfaceC1216o = (InterfaceC1216o) this.f6731i;
                    this.f6730h = 1;
                    Object objMo3560c = this.f6732j.mo3560c(new C1478u(interfaceC1216o), this);
                    if (objMo3560c != enumC1729a) {
                        objMo3560c = c1386i;
                    }
                    if (objMo3560c == enumC1729a) {
                        return enumC1729a;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC0836a.m2485d0(obj);
                }
                return c1386i;
            default:
                EnumC1729a enumC1729a2 = EnumC1729a.f7419c;
                int i8 = this.f6730h;
                if (i8 == 0) {
                    AbstractC0836a.m2485d0(obj);
                    InterfaceC1398f interfaceC1398f = (InterfaceC1398f) this.f6731i;
                    this.f6730h = 1;
                    if (this.f6732j.mo3560c(interfaceC1398f, this) == enumC1729a2) {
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
        switch (this.f6729g) {
            case 0:
                return ((C1462e) mo380e((InterfaceC1216o) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
            default:
                return ((C1462e) mo380e((InterfaceC1398f) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
        }
    }
}

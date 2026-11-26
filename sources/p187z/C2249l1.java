package p187z;

import p048g.AbstractC0836a;
import p071i6.AbstractC1074v;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.l1 */
/* loaded from: classes.dex */
public final class C2249l1 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public int f9198g;

    /* renamed from: h */
    public final /* synthetic */ InterfaceC2210c f9199h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249l1(InterfaceC2210c interfaceC2210c, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f9199h = interfaceC2210c;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        return new C2249l1(this.f9199h, interfaceC1634d);
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        int i7 = this.f9198g;
        if (i7 == 0) {
            AbstractC0836a.m2485d0(obj);
            this.f9198g = 1;
            if (AbstractC1074v.m2910c(16L, this) == enumC1729a) {
                return enumC1729a;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0836a.m2485d0(obj);
        }
        return this.f9199h.invoke(new Long(System.nanoTime()));
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        return ((C2249l1) mo380e((InterfaceC1070t) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
    }
}

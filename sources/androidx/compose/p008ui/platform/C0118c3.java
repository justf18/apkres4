package androidx.compose.p008ui.platform;

import p048g.AbstractC0836a;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.c3 */
/* loaded from: classes.dex */
public final class C0118c3 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public int f746g;

    /* renamed from: h */
    public final /* synthetic */ WrappedComposition f747h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0118c3(WrappedComposition wrappedComposition, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f747h = wrappedComposition;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        return new C0118c3(this.f747h, interfaceC1634d);
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) throws Throwable {
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        int i7 = this.f746g;
        C1386i c1386i = C1386i.f6605a;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0836a.m2485d0(obj);
            return c1386i;
        }
        AbstractC0836a.m2485d0(obj);
        AndroidComposeView androidComposeView = this.f747h.f710c;
        this.f746g = 1;
        Object objM335o = androidComposeView.f625s.m335o(this);
        if (objM335o != enumC1729a) {
            objM335o = c1386i;
        }
        return objM335o == enumC1729a ? enumC1729a : c1386i;
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0118c3) mo380e((InterfaceC1070t) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
    }
}

package androidx.compose.p008ui.platform;

import android.view.Choreographer;
import p048g.AbstractC0836a;
import p071i6.InterfaceC1070t;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.v0 */
/* loaded from: classes.dex */
public final class C0196v0 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public final /* synthetic */ int f934g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0196v0(int i7, InterfaceC1634d interfaceC1634d, int i8) {
        super(i7, interfaceC1634d);
        this.f934g = i8;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        switch (this.f934g) {
            case 0:
                return new C0196v0(2, interfaceC1634d, 0);
            default:
                return new C0196v0(2, interfaceC1634d, 1);
        }
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    public final Object mo381h(Object obj) {
        switch (this.f934g) {
            case 0:
                EnumC1729a enumC1729a = EnumC1729a.f7419c;
                AbstractC0836a.m2485d0(obj);
                break;
            default:
                EnumC1729a enumC1729a2 = EnumC1729a.f7419c;
                AbstractC0836a.m2485d0(obj);
                break;
        }
        return Choreographer.getInstance();
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1070t interfaceC1070t = (InterfaceC1070t) obj;
        InterfaceC1634d interfaceC1634d = (InterfaceC1634d) obj2;
        switch (this.f934g) {
        }
        return ((C0196v0) mo380e(interfaceC1070t, interfaceC1634d)).mo381h(C1386i.f6605a);
    }
}

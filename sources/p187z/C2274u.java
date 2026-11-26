package p187z;

import android.view.Choreographer;
import androidx.compose.p008ui.platform.C0172p0;
import androidx.compose.p008ui.platform.C0196v0;
import androidx.compose.p008ui.platform.ChoreographerFrameCallbackC0212z0;
import p071i6.AbstractC1023b0;
import p071i6.AbstractC1074v;
import p071i6.C1034f;
import p110n6.AbstractC1520n;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p125p6.C1644d;
import p132q5.EnumC1729a;
import p139r5.AbstractC1797c;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.u */
/* loaded from: classes.dex */
public final class C2274u implements InterfaceC2254n0 {

    /* renamed from: c */
    public static final C2274u f9326c = new C2274u();

    /* renamed from: d */
    public static final Choreographer f9327d;

    static {
        C1644d c1644d = AbstractC1023b0.f5694a;
        f9327d = (Choreographer) AbstractC1074v.m2920m(AbstractC1520n.f6880a.f5907h, new C0196v0(2, null, 1));
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3762T(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        return AbstractC1593j.m3791u(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        return interfaceC2212e.invoke(obj, this);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        return AbstractC1593j.m3766Z(this, interfaceC1639i);
    }

    @Override // p187z.InterfaceC2254n0
    /* renamed from: y */
    public final Object mo361y(InterfaceC2210c interfaceC2210c, AbstractC1797c abstractC1797c) {
        C1034f c1034f = new C1034f(1, AbstractC1593j.m3757O(abstractC1797c));
        c1034f.m2873r();
        ChoreographerFrameCallbackC0212z0 choreographerFrameCallbackC0212z0 = new ChoreographerFrameCallbackC0212z0(c1034f, interfaceC2210c);
        f9327d.postFrameCallback(choreographerFrameCallbackC0212z0);
        c1034f.m2875t(new C0172p0(17, choreographerFrameCallbackC0212z0));
        Object objM2872q = c1034f.m2872q();
        EnumC1729a enumC1729a = EnumC1729a.f7419c;
        return objM2872q;
    }
}

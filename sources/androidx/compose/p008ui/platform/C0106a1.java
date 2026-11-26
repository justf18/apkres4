package androidx.compose.p008ui.platform;

import android.view.Choreographer;
import p121p1.AbstractC1593j;
import p124p5.InterfaceC1637g;
import p124p5.InterfaceC1638h;
import p124p5.InterfaceC1639i;
import p186y5.InterfaceC2212e;
import p187z.C2242j0;
import p187z.InterfaceC2254n0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.a1 */
/* loaded from: classes.dex */
public final class C0106a1 implements InterfaceC2254n0 {

    /* renamed from: c */
    public final /* synthetic */ int f721c;

    /* renamed from: d */
    public final Object f722d;

    /* renamed from: e */
    public final Object f723e;

    public C0106a1(Choreographer choreographer, C0208y0 c0208y0) {
        this.f721c = 0;
        this.f722d = choreographer;
        this.f723e = c0208y0;
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: e */
    public final InterfaceC1639i mo357e(InterfaceC1638h interfaceC1638h) {
        switch (this.f721c) {
        }
        return AbstractC1593j.m3762T(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: l */
    public final InterfaceC1637g mo358l(InterfaceC1638h interfaceC1638h) {
        switch (this.f721c) {
        }
        return AbstractC1593j.m3791u(this, interfaceC1638h);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: p */
    public final Object mo359p(Object obj, InterfaceC2212e interfaceC2212e) {
        switch (this.f721c) {
        }
        return interfaceC2212e.invoke(obj, this);
    }

    @Override // p124p5.InterfaceC1639i
    /* renamed from: q */
    public final InterfaceC1639i mo360q(InterfaceC1639i interfaceC1639i) {
        switch (this.f721c) {
        }
        return AbstractC1593j.m3766Z(this, interfaceC1639i);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // p187z.InterfaceC2254n0
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo361y(p186y5.InterfaceC2210c r7, p139r5.AbstractC1797c r8) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0106a1.mo361y(y5.c, r5.c):java.lang.Object");
    }

    public C0106a1(InterfaceC2254n0 interfaceC2254n0) {
        this.f721c = 1;
        this.f722d = interfaceC2254n0;
        this.f723e = new C2242j0();
    }
}

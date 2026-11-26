package androidx.compose.p008ui.platform;

import android.view.Choreographer;
import p048g.AbstractC0836a;
import p071i6.C1034f;
import p186y5.InterfaceC2210c;
import p187z.C2274u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.z0 */
/* loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0212z0 implements Choreographer.FrameCallback {

    /* renamed from: c */
    public final /* synthetic */ int f980c = 0;

    /* renamed from: d */
    public final /* synthetic */ C1034f f981d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC2210c f982e;

    public ChoreographerFrameCallbackC0212z0(C1034f c1034f, C0106a1 c0106a1, InterfaceC2210c interfaceC2210c) {
        this.f981d = c1034f;
        this.f982e = interfaceC2210c;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        Object objM2506t;
        Object objM2506t2;
        int i7 = this.f980c;
        InterfaceC2210c interfaceC2210c = this.f982e;
        C1034f c1034f = this.f981d;
        switch (i7) {
            case 0:
                try {
                    objM2506t = interfaceC2210c.invoke(Long.valueOf(j7));
                } catch (Throwable th) {
                    objM2506t = AbstractC0836a.m2506t(th);
                }
                c1034f.mo2562g(objM2506t);
                break;
            default:
                C2274u c2274u = C2274u.f9326c;
                try {
                    objM2506t2 = interfaceC2210c.invoke(Long.valueOf(j7));
                } catch (Throwable th2) {
                    objM2506t2 = AbstractC0836a.m2506t(th2);
                }
                c1034f.mo2562g(objM2506t2);
                break;
        }
    }

    public ChoreographerFrameCallbackC0212z0(C1034f c1034f, InterfaceC2210c interfaceC2210c) {
        this.f981d = c1034f;
        this.f982e = interfaceC2210c;
    }
}

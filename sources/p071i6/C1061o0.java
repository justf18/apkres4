package p071i6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p093l5.C1386i;
import p186y5.InterfaceC2210c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.o0 */
/* loaded from: classes.dex */
public final class C1061o0 extends AbstractC1069s0 {

    /* renamed from: h */
    public static final AtomicIntegerFieldUpdater f5740h = AtomicIntegerFieldUpdater.newUpdater(C1061o0.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: g */
    public final InterfaceC2210c f5741g;

    public C1061o0(InterfaceC2210c interfaceC2210c) {
        this.f5741g = interfaceC2210c;
    }

    @Override // p186y5.InterfaceC2210c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        mo2884l((Throwable) obj);
        return C1386i.f6605a;
    }

    @Override // p071i6.AbstractC1073u0
    /* renamed from: l */
    public final void mo2884l(Throwable th) {
        if (f5740h.compareAndSet(this, 0, 1)) {
            this.f5741g.invoke(th);
        }
    }
}

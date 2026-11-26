package p071i6;

import androidx.emoji2.text.C0239s;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p093l5.C1386i;
import p110n6.AbstractC1507a;
import p110n6.C1513g;
import p124p5.InterfaceC1634d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.h */
/* loaded from: classes.dex */
public final class C1040h extends AbstractC1069s0 {

    /* renamed from: g */
    public final C1034f f5713g;

    public C1040h(C1034f c1034f) {
        this.f5713g = c1034f;
    }

    @Override // p186y5.InterfaceC2210c
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        mo2884l((Throwable) obj);
        return C1386i.f6605a;
    }

    @Override // p071i6.AbstractC1073u0
    /* renamed from: l */
    public final void mo2884l(Throwable th) {
        CancellationException cancellationExceptionM2953x = m2907k().m2953x();
        C1034f c1034f = this.f5713g;
        if (c1034f.m2877v()) {
            InterfaceC1634d interfaceC1634d = c1034f.f5706f;
            AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", interfaceC1634d);
            C1513g c1513g = (C1513g) interfaceC1634d;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C1513g.f6856j;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(c1513g);
                C0239s c0239s = AbstractC1507a.f6847d;
                if (!AbstractC2326h.m5095a(obj, c0239s)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(c1513g, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(c1513g) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(c1513g, c0239s, cancellationExceptionM2953x)) {
                    if (atomicReferenceFieldUpdater.get(c1513g) != c0239s) {
                        break;
                    }
                }
                return;
            }
        }
        c1034f.m2869n(cancellationExceptionM2953x);
        if (c1034f.m2877v()) {
            return;
        }
        c1034f.m2870o();
    }
}

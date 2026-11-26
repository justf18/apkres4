package p110n6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p005a4.RunnableC0049c;
import p071i6.AbstractC1064q;
import p071i6.AbstractC1078x;
import p071i6.C1034f;
import p071i6.InterfaceC1080y;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.h */
/* loaded from: classes.dex */
public final class C1514h extends AbstractC1064q implements InterfaceC1080y {

    /* renamed from: j */
    public static final AtomicIntegerFieldUpdater f6861j = AtomicIntegerFieldUpdater.newUpdater(C1514h.class, "runningWorkers");

    /* renamed from: e */
    public final AbstractC1064q f6862e;

    /* renamed from: f */
    public final int f6863f;

    /* renamed from: g */
    public final /* synthetic */ InterfaceC1080y f6864g;

    /* renamed from: h */
    public final C1517k f6865h;

    /* renamed from: i */
    public final Object f6866i;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public C1514h(AbstractC1064q abstractC1064q, int i7) {
        this.f6862e = abstractC1064q;
        this.f6863f = i7;
        InterfaceC1080y interfaceC1080y = abstractC1064q instanceof InterfaceC1080y ? (InterfaceC1080y) abstractC1064q : null;
        this.f6864g = interfaceC1080y == null ? AbstractC1078x.f5772a : interfaceC1080y;
        this.f6865h = new C1517k();
        this.f6866i = new Object();
    }

    @Override // p071i6.AbstractC1064q
    /* renamed from: H */
    public final void mo665H(InterfaceC1639i interfaceC1639i, Runnable runnable) {
        boolean z6;
        Runnable runnableM3629J;
        this.f6865h.m3636a(runnable);
        if (f6861j.get(this) < this.f6863f) {
            synchronized (this.f6866i) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6861j;
                if (atomicIntegerFieldUpdater.get(this) >= this.f6863f) {
                    z6 = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z6 = true;
                }
            }
            if (!z6 || (runnableM3629J = m3629J()) == null) {
                return;
            }
            this.f6862e.mo665H(this, new RunnableC0049c(this, runnableM3629J));
        }
    }

    /* renamed from: J */
    public final Runnable m3629J() {
        while (true) {
            Runnable runnable = (Runnable) this.f6865h.m3639d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f6866i) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6861j;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f6865h.m3638c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // p071i6.InterfaceC1080y
    /* renamed from: i */
    public final void mo2891i(long j7, C1034f c1034f) {
        this.f6864g.mo2891i(j7, c1034f);
    }
}

package p157u1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u1.d */
/* loaded from: classes.dex */
public final class C1976d extends AbstractC1593j {

    /* renamed from: k */
    public final AtomicReferenceFieldUpdater f7957k;

    /* renamed from: l */
    public final AtomicReferenceFieldUpdater f7958l;

    /* renamed from: m */
    public final AtomicReferenceFieldUpdater f7959m;

    /* renamed from: n */
    public final AtomicReferenceFieldUpdater f7960n;

    /* renamed from: o */
    public final AtomicReferenceFieldUpdater f7961o;

    public C1976d(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f7957k = atomicReferenceFieldUpdater;
        this.f7958l = atomicReferenceFieldUpdater2;
        this.f7959m = atomicReferenceFieldUpdater3;
        this.f7960n = atomicReferenceFieldUpdater4;
        this.f7961o = atomicReferenceFieldUpdater5;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: a0 */
    public final void mo3805a0(C1978f c1978f, C1978f c1978f2) {
        this.f7958l.lazySet(c1978f, c1978f2);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: b0 */
    public final void mo3806b0(C1978f c1978f, Thread thread) {
        this.f7957k.lazySet(c1978f, thread);
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: f */
    public final boolean mo3807f(AbstractFutureC1979g abstractFutureC1979g, C1975c c1975c) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7960n;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1979g, c1975c, C1975c.f7955b)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1979g) == c1975c);
        return false;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: g */
    public final boolean mo3808g(AbstractFutureC1979g abstractFutureC1979g, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7961o;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1979g, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1979g) == obj);
        return false;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: h */
    public final boolean mo3809h(AbstractFutureC1979g abstractFutureC1979g, C1978f c1978f, C1978f c1978f2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f7959m;
            if (atomicReferenceFieldUpdater.compareAndSet(abstractFutureC1979g, c1978f, c1978f2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(abstractFutureC1979g) == c1978f);
        return false;
    }
}

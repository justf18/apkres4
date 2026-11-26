package p125p6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.m */
/* loaded from: classes.dex */
public final class C1653m {

    /* renamed from: b */
    public static final AtomicReferenceFieldUpdater f7170b = AtomicReferenceFieldUpdater.newUpdater(C1653m.class, Object.class, "lastScheduledTask");

    /* renamed from: c */
    public static final AtomicIntegerFieldUpdater f7171c = AtomicIntegerFieldUpdater.newUpdater(C1653m.class, "producerIndex");

    /* renamed from: d */
    public static final AtomicIntegerFieldUpdater f7172d = AtomicIntegerFieldUpdater.newUpdater(C1653m.class, "consumerIndex");

    /* renamed from: e */
    public static final AtomicIntegerFieldUpdater f7173e = AtomicIntegerFieldUpdater.newUpdater(C1653m.class, "blockingTasksInBuffer");

    /* renamed from: a */
    public final AtomicReferenceArray f7174a = new AtomicReferenceArray(128);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    /* renamed from: a */
    public final AbstractRunnableC1648h m3880a(AbstractRunnableC1648h abstractRunnableC1648h) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7171c;
        if (atomicIntegerFieldUpdater.get(this) - f7172d.get(this) == 127) {
            return abstractRunnableC1648h;
        }
        if (abstractRunnableC1648h.f7158d.f7159a == 1) {
            f7173e.incrementAndGet(this);
        }
        int i7 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f7174a;
            if (atomicReferenceArray.get(i7) == null) {
                atomicReferenceArray.lazySet(i7, abstractRunnableC1648h);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
            Thread.yield();
        }
    }

    /* renamed from: b */
    public final AbstractRunnableC1648h m3881b() {
        AbstractRunnableC1648h abstractRunnableC1648h;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7172d;
            int i7 = atomicIntegerFieldUpdater.get(this);
            if (i7 - f7171c.get(this) == 0) {
                return null;
            }
            int i8 = i7 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i7, i7 + 1) && (abstractRunnableC1648h = (AbstractRunnableC1648h) this.f7174a.getAndSet(i8, null)) != null) {
                if (abstractRunnableC1648h.f7158d.f7159a == 1) {
                    f7173e.decrementAndGet(this);
                }
                return abstractRunnableC1648h;
            }
        }
    }

    /* renamed from: c */
    public final AbstractRunnableC1648h m3882c(int i7, boolean z6) {
        int i8 = i7 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f7174a;
        AbstractRunnableC1648h abstractRunnableC1648h = (AbstractRunnableC1648h) atomicReferenceArray.get(i8);
        if (abstractRunnableC1648h != null) {
            if ((abstractRunnableC1648h.f7158d.f7159a == 1) == z6) {
                while (!atomicReferenceArray.compareAndSet(i8, abstractRunnableC1648h, null)) {
                    if (atomicReferenceArray.get(i8) != abstractRunnableC1648h) {
                    }
                }
                if (z6) {
                    f7173e.decrementAndGet(this);
                }
                return abstractRunnableC1648h;
            }
        }
        return null;
    }
}

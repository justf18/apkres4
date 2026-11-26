package p110n6;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.k */
/* loaded from: classes.dex */
public class C1517k {

    /* renamed from: a */
    public static final AtomicReferenceFieldUpdater f6871a = AtomicReferenceFieldUpdater.newUpdater(C1517k.class, Object.class, "_cur");
    private volatile Object _cur = new C1519m(8, false);

    /* renamed from: a */
    public final boolean m3636a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6871a;
            C1519m c1519m = (C1519m) atomicReferenceFieldUpdater.get(this);
            int iM3640a = c1519m.m3640a(runnable);
            if (iM3640a == 0) {
                return true;
            }
            if (iM3640a == 1) {
                C1519m c1519mM3642c = c1519m.m3642c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, c1519m, c1519mM3642c) && atomicReferenceFieldUpdater.get(this) == c1519m) {
                }
            } else if (iM3640a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m3637b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6871a;
            C1519m c1519m = (C1519m) atomicReferenceFieldUpdater.get(this);
            if (c1519m.m3641b()) {
                return;
            }
            C1519m c1519mM3642c = c1519m.m3642c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c1519m, c1519mM3642c) && atomicReferenceFieldUpdater.get(this) == c1519m) {
            }
        }
    }

    /* renamed from: c */
    public final int m3638c() {
        C1519m c1519m = (C1519m) f6871a.get(this);
        c1519m.getClass();
        long j7 = C1519m.f6874f.get(c1519m);
        return (((int) ((j7 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j7))) & 1073741823;
    }

    /* renamed from: d */
    public final Object m3639d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6871a;
            C1519m c1519m = (C1519m) atomicReferenceFieldUpdater.get(this);
            Object objM3643d = c1519m.m3643d();
            if (objM3643d != C1519m.f6875g) {
                return objM3643d;
            }
            C1519m c1519mM3642c = c1519m.m3642c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, c1519m, c1519mM3642c) && atomicReferenceFieldUpdater.get(this) == c1519m) {
            }
        }
    }
}

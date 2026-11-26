package p071i6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p110n6.AbstractC1507a;
import p110n6.C1525s;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.z */
/* loaded from: classes.dex */
public final class C1082z extends C1525s {

    /* renamed from: g */
    public static final AtomicIntegerFieldUpdater f5779g = AtomicIntegerFieldUpdater.newUpdater(C1082z.class, "_decision");
    private volatile int _decision;

    @Override // p110n6.C1525s, p071i6.C1081y0
    /* renamed from: k */
    public final void mo2858k(Object obj) {
        mo2900m(obj);
    }

    @Override // p110n6.C1525s, p071i6.C1081y0
    /* renamed from: m */
    public final void mo2900m(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f5779g;
            int i7 = atomicIntegerFieldUpdater.get(this);
            if (i7 != 0) {
                if (i7 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                AbstractC1507a.m3618g(AbstractC1074v.m2918k(obj), AbstractC1593j.m3757O(this.f6882f));
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}

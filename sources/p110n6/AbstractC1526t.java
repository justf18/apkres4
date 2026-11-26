package p110n6;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p071i6.InterfaceC1027c1;
import p086k6.AbstractC1205d;
import p086k6.C1211j;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: n6.t */
/* loaded from: classes.dex */
public abstract class AbstractC1526t extends AbstractC1509c implements InterfaceC1027c1 {

    /* renamed from: f */
    public static final AtomicIntegerFieldUpdater f6883f = AtomicIntegerFieldUpdater.newUpdater(AbstractC1526t.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* renamed from: e */
    public final long f6884e;

    public AbstractC1526t(long j7, C1211j c1211j, int i7) {
        super(c1211j);
        this.f6884e = j7;
        this.cleanedAndPointers = i7 << 16;
    }

    @Override // p110n6.AbstractC1509c
    /* renamed from: c */
    public final boolean mo3627c() {
        return f6883f.get(this) == mo3121f() && m3626b() != null;
    }

    /* renamed from: e */
    public final boolean m3647e() {
        return f6883f.addAndGet(this, -65536) == mo3121f() && m3626b() != null;
    }

    /* renamed from: f */
    public abstract int mo3121f();

    /* renamed from: g */
    public abstract void mo3122g(int i7, InterfaceC1639i interfaceC1639i);

    /* renamed from: h */
    public final void m3648h() {
        if (f6883f.incrementAndGet(this) == AbstractC1205d.f6173b) {
            m3628d();
        }
    }

    /* renamed from: i */
    public final boolean m3649i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i7;
        do {
            atomicIntegerFieldUpdater = f6883f;
            i7 = atomicIntegerFieldUpdater.get(this);
            if (i7 == mo3121f() && m3626b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i7, 65536 + i7));
        return true;
    }
}

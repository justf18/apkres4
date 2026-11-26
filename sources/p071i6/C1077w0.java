package p071i6;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.w0 */
/* loaded from: classes.dex */
public final class C1077w0 implements InterfaceC1056m0 {

    /* renamed from: d */
    public static final AtomicIntegerFieldUpdater f5768d = AtomicIntegerFieldUpdater.newUpdater(C1077w0.class, "_isCompleting");

    /* renamed from: e */
    public static final AtomicReferenceFieldUpdater f5769e = AtomicReferenceFieldUpdater.newUpdater(C1077w0.class, Object.class, "_rootCause");

    /* renamed from: f */
    public static final AtomicReferenceFieldUpdater f5770f = AtomicReferenceFieldUpdater.newUpdater(C1077w0.class, Object.class, "_exceptionsHolder");
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting = 0;
    private volatile Object _rootCause;

    /* renamed from: c */
    public final C1021a1 f5771c;

    public C1077w0(C1021a1 c1021a1, Throwable th) {
        this.f5771c = c1021a1;
        this._rootCause = th;
    }

    /* renamed from: a */
    public final void m2926a(Throwable th) {
        Throwable thM2927c = m2927c();
        if (thM2927c == null) {
            f5769e.set(this, th);
            return;
        }
        if (th == thM2927c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5770f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    @Override // p071i6.InterfaceC1056m0
    /* renamed from: b */
    public final boolean mo2853b() {
        return m2927c() == null;
    }

    /* renamed from: c */
    public final Throwable m2927c() {
        return (Throwable) f5769e.get(this);
    }

    /* renamed from: d */
    public final boolean m2928d() {
        return m2927c() != null;
    }

    @Override // p071i6.InterfaceC1056m0
    /* renamed from: e */
    public final C1021a1 mo2854e() {
        return this.f5771c;
    }

    /* renamed from: f */
    public final boolean m2929f() {
        return f5768d.get(this) != 0;
    }

    /* renamed from: g */
    public final ArrayList m2930g(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5770f;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                throw new IllegalStateException(("State is " + obj).toString());
            }
            arrayList = (ArrayList) obj;
        }
        Throwable thM2927c = m2927c();
        if (thM2927c != null) {
            arrayList.add(0, thM2927c);
        }
        if (th != null && !th.equals(thM2927c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC1074v.f5759h);
        return arrayList;
    }

    public final String toString() {
        return "Finishing[cancelling=" + m2928d() + ", completing=" + m2929f() + ", rootCause=" + m2927c() + ", exceptions=" + f5770f.get(this) + ", list=" + this.f5771c + ']';
    }
}

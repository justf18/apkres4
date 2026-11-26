package p157u1;

import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: u1.e */
/* loaded from: classes.dex */
public final class C1977e extends AbstractC1593j {
    @Override // p121p1.AbstractC1593j
    /* renamed from: a0 */
    public final void mo3805a0(C1978f c1978f, C1978f c1978f2) {
        c1978f.f7964b = c1978f2;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: b0 */
    public final void mo3806b0(C1978f c1978f, Thread thread) {
        c1978f.f7963a = thread;
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: f */
    public final boolean mo3807f(AbstractFutureC1979g abstractFutureC1979g, C1975c c1975c) {
        C1975c c1975c2 = C1975c.f7955b;
        synchronized (abstractFutureC1979g) {
            try {
                if (abstractFutureC1979g.f7970d != c1975c) {
                    return false;
                }
                abstractFutureC1979g.f7970d = c1975c2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: g */
    public final boolean mo3808g(AbstractFutureC1979g abstractFutureC1979g, Object obj, Object obj2) {
        synchronized (abstractFutureC1979g) {
            try {
                if (abstractFutureC1979g.f7969c != obj) {
                    return false;
                }
                abstractFutureC1979g.f7969c = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: h */
    public final boolean mo3809h(AbstractFutureC1979g abstractFutureC1979g, C1978f c1978f, C1978f c1978f2) {
        synchronized (abstractFutureC1979g) {
            try {
                if (abstractFutureC1979g.f7971e != c1978f) {
                    return false;
                }
                abstractFutureC1979g.f7971e = c1978f2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

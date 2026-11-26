package p125p6;

import androidx.activity.AbstractC0068h;
import java.util.concurrent.Executor;
import p071i6.AbstractC1050k0;
import p071i6.AbstractC1064q;
import p110n6.AbstractC1507a;
import p110n6.AbstractC1528v;
import p110n6.C1514h;
import p124p5.C1640j;
import p124p5.InterfaceC1639i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: p6.c */
/* loaded from: classes.dex */
public final class ExecutorC1643c extends AbstractC1050k0 implements Executor {

    /* renamed from: e */
    public static final ExecutorC1643c f7152e = new ExecutorC1643c();

    /* renamed from: f */
    public static final AbstractC1064q f7153f;

    static {
        AbstractC1064q c1514h = C1652l.f7169e;
        int i7 = AbstractC1528v.f6886a;
        if (64 >= i7) {
            i7 = 64;
        }
        int iM3621j = AbstractC1507a.m3621j(i7, 12, "kotlinx.coroutines.io.parallelism");
        c1514h.getClass();
        if (iM3621j < 1) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(iM3621j, "Expected positive parallelism level, but got ").toString());
        }
        if (iM3621j < AbstractC1651k.f7164d) {
            if (iM3621j < 1) {
                throw new IllegalArgumentException(AbstractC0068h.m148h(iM3621j, "Expected positive parallelism level, but got ").toString());
            }
            c1514h = new C1514h(c1514h, iM3621j);
        }
        f7153f = c1514h;
    }

    @Override // p071i6.AbstractC1064q
    /* renamed from: H */
    public final void mo665H(InterfaceC1639i interfaceC1639i, Runnable runnable) {
        f7153f.mo665H(interfaceC1639i, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        mo665H(C1640j.f7131c, runnable);
    }

    @Override // p071i6.AbstractC1064q
    public final String toString() {
        return "Dispatchers.IO";
    }
}

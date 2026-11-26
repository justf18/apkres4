package p102m6;

import java.util.Arrays;
import p093l5.C1386i;
import p124p5.InterfaceC1634d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: m6.b */
/* loaded from: classes.dex */
public abstract class AbstractC1459b {

    /* renamed from: c */
    public AbstractC1461d[] f6723c;

    /* renamed from: d */
    public int f6724d;

    /* renamed from: e */
    public int f6725e;

    /* renamed from: f */
    public C1480w f6726f;

    /* renamed from: a */
    public final AbstractC1461d m3554a() {
        AbstractC1461d abstractC1461dMo3393c;
        C1480w c1480w;
        synchronized (this) {
            try {
                AbstractC1461d[] abstractC1461dArrMo3394d = this.f6723c;
                if (abstractC1461dArrMo3394d == null) {
                    abstractC1461dArrMo3394d = mo3394d();
                    this.f6723c = abstractC1461dArrMo3394d;
                } else if (this.f6724d >= abstractC1461dArrMo3394d.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC1461dArrMo3394d, abstractC1461dArrMo3394d.length * 2);
                    AbstractC2326h.m5098d("copyOf(this, newSize)", objArrCopyOf);
                    this.f6723c = (AbstractC1461d[]) objArrCopyOf;
                    abstractC1461dArrMo3394d = (AbstractC1461d[]) objArrCopyOf;
                }
                int i7 = this.f6725e;
                do {
                    abstractC1461dMo3393c = abstractC1461dArrMo3394d[i7];
                    if (abstractC1461dMo3393c == null) {
                        abstractC1461dMo3393c = mo3393c();
                        abstractC1461dArrMo3394d[i7] = abstractC1461dMo3393c;
                    }
                    i7++;
                    if (i7 >= abstractC1461dArrMo3394d.length) {
                        i7 = 0;
                    }
                } while (!abstractC1461dMo3393c.mo3397a(this));
                this.f6725e = i7;
                this.f6724d++;
                c1480w = this.f6726f;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c1480w != null) {
            c1480w.m3572q(1);
        }
        return abstractC1461dMo3393c;
    }

    /* renamed from: c */
    public abstract AbstractC1461d mo3393c();

    /* renamed from: d */
    public abstract AbstractC1461d[] mo3394d();

    /* renamed from: e */
    public final void m3555e(AbstractC1461d abstractC1461d) {
        C1480w c1480w;
        int i7;
        InterfaceC1634d[] interfaceC1634dArrMo3398b;
        synchronized (this) {
            try {
                int i8 = this.f6724d - 1;
                this.f6724d = i8;
                c1480w = this.f6726f;
                if (i8 == 0) {
                    this.f6725e = 0;
                }
                AbstractC2326h.m5097c("null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>", abstractC1461d);
                interfaceC1634dArrMo3398b = abstractC1461d.mo3398b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC1634d interfaceC1634d : interfaceC1634dArrMo3398b) {
            if (interfaceC1634d != null) {
                interfaceC1634d.mo2562g(C1386i.f6605a);
            }
        }
        if (c1480w != null) {
            c1480w.m3572q(-1);
        }
    }

    /* renamed from: f */
    public final C1480w m3556f() {
        C1480w c1480w;
        synchronized (this) {
            c1480w = this.f6726f;
            if (c1480w == null) {
                int i7 = this.f6724d;
                c1480w = new C1480w();
                c1480w.m3573r(Integer.valueOf(i7));
                this.f6726f = c1480w;
            }
        }
        return c1480w;
    }
}

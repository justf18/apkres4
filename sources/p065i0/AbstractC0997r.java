package p065i0;

import p187z.C2223d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i0.r */
/* loaded from: classes.dex */
public abstract class AbstractC0997r {

    /* renamed from: c */
    public final C2223d f5598c = new C2223d(0);

    /* renamed from: b */
    public abstract AbstractC0998s mo2793b();

    /* renamed from: c */
    public final boolean m2794c(int i7) {
        return (i7 & this.f5598c.get()) != 0;
    }

    /* renamed from: d */
    public AbstractC0998s mo2795d(AbstractC0998s abstractC0998s, AbstractC0998s abstractC0998s2, AbstractC0998s abstractC0998s3) {
        return null;
    }

    /* renamed from: e */
    public abstract void mo2796e(AbstractC0998s abstractC0998s);

    /* renamed from: f */
    public final void m2797f(int i7) {
        C2223d c2223d;
        int i8;
        do {
            c2223d = this.f5598c;
            i8 = c2223d.get();
            if ((i8 & i7) != 0) {
                return;
            }
        } while (!c2223d.compareAndSet(i8, i8 | i7));
    }
}

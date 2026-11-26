package p071i6;

import p101m5.C1443i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.j0 */
/* loaded from: classes.dex */
public abstract class AbstractC1047j0 extends AbstractC1064q {

    /* renamed from: h */
    public static final /* synthetic */ int f5720h = 0;

    /* renamed from: e */
    public long f5721e;

    /* renamed from: f */
    public boolean f5722f;

    /* renamed from: g */
    public C1443i f5723g;

    /* renamed from: J */
    public final void m2892J(boolean z6) {
        long j7 = this.f5721e - (z6 ? 4294967296L : 1L);
        this.f5721e = j7;
        if (j7 <= 0 && this.f5722f) {
            shutdown();
        }
    }

    /* renamed from: K */
    public final void m2893K(AbstractC1020a0 abstractC1020a0) {
        C1443i c1443i = this.f5723g;
        if (c1443i == null) {
            c1443i = new C1443i();
            this.f5723g = c1443i;
        }
        c1443i.addLast(abstractC1020a0);
    }

    /* renamed from: L */
    public abstract Thread mo2859L();

    /* renamed from: M */
    public final void m2894M(boolean z6) {
        this.f5721e = (z6 ? 4294967296L : 1L) + this.f5721e;
        if (z6) {
            return;
        }
        this.f5722f = true;
    }

    /* renamed from: N */
    public abstract long mo2886N();

    /* renamed from: O */
    public final boolean m2895O() {
        C1443i c1443i = this.f5723g;
        if (c1443i == null) {
            return false;
        }
        AbstractC1020a0 abstractC1020a0 = (AbstractC1020a0) (c1443i.isEmpty() ? null : c1443i.removeFirst());
        if (abstractC1020a0 == null) {
            return false;
        }
        abstractC1020a0.run();
        return true;
    }

    /* renamed from: P */
    public void mo2896P(long j7, AbstractRunnableC1038g0 abstractRunnableC1038g0) {
        RunnableC1076w.f5766l.m2890T(j7, abstractRunnableC1038g0);
    }

    public abstract void shutdown();
}

package p071i6;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: i6.f0 */
/* loaded from: classes.dex */
public final class C1035f0 extends AbstractRunnableC1038g0 {

    /* renamed from: e */
    public final C1034f f5708e;

    /* renamed from: f */
    public final /* synthetic */ AbstractC1044i0 f5709f;

    public C1035f0(AbstractC1044i0 abstractC1044i0, long j7, C1034f c1034f) {
        this.f5709f = abstractC1044i0;
        this.f5711c = j7;
        this.f5712d = -1;
        this.f5708e = c1034f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f5708e.m2880z(this.f5709f);
    }

    @Override // p071i6.AbstractRunnableC1038g0
    public final String toString() {
        return super.toString() + this.f5708e;
    }
}

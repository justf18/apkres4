package p187z;

import p065i0.AbstractC0998s;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.s1 */
/* loaded from: classes.dex */
public final class C2270s1 extends AbstractC0998s {

    /* renamed from: c */
    public float f9322c;

    public C2270s1(float f7) {
        this.f9322c = f7;
    }

    @Override // p065i0.AbstractC0998s
    /* renamed from: a */
    public final void mo2798a(AbstractC0998s abstractC0998s) {
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord", abstractC0998s);
        this.f9322c = ((C2270s1) abstractC0998s).f9322c;
    }

    @Override // p065i0.AbstractC0998s
    /* renamed from: b */
    public final AbstractC0998s mo2799b() {
        return new C2270s1(this.f9322c);
    }
}

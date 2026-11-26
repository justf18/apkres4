package p187z;

import p065i0.AbstractC0998s;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.t1 */
/* loaded from: classes.dex */
public final class C2273t1 extends AbstractC0998s {

    /* renamed from: c */
    public Object f9325c;

    public C2273t1(Object obj) {
        this.f9325c = obj;
    }

    @Override // p065i0.AbstractC0998s
    /* renamed from: a */
    public final void mo2798a(AbstractC0998s abstractC0998s) {
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>", abstractC0998s);
        this.f9325c = ((C2273t1) abstractC0998s).f9325c;
    }

    @Override // p065i0.AbstractC0998s
    /* renamed from: b */
    public final AbstractC0998s mo2799b() {
        return new C2273t1(this.f9325c);
    }
}

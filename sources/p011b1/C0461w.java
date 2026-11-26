package p011b1;

import p093l5.C1386i;
import p186y5.InterfaceC2208a;
import p188z0.AbstractC2297f;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.w */
/* loaded from: classes.dex */
public final class C0461w extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ C0418a0 f2519c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC0454s0 f2520d;

    /* renamed from: e */
    public final /* synthetic */ long f2521e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0461w(C0418a0 c0418a0, InterfaceC0454s0 interfaceC0454s0, long j7) {
        super(0);
        this.f2519c = c0418a0;
        this.f2520d = interfaceC0454s0;
        this.f2521e = j7;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        AbstractC0424d0 abstractC0424d0Mo1493S;
        C0418a0 c0418a0 = this.f2519c;
        AbstractC2297f placementScope = null;
        if (AbstractC0459v.m1604l(c0418a0.f2332a)) {
            AbstractC0446o0 abstractC0446o0 = c0418a0.m1444a().f2448m;
            if (abstractC0446o0 != null) {
                placementScope = abstractC0446o0.f2356j;
            }
        } else {
            AbstractC0446o0 abstractC0446o02 = c0418a0.m1444a().f2448m;
            if (abstractC0446o02 != null && (abstractC0424d0Mo1493S = abstractC0446o02.mo1493S()) != null) {
                placementScope = abstractC0424d0Mo1493S.f2356j;
            }
        }
        if (placementScope == null) {
            placementScope = this.f2520d.getPlacementScope();
        }
        AbstractC0424d0 abstractC0424d0Mo1493S2 = c0418a0.m1444a().mo1493S();
        AbstractC2326h.m5096b(abstractC0424d0Mo1493S2);
        placementScope.getClass();
        AbstractC2297f.m5067c(abstractC0424d0Mo1493S2, this.f2521e);
        return C1386i.f6605a;
    }
}

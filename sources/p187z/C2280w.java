package p187z;

import p049g0.C0839c;
import p065i0.AbstractC0997r;
import p093l5.C1386i;
import p126q.C1667n;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.w */
/* loaded from: classes.dex */
public final class C2280w extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ C2283x f9338c;

    /* renamed from: d */
    public final /* synthetic */ C0839c f9339d;

    /* renamed from: e */
    public final /* synthetic */ C1667n f9340e;

    /* renamed from: f */
    public final /* synthetic */ int f9341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2280w(C2283x c2283x, C0839c c0839c, C1667n c1667n, int i7) {
        super(1);
        this.f9338c = c2283x;
        this.f9339d = c0839c;
        this.f9340e = c1667n;
        this.f9341f = i7;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        if (obj == this.f9338c) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof AbstractC0997r) {
            int i7 = this.f9339d.f5199a - this.f9341f;
            C1667n c1667n = this.f9340e;
            int iM3906c = c1667n.m3906c(obj);
            int iMin = Math.min(i7, iM3906c >= 0 ? c1667n.f7214c[iM3906c] : Integer.MAX_VALUE);
            int iM3905b = c1667n.m3905b(obj);
            if (iM3905b < 0) {
                iM3905b = ~iM3905b;
            }
            c1667n.f7213b[iM3905b] = obj;
            c1667n.f7214c[iM3905b] = iMin;
        }
        return C1386i.f6605a;
    }
}

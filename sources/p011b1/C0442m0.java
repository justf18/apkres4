package p011b1;

import p081k0.AbstractC1173c;
import p093l5.C1386i;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.m0 */
/* loaded from: classes.dex */
public final class C0442m0 extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ AbstractC0446o0 f2422c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC1173c f2423d;

    /* renamed from: e */
    public final /* synthetic */ C0445o f2424e;

    /* renamed from: f */
    public final /* synthetic */ long f2425f;

    /* renamed from: g */
    public final /* synthetic */ C0429g f2426g;

    /* renamed from: h */
    public final /* synthetic */ boolean f2427h;

    /* renamed from: i */
    public final /* synthetic */ boolean f2428i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0442m0(AbstractC0446o0 abstractC0446o0, AbstractC1173c abstractC1173c, C0445o c0445o, long j7, C0429g c0429g, boolean z6, boolean z7) {
        super(0);
        this.f2422c = abstractC0446o0;
        this.f2423d = abstractC1173c;
        this.f2424e = c0445o;
        this.f2425f = j7;
        this.f2426g = c0429g;
        this.f2427h = z6;
        this.f2428i = z7;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        AbstractC1173c abstractC1173cM1596d = AbstractC0459v.m1596d(this.f2423d, this.f2424e.m1512a());
        AbstractC0446o0 abstractC0446o0 = this.f2422c;
        C0445o c0445o = this.f2424e;
        long j7 = this.f2425f;
        C0429g c0429g = this.f2426g;
        boolean z6 = this.f2427h;
        boolean z7 = this.f2428i;
        if (abstractC1173cM1596d == null) {
            abstractC0446o0.mo1495Z(c0445o, j7, c0429g, z6, z7);
        } else {
            c0429g.m1486b(abstractC1173cM1596d, -1.0f, z7, new C0442m0(abstractC0446o0, abstractC1173cM1596d, c0445o, j7, c0429g, z6, z7));
        }
        return C1386i.f6605a;
    }
}

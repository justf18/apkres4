package p011b1;

import p010b0.C0412d;
import p042f1.C0806f;
import p081k0.AbstractC1173c;
import p093l5.C1386i;
import p101m5.AbstractC1445k;
import p104n0.C1493g;
import p120p0.C1581n;
import p120p0.InterfaceC1571d;
import p121p1.AbstractC1591h;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p187z.C2265r;
import p188z0.AbstractC2297f;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.r */
/* loaded from: classes.dex */
public final class C0451r extends AbstractC2327i implements InterfaceC2208a {

    /* renamed from: c */
    public final /* synthetic */ int f2466c;

    /* renamed from: d */
    public final /* synthetic */ Object f2467d;

    /* renamed from: e */
    public final /* synthetic */ Object f2468e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0451r(int i7, Object obj, Object obj2) {
        super(0);
        this.f2466c = i7;
        this.f2467d = obj;
        this.f2468e = obj2;
    }

    @Override // p186y5.InterfaceC2208a
    public final Object invoke() {
        AbstractC2297f placementScope;
        int i7 = this.f2466c;
        C1386i c1386i = C1386i.f6605a;
        Object obj = this.f2468e;
        Object obj2 = this.f2467d;
        switch (i7) {
            case 0:
                C0434i0 c0434i0 = ((C0453s) obj2).f2497w;
                C2331m c2331m = (C2331m) obj;
                if ((c0434i0.f2400e.f6081e & 8) != 0) {
                    for (AbstractC1173c abstractC1173c = c0434i0.f2399d; abstractC1173c != null; abstractC1173c = abstractC1173c.f6082f) {
                        if ((abstractC1173c.f6080d & 8) != 0) {
                            for (Object obj3 = abstractC1173c; obj3 != null; obj3 = null) {
                                if (obj3 instanceof InterfaceC0462w0) {
                                    ((InterfaceC0462w0) obj3).mo1449b((C0806f) c2331m.f9483c);
                                }
                            }
                        }
                    }
                    break;
                }
                break;
            case 1:
                C0418a0 c0418a0 = (C0418a0) obj2;
                AbstractC0446o0 abstractC0446o0 = c0418a0.m1444a().f2448m;
                if (abstractC0446o0 == null || (placementScope = abstractC0446o0.f2356j) == null) {
                    placementScope = AbstractC0459v.m1608q(c0418a0.f2332a).getPlacementScope();
                }
                C0465y c0465y = (C0465y) obj;
                InterfaceC2210c interfaceC2210c = c0465y.f2557y;
                if (interfaceC2210c == null) {
                    AbstractC0446o0 abstractC0446o0M1444a = c0418a0.m1444a();
                    long j7 = c0465y.f2558z;
                    placementScope.getClass();
                    AbstractC2297f.m5067c(abstractC0446o0M1444a, j7);
                    break;
                } else {
                    AbstractC0446o0 abstractC0446o0M1444a2 = c0418a0.m1444a();
                    long j8 = c0465y.f2558z;
                    placementScope.getClass();
                    long j9 = abstractC0446o0M1444a2.f9366g;
                    int i8 = AbstractC1591h.f6996b;
                    abstractC0446o0M1444a2.mo1467v(AbstractC1445k.m3507f(((int) (j8 >> 32)) + ((int) (j9 >> 32)), ((int) (j8 & 4294967295L)) + ((int) (j9 & 4294967295L))), interfaceC2210c);
                    break;
                }
            case 2:
                C1581n c1581n = AbstractC0446o0.f2441B;
                ((AbstractC0446o0) obj2).m1519O((InterfaceC1571d) obj);
                break;
            case 3:
                ((C2331m) obj).f9483c = ((C1493g) obj2).m3585k();
                break;
            default:
                C0412d c0412d = (C0412d) obj2;
                C2265r c2265r = (C2265r) obj;
                Object[] objArr = c0412d.f2322d;
                int i9 = c0412d.f2321c;
                for (int i10 = 0; i10 < i9; i10++) {
                    Object obj4 = objArr[i10];
                    AbstractC2326h.m5097c("null cannot be cast to non-null type T of androidx.compose.runtime.collection.IdentityArraySet", obj4);
                    c2265r.m5021v(obj4);
                }
                break;
        }
        return c1386i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0451r(C2331m c2331m, C1493g c1493g) {
        super(0);
        this.f2466c = 3;
        this.f2468e = c2331m;
        this.f2467d = c1493g;
    }
}

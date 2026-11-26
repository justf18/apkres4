package p187z;

import p001a0.C0001a;
import p093l5.C1386i;
import p126q.C1667n;
import p126q.C1668o;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: z.c1 */
/* loaded from: classes.dex */
public final class C2222c1 extends AbstractC2327i implements InterfaceC2210c {

    /* renamed from: c */
    public final /* synthetic */ C2225d1 f9096c;

    /* renamed from: d */
    public final /* synthetic */ int f9097d;

    /* renamed from: e */
    public final /* synthetic */ C1667n f9098e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222c1(C2225d1 c2225d1, int i7, C1667n c1667n) {
        super(1);
        this.f9096c = c2225d1;
        this.f9097d = i7;
        this.f9098e = c1667n;
    }

    @Override // p186y5.InterfaceC2210c
    public final Object invoke(Object obj) {
        InterfaceC2256o interfaceC2256o;
        InterfaceC2256o interfaceC2256o2;
        int i7;
        InterfaceC2256o interfaceC2256o3 = (InterfaceC2256o) obj;
        C2225d1 c2225d1 = this.f9096c;
        int i8 = c2225d1.f9107e;
        int i9 = this.f9097d;
        if (i8 == i9) {
            C1667n c1667n = c2225d1.f9108f;
            C1667n c1667n2 = this.f9098e;
            if (AbstractC2326h.m5095a(c1667n2, c1667n) && (interfaceC2256o3 instanceof C2265r)) {
                long[] jArr = c1667n2.f7212a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j7 = jArr[i10];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8;
                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((255 & j7) < 128) {
                                    int i14 = (i10 << 3) + i13;
                                    Object obj2 = c1667n2.f7213b[i14];
                                    i7 = i11;
                                    boolean z6 = c1667n2.f7214c[i14] != i9;
                                    if (z6) {
                                        C2265r c2265r = (C2265r) interfaceC2256o3;
                                        C0001a c0001a = c2265r.f9287i;
                                        c0001a.m89q(obj2, c2225d1);
                                        interfaceC2256o2 = interfaceC2256o3;
                                        C2283x c2283x = obj2 instanceof C2283x ? (C2283x) obj2 : null;
                                        if (c2283x != null) {
                                            if (!((C1668o) c0001a.f9d).m3911b(c2283x)) {
                                                c2265r.f9289k.m90r(c2283x);
                                            }
                                            C1668o c1668o = c2225d1.f9109g;
                                            if (c1668o != null) {
                                                c1668o.m3916g(c2283x);
                                                if (c1668o.f7222e == 0) {
                                                    c2225d1.f9109g = null;
                                                }
                                            }
                                        }
                                    } else {
                                        interfaceC2256o2 = interfaceC2256o3;
                                    }
                                    if (z6) {
                                        c1667n2.m3908e(i14);
                                    }
                                } else {
                                    interfaceC2256o2 = interfaceC2256o3;
                                    i7 = i11;
                                }
                                j7 >>= i7;
                                i13++;
                                i11 = i7;
                                interfaceC2256o3 = interfaceC2256o2;
                            }
                            interfaceC2256o = interfaceC2256o3;
                            if (i12 != i11) {
                                break;
                            }
                        } else {
                            interfaceC2256o = interfaceC2256o3;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        interfaceC2256o3 = interfaceC2256o;
                    }
                }
                if (c1667n2.f7216e == 0) {
                    c2225d1.f9108f = null;
                }
            }
        }
        return C1386i.f6605a;
    }
}

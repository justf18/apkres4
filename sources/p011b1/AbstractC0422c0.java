package p011b1;

import p121p1.AbstractC1591h;
import p121p1.EnumC1594k;
import p121p1.InterfaceC1585b;
import p186y5.InterfaceC2210c;
import p188z0.AbstractC2292a;
import p188z0.AbstractC2298g;
import p188z0.C2294c;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.c0 */
/* loaded from: classes.dex */
public abstract class AbstractC0422c0 extends AbstractC2298g implements InterfaceC1585b {

    /* renamed from: h */
    public boolean f2354h;

    /* renamed from: i */
    public boolean f2355i;

    /* renamed from: j */
    public final C2294c f2356j = new C2294c(0, this);

    /* renamed from: F */
    public static void m1454F(AbstractC0446o0 abstractC0446o0) {
        C0455t c0455t;
        AbstractC0446o0 abstractC0446o02 = abstractC0446o0.f2447l;
        C0453s c0453s = abstractC0446o0.f2446k;
        if (!AbstractC2326h.m5095a(abstractC0446o02 != null ? abstractC0446o02.f2446k : null, c0453s)) {
            c0453s.f2498x.f2345n.f2550r.m1585f();
            return;
        }
        InterfaceC0417a interfaceC0417aMo1438i = c0453s.f2498x.f2345n.mo1438i();
        if (interfaceC0417aMo1438i == null || (c0455t = ((C0465y) interfaceC0417aMo1438i).f2550r) == null) {
            return;
        }
        c0455t.m1585f();
    }

    /* renamed from: G */
    public static C0420b0 m1455G(int i7, int i8, AbstractC0422c0 abstractC0422c0, InterfaceC2210c interfaceC2210c) {
        if ((i7 & (-16777216)) == 0 && ((-16777216) & i8) == 0) {
            return new C0420b0(i7, i8, abstractC0422c0, interfaceC2210c);
        }
        throw new IllegalStateException(("Size(" + i7 + " x " + i8 + ") is out of range. Each dimension must be between 0 and 16777215.").toString());
    }

    /* renamed from: A */
    public abstract AbstractC0422c0 mo1456A();

    /* renamed from: B */
    public abstract boolean mo1457B();

    /* renamed from: C */
    public abstract EnumC1594k mo1458C();

    /* renamed from: D */
    public abstract C0420b0 mo1459D();

    /* renamed from: E */
    public abstract long mo1460E();

    /* renamed from: H */
    public abstract void mo1461H();

    /* renamed from: y */
    public abstract int mo1462y(AbstractC2292a abstractC2292a);

    /* renamed from: z */
    public final int m1463z(AbstractC2292a abstractC2292a) {
        int iMo1462y;
        if (!mo1457B() || (iMo1462y = mo1462y(abstractC2292a)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        long j7 = this.f9366g;
        int i7 = AbstractC1591h.f6996b;
        return iMo1462y + ((int) (j7 & 4294967295L));
    }
}

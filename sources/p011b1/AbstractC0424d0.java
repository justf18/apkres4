package p011b1;

import java.util.LinkedHashMap;
import p101m5.AbstractC1445k;
import p121p1.AbstractC1591h;
import p121p1.EnumC1594k;
import p186y5.InterfaceC2210c;
import p188z0.C2295d;
import p188z0.InterfaceC2296e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.d0 */
/* loaded from: classes.dex */
public abstract class AbstractC0424d0 extends AbstractC0422c0 implements InterfaceC2296e {

    /* renamed from: k */
    public final AbstractC0446o0 f2358k;

    /* renamed from: m */
    public LinkedHashMap f2360m;

    /* renamed from: o */
    public C0420b0 f2362o;

    /* renamed from: l */
    public long f2359l = AbstractC1591h.f6995a;

    /* renamed from: n */
    public final C2295d f2361n = new C2295d(this);

    /* renamed from: p */
    public final LinkedHashMap f2363p = new LinkedHashMap();

    public AbstractC0424d0(AbstractC0446o0 abstractC0446o0) {
        this.f2358k = abstractC0446o0;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: A */
    public final AbstractC0422c0 mo1456A() {
        AbstractC0446o0 abstractC0446o0 = this.f2358k.f2447l;
        if (abstractC0446o0 != null) {
            return abstractC0446o0.mo1493S();
        }
        return null;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: B */
    public final boolean mo1457B() {
        return this.f2362o != null;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: C */
    public final EnumC1594k mo1458C() {
        return this.f2358k.f2446k.f2494t;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: D */
    public final C0420b0 mo1459D() {
        C0420b0 c0420b0 = this.f2362o;
        if (c0420b0 != null) {
            return c0420b0;
        }
        throw new IllegalStateException("LookaheadDelegate has not been measured yet when measureResult is requested.");
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: E */
    public final long mo1460E() {
        return this.f2359l;
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: H */
    public final void mo1461H() {
        mo1467v(this.f2359l, null);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [y5.c, z5.i] */
    /* renamed from: I */
    public void mo1464I() {
        C0420b0 c0420b0Mo1459D = mo1459D();
        ((AbstractC2327i) c0420b0Mo1459D.f2352c).invoke(((AbstractC0422c0) c0420b0Mo1459D.f2353d).f2356j);
    }

    /* renamed from: J */
    public final long m1465J(AbstractC0424d0 abstractC0424d0) {
        long jM3507f = AbstractC1591h.f6995a;
        AbstractC0424d0 abstractC0424d0Mo1493S = this;
        while (!abstractC0424d0Mo1493S.equals(abstractC0424d0)) {
            long j7 = abstractC0424d0Mo1493S.f2359l;
            jM3507f = AbstractC1445k.m3507f(((int) (jM3507f >> 32)) + ((int) (j7 >> 32)), ((int) (jM3507f & 4294967295L)) + ((int) (j7 & 4294967295L)));
            AbstractC0446o0 abstractC0446o0 = abstractC0424d0Mo1493S.f2358k.f2448m;
            AbstractC2326h.m5096b(abstractC0446o0);
            abstractC0424d0Mo1493S = abstractC0446o0.mo1493S();
            AbstractC2326h.m5096b(abstractC0424d0Mo1493S);
        }
        return jM3507f;
    }

    @Override // p121p1.InterfaceC1585b
    /* renamed from: b */
    public final float mo1466b() {
        return this.f2358k.mo1466b();
    }

    @Override // p121p1.InterfaceC1585b
    public final float getDensity() {
        return this.f2358k.getDensity();
    }

    @Override // p188z0.AbstractC2298g
    /* renamed from: v */
    public final void mo1467v(long j7, InterfaceC2210c interfaceC2210c) {
        long j8 = this.f2359l;
        int i7 = AbstractC1591h.f6996b;
        if (j8 != j7) {
            this.f2359l = j7;
            AbstractC0446o0 abstractC0446o0 = this.f2358k;
            C0463x c0463x = abstractC0446o0.f2446k.f2498x.f2346o;
            if (c0463x != null) {
                c0463x.m1610A();
            }
            AbstractC0422c0.m1454F(abstractC0446o0);
        }
        if (this.f2354h) {
            return;
        }
        mo1464I();
    }
}

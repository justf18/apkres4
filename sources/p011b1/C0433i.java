package p011b1;

import android.graphics.Paint;
import p001a0.C0001a;
import p010b0.C0416h;
import p081k0.AbstractC1173c;
import p120p0.AbstractC1579l;
import p120p0.C1573f;
import p120p0.InterfaceC1571d;
import p186y5.InterfaceC2210c;
import p188z0.AbstractC2292a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.i */
/* loaded from: classes.dex */
public final class C0433i extends AbstractC0446o0 {

    /* renamed from: H */
    public static final C0001a f2393H;

    /* renamed from: F */
    public final C0464x0 f2394F;

    /* renamed from: G */
    public C0431h f2395G;

    static {
        Paint paint = new Paint(7);
        C0001a c0001a = new C0001a(26, false);
        c0001a.f9d = paint;
        paint.setColor(AbstractC1579l.m3746j(C1573f.f6959c));
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.STROKE);
        f2393H = c0001a;
    }

    public C0433i(C0453s c0453s) {
        super(c0453s);
        C0464x0 c0464x0 = new C0464x0();
        c0464x0.f6081e = 0;
        this.f2394F = c0464x0;
        c0464x0.f6085i = this;
        this.f2395G = c0453s.f2479e != null ? new C0431h(this) : null;
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: P */
    public final void mo1492P() {
        if (this.f2395G == null) {
            this.f2395G = new C0431h(this);
        }
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: S */
    public final AbstractC0424d0 mo1493S() {
        return this.f2395G;
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: V */
    public final AbstractC1173c mo1494V() {
        return this.f2394F;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5 A[PHI: r3
  0x00e5: PHI (r3v3 b1.g) = (r3v2 b1.g), (r3v4 b1.g), (r3v4 b1.g) binds: [B:29:0x005b, B:35:0x008e, B:37:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p011b1.AbstractC0446o0
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo1495Z(p011b1.C0445o r14, long r15, p011b1.C0429g r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0433i.mo1495Z(b1.o, long, b1.g, boolean, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x014d A[Catch: all -> 0x0167, PHI: r2
  0x014d: PHI (r2v7 k0.c) = (r2v5 k0.c), (r2v6 k0.c) binds: [B:75:0x0145, B:78:0x014a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0167, blocks: (B:77:0x0148, B:80:0x014d, B:82:0x0153, B:84:0x0158, B:88:0x0160, B:90:0x0164, B:95:0x016d), top: B:107:0x0148, outer: #1 }] */
    @Override // p188z0.InterfaceC2296e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p188z0.AbstractC2298g mo1490a(long r13) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p011b1.C0433i.mo1490a(long):z0.g");
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: g0 */
    public final void mo1496g0(InterfaceC1571d interfaceC1571d) {
        C0453s c0453s = this.f2446k;
        InterfaceC0454s0 interfaceC0454s0M1608q = AbstractC0459v.m1608q(c0453s);
        C0416h c0416hM1569p = c0453s.m1569p();
        int i7 = c0416hM1569p.f2331e;
        if (i7 > 0) {
            Object[] objArr = c0416hM1569p.f2329c;
            int i8 = 0;
            do {
                C0453s c0453s2 = (C0453s) objArr[i8];
                if (c0453s2.m1578y()) {
                    c0453s2.m1562i(interfaceC1571d);
                }
                i8++;
            } while (i8 < i7);
        }
        if (interfaceC0454s0M1608q.getShowLayoutBounds()) {
            m1518N(interfaceC1571d, f2393H);
        }
    }

    @Override // p188z0.AbstractC2298g
    /* renamed from: v */
    public final void mo1467v(long j7, InterfaceC2210c interfaceC2210c) {
        m1535h0(j7, interfaceC2210c);
        if (this.f2354h) {
            return;
        }
        m1534f0();
        this.f2446k.f2498x.f2345n.m1616B();
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: y */
    public final int mo1462y(AbstractC2292a abstractC2292a) {
        C0431h c0431h = this.f2395G;
        if (c0431h != null) {
            return c0431h.mo1462y(abstractC2292a);
        }
        C0465y c0465y = this.f2446k.f2498x.f2345n;
        C0455t c0455t = c0465y.f2550r;
        C0418a0 c0418a0 = c0465y.f2539B;
        if (c0418a0.f2333b == 1) {
            c0455t.f2504d = true;
            if (c0455t.f2502b) {
                c0418a0.f2335d = true;
                c0418a0.f2336e = true;
            }
        } else {
            c0455t.f2505e = true;
        }
        c0465y.mo1437g().f2355i = true;
        c0465y.mo1439j();
        c0465y.mo1437g().f2355i = false;
        Integer num = (Integer) c0455t.f2507g.get(abstractC2292a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}

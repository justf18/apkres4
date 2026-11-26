package p011b1;

import android.graphics.Paint;
import p001a0.C0001a;
import p081k0.AbstractC1173c;
import p120p0.AbstractC1579l;
import p120p0.C1573f;
import p120p0.InterfaceC1571d;
import p186y5.InterfaceC2210c;
import p188z0.AbstractC2292a;
import p188z0.AbstractC2298g;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.n */
/* loaded from: classes.dex */
public final class C0443n extends AbstractC0446o0 {

    /* renamed from: H */
    public static final C0001a f2429H;

    /* renamed from: F */
    public C0419b f2430F;

    /* renamed from: G */
    public C0441m f2431G;

    static {
        Paint paint = new Paint(7);
        C0001a c0001a = new C0001a(26, false);
        c0001a.f9d = paint;
        paint.setColor(AbstractC1579l.m3746j(C1573f.f6960d));
        paint.setStrokeWidth(1.0f);
        paint.setStyle(Paint.Style.STROKE);
        f2429H = c0001a;
    }

    public C0443n(C0453s c0453s, C0419b c0419b) {
        super(c0453s);
        this.f2430F = c0419b;
        this.f2431G = c0453s.f2479e != null ? new C0441m(this) : null;
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: P */
    public final void mo1492P() {
        if (this.f2431G == null) {
            this.f2431G = new C0441m(this);
        }
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: S */
    public final AbstractC0424d0 mo1493S() {
        return this.f2431G;
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: V */
    public final AbstractC1173c mo1494V() {
        return this.f2430F.f6079c;
    }

    @Override // p188z0.InterfaceC2296e
    /* renamed from: a */
    public final AbstractC2298g mo1490a(long j7) {
        m5072x(j7);
        C0419b c0419b = this.f2430F;
        AbstractC2326h.m5096b(this.f2447l);
        AbstractC2326h.m5097c("null cannot be cast to non-null type androidx.compose.ui.layout.LayoutModifier", c0419b.f2349o);
        throw new ClassCastException();
    }

    @Override // p011b1.AbstractC0446o0
    /* renamed from: g0 */
    public final void mo1496g0(InterfaceC1571d interfaceC1571d) {
        AbstractC0446o0 abstractC0446o0 = this.f2447l;
        AbstractC2326h.m5096b(abstractC0446o0);
        abstractC0446o0.m1517M(interfaceC1571d);
        if (AbstractC0459v.m1608q(this.f2446k).getShowLayoutBounds()) {
            m1518N(interfaceC1571d, f2429H);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [y5.c, z5.i] */
    @Override // p188z0.AbstractC2298g
    /* renamed from: v */
    public final void mo1467v(long j7, InterfaceC2210c interfaceC2210c) {
        m1535h0(j7, interfaceC2210c);
        if (this.f2354h) {
            return;
        }
        m1534f0();
        C0420b0 c0420b0Mo1459D = mo1459D();
        ((AbstractC2327i) c0420b0Mo1459D.f2352c).invoke(((AbstractC0422c0) c0420b0Mo1459D.f2353d).f2356j);
    }

    @Override // p011b1.AbstractC0422c0
    /* renamed from: y */
    public final int mo1462y(AbstractC2292a abstractC2292a) {
        C0441m c0441m = this.f2431G;
        if (c0441m == null) {
            return AbstractC0459v.m1595c(this, abstractC2292a);
        }
        Integer num = (Integer) c0441m.f2363p.get(abstractC2292a);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }
}

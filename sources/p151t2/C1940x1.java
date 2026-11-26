package p151t2;

import android.view.WindowInsets;
import p090l2.C1353c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.x1 */
/* loaded from: classes.dex */
public class C1940x1 extends AbstractC1937w1 {

    /* renamed from: m */
    public C1353c f7881m;

    public C1940x1(C1879e2 c1879e2, WindowInsets windowInsets) {
        super(c1879e2, windowInsets);
        this.f7881m = null;
    }

    @Override // p151t2.C1867b2
    /* renamed from: b */
    public C1879e2 mo4221b() {
        return C1879e2.m4254h(null, this.f7876c.consumeStableInsets());
    }

    @Override // p151t2.C1867b2
    /* renamed from: c */
    public C1879e2 mo4222c() {
        return C1879e2.m4254h(null, this.f7876c.consumeSystemWindowInsets());
    }

    @Override // p151t2.C1867b2
    /* renamed from: h */
    public final C1353c mo4225h() {
        if (this.f7881m == null) {
            WindowInsets windowInsets = this.f7876c;
            this.f7881m = C1353c.m3332b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f7881m;
    }

    @Override // p151t2.C1867b2
    /* renamed from: m */
    public boolean mo4230m() {
        return this.f7876c.isConsumed();
    }

    @Override // p151t2.C1867b2
    /* renamed from: q */
    public void mo4234q(C1353c c1353c) {
        this.f7881m = c1353c;
    }
}

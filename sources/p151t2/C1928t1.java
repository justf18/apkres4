package p151t2;

import android.view.WindowInsets;
import okhttp3.internal.platform.AbstractC1564a;
import p090l2.C1353c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.t1 */
/* loaded from: classes.dex */
public class C1928t1 extends AbstractC1934v1 {

    /* renamed from: c */
    public final WindowInsets.Builder f7867c;

    public C1928t1() {
        this.f7867c = AbstractC1564a.m3688c();
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: b */
    public C1879e2 mo4420b() {
        m4450a();
        C1879e2 c1879e2M4254h = C1879e2.m4254h(null, this.f7867c.build());
        c1879e2M4254h.f7805a.mo4232o(this.f7869b);
        return c1879e2M4254h;
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: d */
    public void mo4437d(C1353c c1353c) {
        this.f7867c.setMandatorySystemGestureInsets(c1353c.m3334d());
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: e */
    public void mo4421e(C1353c c1353c) {
        this.f7867c.setStableInsets(c1353c.m3334d());
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: f */
    public void mo4438f(C1353c c1353c) {
        this.f7867c.setSystemGestureInsets(c1353c.m3334d());
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: g */
    public void mo4422g(C1353c c1353c) {
        this.f7867c.setSystemWindowInsets(c1353c.m3334d());
    }

    @Override // p151t2.AbstractC1934v1
    /* renamed from: h */
    public void mo4439h(C1353c c1353c) {
        this.f7867c.setTappableElementInsets(c1353c.m3334d());
    }

    public C1928t1(C1879e2 c1879e2) {
        WindowInsets.Builder builderM3688c;
        super(c1879e2);
        WindowInsets windowInsetsM4260g = c1879e2.m4260g();
        if (windowInsetsM4260g != null) {
            builderM3688c = AbstractC1564a.m3689d(windowInsetsM4260g);
        } else {
            builderM3688c = AbstractC1564a.m3688c();
        }
        this.f7867c = builderM3688c;
    }
}

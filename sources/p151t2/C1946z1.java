package p151t2;

import android.view.WindowInsets;
import p090l2.C1353c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: t2.z1 */
/* loaded from: classes.dex */
public class C1946z1 extends C1943y1 {

    /* renamed from: n */
    public C1353c f7895n;

    /* renamed from: o */
    public C1353c f7896o;

    /* renamed from: p */
    public C1353c f7897p;

    public C1946z1(C1879e2 c1879e2, WindowInsets windowInsets) {
        super(c1879e2, windowInsets);
        this.f7895n = null;
        this.f7896o = null;
        this.f7897p = null;
    }

    @Override // p151t2.C1867b2
    /* renamed from: g */
    public C1353c mo4224g() {
        if (this.f7896o == null) {
            this.f7896o = C1353c.m3333c(this.f7876c.getMandatorySystemGestureInsets());
        }
        return this.f7896o;
    }

    @Override // p151t2.C1867b2
    /* renamed from: i */
    public C1353c mo4226i() {
        if (this.f7895n == null) {
            this.f7895n = C1353c.m3333c(this.f7876c.getSystemGestureInsets());
        }
        return this.f7895n;
    }

    @Override // p151t2.C1867b2
    /* renamed from: k */
    public C1353c mo4228k() {
        if (this.f7897p == null) {
            this.f7897p = C1353c.m3333c(this.f7876c.getTappableElementInsets());
        }
        return this.f7897p;
    }

    @Override // p151t2.AbstractC1937w1, p151t2.C1867b2
    /* renamed from: l */
    public C1879e2 mo4229l(int i7, int i8, int i9, int i10) {
        return C1879e2.m4254h(null, this.f7876c.inset(i7, i8, i9, i10));
    }

    @Override // p151t2.C1940x1, p151t2.C1867b2
    /* renamed from: q */
    public void mo4234q(C1353c c1353c) {
    }
}

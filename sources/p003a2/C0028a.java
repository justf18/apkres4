package p003a2;

import p012b2.AbstractInterpolatorC0490o;
import p171w1.C2074j;
import p171w1.C2077m;
import p171w1.InterfaceC2076l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: a2.a */
/* loaded from: classes.dex */
public final class C0028a extends AbstractInterpolatorC0490o {

    /* renamed from: a */
    public final C2077m f57a;

    /* renamed from: b */
    public C2074j f58b;

    /* renamed from: c */
    public InterfaceC2076l f59c;

    public C0028a() {
        C2077m c2077m = new C2077m();
        c2077m.f8224k = false;
        this.f57a = c2077m;
        this.f59c = c2077m;
    }

    @Override // p012b2.AbstractInterpolatorC0490o
    /* renamed from: a */
    public final float mo112a() {
        return this.f59c.mo4631b();
    }

    /* renamed from: b */
    public final void m113b(float f7, float f8, float f9, float f10, float f11, float f12) {
        C2077m c2077m = this.f57a;
        this.f59c = c2077m;
        c2077m.f8225l = f7;
        boolean z6 = f7 > f8;
        c2077m.f8224k = z6;
        if (z6) {
            c2077m.m4633d(-f9, f7 - f8, f11, f12, f10);
        } else {
            c2077m.m4633d(f9, f8 - f7, f11, f12, f10);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f7) {
        return this.f59c.getInterpolation(f7);
    }
}

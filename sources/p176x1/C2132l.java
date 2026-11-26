package p176x1;

import p164v1.C2026c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.l */
/* loaded from: classes.dex */
public final class C2132l extends AbstractC2133m {
    @Override // p176x1.AbstractC2133m
    /* renamed from: V */
    public final void mo4739V(int i7, int i8, int i9, int i10) {
        int iM4718r = this.f8683A0 + this.f8684B0;
        int iM4714l = this.f8690w0 + this.f8691x0;
        if (this.f8681v0 > 0) {
            iM4718r += this.f8680u0[0].m4718r();
            iM4714l += this.f8680u0[0].m4714l();
        }
        int iMax = Math.max(this.f8570d0, iM4718r);
        int iMax2 = Math.max(this.f8572e0, iM4714l);
        if (i7 != 1073741824) {
            i8 = i7 == Integer.MIN_VALUE ? Math.min(iMax, i8) : i7 == 0 ? iMax : 0;
        }
        if (i9 != 1073741824) {
            i10 = i9 == Integer.MIN_VALUE ? Math.min(iMax2, i10) : i9 == 0 ? iMax2 : 0;
        }
        this.f8686D0 = i8;
        this.f8687E0 = i10;
        m4703P(i8);
        m4700M(i10);
        this.f8685C0 = this.f8681v0 > 0;
    }

    @Override // p176x1.C2125e
    /* renamed from: b */
    public final void mo4673b(C2026c c2026c, boolean z6) {
        super.mo4673b(c2026c, z6);
        if (this.f8681v0 > 0) {
            C2125e c2125e = this.f8680u0[0];
            c2125e.m4694E();
            c2125e.f8576g0 = 0.5f;
            c2125e.f8574f0 = 0.5f;
            c2125e.m4708e(2, this, 2, 0);
            c2125e.m4708e(4, this, 4, 0);
            c2125e.m4708e(3, this, 3, 0);
            c2125e.m4708e(5, this, 5, 0);
        }
    }
}

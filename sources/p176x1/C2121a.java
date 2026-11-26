package p176x1;

import androidx.activity.AbstractC0068h;
import java.util.HashMap;
import p164v1.C2025b;
import p164v1.C2026c;
import p164v1.C2028e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.a */
/* loaded from: classes.dex */
public final class C2121a extends C2130j {

    /* renamed from: w0 */
    public int f8502w0 = 0;

    /* renamed from: x0 */
    public boolean f8503x0 = true;

    /* renamed from: y0 */
    public int f8504y0 = 0;

    /* renamed from: z0 */
    public boolean f8505z0 = false;

    @Override // p176x1.C2125e
    /* renamed from: B */
    public final boolean mo4669B() {
        return this.f8505z0;
    }

    @Override // p176x1.C2125e
    /* renamed from: C */
    public final boolean mo4670C() {
        return this.f8505z0;
    }

    /* renamed from: V */
    public final boolean m4671V() {
        int i7;
        int i8;
        int i9;
        boolean z6 = true;
        int i10 = 0;
        while (true) {
            i7 = this.f8681v0;
            if (i10 >= i7) {
                break;
            }
            C2125e c2125e = this.f8680u0[i10];
            if ((this.f8503x0 || c2125e.mo4674c()) && ((((i8 = this.f8502w0) == 0 || i8 == 1) && !c2125e.mo4669B()) || (((i9 = this.f8502w0) == 2 || i9 == 3) && !c2125e.mo4670C()))) {
                z6 = false;
            }
            i10++;
        }
        if (!z6 || i7 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z7 = false;
        for (int i11 = 0; i11 < this.f8681v0; i11++) {
            C2125e c2125e2 = this.f8680u0[i11];
            if (this.f8503x0 || c2125e2.mo4674c()) {
                if (!z7) {
                    int i12 = this.f8502w0;
                    if (i12 == 0) {
                        iMax = c2125e2.mo4712j(2).m4679d();
                    } else if (i12 == 1) {
                        iMax = c2125e2.mo4712j(4).m4679d();
                    } else if (i12 == 2) {
                        iMax = c2125e2.mo4712j(3).m4679d();
                    } else if (i12 == 3) {
                        iMax = c2125e2.mo4712j(5).m4679d();
                    }
                    z7 = true;
                }
                int i13 = this.f8502w0;
                if (i13 == 0) {
                    iMax = Math.min(iMax, c2125e2.mo4712j(2).m4679d());
                } else if (i13 == 1) {
                    iMax = Math.max(iMax, c2125e2.mo4712j(4).m4679d());
                } else if (i13 == 2) {
                    iMax = Math.min(iMax, c2125e2.mo4712j(3).m4679d());
                } else if (i13 == 3) {
                    iMax = Math.max(iMax, c2125e2.mo4712j(5).m4679d());
                }
            }
        }
        int i14 = iMax + this.f8504y0;
        int i15 = this.f8502w0;
        if (i15 == 0 || i15 == 1) {
            m4698K(i14, i14);
        } else {
            m4699L(i14, i14);
        }
        this.f8505z0 = true;
        return true;
    }

    /* renamed from: W */
    public final int m4672W() {
        int i7 = this.f8502w0;
        if (i7 == 0 || i7 == 1) {
            return 0;
        }
        return (i7 == 2 || i7 == 3) ? 1 : -1;
    }

    @Override // p176x1.C2125e
    /* renamed from: b */
    public final void mo4673b(C2026c c2026c, boolean z6) {
        boolean z7;
        int i7;
        C2123c[] c2123cArr = this.f8554R;
        C2123c c2123c = this.f8546J;
        c2123cArr[0] = c2123c;
        int i8 = 2;
        C2123c c2123c2 = this.f8547K;
        c2123cArr[2] = c2123c2;
        C2123c c2123c3 = this.f8548L;
        c2123cArr[1] = c2123c3;
        C2123c c2123c4 = this.f8549M;
        c2123cArr[3] = c2123c4;
        for (C2123c c2123c5 : c2123cArr) {
            c2123c5.f8531i = c2026c.m4580k(c2123c5);
        }
        int i9 = this.f8502w0;
        if (i9 < 0 || i9 >= 4) {
            return;
        }
        C2123c c2123c6 = c2123cArr[i9];
        if (!this.f8505z0) {
            m4671V();
        }
        if (this.f8505z0) {
            this.f8505z0 = false;
            int i10 = this.f8502w0;
            if (i10 == 0 || i10 == 1) {
                c2026c.m4573d(c2123c.f8531i, this.f8564a0);
                c2026c.m4573d(c2123c3.f8531i, this.f8564a0);
                return;
            } else {
                if (i10 == 2 || i10 == 3) {
                    c2026c.m4573d(c2123c2.f8531i, this.f8566b0);
                    c2026c.m4573d(c2123c4.f8531i, this.f8566b0);
                    return;
                }
                return;
            }
        }
        for (int i11 = 0; i11 < this.f8681v0; i11++) {
            C2125e c2125e = this.f8680u0[i11];
            if (this.f8503x0 || c2125e.mo4674c()) {
                int i12 = this.f8502w0;
                EnumC2124d enumC2124d = EnumC2124d.f8534e;
                if (((i12 == 0 || i12 == 1) && c2125e.f8557U[0] == enumC2124d && c2125e.f8546J.f8528f != null && c2125e.f8548L.f8528f != null) || ((i12 == 2 || i12 == 3) && c2125e.f8557U[1] == enumC2124d && c2125e.f8547K.f8528f != null && c2125e.f8549M.f8528f != null)) {
                    z7 = true;
                    break;
                }
            }
        }
        z7 = false;
        boolean z8 = c2123c.m4682g() || c2123c3.m4682g();
        boolean z9 = c2123c2.m4682g() || c2123c4.m4682g();
        int i13 = !(!z7 && (((i7 = this.f8502w0) == 0 && z8) || ((i7 == 2 && z9) || ((i7 == 1 && z8) || (i7 == 3 && z9))))) ? 4 : 5;
        int i14 = 0;
        while (i14 < this.f8681v0) {
            C2125e c2125e2 = this.f8680u0[i14];
            if (this.f8503x0 || c2125e2.mo4674c()) {
                C2028e c2028eM4580k = c2026c.m4580k(c2125e2.f8554R[this.f8502w0]);
                C2123c[] c2123cArr2 = c2125e2.f8554R;
                int i15 = this.f8502w0;
                C2123c c2123c7 = c2123cArr2[i15];
                c2123c7.f8531i = c2028eM4580k;
                C2123c c2123c8 = c2123c7.f8528f;
                int i16 = (c2123c8 == null || c2123c8.f8526d != this) ? 0 : c2123c7.f8529g;
                if (i15 == 0 || i15 == i8) {
                    C2028e c2028e = c2123c6.f8531i;
                    int i17 = this.f8504y0 - i16;
                    C2025b c2025bM4581l = c2026c.m4581l();
                    C2028e c2028eM4582m = c2026c.m4582m();
                    c2028eM4582m.f8057f = 0;
                    c2025bM4581l.m4562c(c2028e, c2028eM4580k, c2028eM4582m, i17);
                    c2026c.m4572c(c2025bM4581l);
                } else {
                    C2028e c2028e2 = c2123c6.f8531i;
                    int i18 = this.f8504y0 + i16;
                    C2025b c2025bM4581l2 = c2026c.m4581l();
                    C2028e c2028eM4582m2 = c2026c.m4582m();
                    c2028eM4582m2.f8057f = 0;
                    c2025bM4581l2.m4561b(c2028e2, c2028eM4580k, c2028eM4582m2, i18);
                    c2026c.m4572c(c2025bM4581l2);
                }
                c2026c.m4574e(c2123c6.f8531i, c2028eM4580k, this.f8504y0 + i16, i13);
            }
            i14++;
            i8 = 2;
        }
        int i19 = this.f8502w0;
        if (i19 == 0) {
            c2026c.m4574e(c2123c3.f8531i, c2123c.f8531i, 0, 8);
            c2026c.m4574e(c2123c.f8531i, this.f8558V.f8548L.f8531i, 0, 4);
            c2026c.m4574e(c2123c.f8531i, this.f8558V.f8546J.f8531i, 0, 0);
            return;
        }
        if (i19 == 1) {
            c2026c.m4574e(c2123c.f8531i, c2123c3.f8531i, 0, 8);
            c2026c.m4574e(c2123c.f8531i, this.f8558V.f8546J.f8531i, 0, 4);
            c2026c.m4574e(c2123c.f8531i, this.f8558V.f8548L.f8531i, 0, 0);
        } else if (i19 == 2) {
            c2026c.m4574e(c2123c4.f8531i, c2123c2.f8531i, 0, 8);
            c2026c.m4574e(c2123c2.f8531i, this.f8558V.f8549M.f8531i, 0, 4);
            c2026c.m4574e(c2123c2.f8531i, this.f8558V.f8547K.f8531i, 0, 0);
        } else if (i19 == 3) {
            c2026c.m4574e(c2123c2.f8531i, c2123c4.f8531i, 0, 8);
            c2026c.m4574e(c2123c2.f8531i, this.f8558V.f8547K.f8531i, 0, 4);
            c2026c.m4574e(c2123c2.f8531i, this.f8558V.f8549M.f8531i, 0, 0);
        }
    }

    @Override // p176x1.C2125e
    /* renamed from: c */
    public final boolean mo4674c() {
        return true;
    }

    @Override // p176x1.C2130j, p176x1.C2125e
    /* renamed from: g */
    public final void mo4675g(C2125e c2125e, HashMap map) {
        super.mo4675g(c2125e, map);
        C2121a c2121a = (C2121a) c2125e;
        this.f8502w0 = c2121a.f8502w0;
        this.f8503x0 = c2121a.f8503x0;
        this.f8504y0 = c2121a.f8504y0;
    }

    @Override // p176x1.C2125e
    public final String toString() {
        String strM152l = AbstractC0068h.m152l(new StringBuilder("[Barrier] "), this.f8584k0, " {");
        for (int i7 = 0; i7 < this.f8681v0; i7++) {
            C2125e c2125e = this.f8680u0[i7];
            if (i7 > 0) {
                strM152l = AbstractC0068h.m150j(strM152l, ", ");
            }
            strM152l = strM152l + c2125e.f8584k0;
        }
        return AbstractC0068h.m150j(strM152l, "}");
    }
}

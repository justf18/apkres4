package p182y1;

import java.util.ArrayList;
import p176x1.C2123c;
import p176x1.C2125e;
import p176x1.C2130j;
import p176x1.EnumC2124d;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.m */
/* loaded from: classes.dex */
public final class C2191m extends AbstractC2193o {

    /* renamed from: k */
    public C2184f f9022k;

    /* renamed from: l */
    public C2179a f9023l;

    @Override // p182y1.InterfaceC2182d
    /* renamed from: a */
    public final void mo4832a(InterfaceC2182d interfaceC2182d) {
        float f7;
        float f8;
        float f9;
        int i7;
        if (AbstractC2233g0.m4899f(this.f9039j) == 3) {
            C2125e c2125e = this.f9031b;
            m4874l(c2125e.f8547K, c2125e.f8549M, 1);
            return;
        }
        C2185g c2185g = this.f9034e;
        boolean z6 = c2185g.f9007c;
        EnumC2124d enumC2124d = EnumC2124d.f8534e;
        if (z6 && !c2185g.f9014j && this.f9033d == enumC2124d) {
            C2125e c2125e2 = this.f9031b;
            int i8 = c2125e2.f8599s;
            if (i8 == 2) {
                C2125e c2125e3 = c2125e2.f8558V;
                if (c2125e3 != null) {
                    if (c2125e3.f8571e.f9034e.f9014j) {
                        c2185g.mo4849d((int) ((r1.f9011g * c2125e2.f8608z) + 0.5f));
                    }
                }
            } else if (i8 == 3) {
                C2185g c2185g2 = c2125e2.f8569d.f9034e;
                if (c2185g2.f9014j) {
                    int i9 = c2125e2.f8562Z;
                    if (i9 == -1) {
                        f7 = c2185g2.f9011g;
                        f8 = c2125e2.f8561Y;
                    } else if (i9 == 0) {
                        f9 = c2185g2.f9011g * c2125e2.f8561Y;
                        i7 = (int) (f9 + 0.5f);
                        c2185g.mo4849d(i7);
                    } else if (i9 != 1) {
                        i7 = 0;
                        c2185g.mo4849d(i7);
                    } else {
                        f7 = c2185g2.f9011g;
                        f8 = c2125e2.f8561Y;
                    }
                    f9 = f7 / f8;
                    i7 = (int) (f9 + 0.5f);
                    c2185g.mo4849d(i7);
                }
            }
        }
        C2184f c2184f = this.f9037h;
        boolean z7 = c2184f.f9007c;
        ArrayList arrayList = c2184f.f9016l;
        if (z7) {
            C2184f c2184f2 = this.f9038i;
            boolean z8 = c2184f2.f9007c;
            ArrayList arrayList2 = c2184f2.f9016l;
            if (z8) {
                if (c2184f.f9014j && c2184f2.f9014j && c2185g.f9014j) {
                    return;
                }
                if (!c2185g.f9014j && this.f9033d == enumC2124d) {
                    C2125e c2125e4 = this.f9031b;
                    if (c2125e4.f8597r == 0 && !c2125e4.m4726z()) {
                        C2184f c2184f3 = (C2184f) arrayList.get(0);
                        C2184f c2184f4 = (C2184f) arrayList2.get(0);
                        int i10 = c2184f3.f9011g + c2184f.f9010f;
                        int i11 = c2184f4.f9011g + c2184f2.f9010f;
                        c2184f.mo4849d(i10);
                        c2184f2.mo4849d(i11);
                        c2185g.mo4849d(i11 - i10);
                        return;
                    }
                }
                if (!c2185g.f9014j && this.f9033d == enumC2124d && this.f9030a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    C2184f c2184f5 = (C2184f) arrayList.get(0);
                    int i12 = (((C2184f) arrayList2.get(0)).f9011g + c2184f2.f9010f) - (c2184f5.f9011g + c2184f.f9010f);
                    int i13 = c2185g.f9017m;
                    if (i12 < i13) {
                        c2185g.mo4849d(i12);
                    } else {
                        c2185g.mo4849d(i13);
                    }
                }
                if (c2185g.f9014j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    C2184f c2184f6 = (C2184f) arrayList.get(0);
                    C2184f c2184f7 = (C2184f) arrayList2.get(0);
                    int i14 = c2184f6.f9011g;
                    int i15 = c2184f.f9010f + i14;
                    int i16 = c2184f7.f9011g;
                    int i17 = c2184f2.f9010f + i16;
                    float f10 = this.f9031b.f8576g0;
                    if (c2184f6 == c2184f7) {
                        f10 = 0.5f;
                    } else {
                        i14 = i15;
                        i16 = i17;
                    }
                    c2184f.mo4849d((int) ((((i16 - i14) - c2185g.f9011g) * f10) + i14 + 0.5f));
                    c2184f2.mo4849d(c2184f.f9011g + c2185g.f9011g);
                }
            }
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: d */
    public final void mo4833d() {
        C2125e c2125e;
        C2125e c2125e2;
        C2125e c2125e3;
        C2125e c2125e4;
        C2184f c2184f = this.f9022k;
        C2125e c2125e5 = this.f9031b;
        boolean z6 = c2125e5.f8563a;
        C2185g c2185g = this.f9034e;
        if (z6) {
            c2185g.mo4849d(c2125e5.m4714l());
        }
        boolean z7 = c2185g.f9014j;
        ArrayList arrayList = c2185g.f9015k;
        ArrayList arrayList2 = c2185g.f9016l;
        EnumC2124d enumC2124d = EnumC2124d.f8535f;
        EnumC2124d enumC2124d2 = EnumC2124d.f8532c;
        EnumC2124d enumC2124d3 = EnumC2124d.f8534e;
        C2184f c2184f2 = this.f9038i;
        C2184f c2184f3 = this.f9037h;
        if (!z7) {
            C2125e c2125e6 = this.f9031b;
            this.f9033d = c2125e6.f8557U[1];
            if (c2125e6.f8541E) {
                this.f9023l = new C2179a(this);
            }
            EnumC2124d enumC2124d4 = this.f9033d;
            if (enumC2124d4 != enumC2124d3) {
                if (enumC2124d4 == enumC2124d && (c2125e4 = this.f9031b.f8558V) != null && c2125e4.f8557U[1] == enumC2124d2) {
                    int iM4714l = (c2125e4.m4714l() - this.f9031b.f8547K.m4680e()) - this.f9031b.f8549M.m4680e();
                    AbstractC2193o.m4869b(c2184f3, c2125e4.f8571e.f9037h, this.f9031b.f8547K.m4680e());
                    AbstractC2193o.m4869b(c2184f2, c2125e4.f8571e.f9038i, -this.f9031b.f8549M.m4680e());
                    c2185g.mo4849d(iM4714l);
                    return;
                }
                if (enumC2124d4 == enumC2124d2) {
                    c2185g.mo4849d(this.f9031b.m4714l());
                }
            }
        } else if (this.f9033d == enumC2124d && (c2125e2 = (c2125e = this.f9031b).f8558V) != null && c2125e2.f8557U[1] == enumC2124d2) {
            AbstractC2193o.m4869b(c2184f3, c2125e2.f8571e.f9037h, c2125e.f8547K.m4680e());
            AbstractC2193o.m4869b(c2184f2, c2125e2.f8571e.f9038i, -this.f9031b.f8549M.m4680e());
            return;
        }
        boolean z8 = c2185g.f9014j;
        if (z8) {
            C2125e c2125e7 = this.f9031b;
            if (c2125e7.f8563a) {
                C2123c[] c2123cArr = c2125e7.f8554R;
                C2123c c2123c = c2123cArr[2];
                C2123c c2123c2 = c2123c.f8528f;
                if (c2123c2 != null && c2123cArr[3].f8528f != null) {
                    if (c2125e7.m4726z()) {
                        c2184f3.f9010f = this.f9031b.f8554R[2].m4680e();
                        c2184f2.f9010f = -this.f9031b.f8554R[3].m4680e();
                    } else {
                        C2184f c2184fM4870h = AbstractC2193o.m4870h(this.f9031b.f8554R[2]);
                        if (c2184fM4870h != null) {
                            AbstractC2193o.m4869b(c2184f3, c2184fM4870h, this.f9031b.f8554R[2].m4680e());
                        }
                        C2184f c2184fM4870h2 = AbstractC2193o.m4870h(this.f9031b.f8554R[3]);
                        if (c2184fM4870h2 != null) {
                            AbstractC2193o.m4869b(c2184f2, c2184fM4870h2, -this.f9031b.f8554R[3].m4680e());
                        }
                        c2184f3.f9006b = true;
                        c2184f2.f9006b = true;
                    }
                    C2125e c2125e8 = this.f9031b;
                    if (c2125e8.f8541E) {
                        AbstractC2193o.m4869b(c2184f, c2184f3, c2125e8.f8568c0);
                        return;
                    }
                    return;
                }
                if (c2123c2 != null) {
                    C2184f c2184fM4870h3 = AbstractC2193o.m4870h(c2123c);
                    if (c2184fM4870h3 != null) {
                        AbstractC2193o.m4869b(c2184f3, c2184fM4870h3, this.f9031b.f8554R[2].m4680e());
                        AbstractC2193o.m4869b(c2184f2, c2184f3, c2185g.f9011g);
                        C2125e c2125e9 = this.f9031b;
                        if (c2125e9.f8541E) {
                            AbstractC2193o.m4869b(c2184f, c2184f3, c2125e9.f8568c0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C2123c c2123c3 = c2123cArr[3];
                if (c2123c3.f8528f != null) {
                    C2184f c2184fM4870h4 = AbstractC2193o.m4870h(c2123c3);
                    if (c2184fM4870h4 != null) {
                        AbstractC2193o.m4869b(c2184f2, c2184fM4870h4, -this.f9031b.f8554R[3].m4680e());
                        AbstractC2193o.m4869b(c2184f3, c2184f2, -c2185g.f9011g);
                    }
                    C2125e c2125e10 = this.f9031b;
                    if (c2125e10.f8541E) {
                        AbstractC2193o.m4869b(c2184f, c2184f3, c2125e10.f8568c0);
                        return;
                    }
                    return;
                }
                C2123c c2123c4 = c2123cArr[4];
                if (c2123c4.f8528f != null) {
                    C2184f c2184fM4870h5 = AbstractC2193o.m4870h(c2123c4);
                    if (c2184fM4870h5 != null) {
                        AbstractC2193o.m4869b(c2184f, c2184fM4870h5, 0);
                        AbstractC2193o.m4869b(c2184f3, c2184f, -this.f9031b.f8568c0);
                        AbstractC2193o.m4869b(c2184f2, c2184f3, c2185g.f9011g);
                        return;
                    }
                    return;
                }
                if ((c2125e7 instanceof C2130j) || c2125e7.f8558V == null || c2125e7.mo4712j(7).f8528f != null) {
                    return;
                }
                C2125e c2125e11 = this.f9031b;
                AbstractC2193o.m4869b(c2184f3, c2125e11.f8558V.f8571e.f9037h, c2125e11.m4720t());
                AbstractC2193o.m4869b(c2184f2, c2184f3, c2185g.f9011g);
                C2125e c2125e12 = this.f9031b;
                if (c2125e12.f8541E) {
                    AbstractC2193o.m4869b(c2184f, c2184f3, c2125e12.f8568c0);
                    return;
                }
                return;
            }
        }
        if (z8 || this.f9033d != enumC2124d3) {
            c2185g.m4847b(this);
        } else {
            C2125e c2125e13 = this.f9031b;
            int i7 = c2125e13.f8599s;
            if (i7 == 2) {
                C2125e c2125e14 = c2125e13.f8558V;
                if (c2125e14 != null) {
                    C2185g c2185g2 = c2125e14.f8571e.f9034e;
                    arrayList2.add(c2185g2);
                    c2185g2.f9015k.add(c2185g);
                    c2185g.f9006b = true;
                    arrayList.add(c2184f3);
                    arrayList.add(c2184f2);
                }
            } else if (i7 == 3 && !c2125e13.m4726z()) {
                C2125e c2125e15 = this.f9031b;
                if (c2125e15.f8597r != 3) {
                    C2185g c2185g3 = c2125e15.f8569d.f9034e;
                    arrayList2.add(c2185g3);
                    c2185g3.f9015k.add(c2185g);
                    c2185g.f9006b = true;
                    arrayList.add(c2184f3);
                    arrayList.add(c2184f2);
                }
            }
        }
        C2125e c2125e16 = this.f9031b;
        C2123c[] c2123cArr2 = c2125e16.f8554R;
        C2123c c2123c5 = c2123cArr2[2];
        C2123c c2123c6 = c2123c5.f8528f;
        if (c2123c6 != null && c2123cArr2[3].f8528f != null) {
            if (c2125e16.m4726z()) {
                c2184f3.f9010f = this.f9031b.f8554R[2].m4680e();
                c2184f2.f9010f = -this.f9031b.f8554R[3].m4680e();
            } else {
                C2184f c2184fM4870h6 = AbstractC2193o.m4870h(this.f9031b.f8554R[2]);
                C2184f c2184fM4870h7 = AbstractC2193o.m4870h(this.f9031b.f8554R[3]);
                if (c2184fM4870h6 != null) {
                    c2184fM4870h6.m4847b(this);
                }
                if (c2184fM4870h7 != null) {
                    c2184fM4870h7.m4847b(this);
                }
                this.f9039j = 4;
            }
            if (this.f9031b.f8541E) {
                m4872c(c2184f, c2184f3, 1, this.f9023l);
            }
        } else if (c2123c6 != null) {
            C2184f c2184fM4870h8 = AbstractC2193o.m4870h(c2123c5);
            if (c2184fM4870h8 != null) {
                AbstractC2193o.m4869b(c2184f3, c2184fM4870h8, this.f9031b.f8554R[2].m4680e());
                m4872c(c2184f2, c2184f3, 1, c2185g);
                if (this.f9031b.f8541E) {
                    m4872c(c2184f, c2184f3, 1, this.f9023l);
                }
                if (this.f9033d == enumC2124d3) {
                    C2125e c2125e17 = this.f9031b;
                    if (c2125e17.f8561Y > 0.0f) {
                        C2189k c2189k = c2125e17.f8569d;
                        if (c2189k.f9033d == enumC2124d3) {
                            c2189k.f9034e.f9015k.add(c2185g);
                            arrayList2.add(this.f9031b.f8569d.f9034e);
                            c2185g.f9005a = this;
                        }
                    }
                }
            }
        } else {
            C2123c c2123c7 = c2123cArr2[3];
            if (c2123c7.f8528f != null) {
                C2184f c2184fM4870h9 = AbstractC2193o.m4870h(c2123c7);
                if (c2184fM4870h9 != null) {
                    AbstractC2193o.m4869b(c2184f2, c2184fM4870h9, -this.f9031b.f8554R[3].m4680e());
                    m4872c(c2184f3, c2184f2, -1, c2185g);
                    if (this.f9031b.f8541E) {
                        m4872c(c2184f, c2184f3, 1, this.f9023l);
                    }
                }
            } else {
                C2123c c2123c8 = c2123cArr2[4];
                if (c2123c8.f8528f != null) {
                    C2184f c2184fM4870h10 = AbstractC2193o.m4870h(c2123c8);
                    if (c2184fM4870h10 != null) {
                        AbstractC2193o.m4869b(c2184f, c2184fM4870h10, 0);
                        m4872c(c2184f3, c2184f, -1, this.f9023l);
                        m4872c(c2184f2, c2184f3, 1, c2185g);
                    }
                } else if (!(c2125e16 instanceof C2130j) && (c2125e3 = c2125e16.f8558V) != null) {
                    AbstractC2193o.m4869b(c2184f3, c2125e3.f8571e.f9037h, c2125e16.m4720t());
                    m4872c(c2184f2, c2184f3, 1, c2185g);
                    if (this.f9031b.f8541E) {
                        m4872c(c2184f, c2184f3, 1, this.f9023l);
                    }
                    if (this.f9033d == enumC2124d3) {
                        C2125e c2125e18 = this.f9031b;
                        if (c2125e18.f8561Y > 0.0f) {
                            C2189k c2189k2 = c2125e18.f8569d;
                            if (c2189k2.f9033d == enumC2124d3) {
                                c2189k2.f9034e.f9015k.add(c2185g);
                                arrayList2.add(this.f9031b.f8569d.f9034e);
                                c2185g.f9005a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            c2185g.f9007c = true;
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: e */
    public final void mo4834e() {
        C2184f c2184f = this.f9037h;
        if (c2184f.f9014j) {
            this.f9031b.f8566b0 = c2184f.f9011g;
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: f */
    public final void mo4835f() {
        this.f9032c = null;
        this.f9037h.m4848c();
        this.f9038i.m4848c();
        this.f9022k.m4848c();
        this.f9034e.m4848c();
        this.f9036g = false;
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: k */
    public final boolean mo4837k() {
        return this.f9033d != EnumC2124d.f8534e || this.f9031b.f8599s == 0;
    }

    /* renamed from: m */
    public final void m4865m() {
        this.f9036g = false;
        C2184f c2184f = this.f9037h;
        c2184f.m4848c();
        c2184f.f9014j = false;
        C2184f c2184f2 = this.f9038i;
        c2184f2.m4848c();
        c2184f2.f9014j = false;
        C2184f c2184f3 = this.f9022k;
        c2184f3.m4848c();
        c2184f3.f9014j = false;
        this.f9034e.f9014j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f9031b.f8584k0;
    }
}

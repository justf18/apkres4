package p182y1;

import java.util.ArrayList;
import p176x1.C2123c;
import p176x1.C2125e;
import p176x1.C2130j;
import p176x1.EnumC2124d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y1.k */
/* loaded from: classes.dex */
public final class C2189k extends AbstractC2193o {

    /* renamed from: k */
    public static final int[] f9019k = new int[2];

    /* renamed from: m */
    public static void m4861m(int[] iArr, int i7, int i8, int i9, int i10, float f7, int i11) {
        int i12 = i8 - i7;
        int i13 = i10 - i9;
        if (i11 != -1) {
            if (i11 == 0) {
                iArr[0] = (int) ((i13 * f7) + 0.5f);
                iArr[1] = i13;
                return;
            } else {
                if (i11 != 1) {
                    return;
                }
                iArr[0] = i12;
                iArr[1] = (int) ((i12 * f7) + 0.5f);
                return;
            }
        }
        int i14 = (int) ((i13 * f7) + 0.5f);
        int i15 = (int) ((i12 / f7) + 0.5f);
        if (i14 <= i12) {
            iArr[0] = i14;
            iArr[1] = i13;
        } else if (i15 <= i13) {
            iArr[0] = i12;
            iArr[1] = i15;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    @Override // p182y1.InterfaceC2182d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo4832a(p182y1.InterfaceC2182d r24) {
        /*
            Method dump skipped, instructions count: 903
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p182y1.C2189k.mo4832a(y1.d):void");
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: d */
    public final void mo4833d() {
        C2125e c2125e;
        C2125e c2125e2;
        EnumC2124d enumC2124d;
        C2125e c2125e3;
        C2125e c2125e4;
        EnumC2124d enumC2124d2;
        C2125e c2125e5 = this.f9031b;
        boolean z6 = c2125e5.f8563a;
        C2185g c2185g = this.f9034e;
        if (z6) {
            c2185g.mo4849d(c2125e5.m4718r());
        }
        boolean z7 = c2185g.f9014j;
        ArrayList arrayList = c2185g.f9015k;
        ArrayList arrayList2 = c2185g.f9016l;
        EnumC2124d enumC2124d3 = EnumC2124d.f8535f;
        EnumC2124d enumC2124d4 = EnumC2124d.f8534e;
        EnumC2124d enumC2124d5 = EnumC2124d.f8532c;
        C2184f c2184f = this.f9038i;
        C2184f c2184f2 = this.f9037h;
        if (!z7) {
            C2125e c2125e6 = this.f9031b;
            EnumC2124d enumC2124d6 = c2125e6.f8557U[0];
            this.f9033d = enumC2124d6;
            if (enumC2124d6 != enumC2124d4) {
                if (enumC2124d6 == enumC2124d3 && (c2125e4 = c2125e6.f8558V) != null && ((enumC2124d2 = c2125e4.f8557U[0]) == enumC2124d5 || enumC2124d2 == enumC2124d3)) {
                    int iM4718r = (c2125e4.m4718r() - this.f9031b.f8546J.m4680e()) - this.f9031b.f8548L.m4680e();
                    AbstractC2193o.m4869b(c2184f2, c2125e4.f8569d.f9037h, this.f9031b.f8546J.m4680e());
                    AbstractC2193o.m4869b(c2184f, c2125e4.f8569d.f9038i, -this.f9031b.f8548L.m4680e());
                    c2185g.mo4849d(iM4718r);
                    return;
                }
                if (enumC2124d6 == enumC2124d5) {
                    c2185g.mo4849d(c2125e6.m4718r());
                }
            }
        } else if (this.f9033d == enumC2124d3 && (c2125e2 = (c2125e = this.f9031b).f8558V) != null && ((enumC2124d = c2125e2.f8557U[0]) == enumC2124d5 || enumC2124d == enumC2124d3)) {
            AbstractC2193o.m4869b(c2184f2, c2125e2.f8569d.f9037h, c2125e.f8546J.m4680e());
            AbstractC2193o.m4869b(c2184f, c2125e2.f8569d.f9038i, -this.f9031b.f8548L.m4680e());
            return;
        }
        if (c2185g.f9014j) {
            C2125e c2125e7 = this.f9031b;
            if (c2125e7.f8563a) {
                C2123c[] c2123cArr = c2125e7.f8554R;
                C2123c c2123c = c2123cArr[0];
                C2123c c2123c2 = c2123c.f8528f;
                if (c2123c2 != null && c2123cArr[1].f8528f != null) {
                    if (c2125e7.m4725y()) {
                        c2184f2.f9010f = this.f9031b.f8554R[0].m4680e();
                        c2184f.f9010f = -this.f9031b.f8554R[1].m4680e();
                        return;
                    }
                    C2184f c2184fM4870h = AbstractC2193o.m4870h(this.f9031b.f8554R[0]);
                    if (c2184fM4870h != null) {
                        AbstractC2193o.m4869b(c2184f2, c2184fM4870h, this.f9031b.f8554R[0].m4680e());
                    }
                    C2184f c2184fM4870h2 = AbstractC2193o.m4870h(this.f9031b.f8554R[1]);
                    if (c2184fM4870h2 != null) {
                        AbstractC2193o.m4869b(c2184f, c2184fM4870h2, -this.f9031b.f8554R[1].m4680e());
                    }
                    c2184f2.f9006b = true;
                    c2184f.f9006b = true;
                    return;
                }
                if (c2123c2 != null) {
                    C2184f c2184fM4870h3 = AbstractC2193o.m4870h(c2123c);
                    if (c2184fM4870h3 != null) {
                        AbstractC2193o.m4869b(c2184f2, c2184fM4870h3, this.f9031b.f8554R[0].m4680e());
                        AbstractC2193o.m4869b(c2184f, c2184f2, c2185g.f9011g);
                        return;
                    }
                    return;
                }
                C2123c c2123c3 = c2123cArr[1];
                if (c2123c3.f8528f != null) {
                    C2184f c2184fM4870h4 = AbstractC2193o.m4870h(c2123c3);
                    if (c2184fM4870h4 != null) {
                        AbstractC2193o.m4869b(c2184f, c2184fM4870h4, -this.f9031b.f8554R[1].m4680e());
                        AbstractC2193o.m4869b(c2184f2, c2184f, -c2185g.f9011g);
                        return;
                    }
                    return;
                }
                if ((c2125e7 instanceof C2130j) || c2125e7.f8558V == null || c2125e7.mo4712j(7).f8528f != null) {
                    return;
                }
                C2125e c2125e8 = this.f9031b;
                AbstractC2193o.m4869b(c2184f2, c2125e8.f8558V.f8569d.f9037h, c2125e8.m4719s());
                AbstractC2193o.m4869b(c2184f, c2184f2, c2185g.f9011g);
                return;
            }
        }
        if (this.f9033d == enumC2124d4) {
            C2125e c2125e9 = this.f9031b;
            int i7 = c2125e9.f8597r;
            if (i7 == 2) {
                C2125e c2125e10 = c2125e9.f8558V;
                if (c2125e10 != null) {
                    C2185g c2185g2 = c2125e10.f8571e.f9034e;
                    arrayList2.add(c2185g2);
                    c2185g2.f9015k.add(c2185g);
                    c2185g.f9006b = true;
                    arrayList.add(c2184f2);
                    arrayList.add(c2184f);
                }
            } else if (i7 == 3) {
                if (c2125e9.f8599s == 3) {
                    c2184f2.f9005a = this;
                    c2184f.f9005a = this;
                    C2191m c2191m = c2125e9.f8571e;
                    c2191m.f9037h.f9005a = this;
                    c2191m.f9038i.f9005a = this;
                    c2185g.f9005a = this;
                    if (c2125e9.m4726z()) {
                        arrayList2.add(this.f9031b.f8571e.f9034e);
                        this.f9031b.f8571e.f9034e.f9015k.add(c2185g);
                        C2191m c2191m2 = this.f9031b.f8571e;
                        c2191m2.f9034e.f9005a = this;
                        arrayList2.add(c2191m2.f9037h);
                        arrayList2.add(this.f9031b.f8571e.f9038i);
                        this.f9031b.f8571e.f9037h.f9015k.add(c2185g);
                        this.f9031b.f8571e.f9038i.f9015k.add(c2185g);
                    } else if (this.f9031b.m4725y()) {
                        this.f9031b.f8571e.f9034e.f9016l.add(c2185g);
                        arrayList.add(this.f9031b.f8571e.f9034e);
                    } else {
                        this.f9031b.f8571e.f9034e.f9016l.add(c2185g);
                    }
                } else {
                    C2185g c2185g3 = c2125e9.f8571e.f9034e;
                    arrayList2.add(c2185g3);
                    c2185g3.f9015k.add(c2185g);
                    this.f9031b.f8571e.f9037h.f9015k.add(c2185g);
                    this.f9031b.f8571e.f9038i.f9015k.add(c2185g);
                    c2185g.f9006b = true;
                    arrayList.add(c2184f2);
                    arrayList.add(c2184f);
                    c2184f2.f9016l.add(c2185g);
                    c2184f.f9016l.add(c2185g);
                }
            }
        }
        C2125e c2125e11 = this.f9031b;
        C2123c[] c2123cArr2 = c2125e11.f8554R;
        C2123c c2123c4 = c2123cArr2[0];
        C2123c c2123c5 = c2123c4.f8528f;
        if (c2123c5 != null && c2123cArr2[1].f8528f != null) {
            if (c2125e11.m4725y()) {
                c2184f2.f9010f = this.f9031b.f8554R[0].m4680e();
                c2184f.f9010f = -this.f9031b.f8554R[1].m4680e();
                return;
            }
            C2184f c2184fM4870h5 = AbstractC2193o.m4870h(this.f9031b.f8554R[0]);
            C2184f c2184fM4870h6 = AbstractC2193o.m4870h(this.f9031b.f8554R[1]);
            if (c2184fM4870h5 != null) {
                c2184fM4870h5.m4847b(this);
            }
            if (c2184fM4870h6 != null) {
                c2184fM4870h6.m4847b(this);
            }
            this.f9039j = 4;
            return;
        }
        if (c2123c5 != null) {
            C2184f c2184fM4870h7 = AbstractC2193o.m4870h(c2123c4);
            if (c2184fM4870h7 != null) {
                AbstractC2193o.m4869b(c2184f2, c2184fM4870h7, this.f9031b.f8554R[0].m4680e());
                m4872c(c2184f, c2184f2, 1, c2185g);
                return;
            }
            return;
        }
        C2123c c2123c6 = c2123cArr2[1];
        if (c2123c6.f8528f != null) {
            C2184f c2184fM4870h8 = AbstractC2193o.m4870h(c2123c6);
            if (c2184fM4870h8 != null) {
                AbstractC2193o.m4869b(c2184f, c2184fM4870h8, -this.f9031b.f8554R[1].m4680e());
                m4872c(c2184f2, c2184f, -1, c2185g);
                return;
            }
            return;
        }
        if ((c2125e11 instanceof C2130j) || (c2125e3 = c2125e11.f8558V) == null) {
            return;
        }
        AbstractC2193o.m4869b(c2184f2, c2125e3.f8569d.f9037h, c2125e11.m4719s());
        m4872c(c2184f, c2184f2, 1, c2185g);
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: e */
    public final void mo4834e() {
        C2184f c2184f = this.f9037h;
        if (c2184f.f9014j) {
            this.f9031b.f8564a0 = c2184f.f9011g;
        }
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: f */
    public final void mo4835f() {
        this.f9032c = null;
        this.f9037h.m4848c();
        this.f9038i.m4848c();
        this.f9034e.m4848c();
        this.f9036g = false;
    }

    @Override // p182y1.AbstractC2193o
    /* renamed from: k */
    public final boolean mo4837k() {
        return this.f9033d != EnumC2124d.f8534e || this.f9031b.f8597r == 0;
    }

    /* renamed from: n */
    public final void m4862n() {
        this.f9036g = false;
        C2184f c2184f = this.f9037h;
        c2184f.m4848c();
        c2184f.f9014j = false;
        C2184f c2184f2 = this.f9038i;
        c2184f2.m4848c();
        c2184f2.f9014j = false;
        this.f9034e.f9014j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f9031b.f8584k0;
    }
}

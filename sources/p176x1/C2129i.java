package p176x1;

import java.util.ArrayList;
import java.util.HashMap;
import p164v1.C2025b;
import p164v1.C2026c;
import p164v1.C2028e;
import p187z.AbstractC2233g0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.i */
/* loaded from: classes.dex */
public final class C2129i extends C2125e {

    /* renamed from: u0 */
    public float f8674u0 = -1.0f;

    /* renamed from: v0 */
    public int f8675v0 = -1;

    /* renamed from: w0 */
    public int f8676w0 = -1;

    /* renamed from: x0 */
    public C2123c f8677x0 = this.f8547K;

    /* renamed from: y0 */
    public int f8678y0 = 0;

    /* renamed from: z0 */
    public boolean f8679z0;

    public C2129i() {
        this.f8555S.clear();
        this.f8555S.add(this.f8677x0);
        int length = this.f8554R.length;
        for (int i7 = 0; i7 < length; i7++) {
            this.f8554R[i7] = this.f8677x0;
        }
    }

    @Override // p176x1.C2125e
    /* renamed from: B */
    public final boolean mo4669B() {
        return this.f8679z0;
    }

    @Override // p176x1.C2125e
    /* renamed from: C */
    public final boolean mo4670C() {
        return this.f8679z0;
    }

    @Override // p176x1.C2125e
    /* renamed from: R */
    public final void mo4705R(C2026c c2026c, boolean z6) {
        if (this.f8558V == null) {
            return;
        }
        C2123c c2123c = this.f8677x0;
        c2026c.getClass();
        int iM4569n = C2026c.m4569n(c2123c);
        if (this.f8678y0 == 1) {
            this.f8564a0 = iM4569n;
            this.f8566b0 = 0;
            m4700M(this.f8558V.m4714l());
            m4703P(0);
            return;
        }
        this.f8564a0 = 0;
        this.f8566b0 = iM4569n;
        m4703P(this.f8558V.m4718r());
        m4700M(0);
    }

    /* renamed from: S */
    public final void m4742S(int i7) {
        this.f8677x0.m4687l(i7);
        this.f8679z0 = true;
    }

    /* renamed from: T */
    public final void m4743T(int i7) {
        if (this.f8678y0 == i7) {
            return;
        }
        this.f8678y0 = i7;
        ArrayList arrayList = this.f8555S;
        arrayList.clear();
        if (this.f8678y0 == 1) {
            this.f8677x0 = this.f8546J;
        } else {
            this.f8677x0 = this.f8547K;
        }
        arrayList.add(this.f8677x0);
        C2123c[] c2123cArr = this.f8554R;
        int length = c2123cArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            c2123cArr[i8] = this.f8677x0;
        }
    }

    @Override // p176x1.C2125e
    /* renamed from: b */
    public final void mo4673b(C2026c c2026c, boolean z6) {
        C2126f c2126f = (C2126f) this.f8558V;
        if (c2126f == null) {
            return;
        }
        Object objMo4712j = c2126f.mo4712j(2);
        Object objMo4712j2 = c2126f.mo4712j(4);
        C2125e c2125e = this.f8558V;
        EnumC2124d enumC2124d = EnumC2124d.f8533d;
        boolean z7 = c2125e != null && c2125e.f8557U[0] == enumC2124d;
        if (this.f8678y0 == 0) {
            objMo4712j = c2126f.mo4712j(3);
            objMo4712j2 = c2126f.mo4712j(5);
            C2125e c2125e2 = this.f8558V;
            z7 = c2125e2 != null && c2125e2.f8557U[1] == enumC2124d;
        }
        if (this.f8679z0) {
            C2123c c2123c = this.f8677x0;
            if (c2123c.f8525c) {
                C2028e c2028eM4580k = c2026c.m4580k(c2123c);
                c2026c.m4573d(c2028eM4580k, this.f8677x0.m4679d());
                if (this.f8675v0 != -1) {
                    if (z7) {
                        c2026c.m4575f(c2026c.m4580k(objMo4712j2), c2028eM4580k, 0, 5);
                    }
                } else if (this.f8676w0 != -1 && z7) {
                    C2028e c2028eM4580k2 = c2026c.m4580k(objMo4712j2);
                    c2026c.m4575f(c2028eM4580k, c2026c.m4580k(objMo4712j), 0, 5);
                    c2026c.m4575f(c2028eM4580k2, c2028eM4580k, 0, 5);
                }
                this.f8679z0 = false;
                return;
            }
        }
        if (this.f8675v0 != -1) {
            C2028e c2028eM4580k3 = c2026c.m4580k(this.f8677x0);
            c2026c.m4574e(c2028eM4580k3, c2026c.m4580k(objMo4712j), this.f8675v0, 8);
            if (z7) {
                c2026c.m4575f(c2026c.m4580k(objMo4712j2), c2028eM4580k3, 0, 5);
                return;
            }
            return;
        }
        if (this.f8676w0 != -1) {
            C2028e c2028eM4580k4 = c2026c.m4580k(this.f8677x0);
            C2028e c2028eM4580k5 = c2026c.m4580k(objMo4712j2);
            c2026c.m4574e(c2028eM4580k4, c2028eM4580k5, -this.f8676w0, 8);
            if (z7) {
                c2026c.m4575f(c2028eM4580k4, c2026c.m4580k(objMo4712j), 0, 5);
                c2026c.m4575f(c2028eM4580k5, c2028eM4580k4, 0, 5);
                return;
            }
            return;
        }
        if (this.f8674u0 != -1.0f) {
            C2028e c2028eM4580k6 = c2026c.m4580k(this.f8677x0);
            C2028e c2028eM4580k7 = c2026c.m4580k(objMo4712j2);
            float f7 = this.f8674u0;
            C2025b c2025bM4581l = c2026c.m4581l();
            c2025bM4581l.f8031d.m4558g(c2028eM4580k6, -1.0f);
            c2025bM4581l.f8031d.m4558g(c2028eM4580k7, f7);
            c2026c.m4572c(c2025bM4581l);
        }
    }

    @Override // p176x1.C2125e
    /* renamed from: c */
    public final boolean mo4674c() {
        return true;
    }

    @Override // p176x1.C2125e
    /* renamed from: g */
    public final void mo4675g(C2125e c2125e, HashMap map) {
        super.mo4675g(c2125e, map);
        C2129i c2129i = (C2129i) c2125e;
        this.f8674u0 = c2129i.f8674u0;
        this.f8675v0 = c2129i.f8675v0;
        this.f8676w0 = c2129i.f8676w0;
        m4743T(c2129i.f8678y0);
    }

    @Override // p176x1.C2125e
    /* renamed from: j */
    public final C2123c mo4712j(int i7) {
        int iM4899f = AbstractC2233g0.m4899f(i7);
        if (iM4899f != 1) {
            if (iM4899f != 2) {
                if (iM4899f != 3) {
                    if (iM4899f != 4) {
                        return null;
                    }
                }
            }
            if (this.f8678y0 == 0) {
                return this.f8677x0;
            }
            return null;
        }
        if (this.f8678y0 == 1) {
            return this.f8677x0;
        }
        return null;
    }
}

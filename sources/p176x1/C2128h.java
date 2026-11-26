package p176x1;

import java.util.ArrayList;
import java.util.HashMap;
import p164v1.C2026c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.h */
/* loaded from: classes.dex */
public final class C2128h extends AbstractC2133m {

    /* renamed from: e1 */
    public C2125e[] f8672e1;

    /* renamed from: H0 */
    public int f8649H0 = -1;

    /* renamed from: I0 */
    public int f8650I0 = -1;

    /* renamed from: J0 */
    public int f8651J0 = -1;

    /* renamed from: K0 */
    public int f8652K0 = -1;

    /* renamed from: L0 */
    public int f8653L0 = -1;

    /* renamed from: M0 */
    public int f8654M0 = -1;

    /* renamed from: N0 */
    public float f8655N0 = 0.5f;

    /* renamed from: O0 */
    public float f8656O0 = 0.5f;

    /* renamed from: P0 */
    public float f8657P0 = 0.5f;

    /* renamed from: Q0 */
    public float f8658Q0 = 0.5f;

    /* renamed from: R0 */
    public float f8659R0 = 0.5f;

    /* renamed from: S0 */
    public float f8660S0 = 0.5f;

    /* renamed from: T0 */
    public int f8661T0 = 0;

    /* renamed from: U0 */
    public int f8662U0 = 0;

    /* renamed from: V0 */
    public int f8663V0 = 2;

    /* renamed from: W0 */
    public int f8664W0 = 2;

    /* renamed from: X0 */
    public int f8665X0 = 0;

    /* renamed from: Y0 */
    public int f8666Y0 = -1;

    /* renamed from: Z0 */
    public int f8667Z0 = 0;

    /* renamed from: a1 */
    public final ArrayList f8668a1 = new ArrayList();

    /* renamed from: b1 */
    public C2125e[] f8669b1 = null;

    /* renamed from: c1 */
    public C2125e[] f8670c1 = null;

    /* renamed from: d1 */
    public int[] f8671d1 = null;

    /* renamed from: f1 */
    public int f8673f1 = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:405:0x06da  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    @Override // p176x1.AbstractC2133m
    /* renamed from: V */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo4739V(int r39, int r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 1793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p176x1.C2128h.mo4739V(int, int, int, int):void");
    }

    /* renamed from: X */
    public final int m4740X(C2125e c2125e, int i7) {
        C2125e c2125e2;
        if (c2125e == null) {
            return 0;
        }
        if (c2125e.f8557U[1] == EnumC2124d.f8534e) {
            int i8 = c2125e.f8599s;
            if (i8 == 0) {
                return 0;
            }
            if (i8 == 2) {
                int i9 = (int) (c2125e.f8608z * i7);
                if (i9 != c2125e.m4714l()) {
                    c2125e.f8575g = true;
                    m4750W(c2125e, c2125e.f8557U[0], c2125e.m4718r(), EnumC2124d.f8532c, i9);
                }
                return i9;
            }
            c2125e2 = c2125e;
            if (i8 == 1) {
                return c2125e2.m4714l();
            }
            if (i8 == 3) {
                return (int) ((c2125e2.m4718r() * c2125e2.f8561Y) + 0.5f);
            }
        } else {
            c2125e2 = c2125e;
        }
        return c2125e2.m4714l();
    }

    /* renamed from: Y */
    public final int m4741Y(C2125e c2125e, int i7) {
        C2125e c2125e2;
        if (c2125e == null) {
            return 0;
        }
        if (c2125e.f8557U[0] == EnumC2124d.f8534e) {
            int i8 = c2125e.f8597r;
            if (i8 == 0) {
                return 0;
            }
            if (i8 == 2) {
                int i9 = (int) (c2125e.f8605w * i7);
                if (i9 != c2125e.m4718r()) {
                    c2125e.f8575g = true;
                    m4750W(c2125e, EnumC2124d.f8532c, i9, c2125e.f8557U[1], c2125e.m4714l());
                }
                return i9;
            }
            c2125e2 = c2125e;
            if (i8 == 1) {
                return c2125e2.m4718r();
            }
            if (i8 == 3) {
                return (int) ((c2125e2.m4714l() * c2125e2.f8561Y) + 0.5f);
            }
        } else {
            c2125e2 = c2125e;
        }
        return c2125e2.m4718r();
    }

    @Override // p176x1.C2125e
    /* renamed from: b */
    public final void mo4673b(C2026c c2026c, boolean z6) {
        C2125e c2125e;
        float f7;
        int i7;
        super.mo4673b(c2026c, z6);
        C2125e c2125e2 = this.f8558V;
        boolean z7 = c2125e2 != null && ((C2126f) c2125e2).f8630z0;
        int i8 = this.f8665X0;
        ArrayList arrayList = this.f8668a1;
        if (i8 != 0) {
            if (i8 == 1) {
                int size = arrayList.size();
                int i9 = 0;
                while (i9 < size) {
                    ((C2127g) arrayList.get(i9)).m4734b(i9, z7, i9 == size + (-1));
                    i9++;
                }
            } else if (i8 != 2) {
                if (i8 == 3) {
                    int size2 = arrayList.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        ((C2127g) arrayList.get(i10)).m4734b(i10, z7, i10 == size2 + (-1));
                        i10++;
                    }
                }
            } else if (this.f8671d1 != null && this.f8670c1 != null && this.f8669b1 != null) {
                for (int i11 = 0; i11 < this.f8673f1; i11++) {
                    this.f8672e1[i11].m4694E();
                }
                int[] iArr = this.f8671d1;
                int i12 = iArr[0];
                int i13 = iArr[1];
                float f8 = this.f8655N0;
                C2125e c2125e3 = null;
                int i14 = 0;
                while (i14 < i12) {
                    if (z7) {
                        i7 = (i12 - i14) - 1;
                        f7 = 1.0f - this.f8655N0;
                    } else {
                        f7 = f8;
                        i7 = i14;
                    }
                    C2125e c2125e4 = this.f8670c1[i7];
                    if (c2125e4 != null) {
                        C2123c c2123c = c2125e4.f8546J;
                        if (c2125e4.f8580i0 != 8) {
                            if (i14 == 0) {
                                c2125e4.m4709f(c2123c, this.f8546J, this.f8683A0);
                                c2125e4.f8586l0 = this.f8649H0;
                                c2125e4.f8574f0 = f7;
                            }
                            if (i14 == i12 - 1) {
                                c2125e4.m4709f(c2125e4.f8548L, this.f8548L, this.f8684B0);
                            }
                            if (i14 > 0 && c2125e3 != null) {
                                C2123c c2123c2 = c2125e3.f8548L;
                                c2125e4.m4709f(c2123c, c2123c2, this.f8661T0);
                                c2125e3.m4709f(c2123c2, c2123c, 0);
                            }
                            c2125e3 = c2125e4;
                        }
                    }
                    i14++;
                    f8 = f7;
                }
                for (int i15 = 0; i15 < i13; i15++) {
                    C2125e c2125e5 = this.f8669b1[i15];
                    if (c2125e5 != null) {
                        C2123c c2123c3 = c2125e5.f8547K;
                        if (c2125e5.f8580i0 != 8) {
                            if (i15 == 0) {
                                c2125e5.m4709f(c2123c3, this.f8547K, this.f8690w0);
                                c2125e5.f8588m0 = this.f8650I0;
                                c2125e5.f8576g0 = this.f8656O0;
                            }
                            if (i15 == i13 - 1) {
                                c2125e5.m4709f(c2125e5.f8549M, this.f8549M, this.f8691x0);
                            }
                            if (i15 > 0 && c2125e3 != null) {
                                C2123c c2123c4 = c2125e3.f8549M;
                                c2125e5.m4709f(c2123c3, c2123c4, this.f8662U0);
                                c2125e3.m4709f(c2123c4, c2123c3, 0);
                            }
                            c2125e3 = c2125e5;
                        }
                    }
                }
                for (int i16 = 0; i16 < i12; i16++) {
                    for (int i17 = 0; i17 < i13; i17++) {
                        int i18 = (i17 * i12) + i16;
                        if (this.f8667Z0 == 1) {
                            i18 = (i16 * i13) + i17;
                        }
                        C2125e[] c2125eArr = this.f8672e1;
                        if (i18 < c2125eArr.length && (c2125e = c2125eArr[i18]) != null && c2125e.f8580i0 != 8) {
                            C2125e c2125e6 = this.f8670c1[i16];
                            C2125e c2125e7 = this.f8669b1[i17];
                            if (c2125e != c2125e6) {
                                c2125e.m4709f(c2125e.f8546J, c2125e6.f8546J, 0);
                                c2125e.m4709f(c2125e.f8548L, c2125e6.f8548L, 0);
                            }
                            if (c2125e != c2125e7) {
                                c2125e.m4709f(c2125e.f8547K, c2125e7.f8547K, 0);
                                c2125e.m4709f(c2125e.f8549M, c2125e7.f8549M, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((C2127g) arrayList.get(0)).m4734b(0, z7, true);
        }
        this.f8685C0 = false;
    }

    @Override // p176x1.C2130j, p176x1.C2125e
    /* renamed from: g */
    public final void mo4675g(C2125e c2125e, HashMap map) {
        super.mo4675g(c2125e, map);
        C2128h c2128h = (C2128h) c2125e;
        this.f8649H0 = c2128h.f8649H0;
        this.f8650I0 = c2128h.f8650I0;
        this.f8651J0 = c2128h.f8651J0;
        this.f8652K0 = c2128h.f8652K0;
        this.f8653L0 = c2128h.f8653L0;
        this.f8654M0 = c2128h.f8654M0;
        this.f8655N0 = c2128h.f8655N0;
        this.f8656O0 = c2128h.f8656O0;
        this.f8657P0 = c2128h.f8657P0;
        this.f8658Q0 = c2128h.f8658Q0;
        this.f8659R0 = c2128h.f8659R0;
        this.f8660S0 = c2128h.f8660S0;
        this.f8661T0 = c2128h.f8661T0;
        this.f8662U0 = c2128h.f8662U0;
        this.f8663V0 = c2128h.f8663V0;
        this.f8664W0 = c2128h.f8664W0;
        this.f8665X0 = c2128h.f8665X0;
        this.f8666Y0 = c2128h.f8666Y0;
        this.f8667Z0 = c2128h.f8667Z0;
    }
}

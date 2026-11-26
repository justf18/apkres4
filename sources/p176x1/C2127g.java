package p176x1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x1.g */
/* loaded from: classes.dex */
public final class C2127g {

    /* renamed from: a */
    public int f8631a;

    /* renamed from: d */
    public C2123c f8634d;

    /* renamed from: e */
    public C2123c f8635e;

    /* renamed from: f */
    public C2123c f8636f;

    /* renamed from: g */
    public C2123c f8637g;

    /* renamed from: h */
    public int f8638h;

    /* renamed from: i */
    public int f8639i;

    /* renamed from: j */
    public int f8640j;

    /* renamed from: k */
    public int f8641k;

    /* renamed from: q */
    public int f8647q;

    /* renamed from: r */
    public final /* synthetic */ C2128h f8648r;

    /* renamed from: b */
    public C2125e f8632b = null;

    /* renamed from: c */
    public int f8633c = 0;

    /* renamed from: l */
    public int f8642l = 0;

    /* renamed from: m */
    public int f8643m = 0;

    /* renamed from: n */
    public int f8644n = 0;

    /* renamed from: o */
    public int f8645o = 0;

    /* renamed from: p */
    public int f8646p = 0;

    public C2127g(C2128h c2128h, int i7, C2123c c2123c, C2123c c2123c2, C2123c c2123c3, C2123c c2123c4, int i8) {
        this.f8648r = c2128h;
        this.f8631a = i7;
        this.f8634d = c2123c;
        this.f8635e = c2123c2;
        this.f8636f = c2123c3;
        this.f8637g = c2123c4;
        this.f8638h = c2128h.f8683A0;
        this.f8639i = c2128h.f8690w0;
        this.f8640j = c2128h.f8684B0;
        this.f8641k = c2128h.f8691x0;
        this.f8647q = i8;
    }

    /* renamed from: a */
    public final void m4733a(C2125e c2125e) {
        int i7 = this.f8631a;
        EnumC2124d enumC2124d = EnumC2124d.f8534e;
        C2128h c2128h = this.f8648r;
        if (i7 == 0) {
            int iM4741Y = c2128h.m4741Y(c2125e, this.f8647q);
            if (c2125e.f8557U[0] == enumC2124d) {
                this.f8646p++;
                iM4741Y = 0;
            }
            this.f8642l = iM4741Y + (c2125e.f8580i0 != 8 ? c2128h.f8661T0 : 0) + this.f8642l;
            int iM4740X = c2128h.m4740X(c2125e, this.f8647q);
            if (this.f8632b == null || this.f8633c < iM4740X) {
                this.f8632b = c2125e;
                this.f8633c = iM4740X;
                this.f8643m = iM4740X;
            }
        } else {
            int iM4741Y2 = c2128h.m4741Y(c2125e, this.f8647q);
            int iM4740X2 = c2128h.m4740X(c2125e, this.f8647q);
            if (c2125e.f8557U[1] == enumC2124d) {
                this.f8646p++;
                iM4740X2 = 0;
            }
            this.f8643m = iM4740X2 + (c2125e.f8580i0 != 8 ? c2128h.f8662U0 : 0) + this.f8643m;
            if (this.f8632b == null || this.f8633c < iM4741Y2) {
                this.f8632b = c2125e;
                this.f8633c = iM4741Y2;
                this.f8642l = iM4741Y2;
            }
        }
        this.f8645o++;
    }

    /* renamed from: b */
    public final void m4734b(int i7, boolean z6, boolean z7) {
        C2128h c2128h;
        int i8;
        int i9;
        C2125e c2125e;
        boolean z8;
        int i10;
        int i11;
        char c7;
        float f7;
        float f8;
        float f9;
        int i12;
        float f10;
        float f11;
        int i13;
        int i14 = this.f8645o;
        int i15 = 0;
        while (true) {
            c2128h = this.f8648r;
            if (i15 >= i14 || (i13 = this.f8644n + i15) >= c2128h.f8673f1) {
                break;
            }
            C2125e c2125e2 = c2128h.f8672e1[i13];
            if (c2125e2 != null) {
                c2125e2.m4694E();
            }
            i15++;
        }
        if (i14 == 0 || this.f8632b == null) {
            return;
        }
        boolean z9 = z7 && i7 == 0;
        int i16 = -1;
        int i17 = -1;
        for (int i18 = 0; i18 < i14; i18++) {
            int i19 = this.f8644n + (z6 ? (i14 - 1) - i18 : i18);
            if (i19 >= c2128h.f8673f1) {
                break;
            }
            C2125e c2125e3 = c2128h.f8672e1[i19];
            if (c2125e3 != null && c2125e3.f8580i0 == 0) {
                if (i16 == -1) {
                    i16 = i18;
                }
                i17 = i18;
            }
        }
        if (this.f8631a == 0) {
            C2125e c2125e4 = this.f8632b;
            c2125e4.f8588m0 = c2128h.f8650I0;
            C2123c c2123c = c2125e4.f8549M;
            C2123c c2123c2 = c2125e4.f8547K;
            int i20 = this.f8639i;
            if (i7 > 0) {
                i20 += c2128h.f8662U0;
            }
            c2123c2.m4676a(this.f8635e, i20);
            if (z7) {
                c2123c.m4676a(this.f8637g, this.f8641k);
            }
            if (i7 > 0) {
                this.f8635e.f8526d.f8549M.m4676a(c2123c2, 0);
            }
            if (c2128h.f8664W0 != 3 || c2125e4.f8541E) {
                c2125e = c2125e4;
            } else {
                for (int i21 = 0; i21 < i14; i21++) {
                    int i22 = this.f8644n + (z6 ? (i14 - 1) - i21 : i21);
                    if (i22 >= c2128h.f8673f1) {
                        break;
                    }
                    c2125e = c2128h.f8672e1[i22];
                    if (c2125e.f8541E) {
                        break;
                    }
                }
                c2125e = c2125e4;
            }
            int i23 = 0;
            C2125e c2125e5 = null;
            while (i23 < i14) {
                int i24 = z6 ? (i14 - 1) - i23 : i23;
                int i25 = this.f8644n + i24;
                if (i25 >= c2128h.f8673f1) {
                    return;
                }
                C2125e c2125e6 = c2128h.f8672e1[i25];
                if (c2125e6 == null) {
                    i11 = i14;
                    z8 = z9;
                    i10 = i17;
                    c7 = 3;
                } else {
                    C2123c c2123c3 = c2125e6.f8549M;
                    C2123c c2123c4 = c2125e6.f8547K;
                    C2123c c2123c5 = c2125e6.f8546J;
                    z8 = z9;
                    if (i23 == 0) {
                        i10 = i17;
                        c2125e6.m4709f(c2123c5, this.f8634d, this.f8638h);
                    } else {
                        i10 = i17;
                    }
                    if (i24 == 0) {
                        int i26 = c2128h.f8649H0;
                        if (z6) {
                            f7 = 1.0f;
                            f8 = 1.0f - c2128h.f8655N0;
                        } else {
                            f7 = 1.0f;
                            f8 = c2128h.f8655N0;
                        }
                        if (this.f8644n == 0) {
                            i12 = c2128h.f8651J0;
                            f9 = f8;
                            if (i12 != -1) {
                                if (z6) {
                                    f11 = c2128h.f8657P0;
                                    f10 = f7 - f11;
                                    c2125e6.f8586l0 = i12;
                                    c2125e6.f8574f0 = f10;
                                } else {
                                    f10 = c2128h.f8657P0;
                                    c2125e6.f8586l0 = i12;
                                    c2125e6.f8574f0 = f10;
                                }
                            }
                        } else {
                            f9 = f8;
                        }
                        if (!z7 || (i12 = c2128h.f8653L0) == -1) {
                            i12 = i26;
                            f10 = f9;
                        } else if (z6) {
                            f11 = c2128h.f8659R0;
                            f10 = f7 - f11;
                        } else {
                            f10 = c2128h.f8659R0;
                        }
                        c2125e6.f8586l0 = i12;
                        c2125e6.f8574f0 = f10;
                    }
                    if (i23 == i14 - 1) {
                        i11 = i14;
                        c2125e6.m4709f(c2125e6.f8548L, this.f8636f, this.f8640j);
                    } else {
                        i11 = i14;
                    }
                    if (c2125e5 != null) {
                        C2123c c2123c6 = c2125e5.f8548L;
                        c2123c5.m4676a(c2123c6, c2128h.f8661T0);
                        if (i23 == i16) {
                            int i27 = this.f8638h;
                            if (c2123c5.m4683h()) {
                                c2123c5.f8530h = i27;
                            }
                        }
                        c2123c6.m4676a(c2123c5, 0);
                        if (i23 == i10 + 1) {
                            int i28 = this.f8640j;
                            if (c2123c6.m4683h()) {
                                c2123c6.f8530h = i28;
                            }
                        }
                    }
                    if (c2125e6 != c2125e4) {
                        int i29 = c2128h.f8664W0;
                        c7 = 3;
                        if (i29 == 3 && c2125e.f8541E && c2125e6 != c2125e && c2125e6.f8541E) {
                            c2125e6.f8550N.m4676a(c2125e.f8550N, 0);
                        } else if (i29 == 0) {
                            c2123c4.m4676a(c2123c2, 0);
                        } else if (i29 == 1) {
                            c2123c3.m4676a(c2123c, 0);
                        } else if (z8) {
                            c2123c4.m4676a(this.f8635e, this.f8639i);
                            c2123c3.m4676a(this.f8637g, this.f8641k);
                        } else {
                            c2123c4.m4676a(c2123c2, 0);
                            c2123c3.m4676a(c2123c, 0);
                        }
                    } else {
                        c7 = 3;
                    }
                    c2125e5 = c2125e6;
                }
                i23++;
                z9 = z8;
                i17 = i10;
                i14 = i11;
            }
            return;
        }
        int i30 = i14;
        boolean z10 = z9;
        int i31 = i17;
        C2125e c2125e7 = this.f8632b;
        c2125e7.f8586l0 = c2128h.f8649H0;
        C2123c c2123c7 = c2125e7.f8546J;
        C2123c c2123c8 = c2125e7.f8548L;
        int i32 = this.f8638h;
        if (i7 > 0) {
            i32 += c2128h.f8661T0;
        }
        if (z6) {
            c2123c8.m4676a(this.f8636f, i32);
            if (z7) {
                c2123c7.m4676a(this.f8634d, this.f8640j);
            }
            if (i7 > 0) {
                this.f8636f.f8526d.f8546J.m4676a(c2123c8, 0);
            }
        } else {
            c2123c7.m4676a(this.f8634d, i32);
            if (z7) {
                c2123c8.m4676a(this.f8636f, this.f8640j);
            }
            if (i7 > 0) {
                this.f8634d.f8526d.f8548L.m4676a(c2123c7, 0);
            }
        }
        int i33 = 0;
        C2125e c2125e8 = null;
        while (true) {
            int i34 = i30;
            if (i33 >= i34 || (i8 = this.f8644n + i33) >= c2128h.f8673f1) {
                return;
            }
            C2125e c2125e9 = c2128h.f8672e1[i8];
            if (c2125e9 == null) {
                i30 = i34;
            } else {
                C2123c c2123c9 = c2125e9.f8547K;
                C2123c c2123c10 = c2125e9.f8548L;
                C2123c c2123c11 = c2125e9.f8546J;
                if (i33 == 0) {
                    c2125e9.m4709f(c2123c9, this.f8635e, this.f8639i);
                    int i35 = c2128h.f8650I0;
                    float f12 = c2128h.f8656O0;
                    if (this.f8644n == 0) {
                        int i36 = c2128h.f8652K0;
                        i30 = i34;
                        i9 = -1;
                        if (i36 != -1) {
                            f12 = c2128h.f8658Q0;
                        }
                        i35 = i36;
                        c2125e9.f8588m0 = i35;
                        c2125e9.f8576g0 = f12;
                    } else {
                        i30 = i34;
                        i9 = -1;
                    }
                    if (z7 && (i36 = c2128h.f8654M0) != i9) {
                        f12 = c2128h.f8660S0;
                        i35 = i36;
                    }
                    c2125e9.f8588m0 = i35;
                    c2125e9.f8576g0 = f12;
                } else {
                    i30 = i34;
                }
                if (i33 == i30 - 1) {
                    c2125e9.m4709f(c2125e9.f8549M, this.f8637g, this.f8641k);
                }
                if (c2125e8 != null) {
                    C2123c c2123c12 = c2125e8.f8549M;
                    c2123c9.m4676a(c2123c12, c2128h.f8662U0);
                    if (i33 == i16) {
                        int i37 = this.f8639i;
                        if (c2123c9.m4683h()) {
                            c2123c9.f8530h = i37;
                        }
                    }
                    c2123c12.m4676a(c2123c9, 0);
                    if (i33 == i31 + 1) {
                        int i38 = this.f8641k;
                        if (c2123c12.m4683h()) {
                            c2123c12.f8530h = i38;
                        }
                    }
                }
                if (c2125e9 == c2125e7) {
                    c2125e8 = c2125e9;
                } else if (z6) {
                    int i39 = c2128h.f8663V0;
                    if (i39 == 0) {
                        c2123c10.m4676a(c2123c8, 0);
                    } else if (i39 == 1) {
                        c2123c11.m4676a(c2123c7, 0);
                    } else if (i39 == 2) {
                        c2123c11.m4676a(c2123c7, 0);
                        c2123c10.m4676a(c2123c8, 0);
                    }
                    c2125e8 = c2125e9;
                } else {
                    int i40 = c2128h.f8663V0;
                    if (i40 == 0) {
                        c2123c11.m4676a(c2123c7, 0);
                    } else if (i40 == 1) {
                        c2123c10.m4676a(c2123c8, 0);
                    } else if (i40 == 2) {
                        if (z10) {
                            c2123c11.m4676a(this.f8634d, this.f8638h);
                            c2123c10.m4676a(this.f8636f, this.f8640j);
                        } else {
                            c2123c11.m4676a(c2123c7, 0);
                            c2123c10.m4676a(c2123c8, 0);
                        }
                    }
                    c2125e8 = c2125e9;
                }
            }
            i33++;
        }
    }

    /* renamed from: c */
    public final int m4735c() {
        return this.f8631a == 1 ? this.f8643m - this.f8648r.f8662U0 : this.f8643m;
    }

    /* renamed from: d */
    public final int m4736d() {
        return this.f8631a == 0 ? this.f8642l - this.f8648r.f8661T0 : this.f8642l;
    }

    /* renamed from: e */
    public final void m4737e(int i7) {
        int i8 = this.f8646p;
        if (i8 == 0) {
            return;
        }
        int i9 = this.f8645o;
        int i10 = i7 / i8;
        for (int i11 = 0; i11 < i9; i11++) {
            int i12 = this.f8644n;
            int i13 = i12 + i11;
            C2128h c2128h = this.f8648r;
            if (i13 >= c2128h.f8673f1) {
                break;
            }
            C2125e c2125e = c2128h.f8672e1[i12 + i11];
            int i14 = this.f8631a;
            EnumC2124d enumC2124d = EnumC2124d.f8532c;
            EnumC2124d enumC2124d2 = EnumC2124d.f8534e;
            if (i14 == 0) {
                if (c2125e != null) {
                    EnumC2124d[] enumC2124dArr = c2125e.f8557U;
                    if (enumC2124dArr[0] == enumC2124d2 && c2125e.f8597r == 0) {
                        c2128h.m4750W(c2125e, enumC2124d, i10, enumC2124dArr[1], c2125e.m4714l());
                    }
                }
            } else if (c2125e != null) {
                EnumC2124d[] enumC2124dArr2 = c2125e.f8557U;
                if (enumC2124dArr2[1] == enumC2124d2 && c2125e.f8599s == 0) {
                    int i15 = i10;
                    c2128h.m4750W(c2125e, enumC2124dArr2[0], c2125e.m4718r(), enumC2124d, i15);
                    i10 = i15;
                }
            }
        }
        this.f8642l = 0;
        this.f8643m = 0;
        this.f8632b = null;
        this.f8633c = 0;
        int i16 = this.f8645o;
        for (int i17 = 0; i17 < i16; i17++) {
            int i18 = this.f8644n + i17;
            C2128h c2128h2 = this.f8648r;
            if (i18 >= c2128h2.f8673f1) {
                return;
            }
            C2125e c2125e2 = c2128h2.f8672e1[i18];
            if (this.f8631a == 0) {
                int iM4718r = c2125e2.m4718r();
                int i19 = c2128h2.f8661T0;
                if (c2125e2.f8580i0 == 8) {
                    i19 = 0;
                }
                this.f8642l = iM4718r + i19 + this.f8642l;
                int iM4740X = c2128h2.m4740X(c2125e2, this.f8647q);
                if (this.f8632b == null || this.f8633c < iM4740X) {
                    this.f8632b = c2125e2;
                    this.f8633c = iM4740X;
                    this.f8643m = iM4740X;
                }
            } else {
                int iM4741Y = c2128h2.m4741Y(c2125e2, this.f8647q);
                int iM4740X2 = c2128h2.m4740X(c2125e2, this.f8647q);
                int i20 = c2128h2.f8662U0;
                if (c2125e2.f8580i0 == 8) {
                    i20 = 0;
                }
                this.f8643m = iM4740X2 + i20 + this.f8643m;
                if (this.f8632b == null || this.f8633c < iM4741Y) {
                    this.f8632b = c2125e2;
                    this.f8633c = iM4741Y;
                    this.f8642l = iM4741Y;
                }
            }
        }
    }

    /* renamed from: f */
    public final void m4738f(int i7, C2123c c2123c, C2123c c2123c2, C2123c c2123c3, C2123c c2123c4, int i8, int i9, int i10, int i11, int i12) {
        this.f8631a = i7;
        this.f8634d = c2123c;
        this.f8635e = c2123c2;
        this.f8636f = c2123c3;
        this.f8637g = c2123c4;
        this.f8638h = i8;
        this.f8639i = i9;
        this.f8640j = i10;
        this.f8641k = i11;
        this.f8647q = i12;
    }
}

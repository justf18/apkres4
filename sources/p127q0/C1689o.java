package p127q0;

import androidx.compose.p008ui.platform.C0127e2;
import java.util.Arrays;
import p120p0.AbstractC1579l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q0.o */
/* loaded from: classes.dex */
public final class C1689o extends AbstractC1677c {

    /* renamed from: p */
    public static final C0127e2 f7281p = new C0127e2(5);

    /* renamed from: d */
    public final C1691q f7282d;

    /* renamed from: e */
    public final float f7283e;

    /* renamed from: f */
    public final float f7284f;

    /* renamed from: g */
    public final C1690p f7285g;

    /* renamed from: h */
    public final float[] f7286h;

    /* renamed from: i */
    public final float[] f7287i;

    /* renamed from: j */
    public final float[] f7288j;

    /* renamed from: k */
    public final InterfaceC1682h f7289k;

    /* renamed from: l */
    public final C1686l f7290l;

    /* renamed from: m */
    public final InterfaceC1682h f7291m;

    /* renamed from: n */
    public final C1686l f7292n;

    /* renamed from: o */
    public final boolean f7293o;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0278  */
    /* JADX WARN: Type inference failed for: r41v1 */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r41v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C1689o(java.lang.String r33, float[] r34, p127q0.C1691q r35, float[] r36, p127q0.InterfaceC1682h r37, p127q0.InterfaceC1682h r38, float r39, float r40, p127q0.C1690p r41, int r42) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p127q0.C1689o.<init>(java.lang.String, float[], q0.q, float[], q0.h, q0.h, float, float, q0.p, int):void");
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: a */
    public final float mo3946a(int i7) {
        return this.f7284f;
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: b */
    public final float mo3947b(int i7) {
        return this.f7283e;
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: c */
    public final boolean mo3948c() {
        return this.f7293o;
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: d */
    public final long mo3949d(float f7, float f8, float f9) {
        double d7 = f7;
        C1686l c1686l = this.f7292n;
        float fMo388b = (float) c1686l.mo388b(d7);
        float fMo388b2 = (float) c1686l.mo388b(f8);
        float fMo388b3 = (float) c1686l.mo388b(f9);
        float[] fArr = this.f7287i;
        float fM3961i = AbstractC1683i.m3961i(fMo388b, fMo388b2, fMo388b3, fArr);
        float fM3962j = AbstractC1683i.m3962j(fMo388b, fMo388b2, fMo388b3, fArr);
        return (Float.floatToRawIntBits(fM3961i) << 32) | (Float.floatToRawIntBits(fM3962j) & 4294967295L);
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: e */
    public final float mo3950e(float f7, float f8, float f9) {
        double d7 = f7;
        C1686l c1686l = this.f7292n;
        return AbstractC1683i.m3963k((float) c1686l.mo388b(d7), (float) c1686l.mo388b(f8), (float) c1686l.mo388b(f9), this.f7287i);
    }

    @Override // p127q0.AbstractC1677c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1689o.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        C1689o c1689o = (C1689o) obj;
        C1690p c1690p = c1689o.f7285g;
        if (Float.compare(c1689o.f7283e, this.f7283e) != 0 || Float.compare(c1689o.f7284f, this.f7284f) != 0 || !AbstractC2326h.m5095a(this.f7282d, c1689o.f7282d) || !Arrays.equals(this.f7286h, c1689o.f7286h)) {
            return false;
        }
        C1690p c1690p2 = this.f7285g;
        if (c1690p2 != null) {
            return AbstractC2326h.m5095a(c1690p2, c1690p);
        }
        if (c1690p == null) {
            return true;
        }
        if (AbstractC2326h.m5095a(this.f7289k, c1689o.f7289k)) {
            return AbstractC2326h.m5095a(this.f7291m, c1689o.f7291m);
        }
        return false;
    }

    @Override // p127q0.AbstractC1677c
    /* renamed from: f */
    public final long mo3951f(float f7, float f8, float f9, float f10, AbstractC1677c abstractC1677c) {
        float[] fArr = this.f7288j;
        float fM3961i = AbstractC1683i.m3961i(f7, f8, f9, fArr);
        float fM3962j = AbstractC1683i.m3962j(f7, f8, f9, fArr);
        float fM3963k = AbstractC1683i.m3963k(f7, f8, f9, fArr);
        C1686l c1686l = this.f7290l;
        return AbstractC1579l.m3737a((float) c1686l.mo388b(fM3961i), (float) c1686l.mo388b(fM3962j), (float) c1686l.mo388b(fM3963k), f10, abstractC1677c);
    }

    @Override // p127q0.AbstractC1677c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f7286h) + ((this.f7282d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f7 = this.f7283e;
        int iFloatToIntBits = (iHashCode + (f7 == 0.0f ? 0 : Float.floatToIntBits(f7))) * 31;
        float f8 = this.f7284f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f8 == 0.0f ? 0 : Float.floatToIntBits(f8))) * 31;
        C1690p c1690p = this.f7285g;
        int iHashCode2 = iFloatToIntBits2 + (c1690p != null ? c1690p.hashCode() : 0);
        if (c1690p == null) {
            return this.f7291m.hashCode() + ((this.f7289k.hashCode() + (iHashCode2 * 31)) * 31);
        }
        return iHashCode2;
    }

    public C1689o(String str, float[] fArr, C1691q c1691q, final C1690p c1690p, int i7) {
        final int i8 = 0;
        InterfaceC1682h interfaceC1682h = new InterfaceC1682h() { // from class: q0.n
            @Override // p127q0.InterfaceC1682h
            /* renamed from: b */
            public final double mo388b(double d7) {
                switch (i8) {
                    case 0:
                        C1690p c1690p2 = c1690p;
                        double d8 = c1690p2.f7295b;
                        double d9 = c1690p2.f7296c;
                        double d10 = c1690p2.f7297d;
                        return d7 >= c1690p2.f7298e * d10 ? (Math.pow(d7, 1.0d / c1690p2.f7294a) - d9) / d8 : d7 / d10;
                    default:
                        C1690p c1690p3 = c1690p;
                        double d11 = c1690p3.f7295b;
                        return d7 >= c1690p3.f7298e ? Math.pow((d11 * d7) + c1690p3.f7296c, c1690p3.f7294a) : d7 * c1690p3.f7297d;
                }
            }
        };
        final int i9 = 1;
        this(str, fArr, c1691q, null, interfaceC1682h, new InterfaceC1682h() { // from class: q0.n
            @Override // p127q0.InterfaceC1682h
            /* renamed from: b */
            public final double mo388b(double d7) {
                switch (i9) {
                    case 0:
                        C1690p c1690p2 = c1690p;
                        double d8 = c1690p2.f7295b;
                        double d9 = c1690p2.f7296c;
                        double d10 = c1690p2.f7297d;
                        return d7 >= c1690p2.f7298e * d10 ? (Math.pow(d7, 1.0d / c1690p2.f7294a) - d9) / d8 : d7 / d10;
                    default:
                        C1690p c1690p3 = c1690p;
                        double d11 = c1690p3.f7295b;
                        return d7 >= c1690p3.f7298e ? Math.pow((d11 * d7) + c1690p3.f7296c, c1690p3.f7294a) : d7 * c1690p3.f7297d;
                }
            }
        }, 0.0f, 1.0f, c1690p, i7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1689o(String str, float[] fArr, C1691q c1691q, final double d7, float f7, float f8, int i7) {
        InterfaceC1682h interfaceC1682h;
        InterfaceC1682h interfaceC1682h2 = f7281p;
        if (d7 == 1.0d) {
            interfaceC1682h = interfaceC1682h2;
        } else {
            final int i8 = 0;
            interfaceC1682h = new InterfaceC1682h() { // from class: q0.m
                @Override // p127q0.InterfaceC1682h
                /* renamed from: b */
                public final double mo388b(double d8) {
                    switch (i8) {
                        case 0:
                            if (d8 < 0.0d) {
                                d8 = 0.0d;
                            }
                            return Math.pow(d8, 1.0d / d7);
                        default:
                            if (d8 < 0.0d) {
                                d8 = 0.0d;
                            }
                            return Math.pow(d8, d7);
                    }
                }
            };
        }
        if (d7 != 1.0d) {
            final int i9 = 1;
            interfaceC1682h2 = new InterfaceC1682h() { // from class: q0.m
                @Override // p127q0.InterfaceC1682h
                /* renamed from: b */
                public final double mo388b(double d8) {
                    switch (i9) {
                        case 0:
                            if (d8 < 0.0d) {
                                d8 = 0.0d;
                            }
                            return Math.pow(d8, 1.0d / d7);
                        default:
                            if (d8 < 0.0d) {
                                d8 = 0.0d;
                            }
                            return Math.pow(d8, d7);
                    }
                }
            };
        }
        this(str, fArr, c1691q, null, interfaceC1682h, interfaceC1682h2, f7, f8, new C1690p(d7, 1.0d, 0.0d, 0.0d, 0.0d), i7);
    }
}

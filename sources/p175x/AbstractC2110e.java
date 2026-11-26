package p175x;

import android.R;
import android.content.Context;
import p049g0.AbstractC0843g;
import p058h1.C0898f;
import p058h1.C0899g;
import p101m5.AbstractC1445k;
import p120p0.AbstractC1579l;
import p120p0.C1573f;
import p121p1.C1588e;
import p127q0.C1678d;
import p127q0.C1684j;
import p148t.AbstractC1853c;
import p162v.AbstractC2022c;
import p162v.C2020a;
import p169w.AbstractC2048c;
import p169w.AbstractC2050e;
import p169w.C2047b;
import p186y5.InterfaceC2212e;
import p187z.AbstractC2253n;
import p187z.C2219b1;
import p187z.C2225d1;
import p187z.C2244k;
import p187z.C2250m;
import p187z.C2251m0;
import p187z.InterfaceC2247l;
import p187z.InterfaceC2263q0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x.e */
/* loaded from: classes.dex */
public abstract class AbstractC2110e {

    /* renamed from: a */
    public static final C0899g f8422a = new C0899g(new C0898f());

    /* renamed from: a */
    public static final void m4665a(C2107b c2107b, C2115j c2115j, C2119n c2119n, InterfaceC2212e interfaceC2212e, InterfaceC2247l interfaceC2247l, int i7) {
        int i8;
        C2115j c2115j2;
        boolean z6;
        C2225d1 c2225d1M4945n;
        int i9;
        C2250m c2250m = (C2250m) interfaceC2247l;
        c2250m.m4920C(-2127166334);
        if ((i7 & 6) == 0) {
            i8 = (c2250m.m4933b(c2107b) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= c2250m.m4933b(c2119n) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            if (c2250m.m4948q() != interfaceC2212e) {
                c2250m.m4930M(interfaceC2212e);
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i8 |= i9;
        }
        if ((i8 & 1171) == 1170 && c2250m.m4946o()) {
            c2250m.m4956z();
            c2115j2 = c2115j;
        } else {
            c2250m.m4918A(-127, null, null);
            if ((i7 & 1) == 0 || !c2250m.m4946o() || c2250m.f9232u || !((c2225d1M4945n = c2250m.m4945n()) == null || (c2225d1M4945n.f9103a & 4) == 0)) {
                c2115j2 = (C2115j) c2250m.m4936e(AbstractC2116k.f8442a);
            } else {
                c2250m.m4956z();
                c2115j2 = c2115j;
            }
            c2250m.m4941j();
            C2225d1 c2225d1M4945n2 = c2250m.m4945n();
            if (c2225d1M4945n2 != null) {
                int i10 = c2225d1M4945n2.f9103a;
                if ((i10 & 1) != 0) {
                    c2225d1M4945n2.f9103a = 2 | i10;
                }
            }
            int i11 = AbstractC2048c.f8097a;
            c2250m.m4918A(1635163520, null, null);
            C1573f c1573f = new C1573f(C1573f.f6961e);
            c2250m.m4918A(-1058319986, null, null);
            c2250m.m4918A(-492369756, null, null);
            Object objM4954w = c2250m.m4954w();
            C2251m0 c2251m0 = C2244k.f9192a;
            if (objM4954w == c2251m0) {
                objM4954w = AbstractC2253n.m4979u(c1573f);
                c2250m.m4929L(objM4954w);
            }
            c2250m.m4941j();
            InterfaceC2263q0 interfaceC2263q0 = (InterfaceC2263q0) objM4954w;
            interfaceC2263q0.setValue(c1573f);
            c2250m.m4941j();
            Boolean bool = Boolean.TRUE;
            C1588e c1588e = new C1588e();
            c2250m.m4918A(511388516, null, null);
            boolean zM4933b = c2250m.m4933b(bool) | c2250m.m4933b(c1588e);
            Object objM4954w2 = c2250m.m4954w();
            if (zM4933b || objM4954w2 == c2251m0) {
                objM4954w2 = new C2047b(interfaceC2263q0);
                c2250m.m4929L(objM4954w2);
            }
            c2250m.m4941j();
            C2047b c2047b = (C2047b) objM4954w2;
            c2250m.m4941j();
            c2250m.m4918A(1866455512, null, null);
            long j7 = c2107b.f8389a;
            c2250m.m4918A(-314518050, null, null);
            Object objM4948q = c2250m.m4948q();
            if ((objM4948q instanceof Long) && j7 == ((Number) objM4948q).longValue()) {
                z6 = false;
            } else {
                c2250m.m4930M(Long.valueOf(j7));
                z6 = true;
            }
            Object objM4954w3 = c2250m.m4954w();
            if (z6 || objM4954w3 == c2251m0) {
                objM4954w3 = new C2020a(j7, C1573f.m3728b(j7, 0.4f));
                c2250m.m4929L(objM4954w3);
            }
            c2250m.m4941j();
            c2250m.m4941j();
            AbstractC2253n.m4960b(new C2219b1[]{AbstractC2109d.f8421a.m4885a(c2107b), AbstractC1853c.f7785a.m4885a(c2047b), AbstractC2050e.f8099a.m4885a(C2111f.f8423a), AbstractC2116k.f8442a.m4885a(c2115j2), AbstractC2022c.f8016a.m4885a((C2020a) objM4954w3), AbstractC2120o.f8501a.m4885a(c2119n)}, AbstractC0843g.m2530b(c2250m, -1066563262, new C2112g(c2119n, interfaceC2212e)), c2250m, 48);
        }
        C2225d1 c2225d1M4942k = c2250m.m4942k();
        if (c2225d1M4942k != null) {
            c2225d1M4942k.f9106d = new C2113h(c2107b, c2115j2, c2119n, interfaceC2212e, i7);
        }
    }

    /* renamed from: b */
    public static final C2118m m4666b(Context context) {
        C2106a c2106a = C2106a.f8378a;
        c2106a.m4662a(context, R.color.system_neutral1_0);
        c2106a.m4662a(context, R.color.system_neutral1_10);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 98.0f);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 96.0f);
        c2106a.m4662a(context, R.color.system_neutral1_50);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 94.0f);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 92.0f);
        c2106a.m4662a(context, R.color.system_neutral1_100);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 87.0f);
        c2106a.m4662a(context, R.color.system_neutral1_200);
        c2106a.m4662a(context, R.color.system_neutral1_300);
        c2106a.m4662a(context, R.color.system_neutral1_400);
        c2106a.m4662a(context, R.color.system_neutral1_500);
        c2106a.m4662a(context, R.color.system_neutral1_600);
        c2106a.m4662a(context, R.color.system_neutral1_700);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 24.0f);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 22.0f);
        c2106a.m4662a(context, R.color.system_neutral1_800);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 17.0f);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 12.0f);
        c2106a.m4662a(context, R.color.system_neutral1_900);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 6.0f);
        m4667c(c2106a.m4662a(context, R.color.system_neutral1_600), 4.0f);
        c2106a.m4662a(context, R.color.system_neutral1_1000);
        long jM4662a = c2106a.m4662a(context, R.color.system_neutral2_0);
        c2106a.m4662a(context, R.color.system_neutral2_10);
        long jM4667c = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 98.0f);
        long jM4667c2 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 96.0f);
        long jM4662a2 = c2106a.m4662a(context, R.color.system_neutral2_50);
        long jM4667c3 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 94.0f);
        long jM4667c4 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 92.0f);
        long jM4662a3 = c2106a.m4662a(context, R.color.system_neutral2_100);
        long jM4667c5 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 87.0f);
        long jM4662a4 = c2106a.m4662a(context, R.color.system_neutral2_200);
        c2106a.m4662a(context, R.color.system_neutral2_300);
        long jM4662a5 = c2106a.m4662a(context, R.color.system_neutral2_400);
        long jM4662a6 = c2106a.m4662a(context, R.color.system_neutral2_500);
        c2106a.m4662a(context, R.color.system_neutral2_600);
        long jM4662a7 = c2106a.m4662a(context, R.color.system_neutral2_700);
        long jM4667c6 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 24.0f);
        long jM4667c7 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 22.0f);
        long jM4662a8 = c2106a.m4662a(context, R.color.system_neutral2_800);
        long jM4667c8 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 17.0f);
        long jM4667c9 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 12.0f);
        long jM4662a9 = c2106a.m4662a(context, R.color.system_neutral2_900);
        long jM4667c10 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 6.0f);
        long jM4667c11 = m4667c(c2106a.m4662a(context, R.color.system_neutral2_600), 4.0f);
        long jM4662a10 = c2106a.m4662a(context, R.color.system_neutral2_1000);
        long jM4662a11 = c2106a.m4662a(context, R.color.system_accent1_0);
        c2106a.m4662a(context, R.color.system_accent1_10);
        c2106a.m4662a(context, R.color.system_accent1_50);
        long jM4662a12 = c2106a.m4662a(context, R.color.system_accent1_100);
        long jM4662a13 = c2106a.m4662a(context, R.color.system_accent1_200);
        c2106a.m4662a(context, R.color.system_accent1_300);
        c2106a.m4662a(context, R.color.system_accent1_400);
        c2106a.m4662a(context, R.color.system_accent1_500);
        long jM4662a14 = c2106a.m4662a(context, R.color.system_accent1_600);
        long jM4662a15 = c2106a.m4662a(context, R.color.system_accent1_700);
        long jM4662a16 = c2106a.m4662a(context, R.color.system_accent1_800);
        long jM4662a17 = c2106a.m4662a(context, R.color.system_accent1_900);
        c2106a.m4662a(context, R.color.system_accent1_1000);
        long jM4662a18 = c2106a.m4662a(context, R.color.system_accent2_0);
        c2106a.m4662a(context, R.color.system_accent2_10);
        c2106a.m4662a(context, R.color.system_accent2_50);
        long jM4662a19 = c2106a.m4662a(context, R.color.system_accent2_100);
        long jM4662a20 = c2106a.m4662a(context, R.color.system_accent2_200);
        c2106a.m4662a(context, R.color.system_accent2_300);
        c2106a.m4662a(context, R.color.system_accent2_400);
        c2106a.m4662a(context, R.color.system_accent2_500);
        long jM4662a21 = c2106a.m4662a(context, R.color.system_accent2_600);
        long jM4662a22 = c2106a.m4662a(context, R.color.system_accent2_700);
        long jM4662a23 = c2106a.m4662a(context, R.color.system_accent2_800);
        long jM4662a24 = c2106a.m4662a(context, R.color.system_accent2_900);
        c2106a.m4662a(context, R.color.system_accent2_1000);
        long jM4662a25 = c2106a.m4662a(context, R.color.system_accent3_0);
        c2106a.m4662a(context, R.color.system_accent3_10);
        c2106a.m4662a(context, R.color.system_accent3_50);
        long jM4662a26 = c2106a.m4662a(context, R.color.system_accent3_100);
        long jM4662a27 = c2106a.m4662a(context, R.color.system_accent3_200);
        c2106a.m4662a(context, R.color.system_accent3_300);
        c2106a.m4662a(context, R.color.system_accent3_400);
        c2106a.m4662a(context, R.color.system_accent3_500);
        long jM4662a28 = c2106a.m4662a(context, R.color.system_accent3_600);
        long jM4662a29 = c2106a.m4662a(context, R.color.system_accent3_700);
        long jM4662a30 = c2106a.m4662a(context, R.color.system_accent3_800);
        long jM4662a31 = c2106a.m4662a(context, R.color.system_accent3_900);
        c2106a.m4662a(context, R.color.system_accent3_1000);
        return new C2118m(jM4662a, jM4667c, jM4667c2, jM4662a2, jM4667c3, jM4667c4, jM4662a3, jM4667c5, jM4662a4, jM4662a5, jM4662a6, jM4662a7, jM4667c6, jM4667c7, jM4662a8, jM4667c8, jM4667c9, jM4662a9, jM4667c10, jM4667c11, jM4662a10, jM4662a11, jM4662a12, jM4662a13, jM4662a14, jM4662a15, jM4662a16, jM4662a17, jM4662a18, jM4662a19, jM4662a20, jM4662a21, jM4662a22, jM4662a23, jM4662a24, jM4662a25, jM4662a26, jM4662a27, jM4662a28, jM4662a29, jM4662a30, jM4662a31);
    }

    /* renamed from: c */
    public static final long m4667c(long j7, float f7) {
        double d7 = f7;
        if (!(d7 < 1.0E-4d) && !(d7 > 99.9999d)) {
            C1684j c1684j = C1678d.f7251d;
            long jM3727a = C1573f.m3727a(j7, c1684j);
            return C1573f.m3727a(AbstractC1579l.m3737a(f7, C1573f.m3732f(jM3727a), C1573f.m3731e(jM3727a), 1.0f, c1684j), C1678d.f7250c);
        }
        float f8 = 100;
        float f9 = 16;
        float f10 = 116;
        float f11 = (f7 + f9) / f10;
        float f12 = f11 * f11 * f11;
        if (f12 <= 0.008856452f) {
            f12 = ((f10 * f11) - f9) / 903.2963f;
        }
        double d8 = (f12 * f8) / f8;
        double dPow = (d8 <= 0.0031308d ? d8 * 12.92d : (Math.pow(d8, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d;
        if (Double.isNaN(dPow)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        int iM3515n = AbstractC1445k.m3515n(dPow > 2.147483647E9d ? Integer.MAX_VALUE : dPow < -2.147483648E9d ? Integer.MIN_VALUE : (int) Math.round(dPow), 0, 255);
        return AbstractC1579l.m3739c(iM3515n, iM3515n, iM3515n);
    }
}

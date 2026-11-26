package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.activity.AbstractC0068h;
import androidx.emoji2.text.AbstractC0227g;
import p000a.AbstractC0000a;
import p001a0.C0023w;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class LinearLayoutManager extends AbstractC0386p0 implements InterfaceC0342a1 {

    /* renamed from: A */
    public final C0395u f1824A;

    /* renamed from: B */
    public final C0397v f1825B;

    /* renamed from: C */
    public final int f1826C;

    /* renamed from: D */
    public final int[] f1827D;

    /* renamed from: p */
    public int f1828p;

    /* renamed from: q */
    public C0399w f1829q;

    /* renamed from: r */
    public AbstractC0227g f1830r;

    /* renamed from: s */
    public boolean f1831s;

    /* renamed from: t */
    public final boolean f1832t;

    /* renamed from: u */
    public boolean f1833u;

    /* renamed from: v */
    public boolean f1834v;

    /* renamed from: w */
    public final boolean f1835w;

    /* renamed from: x */
    public int f1836x;

    /* renamed from: y */
    public int f1837y;

    /* renamed from: z */
    public C0401x f1838z;

    public LinearLayoutManager(int i7) {
        this.f1828p = 1;
        this.f1832t = false;
        this.f1833u = false;
        this.f1834v = false;
        this.f1835w = true;
        this.f1836x = -1;
        this.f1837y = Integer.MIN_VALUE;
        this.f1838z = null;
        this.f1824A = new C0395u();
        this.f1825B = new C0397v();
        this.f1826C = 2;
        this.f1827D = new int[2];
        m1120a1(i7);
        mo1121c(null);
        if (this.f1832t) {
            this.f1832t = false;
            m1359l0();
        }
    }

    /* renamed from: A0 */
    public void mo1094A0(C0345b1 c0345b1, int[] iArr) {
        int i7;
        int iMo821l = c0345b1.f1950a != -1 ? this.f1830r.mo821l() : 0;
        if (this.f1829q.f2186f == -1) {
            i7 = 0;
        } else {
            i7 = iMo821l;
            iMo821l = 0;
        }
        iArr[0] = iMo821l;
        iArr[1] = i7;
    }

    /* renamed from: B0 */
    public void mo1057B0(C0345b1 c0345b1, C0399w c0399w, C0023w c0023w) {
        int i7 = c0399w.f2184d;
        if (i7 < 0 || i7 >= c0345b1.m1260b()) {
            return;
        }
        c0023w.m99a(i7, Math.max(0, c0399w.f2187g));
    }

    /* renamed from: C0 */
    public final int m1095C0(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        m1099G0();
        AbstractC0227g abstractC0227g = this.f1830r;
        boolean z6 = !this.f1835w;
        return AbstractC0000a.m34s(c0345b1, abstractC0227g, m1103J0(z6), m1101I0(z6), this, this.f1835w);
    }

    /* renamed from: D0 */
    public final int m1096D0(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        m1099G0();
        AbstractC0227g abstractC0227g = this.f1830r;
        boolean z6 = !this.f1835w;
        return AbstractC0000a.m36t(c0345b1, abstractC0227g, m1103J0(z6), m1101I0(z6), this, this.f1835w, this.f1833u);
    }

    /* renamed from: E0 */
    public final int m1097E0(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        m1099G0();
        AbstractC0227g abstractC0227g = this.f1830r;
        boolean z6 = !this.f1835w;
        return AbstractC0000a.m38u(c0345b1, abstractC0227g, m1103J0(z6), m1101I0(z6), this, this.f1835w);
    }

    /* renamed from: F0 */
    public final int m1098F0(int i7) {
        return i7 != 1 ? i7 != 2 ? i7 != 17 ? i7 != 33 ? i7 != 66 ? (i7 == 130 && this.f1828p == 1) ? 1 : Integer.MIN_VALUE : this.f1828p == 0 ? 1 : Integer.MIN_VALUE : this.f1828p == 1 ? -1 : Integer.MIN_VALUE : this.f1828p == 0 ? -1 : Integer.MIN_VALUE : (this.f1828p != 1 && m1114T0()) ? -1 : 1 : (this.f1828p != 1 && m1114T0()) ? 1 : -1;
    }

    /* renamed from: G0 */
    public final void m1099G0() {
        if (this.f1829q == null) {
            C0399w c0399w = new C0399w();
            c0399w.f2181a = true;
            c0399w.f2188h = 0;
            c0399w.f2189i = 0;
            c0399w.f2191k = null;
            this.f1829q = c0399w;
        }
    }

    /* renamed from: H0 */
    public final int m1100H0(C0398v0 c0398v0, C0399w c0399w, C0345b1 c0345b1, boolean z6) {
        int i7;
        int i8 = c0399w.f2183c;
        int i9 = c0399w.f2187g;
        if (i9 != Integer.MIN_VALUE) {
            if (i8 < 0) {
                c0399w.f2187g = i9 + i8;
            }
            m1115W0(c0398v0, c0399w);
        }
        int i10 = c0399w.f2183c + c0399w.f2188h;
        while (true) {
            if ((!c0399w.f2192l && i10 <= 0) || (i7 = c0399w.f2184d) < 0 || i7 >= c0345b1.m1260b()) {
                break;
            }
            C0397v c0397v = this.f1825B;
            c0397v.f2169a = 0;
            c0397v.f2170b = false;
            c0397v.f2171c = false;
            c0397v.f2172d = false;
            mo1062U0(c0398v0, c0345b1, c0399w, c0397v);
            if (!c0397v.f2170b) {
                int i11 = c0399w.f2182b;
                int i12 = c0397v.f2169a;
                c0399w.f2182b = (c0399w.f2186f * i12) + i11;
                if (!c0397v.f2171c || c0399w.f2191k != null || !c0345b1.f1956g) {
                    c0399w.f2183c -= i12;
                    i10 -= i12;
                }
                int i13 = c0399w.f2187g;
                if (i13 != Integer.MIN_VALUE) {
                    int i14 = i13 + i12;
                    c0399w.f2187g = i14;
                    int i15 = c0399w.f2183c;
                    if (i15 < 0) {
                        c0399w.f2187g = i14 + i15;
                    }
                    m1115W0(c0398v0, c0399w);
                }
                if (z6 && c0397v.f2172d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i8 - c0399w.f2183c;
    }

    /* renamed from: I0 */
    public final View m1101I0(boolean z6) {
        return this.f1833u ? m1107N0(0, m1367v(), z6) : m1107N0(m1367v() - 1, -1, z6);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: J */
    public final boolean mo1102J() {
        return true;
    }

    /* renamed from: J0 */
    public final View m1103J0(boolean z6) {
        return this.f1833u ? m1107N0(m1367v() - 1, -1, z6) : m1107N0(0, m1367v(), z6);
    }

    /* renamed from: K0 */
    public final int m1104K0() {
        View viewM1107N0 = m1107N0(0, m1367v(), false);
        if (viewM1107N0 == null) {
            return -1;
        }
        return AbstractC0386p0.m1337F(viewM1107N0);
    }

    /* renamed from: L0 */
    public final int m1105L0() {
        View viewM1107N0 = m1107N0(m1367v() - 1, -1, false);
        if (viewM1107N0 == null) {
            return -1;
        }
        return AbstractC0386p0.m1337F(viewM1107N0);
    }

    /* renamed from: M0 */
    public final View m1106M0(int i7, int i8) {
        int i9;
        int i10;
        m1099G0();
        if (i8 <= i7 && i8 >= i7) {
            return m1365u(i7);
        }
        if (this.f1830r.mo814e(m1365u(i7)) < this.f1830r.mo820k()) {
            i9 = 16644;
            i10 = 16388;
        } else {
            i9 = 4161;
            i10 = 4097;
        }
        return this.f1828p == 0 ? this.f2119c.m579J(i7, i8, i9, i10) : this.f2120d.m579J(i7, i8, i9, i10);
    }

    /* renamed from: N0 */
    public final View m1107N0(int i7, int i8, boolean z6) {
        m1099G0();
        int i9 = z6 ? 24579 : 320;
        return this.f1828p == 0 ? this.f2119c.m579J(i7, i8, i9, 320) : this.f2120d.m579J(i7, i8, i9, 320);
    }

    /* renamed from: O0 */
    public View mo1059O0(C0398v0 c0398v0, C0345b1 c0345b1, int i7, int i8, int i9) {
        m1099G0();
        int iMo820k = this.f1830r.mo820k();
        int iMo816g = this.f1830r.mo816g();
        int i10 = i8 > i7 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i7 != i8) {
            View viewM1365u = m1365u(i7);
            int iM1337F = AbstractC0386p0.m1337F(viewM1365u);
            if (iM1337F >= 0 && iM1337F < i9) {
                if (((C0388q0) viewM1365u.getLayoutParams()).f2137a.isRemoved()) {
                    if (view2 == null) {
                        view2 = viewM1365u;
                    }
                } else {
                    if (this.f1830r.mo814e(viewM1365u) < iMo816g && this.f1830r.mo811b(viewM1365u) >= iMo820k) {
                        return viewM1365u;
                    }
                    if (view == null) {
                        view = viewM1365u;
                    }
                }
            }
            i7 += i10;
        }
        return view != null ? view : view2;
    }

    /* renamed from: P0 */
    public final int m1109P0(int i7, C0398v0 c0398v0, C0345b1 c0345b1, boolean z6) {
        int iMo816g;
        int iMo816g2 = this.f1830r.mo816g() - i7;
        if (iMo816g2 <= 0) {
            return 0;
        }
        int i8 = -m1118Z0(-iMo816g2, c0398v0, c0345b1);
        int i9 = i7 + i8;
        if (!z6 || (iMo816g = this.f1830r.mo816g() - i9) <= 0) {
            return i8;
        }
        this.f1830r.mo824o(iMo816g);
        return iMo816g + i8;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Q */
    public View mo1060Q(View view, int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        int iM1098F0;
        m1117Y0();
        if (m1367v() != 0 && (iM1098F0 = m1098F0(i7)) != Integer.MIN_VALUE) {
            m1099G0();
            m1123c1(iM1098F0, (int) (this.f1830r.mo821l() * 0.33333334f), false, c0345b1);
            C0399w c0399w = this.f1829q;
            c0399w.f2187g = Integer.MIN_VALUE;
            c0399w.f2181a = false;
            m1100H0(c0398v0, c0399w, c0345b1, true);
            View viewM1106M0 = iM1098F0 == -1 ? this.f1833u ? m1106M0(m1367v() - 1, -1) : m1106M0(0, m1367v()) : this.f1833u ? m1106M0(0, m1367v()) : m1106M0(m1367v() - 1, -1);
            View viewM1113S0 = iM1098F0 == -1 ? m1113S0() : m1112R0();
            if (!viewM1113S0.hasFocusable()) {
                return viewM1106M0;
            }
            if (viewM1106M0 != null) {
                return viewM1113S0;
            }
        }
        return null;
    }

    /* renamed from: Q0 */
    public final int m1110Q0(int i7, C0398v0 c0398v0, C0345b1 c0345b1, boolean z6) {
        int iMo820k;
        int iMo820k2 = i7 - this.f1830r.mo820k();
        if (iMo820k2 <= 0) {
            return 0;
        }
        int i8 = -m1118Z0(iMo820k2, c0398v0, c0345b1);
        int i9 = i7 + i8;
        if (!z6 || (iMo820k = i9 - this.f1830r.mo820k()) <= 0) {
            return i8;
        }
        this.f1830r.mo824o(-iMo820k);
        return i8 - iMo820k;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: R */
    public final void mo1111R(AccessibilityEvent accessibilityEvent) {
        super.mo1111R(accessibilityEvent);
        if (m1367v() > 0) {
            accessibilityEvent.setFromIndex(m1104K0());
            accessibilityEvent.setToIndex(m1105L0());
        }
    }

    /* renamed from: R0 */
    public final View m1112R0() {
        return m1365u(this.f1833u ? 0 : m1367v() - 1);
    }

    /* renamed from: S0 */
    public final View m1113S0() {
        return m1365u(this.f1833u ? m1367v() - 1 : 0);
    }

    /* renamed from: T0 */
    public final boolean m1114T0() {
        return m1343A() == 1;
    }

    /* renamed from: U0 */
    public void mo1062U0(C0398v0 c0398v0, C0345b1 c0345b1, C0399w c0399w, C0397v c0397v) {
        int iM1345C;
        int i7;
        int i8;
        int iMo813d;
        View viewM1392b = c0399w.m1392b(c0398v0);
        if (viewM1392b == null) {
            c0397v.f2170b = true;
            return;
        }
        C0388q0 c0388q0 = (C0388q0) viewM1392b.getLayoutParams();
        if (c0399w.f2191k == null) {
            if (this.f1833u == (c0399w.f2186f == -1)) {
                m1352b(viewM1392b, -1, false);
            } else {
                m1352b(viewM1392b, 0, false);
            }
        } else {
            if (this.f1833u == (c0399w.f2186f == -1)) {
                m1352b(viewM1392b, -1, true);
            } else {
                m1352b(viewM1392b, 0, true);
            }
        }
        C0388q0 c0388q02 = (C0388q0) viewM1392b.getLayoutParams();
        Rect rectM1152K = this.f2118b.m1152K(viewM1392b);
        int i9 = rectM1152K.left + rectM1152K.right;
        int i10 = rectM1152K.top + rectM1152K.bottom;
        int iM1342w = AbstractC0386p0.m1342w(this.f2130n, this.f2128l, m1346D() + m1345C() + ((ViewGroup.MarginLayoutParams) c0388q02).leftMargin + ((ViewGroup.MarginLayoutParams) c0388q02).rightMargin + i9, ((ViewGroup.MarginLayoutParams) c0388q02).width, mo1124d());
        int iM1342w2 = AbstractC0386p0.m1342w(this.f2131o, this.f2129m, m1344B() + m1347E() + ((ViewGroup.MarginLayoutParams) c0388q02).topMargin + ((ViewGroup.MarginLayoutParams) c0388q02).bottomMargin + i10, ((ViewGroup.MarginLayoutParams) c0388q02).height, mo1127e());
        if (m1366u0(viewM1392b, iM1342w, iM1342w2, c0388q02)) {
            viewM1392b.measure(iM1342w, iM1342w2);
        }
        c0397v.f2169a = this.f1830r.mo812c(viewM1392b);
        if (this.f1828p == 1) {
            if (m1114T0()) {
                iMo813d = this.f2130n - m1346D();
                iM1345C = iMo813d - this.f1830r.mo813d(viewM1392b);
            } else {
                iM1345C = m1345C();
                iMo813d = this.f1830r.mo813d(viewM1392b) + iM1345C;
            }
            if (c0399w.f2186f == -1) {
                i7 = c0399w.f2182b;
                i8 = i7 - c0397v.f2169a;
            } else {
                i8 = c0399w.f2182b;
                i7 = c0397v.f2169a + i8;
            }
        } else {
            int iM1347E = m1347E();
            int iMo813d2 = this.f1830r.mo813d(viewM1392b) + iM1347E;
            if (c0399w.f2186f == -1) {
                int i11 = c0399w.f2182b;
                int i12 = i11 - c0397v.f2169a;
                iMo813d = i11;
                i7 = iMo813d2;
                iM1345C = i12;
                i8 = iM1347E;
            } else {
                int i13 = c0399w.f2182b;
                int i14 = c0397v.f2169a + i13;
                iM1345C = i13;
                i7 = iMo813d2;
                i8 = iM1347E;
                iMo813d = i14;
            }
        }
        AbstractC0386p0.m1340L(viewM1392b, iM1345C, i8, iMo813d, i7);
        if (c0388q0.f2137a.isRemoved() || c0388q0.f2137a.isUpdated()) {
            c0397v.f2171c = true;
        }
        c0397v.f2172d = viewM1392b.hasFocusable();
    }

    /* renamed from: W0 */
    public final void m1115W0(C0398v0 c0398v0, C0399w c0399w) {
        if (!c0399w.f2181a || c0399w.f2192l) {
            return;
        }
        int i7 = c0399w.f2187g;
        int i8 = c0399w.f2189i;
        if (c0399w.f2186f == -1) {
            int iM1367v = m1367v();
            if (i7 < 0) {
                return;
            }
            int iMo815f = (this.f1830r.mo815f() - i7) + i8;
            if (this.f1833u) {
                for (int i9 = 0; i9 < iM1367v; i9++) {
                    View viewM1365u = m1365u(i9);
                    if (this.f1830r.mo814e(viewM1365u) < iMo815f || this.f1830r.mo823n(viewM1365u) < iMo815f) {
                        m1116X0(c0398v0, 0, i9);
                        return;
                    }
                }
                return;
            }
            int i10 = iM1367v - 1;
            for (int i11 = i10; i11 >= 0; i11--) {
                View viewM1365u2 = m1365u(i11);
                if (this.f1830r.mo814e(viewM1365u2) < iMo815f || this.f1830r.mo823n(viewM1365u2) < iMo815f) {
                    m1116X0(c0398v0, i10, i11);
                    return;
                }
            }
            return;
        }
        if (i7 < 0) {
            return;
        }
        int i12 = i7 - i8;
        int iM1367v2 = m1367v();
        if (!this.f1833u) {
            for (int i13 = 0; i13 < iM1367v2; i13++) {
                View viewM1365u3 = m1365u(i13);
                if (this.f1830r.mo811b(viewM1365u3) > i12 || this.f1830r.mo822m(viewM1365u3) > i12) {
                    m1116X0(c0398v0, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iM1367v2 - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewM1365u4 = m1365u(i15);
            if (this.f1830r.mo811b(viewM1365u4) > i12 || this.f1830r.mo822m(viewM1365u4) > i12) {
                m1116X0(c0398v0, i14, i15);
                return;
            }
        }
    }

    /* renamed from: X0 */
    public final void m1116X0(C0398v0 c0398v0, int i7, int i8) {
        if (i7 == i8) {
            return;
        }
        if (i8 <= i7) {
            while (i7 > i8) {
                View viewM1365u = m1365u(i7);
                m1357j0(i7);
                c0398v0.m1385f(viewM1365u);
                i7--;
            }
            return;
        }
        for (int i9 = i8 - 1; i9 >= i7; i9--) {
            View viewM1365u2 = m1365u(i9);
            m1357j0(i9);
            c0398v0.m1385f(viewM1365u2);
        }
    }

    /* renamed from: Y0 */
    public final void m1117Y0() {
        if (this.f1828p == 1 || !m1114T0()) {
            this.f1833u = this.f1832t;
        } else {
            this.f1833u = !this.f1832t;
        }
    }

    /* renamed from: Z0 */
    public final int m1118Z0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (m1367v() != 0 && i7 != 0) {
            m1099G0();
            this.f1829q.f2181a = true;
            int i8 = i7 > 0 ? 1 : -1;
            int iAbs = Math.abs(i7);
            m1123c1(i8, iAbs, true, c0345b1);
            C0399w c0399w = this.f1829q;
            int iM1100H0 = m1100H0(c0398v0, c0399w, c0345b1, false) + c0399w.f2187g;
            if (iM1100H0 >= 0) {
                if (iAbs > iM1100H0) {
                    i7 = i8 * iM1100H0;
                }
                this.f1830r.mo824o(-i7);
                this.f1829q.f2190j = i7;
                return i7;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.InterfaceC0342a1
    /* renamed from: a */
    public final PointF mo1119a(int i7) {
        if (m1367v() == 0) {
            return null;
        }
        int i8 = (i7 < AbstractC0386p0.m1337F(m1365u(0))) != this.f1833u ? -1 : 1;
        return this.f1828p == 0 ? new PointF(i8, 0.0f) : new PointF(0.0f, i8);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0196  */
    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1069a0(androidx.recyclerview.widget.C0398v0 r18, androidx.recyclerview.widget.C0345b1 r19) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.LinearLayoutManager.mo1069a0(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.b1):void");
    }

    /* renamed from: a1 */
    public final void m1120a1(int i7) {
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "invalid orientation:"));
        }
        mo1121c(null);
        if (i7 != this.f1828p || this.f1830r == null) {
            AbstractC0227g abstractC0227gM810a = AbstractC0227g.m810a(this, i7);
            this.f1830r = abstractC0227gM810a;
            this.f1824A.f2162a = abstractC0227gM810a;
            this.f1828p = i7;
            m1359l0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: b0 */
    public void mo1070b0(C0345b1 c0345b1) {
        this.f1838z = null;
        this.f1836x = -1;
        this.f1837y = Integer.MIN_VALUE;
        this.f1824A.m1378d();
    }

    /* renamed from: b1 */
    public void mo1071b1(boolean z6) {
        mo1121c(null);
        if (this.f1834v == z6) {
            return;
        }
        this.f1834v = z6;
        m1359l0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: c */
    public final void mo1121c(String str) {
        if (this.f1838z == null) {
            super.mo1121c(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: c0 */
    public final void mo1122c0(Parcelable parcelable) {
        if (parcelable instanceof C0401x) {
            this.f1838z = (C0401x) parcelable;
            m1359l0();
        }
    }

    /* renamed from: c1 */
    public final void m1123c1(int i7, int i8, boolean z6, C0345b1 c0345b1) {
        int iMo820k;
        this.f1829q.f2192l = this.f1830r.mo818i() == 0 && this.f1830r.mo815f() == 0;
        this.f1829q.f2186f = i7;
        int[] iArr = this.f1827D;
        iArr[0] = 0;
        iArr[1] = 0;
        mo1094A0(c0345b1, iArr);
        int iMax = Math.max(0, iArr[0]);
        int iMax2 = Math.max(0, iArr[1]);
        boolean z7 = i7 == 1;
        C0399w c0399w = this.f1829q;
        int i9 = z7 ? iMax2 : iMax;
        c0399w.f2188h = i9;
        if (!z7) {
            iMax = iMax2;
        }
        c0399w.f2189i = iMax;
        if (z7) {
            c0399w.f2188h = this.f1830r.mo817h() + i9;
            View viewM1112R0 = m1112R0();
            C0399w c0399w2 = this.f1829q;
            c0399w2.f2185e = this.f1833u ? -1 : 1;
            int iM1337F = AbstractC0386p0.m1337F(viewM1112R0);
            C0399w c0399w3 = this.f1829q;
            c0399w2.f2184d = iM1337F + c0399w3.f2185e;
            c0399w3.f2182b = this.f1830r.mo811b(viewM1112R0);
            iMo820k = this.f1830r.mo811b(viewM1112R0) - this.f1830r.mo816g();
        } else {
            View viewM1113S0 = m1113S0();
            C0399w c0399w4 = this.f1829q;
            c0399w4.f2188h = this.f1830r.mo820k() + c0399w4.f2188h;
            C0399w c0399w5 = this.f1829q;
            c0399w5.f2185e = this.f1833u ? 1 : -1;
            int iM1337F2 = AbstractC0386p0.m1337F(viewM1113S0);
            C0399w c0399w6 = this.f1829q;
            c0399w5.f2184d = iM1337F2 + c0399w6.f2185e;
            c0399w6.f2182b = this.f1830r.mo814e(viewM1113S0);
            iMo820k = (-this.f1830r.mo814e(viewM1113S0)) + this.f1830r.mo820k();
        }
        C0399w c0399w7 = this.f1829q;
        c0399w7.f2183c = i8;
        if (z6) {
            c0399w7.f2183c = i8 - iMo820k;
        }
        c0399w7.f2187g = iMo820k;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: d */
    public final boolean mo1124d() {
        return this.f1828p == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: d0 */
    public final Parcelable mo1125d0() {
        C0401x c0401x = this.f1838z;
        if (c0401x != null) {
            C0401x c0401x2 = new C0401x();
            c0401x2.f2193c = c0401x.f2193c;
            c0401x2.f2194d = c0401x.f2194d;
            c0401x2.f2195e = c0401x.f2195e;
            return c0401x2;
        }
        C0401x c0401x3 = new C0401x();
        if (m1367v() <= 0) {
            c0401x3.f2193c = -1;
            return c0401x3;
        }
        m1099G0();
        boolean z6 = this.f1831s ^ this.f1833u;
        c0401x3.f2195e = z6;
        if (z6) {
            View viewM1112R0 = m1112R0();
            c0401x3.f2194d = this.f1830r.mo816g() - this.f1830r.mo811b(viewM1112R0);
            c0401x3.f2193c = AbstractC0386p0.m1337F(viewM1112R0);
            return c0401x3;
        }
        View viewM1113S0 = m1113S0();
        c0401x3.f2193c = AbstractC0386p0.m1337F(viewM1113S0);
        c0401x3.f2194d = this.f1830r.mo814e(viewM1113S0) - this.f1830r.mo820k();
        return c0401x3;
    }

    /* renamed from: d1 */
    public final void m1126d1(int i7, int i8) {
        this.f1829q.f2183c = this.f1830r.mo816g() - i8;
        C0399w c0399w = this.f1829q;
        c0399w.f2185e = this.f1833u ? -1 : 1;
        c0399w.f2184d = i7;
        c0399w.f2186f = 1;
        c0399w.f2182b = i8;
        c0399w.f2187g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: e */
    public final boolean mo1127e() {
        return this.f1828p == 1;
    }

    /* renamed from: e1 */
    public final void m1128e1(int i7, int i8) {
        this.f1829q.f2183c = i8 - this.f1830r.mo820k();
        C0399w c0399w = this.f1829q;
        c0399w.f2184d = i7;
        c0399w.f2185e = this.f1833u ? 1 : -1;
        c0399w.f2186f = -1;
        c0399w.f2182b = i8;
        c0399w.f2187g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: h */
    public final void mo1129h(int i7, int i8, C0345b1 c0345b1, C0023w c0023w) {
        if (this.f1828p != 0) {
            i7 = i8;
        }
        if (m1367v() == 0 || i7 == 0) {
            return;
        }
        m1099G0();
        m1123c1(i7 > 0 ? 1 : -1, Math.abs(i7), true, c0345b1);
        mo1057B0(c0345b1, this.f1829q, c0023w);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: i */
    public final void mo1130i(int i7, C0023w c0023w) {
        boolean z6;
        int i8;
        C0401x c0401x = this.f1838z;
        if (c0401x == null || (i8 = c0401x.f2193c) < 0) {
            m1117Y0();
            z6 = this.f1833u;
            i8 = this.f1836x;
            if (i8 == -1) {
                i8 = z6 ? i7 - 1 : 0;
            }
        } else {
            z6 = c0401x.f2195e;
        }
        int i9 = z6 ? -1 : 1;
        for (int i10 = 0; i10 < this.f1826C && i8 >= 0 && i8 < i7; i10++) {
            c0023w.m99a(i8, 0);
            i8 += i9;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: j */
    public final int mo1131j(C0345b1 c0345b1) {
        return m1095C0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: k */
    public int mo1078k(C0345b1 c0345b1) {
        return m1096D0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: l */
    public int mo1080l(C0345b1 c0345b1) {
        return m1097E0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m */
    public final int mo1132m(C0345b1 c0345b1) {
        return m1095C0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m0 */
    public int mo1082m0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (this.f1828p == 1) {
            return 0;
        }
        return m1118Z0(i7, c0398v0, c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n */
    public int mo1084n(C0345b1 c0345b1) {
        return m1096D0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n0 */
    public final void mo1133n0(int i7) {
        this.f1836x = i7;
        this.f1837y = Integer.MIN_VALUE;
        C0401x c0401x = this.f1838z;
        if (c0401x != null) {
            c0401x.f2193c = -1;
        }
        m1359l0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o */
    public int mo1086o(C0345b1 c0345b1) {
        return m1097E0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o0 */
    public int mo1087o0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (this.f1828p == 0) {
            return 0;
        }
        return m1118Z0(i7, c0398v0, c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: q */
    public final View mo1134q(int i7) {
        int iM1367v = m1367v();
        if (iM1367v == 0) {
            return null;
        }
        int iM1337F = i7 - AbstractC0386p0.m1337F(m1365u(0));
        if (iM1337F >= 0 && iM1337F < iM1367v) {
            View viewM1365u = m1365u(iM1337F);
            if (AbstractC0386p0.m1337F(viewM1365u) == i7) {
                return viewM1365u;
            }
        }
        return super.mo1134q(i7);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: r */
    public C0388q0 mo1088r() {
        return new C0388q0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: v0 */
    public final boolean mo1135v0() {
        if (this.f2129m != 1073741824 && this.f2128l != 1073741824) {
            int iM1367v = m1367v();
            for (int i7 = 0; i7 < iM1367v; i7++) {
                ViewGroup.LayoutParams layoutParams = m1365u(i7).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: x0 */
    public void mo1136x0(RecyclerView recyclerView, int i7) {
        C0403y c0403y = new C0403y(recyclerView.getContext());
        c0403y.f2197a = i7;
        m1370y0(c0403y);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: z0 */
    public boolean mo1093z0() {
        return this.f1838z == null && this.f1831s == this.f1834v;
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i7, int i8) {
        this.f1828p = 1;
        this.f1832t = false;
        this.f1833u = false;
        this.f1834v = false;
        this.f1835w = true;
        this.f1836x = -1;
        this.f1837y = Integer.MIN_VALUE;
        this.f1838z = null;
        this.f1824A = new C0395u();
        this.f1825B = new C0397v();
        this.f1826C = 2;
        this.f1827D = new int[2];
        C0383o0 c0383o0M1338G = AbstractC0386p0.m1338G(context, attributeSet, i7, i8);
        m1120a1(c0383o0M1338G.f2108a);
        boolean z6 = c0383o0M1338G.f2110c;
        mo1121c(null);
        if (z6 != this.f1832t) {
            this.f1832t = z6;
            m1359l0();
        }
        mo1071b1(c0383o0M1338G.f2111d);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: P */
    public final void mo1108P(RecyclerView recyclerView) {
    }

    /* renamed from: V0 */
    public void mo1064V0(C0398v0 c0398v0, C0345b1 c0345b1, C0395u c0395u, int i7) {
    }
}

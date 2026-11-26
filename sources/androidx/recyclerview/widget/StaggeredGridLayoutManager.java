package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.AbstractC0227g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p001a0.C0023w;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p158u2.C1993m;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends AbstractC0386p0 implements InterfaceC0342a1 {

    /* renamed from: B */
    public final C0170o2 f1913B;

    /* renamed from: C */
    public final int f1914C;

    /* renamed from: D */
    public boolean f1915D;

    /* renamed from: E */
    public boolean f1916E;

    /* renamed from: F */
    public C0375l1 f1917F;

    /* renamed from: G */
    public final Rect f1918G;

    /* renamed from: H */
    public final C0366i1 f1919H;

    /* renamed from: I */
    public final boolean f1920I;

    /* renamed from: J */
    public int[] f1921J;

    /* renamed from: K */
    public final RunnableC0370k f1922K;

    /* renamed from: p */
    public final int f1923p;

    /* renamed from: q */
    public final C0378m1[] f1924q;

    /* renamed from: r */
    public final AbstractC0227g f1925r;

    /* renamed from: s */
    public final AbstractC0227g f1926s;

    /* renamed from: t */
    public final int f1927t;

    /* renamed from: u */
    public int f1928u;

    /* renamed from: v */
    public final C0393t f1929v;

    /* renamed from: w */
    public boolean f1930w;

    /* renamed from: y */
    public final BitSet f1932y;

    /* renamed from: x */
    public boolean f1931x = false;

    /* renamed from: z */
    public int f1933z = -1;

    /* renamed from: A */
    public int f1912A = Integer.MIN_VALUE;

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i7, int i8) {
        this.f1923p = -1;
        this.f1930w = false;
        C0170o2 c0170o2 = new C0170o2(5, false);
        this.f1913B = c0170o2;
        this.f1914C = 2;
        this.f1918G = new Rect();
        this.f1919H = new C0366i1(this);
        this.f1920I = true;
        this.f1922K = new RunnableC0370k(1, this);
        C0383o0 c0383o0M1338G = AbstractC0386p0.m1338G(context, attributeSet, i7, i8);
        int i9 = c0383o0M1338G.f2108a;
        if (i9 != 0 && i9 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        mo1121c(null);
        if (i9 != this.f1927t) {
            this.f1927t = i9;
            AbstractC0227g abstractC0227g = this.f1925r;
            this.f1925r = this.f1926s;
            this.f1926s = abstractC0227g;
            m1359l0();
        }
        int i10 = c0383o0M1338G.f2109b;
        mo1121c(null);
        if (i10 != this.f1923p) {
            int[] iArr = (int[]) c0170o2.f862d;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            c0170o2.f863e = null;
            m1359l0();
            this.f1923p = i10;
            this.f1932y = new BitSet(this.f1923p);
            this.f1924q = new C0378m1[this.f1923p];
            for (int i11 = 0; i11 < this.f1923p; i11++) {
                this.f1924q[i11] = new C0378m1(this, i11);
            }
            m1359l0();
        }
        boolean z6 = c0383o0M1338G.f2110c;
        mo1121c(null);
        C0375l1 c0375l1 = this.f1917F;
        if (c0375l1 != null && c0375l1.f2057j != z6) {
            c0375l1.f2057j = z6;
        }
        this.f1930w = z6;
        m1359l0();
        C0393t c0393t = new C0393t();
        c0393t.f2149a = true;
        c0393t.f2154f = 0;
        c0393t.f2155g = 0;
        this.f1929v = c0393t;
        this.f1925r = AbstractC0227g.m810a(this, this.f1927t);
        this.f1926s = AbstractC0227g.m810a(this, 1 - this.f1927t);
    }

    /* renamed from: a1 */
    public static int m1194a1(int i7, int i8, int i9) {
        int mode;
        return (!(i8 == 0 && i9 == 0) && ((mode = View.MeasureSpec.getMode(i7)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i7) - i8) - i9), mode) : i7;
    }

    /* renamed from: A0 */
    public final boolean m1195A0() {
        int iM1202H0;
        if (m1367v() != 0 && this.f1914C != 0 && this.f2123g) {
            if (this.f1931x) {
                iM1202H0 = m1203I0();
                m1202H0();
            } else {
                iM1202H0 = m1202H0();
                m1203I0();
            }
            if (iM1202H0 == 0 && m1208M0() != null) {
                C0170o2 c0170o2 = this.f1913B;
                int[] iArr = (int[]) c0170o2.f862d;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                c0170o2.f863e = null;
                this.f2122f = true;
                m1359l0();
                return true;
            }
        }
        return false;
    }

    /* renamed from: B0 */
    public final int m1196B0(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        boolean z6 = !this.f1920I;
        return AbstractC0000a.m36t(c0345b1, this.f1925r, m1199E0(z6), m1198D0(z6), this, this.f1920I, this.f1931x);
    }

    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    /* renamed from: C0 */
    public final int m1197C0(C0398v0 c0398v0, C0393t c0393t, C0345b1 c0345b1) {
        C0378m1 c0378m1;
        ?? r8;
        int iM1324i;
        int iMo812c;
        int iMo820k;
        int iMo812c2;
        int i7;
        int i8;
        int i9;
        int i10 = 0;
        int i11 = 1;
        this.f1932y.set(0, this.f1923p, true);
        C0393t c0393t2 = this.f1929v;
        int i12 = c0393t2.f2157i ? c0393t.f2153e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE : c0393t.f2153e == 1 ? c0393t.f2155g + c0393t.f2150b : c0393t.f2154f - c0393t.f2150b;
        int i13 = c0393t.f2153e;
        for (int i14 = 0; i14 < this.f1923p; i14++) {
            if (!((ArrayList) this.f1924q[i14].f2068f).isEmpty()) {
                m1222Z0(this.f1924q[i14], i13, i12);
            }
        }
        int iMo816g = this.f1931x ? this.f1925r.mo816g() : this.f1925r.mo820k();
        boolean z6 = false;
        while (true) {
            int i15 = c0393t.f2151c;
            if (i15 < 0 || i15 >= c0345b1.m1260b() || (!c0393t2.f2157i && this.f1932y.isEmpty())) {
                break;
            }
            View view = c0398v0.m1388i(c0393t.f2151c, Long.MAX_VALUE).itemView;
            c0393t.f2151c += c0393t.f2152d;
            C0369j1 c0369j1 = (C0369j1) view.getLayoutParams();
            int layoutPosition = c0369j1.f2137a.getLayoutPosition();
            C0170o2 c0170o2 = this.f1913B;
            int[] iArr = (int[]) c0170o2.f862d;
            int i16 = (iArr == null || layoutPosition >= iArr.length) ? -1 : iArr[layoutPosition];
            if (i16 == -1) {
                if (m1213Q0(c0393t.f2153e)) {
                    i9 = this.f1923p - i11;
                    i8 = -1;
                    i7 = -1;
                } else {
                    i7 = i11;
                    i8 = this.f1923p;
                    i9 = i10;
                }
                C0378m1 c0378m12 = null;
                if (c0393t.f2153e == i11) {
                    int iMo820k2 = this.f1925r.mo820k();
                    int i17 = Integer.MAX_VALUE;
                    while (i9 != i8) {
                        C0378m1 c0378m13 = this.f1924q[i9];
                        int iM1322g = c0378m13.m1322g(iMo820k2);
                        if (iM1322g < i17) {
                            i17 = iM1322g;
                            c0378m12 = c0378m13;
                        }
                        i9 += i7;
                    }
                } else {
                    int iMo816g2 = this.f1925r.mo816g();
                    int i18 = Integer.MIN_VALUE;
                    while (i9 != i8) {
                        C0378m1 c0378m14 = this.f1924q[i9];
                        int iM1324i2 = c0378m14.m1324i(iMo816g2);
                        if (iM1324i2 > i18) {
                            c0378m12 = c0378m14;
                            i18 = iM1324i2;
                        }
                        i9 += i7;
                    }
                }
                c0378m1 = c0378m12;
                c0170o2.m578I(layoutPosition);
                ((int[]) c0170o2.f862d)[layoutPosition] = c0378m1.f2067e;
            } else {
                c0378m1 = this.f1924q[i16];
            }
            c0369j1.f2034e = c0378m1;
            if (c0393t.f2153e == 1) {
                r8 = 0;
                m1352b(view, -1, false);
            } else {
                r8 = 0;
                m1352b(view, 0, false);
            }
            if (this.f1927t == 1) {
                m1211O0(view, AbstractC0386p0.m1342w(this.f1928u, this.f2128l, r8, ((ViewGroup.MarginLayoutParams) c0369j1).width, r8), AbstractC0386p0.m1342w(this.f2131o, this.f2129m, m1344B() + m1347E(), ((ViewGroup.MarginLayoutParams) c0369j1).height, true));
            } else {
                m1211O0(view, AbstractC0386p0.m1342w(this.f2130n, this.f2128l, m1346D() + m1345C(), ((ViewGroup.MarginLayoutParams) c0369j1).width, true), AbstractC0386p0.m1342w(this.f1928u, this.f2129m, 0, ((ViewGroup.MarginLayoutParams) c0369j1).height, false));
            }
            if (c0393t.f2153e == 1) {
                iMo812c = c0378m1.m1322g(iMo816g);
                iM1324i = this.f1925r.mo812c(view) + iMo812c;
            } else {
                iM1324i = c0378m1.m1324i(iMo816g);
                iMo812c = iM1324i - this.f1925r.mo812c(view);
            }
            if (c0393t.f2153e == 1) {
                C0378m1 c0378m15 = c0369j1.f2034e;
                c0378m15.getClass();
                C0369j1 c0369j12 = (C0369j1) view.getLayoutParams();
                c0369j12.f2034e = c0378m15;
                ArrayList arrayList = (ArrayList) c0378m15.f2068f;
                arrayList.add(view);
                c0378m15.f2065c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    c0378m15.f2064b = Integer.MIN_VALUE;
                }
                if (c0369j12.f2137a.isRemoved() || c0369j12.f2137a.isUpdated()) {
                    c0378m15.f2066d = ((StaggeredGridLayoutManager) c0378m15.f2069g).f1925r.mo812c(view) + c0378m15.f2066d;
                }
            } else {
                C0378m1 c0378m16 = c0369j1.f2034e;
                c0378m16.getClass();
                C0369j1 c0369j13 = (C0369j1) view.getLayoutParams();
                c0369j13.f2034e = c0378m16;
                ArrayList arrayList2 = (ArrayList) c0378m16.f2068f;
                arrayList2.add(0, view);
                c0378m16.f2064b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    c0378m16.f2065c = Integer.MIN_VALUE;
                }
                if (c0369j13.f2137a.isRemoved() || c0369j13.f2137a.isUpdated()) {
                    c0378m16.f2066d = ((StaggeredGridLayoutManager) c0378m16.f2069g).f1925r.mo812c(view) + c0378m16.f2066d;
                }
            }
            if (m1210N0() && this.f1927t == 1) {
                iMo812c2 = this.f1926s.mo816g() - (((this.f1923p - 1) - c0378m1.f2067e) * this.f1928u);
                iMo820k = iMo812c2 - this.f1926s.mo812c(view);
            } else {
                iMo820k = this.f1926s.mo820k() + (c0378m1.f2067e * this.f1928u);
                iMo812c2 = this.f1926s.mo812c(view) + iMo820k;
            }
            if (this.f1927t == 1) {
                AbstractC0386p0.m1340L(view, iMo820k, iMo812c, iMo812c2, iM1324i);
            } else {
                AbstractC0386p0.m1340L(view, iMo812c, iMo820k, iM1324i, iMo812c2);
            }
            m1222Z0(c0378m1, c0393t2.f2153e, i12);
            m1215S0(c0398v0, c0393t2);
            if (c0393t2.f2156h && view.hasFocusable()) {
                this.f1932y.set(c0378m1.f2067e, false);
            }
            i11 = 1;
            z6 = true;
            i10 = 0;
        }
        if (!z6) {
            m1215S0(c0398v0, c0393t2);
        }
        int iMo820k3 = c0393t2.f2153e == -1 ? this.f1925r.mo820k() - m1205K0(this.f1925r.mo820k()) : m1204J0(this.f1925r.mo816g()) - this.f1925r.mo816g();
        if (iMo820k3 > 0) {
            return Math.min(c0393t.f2150b, iMo820k3);
        }
        return 0;
    }

    /* renamed from: D0 */
    public final View m1198D0(boolean z6) {
        int iMo820k = this.f1925r.mo820k();
        int iMo816g = this.f1925r.mo816g();
        View view = null;
        for (int iM1367v = m1367v() - 1; iM1367v >= 0; iM1367v--) {
            View viewM1365u = m1365u(iM1367v);
            int iMo814e = this.f1925r.mo814e(viewM1365u);
            int iMo811b = this.f1925r.mo811b(viewM1365u);
            if (iMo811b > iMo820k && iMo814e < iMo816g) {
                if (iMo811b <= iMo816g || !z6) {
                    return viewM1365u;
                }
                if (view == null) {
                    view = viewM1365u;
                }
            }
        }
        return view;
    }

    /* renamed from: E0 */
    public final View m1199E0(boolean z6) {
        int iMo820k = this.f1925r.mo820k();
        int iMo816g = this.f1925r.mo816g();
        int iM1367v = m1367v();
        View view = null;
        for (int i7 = 0; i7 < iM1367v; i7++) {
            View viewM1365u = m1365u(i7);
            int iMo814e = this.f1925r.mo814e(viewM1365u);
            if (this.f1925r.mo811b(viewM1365u) > iMo820k && iMo814e < iMo816g) {
                if (iMo814e >= iMo820k || !z6) {
                    return viewM1365u;
                }
                if (view == null) {
                    view = viewM1365u;
                }
            }
        }
        return view;
    }

    /* renamed from: F0 */
    public final void m1200F0(C0398v0 c0398v0, C0345b1 c0345b1, boolean z6) {
        int iMo816g;
        int iM1204J0 = m1204J0(Integer.MIN_VALUE);
        if (iM1204J0 != Integer.MIN_VALUE && (iMo816g = this.f1925r.mo816g() - iM1204J0) > 0) {
            int i7 = iMo816g - (-m1219W0(-iMo816g, c0398v0, c0345b1));
            if (!z6 || i7 <= 0) {
                return;
            }
            this.f1925r.mo824o(i7);
        }
    }

    /* renamed from: G0 */
    public final void m1201G0(C0398v0 c0398v0, C0345b1 c0345b1, boolean z6) {
        int iMo820k;
        int iM1205K0 = m1205K0(Integer.MAX_VALUE);
        if (iM1205K0 != Integer.MAX_VALUE && (iMo820k = iM1205K0 - this.f1925r.mo820k()) > 0) {
            int iM1219W0 = iMo820k - m1219W0(iMo820k, c0398v0, c0345b1);
            if (!z6 || iM1219W0 <= 0) {
                return;
            }
            this.f1925r.mo824o(-iM1219W0);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: H */
    public final int mo1058H(C0398v0 c0398v0, C0345b1 c0345b1) {
        return this.f1927t == 0 ? this.f1923p : super.mo1058H(c0398v0, c0345b1);
    }

    /* renamed from: H0 */
    public final int m1202H0() {
        if (m1367v() == 0) {
            return 0;
        }
        return AbstractC0386p0.m1337F(m1365u(0));
    }

    /* renamed from: I0 */
    public final int m1203I0() {
        int iM1367v = m1367v();
        if (iM1367v == 0) {
            return 0;
        }
        return AbstractC0386p0.m1337F(m1365u(iM1367v - 1));
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: J */
    public final boolean mo1102J() {
        return this.f1914C != 0;
    }

    /* renamed from: J0 */
    public final int m1204J0(int i7) {
        int iM1322g = this.f1924q[0].m1322g(i7);
        for (int i8 = 1; i8 < this.f1923p; i8++) {
            int iM1322g2 = this.f1924q[i8].m1322g(i7);
            if (iM1322g2 > iM1322g) {
                iM1322g = iM1322g2;
            }
        }
        return iM1322g;
    }

    /* renamed from: K0 */
    public final int m1205K0(int i7) {
        int iM1324i = this.f1924q[0].m1324i(i7);
        for (int i8 = 1; i8 < this.f1923p; i8++) {
            int iM1324i2 = this.f1924q[i8].m1324i(i7);
            if (iM1324i2 < iM1324i) {
                iM1324i = iM1324i2;
            }
        }
        return iM1324i;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: L0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1206L0(int r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m1206L0(int, int, int):void");
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: M */
    public final void mo1207M(int i7) {
        super.mo1207M(i7);
        for (int i8 = 0; i8 < this.f1923p; i8++) {
            C0378m1 c0378m1 = this.f1924q[i8];
            int i9 = c0378m1.f2064b;
            if (i9 != Integer.MIN_VALUE) {
                c0378m1.f2064b = i9 + i7;
            }
            int i10 = c0378m1.f2065c;
            if (i10 != Integer.MIN_VALUE) {
                c0378m1.f2065c = i10 + i7;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x002c A[SYNTHETIC] */
    /* renamed from: M0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View m1208M0() {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m1208M0():android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: N */
    public final void mo1209N(int i7) {
        super.mo1209N(i7);
        for (int i8 = 0; i8 < this.f1923p; i8++) {
            C0378m1 c0378m1 = this.f1924q[i8];
            int i9 = c0378m1.f2064b;
            if (i9 != Integer.MIN_VALUE) {
                c0378m1.f2064b = i9 + i7;
            }
            int i10 = c0378m1.f2065c;
            if (i10 != Integer.MIN_VALUE) {
                c0378m1.f2065c = i10 + i7;
            }
        }
    }

    /* renamed from: N0 */
    public final boolean m1210N0() {
        return m1343A() == 1;
    }

    /* renamed from: O0 */
    public final void m1211O0(View view, int i7, int i8) {
        RecyclerView recyclerView = this.f2118b;
        Rect rect = this.f1918G;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.m1152K(view));
        }
        C0369j1 c0369j1 = (C0369j1) view.getLayoutParams();
        int iM1194a1 = m1194a1(i7, ((ViewGroup.MarginLayoutParams) c0369j1).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) c0369j1).rightMargin + rect.right);
        int iM1194a12 = m1194a1(i8, ((ViewGroup.MarginLayoutParams) c0369j1).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) c0369j1).bottomMargin + rect.bottom);
        if (m1366u0(view, iM1194a1, iM1194a12, c0369j1)) {
            view.measure(iM1194a1, iM1194a12);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: P */
    public final void mo1108P(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f2118b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.f1922K);
        }
        for (int i7 = 0; i7 < this.f1923p; i7++) {
            this.f1924q[i7].m1317b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0421  */
    /* renamed from: P0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1212P0(androidx.recyclerview.widget.C0398v0 r17, androidx.recyclerview.widget.C0345b1 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.m1212P0(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.b1, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0053  */
    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View mo1060Q(android.view.View r9, int r10, androidx.recyclerview.widget.C0398v0 r11, androidx.recyclerview.widget.C0345b1 r12) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.mo1060Q(android.view.View, int, androidx.recyclerview.widget.v0, androidx.recyclerview.widget.b1):android.view.View");
    }

    /* renamed from: Q0 */
    public final boolean m1213Q0(int i7) {
        if (this.f1927t == 0) {
            return (i7 == -1) != this.f1931x;
        }
        return ((i7 == -1) == this.f1931x) == m1210N0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: R */
    public final void mo1111R(AccessibilityEvent accessibilityEvent) {
        super.mo1111R(accessibilityEvent);
        if (m1367v() > 0) {
            View viewM1199E0 = m1199E0(false);
            View viewM1198D0 = m1198D0(false);
            if (viewM1199E0 == null || viewM1198D0 == null) {
                return;
            }
            int iM1337F = AbstractC0386p0.m1337F(viewM1199E0);
            int iM1337F2 = AbstractC0386p0.m1337F(viewM1198D0);
            if (iM1337F < iM1337F2) {
                accessibilityEvent.setFromIndex(iM1337F);
                accessibilityEvent.setToIndex(iM1337F2);
            } else {
                accessibilityEvent.setFromIndex(iM1337F2);
                accessibilityEvent.setToIndex(iM1337F);
            }
        }
    }

    /* renamed from: R0 */
    public final void m1214R0(int i7, C0345b1 c0345b1) {
        int iM1202H0;
        int i8;
        if (i7 > 0) {
            iM1202H0 = m1203I0();
            i8 = 1;
        } else {
            iM1202H0 = m1202H0();
            i8 = -1;
        }
        C0393t c0393t = this.f1929v;
        c0393t.f2149a = true;
        m1221Y0(iM1202H0, c0345b1);
        m1220X0(i8);
        c0393t.f2151c = iM1202H0 + c0393t.f2152d;
        c0393t.f2150b = Math.abs(i7);
    }

    /* renamed from: S0 */
    public final void m1215S0(C0398v0 c0398v0, C0393t c0393t) {
        if (!c0393t.f2149a || c0393t.f2157i) {
            return;
        }
        if (c0393t.f2150b == 0) {
            if (c0393t.f2153e == -1) {
                m1216T0(c0398v0, c0393t.f2155g);
                return;
            } else {
                m1217U0(c0398v0, c0393t.f2154f);
                return;
            }
        }
        int i7 = 1;
        if (c0393t.f2153e == -1) {
            int i8 = c0393t.f2154f;
            int iM1324i = this.f1924q[0].m1324i(i8);
            while (i7 < this.f1923p) {
                int iM1324i2 = this.f1924q[i7].m1324i(i8);
                if (iM1324i2 > iM1324i) {
                    iM1324i = iM1324i2;
                }
                i7++;
            }
            int i9 = i8 - iM1324i;
            m1216T0(c0398v0, i9 < 0 ? c0393t.f2155g : c0393t.f2155g - Math.min(i9, c0393t.f2150b));
            return;
        }
        int i10 = c0393t.f2155g;
        int iM1322g = this.f1924q[0].m1322g(i10);
        while (i7 < this.f1923p) {
            int iM1322g2 = this.f1924q[i7].m1322g(i10);
            if (iM1322g2 < iM1322g) {
                iM1322g = iM1322g2;
            }
            i7++;
        }
        int i11 = iM1322g - c0393t.f2155g;
        m1217U0(c0398v0, i11 < 0 ? c0393t.f2154f : Math.min(i11, c0393t.f2150b) + c0393t.f2154f);
    }

    /* renamed from: T0 */
    public final void m1216T0(C0398v0 c0398v0, int i7) {
        for (int iM1367v = m1367v() - 1; iM1367v >= 0; iM1367v--) {
            View viewM1365u = m1365u(iM1367v);
            if (this.f1925r.mo814e(viewM1365u) < i7 || this.f1925r.mo823n(viewM1365u) < i7) {
                return;
            }
            C0369j1 c0369j1 = (C0369j1) viewM1365u.getLayoutParams();
            c0369j1.getClass();
            if (((ArrayList) c0369j1.f2034e.f2068f).size() == 1) {
                return;
            }
            C0378m1 c0378m1 = c0369j1.f2034e;
            ArrayList arrayList = (ArrayList) c0378m1.f2068f;
            int size = arrayList.size();
            View view = (View) arrayList.remove(size - 1);
            C0369j1 c0369j12 = (C0369j1) view.getLayoutParams();
            c0369j12.f2034e = null;
            if (c0369j12.f2137a.isRemoved() || c0369j12.f2137a.isUpdated()) {
                c0378m1.f2066d -= ((StaggeredGridLayoutManager) c0378m1.f2069g).f1925r.mo812c(view);
            }
            if (size == 1) {
                c0378m1.f2064b = Integer.MIN_VALUE;
            }
            c0378m1.f2065c = Integer.MIN_VALUE;
            m1356i0(viewM1365u, c0398v0);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: U */
    public final void mo1061U(C0398v0 c0398v0, C0345b1 c0345b1, View view, C1994n c1994n) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0369j1)) {
            m1351T(view, c1994n);
            return;
        }
        C0369j1 c0369j1 = (C0369j1) layoutParams;
        if (this.f1927t == 0) {
            C0378m1 c0378m1 = c0369j1.f2034e;
            c1994n.m4542k(C1993m.m4531a(c0378m1 != null ? c0378m1.f2067e : -1, 1, -1, -1, false, false));
        } else {
            C0378m1 c0378m12 = c0369j1.f2034e;
            c1994n.m4542k(C1993m.m4531a(-1, -1, c0378m12 != null ? c0378m12.f2067e : -1, 1, false, false));
        }
    }

    /* renamed from: U0 */
    public final void m1217U0(C0398v0 c0398v0, int i7) {
        while (m1367v() > 0) {
            View viewM1365u = m1365u(0);
            if (this.f1925r.mo811b(viewM1365u) > i7 || this.f1925r.mo822m(viewM1365u) > i7) {
                return;
            }
            C0369j1 c0369j1 = (C0369j1) viewM1365u.getLayoutParams();
            c0369j1.getClass();
            if (((ArrayList) c0369j1.f2034e.f2068f).size() == 1) {
                return;
            }
            C0378m1 c0378m1 = c0369j1.f2034e;
            ArrayList arrayList = (ArrayList) c0378m1.f2068f;
            View view = (View) arrayList.remove(0);
            C0369j1 c0369j12 = (C0369j1) view.getLayoutParams();
            c0369j12.f2034e = null;
            if (arrayList.size() == 0) {
                c0378m1.f2065c = Integer.MIN_VALUE;
            }
            if (c0369j12.f2137a.isRemoved() || c0369j12.f2137a.isUpdated()) {
                c0378m1.f2066d -= ((StaggeredGridLayoutManager) c0378m1.f2069g).f1925r.mo812c(view);
            }
            c0378m1.f2064b = Integer.MIN_VALUE;
            m1356i0(viewM1365u, c0398v0);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: V */
    public final void mo1063V(int i7, int i8) {
        m1206L0(i7, i8, 1);
    }

    /* renamed from: V0 */
    public final void m1218V0() {
        if (this.f1927t == 1 || !m1210N0()) {
            this.f1931x = this.f1930w;
        } else {
            this.f1931x = !this.f1930w;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: W */
    public final void mo1065W() {
        C0170o2 c0170o2 = this.f1913B;
        int[] iArr = (int[]) c0170o2.f862d;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        c0170o2.f863e = null;
        m1359l0();
    }

    /* renamed from: W0 */
    public final int m1219W0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (m1367v() == 0 || i7 == 0) {
            return 0;
        }
        m1214R0(i7, c0345b1);
        C0393t c0393t = this.f1929v;
        int iM1197C0 = m1197C0(c0398v0, c0393t, c0345b1);
        if (c0393t.f2150b >= iM1197C0) {
            i7 = i7 < 0 ? -iM1197C0 : iM1197C0;
        }
        this.f1925r.mo824o(-i7);
        this.f1915D = this.f1931x;
        c0393t.f2150b = 0;
        m1215S0(c0398v0, c0393t);
        return i7;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: X */
    public final void mo1066X(int i7, int i8) {
        m1206L0(i7, i8, 8);
    }

    /* renamed from: X0 */
    public final void m1220X0(int i7) {
        C0393t c0393t = this.f1929v;
        c0393t.f2153e = i7;
        c0393t.f2152d = this.f1931x != (i7 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Y */
    public final void mo1067Y(int i7, int i8) {
        m1206L0(i7, i8, 2);
    }

    /* renamed from: Y0 */
    public final void m1221Y0(int i7, C0345b1 c0345b1) {
        int iMo821l;
        int iMo821l2;
        int i8;
        C0393t c0393t = this.f1929v;
        boolean z6 = false;
        c0393t.f2150b = 0;
        c0393t.f2151c = i7;
        C0403y c0403y = this.f2121e;
        if (c0403y == null || !c0403y.f2201e || (i8 = c0345b1.f1950a) == -1) {
            iMo821l = 0;
            iMo821l2 = 0;
        } else {
            if (this.f1931x == (i8 < i7)) {
                iMo821l = this.f1925r.mo821l();
                iMo821l2 = 0;
            } else {
                iMo821l2 = this.f1925r.mo821l();
                iMo821l = 0;
            }
        }
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView == null || !recyclerView.f1879i) {
            c0393t.f2155g = this.f1925r.mo815f() + iMo821l;
            c0393t.f2154f = -iMo821l2;
        } else {
            c0393t.f2154f = this.f1925r.mo820k() - iMo821l2;
            c0393t.f2155g = this.f1925r.mo816g() + iMo821l;
        }
        c0393t.f2156h = false;
        c0393t.f2149a = true;
        if (this.f1925r.mo818i() == 0 && this.f1925r.mo815f() == 0) {
            z6 = true;
        }
        c0393t.f2157i = z6;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Z */
    public final void mo1068Z(int i7, int i8) {
        m1206L0(i7, i8, 4);
    }

    /* renamed from: Z0 */
    public final void m1222Z0(C0378m1 c0378m1, int i7, int i8) {
        int i9 = c0378m1.f2066d;
        int i10 = c0378m1.f2067e;
        if (i7 != -1) {
            int i11 = c0378m1.f2065c;
            if (i11 == Integer.MIN_VALUE) {
                c0378m1.m1316a();
                i11 = c0378m1.f2065c;
            }
            if (i11 - i9 >= i8) {
                this.f1932y.set(i10, false);
                return;
            }
            return;
        }
        int i12 = c0378m1.f2064b;
        if (i12 == Integer.MIN_VALUE) {
            View view = (View) ((ArrayList) c0378m1.f2068f).get(0);
            C0369j1 c0369j1 = (C0369j1) view.getLayoutParams();
            c0378m1.f2064b = ((StaggeredGridLayoutManager) c0378m1.f2069g).f1925r.mo814e(view);
            c0369j1.getClass();
            i12 = c0378m1.f2064b;
        }
        if (i12 + i9 <= i8) {
            this.f1932y.set(i10, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    @Override // androidx.recyclerview.widget.InterfaceC0342a1
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.PointF mo1119a(int r4) {
        /*
            r3 = this;
            int r0 = r3.m1367v()
            r1 = -1
            r2 = 1
            if (r0 != 0) goto Le
            boolean r4 = r3.f1931x
            if (r4 == 0) goto L1b
        Lc:
            r1 = r2
            goto L1b
        Le:
            int r0 = r3.m1202H0()
            if (r4 >= r0) goto L16
            r4 = r2
            goto L17
        L16:
            r4 = 0
        L17:
            boolean r0 = r3.f1931x
            if (r4 == r0) goto Lc
        L1b:
            android.graphics.PointF r4 = new android.graphics.PointF
            r4.<init>()
            if (r1 != 0) goto L24
            r4 = 0
            return r4
        L24:
            int r0 = r3.f1927t
            r2 = 0
            if (r0 != 0) goto L2f
            float r0 = (float) r1
            r4.x = r0
            r4.y = r2
            return r4
        L2f:
            r4.x = r2
            float r0 = (float) r1
            r4.y = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.mo1119a(int):android.graphics.PointF");
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: a0 */
    public final void mo1069a0(C0398v0 c0398v0, C0345b1 c0345b1) {
        m1212P0(c0398v0, c0345b1, true);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: b0 */
    public final void mo1070b0(C0345b1 c0345b1) {
        this.f1933z = -1;
        this.f1912A = Integer.MIN_VALUE;
        this.f1917F = null;
        this.f1919H.m1300a();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: c */
    public final void mo1121c(String str) {
        if (this.f1917F == null) {
            super.mo1121c(str);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: c0 */
    public final void mo1122c0(Parcelable parcelable) {
        if (parcelable instanceof C0375l1) {
            this.f1917F = (C0375l1) parcelable;
            m1359l0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: d */
    public final boolean mo1124d() {
        return this.f1927t == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: d0 */
    public final Parcelable mo1125d0() {
        int iM1324i;
        int iMo820k;
        int[] iArr;
        C0375l1 c0375l1 = this.f1917F;
        if (c0375l1 != null) {
            C0375l1 c0375l12 = new C0375l1();
            c0375l12.f2052e = c0375l1.f2052e;
            c0375l12.f2050c = c0375l1.f2050c;
            c0375l12.f2051d = c0375l1.f2051d;
            c0375l12.f2053f = c0375l1.f2053f;
            c0375l12.f2054g = c0375l1.f2054g;
            c0375l12.f2055h = c0375l1.f2055h;
            c0375l12.f2057j = c0375l1.f2057j;
            c0375l12.f2058k = c0375l1.f2058k;
            c0375l12.f2059l = c0375l1.f2059l;
            c0375l12.f2056i = c0375l1.f2056i;
            return c0375l12;
        }
        C0375l1 c0375l13 = new C0375l1();
        c0375l13.f2057j = this.f1930w;
        c0375l13.f2058k = this.f1915D;
        c0375l13.f2059l = this.f1916E;
        C0170o2 c0170o2 = this.f1913B;
        if (c0170o2 == null || (iArr = (int[]) c0170o2.f862d) == null) {
            c0375l13.f2054g = 0;
        } else {
            c0375l13.f2055h = iArr;
            c0375l13.f2054g = iArr.length;
            c0375l13.f2056i = (ArrayList) c0170o2.f863e;
        }
        if (m1367v() <= 0) {
            c0375l13.f2050c = -1;
            c0375l13.f2051d = -1;
            c0375l13.f2052e = 0;
            return c0375l13;
        }
        c0375l13.f2050c = this.f1915D ? m1203I0() : m1202H0();
        View viewM1198D0 = this.f1931x ? m1198D0(true) : m1199E0(true);
        c0375l13.f2051d = viewM1198D0 != null ? AbstractC0386p0.m1337F(viewM1198D0) : -1;
        int i7 = this.f1923p;
        c0375l13.f2052e = i7;
        c0375l13.f2053f = new int[i7];
        for (int i8 = 0; i8 < this.f1923p; i8++) {
            if (this.f1915D) {
                iM1324i = this.f1924q[i8].m1322g(Integer.MIN_VALUE);
                if (iM1324i != Integer.MIN_VALUE) {
                    iMo820k = this.f1925r.mo816g();
                    iM1324i -= iMo820k;
                }
            } else {
                iM1324i = this.f1924q[i8].m1324i(Integer.MIN_VALUE);
                if (iM1324i != Integer.MIN_VALUE) {
                    iMo820k = this.f1925r.mo820k();
                    iM1324i -= iMo820k;
                }
            }
            c0375l13.f2053f[i8] = iM1324i;
        }
        return c0375l13;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: e */
    public final boolean mo1127e() {
        return this.f1927t == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: e0 */
    public final void mo1223e0(int i7) {
        if (i7 == 0) {
            m1195A0();
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: f */
    public final boolean mo1072f(C0388q0 c0388q0) {
        return c0388q0 instanceof C0369j1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: h */
    public final void mo1129h(int i7, int i8, C0345b1 c0345b1, C0023w c0023w) {
        C0393t c0393t;
        int iM1322g;
        int iM1324i;
        if (this.f1927t != 0) {
            i7 = i8;
        }
        if (m1367v() == 0 || i7 == 0) {
            return;
        }
        m1214R0(i7, c0345b1);
        int[] iArr = this.f1921J;
        if (iArr == null || iArr.length < this.f1923p) {
            this.f1921J = new int[this.f1923p];
        }
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int i11 = this.f1923p;
            c0393t = this.f1929v;
            if (i9 >= i11) {
                break;
            }
            if (c0393t.f2152d == -1) {
                iM1322g = c0393t.f2154f;
                iM1324i = this.f1924q[i9].m1324i(iM1322g);
            } else {
                iM1322g = this.f1924q[i9].m1322g(c0393t.f2155g);
                iM1324i = c0393t.f2155g;
            }
            int i12 = iM1322g - iM1324i;
            if (i12 >= 0) {
                this.f1921J[i10] = i12;
                i10++;
            }
            i9++;
        }
        Arrays.sort(this.f1921J, 0, i10);
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = c0393t.f2151c;
            if (i14 < 0 || i14 >= c0345b1.m1260b()) {
                return;
            }
            c0023w.m99a(c0393t.f2151c, this.f1921J[i13]);
            c0393t.f2151c += c0393t.f2152d;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: j */
    public final int mo1131j(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        boolean z6 = !this.f1920I;
        return AbstractC0000a.m34s(c0345b1, this.f1925r, m1199E0(z6), m1198D0(z6), this, this.f1920I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: k */
    public final int mo1078k(C0345b1 c0345b1) {
        return m1196B0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: l */
    public final int mo1080l(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        boolean z6 = !this.f1920I;
        return AbstractC0000a.m38u(c0345b1, this.f1925r, m1199E0(z6), m1198D0(z6), this, this.f1920I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m */
    public final int mo1132m(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        boolean z6 = !this.f1920I;
        return AbstractC0000a.m34s(c0345b1, this.f1925r, m1199E0(z6), m1198D0(z6), this, this.f1920I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m0 */
    public final int mo1082m0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        return m1219W0(i7, c0398v0, c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n */
    public final int mo1084n(C0345b1 c0345b1) {
        return m1196B0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n0 */
    public final void mo1133n0(int i7) {
        C0375l1 c0375l1 = this.f1917F;
        if (c0375l1 != null && c0375l1.f2050c != i7) {
            c0375l1.f2053f = null;
            c0375l1.f2052e = 0;
            c0375l1.f2050c = -1;
            c0375l1.f2051d = -1;
        }
        this.f1933z = i7;
        this.f1912A = Integer.MIN_VALUE;
        m1359l0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o */
    public final int mo1086o(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            return 0;
        }
        boolean z6 = !this.f1920I;
        return AbstractC0000a.m38u(c0345b1, this.f1925r, m1199E0(z6), m1198D0(z6), this, this.f1920I);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o0 */
    public final int mo1087o0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        return m1219W0(i7, c0398v0, c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: r */
    public final C0388q0 mo1088r() {
        return this.f1927t == 0 ? new C0369j1(-2, -1) : new C0369j1(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: r0 */
    public final void mo1089r0(Rect rect, int i7, int i8) {
        int iM1341g;
        int iM1341g2;
        int iM1346D = m1346D() + m1345C();
        int iM1344B = m1344B() + m1347E();
        int i9 = this.f1927t;
        int i10 = this.f1923p;
        if (i9 == 1) {
            int iHeight = rect.height() + iM1344B;
            RecyclerView recyclerView = this.f2118b;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            iM1341g2 = AbstractC0386p0.m1341g(i8, iHeight, AbstractC1889h0.m4273d(recyclerView));
            iM1341g = AbstractC0386p0.m1341g(i7, (this.f1928u * i10) + iM1346D, AbstractC1889h0.m4274e(this.f2118b));
        } else {
            int iWidth = rect.width() + iM1346D;
            RecyclerView recyclerView2 = this.f2118b;
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            iM1341g = AbstractC0386p0.m1341g(i7, iWidth, AbstractC1889h0.m4274e(recyclerView2));
            iM1341g2 = AbstractC0386p0.m1341g(i8, (this.f1928u * i10) + iM1344B, AbstractC1889h0.m4273d(this.f2118b));
        }
        this.f2118b.setMeasuredDimension(iM1341g, iM1341g2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: s */
    public final C0388q0 mo1090s(Context context, AttributeSet attributeSet) {
        return new C0369j1(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: t */
    public final C0388q0 mo1091t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0369j1((ViewGroup.MarginLayoutParams) layoutParams) : new C0369j1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: x */
    public final int mo1092x(C0398v0 c0398v0, C0345b1 c0345b1) {
        return this.f1927t == 1 ? this.f1923p : super.mo1092x(c0398v0, c0345b1);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: x0 */
    public final void mo1136x0(RecyclerView recyclerView, int i7) {
        C0403y c0403y = new C0403y(recyclerView.getContext());
        c0403y.f2197a = i7;
        m1370y0(c0403y);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: z0 */
    public final boolean mo1093z0() {
        return this.f1917F == null;
    }
}

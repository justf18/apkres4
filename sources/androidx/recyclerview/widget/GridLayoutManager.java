package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.C0170o2;
import java.util.Arrays;
import java.util.WeakHashMap;
import p001a0.C0023w;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;
import p158u2.C1993m;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: E */
    public boolean f1816E;

    /* renamed from: F */
    public int f1817F;

    /* renamed from: G */
    public int[] f1818G;

    /* renamed from: H */
    public View[] f1819H;

    /* renamed from: I */
    public final SparseIntArray f1820I;

    /* renamed from: J */
    public final SparseIntArray f1821J;

    /* renamed from: K */
    public final C0170o2 f1822K;

    /* renamed from: L */
    public final Rect f1823L;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f1816E = false;
        this.f1817F = -1;
        this.f1820I = new SparseIntArray();
        this.f1821J = new SparseIntArray();
        this.f1822K = new C0170o2(4);
        this.f1823L = new Rect();
        m1083m1(AbstractC0386p0.m1338G(context, attributeSet, i7, i8).f2109b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: B0 */
    public final void mo1057B0(C0345b1 c0345b1, C0399w c0399w, C0023w c0023w) {
        int i7;
        int i8 = this.f1817F;
        for (int i9 = 0; i9 < this.f1817F && (i7 = c0399w.f2184d) >= 0 && i7 < c0345b1.m1260b() && i8 > 0; i9++) {
            c0023w.m99a(c0399w.f2184d, Math.max(0, c0399w.f2187g));
            this.f1822K.getClass();
            i8--;
            c0399w.f2184d += c0399w.f2185e;
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: H */
    public final int mo1058H(C0398v0 c0398v0, C0345b1 c0345b1) {
        if (this.f1828p == 0) {
            return this.f1817F;
        }
        if (c0345b1.m1260b() < 1) {
            return 0;
        }
        return m1076i1(c0345b1.m1260b() - 1, c0398v0, c0345b1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: O0 */
    public final View mo1059O0(C0398v0 c0398v0, C0345b1 c0345b1, int i7, int i8, int i9) {
        m1099G0();
        int iMo820k = this.f1830r.mo820k();
        int iMo816g = this.f1830r.mo816g();
        int i10 = i8 > i7 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i7 != i8) {
            View viewM1365u = m1365u(i7);
            int iM1337F = AbstractC0386p0.m1337F(viewM1365u);
            if (iM1337F >= 0 && iM1337F < i9 && m1077j1(iM1337F, c0398v0, c0345b1) == 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e2, code lost:
    
        if (r13 == (r2 > r15)) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0142, code lost:
    
        if (r16 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0144, code lost:
    
        return r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0145, code lost:
    
        return r17;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View mo1060Q(android.view.View r23, int r24, androidx.recyclerview.widget.C0398v0 r25, androidx.recyclerview.widget.C0345b1 r26) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.mo1060Q(android.view.View, int, androidx.recyclerview.widget.v0, androidx.recyclerview.widget.b1):android.view.View");
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: U */
    public final void mo1061U(C0398v0 c0398v0, C0345b1 c0345b1, View view, C1994n c1994n) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0391s)) {
            m1351T(view, c1994n);
            return;
        }
        C0391s c0391s = (C0391s) layoutParams;
        int iM1076i1 = m1076i1(c0391s.f2137a.getLayoutPosition(), c0398v0, c0345b1);
        if (this.f1828p == 0) {
            c1994n.m4542k(C1993m.m4531a(c0391s.f2147e, c0391s.f2148f, iM1076i1, 1, false, false));
        } else {
            c1994n.m4542k(C1993m.m4531a(iM1076i1, 1, c0391s.f2147e, c0391s.f2148f, false, false));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v35 */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: U0 */
    public final void mo1062U0(C0398v0 c0398v0, C0345b1 c0345b1, C0399w c0399w, C0397v c0397v) {
        int i7;
        int i8;
        int i9;
        int iMo813d;
        int iMo813d2;
        int iM1345C;
        int i10;
        int iM1342w;
        int iM1342w2;
        ?? r12;
        int i11;
        View viewM1392b;
        int iMo819j = this.f1830r.mo819j();
        boolean z6 = iMo819j != 1073741824;
        int i12 = m1367v() > 0 ? this.f1818G[this.f1817F] : 0;
        if (z6) {
            m1085n1();
        }
        boolean z7 = c0399w.f2185e == 1;
        int iM1077j1 = this.f1817F;
        if (!z7) {
            iM1077j1 = m1077j1(c0399w.f2184d, c0398v0, c0345b1) + m1079k1(c0399w.f2184d, c0398v0, c0345b1);
        }
        int i13 = 0;
        while (i13 < this.f1817F && (i11 = c0399w.f2184d) >= 0 && i11 < c0345b1.m1260b() && iM1077j1 > 0) {
            int i14 = c0399w.f2184d;
            int iM1079k1 = m1079k1(i14, c0398v0, c0345b1);
            if (iM1079k1 > this.f1817F) {
                throw new IllegalArgumentException("Item at position " + i14 + " requires " + iM1079k1 + " spans but GridLayoutManager has only " + this.f1817F + " spans.");
            }
            iM1077j1 -= iM1079k1;
            if (iM1077j1 < 0 || (viewM1392b = c0399w.m1392b(c0398v0)) == null) {
                break;
            }
            this.f1819H[i13] = viewM1392b;
            i13++;
        }
        if (i13 == 0) {
            c0397v.f2170b = true;
            return;
        }
        if (z7) {
            i9 = 1;
            i8 = i13;
            i7 = 0;
        } else {
            i7 = i13 - 1;
            i8 = -1;
            i9 = -1;
        }
        int i15 = 0;
        while (i7 != i8) {
            View view = this.f1819H[i7];
            C0391s c0391s = (C0391s) view.getLayoutParams();
            int iM1079k12 = m1079k1(AbstractC0386p0.m1337F(view), c0398v0, c0345b1);
            c0391s.f2148f = iM1079k12;
            c0391s.f2147e = i15;
            i15 += iM1079k12;
            i7 += i9;
        }
        float f7 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i13; i17++) {
            View view2 = this.f1819H[i17];
            if (c0399w.f2191k != null) {
                r12 = 0;
                r12 = 0;
                if (z7) {
                    m1352b(view2, -1, true);
                } else {
                    m1352b(view2, 0, true);
                }
            } else if (z7) {
                r12 = 0;
                m1352b(view2, -1, false);
            } else {
                r12 = 0;
                m1352b(view2, 0, false);
            }
            RecyclerView recyclerView = this.f2118b;
            Rect rect = this.f1823L;
            if (recyclerView == null) {
                rect.set(r12, r12, r12, r12);
            } else {
                rect.set(recyclerView.m1152K(view2));
            }
            m1081l1(view2, iMo819j, r12);
            int iMo812c = this.f1830r.mo812c(view2);
            if (iMo812c > i16) {
                i16 = iMo812c;
            }
            float fMo813d = (this.f1830r.mo813d(view2) * 1.0f) / ((C0391s) view2.getLayoutParams()).f2148f;
            if (fMo813d > f7) {
                f7 = fMo813d;
            }
        }
        if (z6) {
            m1073f1(Math.max(Math.round(f7 * this.f1817F), i12));
            i16 = 0;
            for (int i18 = 0; i18 < i13; i18++) {
                View view3 = this.f1819H[i18];
                m1081l1(view3, 1073741824, true);
                int iMo812c2 = this.f1830r.mo812c(view3);
                if (iMo812c2 > i16) {
                    i16 = iMo812c2;
                }
            }
        }
        for (int i19 = 0; i19 < i13; i19++) {
            View view4 = this.f1819H[i19];
            if (this.f1830r.mo812c(view4) != i16) {
                C0391s c0391s2 = (C0391s) view4.getLayoutParams();
                Rect rect2 = c0391s2.f2138b;
                int i20 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0391s2).topMargin + ((ViewGroup.MarginLayoutParams) c0391s2).bottomMargin;
                int i21 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) c0391s2).leftMargin + ((ViewGroup.MarginLayoutParams) c0391s2).rightMargin;
                int iM1075h1 = m1075h1(c0391s2.f2147e, c0391s2.f2148f);
                if (this.f1828p == 1) {
                    iM1342w2 = AbstractC0386p0.m1342w(iM1075h1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) c0391s2).width, false);
                    iM1342w = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iM1342w = AbstractC0386p0.m1342w(iM1075h1, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c0391s2).height, false);
                    iM1342w2 = iMakeMeasureSpec;
                }
                if (m1368w0(view4, iM1342w2, iM1342w, (C0388q0) view4.getLayoutParams())) {
                    view4.measure(iM1342w2, iM1342w);
                }
            }
        }
        c0397v.f2169a = i16;
        if (this.f1828p == 1) {
            if (c0399w.f2186f == -1) {
                int i22 = c0399w.f2182b;
                i10 = i22 - i16;
                iMo813d2 = i22;
            } else {
                i10 = c0399w.f2182b;
                iMo813d2 = i10 + i16;
            }
            iM1345C = 0;
            iMo813d = 0;
        } else {
            if (c0399w.f2186f == -1) {
                int i23 = c0399w.f2182b;
                iM1345C = i23 - i16;
                iMo813d2 = 0;
                iMo813d = i23;
            } else {
                int i24 = c0399w.f2182b;
                iMo813d = i24 + i16;
                iMo813d2 = 0;
                iM1345C = i24;
            }
            i10 = iMo813d2;
        }
        for (int i25 = 0; i25 < i13; i25++) {
            View view5 = this.f1819H[i25];
            C0391s c0391s3 = (C0391s) view5.getLayoutParams();
            if (this.f1828p != 1) {
                int iM1347E = m1347E() + this.f1818G[c0391s3.f2147e];
                i10 = iM1347E;
                iMo813d2 = this.f1830r.mo813d(view5) + iM1347E;
            } else if (m1114T0()) {
                int iM1345C2 = m1345C() + this.f1818G[this.f1817F - c0391s3.f2147e];
                iMo813d = iM1345C2;
                iM1345C = iM1345C2 - this.f1830r.mo813d(view5);
            } else {
                iM1345C = m1345C() + this.f1818G[c0391s3.f2147e];
                iMo813d = this.f1830r.mo813d(view5) + iM1345C;
            }
            AbstractC0386p0.m1340L(view5, iM1345C, i10, iMo813d, iMo813d2);
            if (c0391s3.f2137a.isRemoved() || c0391s3.f2137a.isUpdated()) {
                c0397v.f2171c = true;
            }
            c0397v.f2172d = view5.hasFocusable() | c0397v.f2172d;
        }
        Arrays.fill(this.f1819H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: V */
    public final void mo1063V(int i7, int i8) {
        C0170o2 c0170o2 = this.f1822K;
        c0170o2.m580L();
        ((SparseIntArray) c0170o2.f863e).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: V0 */
    public final void mo1064V0(C0398v0 c0398v0, C0345b1 c0345b1, C0395u c0395u, int i7) {
        m1085n1();
        if (c0345b1.m1260b() > 0 && !c0345b1.f1956g) {
            boolean z6 = i7 == 1;
            int iM1077j1 = m1077j1(c0395u.f2163b, c0398v0, c0345b1);
            if (z6) {
                while (iM1077j1 > 0) {
                    int i8 = c0395u.f2163b;
                    if (i8 <= 0) {
                        break;
                    }
                    int i9 = i8 - 1;
                    c0395u.f2163b = i9;
                    iM1077j1 = m1077j1(i9, c0398v0, c0345b1);
                }
            } else {
                int iM1260b = c0345b1.m1260b() - 1;
                int i10 = c0395u.f2163b;
                while (i10 < iM1260b) {
                    int i11 = i10 + 1;
                    int iM1077j12 = m1077j1(i11, c0398v0, c0345b1);
                    if (iM1077j12 <= iM1077j1) {
                        break;
                    }
                    i10 = i11;
                    iM1077j1 = iM1077j12;
                }
                c0395u.f2163b = i10;
            }
        }
        m1074g1();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: W */
    public final void mo1065W() {
        C0170o2 c0170o2 = this.f1822K;
        c0170o2.m580L();
        ((SparseIntArray) c0170o2.f863e).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: X */
    public final void mo1066X(int i7, int i8) {
        C0170o2 c0170o2 = this.f1822K;
        c0170o2.m580L();
        ((SparseIntArray) c0170o2.f863e).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Y */
    public final void mo1067Y(int i7, int i8) {
        C0170o2 c0170o2 = this.f1822K;
        c0170o2.m580L();
        ((SparseIntArray) c0170o2.f863e).clear();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Z */
    public final void mo1068Z(int i7, int i8) {
        C0170o2 c0170o2 = this.f1822K;
        c0170o2.m580L();
        ((SparseIntArray) c0170o2.f863e).clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: a0 */
    public final void mo1069a0(C0398v0 c0398v0, C0345b1 c0345b1) {
        boolean z6 = c0345b1.f1956g;
        SparseIntArray sparseIntArray = this.f1821J;
        SparseIntArray sparseIntArray2 = this.f1820I;
        if (z6) {
            int iM1367v = m1367v();
            for (int i7 = 0; i7 < iM1367v; i7++) {
                C0391s c0391s = (C0391s) m1365u(i7).getLayoutParams();
                int layoutPosition = c0391s.f2137a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, c0391s.f2148f);
                sparseIntArray.put(layoutPosition, c0391s.f2147e);
            }
        }
        super.mo1069a0(c0398v0, c0345b1);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: b0 */
    public final void mo1070b0(C0345b1 c0345b1) {
        super.mo1070b0(c0345b1);
        this.f1816E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* renamed from: b1 */
    public final void mo1071b1(boolean z6) {
        if (z6) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo1071b1(false);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: f */
    public final boolean mo1072f(C0388q0 c0388q0) {
        return c0388q0 instanceof C0391s;
    }

    /* renamed from: f1 */
    public final void m1073f1(int i7) {
        int i8;
        int[] iArr = this.f1818G;
        int i9 = this.f1817F;
        if (iArr == null || iArr.length != i9 + 1 || iArr[iArr.length - 1] != i7) {
            iArr = new int[i9 + 1];
        }
        int i10 = 0;
        iArr[0] = 0;
        int i11 = i7 / i9;
        int i12 = i7 % i9;
        int i13 = 0;
        for (int i14 = 1; i14 <= i9; i14++) {
            i10 += i12;
            if (i10 <= 0 || i9 - i10 >= i12) {
                i8 = i11;
            } else {
                i8 = i11 + 1;
                i10 -= i9;
            }
            i13 += i8;
            iArr[i14] = i13;
        }
        this.f1818G = iArr;
    }

    /* renamed from: g1 */
    public final void m1074g1() {
        View[] viewArr = this.f1819H;
        if (viewArr == null || viewArr.length != this.f1817F) {
            this.f1819H = new View[this.f1817F];
        }
    }

    /* renamed from: h1 */
    public final int m1075h1(int i7, int i8) {
        if (this.f1828p != 1 || !m1114T0()) {
            int[] iArr = this.f1818G;
            return iArr[i8 + i7] - iArr[i7];
        }
        int[] iArr2 = this.f1818G;
        int i9 = this.f1817F;
        return iArr2[i9 - i7] - iArr2[(i9 - i7) - i8];
    }

    /* renamed from: i1 */
    public final int m1076i1(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        boolean z6 = c0345b1.f1956g;
        C0170o2 c0170o2 = this.f1822K;
        if (!z6) {
            int i8 = this.f1817F;
            c0170o2.getClass();
            return C0170o2.m568K(i7, i8);
        }
        int iM1381b = c0398v0.m1381b(i7);
        if (iM1381b == -1) {
            return 0;
        }
        int i9 = this.f1817F;
        c0170o2.getClass();
        return C0170o2.m568K(iM1381b, i9);
    }

    /* renamed from: j1 */
    public final int m1077j1(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        boolean z6 = c0345b1.f1956g;
        C0170o2 c0170o2 = this.f1822K;
        if (!z6) {
            int i8 = this.f1817F;
            c0170o2.getClass();
            return i7 % i8;
        }
        int i9 = this.f1821J.get(i7, -1);
        if (i9 != -1) {
            return i9;
        }
        int iM1381b = c0398v0.m1381b(i7);
        if (iM1381b == -1) {
            return 0;
        }
        int i10 = this.f1817F;
        c0170o2.getClass();
        return iM1381b % i10;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: k */
    public final int mo1078k(C0345b1 c0345b1) {
        return m1096D0(c0345b1);
    }

    /* renamed from: k1 */
    public final int m1079k1(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        boolean z6 = c0345b1.f1956g;
        C0170o2 c0170o2 = this.f1822K;
        if (!z6) {
            c0170o2.getClass();
            return 1;
        }
        int i8 = this.f1820I.get(i7, -1);
        if (i8 != -1) {
            return i8;
        }
        if (c0398v0.m1381b(i7) == -1) {
            return 1;
        }
        c0170o2.getClass();
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: l */
    public final int mo1080l(C0345b1 c0345b1) {
        return m1097E0(c0345b1);
    }

    /* renamed from: l1 */
    public final void m1081l1(View view, int i7, boolean z6) {
        int iM1342w;
        int iM1342w2;
        C0391s c0391s = (C0391s) view.getLayoutParams();
        Rect rect = c0391s.f2138b;
        int i8 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c0391s).topMargin + ((ViewGroup.MarginLayoutParams) c0391s).bottomMargin;
        int i9 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c0391s).leftMargin + ((ViewGroup.MarginLayoutParams) c0391s).rightMargin;
        int iM1075h1 = m1075h1(c0391s.f2147e, c0391s.f2148f);
        if (this.f1828p == 1) {
            iM1342w2 = AbstractC0386p0.m1342w(iM1075h1, i7, i9, ((ViewGroup.MarginLayoutParams) c0391s).width, false);
            iM1342w = AbstractC0386p0.m1342w(this.f1830r.mo821l(), this.f2129m, i8, ((ViewGroup.MarginLayoutParams) c0391s).height, true);
        } else {
            int iM1342w3 = AbstractC0386p0.m1342w(iM1075h1, i7, i8, ((ViewGroup.MarginLayoutParams) c0391s).height, false);
            int iM1342w4 = AbstractC0386p0.m1342w(this.f1830r.mo821l(), this.f2128l, i9, ((ViewGroup.MarginLayoutParams) c0391s).width, true);
            iM1342w = iM1342w3;
            iM1342w2 = iM1342w4;
        }
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        if (z6 ? m1368w0(view, iM1342w2, iM1342w, c0388q0) : m1366u0(view, iM1342w2, iM1342w, c0388q0)) {
            view.measure(iM1342w2, iM1342w);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m0 */
    public final int mo1082m0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        m1085n1();
        m1074g1();
        return super.mo1082m0(i7, c0398v0, c0345b1);
    }

    /* renamed from: m1 */
    public final void m1083m1(int i7) {
        if (i7 == this.f1817F) {
            return;
        }
        this.f1816E = true;
        if (i7 < 1) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Span count should be at least 1. Provided "));
        }
        this.f1817F = i7;
        this.f1822K.m580L();
        m1359l0();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n */
    public final int mo1084n(C0345b1 c0345b1) {
        return m1096D0(c0345b1);
    }

    /* renamed from: n1 */
    public final void m1085n1() {
        int iM1344B;
        int iM1347E;
        if (this.f1828p == 1) {
            iM1344B = this.f2130n - m1346D();
            iM1347E = m1345C();
        } else {
            iM1344B = this.f2131o - m1344B();
            iM1347E = m1347E();
        }
        m1073f1(iM1344B - iM1347E);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o */
    public final int mo1086o(C0345b1 c0345b1) {
        return m1097E0(c0345b1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o0 */
    public final int mo1087o0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        m1085n1();
        m1074g1();
        return super.mo1087o0(i7, c0398v0, c0345b1);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: r */
    public final C0388q0 mo1088r() {
        return this.f1828p == 0 ? new C0391s(-2, -1) : new C0391s(-1, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: r0 */
    public final void mo1089r0(Rect rect, int i7, int i8) {
        int iM1341g;
        int iM1341g2;
        if (this.f1818G == null) {
            super.mo1089r0(rect, i7, i8);
        }
        int iM1346D = m1346D() + m1345C();
        int iM1344B = m1344B() + m1347E();
        if (this.f1828p == 1) {
            int iHeight = rect.height() + iM1344B;
            RecyclerView recyclerView = this.f2118b;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            iM1341g2 = AbstractC0386p0.m1341g(i8, iHeight, AbstractC1889h0.m4273d(recyclerView));
            int[] iArr = this.f1818G;
            iM1341g = AbstractC0386p0.m1341g(i7, iArr[iArr.length - 1] + iM1346D, AbstractC1889h0.m4274e(this.f2118b));
        } else {
            int iWidth = rect.width() + iM1346D;
            RecyclerView recyclerView2 = this.f2118b;
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            iM1341g = AbstractC0386p0.m1341g(i7, iWidth, AbstractC1889h0.m4274e(recyclerView2));
            int[] iArr2 = this.f1818G;
            iM1341g2 = AbstractC0386p0.m1341g(i8, iArr2[iArr2.length - 1] + iM1344B, AbstractC1889h0.m4273d(this.f2118b));
        }
        this.f2118b.setMeasuredDimension(iM1341g, iM1341g2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: s */
    public final C0388q0 mo1090s(Context context, AttributeSet attributeSet) {
        C0391s c0391s = new C0391s(context, attributeSet);
        c0391s.f2147e = -1;
        c0391s.f2148f = 0;
        return c0391s;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: t */
    public final C0388q0 mo1091t(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C0391s c0391s = new C0391s((ViewGroup.MarginLayoutParams) layoutParams);
            c0391s.f2147e = -1;
            c0391s.f2148f = 0;
            return c0391s;
        }
        C0391s c0391s2 = new C0391s(layoutParams);
        c0391s2.f2147e = -1;
        c0391s2.f2148f = 0;
        return c0391s2;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: x */
    public final int mo1092x(C0398v0 c0398v0, C0345b1 c0345b1) {
        if (this.f1828p == 1) {
            return this.f1817F;
        }
        if (c0345b1.m1260b() < 1) {
            return 0;
        }
        return m1076i1(c0345b1.m1260b() - 1, c0398v0, c0345b1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: z0 */
    public final boolean mo1093z0() {
        return this.f1838z == null && !this.f1816E;
    }

    public GridLayoutManager(int i7) {
        super(1);
        this.f1816E = false;
        this.f1817F = -1;
        this.f1820I = new SparseIntArray();
        this.f1821J = new SparseIntArray();
        this.f1822K = new C0170o2(4);
        this.f1823L = new Rect();
        m1083m1(i7);
    }
}

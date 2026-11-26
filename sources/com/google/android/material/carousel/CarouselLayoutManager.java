package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.activity.AbstractC0068h;
import androidx.activity.RunnableC0064d;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.recyclerview.widget.AbstractC0386p0;
import androidx.recyclerview.widget.C0341a0;
import androidx.recyclerview.widget.C0345b1;
import androidx.recyclerview.widget.C0388q0;
import androidx.recyclerview.widget.C0398v0;
import androidx.recyclerview.widget.InterfaceC0342a1;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import p053g4.C0858c;
import p053g4.C0859d;
import p053g4.C0860e;
import p053g4.C0862g;
import p053g4.C0863h;
import p053g4.C0864i;
import p053g4.C0866k;
import p053g4.InterfaceC0865j;
import p101m5.AbstractC1445k;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p173w3.AbstractC2085a;
import p178x3.AbstractC2156a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CarouselLayoutManager extends AbstractC0386p0 implements InterfaceC0342a1 {

    /* renamed from: A */
    public int f3290A;

    /* renamed from: B */
    public int f3291B;

    /* renamed from: C */
    public final int f3292C;

    /* renamed from: p */
    public int f3293p;

    /* renamed from: q */
    public int f3294q;

    /* renamed from: r */
    public int f3295r;

    /* renamed from: s */
    public final C0859d f3296s;

    /* renamed from: t */
    public final C0866k f3297t;

    /* renamed from: u */
    public C0864i f3298u;

    /* renamed from: v */
    public C0863h f3299v;

    /* renamed from: w */
    public int f3300w;

    /* renamed from: x */
    public HashMap f3301x;

    /* renamed from: y */
    public C0860e f3302y;

    /* renamed from: z */
    public final View.OnLayoutChangeListener f3303z;

    public CarouselLayoutManager() {
        C0866k c0866k = new C0866k();
        this.f3296s = new C0859d();
        this.f3300w = 0;
        this.f3303z = new View.OnLayoutChangeListener() { // from class: g4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
                if (i7 == i11 && i8 == i12 && i9 == i13 && i10 == i14) {
                    return;
                }
                view.post(new RunnableC0064d(10, this.f5248a));
            }
        };
        this.f3291B = -1;
        this.f3292C = 0;
        this.f3297t = c0866k;
        m1915U0();
        m1917W0(0);
    }

    /* renamed from: M0 */
    public static C0170o2 m1895M0(List list, float f7, boolean z6) {
        float f8 = Float.MAX_VALUE;
        int i7 = -1;
        int i8 = -1;
        int i9 = -1;
        int i10 = -1;
        float f9 = -3.4028235E38f;
        float f10 = Float.MAX_VALUE;
        float f11 = Float.MAX_VALUE;
        for (int i11 = 0; i11 < list.size(); i11++) {
            C0862g c0862g = (C0862g) list.get(i11);
            float f12 = z6 ? c0862g.f5268b : c0862g.f5267a;
            float fAbs = Math.abs(f12 - f7);
            if (f12 <= f7 && fAbs <= f8) {
                i7 = i11;
                f8 = fAbs;
            }
            if (f12 > f7 && fAbs <= f10) {
                i9 = i11;
                f10 = fAbs;
            }
            if (f12 <= f11) {
                i8 = i11;
                f11 = f12;
            }
            if (f12 > f9) {
                i10 = i11;
                f9 = f12;
            }
        }
        if (i7 == -1) {
            i7 = i8;
        }
        if (i9 == -1) {
            i9 = i10;
        }
        return new C0170o2((C0862g) list.get(i7), (C0862g) list.get(i9));
    }

    /* renamed from: A0 */
    public final void m1896A0(View view, int i7, C0858c c0858c) {
        float f7 = this.f3299v.f5273a / 2.0f;
        m1352b(view, i7, false);
        float f8 = c0858c.f5251c;
        int i8 = (int) (f8 - f7);
        int i9 = (int) (f8 + f7);
        C0860e c0860e = this.f3302y;
        switch (c0860e.f5256b) {
            case 0:
                AbstractC0386p0.m1340L(view, c0860e.f5257c.m1345C(), i8, c0860e.m2536c(), i9);
                break;
            default:
                AbstractC0386p0.m1340L(view, i8, c0860e.f5257c.m1347E(), i9, c0860e.m2534a());
                break;
        }
        m1918X0(view, c0858c.f5250b, c0858c.f5252d);
    }

    /* renamed from: B0 */
    public final float m1897B0(float f7, float f8) {
        return m1909O0() ? f7 - f8 : f7 + f8;
    }

    /* renamed from: C0 */
    public final void m1898C0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        float fM1901F0 = m1901F0(i7);
        while (i7 < c0345b1.m1260b()) {
            C0858c c0858cM1912R0 = m1912R0(c0398v0, fM1901F0, i7);
            C0170o2 c0170o2 = c0858cM1912R0.f5252d;
            float f7 = c0858cM1912R0.f5251c;
            if (m1910P0(f7, c0170o2)) {
                return;
            }
            fM1901F0 = m1897B0(fM1901F0, this.f3299v.f5273a);
            if (!m1911Q0(f7, c0170o2)) {
                m1896A0(c0858cM1912R0.f5249a, -1, c0858cM1912R0);
            }
            i7++;
        }
    }

    /* renamed from: D0 */
    public final void m1899D0(C0398v0 c0398v0, int i7) {
        float fM1901F0 = m1901F0(i7);
        while (i7 >= 0) {
            C0858c c0858cM1912R0 = m1912R0(c0398v0, fM1901F0, i7);
            C0170o2 c0170o2 = c0858cM1912R0.f5252d;
            float f7 = c0858cM1912R0.f5251c;
            if (m1911Q0(f7, c0170o2)) {
                return;
            }
            float f8 = this.f3299v.f5273a;
            fM1901F0 = m1909O0() ? fM1901F0 + f8 : fM1901F0 - f8;
            if (!m1910P0(f7, c0170o2)) {
                m1896A0(c0858cM1912R0.f5249a, 0, c0858cM1912R0);
            }
            i7--;
        }
    }

    /* renamed from: E0 */
    public final float m1900E0(View view, float f7, C0170o2 c0170o2) {
        int i7;
        int i8;
        C0862g c0862g = (C0862g) c0170o2.f862d;
        float f8 = c0862g.f5268b;
        C0862g c0862g2 = (C0862g) c0170o2.f863e;
        float f9 = c0862g2.f5268b;
        float f10 = c0862g.f5267a;
        float f11 = c0862g2.f5267a;
        float fM4804b = AbstractC2156a.m4804b(f8, f9, f10, f11, f7);
        if (c0862g2 != this.f3299v.m2544b() && c0862g != this.f3299v.m2546d()) {
            return fM4804b;
        }
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        switch (this.f3302y.f5256b) {
            case 0:
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).topMargin;
                i8 = ((ViewGroup.MarginLayoutParams) c0388q0).bottomMargin;
                break;
            default:
                i7 = ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin;
                i8 = ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin;
                break;
        }
        return (((1.0f - c0862g2.f5269c) + ((i7 + i8) / this.f3299v.f5273a)) * (f7 - f11)) + fM4804b;
    }

    /* renamed from: F0 */
    public final float m1901F0(int i7) {
        return m1897B0(this.f3302y.m2537d() - this.f3293p, this.f3299v.f5273a * i7);
    }

    /* renamed from: G0 */
    public final void m1902G0(C0398v0 c0398v0, C0345b1 c0345b1) {
        while (m1367v() > 0) {
            View viewM1365u = m1365u(0);
            float fM1904I0 = m1904I0(viewM1365u);
            if (!m1911Q0(fM1904I0, m1895M0(this.f3299v.f5274b, fM1904I0, true))) {
                break;
            } else {
                m1356i0(viewM1365u, c0398v0);
            }
        }
        while (m1367v() - 1 >= 0) {
            View viewM1365u2 = m1365u(m1367v() - 1);
            float fM1904I02 = m1904I0(viewM1365u2);
            if (!m1910P0(fM1904I02, m1895M0(this.f3299v.f5274b, fM1904I02, true))) {
                break;
            } else {
                m1356i0(viewM1365u2, c0398v0);
            }
        }
        if (m1367v() == 0) {
            m1899D0(c0398v0, this.f3300w - 1);
            m1898C0(this.f3300w, c0398v0, c0345b1);
        } else {
            int iM1337F = AbstractC0386p0.m1337F(m1365u(0));
            int iM1337F2 = AbstractC0386p0.m1337F(m1365u(m1367v() - 1));
            m1899D0(c0398v0, iM1337F - 1);
            m1898C0(iM1337F2 + 1, c0398v0, c0345b1);
        }
    }

    /* renamed from: H0 */
    public final int m1903H0() {
        return m1908N0() ? this.f2130n : this.f2131o;
    }

    /* renamed from: I0 */
    public final float m1904I0(View view) {
        super.mo1369y(view, new Rect());
        return m1908N0() ? r0.centerX() : r0.centerY();
    }

    /* renamed from: J0 */
    public final C0863h m1905J0(int i7) {
        C0863h c0863h;
        HashMap map = this.f3301x;
        return (map == null || (c0863h = (C0863h) map.get(Integer.valueOf(AbstractC1445k.m3515n(i7, 0, Math.max(0, m1371z() + (-1)))))) == null) ? this.f3298u.f5277a : c0863h;
    }

    /* renamed from: K0 */
    public final int m1906K0(int i7, C0863h c0863h) {
        if (!m1909O0()) {
            return (int) ((c0863h.f5273a / 2.0f) + ((i7 * c0863h.f5273a) - c0863h.m2543a().f5267a));
        }
        float fM1903H0 = m1903H0() - c0863h.m2545c().f5267a;
        float f7 = c0863h.f5273a;
        return (int) ((fM1903H0 - (i7 * f7)) - (f7 / 2.0f));
    }

    /* renamed from: L0 */
    public final int m1907L0(int i7, C0863h c0863h) {
        int i8 = Integer.MAX_VALUE;
        for (C0862g c0862g : c0863h.f5274b.subList(c0863h.f5275c, c0863h.f5276d + 1)) {
            float f7 = c0863h.f5273a;
            float f8 = (f7 / 2.0f) + (i7 * f7);
            int iM1903H0 = (m1909O0() ? (int) ((m1903H0() - c0862g.f5267a) - f8) : (int) (f8 - c0862g.f5267a)) - this.f3293p;
            if (Math.abs(i8) > Math.abs(iM1903H0)) {
                i8 = iM1903H0;
            }
        }
        return i8;
    }

    /* renamed from: N0 */
    public final boolean m1908N0() {
        return this.f3302y.f5255a == 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: O */
    public final void mo1349O(RecyclerView recyclerView) {
        m1915U0();
        recyclerView.addOnLayoutChangeListener(this.f3303z);
    }

    /* renamed from: O0 */
    public final boolean m1909O0() {
        return m1908N0() && m1343A() == 1;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: P */
    public final void mo1108P(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.f3303z);
    }

    /* renamed from: P0 */
    public final boolean m1910P0(float f7, C0170o2 c0170o2) {
        C0862g c0862g = (C0862g) c0170o2.f862d;
        float f8 = c0862g.f5270d;
        C0862g c0862g2 = (C0862g) c0170o2.f863e;
        float fM4804b = AbstractC2156a.m4804b(f8, c0862g2.f5270d, c0862g.f5268b, c0862g2.f5268b, f7) / 2.0f;
        float f9 = m1909O0() ? f7 + fM4804b : f7 - fM4804b;
        return m1909O0() ? f9 < 0.0f : f9 > ((float) m1903H0());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View mo1060Q(android.view.View r5, int r6, androidx.recyclerview.widget.C0398v0 r7, androidx.recyclerview.widget.C0345b1 r8) {
        /*
            r4 = this;
            int r8 = r4.m1367v()
            if (r8 != 0) goto L8
            goto L89
        L8:
            g4.e r8 = r4.f3302y
            int r8 = r8.f5255a
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = -1
            r2 = 1
            if (r6 == r2) goto L33
            r3 = 2
            if (r6 == r3) goto L29
            r3 = 17
            if (r6 == r3) goto L38
            r3 = 33
            if (r6 == r3) goto L35
            r3 = 66
            if (r6 == r3) goto L2b
            r3 = 130(0x82, float:1.82E-43)
            if (r6 == r3) goto L27
        L25:
            r6 = r0
            goto L41
        L27:
            if (r8 != r2) goto L25
        L29:
            r6 = r2
            goto L41
        L2b:
            if (r8 != 0) goto L25
            boolean r6 = r4.m1909O0()
            if (r6 == 0) goto L29
        L33:
            r6 = r1
            goto L41
        L35:
            if (r8 != r2) goto L25
            goto L33
        L38:
            if (r8 != 0) goto L25
            boolean r6 = r4.m1909O0()
            if (r6 == 0) goto L33
            goto L29
        L41:
            if (r6 != r0) goto L44
            goto L89
        L44:
            r8 = 0
            if (r6 != r1) goto L7e
            int r5 = androidx.recyclerview.widget.AbstractC0386p0.m1337F(r5)
            if (r5 != 0) goto L4e
            goto L89
        L4e:
            android.view.View r5 = r4.m1365u(r8)
            int r5 = androidx.recyclerview.widget.AbstractC0386p0.m1337F(r5)
            int r5 = r5 - r2
            if (r5 < 0) goto L6d
            int r6 = r4.m1371z()
            if (r5 < r6) goto L60
            goto L6d
        L60:
            float r6 = r4.m1901F0(r5)
            g4.c r5 = r4.m1912R0(r7, r6, r5)
            android.view.View r6 = r5.f5249a
            r4.m1896A0(r6, r8, r5)
        L6d:
            boolean r5 = r4.m1909O0()
            if (r5 == 0) goto L79
            int r5 = r4.m1367v()
            int r8 = r5 + (-1)
        L79:
            android.view.View r5 = r4.m1365u(r8)
            return r5
        L7e:
            int r5 = androidx.recyclerview.widget.AbstractC0386p0.m1337F(r5)
            int r6 = r4.m1371z()
            int r6 = r6 - r2
            if (r5 != r6) goto L8b
        L89:
            r5 = 0
            return r5
        L8b:
            int r5 = r4.m1367v()
            int r5 = r5 - r2
            android.view.View r5 = r4.m1365u(r5)
            int r5 = androidx.recyclerview.widget.AbstractC0386p0.m1337F(r5)
            int r5 = r5 + r2
            if (r5 < 0) goto Laf
            int r6 = r4.m1371z()
            if (r5 < r6) goto La2
            goto Laf
        La2:
            float r6 = r4.m1901F0(r5)
            g4.c r5 = r4.m1912R0(r7, r6, r5)
            android.view.View r6 = r5.f5249a
            r4.m1896A0(r6, r1, r5)
        Laf:
            boolean r5 = r4.m1909O0()
            if (r5 == 0) goto Lb6
            goto Lbc
        Lb6:
            int r5 = r4.m1367v()
            int r8 = r5 + (-1)
        Lbc:
            android.view.View r5 = r4.m1365u(r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.mo1060Q(android.view.View, int, androidx.recyclerview.widget.v0, androidx.recyclerview.widget.b1):android.view.View");
    }

    /* renamed from: Q0 */
    public final boolean m1911Q0(float f7, C0170o2 c0170o2) {
        C0862g c0862g = (C0862g) c0170o2.f862d;
        float f8 = c0862g.f5270d;
        C0862g c0862g2 = (C0862g) c0170o2.f863e;
        float fM1897B0 = m1897B0(f7, AbstractC2156a.m4804b(f8, c0862g2.f5270d, c0862g.f5268b, c0862g2.f5268b, f7) / 2.0f);
        return m1909O0() ? fM1897B0 > ((float) m1903H0()) : fM1897B0 < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: R */
    public final void mo1111R(AccessibilityEvent accessibilityEvent) {
        super.mo1111R(accessibilityEvent);
        if (m1367v() > 0) {
            accessibilityEvent.setFromIndex(AbstractC0386p0.m1337F(m1365u(0)));
            accessibilityEvent.setToIndex(AbstractC0386p0.m1337F(m1365u(m1367v() - 1)));
        }
    }

    /* renamed from: R0 */
    public final C0858c m1912R0(C0398v0 c0398v0, float f7, int i7) {
        View view = c0398v0.m1388i(i7, Long.MAX_VALUE).itemView;
        m1913S0(view);
        float fM1897B0 = m1897B0(f7, this.f3299v.f5273a / 2.0f);
        C0170o2 c0170o2M1895M0 = m1895M0(this.f3299v.f5274b, fM1897B0, false);
        return new C0858c(view, fM1897B0, m1900E0(view, fM1897B0, c0170o2M1895M0), c0170o2M1895M0);
    }

    /* renamed from: S0 */
    public final void m1913S0(View view) {
        if (!(view instanceof InterfaceC0865j)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        Rect rect = new Rect();
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.m1152K(view));
        }
        int i7 = rect.left + rect.right;
        int i8 = rect.top + rect.bottom;
        C0864i c0864i = this.f3298u;
        view.measure(AbstractC0386p0.m1342w(this.f2130n, this.f2128l, m1346D() + m1345C() + ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin + ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin + i7, (int) ((c0864i == null || this.f3302y.f5255a != 0) ? ((ViewGroup.MarginLayoutParams) c0388q0).width : c0864i.f5277a.f5273a), m1908N0()), AbstractC0386p0.m1342w(this.f2131o, this.f2129m, m1344B() + m1347E() + ((ViewGroup.MarginLayoutParams) c0388q0).topMargin + ((ViewGroup.MarginLayoutParams) c0388q0).bottomMargin + i8, (int) ((c0864i == null || this.f3302y.f5255a != 1) ? ((ViewGroup.MarginLayoutParams) c0388q0).height : c0864i.f5277a.f5273a), mo1127e()));
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x055d  */
    /* renamed from: T0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1914T0(androidx.recyclerview.widget.C0398v0 r29) {
        /*
            Method dump skipped, instructions count: 1558
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.carousel.CarouselLayoutManager.m1914T0(androidx.recyclerview.widget.v0):void");
    }

    /* renamed from: U0 */
    public final void m1915U0() {
        this.f3298u = null;
        m1359l0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: V */
    public final void mo1063V(int i7, int i8) {
        m1920Z0();
    }

    /* renamed from: V0 */
    public final int m1916V0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (m1367v() == 0 || i7 == 0) {
            return 0;
        }
        if (this.f3298u == null) {
            m1914T0(c0398v0);
        }
        int i8 = this.f3293p;
        int i9 = this.f3294q;
        int i10 = this.f3295r;
        int i11 = i8 + i7;
        if (i11 < i9) {
            i7 = i9 - i8;
        } else if (i11 > i10) {
            i7 = i10 - i8;
        }
        this.f3293p = i8 + i7;
        m1919Y0(this.f3298u);
        float f7 = this.f3299v.f5273a / 2.0f;
        float fM1901F0 = m1901F0(AbstractC0386p0.m1337F(m1365u(0)));
        Rect rect = new Rect();
        float f8 = m1909O0() ? this.f3299v.m2545c().f5268b : this.f3299v.m2543a().f5268b;
        float f9 = Float.MAX_VALUE;
        for (int i12 = 0; i12 < m1367v(); i12++) {
            View viewM1365u = m1365u(i12);
            float fM1897B0 = m1897B0(fM1901F0, f7);
            C0170o2 c0170o2M1895M0 = m1895M0(this.f3299v.f5274b, fM1897B0, false);
            float fM1900E0 = m1900E0(viewM1365u, fM1897B0, c0170o2M1895M0);
            super.mo1369y(viewM1365u, rect);
            m1918X0(viewM1365u, fM1897B0, c0170o2M1895M0);
            switch (this.f3302y.f5256b) {
                case 0:
                    viewM1365u.offsetTopAndBottom((int) (fM1900E0 - (rect.top + f7)));
                    break;
                default:
                    viewM1365u.offsetLeftAndRight((int) (fM1900E0 - (rect.left + f7)));
                    break;
            }
            float fAbs = Math.abs(f8 - fM1900E0);
            if (fAbs < f9) {
                this.f3291B = AbstractC0386p0.m1337F(viewM1365u);
                f9 = fAbs;
            }
            fM1901F0 = m1897B0(fM1901F0, this.f3299v.f5273a);
        }
        m1902G0(c0398v0, c0345b1);
        return i7;
    }

    /* renamed from: W0 */
    public final void m1917W0(int i7) {
        C0860e c0860e;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "invalid orientation:"));
        }
        mo1121c(null);
        C0860e c0860e2 = this.f3302y;
        if (c0860e2 == null || i7 != c0860e2.f5255a) {
            if (i7 == 0) {
                c0860e = new C0860e(this, 1);
            } else {
                if (i7 != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                c0860e = new C0860e(this, 0);
            }
            this.f3302y = c0860e;
            m1915U0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: X0 */
    public final void m1918X0(View view, float f7, C0170o2 c0170o2) {
        RectF rectF;
        if (view instanceof InterfaceC0865j) {
            C0862g c0862g = (C0862g) c0170o2.f862d;
            float f8 = c0862g.f5269c;
            C0862g c0862g2 = (C0862g) c0170o2.f863e;
            float fM4804b = AbstractC2156a.m4804b(f8, c0862g2.f5269c, c0862g.f5267a, c0862g2.f5267a, f7);
            float height = view.getHeight();
            float width = view.getWidth();
            float fM4804b2 = AbstractC2156a.m4804b(0.0f, width / 2.0f, 0.0f, 1.0f, fM4804b);
            float fM4804b3 = AbstractC2156a.m4804b(0.0f, height / 2.0f, 0.0f, 1.0f, fM4804b);
            switch (this.f3302y.f5256b) {
                case 0:
                    rectF = new RectF(0.0f, fM4804b3, width, height - fM4804b3);
                    break;
                default:
                    rectF = new RectF(fM4804b2, 0.0f, width - fM4804b2, height);
                    break;
            }
            float fM1900E0 = m1900E0(view, f7, c0170o2);
            RectF rectF2 = new RectF(fM1900E0 - (rectF.width() / 2.0f), fM1900E0 - (rectF.height() / 2.0f), (rectF.width() / 2.0f) + fM1900E0, (rectF.height() / 2.0f) + fM1900E0);
            RectF rectF3 = new RectF(this.f3302y.m2535b(), this.f3302y.m2538e(), this.f3302y.m2536c(), this.f3302y.m2534a());
            this.f3297t.getClass();
            switch (this.f3302y.f5256b) {
                case 0:
                    float f9 = rectF2.top;
                    float f10 = rectF3.top;
                    if (f9 < f10 && rectF2.bottom > f10) {
                        float f11 = f10 - f9;
                        rectF.top += f11;
                        rectF3.top += f11;
                    }
                    float f12 = rectF2.bottom;
                    float f13 = rectF3.bottom;
                    if (f12 > f13 && rectF2.top < f13) {
                        float f14 = f12 - f13;
                        rectF.bottom = Math.max(rectF.bottom - f14, rectF.top);
                        rectF2.bottom = Math.max(rectF2.bottom - f14, rectF2.top);
                        break;
                    }
                    break;
                default:
                    float f15 = rectF2.left;
                    float f16 = rectF3.left;
                    if (f15 < f16 && rectF2.right > f16) {
                        float f17 = f16 - f15;
                        rectF.left += f17;
                        rectF2.left += f17;
                    }
                    float f18 = rectF2.right;
                    float f19 = rectF3.right;
                    if (f18 > f19 && rectF2.left < f19) {
                        float f20 = f18 - f19;
                        rectF.right = Math.max(rectF.right - f20, rectF.left);
                        rectF2.right = Math.max(rectF2.right - f20, rectF2.left);
                        break;
                    }
                    break;
            }
            switch (this.f3302y.f5256b) {
                case 0:
                    if (rectF2.bottom <= rectF3.top) {
                        float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                        rectF.bottom = fFloor;
                        rectF.top = Math.min(rectF.top, fFloor);
                    }
                    if (rectF2.top >= rectF3.bottom) {
                        float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                        rectF.top = fCeil;
                        rectF.bottom = Math.max(fCeil, rectF.bottom);
                        break;
                    }
                    break;
                default:
                    if (rectF2.right <= rectF3.left) {
                        float fFloor2 = ((float) Math.floor(rectF.right)) - 1.0f;
                        rectF.right = fFloor2;
                        rectF.left = Math.min(rectF.left, fFloor2);
                    }
                    if (rectF2.left >= rectF3.right) {
                        float fCeil2 = ((float) Math.ceil(rectF.left)) + 1.0f;
                        rectF.left = fCeil2;
                        rectF.right = Math.max(fCeil2, rectF.right);
                        break;
                    }
                    break;
            }
            ((InterfaceC0865j) view).setMaskRectF(rectF);
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: Y */
    public final void mo1067Y(int i7, int i8) {
        m1920Z0();
    }

    /* renamed from: Y0 */
    public final void m1919Y0(C0864i c0864i) {
        C0863h c0863h;
        int i7 = this.f3295r;
        int i8 = this.f3294q;
        if (i7 <= i8) {
            if (m1909O0()) {
                c0863h = (C0863h) c0864i.f5279c.get(r4.size() - 1);
            } else {
                c0863h = (C0863h) c0864i.f5278b.get(r4.size() - 1);
            }
            this.f3299v = c0863h;
        } else {
            this.f3299v = c0864i.m2549a(this.f3293p, i8, i7);
        }
        List list = this.f3299v.f5274b;
        C0859d c0859d = this.f3296s;
        c0859d.getClass();
        c0859d.f5254b = Collections.unmodifiableList(list);
    }

    /* renamed from: Z0 */
    public final void m1920Z0() {
        int iM1371z = m1371z();
        int i7 = this.f3290A;
        if (iM1371z == i7 || this.f3298u == null) {
            return;
        }
        C0866k c0866k = this.f3297t;
        if ((i7 < c0866k.f5286a && m1371z() >= c0866k.f5286a) || (i7 >= c0866k.f5286a && m1371z() < c0866k.f5286a)) {
            m1915U0();
        }
        this.f3290A = iM1371z;
    }

    @Override // androidx.recyclerview.widget.InterfaceC0342a1
    /* renamed from: a */
    public final PointF mo1119a(int i7) {
        if (this.f3298u == null) {
            return null;
        }
        int iM1906K0 = m1906K0(i7, m1905J0(i7)) - this.f3293p;
        return m1908N0() ? new PointF(iM1906K0, 0.0f) : new PointF(0.0f, iM1906K0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: a0 */
    public final void mo1069a0(C0398v0 c0398v0, C0345b1 c0345b1) {
        C0863h c0863h;
        int iM4300f;
        C0863h c0863h2;
        int iM4299e;
        int i7;
        if (c0345b1.m1260b() <= 0 || m1903H0() <= 0.0f) {
            m1354g0(c0398v0);
            this.f3300w = 0;
            return;
        }
        boolean zM1909O0 = m1909O0();
        int i8 = 1;
        boolean z6 = this.f3298u == null;
        if (z6) {
            m1914T0(c0398v0);
        }
        C0864i c0864i = this.f3298u;
        boolean zM1909O02 = m1909O0();
        if (zM1909O02) {
            List list = c0864i.f5279c;
            c0863h = (C0863h) list.get(list.size() - 1);
        } else {
            List list2 = c0864i.f5278b;
            c0863h = (C0863h) list2.get(list2.size() - 1);
        }
        C0862g c0862gM2545c = zM1909O02 ? c0863h.m2545c() : c0863h.m2543a();
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            iM4300f = AbstractC1893i0.m4300f(recyclerView);
        } else {
            iM4300f = 0;
        }
        float f7 = iM4300f * (zM1909O02 ? 1 : -1);
        float f8 = c0862gM2545c.f5267a;
        float f9 = c0863h.f5273a / 2.0f;
        int iM2537d = (int) ((f7 + this.f3302y.m2537d()) - (m1909O0() ? f8 + f9 : f8 - f9));
        C0864i c0864i2 = this.f3298u;
        boolean zM1909O03 = m1909O0();
        if (zM1909O03) {
            List list3 = c0864i2.f5278b;
            c0863h2 = (C0863h) list3.get(list3.size() - 1);
        } else {
            List list4 = c0864i2.f5279c;
            c0863h2 = (C0863h) list4.get(list4.size() - 1);
        }
        C0862g c0862gM2543a = zM1909O03 ? c0863h2.m2543a() : c0863h2.m2545c();
        float fM1260b = (c0345b1.m1260b() - 1) * c0863h2.f5273a;
        RecyclerView recyclerView2 = this.f2118b;
        if (recyclerView2 != null) {
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            iM4299e = AbstractC1893i0.m4299e(recyclerView2);
        } else {
            iM4299e = 0;
        }
        float f10 = (fM1260b + iM4299e) * (zM1909O03 ? -1.0f : 1.0f);
        float fM2537d = c0862gM2543a.f5267a - this.f3302y.m2537d();
        C0860e c0860e = this.f3302y;
        switch (c0860e.f5256b) {
            case 0:
                i7 = c0860e.f5257c.f2131o;
                break;
            default:
                CarouselLayoutManager carouselLayoutManager = c0860e.f5257c;
                if (carouselLayoutManager.m1909O0()) {
                    i7 = 0;
                    break;
                } else {
                    i7 = carouselLayoutManager.f2130n;
                    break;
                }
        }
        int i9 = (int) ((f10 - fM2537d) + (i7 - c0862gM2543a.f5267a));
        int iMin = zM1909O03 ? Math.min(0, i9) : Math.max(0, i9);
        this.f3294q = zM1909O0 ? iMin : iM2537d;
        if (zM1909O0) {
            iMin = iM2537d;
        }
        this.f3295r = iMin;
        if (z6) {
            this.f3293p = iM2537d;
            C0864i c0864i3 = this.f3298u;
            int iM1371z = m1371z();
            int i10 = this.f3294q;
            int i11 = this.f3295r;
            boolean zM1909O04 = m1909O0();
            List list5 = c0864i3.f5278b;
            List list6 = c0864i3.f5279c;
            float f11 = c0864i3.f5277a.f5273a;
            HashMap map = new HashMap();
            int i12 = 0;
            int i13 = 0;
            while (i12 < iM1371z) {
                int i14 = zM1909O04 ? (iM1371z - i12) - i8 : i12;
                int i15 = i8;
                if (i14 * f11 * (zM1909O04 ? -1 : i15) > i11 - c0864i3.f5283g || i12 >= iM1371z - list6.size()) {
                    map.put(Integer.valueOf(i14), (C0863h) list6.get(AbstractC1445k.m3515n(i13, 0, list6.size() - 1)));
                    i13++;
                }
                i12++;
                i8 = i15;
            }
            int i16 = i8;
            int i17 = 0;
            for (int i18 = iM1371z - 1; i18 >= 0; i18--) {
                int i19 = zM1909O04 ? (iM1371z - i18) - 1 : i18;
                if (i19 * f11 * (zM1909O04 ? -1 : i16) < i10 + c0864i3.f5282f || i18 < list5.size()) {
                    map.put(Integer.valueOf(i19), (C0863h) list5.get(AbstractC1445k.m3515n(i17, 0, list5.size() - 1)));
                    i17++;
                }
            }
            this.f3301x = map;
            int i20 = this.f3291B;
            if (i20 != -1) {
                this.f3293p = m1906K0(i20, m1905J0(i20));
            }
        }
        int i21 = this.f3293p;
        int i22 = this.f3294q;
        int i23 = this.f3295r;
        this.f3293p = (i21 < i22 ? i22 - i21 : i21 > i23 ? i23 - i21 : 0) + i21;
        this.f3300w = AbstractC1445k.m3515n(this.f3300w, 0, c0345b1.m1260b());
        m1919Y0(this.f3298u);
        m1360p(c0398v0);
        m1902G0(c0398v0, c0345b1);
        this.f3290A = m1371z();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: b0 */
    public final void mo1070b0(C0345b1 c0345b1) {
        if (m1367v() == 0) {
            this.f3300w = 0;
        } else {
            this.f3300w = AbstractC0386p0.m1337F(m1365u(0));
        }
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: d */
    public final boolean mo1124d() {
        return m1908N0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: e */
    public final boolean mo1127e() {
        return !m1908N0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: j */
    public final int mo1131j(C0345b1 c0345b1) {
        if (m1367v() == 0 || this.f3298u == null || m1371z() <= 1) {
            return 0;
        }
        return (int) (this.f2130n * (this.f3298u.f5277a.f5273a / mo1080l(c0345b1)));
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: k */
    public final int mo1078k(C0345b1 c0345b1) {
        return this.f3293p;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: k0 */
    public final boolean mo1358k0(RecyclerView recyclerView, View view, Rect rect, boolean z6, boolean z7) {
        int iM1907L0;
        if (this.f3298u == null || (iM1907L0 = m1907L0(AbstractC0386p0.m1337F(view), m1905J0(AbstractC0386p0.m1337F(view)))) == 0) {
            return false;
        }
        int i7 = this.f3293p;
        int i8 = this.f3294q;
        int i9 = this.f3295r;
        int i10 = i7 + iM1907L0;
        if (i10 < i8) {
            iM1907L0 = i8 - i7;
        } else if (i10 > i9) {
            iM1907L0 = i9 - i7;
        }
        int iM1907L02 = m1907L0(AbstractC0386p0.m1337F(view), this.f3298u.m2549a(i7 + iM1907L0, i8, i9));
        if (m1908N0()) {
            recyclerView.scrollBy(iM1907L02, 0);
            return true;
        }
        recyclerView.scrollBy(0, iM1907L02);
        return true;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: l */
    public final int mo1080l(C0345b1 c0345b1) {
        return this.f3295r - this.f3294q;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m */
    public final int mo1132m(C0345b1 c0345b1) {
        if (m1367v() == 0 || this.f3298u == null || m1371z() <= 1) {
            return 0;
        }
        return (int) (this.f2131o * (this.f3298u.f5277a.f5273a / mo1086o(c0345b1)));
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: m0 */
    public final int mo1082m0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (m1908N0()) {
            return m1916V0(i7, c0398v0, c0345b1);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n */
    public final int mo1084n(C0345b1 c0345b1) {
        return this.f3293p;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: n0 */
    public final void mo1133n0(int i7) {
        this.f3291B = i7;
        if (this.f3298u == null) {
            return;
        }
        this.f3293p = m1906K0(i7, m1905J0(i7));
        this.f3300w = AbstractC1445k.m3515n(i7, 0, Math.max(0, m1371z() - 1));
        m1919Y0(this.f3298u);
        m1359l0();
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o */
    public final int mo1086o(C0345b1 c0345b1) {
        return this.f3295r - this.f3294q;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: o0 */
    public final int mo1087o0(int i7, C0398v0 c0398v0, C0345b1 c0345b1) {
        if (mo1127e()) {
            return m1916V0(i7, c0398v0, c0345b1);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: r */
    public final C0388q0 mo1088r() {
        return new C0388q0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: x0 */
    public final void mo1136x0(RecyclerView recyclerView, int i7) {
        C0341a0 c0341a0 = new C0341a0(this, recyclerView.getContext(), 1);
        c0341a0.f2197a = i7;
        m1370y0(c0341a0);
    }

    @Override // androidx.recyclerview.widget.AbstractC0386p0
    /* renamed from: y */
    public final void mo1369y(View view, Rect rect) {
        super.mo1369y(view, rect);
        float fCenterY = rect.centerY();
        if (m1908N0()) {
            fCenterY = rect.centerX();
        }
        C0170o2 c0170o2M1895M0 = m1895M0(this.f3299v.f5274b, fCenterY, true);
        C0862g c0862g = (C0862g) c0170o2M1895M0.f862d;
        float f7 = c0862g.f5270d;
        C0862g c0862g2 = (C0862g) c0170o2M1895M0.f863e;
        float fM4804b = AbstractC2156a.m4804b(f7, c0862g2.f5270d, c0862g.f5268b, c0862g2.f5268b, fCenterY);
        float fWidth = m1908N0() ? (rect.width() - fM4804b) / 2.0f : 0.0f;
        float fHeight = m1908N0() ? 0.0f : (rect.height() - fM4804b) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i7, int i8) {
        this.f3296s = new C0859d();
        this.f3300w = 0;
        this.f3303z = new View.OnLayoutChangeListener() { // from class: g4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i72, int i82, int i9, int i10, int i11, int i12, int i13, int i14) {
                if (i72 == i11 && i82 == i12 && i9 == i13 && i10 == i14) {
                    return;
                }
                view.post(new RunnableC0064d(10, this.f5248a));
            }
        };
        this.f3291B = -1;
        this.f3292C = 0;
        this.f3297t = new C0866k();
        m1915U0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2085a.f8273i);
            this.f3292C = typedArrayObtainStyledAttributes.getInt(0, 0);
            m1915U0();
            m1917W0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}

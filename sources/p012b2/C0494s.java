package p012b2;

import android.content.Context;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import java.util.ArrayList;
import java.util.HashMap;
import p000a.AbstractC0000a;
import p027d2.C0700d;
import p027d2.C0705i;
import p027d2.C0707k;
import p027d2.C0710n;
import p027d2.C0711o;
import p171w1.C2069e;
import p176x1.AbstractC2133m;
import p176x1.C2121a;
import p176x1.C2125e;
import p176x1.C2126f;
import p176x1.C2128h;
import p176x1.C2129i;
import p176x1.C2130j;
import p176x1.C2132l;
import p176x1.EnumC2124d;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.s */
/* loaded from: classes.dex */
public final class C0494s {

    /* renamed from: a */
    public C2126f f2761a = new C2126f();

    /* renamed from: b */
    public C2126f f2762b = new C2126f();

    /* renamed from: c */
    public C0710n f2763c = null;

    /* renamed from: d */
    public C0710n f2764d = null;

    /* renamed from: e */
    public int f2765e;

    /* renamed from: f */
    public int f2766f;

    /* renamed from: g */
    public final /* synthetic */ MotionLayout f2767g;

    public C0494s(MotionLayout motionLayout) {
        this.f2767g = motionLayout;
    }

    /* renamed from: c */
    public static void m1677c(C2126f c2126f, C2126f c2126f2) {
        ArrayList arrayList = c2126f.f8625u0;
        HashMap map = new HashMap();
        map.put(c2126f, c2126f2);
        c2126f2.f8625u0.clear();
        c2126f2.mo4675g(c2126f, map);
        int size = arrayList.size();
        int i7 = 0;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C2125e c2125e = (C2125e) obj;
            C2125e c2121a = c2125e instanceof C2121a ? new C2121a() : c2125e instanceof C2129i ? new C2129i() : c2125e instanceof C2128h ? new C2128h() : c2125e instanceof C2132l ? new C2132l() : c2125e instanceof C2130j ? new C2130j() : new C2125e();
            c2126f2.f8625u0.add(c2121a);
            C2125e c2125e2 = c2121a.f8558V;
            if (c2125e2 != null) {
                ((C2126f) c2125e2).f8625u0.remove(c2121a);
                c2121a.mo4693D();
            }
            c2121a.f8558V = c2126f2;
            map.put(c2125e, c2121a);
        }
        int size2 = arrayList.size();
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            C2125e c2125e3 = (C2125e) obj2;
            ((C2125e) map.get(c2125e3)).mo4675g(c2125e3, map);
        }
    }

    /* renamed from: d */
    public static C2125e m1678d(C2126f c2126f, View view) {
        if (c2126f.f8578h0 == view) {
            return c2126f;
        }
        ArrayList arrayList = c2126f.f8625u0;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            C2125e c2125e = (C2125e) arrayList.get(i7);
            if (c2125e.f8578h0 == view) {
                return c2125e;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final void m1679a() {
        HashMap map;
        int[] iArr;
        MotionLayout motionLayout = this.f2767g;
        int childCount = motionLayout.getChildCount();
        HashMap map2 = motionLayout.f1074E;
        map2.clear();
        SparseArray sparseArray = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = motionLayout.getChildAt(i7);
            C0489n c0489n = new C0489n(childAt);
            int id = childAt.getId();
            iArr2[i7] = id;
            sparseArray.put(id, c0489n);
            map2.put(childAt, c0489n);
        }
        int i8 = 0;
        while (i8 < childCount) {
            View childAt2 = motionLayout.getChildAt(i8);
            C0489n c0489n2 = (C0489n) map2.get(childAt2);
            if (c0489n2 == null) {
                map = map2;
                iArr = iArr2;
            } else {
                Rect rect = c0489n2.f2715a;
                C0499x c0499x = c0489n2.f2720f;
                if (this.f2763c != null) {
                    C2125e c2125eM1678d = m1678d(this.f2761a, childAt2);
                    if (c2125eM1678d != null) {
                        Rect rectM691p = MotionLayout.m691p(motionLayout, c2125eM1678d);
                        C0710n c0710n = this.f2763c;
                        int width = motionLayout.getWidth();
                        int height = motionLayout.getHeight();
                        int i9 = c0710n.f4560c;
                        if (i9 != 0) {
                            C0489n.m1664g(rectM691p, rect, i9, width, height);
                        }
                        c0499x.f2783e = 0.0f;
                        c0499x.f2784f = 0.0f;
                        c0489n2.m1670f(c0499x);
                        map = map2;
                        iArr = iArr2;
                        c0499x.m1689d(rectM691p.left, rectM691p.top, rectM691p.width(), rectM691p.height());
                        C0705i c0705iM2279h = c0710n.m2279h(c0489n2.f2717c);
                        c0499x.m1687a(c0705iM2279h);
                        C0707k c0707k = c0705iM2279h.f4447d;
                        c0489n2.f2726l = c0707k.f4528g;
                        c0489n2.f2722h.m1663c(rectM691p, c0710n, i9, c0489n2.f2717c);
                        c0489n2.f2709B = c0705iM2279h.f4449f.f4549i;
                        c0489n2.f2711D = c0707k.f4531j;
                        c0489n2.f2712E = c0707k.f4530i;
                        Context context = c0489n2.f2716b.getContext();
                        int i10 = c0707k.f4533l;
                        c0489n2.f2713F = i10 != -2 ? i10 != -1 ? i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 4 ? i10 != 5 ? null : new OvershootInterpolator() : new BounceInterpolator() : new DecelerateInterpolator() : new AccelerateInterpolator() : new AccelerateDecelerateInterpolator() : new InterpolatorC0488m(C2069e.m4626d(c0707k.f4532k), 0) : AnimationUtils.loadInterpolator(context, c0707k.f4534m);
                    } else {
                        map = map2;
                        iArr = iArr2;
                        if (motionLayout.f1089O != 0) {
                            AbstractC0000a.m2E();
                            AbstractC0000a.m4I(childAt2);
                            childAt2.getClass();
                        }
                    }
                } else {
                    map = map2;
                    iArr = iArr2;
                }
                if (this.f2764d != null) {
                    C2125e c2125eM1678d2 = m1678d(this.f2762b, childAt2);
                    if (c2125eM1678d2 != null) {
                        Rect rectM691p2 = MotionLayout.m691p(motionLayout, c2125eM1678d2);
                        C0710n c0710n2 = this.f2764d;
                        int width2 = motionLayout.getWidth();
                        int height2 = motionLayout.getHeight();
                        C0499x c0499x2 = c0489n2.f2721g;
                        int i11 = c0710n2.f4560c;
                        if (i11 != 0) {
                            C0489n.m1664g(rectM691p2, rect, i11, width2, height2);
                        } else {
                            rect = rectM691p2;
                        }
                        c0499x2.f2783e = 1.0f;
                        c0499x2.f2784f = 1.0f;
                        c0489n2.m1670f(c0499x2);
                        c0499x2.m1689d(rect.left, rect.top, rect.width(), rect.height());
                        c0499x2.m1687a(c0710n2.m2279h(c0489n2.f2717c));
                        c0489n2.f2723i.m1663c(rect, c0710n2, i11, c0489n2.f2717c);
                    } else if (motionLayout.f1089O != 0) {
                        AbstractC0000a.m2E();
                        AbstractC0000a.m4I(childAt2);
                        childAt2.getClass();
                    }
                }
            }
            i8++;
            map2 = map;
            iArr2 = iArr;
        }
        int[] iArr3 = iArr2;
        for (int i12 = 0; i12 < childCount; i12++) {
            C0489n c0489n3 = (C0489n) sparseArray.get(iArr3[i12]);
            int i13 = c0489n3.f2720f.f2791m;
            if (i13 != -1) {
                C0489n c0489n4 = (C0489n) sparseArray.get(i13);
                c0489n3.f2720f.m1690f(c0489n4, c0489n4.f2720f);
                c0489n3.f2721g.m1690f(c0489n4, c0489n4.f2721g);
            }
        }
    }

    /* renamed from: b */
    public final void m1680b(int i7, int i8) {
        MotionLayout motionLayout = this.f2767g;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.f1128z == motionLayout.getStartState()) {
            C2126f c2126f = this.f2762b;
            C0710n c0710n = this.f2764d;
            motionLayout.m737n(c2126f, optimizationLevel, (c0710n == null || c0710n.f4560c == 0) ? i7 : i8, (c0710n == null || c0710n.f4560c == 0) ? i8 : i7);
            C0710n c0710n2 = this.f2763c;
            if (c0710n2 != null) {
                C2126f c2126f2 = this.f2761a;
                int i9 = c0710n2.f4560c;
                int i10 = i9 == 0 ? i7 : i8;
                if (i9 == 0) {
                    i7 = i8;
                }
                motionLayout.m737n(c2126f2, optimizationLevel, i10, i7);
                return;
            }
            return;
        }
        C0710n c0710n3 = this.f2763c;
        if (c0710n3 != null) {
            C2126f c2126f3 = this.f2761a;
            int i11 = c0710n3.f4560c;
            motionLayout.m737n(c2126f3, optimizationLevel, i11 == 0 ? i7 : i8, i11 == 0 ? i8 : i7);
        }
        C2126f c2126f4 = this.f2762b;
        C0710n c0710n4 = this.f2764d;
        int i12 = (c0710n4 == null || c0710n4.f4560c == 0) ? i7 : i8;
        if (c0710n4 == null || c0710n4.f4560c == 0) {
            i7 = i8;
        }
        motionLayout.m737n(c2126f4, optimizationLevel, i12, i7);
    }

    /* renamed from: e */
    public final void m1681e(C0710n c0710n, C0710n c0710n2) {
        this.f2763c = c0710n;
        this.f2764d = c0710n2;
        this.f2761a = new C2126f();
        C2126f c2126f = new C2126f();
        this.f2762b = c2126f;
        C2126f c2126f2 = this.f2761a;
        boolean z6 = MotionLayout.f1065J0;
        MotionLayout motionLayout = this.f2767g;
        C2126f c2126f3 = motionLayout.f1245e;
        C0700d c0700d = c2126f3.f8629y0;
        c2126f2.f8629y0 = c0700d;
        c2126f2.f8627w0.f9002f = c0700d;
        C0700d c0700d2 = c2126f3.f8629y0;
        c2126f.f8629y0 = c0700d2;
        c2126f.f8627w0.f9002f = c0700d2;
        c2126f2.f8625u0.clear();
        this.f2762b.f8625u0.clear();
        m1677c(c2126f3, this.f2761a);
        m1677c(c2126f3, this.f2762b);
        if (motionLayout.f1082I > 0.5d) {
            if (c0710n != null) {
                m1683g(this.f2761a, c0710n);
            }
            m1683g(this.f2762b, c0710n2);
        } else {
            m1683g(this.f2762b, c0710n2);
            if (c0710n != null) {
                m1683g(this.f2761a, c0710n);
            }
        }
        this.f2761a.f8630z0 = motionLayout.m735k();
        C2126f c2126f4 = this.f2761a;
        c2126f4.f8626v0.m868X(c2126f4);
        this.f2762b.f8630z0 = motionLayout.m735k();
        C2126f c2126f5 = this.f2762b;
        c2126f5.f8626v0.m868X(c2126f5);
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            int i7 = layoutParams.width;
            EnumC2124d enumC2124d = EnumC2124d.f8533d;
            if (i7 == -2) {
                this.f2761a.m4701N(enumC2124d);
                this.f2762b.m4701N(enumC2124d);
            }
            if (layoutParams.height == -2) {
                this.f2761a.m4702O(enumC2124d);
                this.f2762b.m4702O(enumC2124d);
            }
        }
    }

    /* renamed from: f */
    public final void m1682f() {
        C2126f c2126f;
        boolean z6;
        MotionLayout motionLayout = this.f2767g;
        int i7 = motionLayout.f1068B;
        int i8 = motionLayout.f1070C;
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        motionLayout.f1117t0 = mode;
        motionLayout.f1119u0 = mode2;
        motionLayout.getOptimizationLevel();
        m1680b(i7, i8);
        int i9 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            m1680b(i7, i8);
            motionLayout.f1113p0 = this.f2761a.m4718r();
            motionLayout.f1114q0 = this.f2761a.m4714l();
            motionLayout.f1115r0 = this.f2762b.m4718r();
            int iM4714l = this.f2762b.m4714l();
            motionLayout.f1116s0 = iM4714l;
            motionLayout.f1112o0 = (motionLayout.f1113p0 == motionLayout.f1115r0 && motionLayout.f1114q0 == iM4714l) ? false : true;
        }
        int i10 = motionLayout.f1113p0;
        int i11 = motionLayout.f1114q0;
        int i12 = motionLayout.f1117t0;
        if (i12 == Integer.MIN_VALUE || i12 == 0) {
            i10 = (int) ((motionLayout.f1121v0 * (motionLayout.f1115r0 - i10)) + i10);
        }
        int i13 = motionLayout.f1119u0;
        if (i13 == Integer.MIN_VALUE || i13 == 0) {
            i11 = (int) ((motionLayout.f1121v0 * (motionLayout.f1116s0 - i11)) + i11);
        }
        C2126f c2126f2 = this.f2761a;
        if (c2126f2.f8617I0 || this.f2762b.f8617I0) {
            c2126f = c2126f2;
            z6 = true;
        } else {
            c2126f = c2126f2;
            z6 = false;
        }
        motionLayout.m736m(i7, i8, i10, i11, z6, c2126f.f8618J0 || this.f2762b.f8618J0);
        HashMap map = motionLayout.f1074E;
        int childCount = motionLayout.getChildCount();
        motionLayout.f1073D0.m1679a();
        motionLayout.f1087M = true;
        SparseArray sparseArray = new SparseArray();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = motionLayout.getChildAt(i14);
            sparseArray.put(childAt.getId(), (C0489n) map.get(childAt));
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        C0501z c0501z = motionLayout.f1118u.f2567c;
        int i15 = c0501z != null ? c0501z.f2816p : -1;
        if (i15 != -1) {
            for (int i16 = 0; i16 < childCount; i16++) {
                C0489n c0489n = (C0489n) map.get(motionLayout.getChildAt(i16));
                if (c0489n != null) {
                    c0489n.f2708A = i15;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[map.size()];
        int i17 = 0;
        for (int i18 = 0; i18 < childCount; i18++) {
            C0489n c0489n2 = (C0489n) map.get(motionLayout.getChildAt(i18));
            int i19 = c0489n2.f2720f.f2791m;
            if (i19 != -1) {
                sparseBooleanArray.put(i19, true);
                iArr[i17] = c0489n2.f2720f.f2791m;
                i17++;
            }
        }
        if (motionLayout.f1105h0 != null) {
            for (int i20 = 0; i20 < i17; i20++) {
                C0489n c0489n3 = (C0489n) map.get(motionLayout.findViewById(iArr[i20]));
                if (c0489n3 != null) {
                    motionLayout.f1118u.m1626f(c0489n3);
                }
            }
            ArrayList arrayList = motionLayout.f1105h0;
            int size = arrayList.size();
            int i21 = 0;
            while (i21 < size) {
                Object obj = arrayList.get(i21);
                i21++;
                ((MotionHelper) obj).mo688r(motionLayout, map);
            }
            for (int i22 = 0; i22 < i17; i22++) {
                C0489n c0489n4 = (C0489n) map.get(motionLayout.findViewById(iArr[i22]));
                if (c0489n4 != null) {
                    c0489n4.m1671h(width, height, motionLayout.getNanoTime());
                }
            }
        } else {
            for (int i23 = 0; i23 < i17; i23++) {
                C0489n c0489n5 = (C0489n) map.get(motionLayout.findViewById(iArr[i23]));
                if (c0489n5 != null) {
                    motionLayout.f1118u.m1626f(c0489n5);
                    c0489n5.m1671h(width, height, motionLayout.getNanoTime());
                }
            }
        }
        for (int i24 = 0; i24 < childCount; i24++) {
            View childAt2 = motionLayout.getChildAt(i24);
            C0489n c0489n6 = (C0489n) map.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && c0489n6 != null) {
                motionLayout.f1118u.m1626f(c0489n6);
                c0489n6.m1671h(width, height, motionLayout.getNanoTime());
            }
        }
        C0501z c0501z2 = motionLayout.f1118u.f2567c;
        float f7 = c0501z2 != null ? c0501z2.f2809i : 0.0f;
        if (f7 != 0.0f) {
            boolean z7 = ((double) f7) < 0.0d;
            float fAbs = Math.abs(f7);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i25 = 0; i25 < childCount; i25++) {
                C0489n c0489n7 = (C0489n) map.get(motionLayout.getChildAt(i25));
                if (!Float.isNaN(c0489n7.f2726l)) {
                    for (int i26 = 0; i26 < childCount; i26++) {
                        C0489n c0489n8 = (C0489n) map.get(motionLayout.getChildAt(i26));
                        if (!Float.isNaN(c0489n8.f2726l)) {
                            fMin = Math.min(fMin, c0489n8.f2726l);
                            fMax = Math.max(fMax, c0489n8.f2726l);
                        }
                    }
                    while (i9 < childCount) {
                        C0489n c0489n9 = (C0489n) map.get(motionLayout.getChildAt(i9));
                        if (!Float.isNaN(c0489n9.f2726l)) {
                            c0489n9.f2728n = 1.0f / (1.0f - fAbs);
                            if (z7) {
                                c0489n9.f2727m = fAbs - (((fMax - c0489n9.f2726l) / (fMax - fMin)) * fAbs);
                            } else {
                                c0489n9.f2727m = fAbs - (((c0489n9.f2726l - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i9++;
                    }
                    return;
                }
                C0499x c0499x = c0489n7.f2721g;
                float f8 = c0499x.f2785g;
                float f9 = c0499x.f2786h;
                float f10 = z7 ? f9 - f8 : f9 + f8;
                fMin2 = Math.min(fMin2, f10);
                fMax2 = Math.max(fMax2, f10);
            }
            while (i9 < childCount) {
                C0489n c0489n10 = (C0489n) map.get(motionLayout.getChildAt(i9));
                C0499x c0499x2 = c0489n10.f2721g;
                float f11 = c0499x2.f2785g;
                float f12 = c0499x2.f2786h;
                float f13 = z7 ? f12 - f11 : f12 + f11;
                c0489n10.f2728n = 1.0f / (1.0f - fAbs);
                c0489n10.f2727m = fAbs - (((f13 - fMin2) * fAbs) / (fMax2 - fMin2));
                i9++;
            }
        }
    }

    /* renamed from: g */
    public final void m1683g(C2126f c2126f, C0710n c0710n) throws NumberFormatException {
        C0705i c0705i;
        C0705i c0705i2;
        SparseArray sparseArray = new SparseArray();
        C0711o c0711o = new C0711o();
        sparseArray.clear();
        sparseArray.put(0, c2126f);
        MotionLayout motionLayout = this.f2767g;
        sparseArray.put(motionLayout.getId(), c2126f);
        if (c0710n != null && c0710n.f4560c != 0) {
            C2126f c2126f2 = this.f2762b;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
            boolean z6 = MotionLayout.f1065J0;
            motionLayout.m737n(c2126f2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        ArrayList arrayList = c2126f.f8625u0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C2125e c2125e = (C2125e) obj;
            c2125e.f8582j0 = true;
            sparseArray.put(c2125e.f8578h0.getId(), c2125e);
        }
        ArrayList arrayList2 = c2126f.f8625u0;
        int size2 = arrayList2.size();
        int i8 = 0;
        while (i8 < size2) {
            int i9 = i8 + 1;
            C2125e c2125e2 = (C2125e) arrayList2.get(i8);
            View view = c2125e2.f8578h0;
            int id = view.getId();
            HashMap map = c0710n.f4563f;
            if (map.containsKey(Integer.valueOf(id)) && (c0705i2 = (C0705i) map.get(Integer.valueOf(id))) != null) {
                c0705i2.m2257a(c0711o);
            }
            c2125e2.m4703P(c0710n.m2279h(view.getId()).f4448e.f4483c);
            c2125e2.m4700M(c0710n.m2279h(view.getId()).f4448e.f4485d);
            if (view instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) view;
                int id2 = constraintHelper.getId();
                HashMap map2 = c0710n.f4563f;
                if (map2.containsKey(Integer.valueOf(id2)) && (c0705i = (C0705i) map2.get(Integer.valueOf(id2))) != null && (c2125e2 instanceof C2130j)) {
                    constraintHelper.mo679l(c0705i, (C2130j) c2125e2, c0711o, sparseArray);
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).m730q();
                }
            }
            c0711o.resolveLayoutDirection(motionLayout.getLayoutDirection());
            boolean z7 = MotionLayout.f1065J0;
            motionLayout.m731c(false, view, c2125e2, c0711o, sparseArray);
            if (c0710n.m2279h(view.getId()).f4446c.f4537c == 1) {
                c2125e2.f8580i0 = view.getVisibility();
            } else {
                c2125e2.f8580i0 = c0710n.m2279h(view.getId()).f4446c.f4536b;
            }
            i8 = i9;
        }
        ArrayList arrayList3 = c2126f.f8625u0;
        int size3 = arrayList3.size();
        int i10 = 0;
        while (i10 < size3) {
            Object obj2 = arrayList3.get(i10);
            i10++;
            C2125e c2125e3 = (C2125e) obj2;
            if (c2125e3 instanceof AbstractC2133m) {
                ConstraintHelper constraintHelper2 = (ConstraintHelper) c2125e3.f8578h0;
                C2130j c2130j = (C2130j) c2125e3;
                constraintHelper2.mo690p(c2130j, sparseArray);
                AbstractC2133m abstractC2133m = (AbstractC2133m) c2130j;
                for (int i11 = 0; i11 < abstractC2133m.f8681v0; i11++) {
                    C2125e c2125e4 = abstractC2133m.f8680u0[i11];
                    if (c2125e4 != null) {
                        c2125e4.f8543G = true;
                    }
                }
            }
        }
    }
}

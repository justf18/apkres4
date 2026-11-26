package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.RunnableC0120d0;
import androidx.constraintlayout.helper.widget.MotionEffect;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p000a.AbstractC0000a;
import p003a2.AbstractC0033f;
import p003a2.AbstractC0038k;
import p003a2.C0028a;
import p012b2.AbstractInterpolatorC0490o;
import p012b2.C0469a;
import p012b2.C0470a0;
import p012b2.C0474c0;
import p012b2.C0476d0;
import p012b2.C0482g0;
import p012b2.C0487l;
import p012b2.C0489n;
import p012b2.C0492q;
import p012b2.C0493r;
import p012b2.C0494s;
import p012b2.C0496u;
import p012b2.C0499x;
import p012b2.C0501z;
import p012b2.EnumC0498w;
import p012b2.InterfaceC0497v;
import p012b2.RunnableC0491p;
import p012b2.ViewOnClickListenerC0500y;
import p012b2.ViewOnTouchListenerC0472b0;
import p015b5.C0525f;
import p025d0.C0683m;
import p027d2.AbstractC0714r;
import p027d2.C0703g;
import p027d2.C0710n;
import p027d2.C0717u;
import p027d2.C0718v;
import p151t2.InterfaceC1932v;
import p171w1.C2066b;
import p171w1.C2069e;
import p176x1.C2125e;
import p176x1.C2126f;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MotionLayout extends ConstraintLayout implements InterfaceC1932v {

    /* renamed from: J0 */
    public static boolean f1065J0;

    /* renamed from: A */
    public int f1066A;

    /* renamed from: A0 */
    public final Rect f1067A0;

    /* renamed from: B */
    public int f1068B;

    /* renamed from: B0 */
    public boolean f1069B0;

    /* renamed from: C */
    public int f1070C;

    /* renamed from: C0 */
    public EnumC0498w f1071C0;

    /* renamed from: D */
    public boolean f1072D;

    /* renamed from: D0 */
    public final C0494s f1073D0;

    /* renamed from: E */
    public final HashMap f1074E;

    /* renamed from: E0 */
    public boolean f1075E0;

    /* renamed from: F */
    public long f1076F;

    /* renamed from: F0 */
    public final RectF f1077F0;

    /* renamed from: G */
    public float f1078G;

    /* renamed from: G0 */
    public View f1079G0;

    /* renamed from: H */
    public float f1080H;

    /* renamed from: H0 */
    public Matrix f1081H0;

    /* renamed from: I */
    public float f1082I;

    /* renamed from: I0 */
    public final ArrayList f1083I0;

    /* renamed from: J */
    public long f1084J;

    /* renamed from: K */
    public float f1085K;

    /* renamed from: L */
    public boolean f1086L;

    /* renamed from: M */
    public boolean f1087M;

    /* renamed from: N */
    public InterfaceC0497v f1088N;

    /* renamed from: O */
    public int f1089O;

    /* renamed from: P */
    public C0493r f1090P;

    /* renamed from: Q */
    public boolean f1091Q;

    /* renamed from: R */
    public final C0028a f1092R;

    /* renamed from: S */
    public final C0492q f1093S;

    /* renamed from: T */
    public C0469a f1094T;

    /* renamed from: U */
    public int f1095U;

    /* renamed from: V */
    public int f1096V;

    /* renamed from: W */
    public boolean f1097W;

    /* renamed from: a0 */
    public float f1098a0;

    /* renamed from: b0 */
    public float f1099b0;

    /* renamed from: c0 */
    public long f1100c0;

    /* renamed from: d0 */
    public float f1101d0;

    /* renamed from: e0 */
    public boolean f1102e0;

    /* renamed from: f0 */
    public ArrayList f1103f0;

    /* renamed from: g0 */
    public ArrayList f1104g0;

    /* renamed from: h0 */
    public ArrayList f1105h0;

    /* renamed from: i0 */
    public CopyOnWriteArrayList f1106i0;

    /* renamed from: j0 */
    public int f1107j0;

    /* renamed from: k0 */
    public long f1108k0;

    /* renamed from: l0 */
    public float f1109l0;

    /* renamed from: m0 */
    public int f1110m0;

    /* renamed from: n0 */
    public float f1111n0;

    /* renamed from: o0 */
    public boolean f1112o0;

    /* renamed from: p0 */
    public int f1113p0;

    /* renamed from: q0 */
    public int f1114q0;

    /* renamed from: r0 */
    public int f1115r0;

    /* renamed from: s0 */
    public int f1116s0;

    /* renamed from: t0 */
    public int f1117t0;

    /* renamed from: u */
    public C0470a0 f1118u;

    /* renamed from: u0 */
    public int f1119u0;

    /* renamed from: v */
    public AbstractInterpolatorC0490o f1120v;

    /* renamed from: v0 */
    public float f1121v0;

    /* renamed from: w */
    public Interpolator f1122w;

    /* renamed from: w0 */
    public final C2069e f1123w0;

    /* renamed from: x */
    public float f1124x;

    /* renamed from: x0 */
    public boolean f1125x0;

    /* renamed from: y */
    public int f1126y;

    /* renamed from: y0 */
    public C0496u f1127y0;

    /* renamed from: z */
    public int f1128z;

    /* renamed from: z0 */
    public RunnableC0120d0 f1129z0;

    public MotionLayout(Context context) {
        super(context);
        this.f1122w = null;
        this.f1124x = 0.0f;
        this.f1126y = -1;
        this.f1128z = -1;
        this.f1066A = -1;
        this.f1068B = 0;
        this.f1070C = 0;
        this.f1072D = true;
        this.f1074E = new HashMap();
        this.f1076F = 0L;
        this.f1078G = 1.0f;
        this.f1080H = 0.0f;
        this.f1082I = 0.0f;
        this.f1085K = 0.0f;
        this.f1087M = false;
        this.f1089O = 0;
        this.f1091Q = false;
        this.f1092R = new C0028a();
        this.f1093S = new C0492q(this);
        this.f1097W = false;
        this.f1102e0 = false;
        this.f1103f0 = null;
        this.f1104g0 = null;
        this.f1105h0 = null;
        this.f1106i0 = null;
        this.f1107j0 = 0;
        this.f1108k0 = -1L;
        this.f1109l0 = 0.0f;
        this.f1110m0 = 0;
        this.f1111n0 = 0.0f;
        this.f1112o0 = false;
        this.f1123w0 = new C2069e(1);
        this.f1125x0 = false;
        this.f1129z0 = null;
        new HashMap();
        this.f1067A0 = new Rect();
        this.f1069B0 = false;
        this.f1071C0 = EnumC0498w.f2775c;
        this.f1073D0 = new C0494s(this);
        this.f1075E0 = false;
        this.f1077F0 = new RectF();
        this.f1079G0 = null;
        this.f1081H0 = null;
        this.f1083I0 = new ArrayList();
        m706y(null);
    }

    /* renamed from: p */
    public static Rect m691p(MotionLayout motionLayout, C2125e c2125e) {
        Rect rect = motionLayout.f1067A0;
        rect.top = c2125e.m4720t();
        rect.left = c2125e.m4719s();
        rect.right = c2125e.m4718r() + rect.left;
        rect.bottom = c2125e.m4714l() + rect.top;
        return rect;
    }

    /* renamed from: A */
    public final void m692A() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if (this.f1088N == null && ((copyOnWriteArrayList = this.f1106i0) == null || copyOnWriteArrayList.isEmpty())) {
            return;
        }
        ArrayList arrayList = this.f1083I0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            Integer num = (Integer) obj;
            InterfaceC0497v interfaceC0497v = this.f1088N;
            if (interfaceC0497v != null) {
                interfaceC0497v.mo674a(num.intValue());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f1106i0;
            if (copyOnWriteArrayList2 != null) {
                Iterator it = copyOnWriteArrayList2.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0497v) it.next()).mo674a(num.intValue());
                }
            }
        }
        arrayList.clear();
    }

    /* renamed from: B */
    public final void m693B() {
        this.f1073D0.m1682f();
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00be  */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m694C(float r14, float r15, int r16) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.m694C(float, float, int):void");
    }

    /* renamed from: D */
    public final void m695D(int i7) {
        C0683m c0683m;
        if (!super.isAttachedToWindow()) {
            if (this.f1127y0 == null) {
                this.f1127y0 = new C0496u(this);
            }
            this.f1127y0.f2773d = i7;
            return;
        }
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null && (c0683m = c0470a0.f2566b) != null) {
            int i8 = this.f1128z;
            float f7 = -1;
            C0717u c0717u = (C0717u) ((SparseArray) c0683m.f4317d).get(i7);
            if (c0717u == null) {
                i8 = i7;
            } else {
                ArrayList arrayList = c0717u.f4609b;
                int i9 = c0717u.f4610c;
                if (f7 != -1.0f && f7 != -1.0f) {
                    int size = arrayList.size();
                    C0718v c0718v = null;
                    int i10 = 0;
                    while (true) {
                        if (i10 < size) {
                            Object obj = arrayList.get(i10);
                            i10++;
                            C0718v c0718v2 = (C0718v) obj;
                            if (c0718v2.m2284a(f7, f7)) {
                                if (i8 == c0718v2.f4615e) {
                                    break;
                                } else {
                                    c0718v = c0718v2;
                                }
                            }
                        } else if (c0718v != null) {
                            i8 = c0718v.f4615e;
                        }
                    }
                } else if (i9 != i8) {
                    int size2 = arrayList.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        Object obj2 = arrayList.get(i11);
                        i11++;
                        if (i8 == ((C0718v) obj2).f4615e) {
                            break;
                        }
                    }
                    i8 = i9;
                }
            }
            if (i8 != -1) {
                i7 = i8;
            }
        }
        int i12 = this.f1128z;
        if (i12 == i7) {
            return;
        }
        if (this.f1126y == i7) {
            m698q(0.0f);
            return;
        }
        if (this.f1066A == i7) {
            m698q(1.0f);
            return;
        }
        this.f1066A = i7;
        if (i12 != -1) {
            setTransition(i12, i7);
            m698q(1.0f);
            this.f1082I = 0.0f;
            m698q(1.0f);
            this.f1129z0 = null;
            return;
        }
        this.f1091Q = false;
        this.f1085K = 1.0f;
        this.f1080H = 0.0f;
        this.f1082I = 0.0f;
        this.f1084J = getNanoTime();
        this.f1076F = getNanoTime();
        this.f1086L = false;
        this.f1120v = null;
        this.f1078G = this.f1118u.m1623c() / 1000.0f;
        this.f1126y = -1;
        this.f1118u.m1634n(-1, this.f1066A);
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        HashMap map = this.f1074E;
        map.clear();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            map.put(childAt, new C0489n(childAt));
            sparseArray.put(childAt.getId(), (C0489n) map.get(childAt));
        }
        this.f1087M = true;
        C0710n c0710nM1622b = this.f1118u.m1622b(i7);
        C0494s c0494s = this.f1073D0;
        c0494s.m1681e(null, c0710nM1622b);
        m693B();
        c0494s.m1679a();
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            View childAt2 = getChildAt(i14);
            C0489n c0489n = (C0489n) map.get(childAt2);
            if (c0489n != null) {
                C0499x c0499x = c0489n.f2720f;
                c0499x.f2783e = 0.0f;
                c0499x.f2784f = 0.0f;
                c0499x.m1689d(childAt2.getX(), childAt2.getY(), childAt2.getWidth(), childAt2.getHeight());
                C0487l c0487l = c0489n.f2722h;
                c0487l.getClass();
                childAt2.getX();
                childAt2.getY();
                childAt2.getWidth();
                childAt2.getHeight();
                c0487l.f2691e = childAt2.getVisibility();
                c0487l.f2689c = childAt2.getVisibility() != 0 ? 0.0f : childAt2.getAlpha();
                c0487l.f2692f = childAt2.getElevation();
                c0487l.f2693g = childAt2.getRotation();
                c0487l.f2694h = childAt2.getRotationX();
                c0487l.f2695i = childAt2.getRotationY();
                c0487l.f2696j = childAt2.getScaleX();
                c0487l.f2697k = childAt2.getScaleY();
                c0487l.f2698l = childAt2.getPivotX();
                c0487l.f2699m = childAt2.getPivotY();
                c0487l.f2700n = childAt2.getTranslationX();
                c0487l.f2701o = childAt2.getTranslationY();
                c0487l.f2702p = childAt2.getTranslationZ();
            }
        }
        int width = getWidth();
        int height = getHeight();
        if (this.f1105h0 != null) {
            for (int i15 = 0; i15 < childCount; i15++) {
                C0489n c0489n2 = (C0489n) map.get(getChildAt(i15));
                if (c0489n2 != null) {
                    this.f1118u.m1626f(c0489n2);
                }
            }
            ArrayList arrayList2 = this.f1105h0;
            int size3 = arrayList2.size();
            int i16 = 0;
            while (i16 < size3) {
                Object obj3 = arrayList2.get(i16);
                i16++;
                ((MotionHelper) obj3).mo688r(this, map);
            }
            for (int i17 = 0; i17 < childCount; i17++) {
                C0489n c0489n3 = (C0489n) map.get(getChildAt(i17));
                if (c0489n3 != null) {
                    c0489n3.m1671h(width, height, getNanoTime());
                }
            }
        } else {
            for (int i18 = 0; i18 < childCount; i18++) {
                C0489n c0489n4 = (C0489n) map.get(getChildAt(i18));
                if (c0489n4 != null) {
                    this.f1118u.m1626f(c0489n4);
                    c0489n4.m1671h(width, height, getNanoTime());
                }
            }
        }
        C0501z c0501z = this.f1118u.f2567c;
        float f8 = c0501z != null ? c0501z.f2809i : 0.0f;
        if (f8 != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i19 = 0; i19 < childCount; i19++) {
                C0499x c0499x2 = ((C0489n) map.get(getChildAt(i19))).f2721g;
                float f9 = c0499x2.f2786h + c0499x2.f2785g;
                fMin = Math.min(fMin, f9);
                fMax = Math.max(fMax, f9);
            }
            for (int i20 = 0; i20 < childCount; i20++) {
                C0489n c0489n5 = (C0489n) map.get(getChildAt(i20));
                C0499x c0499x3 = c0489n5.f2721g;
                float f10 = c0499x3.f2785g;
                float f11 = c0499x3.f2786h;
                c0489n5.f2728n = 1.0f / (1.0f - f8);
                c0489n5.f2727m = f8 - ((((f10 + f11) - fMin) * f8) / (fMax - fMin));
            }
        }
        this.f1080H = 0.0f;
        this.f1082I = 0.0f;
        this.f1087M = true;
        invalidate();
    }

    /* renamed from: E */
    public final void m696E(int i7, C0710n c0710n) {
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null) {
            c0470a0.f2571g.put(i7, c0710n);
        }
        this.f1073D0.m1681e(this.f1118u.m1622b(this.f1126y), this.f1118u.m1622b(this.f1066A));
        m693B();
        if (this.f1128z == i7) {
            c0710n.m2276b(this);
        }
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: a */
    public final void mo200a(View view, View view2, int i7, int i8) {
        this.f1100c0 = getNanoTime();
        this.f1101d0 = 0.0f;
        this.f1098a0 = 0.0f;
        this.f1099b0 = 0.0f;
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: b */
    public final void mo201b(View view, int i7, int i8, int[] iArr, int i9) throws Resources.NotFoundException {
        C0501z c0501z;
        boolean z6;
        float f7;
        C0474c0 c0474c0;
        float f8;
        C0474c0 c0474c02;
        C0474c0 c0474c03;
        C0474c0 c0474c04;
        int i10;
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 == null || (c0501z = c0470a0.f2567c) == null || (z6 = c0501z.f2815o)) {
            return;
        }
        int i11 = -1;
        if (z6 || (c0474c04 = c0501z.f2812l) == null || (i10 = c0474c04.f2599e) == -1 || view.getId() == i10) {
            C0501z c0501z2 = c0470a0.f2567c;
            if ((c0501z2 == null || (c0474c03 = c0501z2.f2812l) == null) ? false : c0474c03.f2615u) {
                C0474c0 c0474c05 = c0501z.f2812l;
                if (c0474c05 != null && (c0474c05.f2617w & 4) != 0) {
                    i11 = i8;
                }
                float f9 = this.f1080H;
                if ((f9 == 1.0f || f9 == 0.0f) && view.canScrollVertically(i11)) {
                    return;
                }
            }
            C0474c0 c0474c06 = c0501z.f2812l;
            if (c0474c06 == null || (c0474c06.f2617w & 1) == 0) {
                f7 = 0.0f;
            } else {
                float f10 = i7;
                float f11 = i8;
                C0501z c0501z3 = c0470a0.f2567c;
                if (c0501z3 == null || (c0474c02 = c0501z3.f2812l) == null) {
                    f7 = 0.0f;
                    f8 = 0.0f;
                } else {
                    float[] fArr = c0474c02.f2608n;
                    f7 = 0.0f;
                    c0474c02.f2612r.m703v(c0474c02.f2598d, c0474c02.f2612r.getProgress(), c0474c02.f2602h, c0474c02.f2601g, fArr);
                    float f12 = c0474c02.f2605k;
                    if (f12 != 0.0f) {
                        if (fArr[0] == 0.0f) {
                            fArr[0] = 1.0E-7f;
                        }
                        f8 = (f10 * f12) / fArr[0];
                    } else {
                        if (fArr[1] == 0.0f) {
                            fArr[1] = 1.0E-7f;
                        }
                        f8 = (f11 * c0474c02.f2606l) / fArr[1];
                    }
                }
                float f13 = this.f1082I;
                if ((f13 <= f7 && f8 < f7) || (f13 >= 1.0f && f8 > f7)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new RunnableC0491p((ViewGroup) view, 0));
                    return;
                }
            }
            float f14 = this.f1080H;
            long nanoTime = getNanoTime();
            float f15 = i7;
            this.f1098a0 = f15;
            float f16 = i8;
            this.f1099b0 = f16;
            this.f1101d0 = (float) ((nanoTime - this.f1100c0) * 1.0E-9d);
            this.f1100c0 = nanoTime;
            C0501z c0501z4 = c0470a0.f2567c;
            if (c0501z4 != null && (c0474c0 = c0501z4.f2812l) != null) {
                float[] fArr2 = c0474c0.f2608n;
                MotionLayout motionLayout = c0474c0.f2612r;
                float progress = motionLayout.getProgress();
                if (!c0474c0.f2607m) {
                    c0474c0.f2607m = true;
                    motionLayout.setProgress(progress);
                }
                c0474c0.f2612r.m703v(c0474c0.f2598d, progress, c0474c0.f2602h, c0474c0.f2601g, fArr2);
                if (Math.abs((c0474c0.f2606l * fArr2[1]) + (c0474c0.f2605k * fArr2[0])) < 0.01d) {
                    fArr2[0] = 0.01f;
                    fArr2[1] = 0.01f;
                }
                float f17 = c0474c0.f2605k;
                float fMax = Math.max(Math.min(progress + (f17 != f7 ? (f15 * f17) / fArr2[0] : (f16 * c0474c0.f2606l) / fArr2[1]), 1.0f), f7);
                if (fMax != motionLayout.getProgress()) {
                    motionLayout.setProgress(fMax);
                }
            }
            if (f14 != this.f1080H) {
                iArr[0] = i7;
                iArr[1] = i8;
            }
            m700s(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f1097W = true;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int i7;
        C0499x c0499x;
        ArrayList arrayList;
        int i8;
        int i9;
        int i10;
        Paint paint;
        Paint paint2;
        Paint paint3;
        int i11;
        C0489n c0489n;
        Paint paint4;
        int i12;
        float fMin;
        Paint paint5;
        Paint paint6;
        double dMo4622a;
        Paint paint7;
        float f7;
        C0482g0 c0482g0;
        ArrayList arrayList2 = this.f1105h0;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList2.get(i13);
                i13++;
                ((MotionHelper) obj).getClass();
            }
        }
        m700s(false);
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null && (c0482g0 = c0470a0.f2581q) != null) {
            ArrayList arrayList3 = (ArrayList) c0482g0.f2677e;
            ArrayList arrayList4 = (ArrayList) c0482g0.f2676d;
            if (arrayList4 != null) {
                int size2 = arrayList4.size();
                int i14 = 0;
                while (i14 < size2) {
                    Object obj2 = arrayList4.get(i14);
                    i14++;
                    ((C0476d0) obj2).m1644a();
                }
                ((ArrayList) c0482g0.f2676d).removeAll(arrayList3);
                arrayList3.clear();
                if (((ArrayList) c0482g0.f2676d).isEmpty()) {
                    c0482g0.f2676d = null;
                }
            }
        }
        super.dispatchDraw(canvas);
        if (this.f1118u == null) {
            return;
        }
        if ((this.f1089O & 1) == 1 && !isInEditMode()) {
            this.f1107j0++;
            long nanoTime = getNanoTime();
            long j7 = this.f1108k0;
            if (j7 != -1) {
                if (nanoTime - j7 > 200000000) {
                    this.f1109l0 = ((int) ((this.f1107j0 / (r10 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f1107j0 = 0;
                    this.f1108k0 = nanoTime;
                }
            } else {
                this.f1108k0 = nanoTime;
            }
            Paint paint8 = new Paint();
            paint8.setTextSize(42.0f);
            float progress = ((int) (getProgress() * 1000.0f)) / 10.0f;
            StringBuilder sb = new StringBuilder();
            sb.append(this.f1109l0);
            sb.append(" fps ");
            int i15 = this.f1126y;
            String strM152l = AbstractC0068h.m152l(sb, i15 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i15), " -> ");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM152l);
            int i16 = this.f1066A;
            sb2.append(i16 == -1 ? "UNDEFINED" : getContext().getResources().getResourceEntryName(i16));
            sb2.append(" (progress: ");
            sb2.append(progress);
            sb2.append(" ) state=");
            int i17 = this.f1128z;
            sb2.append(i17 == -1 ? "undefined" : i17 != -1 ? getContext().getResources().getResourceEntryName(i17) : "UNDEFINED");
            String string = sb2.toString();
            paint8.setColor(-16777216);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint8);
            paint8.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint8);
        }
        if (this.f1089O > 1) {
            if (this.f1090P == null) {
                this.f1090P = new C0493r(this);
            }
            C0493r c0493r = this.f1090P;
            int iM1623c = this.f1118u.m1623c();
            int i18 = this.f1089O;
            Paint paint9 = c0493r.f2753g;
            Paint paint10 = c0493r.f2752f;
            Paint paint11 = c0493r.f2755i;
            int i19 = c0493r.f2759m;
            Paint paint12 = c0493r.f2751e;
            MotionLayout motionLayout = c0493r.f2760n;
            i7 = 0;
            HashMap map = this.f1074E;
            if (map != null && map.size() != 0) {
                canvas.save();
                if (!motionLayout.isInEditMode() && (i18 & 1) == 2) {
                    String str = motionLayout.getContext().getResources().getResourceName(motionLayout.f1066A) + ":" + motionLayout.getProgress();
                    canvas.drawText(str, 10.0f, motionLayout.getHeight() - 30, c0493r.f2754h);
                    canvas.drawText(str, 11.0f, motionLayout.getHeight() - 29, paint12);
                }
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    C0489n c0489n2 = (C0489n) it.next();
                    C0499x c0499x2 = c0489n2.f2720f;
                    ArrayList arrayList5 = c0489n2.f2735u;
                    int iMax = c0499x2.f2782d;
                    int size3 = arrayList5.size();
                    Iterator it2 = it;
                    for (int i20 = 0; i20 < size3; i20++) {
                        iMax = Math.max(iMax, ((C0499x) arrayList5.get(i20)).f2782d);
                    }
                    int iMax2 = Math.max(iMax, c0489n2.f2721g.f2782d);
                    if (i18 > 0 && iMax2 == 0) {
                        iMax2 = 1;
                    }
                    if (iMax2 == 0) {
                        it = it2;
                    } else {
                        float[] fArr = c0493r.f2749c;
                        int[] iArr = c0493r.f2748b;
                        if (fArr != null) {
                            double[] dArrMo3802K = c0489n2.f2724j[0].mo3802K();
                            i8 = iM1623c;
                            if (iArr != null) {
                                i9 = i18;
                                int i21 = 0;
                                int i22 = 0;
                                for (int size4 = arrayList5.size(); i21 < size4; size4 = size4) {
                                    Object obj3 = arrayList5.get(i21);
                                    i21++;
                                    iArr[i22] = ((C0499x) obj3).f2795q;
                                    i22++;
                                }
                            } else {
                                i9 = i18;
                            }
                            int i23 = 0;
                            int i24 = 0;
                            while (i23 < dArrMo3802K.length) {
                                double[] dArr = dArrMo3802K;
                                c0489n2.f2724j[0].mo3798C(dArrMo3802K[i23], c0489n2.f2730p);
                                c0489n2.f2720f.m1688c(dArr[i23], c0489n2.f2729o, c0489n2.f2730p, fArr, i24);
                                i24 += 2;
                                i23++;
                                c0499x2 = c0499x2;
                                arrayList5 = arrayList5;
                                dArrMo3802K = dArr;
                            }
                            c0499x = c0499x2;
                            arrayList = arrayList5;
                            i10 = i24 / 2;
                        } else {
                            c0499x = c0499x2;
                            arrayList = arrayList5;
                            i8 = iM1623c;
                            i9 = i18;
                            i10 = 0;
                        }
                        c0493r.f2757k = i10;
                        if (iMax2 >= 1) {
                            int i25 = i8 / 16;
                            float[] fArr2 = c0493r.f2747a;
                            if (fArr2 == null || fArr2.length != i25 * 2) {
                                c0493r.f2747a = new float[i25 * 2];
                                c0493r.f2750d = new Path();
                            }
                            float f8 = i19;
                            canvas.translate(f8, f8);
                            paint12.setColor(1996488704);
                            paint11.setColor(1996488704);
                            paint10.setColor(1996488704);
                            paint9.setColor(1996488704);
                            float[] fArr3 = c0493r.f2747a;
                            float f9 = 1.0f / (i25 - 1);
                            HashMap map2 = c0489n2.f2739y;
                            float f10 = 1.0f;
                            AbstractC0038k abstractC0038k = map2 == null ? null : (AbstractC0038k) map2.get("translationX");
                            HashMap map3 = c0489n2.f2739y;
                            AbstractC0038k abstractC0038k2 = map3 == null ? null : (AbstractC0038k) map3.get("translationY");
                            C0499x c0499x3 = c0499x;
                            HashMap map4 = c0489n2.f2740z;
                            AbstractC0033f abstractC0033f = map4 == null ? null : (AbstractC0033f) map4.get("translationX");
                            HashMap map5 = c0489n2.f2740z;
                            AbstractC0033f abstractC0033f2 = map5 == null ? null : (AbstractC0033f) map5.get("translationY");
                            int i26 = 0;
                            while (true) {
                                float f11 = Float.NaN;
                                if (i26 >= i25) {
                                    break;
                                }
                                float f12 = i26 * f9;
                                float f13 = c0489n2.f2728n;
                                if (f13 != f10) {
                                    float f14 = c0489n2.f2727m;
                                    if (f12 < f14) {
                                        f7 = f14;
                                        fMin = 0.0f;
                                    } else {
                                        f7 = f14;
                                        fMin = f12;
                                    }
                                    paint4 = paint11;
                                    i12 = i19;
                                    if (fMin > f7 && fMin < 1.0d) {
                                        fMin = Math.min((fMin - f7) * f13, f10);
                                    }
                                } else {
                                    paint4 = paint11;
                                    i12 = i19;
                                    fMin = f12;
                                }
                                double d7 = fMin;
                                int i27 = i25;
                                C0499x c0499x4 = c0499x3;
                                C2069e c2069e = c0499x4.f2781c;
                                int size5 = arrayList.size();
                                int i28 = i26;
                                int i29 = 0;
                                float f15 = 0.0f;
                                while (i29 < size5) {
                                    int i30 = size5;
                                    Object obj4 = arrayList.get(i29);
                                    int i31 = i29 + 1;
                                    C0499x c0499x5 = (C0499x) obj4;
                                    C2069e c2069e2 = c0499x5.f2781c;
                                    if (c2069e2 != null) {
                                        float f16 = c0499x5.f2783e;
                                        if (f16 < fMin) {
                                            f15 = f16;
                                            c2069e = c2069e2;
                                        } else if (Float.isNaN(f11)) {
                                            f11 = c0499x5.f2783e;
                                        }
                                    }
                                    size5 = i30;
                                    i29 = i31;
                                }
                                if (c2069e != null) {
                                    if (Float.isNaN(f11)) {
                                        f11 = 1.0f;
                                    }
                                    paint5 = paint9;
                                    paint6 = paint10;
                                    dMo4622a = (((float) c2069e.mo4622a((fMin - f15) / r21)) * (f11 - f15)) + f15;
                                } else {
                                    paint5 = paint9;
                                    paint6 = paint10;
                                    dMo4622a = d7;
                                }
                                c0489n2.f2724j[0].mo3798C(dMo4622a, c0489n2.f2730p);
                                C2066b c2066b = c0489n2.f2725k;
                                if (c2066b != null) {
                                    double[] dArr2 = c0489n2.f2730p;
                                    paint7 = paint5;
                                    if (dArr2.length > 0) {
                                        c2066b.mo3798C(dMo4622a, dArr2);
                                    }
                                } else {
                                    paint7 = paint5;
                                }
                                int i32 = i28 * 2;
                                c0489n2.f2720f.m1688c(dMo4622a, c0489n2.f2729o, c0489n2.f2730p, fArr3, i32);
                                if (abstractC0033f != null) {
                                    fArr3[i32] = abstractC0033f.m116a(fMin) + fArr3[i32];
                                } else if (abstractC0038k != null) {
                                    fArr3[i32] = abstractC0038k.m122a(fMin) + fArr3[i32];
                                }
                                if (abstractC0033f2 != null) {
                                    int i33 = i32 + 1;
                                    fArr3[i33] = abstractC0033f2.m116a(fMin) + fArr3[i33];
                                } else if (abstractC0038k2 != null) {
                                    int i34 = i32 + 1;
                                    fArr3[i34] = abstractC0038k2.m122a(fMin) + fArr3[i34];
                                }
                                i26 = i28 + 1;
                                c0499x3 = c0499x4;
                                paint11 = paint4;
                                i19 = i12;
                                i25 = i27;
                                paint10 = paint6;
                                paint9 = paint7;
                                f10 = 1.0f;
                            }
                            C0499x c0499x6 = c0499x3;
                            c0493r.m1672a(canvas, iMax2, c0493r.f2757k, c0489n2);
                            paint12.setColor(-21965);
                            Paint paint13 = paint10;
                            paint13.setColor(-2067046);
                            paint3 = paint11;
                            paint3.setColor(-2067046);
                            paint = paint9;
                            paint.setColor(-13391360);
                            int i35 = i19;
                            float f17 = -i35;
                            canvas.translate(f17, f17);
                            c0493r.m1672a(canvas, iMax2, c0493r.f2757k, c0489n2);
                            char c7 = 5;
                            if (iMax2 == 5) {
                                float[] fArr4 = c0493r.f2756j;
                                c0493r.f2750d.reset();
                                int i36 = 0;
                                while (i36 <= 50) {
                                    char c8 = c7;
                                    c0489n2.f2724j[0].mo3798C(c0489n2.m1666b(i36 / 50, null), c0489n2.f2730p);
                                    int[] iArr2 = c0489n2.f2729o;
                                    double[] dArr3 = c0489n2.f2730p;
                                    float f18 = c0499x6.f2785g;
                                    float fCos = c0499x6.f2786h;
                                    float f19 = c0499x6.f2787i;
                                    int i37 = i35;
                                    float f20 = c0499x6.f2788j;
                                    float[] fArr5 = fArr4;
                                    int i38 = 0;
                                    while (true) {
                                        c0489n = c0489n2;
                                        if (i38 >= iArr2.length) {
                                            break;
                                        }
                                        Paint paint14 = paint13;
                                        float f21 = (float) dArr3[i38];
                                        int i39 = iArr2[i38];
                                        if (i39 == 1) {
                                            f18 = f21;
                                        } else if (i39 == 2) {
                                            fCos = f21;
                                        } else if (i39 == 3) {
                                            f19 = f21;
                                        } else if (i39 == 4) {
                                            f20 = f21;
                                        }
                                        i38++;
                                        c0489n2 = c0489n;
                                        paint13 = paint14;
                                    }
                                    Paint paint15 = paint13;
                                    if (c0499x6.f2793o != null) {
                                        double d8 = 0.0f;
                                        double d9 = f18;
                                        double d10 = fCos;
                                        float fSin = (float) (((Math.sin(d10) * d9) + d8) - (f19 / 2.0f));
                                        fCos = (float) ((d8 - (Math.cos(d10) * d9)) - (f20 / 2.0f));
                                        f18 = fSin;
                                    }
                                    float f22 = f19 + f18;
                                    float f23 = fCos + f20;
                                    Float.isNaN(Float.NaN);
                                    Float.isNaN(Float.NaN);
                                    float f24 = f18 + 0.0f;
                                    float f25 = fCos + 0.0f;
                                    float f26 = f22 + 0.0f;
                                    float f27 = f23 + 0.0f;
                                    fArr5[0] = f24;
                                    fArr5[1] = f25;
                                    fArr5[2] = f26;
                                    fArr5[3] = f25;
                                    fArr5[4] = f26;
                                    fArr5[c8] = f27;
                                    fArr5[6] = f24;
                                    fArr5[7] = f27;
                                    c0493r.f2750d.moveTo(f24, f25);
                                    c0493r.f2750d.lineTo(fArr5[2], fArr5[3]);
                                    c0493r.f2750d.lineTo(fArr5[4], fArr5[c8]);
                                    c0493r.f2750d.lineTo(fArr5[6], fArr5[7]);
                                    c0493r.f2750d.close();
                                    i36++;
                                    c7 = c8;
                                    fArr4 = fArr5;
                                    c0489n2 = c0489n;
                                    i35 = i37;
                                    paint13 = paint15;
                                }
                                i11 = i35;
                                paint2 = paint13;
                                paint12.setColor(1140850688);
                                canvas.translate(2.0f, 2.0f);
                                canvas.drawPath(c0493r.f2750d, paint12);
                                canvas.translate(-2.0f, -2.0f);
                                paint12.setColor(-65536);
                                canvas.drawPath(c0493r.f2750d, paint12);
                                paint11 = paint3;
                                paint9 = paint;
                                it = it2;
                                iM1623c = i8;
                                i18 = i9;
                                i19 = i11;
                                paint10 = paint2;
                            } else {
                                i11 = i35;
                                paint2 = paint13;
                            }
                        } else {
                            paint = paint9;
                            paint2 = paint10;
                            paint3 = paint11;
                            i11 = i19;
                        }
                        paint11 = paint3;
                        paint9 = paint;
                        it = it2;
                        iM1623c = i8;
                        i18 = i9;
                        i19 = i11;
                        paint10 = paint2;
                    }
                }
                canvas.restore();
            }
        } else {
            i7 = 0;
        }
        ArrayList arrayList6 = this.f1105h0;
        if (arrayList6 != null) {
            int size6 = arrayList6.size();
            int i40 = i7;
            while (i40 < size6) {
                Object obj5 = arrayList6.get(i40);
                i40++;
                ((MotionHelper) obj5).getClass();
            }
        }
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: g */
    public final void mo205g(int i7, View view) throws Resources.NotFoundException {
        C0474c0 c0474c0;
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null) {
            float f7 = this.f1101d0;
            if (f7 == 0.0f) {
                return;
            }
            float f8 = this.f1098a0 / f7;
            float f9 = this.f1099b0 / f7;
            C0501z c0501z = c0470a0.f2567c;
            if (c0501z == null || (c0474c0 = c0501z.f2812l) == null) {
                return;
            }
            float[] fArr = c0474c0.f2608n;
            c0474c0.f2607m = false;
            MotionLayout motionLayout = c0474c0.f2612r;
            float progress = motionLayout.getProgress();
            c0474c0.f2612r.m703v(c0474c0.f2598d, progress, c0474c0.f2602h, c0474c0.f2601g, fArr);
            float f10 = c0474c0.f2605k;
            float f11 = f10 != 0.0f ? (f8 * f10) / fArr[0] : (f9 * c0474c0.f2606l) / fArr[1];
            if (!Float.isNaN(f11)) {
                progress += f11 / 3.0f;
            }
            if (progress != 0.0f) {
                boolean z6 = progress != 1.0f;
                int i8 = c0474c0.f2597c;
                if ((i8 != 3) && z6) {
                    motionLayout.m694C(((double) progress) >= 0.5d ? 1.0f : 0.0f, f11, i8);
                }
            }
        }
    }

    public int[] getConstraintSetIds() {
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 == null) {
            return null;
        }
        SparseArray sparseArray = c0470a0.f2571g;
        int size = sparseArray.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < size; i7++) {
            iArr[i7] = sparseArray.keyAt(i7);
        }
        return iArr;
    }

    public int getCurrentState() {
        return this.f1128z;
    }

    public ArrayList<C0501z> getDefinedTransitions() {
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 == null) {
            return null;
        }
        return c0470a0.f2568d;
    }

    public C0469a getDesignTool() {
        if (this.f1094T == null) {
            this.f1094T = new C0469a();
        }
        return this.f1094T;
    }

    public int getEndState() {
        return this.f1066A;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f1082I;
    }

    public C0470a0 getScene() {
        return this.f1118u;
    }

    public int getStartState() {
        return this.f1126y;
    }

    public float getTargetPosition() {
        return this.f1085K;
    }

    public Bundle getTransitionState() {
        if (this.f1127y0 == null) {
            this.f1127y0 = new C0496u(this);
        }
        C0496u c0496u = this.f1127y0;
        MotionLayout motionLayout = c0496u.f2774e;
        c0496u.f2773d = motionLayout.f1066A;
        c0496u.f2772c = motionLayout.f1126y;
        c0496u.f2771b = motionLayout.getVelocity();
        c0496u.f2770a = motionLayout.getProgress();
        C0496u c0496u2 = this.f1127y0;
        c0496u2.getClass();
        Bundle bundle = new Bundle();
        bundle.putFloat("motion.progress", c0496u2.f2770a);
        bundle.putFloat("motion.velocity", c0496u2.f2771b);
        bundle.putInt("motion.StartState", c0496u2.f2772c);
        bundle.putInt("motion.EndState", c0496u2.f2773d);
        return bundle;
    }

    public long getTransitionTimeMs() {
        if (this.f1118u != null) {
            this.f1078G = r0.m1623c() / 1000.0f;
        }
        return (long) (this.f1078G * 1000.0f);
    }

    public float getVelocity() {
        return this.f1124x;
    }

    @Override // p151t2.InterfaceC1932v
    /* renamed from: h */
    public final void mo206h(View view, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        if (this.f1097W || i7 != 0 || i8 != 0) {
            iArr[0] = iArr[0] + i9;
            iArr[1] = iArr[1] + i10;
        }
        this.f1097W = false;
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: j */
    public final boolean mo208j(View view, View view2, int i7, int i8) {
        C0501z c0501z;
        C0474c0 c0474c0;
        C0470a0 c0470a0 = this.f1118u;
        return (c0470a0 == null || (c0501z = c0470a0.f2567c) == null || (c0474c0 = c0501z.f2812l) == null || (c0474c0.f2617w & 2) != 0) ? false : true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: l */
    public final void mo697l(int i7) {
        this.f1253m = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C0501z c0501z;
        int i7;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            display.getRotation();
        }
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null && (i7 = this.f1128z) != -1) {
            C0710n c0710nM1622b = c0470a0.m1622b(i7);
            C0470a0 c0470a02 = this.f1118u;
            SparseArray sparseArray = c0470a02.f2571g;
            int i8 = 0;
            loop0: for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                int iKeyAt = sparseArray.keyAt(i9);
                SparseIntArray sparseIntArray = c0470a02.f2573i;
                int i10 = sparseIntArray.get(iKeyAt);
                int size = sparseIntArray.size();
                while (i10 > 0) {
                    if (i10 == iKeyAt) {
                        break loop0;
                    }
                    int i11 = size - 1;
                    if (size < 0) {
                        break loop0;
                    }
                    i10 = sparseIntArray.get(i10);
                    size = i11;
                }
                c0470a02.m1633m(iKeyAt, this);
            }
            ArrayList arrayList = this.f1105h0;
            if (arrayList != null) {
                int size2 = arrayList.size();
                while (i8 < size2) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    ((MotionHelper) obj).getClass();
                }
            }
            if (c0710nM1622b != null) {
                c0710nM1622b.m2276b(this);
            }
            this.f1126y = this.f1128z;
        }
        m707z();
        C0496u c0496u = this.f1127y0;
        if (c0496u != null) {
            if (this.f1069B0) {
                post(new RunnableC0491p(this, 1));
                return;
            } else {
                c0496u.m1684a();
                return;
            }
        }
        C0470a0 c0470a03 = this.f1118u;
        if (c0470a03 == null || (c0501z = c0470a03.f2567c) == null || c0501z.f2814n != 4) {
            return;
        }
        m698q(1.0f);
        this.f1129z0 = null;
        setState(EnumC0498w.f2776d);
        setState(EnumC0498w.f2777e);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ed, code lost:
    
        if (r10 == 0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f0, code lost:
    
        r20 = r3;
        r22 = r6;
        r25 = r8;
        r23 = r9;
        r18 = r10;
        r19 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0102, code lost:
    
        if (r10 == 1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:161:0x044d  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1249
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) throws Throwable {
        MotionLayout motionLayout;
        this.f1125x0 = true;
        try {
            if (this.f1118u == null) {
                super.onLayout(z6, i7, i8, i9, i10);
                this.f1125x0 = false;
                return;
            }
            motionLayout = this;
            int i11 = i9 - i7;
            int i12 = i10 - i8;
            try {
                if (motionLayout.f1095U != i11 || motionLayout.f1096V != i12) {
                    m693B();
                    m700s(true);
                }
                motionLayout.f1095U = i11;
                motionLayout.f1096V = i12;
                motionLayout.f1125x0 = false;
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                motionLayout.f1125x0 = false;
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            motionLayout = this;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        boolean z6;
        if (this.f1118u == null) {
            super.onMeasure(i7, i8);
            return;
        }
        boolean z7 = true;
        boolean z8 = (this.f1068B == i7 && this.f1070C == i8) ? false : true;
        if (this.f1075E0) {
            this.f1075E0 = false;
            m707z();
            m692A();
            z8 = true;
        }
        if (this.f1250j) {
            z8 = true;
        }
        this.f1068B = i7;
        this.f1070C = i8;
        int iM1628h = this.f1118u.m1628h();
        C0501z c0501z = this.f1118u.f2567c;
        int i9 = c0501z == null ? -1 : c0501z.f2803c;
        C0494s c0494s = this.f1073D0;
        if ((!z8 && iM1628h == c0494s.f2765e && i9 == c0494s.f2766f) || this.f1126y == -1) {
            if (z8) {
                super.onMeasure(i7, i8);
            }
            z6 = true;
        } else {
            super.onMeasure(i7, i8);
            c0494s.m1681e(this.f1118u.m1622b(iM1628h), this.f1118u.m1622b(i9));
            c0494s.m1682f();
            c0494s.f2765e = iM1628h;
            c0494s.f2766f = i9;
            z6 = false;
        }
        if (this.f1112o0 || z6) {
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingRight = getPaddingRight() + getPaddingLeft();
            C2126f c2126f = this.f1245e;
            int iM4718r = c2126f.m4718r() + paddingRight;
            int iM4714l = c2126f.m4714l() + paddingBottom;
            int i10 = this.f1117t0;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                iM4718r = (int) ((this.f1121v0 * (this.f1115r0 - r2)) + this.f1113p0);
                requestLayout();
            }
            int i11 = this.f1119u0;
            if (i11 == Integer.MIN_VALUE || i11 == 0) {
                iM4714l = (int) ((this.f1121v0 * (this.f1116s0 - r1)) + this.f1114q0);
                requestLayout();
            }
            setMeasuredDimension(iM4718r, iM4714l);
        }
        float fSignum = Math.signum(this.f1085K - this.f1082I);
        long nanoTime = getNanoTime();
        AbstractInterpolatorC0490o abstractInterpolatorC0490o = this.f1120v;
        float interpolation = this.f1082I + (!(abstractInterpolatorC0490o instanceof C0028a) ? (((nanoTime - this.f1084J) * fSignum) * 1.0E-9f) / this.f1078G : 0.0f);
        if (this.f1086L) {
            interpolation = this.f1085K;
        }
        if ((fSignum <= 0.0f || interpolation < this.f1085K) && (fSignum > 0.0f || interpolation > this.f1085K)) {
            z7 = false;
        } else {
            interpolation = this.f1085K;
        }
        if (abstractInterpolatorC0490o != null && !z7) {
            interpolation = this.f1091Q ? abstractInterpolatorC0490o.getInterpolation((nanoTime - this.f1076F) * 1.0E-9f) : abstractInterpolatorC0490o.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f1085K) || (fSignum <= 0.0f && interpolation <= this.f1085K)) {
            interpolation = this.f1085K;
        }
        this.f1121v0 = interpolation;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator = this.f1122w;
        if (interpolator != null) {
            interpolation = interpolator.getInterpolation(interpolation);
        }
        float f7 = interpolation;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            C0489n c0489n = (C0489n) this.f1074E.get(childAt);
            if (c0489n != null) {
                c0489n.m1669e(f7, nanoTime2, childAt, this.f1123w0);
            }
        }
        if (this.f1112o0) {
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f7, float f8, boolean z6) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f7, float f8) {
        return false;
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        C0474c0 c0474c0;
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null) {
            boolean zM735k = m735k();
            c0470a0.f2580p = zM735k;
            C0501z c0501z = c0470a0.f2567c;
            if (c0501z == null || (c0474c0 = c0501z.f2812l) == null) {
                return;
            }
            c0474c0.m1643c(zM735k);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x057c  */
    /* JADX WARN: Type inference failed for: r18v15 */
    /* JADX WARN: Type inference failed for: r18v20 */
    /* JADX WARN: Type inference failed for: r18v21 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r31) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2010
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f1106i0 == null) {
                this.f1106i0 = new CopyOnWriteArrayList();
            }
            this.f1106i0.add(motionHelper);
            if (motionHelper.f1061k) {
                if (this.f1103f0 == null) {
                    this.f1103f0 = new ArrayList();
                }
                this.f1103f0.add(motionHelper);
            }
            if (motionHelper.f1062l) {
                if (this.f1104g0 == null) {
                    this.f1104g0 = new ArrayList();
                }
                this.f1104g0.add(motionHelper);
            }
            if (motionHelper instanceof MotionEffect) {
                if (this.f1105h0 == null) {
                    this.f1105h0 = new ArrayList();
                }
                this.f1105h0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.f1103f0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f1104g0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* renamed from: q */
    public final void m698q(float f7) {
        if (this.f1118u == null) {
            return;
        }
        float f8 = this.f1082I;
        float f9 = this.f1080H;
        if (f8 != f9 && this.f1086L) {
            this.f1082I = f9;
        }
        float f10 = this.f1082I;
        if (f10 == f7) {
            return;
        }
        this.f1091Q = false;
        this.f1085K = f7;
        this.f1078G = r0.m1623c() / 1000.0f;
        setProgress(this.f1085K);
        this.f1120v = null;
        this.f1122w = this.f1118u.m1625e();
        this.f1086L = false;
        this.f1076F = getNanoTime();
        this.f1087M = true;
        this.f1080H = f10;
        this.f1082I = f10;
        invalidate();
    }

    /* renamed from: r */
    public final void m699r() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            C0489n c0489n = (C0489n) this.f1074E.get(getChildAt(i7));
            if (c0489n != null) {
                "button".equals(AbstractC0000a.m4I(c0489n.f2716b));
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        C0470a0 c0470a0;
        C0501z c0501z;
        if (!this.f1112o0 && this.f1128z == -1 && (c0470a0 = this.f1118u) != null && (c0501z = c0470a0.f2567c) != null) {
            int i7 = c0501z.f2817q;
            if (i7 == 0) {
                return;
            }
            if (i7 == 2) {
                int childCount = getChildCount();
                for (int i8 = 0; i8 < childCount; i8++) {
                    ((C0489n) this.f1074E.get(getChildAt(i8))).f2718d = true;
                }
                return;
            }
        }
        super.requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e0 A[PHI: r3
  0x00e0: PHI (r3v13 float) = (r3v12 float), (r3v14 float), (r3v14 float) binds: [B:49:0x00ae, B:60:0x00d4, B:62:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0169  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m700s(boolean r22) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.m700s(boolean):void");
    }

    public void setDebugMode(int i7) {
        this.f1089O = i7;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z6) {
        this.f1069B0 = z6;
    }

    public void setInteractionEnabled(boolean z6) {
        this.f1072D = z6;
    }

    public void setInterpolatedProgress(float f7) {
        if (this.f1118u != null) {
            setState(EnumC0498w.f2777e);
            Interpolator interpolatorM1625e = this.f1118u.m1625e();
            if (interpolatorM1625e != null) {
                setProgress(interpolatorM1625e.getInterpolation(f7));
                return;
            }
        }
        setProgress(f7);
    }

    public void setOnHide(float f7) {
        ArrayList arrayList = this.f1104g0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((MotionHelper) this.f1104g0.get(i7)).setProgress(f7);
            }
        }
    }

    public void setOnShow(float f7) {
        ArrayList arrayList = this.f1103f0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i7 = 0; i7 < size; i7++) {
                ((MotionHelper) this.f1103f0.get(i7)).setProgress(f7);
            }
        }
    }

    public void setProgress(float f7) {
        if (f7 >= 0.0f) {
            int i7 = (f7 > 1.0f ? 1 : (f7 == 1.0f ? 0 : -1));
        }
        if (!super.isAttachedToWindow()) {
            if (this.f1127y0 == null) {
                this.f1127y0 = new C0496u(this);
            }
            this.f1127y0.f2770a = f7;
            return;
        }
        EnumC0498w enumC0498w = EnumC0498w.f2778f;
        EnumC0498w enumC0498w2 = EnumC0498w.f2777e;
        if (f7 <= 0.0f) {
            if (this.f1082I == 1.0f && this.f1128z == this.f1066A) {
                setState(enumC0498w2);
            }
            this.f1128z = this.f1126y;
            if (this.f1082I == 0.0f) {
                setState(enumC0498w);
            }
        } else if (f7 >= 1.0f) {
            if (this.f1082I == 0.0f && this.f1128z == this.f1126y) {
                setState(enumC0498w2);
            }
            this.f1128z = this.f1066A;
            if (this.f1082I == 1.0f) {
                setState(enumC0498w);
            }
        } else {
            this.f1128z = -1;
            setState(enumC0498w2);
        }
        if (this.f1118u == null) {
            return;
        }
        this.f1086L = true;
        this.f1085K = f7;
        this.f1080H = f7;
        this.f1084J = -1L;
        this.f1076F = -1L;
        this.f1120v = null;
        this.f1087M = true;
        invalidate();
    }

    public void setScene(C0470a0 c0470a0) {
        C0474c0 c0474c0;
        this.f1118u = c0470a0;
        boolean zM735k = m735k();
        c0470a0.f2580p = zM735k;
        C0501z c0501z = c0470a0.f2567c;
        if (c0501z != null && (c0474c0 = c0501z.f2812l) != null) {
            c0474c0.m1643c(zM735k);
        }
        m693B();
    }

    public void setStartState(int i7) {
        if (super.isAttachedToWindow()) {
            this.f1128z = i7;
            return;
        }
        if (this.f1127y0 == null) {
            this.f1127y0 = new C0496u(this);
        }
        C0496u c0496u = this.f1127y0;
        c0496u.f2772c = i7;
        c0496u.f2773d = i7;
    }

    public void setState(EnumC0498w enumC0498w) {
        EnumC0498w enumC0498w2 = EnumC0498w.f2778f;
        if (enumC0498w == enumC0498w2 && this.f1128z == -1) {
            return;
        }
        EnumC0498w enumC0498w3 = this.f1071C0;
        this.f1071C0 = enumC0498w;
        EnumC0498w enumC0498w4 = EnumC0498w.f2777e;
        if (enumC0498w3 == enumC0498w4 && enumC0498w == enumC0498w4) {
            m701t();
        }
        int iOrdinal = enumC0498w3.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 && enumC0498w == enumC0498w2) {
                m702u();
                return;
            }
            return;
        }
        if (enumC0498w == enumC0498w4) {
            m701t();
        }
        if (enumC0498w == enumC0498w2) {
            m702u();
        }
    }

    public void setTransition(int i7) {
        if (this.f1118u != null) {
            C0501z c0501zM704w = m704w(i7);
            this.f1126y = c0501zM704w.f2804d;
            this.f1066A = c0501zM704w.f2803c;
            if (!super.isAttachedToWindow()) {
                if (this.f1127y0 == null) {
                    this.f1127y0 = new C0496u(this);
                }
                C0496u c0496u = this.f1127y0;
                c0496u.f2772c = this.f1126y;
                c0496u.f2773d = this.f1066A;
                return;
            }
            int i8 = this.f1128z;
            float f7 = i8 == this.f1126y ? 0.0f : i8 == this.f1066A ? 1.0f : Float.NaN;
            C0470a0 c0470a0 = this.f1118u;
            c0470a0.f2567c = c0501zM704w;
            C0474c0 c0474c0 = c0501zM704w.f2812l;
            if (c0474c0 != null) {
                c0474c0.m1643c(c0470a0.f2580p);
            }
            this.f1073D0.m1681e(this.f1118u.m1622b(this.f1126y), this.f1118u.m1622b(this.f1066A));
            m693B();
            if (this.f1082I != f7) {
                if (f7 == 0.0f) {
                    m699r();
                    this.f1118u.m1622b(this.f1126y).m2276b(this);
                } else if (f7 == 1.0f) {
                    m699r();
                    this.f1118u.m1622b(this.f1066A).m2276b(this);
                }
            }
            this.f1082I = Float.isNaN(f7) ? 0.0f : f7;
            if (!Float.isNaN(f7)) {
                setProgress(f7);
            } else {
                AbstractC0000a.m2E();
                m698q(0.0f);
            }
        }
    }

    public void setTransitionDuration(int i7) {
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 == null) {
            return;
        }
        C0501z c0501z = c0470a0.f2567c;
        if (c0501z != null) {
            c0501z.f2808h = Math.max(i7, 8);
        } else {
            c0470a0.f2574j = i7;
        }
    }

    public void setTransitionListener(InterfaceC0497v interfaceC0497v) {
        this.f1088N = interfaceC0497v;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f1127y0 == null) {
            this.f1127y0 = new C0496u(this);
        }
        C0496u c0496u = this.f1127y0;
        c0496u.getClass();
        c0496u.f2770a = bundle.getFloat("motion.progress");
        c0496u.f2771b = bundle.getFloat("motion.velocity");
        c0496u.f2772c = bundle.getInt("motion.StartState");
        c0496u.f2773d = bundle.getInt("motion.EndState");
        if (super.isAttachedToWindow()) {
            this.f1127y0.m1684a();
        }
    }

    /* renamed from: t */
    public final void m701t() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2;
        if ((this.f1088N == null && ((copyOnWriteArrayList2 = this.f1106i0) == null || copyOnWriteArrayList2.isEmpty())) || this.f1111n0 == this.f1080H) {
            return;
        }
        if (this.f1110m0 != -1 && (copyOnWriteArrayList = this.f1106i0) != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC0497v) it.next()).getClass();
            }
        }
        this.f1110m0 = -1;
        this.f1111n0 = this.f1080H;
        CopyOnWriteArrayList copyOnWriteArrayList3 = this.f1106i0;
        if (copyOnWriteArrayList3 != null) {
            Iterator it2 = copyOnWriteArrayList3.iterator();
            while (it2.hasNext()) {
                ((InterfaceC0497v) it2.next()).getClass();
            }
        }
    }

    @Override // android.view.View
    public final String toString() {
        Context context = getContext();
        return AbstractC0000a.m3H(context, this.f1126y) + "->" + AbstractC0000a.m3H(context, this.f1066A) + " (pos:" + this.f1082I + " Dpos/Dt:" + this.f1124x;
    }

    /* renamed from: u */
    public final void m702u() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        if ((this.f1088N != null || ((copyOnWriteArrayList = this.f1106i0) != null && !copyOnWriteArrayList.isEmpty())) && this.f1110m0 == -1) {
            this.f1110m0 = this.f1128z;
            ArrayList arrayList = this.f1083I0;
            int iIntValue = !arrayList.isEmpty() ? ((Integer) arrayList.get(arrayList.size() - 1)).intValue() : -1;
            int i7 = this.f1128z;
            if (iIntValue != i7 && i7 != -1) {
                arrayList.add(Integer.valueOf(i7));
            }
        }
        m692A();
        RunnableC0120d0 runnableC0120d0 = this.f1129z0;
        if (runnableC0120d0 != null) {
            runnableC0120d0.run();
        }
    }

    /* renamed from: v */
    public final void m703v(int i7, float f7, float f8, float f9, float[] fArr) throws Resources.NotFoundException {
        View viewM732d = m732d(i7);
        C0489n c0489n = (C0489n) this.f1074E.get(viewM732d);
        if (c0489n != null) {
            c0489n.m1668d(f7, f8, f9, fArr);
            viewM732d.getY();
        } else {
            if (viewM732d == null) {
                return;
            }
            viewM732d.getContext().getResources().getResourceName(i7);
        }
    }

    /* renamed from: w */
    public final C0501z m704w(int i7) {
        ArrayList arrayList = this.f1118u.f2568d;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            C0501z c0501z = (C0501z) obj;
            if (c0501z.f2801a == i7) {
                return c0501z;
            }
        }
        return null;
    }

    /* renamed from: x */
    public final boolean m705x(float f7, float f8, View view, MotionEvent motionEvent) {
        boolean z6;
        boolean zOnTouchEvent;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                if (m705x((r3.getLeft() + f7) - view.getScrollX(), (r3.getTop() + f8) - view.getScrollY(), viewGroup.getChildAt(childCount), motionEvent)) {
                    z6 = true;
                    break;
                }
            }
            z6 = false;
        } else {
            z6 = false;
        }
        if (!z6) {
            RectF rectF = this.f1077F0;
            rectF.set(f7, f8, (view.getRight() + f7) - view.getLeft(), (view.getBottom() + f8) - view.getTop());
            if (motionEvent.getAction() != 0 || rectF.contains(motionEvent.getX(), motionEvent.getY())) {
                float f9 = -f7;
                float f10 = -f8;
                Matrix matrix = view.getMatrix();
                if (matrix.isIdentity()) {
                    motionEvent.offsetLocation(f9, f10);
                    zOnTouchEvent = view.onTouchEvent(motionEvent);
                    motionEvent.offsetLocation(-f9, -f10);
                } else {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(f9, f10);
                    if (this.f1081H0 == null) {
                        this.f1081H0 = new Matrix();
                    }
                    matrix.invert(this.f1081H0);
                    motionEventObtain.transform(this.f1081H0);
                    zOnTouchEvent = view.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zOnTouchEvent) {
                    return true;
                }
            }
        }
        return z6;
    }

    /* renamed from: y */
    public final void m706y(AttributeSet attributeSet) {
        C0470a0 c0470a0;
        C0470a0 c0470a02;
        f1065J0 = isInEditMode();
        int i7 = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC0714r.f4598r);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z6 = true;
            for (int i8 = 0; i8 < indexCount; i8++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i8);
                if (index == 2) {
                    this.f1118u = new C0470a0(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == 1) {
                    this.f1128z = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == 4) {
                    this.f1085K = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f1087M = true;
                } else if (index == 0) {
                    z6 = typedArrayObtainStyledAttributes.getBoolean(index, z6);
                } else if (index == 5) {
                    if (this.f1089O == 0) {
                        this.f1089O = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == 3) {
                    this.f1089O = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (!z6) {
                this.f1118u = null;
            }
        }
        if (this.f1089O != 0 && (c0470a02 = this.f1118u) != null) {
            int iM1628h = c0470a02.m1628h();
            C0470a0 c0470a03 = this.f1118u;
            C0710n c0710nM1622b = c0470a03.m1622b(c0470a03.m1628h());
            AbstractC0000a.m3H(getContext(), iM1628h);
            int childCount = getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (c0710nM1622b.m2280i(childAt.getId()) == null) {
                    AbstractC0000a.m4I(childAt);
                }
            }
            Integer[] numArr = (Integer[]) c0710nM1622b.f4563f.keySet().toArray(new Integer[0]);
            int length = numArr.length;
            int[] iArr = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = numArr[i10].intValue();
            }
            for (int i11 = 0; i11 < length; i11++) {
                int i12 = iArr[i11];
                AbstractC0000a.m3H(getContext(), i12);
                findViewById(iArr[i11]);
                int i13 = c0710nM1622b.m2279h(i12).f4448e.f4485d;
                int i14 = c0710nM1622b.m2279h(i12).f4448e.f4483c;
            }
            SparseIntArray sparseIntArray = new SparseIntArray();
            SparseIntArray sparseIntArray2 = new SparseIntArray();
            ArrayList arrayList = this.f1118u.f2568d;
            int size = arrayList.size();
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                C0501z c0501z = (C0501z) obj;
                C0501z c0501z2 = this.f1118u.f2567c;
                int i15 = c0501z.f2804d;
                int i16 = c0501z.f2803c;
                AbstractC0000a.m3H(getContext(), i15);
                AbstractC0000a.m3H(getContext(), i16);
                sparseIntArray.get(i15);
                sparseIntArray2.get(i16);
                sparseIntArray.put(i15, i16);
                sparseIntArray2.put(i16, i15);
                this.f1118u.m1622b(i15);
                this.f1118u.m1622b(i16);
            }
        }
        if (this.f1128z != -1 || (c0470a0 = this.f1118u) == null) {
            return;
        }
        this.f1128z = c0470a0.m1628h();
        this.f1126y = this.f1118u.m1628h();
        C0501z c0501z3 = this.f1118u.f2567c;
        this.f1066A = c0501z3 != null ? c0501z3.f2803c : -1;
    }

    /* renamed from: z */
    public final void m707z() {
        C0501z c0501z;
        C0474c0 c0474c0;
        View viewFindViewById;
        View viewFindViewById2;
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 == null) {
            return;
        }
        if (c0470a0.m1621a(this.f1128z, this)) {
            requestLayout();
            return;
        }
        int i7 = this.f1128z;
        View viewFindViewById3 = null;
        if (i7 != -1) {
            C0470a0 c0470a02 = this.f1118u;
            ArrayList arrayList = c0470a02.f2570f;
            ArrayList arrayList2 = c0470a02.f2568d;
            int size = arrayList2.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList2.get(i8);
                i8++;
                C0501z c0501z2 = (C0501z) obj;
                if (c0501z2.f2813m.size() > 0) {
                    ArrayList arrayList3 = c0501z2.f2813m;
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj2 = arrayList3.get(i9);
                        i9++;
                        int i10 = ((ViewOnClickListenerC0500y) obj2).f2799d;
                        if (i10 != -1 && (viewFindViewById2 = findViewById(i10)) != null) {
                            viewFindViewById2.setOnClickListener(null);
                        }
                    }
                }
            }
            int size3 = arrayList.size();
            int i11 = 0;
            while (i11 < size3) {
                Object obj3 = arrayList.get(i11);
                i11++;
                C0501z c0501z3 = (C0501z) obj3;
                if (c0501z3.f2813m.size() > 0) {
                    ArrayList arrayList4 = c0501z3.f2813m;
                    int size4 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj4 = arrayList4.get(i12);
                        i12++;
                        int i13 = ((ViewOnClickListenerC0500y) obj4).f2799d;
                        if (i13 != -1 && (viewFindViewById = findViewById(i13)) != null) {
                            viewFindViewById.setOnClickListener(null);
                        }
                    }
                }
            }
            int size5 = arrayList2.size();
            int i14 = 0;
            while (i14 < size5) {
                Object obj5 = arrayList2.get(i14);
                i14++;
                C0501z c0501z4 = (C0501z) obj5;
                if (c0501z4.f2813m.size() > 0) {
                    ArrayList arrayList5 = c0501z4.f2813m;
                    int size6 = arrayList5.size();
                    int i15 = 0;
                    while (i15 < size6) {
                        Object obj6 = arrayList5.get(i15);
                        i15++;
                        ((ViewOnClickListenerC0500y) obj6).m1691a(this, i7, c0501z4);
                    }
                }
            }
            int size7 = arrayList.size();
            int i16 = 0;
            while (i16 < size7) {
                Object obj7 = arrayList.get(i16);
                i16++;
                C0501z c0501z5 = (C0501z) obj7;
                if (c0501z5.f2813m.size() > 0) {
                    ArrayList arrayList6 = c0501z5.f2813m;
                    int size8 = arrayList6.size();
                    int i17 = 0;
                    while (i17 < size8) {
                        Object obj8 = arrayList6.get(i17);
                        i17++;
                        ((ViewOnClickListenerC0500y) obj8).m1691a(this, i7, c0501z5);
                    }
                }
            }
        }
        if (!this.f1118u.m1635o() || (c0501z = this.f1118u.f2567c) == null || (c0474c0 = c0501z.f2812l) == null) {
            return;
        }
        MotionLayout motionLayout = c0474c0.f2612r;
        int i18 = c0474c0.f2598d;
        if (i18 != -1 && (viewFindViewById3 = motionLayout.findViewById(i18)) == null) {
            AbstractC0000a.m3H(motionLayout.getContext(), c0474c0.f2598d);
        }
        if (viewFindViewById3 instanceof NestedScrollView) {
            NestedScrollView nestedScrollView = (NestedScrollView) viewFindViewById3;
            nestedScrollView.setOnTouchListener(new ViewOnTouchListenerC0472b0(0));
            nestedScrollView.setOnScrollChangeListener(new C0525f(8));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setState(int i7, int i8, int i9) {
        setState(EnumC0498w.f2776d);
        this.f1128z = i7;
        this.f1126y = -1;
        this.f1066A = -1;
        C0703g c0703g = this.f1253m;
        if (c0703g != null) {
            c0703g.m2251e(i8, i9, i7);
            return;
        }
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null) {
            c0470a0.m1622b(i7).m2276b(this);
        }
    }

    public void setProgress(float f7, float f8) {
        if (!super.isAttachedToWindow()) {
            if (this.f1127y0 == null) {
                this.f1127y0 = new C0496u(this);
            }
            C0496u c0496u = this.f1127y0;
            c0496u.f2770a = f7;
            c0496u.f2771b = f8;
            return;
        }
        setProgress(f7);
        setState(EnumC0498w.f2777e);
        this.f1124x = f8;
        if (f8 != 0.0f) {
            m698q(f8 > 0.0f ? 1.0f : 0.0f);
        } else {
            if (f7 == 0.0f || f7 == 1.0f) {
                return;
            }
            m698q(f7 > 0.5f ? 1.0f : 0.0f);
        }
    }

    public void setTransition(C0501z c0501z) {
        C0474c0 c0474c0;
        C0470a0 c0470a0 = this.f1118u;
        c0470a0.f2567c = c0501z;
        if (c0501z != null && (c0474c0 = c0501z.f2812l) != null) {
            c0474c0.m1643c(c0470a0.f2580p);
        }
        setState(EnumC0498w.f2776d);
        int i7 = this.f1128z;
        C0501z c0501z2 = this.f1118u.f2567c;
        if (i7 == (c0501z2 == null ? -1 : c0501z2.f2803c)) {
            this.f1082I = 1.0f;
            this.f1080H = 1.0f;
            this.f1085K = 1.0f;
        } else {
            this.f1082I = 0.0f;
            this.f1080H = 0.0f;
            this.f1085K = 0.0f;
        }
        this.f1084J = (c0501z.f2818r & 1) != 0 ? -1L : getNanoTime();
        int iM1628h = this.f1118u.m1628h();
        C0470a0 c0470a02 = this.f1118u;
        C0501z c0501z3 = c0470a02.f2567c;
        int i8 = c0501z3 != null ? c0501z3.f2803c : -1;
        if (iM1628h == this.f1126y && i8 == this.f1066A) {
            return;
        }
        this.f1126y = iM1628h;
        this.f1066A = i8;
        c0470a02.m1634n(iM1628h, i8);
        C0710n c0710nM1622b = this.f1118u.m1622b(this.f1126y);
        C0710n c0710nM1622b2 = this.f1118u.m1622b(this.f1066A);
        C0494s c0494s = this.f1073D0;
        c0494s.m1681e(c0710nM1622b, c0710nM1622b2);
        int i9 = this.f1126y;
        int i10 = this.f1066A;
        c0494s.f2765e = i9;
        c0494s.f2766f = i10;
        c0494s.m1682f();
        m693B();
    }

    public MotionLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1122w = null;
        this.f1124x = 0.0f;
        this.f1126y = -1;
        this.f1128z = -1;
        this.f1066A = -1;
        this.f1068B = 0;
        this.f1070C = 0;
        this.f1072D = true;
        this.f1074E = new HashMap();
        this.f1076F = 0L;
        this.f1078G = 1.0f;
        this.f1080H = 0.0f;
        this.f1082I = 0.0f;
        this.f1085K = 0.0f;
        this.f1087M = false;
        this.f1089O = 0;
        this.f1091Q = false;
        this.f1092R = new C0028a();
        this.f1093S = new C0492q(this);
        this.f1097W = false;
        this.f1102e0 = false;
        this.f1103f0 = null;
        this.f1104g0 = null;
        this.f1105h0 = null;
        this.f1106i0 = null;
        this.f1107j0 = 0;
        this.f1108k0 = -1L;
        this.f1109l0 = 0.0f;
        this.f1110m0 = 0;
        this.f1111n0 = 0.0f;
        this.f1112o0 = false;
        this.f1123w0 = new C2069e(1);
        this.f1125x0 = false;
        this.f1129z0 = null;
        new HashMap();
        this.f1067A0 = new Rect();
        this.f1069B0 = false;
        this.f1071C0 = EnumC0498w.f2775c;
        this.f1073D0 = new C0494s(this);
        this.f1075E0 = false;
        this.f1077F0 = new RectF();
        this.f1079G0 = null;
        this.f1081H0 = null;
        this.f1083I0 = new ArrayList();
        m706y(attributeSet);
    }

    public void setTransition(int i7, int i8) {
        if (!super.isAttachedToWindow()) {
            if (this.f1127y0 == null) {
                this.f1127y0 = new C0496u(this);
            }
            C0496u c0496u = this.f1127y0;
            c0496u.f2772c = i7;
            c0496u.f2773d = i8;
            return;
        }
        C0470a0 c0470a0 = this.f1118u;
        if (c0470a0 != null) {
            this.f1126y = i7;
            this.f1066A = i8;
            c0470a0.m1634n(i7, i8);
            this.f1073D0.m1681e(this.f1118u.m1622b(i7), this.f1118u.m1622b(i8));
            m693B();
            this.f1082I = 0.0f;
            m698q(0.0f);
        }
    }

    public MotionLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1122w = null;
        this.f1124x = 0.0f;
        this.f1126y = -1;
        this.f1128z = -1;
        this.f1066A = -1;
        this.f1068B = 0;
        this.f1070C = 0;
        this.f1072D = true;
        this.f1074E = new HashMap();
        this.f1076F = 0L;
        this.f1078G = 1.0f;
        this.f1080H = 0.0f;
        this.f1082I = 0.0f;
        this.f1085K = 0.0f;
        this.f1087M = false;
        this.f1089O = 0;
        this.f1091Q = false;
        this.f1092R = new C0028a();
        this.f1093S = new C0492q(this);
        this.f1097W = false;
        this.f1102e0 = false;
        this.f1103f0 = null;
        this.f1104g0 = null;
        this.f1105h0 = null;
        this.f1106i0 = null;
        this.f1107j0 = 0;
        this.f1108k0 = -1L;
        this.f1109l0 = 0.0f;
        this.f1110m0 = 0;
        this.f1111n0 = 0.0f;
        this.f1112o0 = false;
        this.f1123w0 = new C2069e(1);
        this.f1125x0 = false;
        this.f1129z0 = null;
        new HashMap();
        this.f1067A0 = new Rect();
        this.f1069B0 = false;
        this.f1071C0 = EnumC0498w.f2775c;
        this.f1073D0 = new C0494s(this);
        this.f1075E0 = false;
        this.f1077F0 = new RectF();
        this.f1079G0 = null;
        this.f1081H0 = null;
        this.f1083I0 = new ArrayList();
        m706y(attributeSet);
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: i */
    public final void mo207i(View view, int i7, int i8, int i9, int i10, int i11) {
    }
}

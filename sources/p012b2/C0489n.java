package p012b2;

import android.graphics.Rect;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.activity.AbstractC0068h;
import androidx.constraintlayout.utils.widget.MotionLabel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import p000a.AbstractC0000a;
import p003a2.AbstractC0033f;
import p003a2.AbstractC0038k;
import p003a2.AbstractC0043p;
import p003a2.C0031d;
import p003a2.C0036i;
import p003a2.C0041n;
import p027d2.C0697a;
import p121p1.AbstractC1593j;
import p171w1.C2066b;
import p171w1.C2069e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b2.n */
/* loaded from: classes.dex */
public final class C0489n {

    /* renamed from: b */
    public final View f2716b;

    /* renamed from: c */
    public final int f2717c;

    /* renamed from: j */
    public AbstractC1593j[] f2724j;

    /* renamed from: k */
    public C2066b f2725k;

    /* renamed from: o */
    public int[] f2729o;

    /* renamed from: p */
    public double[] f2730p;

    /* renamed from: q */
    public double[] f2731q;

    /* renamed from: r */
    public String[] f2732r;

    /* renamed from: s */
    public int[] f2733s;

    /* renamed from: x */
    public HashMap f2738x;

    /* renamed from: y */
    public HashMap f2739y;

    /* renamed from: z */
    public HashMap f2740z;

    /* renamed from: a */
    public final Rect f2715a = new Rect();

    /* renamed from: d */
    public boolean f2718d = false;

    /* renamed from: e */
    public int f2719e = -1;

    /* renamed from: f */
    public final C0499x f2720f = new C0499x();

    /* renamed from: g */
    public final C0499x f2721g = new C0499x();

    /* renamed from: h */
    public final C0487l f2722h = new C0487l();

    /* renamed from: i */
    public final C0487l f2723i = new C0487l();

    /* renamed from: l */
    public float f2726l = Float.NaN;

    /* renamed from: m */
    public float f2727m = 0.0f;

    /* renamed from: n */
    public float f2728n = 1.0f;

    /* renamed from: t */
    public final float[] f2734t = new float[4];

    /* renamed from: u */
    public final ArrayList f2735u = new ArrayList();

    /* renamed from: v */
    public final float[] f2736v = new float[1];

    /* renamed from: w */
    public final ArrayList f2737w = new ArrayList();

    /* renamed from: A */
    public int f2708A = -1;

    /* renamed from: B */
    public int f2709B = -1;

    /* renamed from: C */
    public View f2710C = null;

    /* renamed from: D */
    public int f2711D = -1;

    /* renamed from: E */
    public float f2712E = Float.NaN;

    /* renamed from: F */
    public Interpolator f2713F = null;

    /* renamed from: G */
    public boolean f2714G = false;

    public C0489n(View view) {
        this.f2716b = view;
        this.f2717c = view.getId();
        view.getLayoutParams();
    }

    /* renamed from: g */
    public static void m1664g(Rect rect, Rect rect2, int i7, int i8, int i9) {
        if (i7 == 1) {
            int i10 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i9 - ((rect.height() + i10) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i7 == 2) {
            int i11 = rect.left + rect.right;
            rect2.left = i8 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i11 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i7 == 3) {
            int i12 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i12 / 2);
            rect2.top = i9 - ((rect.height() + i12) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i7 != 4) {
            return;
        }
        int i13 = rect.left + rect.right;
        rect2.left = i8 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i13 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    /* renamed from: a */
    public final void m1665a(AbstractC0473c abstractC0473c) {
        this.f2737w.add(abstractC0473c);
    }

    /* renamed from: b */
    public final float m1666b(float f7, float[] fArr) {
        float f8 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f9 = this.f2728n;
            if (f9 != 1.0d) {
                float f10 = this.f2727m;
                if (f7 < f10) {
                    f7 = 0.0f;
                }
                if (f7 > f10 && f7 < 1.0d) {
                    f7 = Math.min((f7 - f10) * f9, 1.0f);
                }
            }
        }
        C2069e c2069e = this.f2720f.f2781c;
        ArrayList arrayList = this.f2735u;
        int size = arrayList.size();
        float f11 = Float.NaN;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            C0499x c0499x = (C0499x) obj;
            C2069e c2069e2 = c0499x.f2781c;
            if (c2069e2 != null) {
                float f12 = c0499x.f2783e;
                if (f12 < f7) {
                    c2069e = c2069e2;
                    f8 = f12;
                } else if (Float.isNaN(f11)) {
                    f11 = c0499x.f2783e;
                }
            }
        }
        if (c2069e != null) {
            float f13 = (Float.isNaN(f11) ? 1.0f : f11) - f8;
            double d7 = (f7 - f8) / f13;
            f7 = (((float) c2069e.mo4622a(d7)) * f13) + f8;
            if (fArr != null) {
                fArr[0] = (float) c2069e.mo4623b(d7);
            }
        }
        return f7;
    }

    /* renamed from: c */
    public final void m1667c(double d7, float[] fArr, float[] fArr2) {
        float f7;
        double[] dArr = new double[4];
        double[] dArr2 = new double[4];
        this.f2724j[0].mo3798C(d7, dArr);
        this.f2724j[0].mo3801G(d7, dArr2);
        float f8 = 0.0f;
        Arrays.fill(fArr2, 0.0f);
        int[] iArr = this.f2729o;
        C0499x c0499x = this.f2720f;
        float f9 = c0499x.f2785g;
        float f10 = c0499x.f2786h;
        float f11 = c0499x.f2787i;
        float f12 = c0499x.f2788j;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        for (int i7 = 0; i7 < iArr.length; i7++) {
            float f16 = (float) dArr[i7];
            float f17 = (float) dArr2[i7];
            int i8 = iArr[i7];
            if (i8 == 1) {
                f9 = f16;
                f8 = f17;
            } else if (i8 == 2) {
                f10 = f16;
                f15 = f17;
            } else if (i8 == 3) {
                f11 = f16;
                f13 = f17;
            } else if (i8 == 4) {
                f12 = f16;
                f14 = f17;
            }
        }
        float fCos = (f13 / 2.0f) + f8;
        float fSin = (f14 / 2.0f) + f15;
        C0489n c0489n = c0499x.f2793o;
        if (c0489n != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            c0489n.m1667c(d7, fArr3, fArr4);
            float f18 = fArr3[0];
            float f19 = fArr3[1];
            float f20 = fArr4[0];
            float f21 = fArr4[1];
            double d8 = f9;
            double d9 = f10;
            float fSin2 = (float) (((Math.sin(d9) * d8) + f18) - (f11 / 2.0f));
            float fCos2 = (float) ((f19 - (Math.cos(d9) * d8)) - (f12 / 2.0f));
            double d10 = f8;
            double d11 = f15;
            f7 = 2.0f;
            f10 = fCos2;
            fCos = (float) ((Math.cos(d9) * d11) + (Math.sin(d9) * d10) + f20);
            fSin = (float) ((Math.sin(d9) * d11) + (f21 - (Math.cos(d9) * d10)));
            f9 = fSin2;
        } else {
            f7 = 2.0f;
        }
        fArr[0] = (f11 / f7) + f9 + 0.0f;
        fArr[1] = (f12 / f7) + f10 + 0.0f;
        fArr2[0] = fCos;
        fArr2[1] = fSin;
    }

    /* renamed from: d */
    public final void m1668d(float f7, float f8, float f9, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f2736v;
        float fM1666b = m1666b(f7, fArr2);
        AbstractC1593j[] abstractC1593jArr = this.f2724j;
        C0499x c0499x = this.f2720f;
        int i7 = 0;
        if (abstractC1593jArr == null) {
            C0499x c0499x2 = this.f2721g;
            float f10 = c0499x2.f2785g - c0499x.f2785g;
            float f11 = c0499x2.f2786h - c0499x.f2786h;
            float f12 = c0499x2.f2787i - c0499x.f2787i;
            float f13 = (c0499x2.f2788j - c0499x.f2788j) + f11;
            fArr[0] = ((f12 + f10) * f8) + ((1.0f - f8) * f10);
            fArr[1] = (f13 * f9) + ((1.0f - f9) * f11);
            return;
        }
        double d7 = fM1666b;
        abstractC1593jArr[0].mo3801G(d7, this.f2731q);
        this.f2724j[0].mo3798C(d7, this.f2730p);
        float f14 = fArr2[0];
        while (true) {
            dArr = this.f2731q;
            if (i7 >= dArr.length) {
                break;
            }
            dArr[i7] = dArr[i7] * f14;
            i7++;
        }
        C2066b c2066b = this.f2725k;
        if (c2066b == null) {
            int[] iArr = this.f2729o;
            double[] dArr2 = this.f2730p;
            c0499x.getClass();
            C0499x.m1686e(f8, f9, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f2730p;
        if (dArr3.length > 0) {
            c2066b.mo3798C(d7, dArr3);
            this.f2725k.mo3801G(d7, this.f2731q);
            int[] iArr2 = this.f2729o;
            double[] dArr4 = this.f2731q;
            double[] dArr5 = this.f2730p;
            c0499x.getClass();
            C0499x.m1686e(f8, f9, fArr, iArr2, dArr4, dArr5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final boolean m1669e(float f7, long j7, View view, C2069e c2069e) {
        boolean zMo123b;
        boolean z6;
        float f8;
        C0041n c0041n;
        boolean z7;
        double d7;
        float f9;
        float f10;
        float f11;
        float fSin;
        float f12;
        C0041n c0041n2 = null;
        float fM1666b = m1666b(f7, null);
        int i7 = this.f2711D;
        if (i7 != -1) {
            float f13 = 1.0f / i7;
            float fFloor = ((float) Math.floor(fM1666b / f13)) * f13;
            float f14 = (fM1666b % f13) / f13;
            if (!Float.isNaN(this.f2712E)) {
                f14 = (f14 + this.f2712E) % 1.0f;
            }
            Interpolator interpolator = this.f2713F;
            fM1666b = ((interpolator != null ? interpolator.getInterpolation(f14) : ((double) f14) > 0.5d ? 1.0f : 0.0f) * f13) + fFloor;
        }
        HashMap map = this.f2739y;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((AbstractC0038k) it.next()).mo119c(view, fM1666b);
            }
        }
        HashMap map2 = this.f2738x;
        if (map2 != null) {
            C0041n c0041n3 = null;
            zMo123b = false;
            for (AbstractC0043p abstractC0043p : map2.values()) {
                if (abstractC0043p instanceof C0041n) {
                    c0041n3 = (C0041n) abstractC0043p;
                } else {
                    zMo123b |= abstractC0043p.mo123b(fM1666b, j7, view, c2069e);
                }
            }
            c0041n2 = c0041n3;
        } else {
            zMo123b = false;
        }
        AbstractC1593j[] abstractC1593jArr = this.f2724j;
        C0499x c0499x = this.f2720f;
        if (abstractC1593jArr != null) {
            double d8 = fM1666b;
            abstractC1593jArr[0].mo3798C(d8, this.f2730p);
            this.f2724j[0].mo3801G(d8, this.f2731q);
            C2066b c2066b = this.f2725k;
            if (c2066b != null) {
                double[] dArr = this.f2730p;
                f8 = 1.0f;
                if (dArr.length > 0) {
                    c2066b.mo3798C(d8, dArr);
                    this.f2725k.mo3801G(d8, this.f2731q);
                }
            } else {
                f8 = 1.0f;
            }
            if (this.f2714G) {
                c0041n = c0041n2;
                z7 = zMo123b;
                d7 = d8;
                f9 = 2.0f;
            } else {
                int[] iArr = this.f2729o;
                double[] dArr2 = this.f2730p;
                f9 = 2.0f;
                double[] dArr3 = this.f2731q;
                boolean z8 = this.f2718d;
                float f15 = c0499x.f2785g;
                float f16 = c0499x.f2786h;
                float f17 = c0499x.f2787i;
                int i8 = 1;
                float f18 = c0499x.f2788j;
                c0041n = c0041n2;
                if (iArr.length != 0) {
                    f10 = f16;
                    if (c0499x.f2796r.length <= iArr[iArr.length - 1]) {
                        int i9 = iArr[iArr.length - 1] + 1;
                        c0499x.f2796r = new double[i9];
                        c0499x.f2797s = new double[i9];
                    }
                } else {
                    f10 = f16;
                }
                Arrays.fill(c0499x.f2796r, Double.NaN);
                for (int i10 = 0; i10 < iArr.length; i10++) {
                    double[] dArr4 = c0499x.f2796r;
                    int i11 = iArr[i10];
                    dArr4[i11] = dArr2[i10];
                    c0499x.f2797s[i11] = dArr3[i10];
                }
                float f19 = Float.NaN;
                int i12 = 0;
                float f20 = f10;
                float f21 = f17;
                float f22 = 0.0f;
                float f23 = 0.0f;
                float f24 = 0.0f;
                float f25 = 0.0f;
                while (true) {
                    double[] dArr5 = c0499x.f2796r;
                    f11 = f18;
                    if (i12 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i12])) {
                        f12 = f15;
                    } else {
                        f12 = f15;
                        float f26 = (float) (Double.isNaN(c0499x.f2796r[i12]) ? 0.0d : c0499x.f2796r[i12] + 0.0d);
                        float f27 = (float) c0499x.f2797s[i12];
                        if (i12 == i8) {
                            f23 = f27;
                            f18 = f11;
                            f15 = f26;
                        } else if (i12 == 2) {
                            f22 = f27;
                            f15 = f12;
                            f18 = f11;
                            f20 = f26;
                        } else if (i12 == 3) {
                            f24 = f27;
                            f15 = f12;
                            f18 = f11;
                            f21 = f26;
                        } else if (i12 == 4) {
                            f25 = f27;
                            f15 = f12;
                            f18 = f26;
                        } else if (i12 == 5) {
                            f15 = f12;
                            f18 = f11;
                            f19 = f26;
                        }
                        i12++;
                        i8 = 1;
                    }
                    f15 = f12;
                    f18 = f11;
                    i12++;
                    i8 = 1;
                }
                float f28 = f15;
                C0489n c0489n = c0499x.f2793o;
                if (c0489n != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    c0489n.m1667c(d8, fArr, fArr2);
                    float f29 = fArr[0];
                    float f30 = fArr[1];
                    float f31 = fArr2[0];
                    float f32 = fArr2[1];
                    z7 = zMo123b;
                    d7 = d8;
                    double d9 = f28;
                    double d10 = f20;
                    fSin = (float) (((Math.sin(d10) * d9) + f29) - (f21 / 2.0f));
                    float fCos = (float) ((f30 - (Math.cos(d10) * d9)) - (f11 / 2.0f));
                    double d11 = f23;
                    double d12 = f22;
                    float fCos2 = (float) ((Math.cos(d10) * d9 * d12) + (Math.sin(d10) * d11) + f31);
                    float fSin2 = (float) ((Math.sin(d10) * d9 * d12) + (f32 - (Math.cos(d10) * d11)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = fCos2;
                        dArr3[1] = fSin2;
                    }
                    if (!Float.isNaN(f19)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2(fSin2, fCos2)) + f19));
                    }
                    f20 = fCos;
                } else {
                    fSin = f28;
                    z7 = zMo123b;
                    d7 = d8;
                    if (!Float.isNaN(f19)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2((f25 / 2.0f) + f22, (f24 / 2.0f) + f23)) + f19 + 0.0f));
                    }
                }
                float f33 = fSin;
                if (view instanceof InterfaceC0471b) {
                    ((MotionLabel) ((InterfaceC0471b) view)).m718c(f33, f20, f33 + f21, f20 + f11);
                } else {
                    float f34 = f33 + 0.5f;
                    int i13 = (int) f34;
                    float f35 = f20 + 0.5f;
                    int i14 = (int) f35;
                    int i15 = (int) (f34 + f21);
                    int i16 = (int) (f35 + f11);
                    int i17 = i15 - i13;
                    int i18 = i16 - i14;
                    if (i17 != view.getMeasuredWidth() || i18 != view.getMeasuredHeight() || z8) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
                    }
                    view.layout(i13, i14, i15, i16);
                }
                this.f2718d = false;
            }
            if (this.f2709B != -1) {
                if (this.f2710C == null) {
                    this.f2710C = ((View) view.getParent()).findViewById(this.f2709B);
                }
                if (this.f2710C != null) {
                    float bottom = (this.f2710C.getBottom() + r1.getTop()) / f9;
                    float right = (this.f2710C.getRight() + this.f2710C.getLeft()) / f9;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        view.setPivotX(right - view.getLeft());
                        view.setPivotY(bottom - view.getTop());
                    }
                }
            }
            HashMap map3 = this.f2739y;
            if (map3 != null) {
                for (AbstractC0038k abstractC0038k : map3.values()) {
                    if (abstractC0038k instanceof C0036i) {
                        double[] dArr6 = this.f2731q;
                        if (dArr6.length > 1) {
                            view.setRotation(((C0036i) abstractC0038k).m122a(fM1666b) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (c0041n != null) {
                double[] dArr7 = this.f2731q;
                double d13 = dArr7[0];
                double d14 = dArr7[1];
                C0041n c0041n4 = c0041n;
                view.setRotation(c0041n4.m125a(fM1666b, j7, view, c2069e) + ((float) Math.toDegrees(Math.atan2(d14, d13))));
                z6 = z7 | c0041n4.f85d;
            } else {
                z6 = z7;
            }
            int i19 = 1;
            while (true) {
                AbstractC1593j[] abstractC1593jArr2 = this.f2724j;
                if (i19 >= abstractC1593jArr2.length) {
                    break;
                }
                AbstractC1593j abstractC1593j = abstractC1593jArr2[i19];
                float[] fArr3 = this.f2734t;
                abstractC1593j.mo3799D(d7, fArr3);
                AbstractC0000a.m27n0((C0697a) c0499x.f2794p.get(this.f2732r[i19 - 1]), view, fArr3);
                i19++;
            }
            C0487l c0487l = this.f2722h;
            if (c0487l.f2690d == 0) {
                if (fM1666b <= 0.0f) {
                    view.setVisibility(c0487l.f2691e);
                } else {
                    C0487l c0487l2 = this.f2723i;
                    if (fM1666b >= f8) {
                        view.setVisibility(c0487l2.f2691e);
                    } else if (c0487l2.f2691e != c0487l.f2691e) {
                        view.setVisibility(0);
                    }
                }
            }
        } else {
            boolean z9 = zMo123b;
            float f36 = c0499x.f2785g;
            C0499x c0499x2 = this.f2721g;
            float fM144d = AbstractC0068h.m144d(c0499x2.f2785g, f36, fM1666b, f36);
            float f37 = c0499x.f2786h;
            float fM144d2 = AbstractC0068h.m144d(c0499x2.f2786h, f37, fM1666b, f37);
            float f38 = c0499x.f2787i;
            float f39 = c0499x2.f2787i;
            float fM144d3 = AbstractC0068h.m144d(f39, f38, fM1666b, f38);
            float f40 = c0499x.f2788j;
            float f41 = c0499x2.f2788j;
            float f42 = fM144d + 0.5f;
            int i20 = (int) f42;
            float f43 = fM144d2 + 0.5f;
            int i21 = (int) f43;
            int i22 = (int) (f42 + fM144d3);
            int iM144d = (int) (f43 + AbstractC0068h.m144d(f41, f40, fM1666b, f40));
            int i23 = i22 - i20;
            int i24 = iM144d - i21;
            if (f39 != f38 || f41 != f40 || this.f2718d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i23, 1073741824), View.MeasureSpec.makeMeasureSpec(i24, 1073741824));
                this.f2718d = false;
            }
            view.layout(i20, i21, i22, iM144d);
            z6 = z9;
        }
        HashMap map4 = this.f2740z;
        if (map4 != null) {
            for (AbstractC0033f abstractC0033f : map4.values()) {
                if (abstractC0033f instanceof C0031d) {
                    double[] dArr8 = this.f2731q;
                    view.setRotation(((C0031d) abstractC0033f).m116a(fM1666b) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    abstractC0033f.mo114d(view, fM1666b);
                }
            }
        }
        return z6;
    }

    /* renamed from: f */
    public final void m1670f(C0499x c0499x) {
        c0499x.m1689d((int) this.f2716b.getX(), (int) this.f2716b.getY(), this.f2716b.getWidth(), this.f2716b.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:508:0x0d1a. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:314:0x09d7  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0d8c  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0d94  */
    /* JADX WARN: Type inference failed for: r0v79, types: [a2.o, a2.p] */
    /* JADX WARN: Type inference failed for: r0v84, types: [a2.p] */
    /* JADX WARN: Type inference failed for: r0v96, types: [a2.m, a2.p] */
    /* JADX WARN: Type inference failed for: r3v89, types: [a2.h, a2.k] */
    /* JADX WARN: Type inference failed for: r4v53, types: [a2.j, a2.k] */
    /* JADX WARN: Type inference failed for: r4v61, types: [a2.k] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1671h(int r48, int r49, long r50) {
        /*
            Method dump skipped, instructions count: 4740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p012b2.C0489n.m1671h(int, int, long):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        C0499x c0499x = this.f2720f;
        sb.append(c0499x.f2785g);
        sb.append(" y: ");
        sb.append(c0499x.f2786h);
        sb.append(" end: x: ");
        C0499x c0499x2 = this.f2721g;
        sb.append(c0499x2.f2785g);
        sb.append(" y: ");
        sb.append(c0499x2.f2786h);
        return sb.toString();
    }
}

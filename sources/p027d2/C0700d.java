package p027d2;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Placeholder;
import androidx.constraintlayout.widget.VirtualLayout;
import p176x1.AbstractC2131k;
import p176x1.AbstractC2133m;
import p176x1.C2123c;
import p176x1.C2125e;
import p176x1.C2126f;
import p176x1.EnumC2124d;
import p182y1.C2180b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.d */
/* loaded from: classes.dex */
public final class C0700d {

    /* renamed from: a */
    public final ConstraintLayout f4409a;

    /* renamed from: b */
    public int f4410b;

    /* renamed from: c */
    public int f4411c;

    /* renamed from: d */
    public int f4412d;

    /* renamed from: e */
    public int f4413e;

    /* renamed from: f */
    public int f4414f;

    /* renamed from: g */
    public int f4415g;

    /* renamed from: h */
    public final /* synthetic */ ConstraintLayout f4416h;

    public C0700d(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f4416h = constraintLayout;
        this.f4409a = constraintLayout2;
    }

    /* renamed from: a */
    public static boolean m2244a(int i7, int i8, int i9) {
        if (i7 == i8) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i7);
        View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i9 == size;
        }
        return false;
    }

    /* renamed from: b */
    public final void m2245b(C2125e c2125e, C2180b c2180b) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        boolean z6;
        int measuredWidth;
        int baseline;
        int i7;
        if (c2125e == null) {
            return;
        }
        C2123c c2123c = c2125e.f8548L;
        C2123c c2123c2 = c2125e.f8546J;
        if (c2125e.f8580i0 == 8 && !c2125e.f8542F) {
            c2180b.f8989e = 0;
            c2180b.f8990f = 0;
            c2180b.f8991g = 0;
            return;
        }
        if (c2125e.f8558V == null) {
            return;
        }
        EnumC2124d enumC2124d = c2180b.f8985a;
        EnumC2124d enumC2124d2 = c2180b.f8986b;
        int i8 = c2180b.f8987c;
        int i9 = c2180b.f8988d;
        int i10 = this.f4410b + this.f4411c;
        int i11 = this.f4412d;
        View view = c2125e.f8578h0;
        int iOrdinal = enumC2124d.ordinal();
        if (iOrdinal == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        } else if (iOrdinal == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4414f, i11, -2);
        } else if (iOrdinal == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f4414f, i11, -2);
            boolean z7 = c2125e.f8597r == 1;
            int i12 = c2180b.f8994j;
            if (i12 == 1 || i12 == 2) {
                boolean z8 = view.getMeasuredHeight() == c2125e.m4714l();
                if (c2180b.f8994j == 2 || !z7 || ((z7 && z8) || (view instanceof Placeholder) || c2125e.mo4669B())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c2125e.m4718r(), 1073741824);
                }
            }
        } else if (iOrdinal != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i13 = this.f4414f;
            int i14 = c2123c2 != null ? c2123c2.f8529g : 0;
            if (c2123c != null) {
                i14 += c2123c.f8529g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i13, i11 + i14, -1);
        }
        int iOrdinal2 = enumC2124d2.ordinal();
        if (iOrdinal2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
        } else if (iOrdinal2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4415g, i10, -2);
        } else if (iOrdinal2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f4415g, i10, -2);
            boolean z9 = c2125e.f8599s == 1;
            int i15 = c2180b.f8994j;
            if (i15 == 1 || i15 == 2) {
                boolean z10 = view.getMeasuredWidth() == c2125e.m4718r();
                if (c2180b.f8994j == 2 || !z9 || ((z9 && z10) || (view instanceof Placeholder) || c2125e.mo4670C())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c2125e.m4714l(), 1073741824);
                }
            }
        } else if (iOrdinal2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i16 = this.f4415g;
            int i17 = c2123c2 != null ? c2125e.f8547K.f8529g : 0;
            if (c2123c != null) {
                i17 += c2125e.f8549M.f8529g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i16, i10 + i17, -1);
        }
        C2126f c2126f = (C2126f) c2125e.f8558V;
        ConstraintLayout constraintLayout = this.f4416h;
        if (c2126f != null && AbstractC2131k.m4749c(constraintLayout.f1251k, 256) && view.getMeasuredWidth() == c2125e.m4718r() && view.getMeasuredWidth() < c2126f.m4718r() && view.getMeasuredHeight() == c2125e.m4714l() && view.getMeasuredHeight() < c2126f.m4714l() && view.getBaseline() == c2125e.f8568c0 && !c2125e.m4692A() && m2244a(c2125e.f8544H, iMakeMeasureSpec, c2125e.m4718r()) && m2244a(c2125e.f8545I, iMakeMeasureSpec2, c2125e.m4714l())) {
            c2180b.f8989e = c2125e.m4718r();
            c2180b.f8990f = c2125e.m4714l();
            c2180b.f8991g = c2125e.f8568c0;
            return;
        }
        EnumC2124d enumC2124d3 = EnumC2124d.f8534e;
        boolean z11 = enumC2124d == enumC2124d3;
        boolean z12 = enumC2124d2 == enumC2124d3;
        EnumC2124d enumC2124d4 = EnumC2124d.f8532c;
        EnumC2124d enumC2124d5 = EnumC2124d.f8535f;
        boolean z13 = enumC2124d2 == enumC2124d5 || enumC2124d2 == enumC2124d4;
        boolean z14 = enumC2124d == enumC2124d5 || enumC2124d == enumC2124d4;
        boolean z15 = z11 && c2125e.f8561Y > 0.0f;
        boolean z16 = z12 && c2125e.f8561Y > 0.0f;
        if (view == null) {
            return;
        }
        C0699c c0699c = (C0699c) view.getLayoutParams();
        int i18 = c2180b.f8994j;
        if (i18 != 1 && i18 != 2 && z11 && c2125e.f8597r == 0 && z12 && c2125e.f8599s == 0) {
            z6 = false;
            measuredWidth = 0;
            baseline = 0;
            i7 = -1;
            iMax = 0;
        } else {
            if ((view instanceof VirtualLayout) && (c2125e instanceof AbstractC2133m)) {
                ((VirtualLayout) view).mo681r((AbstractC2133m) c2125e, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            c2125e.f8544H = iMakeMeasureSpec;
            c2125e.f8545I = iMakeMeasureSpec2;
            c2125e.f8575g = false;
            int measuredWidth2 = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i19 = c2125e.f8603u;
            int iMax2 = i19 > 0 ? Math.max(i19, measuredWidth2) : measuredWidth2;
            int i20 = c2125e.f8604v;
            if (i20 > 0) {
                iMax2 = Math.min(i20, iMax2);
            }
            int i21 = c2125e.f8606x;
            iMax = i21 > 0 ? Math.max(i21, measuredHeight) : measuredHeight;
            int i22 = iMakeMeasureSpec2;
            int i23 = c2125e.f8607y;
            if (i23 > 0) {
                iMax = Math.min(i23, iMax);
            }
            if (!AbstractC2131k.m4749c(constraintLayout.f1251k, 1)) {
                if (z15 && z13) {
                    iMax2 = (int) ((iMax * c2125e.f8561Y) + 0.5f);
                } else if (z16 && z14) {
                    iMax = (int) ((iMax2 / c2125e.f8561Y) + 0.5f);
                }
            }
            if (measuredWidth2 == iMax2 && measuredHeight == iMax) {
                baseline = baseline2;
                measuredWidth = iMax2;
                z6 = false;
            } else {
                if (measuredWidth2 != iMax2) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : i22;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                c2125e.f8544H = iMakeMeasureSpec;
                c2125e.f8545I = iMakeMeasureSpec3;
                z6 = false;
                c2125e.f8575g = false;
                measuredWidth = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredHeight2;
            }
            i7 = -1;
        }
        boolean z17 = baseline != i7 ? true : z6;
        c2180b.f8993i = (measuredWidth == c2180b.f8987c && iMax == c2180b.f8988d) ? z6 : true;
        boolean z18 = c0699c.f4371c0 ? true : z17;
        if (z18 && baseline != -1 && c2125e.f8568c0 != baseline) {
            c2180b.f8993i = true;
        }
        c2180b.f8989e = measuredWidth;
        c2180b.f8990f = iMax;
        c2180b.f8992h = z18;
        c2180b.f8991g = baseline;
    }
}

package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.y */
/* loaded from: classes.dex */
public class C0403y {

    /* renamed from: a */
    public int f2197a = -1;

    /* renamed from: b */
    public RecyclerView f2198b;

    /* renamed from: c */
    public AbstractC0386p0 f2199c;

    /* renamed from: d */
    public boolean f2200d;

    /* renamed from: e */
    public boolean f2201e;

    /* renamed from: f */
    public View f2202f;

    /* renamed from: g */
    public final C0406z0 f2203g;

    /* renamed from: h */
    public final LinearInterpolator f2204h;

    /* renamed from: i */
    public final DecelerateInterpolator f2205i;

    /* renamed from: j */
    public PointF f2206j;

    /* renamed from: k */
    public final DisplayMetrics f2207k;

    /* renamed from: l */
    public boolean f2208l;

    /* renamed from: m */
    public float f2209m;

    /* renamed from: n */
    public int f2210n;

    /* renamed from: o */
    public int f2211o;

    public C0403y(Context context) {
        C0406z0 c0406z0 = new C0406z0();
        c0406z0.f2217d = -1;
        c0406z0.f2219f = false;
        c0406z0.f2214a = 0;
        c0406z0.f2215b = 0;
        c0406z0.f2216c = Integer.MIN_VALUE;
        c0406z0.f2218e = null;
        this.f2203g = c0406z0;
        this.f2204h = new LinearInterpolator();
        this.f2205i = new DecelerateInterpolator();
        this.f2208l = false;
        this.f2210n = 0;
        this.f2211o = 0;
        this.f2207k = context.getResources().getDisplayMetrics();
    }

    /* renamed from: a */
    public static int m1394a(int i7, int i8, int i9, int i10, int i11) {
        if (i11 == -1) {
            return i9 - i7;
        }
        if (i11 != 0) {
            if (i11 == 1) {
                return i10 - i8;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i12 = i9 - i7;
        if (i12 > 0) {
            return i12;
        }
        int i13 = i10 - i8;
        if (i13 < 0) {
            return i13;
        }
        return 0;
    }

    /* renamed from: b */
    public int mo1224b(View view, int i7) {
        AbstractC0386p0 abstractC0386p0 = this.f2199c;
        if (abstractC0386p0 == null || !abstractC0386p0.mo1124d()) {
            return 0;
        }
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        return m1394a((view.getLeft() - ((C0388q0) view.getLayoutParams()).f2138b.left) - ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin, view.getRight() + ((C0388q0) view.getLayoutParams()).f2138b.right + ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin, abstractC0386p0.m1345C(), abstractC0386p0.f2130n - abstractC0386p0.m1346D(), i7);
    }

    /* renamed from: c */
    public int mo1225c(View view, int i7) {
        AbstractC0386p0 abstractC0386p0 = this.f2199c;
        if (abstractC0386p0 == null || !abstractC0386p0.mo1127e()) {
            return 0;
        }
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        return m1394a((view.getTop() - ((C0388q0) view.getLayoutParams()).f2138b.top) - ((ViewGroup.MarginLayoutParams) c0388q0).topMargin, view.getBottom() + ((C0388q0) view.getLayoutParams()).f2138b.bottom + ((ViewGroup.MarginLayoutParams) c0388q0).bottomMargin, abstractC0386p0.m1347E(), abstractC0386p0.f2131o - abstractC0386p0.m1344B(), i7);
    }

    /* renamed from: d */
    public float mo1226d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* renamed from: e */
    public int mo1227e(int i7) {
        float fAbs = Math.abs(i7);
        if (!this.f2208l) {
            this.f2209m = mo1226d(this.f2207k);
            this.f2208l = true;
        }
        return (int) Math.ceil(fAbs * this.f2209m);
    }

    /* renamed from: f */
    public PointF mo1228f(int i7) {
        Object obj = this.f2199c;
        if (obj instanceof InterfaceC0342a1) {
            return ((InterfaceC0342a1) obj).mo1119a(i7);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1395g(int r9, int r10) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0403y.m1395g(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo1229h(android.view.View r7, androidx.recyclerview.widget.C0406z0 r8) {
        /*
            r6 = this;
            android.graphics.PointF r0 = r6.f2206j
            r1 = 0
            r2 = -1
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L15
            float r0 = r0.x
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto Lf
            goto L15
        Lf:
            if (r0 <= 0) goto L13
            r0 = r3
            goto L16
        L13:
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            int r0 = r6.mo1224b(r7, r0)
            android.graphics.PointF r5 = r6.f2206j
            if (r5 == 0) goto L2a
            float r5 = r5.y
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r4 != 0) goto L25
            goto L2a
        L25:
            if (r4 <= 0) goto L29
            r1 = r3
            goto L2a
        L29:
            r1 = r2
        L2a:
            int r7 = r6.mo1225c(r7, r1)
            int r1 = r0 * r0
            int r2 = r7 * r7
            int r2 = r2 + r1
            double r1 = (double) r2
            double r1 = java.lang.Math.sqrt(r1)
            int r1 = (int) r1
            int r1 = r6.mo1227e(r1)
            double r1 = (double) r1
            r4 = 4599717252057688074(0x3fd57a786c22680a, double:0.3356)
            double r1 = r1 / r4
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            if (r1 <= 0) goto L59
            int r0 = -r0
            int r7 = -r7
            r8.f2214a = r0
            r8.f2215b = r7
            r8.f2216c = r1
            android.view.animation.DecelerateInterpolator r7 = r6.f2205i
            r8.f2218e = r7
            r8.f2219f = r3
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0403y.mo1229h(android.view.View, androidx.recyclerview.widget.z0):void");
    }

    /* renamed from: i */
    public final void m1396i() {
        if (this.f2201e) {
            this.f2201e = false;
            this.f2211o = 0;
            this.f2210n = 0;
            this.f2206j = null;
            this.f2198b.f1878h0.f1950a = -1;
            this.f2202f = null;
            this.f2197a = -1;
            this.f2200d = false;
            AbstractC0386p0 abstractC0386p0 = this.f2199c;
            if (abstractC0386p0.f2121e == this) {
                abstractC0386p0.f2121e = null;
            }
            this.f2199c = null;
            this.f2198b = null;
        }
    }
}

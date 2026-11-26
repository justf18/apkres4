package androidx.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;
import p001a0.C0023w;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.d1 */
/* loaded from: classes.dex */
public final class RunnableC0351d1 implements Runnable {

    /* renamed from: c */
    public int f1972c;

    /* renamed from: d */
    public int f1973d;

    /* renamed from: e */
    public OverScroller f1974e;

    /* renamed from: f */
    public Interpolator f1975f;

    /* renamed from: g */
    public boolean f1976g;

    /* renamed from: h */
    public boolean f1977h;

    /* renamed from: i */
    public final /* synthetic */ RecyclerView f1978i;

    public RunnableC0351d1(RecyclerView recyclerView) {
        this.f1978i = recyclerView;
        InterpolatorC0350d0 interpolatorC0350d0 = RecyclerView.f1841z0;
        this.f1975f = interpolatorC0350d0;
        this.f1976g = false;
        this.f1977h = false;
        this.f1974e = new OverScroller(recyclerView.getContext(), interpolatorC0350d0);
    }

    /* renamed from: a */
    public final void m1269a() {
        if (this.f1976g) {
            this.f1977h = true;
            return;
        }
        RecyclerView recyclerView = this.f1978i;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4282m(recyclerView, this);
    }

    /* renamed from: b */
    public final void m1270b(int i7, int i8, int i9, Interpolator interpolator) {
        int iRound;
        RecyclerView recyclerView = this.f1978i;
        if (i9 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i7);
            int iAbs2 = Math.abs(i8);
            boolean z6 = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt(0);
            int iSqrt2 = (int) Math.sqrt((i8 * i8) + (i7 * i7));
            int width = z6 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i10 = width / 2;
            float f7 = width;
            float f8 = i10;
            float fSin = (((float) Math.sin((Math.min(1.0f, (iSqrt2 * 1.0f) / f7) - 0.5f) * 0.47123894f)) * f8) + f8;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fSin / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z6) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f7) + 1.0f) * 300.0f);
            }
            i9 = Math.min(iRound, 2000);
        }
        int i11 = i9;
        if (interpolator == null) {
            interpolator = RecyclerView.f1841z0;
        }
        if (this.f1975f != interpolator) {
            this.f1975f = interpolator;
            this.f1974e = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f1973d = 0;
        this.f1972c = 0;
        recyclerView.setScrollState(2);
        this.f1974e.startScroll(0, 0, i7, i8, i11);
        m1269a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i7;
        int i8;
        int i9;
        int i10;
        RecyclerView recyclerView = this.f1978i;
        int[] iArr = recyclerView.f1902t0;
        if (recyclerView.f1891o == null) {
            recyclerView.removeCallbacks(this);
            this.f1974e.abortAnimation();
            return;
        }
        this.f1977h = false;
        this.f1976g = true;
        recyclerView.m1180m();
        OverScroller overScroller = this.f1974e;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i11 = currX - this.f1972c;
            int i12 = currY - this.f1973d;
            this.f1972c = currX;
            this.f1973d = currY;
            int[] iArr2 = recyclerView.f1902t0;
            iArr2[0] = 0;
            iArr2[1] = 0;
            if (recyclerView.m1186s(i11, i12, 1, iArr2, null)) {
                i7 = i11 - iArr[0];
                i8 = i12 - iArr[1];
            } else {
                i7 = i11;
                i8 = i12;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.m1179l(i7, i8);
            }
            if (recyclerView.f1889n != null) {
                iArr[0] = 0;
                iArr[1] = 0;
                recyclerView.m1168a0(i7, i8, iArr);
                i9 = iArr[0];
                i10 = iArr[1];
                i7 -= i9;
                i8 -= i10;
                C0403y c0403y = recyclerView.f1891o.f2121e;
                if (c0403y != null && !c0403y.f2200d && c0403y.f2201e) {
                    int iM1260b = recyclerView.f1878h0.m1260b();
                    if (iM1260b == 0) {
                        c0403y.m1396i();
                    } else if (c0403y.f2197a >= iM1260b) {
                        c0403y.f2197a = iM1260b - 1;
                        c0403y.m1395g(i9, i10);
                    } else {
                        c0403y.m1395g(i9, i10);
                    }
                }
            } else {
                i9 = 0;
                i10 = 0;
            }
            if (!recyclerView.f1893p.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f1902t0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.m1187t(i9, i10, i7, i8, null, 1, iArr3);
            int i13 = i7 - iArr[0];
            int i14 = i8 - iArr[1];
            if (i9 != 0 || i10 != 0) {
                recyclerView.m1188u(i9, i10);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z6 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i13 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i14 != 0));
            C0403y c0403y2 = recyclerView.f1891o.f2121e;
            if ((c0403y2 == null || !c0403y2.f2200d) && z6) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i15 = i13 < 0 ? -currVelocity : i13 > 0 ? currVelocity : 0;
                    if (i14 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i14 <= 0) {
                        currVelocity = 0;
                    }
                    if (i15 < 0) {
                        recyclerView.m1190w();
                        if (recyclerView.f1850I.isFinished()) {
                            recyclerView.f1850I.onAbsorb(-i15);
                        }
                    } else if (i15 > 0) {
                        recyclerView.m1191x();
                        if (recyclerView.f1852K.isFinished()) {
                            recyclerView.f1852K.onAbsorb(i15);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.m1192y();
                        if (recyclerView.f1851J.isFinished()) {
                            recyclerView.f1851J.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.m1189v();
                        if (recyclerView.f1853L.isFinished()) {
                            recyclerView.f1853L.onAbsorb(currVelocity);
                        }
                    }
                    if (i15 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4280k(recyclerView);
                    }
                }
                C0023w c0023w = recyclerView.f1876g0;
                int[] iArr4 = (int[]) c0023w.f47d;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                c0023w.f46c = 0;
            } else {
                m1269a();
                RunnableC0389r runnableC0389r = recyclerView.f1874f0;
                if (runnableC0389r != null) {
                    runnableC0389r.m1373a(recyclerView, i9, i10);
                }
            }
        }
        C0403y c0403y3 = recyclerView.f1891o.f2121e;
        if (c0403y3 != null && c0403y3.f2200d) {
            c0403y3.m1395g(0, 0);
        }
        this.f1976g = false;
        if (!this.f1977h) {
            recyclerView.setScrollState(0);
            recyclerView.m1174f0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4282m(recyclerView, this);
        }
    }
}

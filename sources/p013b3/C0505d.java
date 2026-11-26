package p013b3;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.activity.RunnableC0071k;
import androidx.recyclerview.widget.InterpolatorC0350d0;
import java.util.Arrays;
import java.util.WeakHashMap;
import p000a.AbstractC0000a;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b3.d */
/* loaded from: classes.dex */
public final class C0505d {

    /* renamed from: x */
    public static final InterpolatorC0350d0 f2837x = new InterpolatorC0350d0(1);

    /* renamed from: a */
    public int f2838a;

    /* renamed from: b */
    public int f2839b;

    /* renamed from: d */
    public float[] f2841d;

    /* renamed from: e */
    public float[] f2842e;

    /* renamed from: f */
    public float[] f2843f;

    /* renamed from: g */
    public float[] f2844g;

    /* renamed from: h */
    public int[] f2845h;

    /* renamed from: i */
    public int[] f2846i;

    /* renamed from: j */
    public int[] f2847j;

    /* renamed from: k */
    public int f2848k;

    /* renamed from: l */
    public VelocityTracker f2849l;

    /* renamed from: m */
    public final float f2850m;

    /* renamed from: n */
    public float f2851n;

    /* renamed from: o */
    public int f2852o;

    /* renamed from: p */
    public final int f2853p;

    /* renamed from: q */
    public int f2854q;

    /* renamed from: r */
    public final OverScroller f2855r;

    /* renamed from: s */
    public final AbstractC0000a f2856s;

    /* renamed from: t */
    public View f2857t;

    /* renamed from: u */
    public boolean f2858u;

    /* renamed from: v */
    public final ViewGroup f2859v;

    /* renamed from: c */
    public int f2840c = -1;

    /* renamed from: w */
    public final RunnableC0071k f2860w = new RunnableC0071k(1, this);

    public C0505d(Context context, ViewGroup viewGroup, AbstractC0000a abstractC0000a) {
        if (abstractC0000a == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f2859v = viewGroup;
        this.f2856s = abstractC0000a;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i7 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f2853p = i7;
        this.f2852o = i7;
        this.f2839b = viewConfiguration.getScaledTouchSlop();
        this.f2850m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f2851n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f2855r = new OverScroller(context, f2837x);
    }

    /* renamed from: a */
    public final void m1710a() {
        this.f2840c = -1;
        float[] fArr = this.f2841d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f2842e, 0.0f);
            Arrays.fill(this.f2843f, 0.0f);
            Arrays.fill(this.f2844g, 0.0f);
            Arrays.fill(this.f2845h, 0);
            Arrays.fill(this.f2846i, 0);
            Arrays.fill(this.f2847j, 0);
            this.f2848k = 0;
        }
        VelocityTracker velocityTracker = this.f2849l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f2849l = null;
        }
    }

    /* renamed from: b */
    public final void m1711b(int i7, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f2859v;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f2857t = view;
        this.f2840c = i7;
        this.f2856s.mo61d0(i7, view);
        m1724o(1);
    }

    /* renamed from: c */
    public final boolean m1712c(float f7, float f8, int i7, int i8) {
        float fAbs = Math.abs(f7);
        float fAbs2 = Math.abs(f8);
        if ((this.f2845h[i7] & i8) != i8 || (this.f2854q & i8) == 0 || (this.f2847j[i7] & i8) == i8 || (this.f2846i[i7] & i8) == i8) {
            return false;
        }
        float f9 = this.f2839b;
        if (fAbs <= f9 && fAbs2 <= f9) {
            return false;
        }
        if (fAbs < fAbs2 * 0.5f) {
            this.f2856s.getClass();
        }
        return (this.f2846i[i7] & i8) == 0 && fAbs > ((float) this.f2839b);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044 A[RETURN] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1713d(android.view.View r4, float r5, float r6) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L4
            goto L45
        L4:
            a.a r1 = r3.f2856s
            int r4 = r1.mo50O(r4)
            r2 = 1
            if (r4 <= 0) goto Lf
            r4 = r2
            goto L10
        Lf:
            r4 = r0
        L10:
            int r1 = r1.mo51P()
            if (r1 <= 0) goto L18
            r1 = r2
            goto L19
        L18:
            r1 = r0
        L19:
            if (r4 == 0) goto L29
            if (r1 == 0) goto L29
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r4 = r3.f2839b
            int r4 = r4 * r4
            float r4 = (float) r4
            int r4 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r4 <= 0) goto L45
            goto L44
        L29:
            if (r4 == 0) goto L37
            float r4 = java.lang.Math.abs(r5)
            int r5 = r3.f2839b
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L45
            goto L44
        L37:
            if (r1 == 0) goto L45
            float r4 = java.lang.Math.abs(r6)
            int r5 = r3.f2839b
            float r5 = (float) r5
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L45
        L44:
            return r2
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p013b3.C0505d.m1713d(android.view.View, float, float):boolean");
    }

    /* renamed from: e */
    public final void m1714e(int i7) {
        float[] fArr = this.f2841d;
        if (fArr != null) {
            int i8 = this.f2848k;
            int i9 = 1 << i7;
            if ((i8 & i9) != 0) {
                fArr[i7] = 0.0f;
                this.f2842e[i7] = 0.0f;
                this.f2843f[i7] = 0.0f;
                this.f2844g[i7] = 0.0f;
                this.f2845h[i7] = 0;
                this.f2846i[i7] = 0;
                this.f2847j[i7] = 0;
                this.f2848k = (~i9) & i8;
            }
        }
    }

    /* renamed from: f */
    public final int m1715f(int i7, int i8, int i9) {
        if (i7 == 0) {
            return 0;
        }
        float width = this.f2859v.getWidth() / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i7) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int iAbs = Math.abs(i8);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i7) / i9) + 1.0f) * 256.0f), 600);
    }

    /* renamed from: g */
    public final boolean m1716g() {
        if (this.f2838a == 2) {
            OverScroller overScroller = this.f2855r;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f2857t.getLeft();
            int top = currY - this.f2857t.getTop();
            if (left != 0) {
                View view = this.f2857t;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f2857t;
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f2856s.mo63f0(this.f2857t, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f2859v.post(this.f2860w);
            }
        }
        return this.f2838a == 2;
    }

    /* renamed from: h */
    public final View m1717h(int i7, int i8) {
        ViewGroup viewGroup = this.f2859v;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f2856s.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && i8 >= childAt.getTop() && i8 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* renamed from: i */
    public final boolean m1718i(int i7, int i8, int i9, int i10) {
        float f7;
        float f8;
        float f9;
        float f10;
        int left = this.f2857t.getLeft();
        int top = this.f2857t.getTop();
        int i11 = i7 - left;
        int i12 = i8 - top;
        OverScroller overScroller = this.f2855r;
        if (i11 == 0 && i12 == 0) {
            overScroller.abortAnimation();
            m1724o(0);
            return false;
        }
        View view = this.f2857t;
        int i13 = (int) this.f2851n;
        int i14 = (int) this.f2850m;
        int iAbs = Math.abs(i9);
        if (iAbs < i13) {
            i9 = 0;
        } else if (iAbs > i14) {
            i9 = i9 > 0 ? i14 : -i14;
        }
        int i15 = (int) this.f2851n;
        int iAbs2 = Math.abs(i10);
        if (iAbs2 < i15) {
            i10 = 0;
        } else if (iAbs2 > i14) {
            i10 = i10 > 0 ? i14 : -i14;
        }
        int iAbs3 = Math.abs(i11);
        int iAbs4 = Math.abs(i12);
        int iAbs5 = Math.abs(i9);
        int iAbs6 = Math.abs(i10);
        int i16 = iAbs5 + iAbs6;
        int i17 = iAbs3 + iAbs4;
        if (i9 != 0) {
            f7 = iAbs5;
            f8 = i16;
        } else {
            f7 = iAbs3;
            f8 = i17;
        }
        float f11 = f7 / f8;
        if (i10 != 0) {
            f9 = iAbs6;
            f10 = i16;
        } else {
            f9 = iAbs4;
            f10 = i17;
        }
        float f12 = f9 / f10;
        AbstractC0000a abstractC0000a = this.f2856s;
        overScroller.startScroll(left, top, i11, i12, (int) ((m1715f(i12, i10, abstractC0000a.mo51P()) * f12) + (m1715f(i11, i9, abstractC0000a.mo50O(view)) * f11)));
        m1724o(2);
        return true;
    }

    /* renamed from: j */
    public final void m1719j(MotionEvent motionEvent) {
        int i7;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            m1710a();
        }
        if (this.f2849l == null) {
            this.f2849l = VelocityTracker.obtain();
        }
        this.f2849l.addMovement(motionEvent);
        AbstractC0000a abstractC0000a = this.f2856s;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewM1717h = m1717h((int) x5, (int) y6);
            m1722m(x5, y6, pointerId);
            m1728s(pointerId, viewM1717h);
            if ((this.f2845h[pointerId] & this.f2854q) != 0) {
                abstractC0000a.mo56Y();
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f2838a == 1) {
                m1720k();
            }
            m1710a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f2838a != 1) {
                int pointerCount = motionEvent.getPointerCount();
                for (int i8 = 0; i8 < pointerCount; i8++) {
                    int pointerId2 = motionEvent.getPointerId(i8);
                    if ((this.f2848k & (1 << pointerId2)) != 0) {
                        float x6 = motionEvent.getX(i8);
                        float y7 = motionEvent.getY(i8);
                        float f7 = x6 - this.f2841d[pointerId2];
                        float f8 = y7 - this.f2842e[pointerId2];
                        m1721l(f7, f8, pointerId2);
                        if (this.f2838a == 1) {
                            break;
                        }
                        View viewM1717h2 = m1717h((int) x6, (int) y7);
                        if (m1713d(viewM1717h2, f7, f8) && m1728s(pointerId2, viewM1717h2)) {
                            break;
                        }
                    }
                }
                m1723n(motionEvent);
                return;
            }
            int i9 = this.f2840c;
            if (((this.f2848k & (1 << i9)) != 0 ? 1 : 0) == 0) {
                return;
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(i9);
            float x7 = motionEvent.getX(iFindPointerIndex);
            float y8 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.f2843f;
            int i10 = this.f2840c;
            int i11 = (int) (x7 - fArr[i10]);
            int i12 = (int) (y8 - this.f2844g[i10]);
            int left = this.f2857t.getLeft() + i11;
            int top = this.f2857t.getTop() + i12;
            int left2 = this.f2857t.getLeft();
            int top2 = this.f2857t.getTop();
            if (i11 != 0) {
                left = abstractC0000a.mo67n(left, this.f2857t);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                this.f2857t.offsetLeftAndRight(left - left2);
            }
            if (i12 != 0) {
                top = abstractC0000a.mo68o(top, this.f2857t);
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                this.f2857t.offsetTopAndBottom(top - top2);
            }
            if (i11 != 0 || i12 != 0) {
                abstractC0000a.mo63f0(this.f2857t, left, top);
            }
            m1723n(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f2838a == 1) {
                this.f2858u = true;
                abstractC0000a.mo64g0(this.f2857t, 0.0f, 0.0f);
                this.f2858u = false;
                if (this.f2838a == 1) {
                    m1724o(0);
                }
            }
            m1710a();
            return;
        }
        if (actionMasked != 5) {
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f2838a == 1 && pointerId3 == this.f2840c) {
                int pointerCount2 = motionEvent.getPointerCount();
                while (true) {
                    if (i >= pointerCount2) {
                        i7 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i);
                    if (pointerId4 != this.f2840c) {
                        View viewM1717h3 = m1717h((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                        View view = this.f2857t;
                        if (viewM1717h3 == view && m1728s(pointerId4, view)) {
                            i7 = this.f2840c;
                            break;
                        }
                    }
                    i++;
                }
                if (i7 == -1) {
                    m1720k();
                }
            }
            m1714e(pointerId3);
            return;
        }
        int pointerId5 = motionEvent.getPointerId(actionIndex);
        float x8 = motionEvent.getX(actionIndex);
        float y9 = motionEvent.getY(actionIndex);
        m1722m(x8, y9, pointerId5);
        if (this.f2838a == 0) {
            m1728s(pointerId5, m1717h((int) x8, (int) y9));
            if ((this.f2845h[pointerId5] & this.f2854q) != 0) {
                abstractC0000a.mo56Y();
                return;
            }
            return;
        }
        int i13 = (int) x8;
        int i14 = (int) y9;
        View view2 = this.f2857t;
        if (view2 != null && i13 >= view2.getLeft() && i13 < view2.getRight() && i14 >= view2.getTop() && i14 < view2.getBottom()) {
            i = 1;
        }
        if (i != 0) {
            m1728s(pointerId5, this.f2857t);
        }
    }

    /* renamed from: k */
    public final void m1720k() {
        VelocityTracker velocityTracker = this.f2849l;
        float f7 = this.f2850m;
        velocityTracker.computeCurrentVelocity(1000, f7);
        float xVelocity = this.f2849l.getXVelocity(this.f2840c);
        float f8 = this.f2851n;
        float fAbs = Math.abs(xVelocity);
        if (fAbs < f8) {
            xVelocity = 0.0f;
        } else if (fAbs > f7) {
            xVelocity = xVelocity > 0.0f ? f7 : -f7;
        }
        float yVelocity = this.f2849l.getYVelocity(this.f2840c);
        float f9 = this.f2851n;
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f9) {
            f7 = 0.0f;
        } else if (fAbs2 <= f7) {
            f7 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f7 = -f7;
        }
        this.f2858u = true;
        this.f2856s.mo64g0(this.f2857t, xVelocity, f7);
        this.f2858u = false;
        if (this.f2838a == 1) {
            m1724o(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [a.a] */
    /* renamed from: l */
    public final void m1721l(float f7, float f8, int i7) {
        boolean zM1712c = m1712c(f7, f8, i7, 1);
        boolean z6 = zM1712c;
        if (m1712c(f8, f7, i7, 4)) {
            z6 = (zM1712c ? 1 : 0) | 4;
        }
        boolean z7 = z6;
        if (m1712c(f7, f8, i7, 2)) {
            z7 = (z6 ? 1 : 0) | 2;
        }
        ?? r02 = z7;
        if (m1712c(f8, f7, i7, 8)) {
            r02 = (z7 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f2846i;
            iArr[i7] = iArr[i7] | r02;
            this.f2856s.mo55X(r02, i7);
        }
    }

    /* renamed from: m */
    public final void m1722m(float f7, float f8, int i7) {
        float[] fArr = this.f2841d;
        if (fArr == null || fArr.length <= i7) {
            int i8 = i7 + 1;
            float[] fArr2 = new float[i8];
            float[] fArr3 = new float[i8];
            float[] fArr4 = new float[i8];
            float[] fArr5 = new float[i8];
            int[] iArr = new int[i8];
            int[] iArr2 = new int[i8];
            int[] iArr3 = new int[i8];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f2842e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f2843f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f2844g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f2845h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f2846i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f2847j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f2841d = fArr2;
            this.f2842e = fArr3;
            this.f2843f = fArr4;
            this.f2844g = fArr5;
            this.f2845h = iArr;
            this.f2846i = iArr2;
            this.f2847j = iArr3;
        }
        float[] fArr9 = this.f2841d;
        this.f2843f[i7] = f7;
        fArr9[i7] = f7;
        float[] fArr10 = this.f2842e;
        this.f2844g[i7] = f8;
        fArr10[i7] = f8;
        int[] iArr7 = this.f2845h;
        int i9 = (int) f7;
        int i10 = (int) f8;
        ViewGroup viewGroup = this.f2859v;
        int i11 = i9 < viewGroup.getLeft() + this.f2852o ? 1 : 0;
        if (i10 < viewGroup.getTop() + this.f2852o) {
            i11 |= 4;
        }
        if (i9 > viewGroup.getRight() - this.f2852o) {
            i11 |= 2;
        }
        if (i10 > viewGroup.getBottom() - this.f2852o) {
            i11 |= 8;
        }
        iArr7[i7] = i11;
        this.f2848k |= 1 << i7;
    }

    /* renamed from: n */
    public final void m1723n(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i7 = 0; i7 < pointerCount; i7++) {
            int pointerId = motionEvent.getPointerId(i7);
            if ((this.f2848k & (1 << pointerId)) != 0) {
                float x5 = motionEvent.getX(i7);
                float y6 = motionEvent.getY(i7);
                this.f2843f[pointerId] = x5;
                this.f2844g[pointerId] = y6;
            }
        }
    }

    /* renamed from: o */
    public final void m1724o(int i7) {
        this.f2859v.removeCallbacks(this.f2860w);
        if (this.f2838a != i7) {
            this.f2838a = i7;
            this.f2856s.mo62e0(i7);
            if (this.f2838a == 0) {
                this.f2857t = null;
            }
        }
    }

    /* renamed from: p */
    public final boolean m1725p(int i7, int i8) {
        if (this.f2858u) {
            return m1718i(i7, i8, (int) this.f2849l.getXVelocity(this.f2840c), (int) this.f2849l.getYVelocity(this.f2840c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f5  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1726q(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p013b3.C0505d.m1726q(android.view.MotionEvent):boolean");
    }

    /* renamed from: r */
    public final boolean m1727r(View view, int i7, int i8) {
        this.f2857t = view;
        this.f2840c = -1;
        boolean zM1718i = m1718i(i7, i8, 0, 0);
        if (!zM1718i && this.f2838a == 0 && this.f2857t != null) {
            this.f2857t = null;
        }
        return zM1718i;
    }

    /* renamed from: s */
    public final boolean m1728s(int i7, View view) {
        if (view == this.f2857t && this.f2840c == i7) {
            return true;
        }
        if (view == null || !this.f2856s.mo70u0(i7, view)) {
            return false;
        }
        this.f2840c = i7;
        m1711b(i7, view);
        return true;
    }
}

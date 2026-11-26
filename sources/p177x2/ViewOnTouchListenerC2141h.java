package p177x2;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.activity.RunnableC0071k;
import p087l.C1287n1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: x2.h */
/* loaded from: classes.dex */
public final class ViewOnTouchListenerC2141h implements View.OnTouchListener {

    /* renamed from: t */
    public static final int f8705t = ViewConfiguration.getTapTimeout();

    /* renamed from: c */
    public final C2134a f8706c;

    /* renamed from: d */
    public final AccelerateInterpolator f8707d;

    /* renamed from: e */
    public final C1287n1 f8708e;

    /* renamed from: f */
    public RunnableC0071k f8709f;

    /* renamed from: g */
    public final float[] f8710g;

    /* renamed from: h */
    public final float[] f8711h;

    /* renamed from: i */
    public final int f8712i;

    /* renamed from: j */
    public final int f8713j;

    /* renamed from: k */
    public final float[] f8714k;

    /* renamed from: l */
    public final float[] f8715l;

    /* renamed from: m */
    public final float[] f8716m;

    /* renamed from: n */
    public boolean f8717n;

    /* renamed from: o */
    public boolean f8718o;

    /* renamed from: p */
    public boolean f8719p;

    /* renamed from: q */
    public boolean f8720q;

    /* renamed from: r */
    public boolean f8721r;

    /* renamed from: s */
    public final C1287n1 f8722s;

    public ViewOnTouchListenerC2141h(C1287n1 c1287n1) {
        C2134a c2134a = new C2134a();
        c2134a.f8698e = Long.MIN_VALUE;
        c2134a.f8700g = -1L;
        c2134a.f8699f = 0L;
        this.f8706c = c2134a;
        this.f8707d = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.f8710g = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f8711h = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f8714k = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f8715l = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f8716m = fArr5;
        this.f8708e = c1287n1;
        float f7 = Resources.getSystem().getDisplayMetrics().density;
        float f8 = ((int) ((1575.0f * f7) + 0.5f)) / 1000.0f;
        fArr5[0] = f8;
        fArr5[1] = f8;
        float f9 = ((int) ((f7 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f9;
        fArr4[1] = f9;
        this.f8712i = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f8713j = f8705t;
        c2134a.f8694a = 500;
        c2134a.f8695b = 500;
        this.f8722s = c1287n1;
    }

    /* renamed from: b */
    public static float m4765b(float f7, float f8, float f9) {
        return f7 > f9 ? f9 : f7 < f8 ? f8 : f7;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final float m4766a(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.f8710g
            r0 = r0[r7]
            float[] r1 = r3.f8711h
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = m4765b(r0, r2, r1)
            float r1 = r3.m4767c(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.m4767c(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f8707d
            if (r5 >= 0) goto L25
            float r4 = -r4
            float r4 = r0.getInterpolation(r4)
            float r4 = -r4
            goto L2d
        L25:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L36
            float r4 = r0.getInterpolation(r4)
        L2d:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = m4765b(r4, r5, r0)
            goto L37
        L36:
            r4 = r2
        L37:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.f8714k
            r0 = r0[r7]
            float[] r1 = r3.f8715l
            r1 = r1[r7]
            float[] r2 = r3.f8716m
            r7 = r2[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L51
            float r4 = r4 * r0
            float r4 = m4765b(r4, r1, r7)
            return r4
        L51:
            float r4 = -r4
            float r4 = r4 * r0
            float r4 = m4765b(r4, r1, r7)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p177x2.ViewOnTouchListenerC2141h.m4766a(float, float, float, int):float");
    }

    /* renamed from: c */
    public final float m4767c(float f7, float f8) {
        if (f8 != 0.0f) {
            int i7 = this.f8712i;
            if (i7 == 0 || i7 == 1) {
                if (f7 < f8) {
                    if (f7 >= 0.0f) {
                        return 1.0f - (f7 / f8);
                    }
                    if (this.f8720q && i7 == 1) {
                        return 1.0f;
                    }
                }
            } else if (i7 == 2 && f7 < 0.0f) {
                return f7 / (-f8);
            }
        }
        return 0.0f;
    }

    /* renamed from: d */
    public final void m4768d() {
        int i7 = 0;
        if (this.f8718o) {
            this.f8720q = false;
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        C2134a c2134a = this.f8706c;
        int i8 = (int) (jCurrentAnimationTimeMillis - c2134a.f8698e);
        int i9 = c2134a.f8695b;
        if (i8 > i9) {
            i7 = i9;
        } else if (i8 >= 0) {
            i7 = i8;
        }
        c2134a.f8702i = i7;
        c2134a.f8701h = c2134a.m4751a(jCurrentAnimationTimeMillis);
        c2134a.f8700g = jCurrentAnimationTimeMillis;
    }

    /* renamed from: e */
    public final boolean m4769e() {
        C1287n1 c1287n1;
        int count;
        C2134a c2134a = this.f8706c;
        float f7 = c2134a.f8697d;
        int iAbs = (int) (f7 / Math.abs(f7));
        Math.abs(c2134a.f8696c);
        if (iAbs != 0 && (count = (c1287n1 = this.f8722s).getCount()) != 0) {
            int childCount = c1287n1.getChildCount();
            int firstVisiblePosition = c1287n1.getFirstVisiblePosition();
            int i7 = firstVisiblePosition + childCount;
            if (iAbs <= 0 ? !(iAbs >= 0 || (firstVisiblePosition <= 0 && c1287n1.getChildAt(0).getTop() >= 0)) : !(i7 >= count && c1287n1.getChildAt(childCount - 1).getBottom() <= c1287n1.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f8721r
            r1 = 0
            if (r0 != 0) goto L7
            goto L7e
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7e
        L17:
            r7.m4768d()
            return r1
        L1b:
            r7.f8719p = r2
            r7.f8717n = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            l.n1 r4 = r7.f8708e
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.m4766a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.m4766a(r9, r8, r3, r2)
            x2.a r9 = r7.f8706c
            r9.f8696c = r0
            r9.f8697d = r8
            boolean r8 = r7.f8720q
            if (r8 != 0) goto L7e
            boolean r8 = r7.m4769e()
            if (r8 == 0) goto L7e
            androidx.activity.k r8 = r7.f8709f
            if (r8 != 0) goto L62
            androidx.activity.k r8 = new androidx.activity.k
            r9 = 9
            r8.<init>(r9, r7)
            r7.f8709f = r8
        L62:
            r7.f8720q = r2
            r7.f8718o = r2
            boolean r8 = r7.f8717n
            if (r8 != 0) goto L77
            int r8 = r7.f8713j
            if (r8 <= 0) goto L77
            androidx.activity.k r9 = r7.f8709f
            long r5 = (long) r8
            java.util.WeakHashMap r8 = p151t2.AbstractC1945z0.f7889a
            p151t2.AbstractC1889h0.m4283n(r4, r9, r5)
            goto L7c
        L77:
            androidx.activity.k r8 = r7.f8709f
            r8.run()
        L7c:
            r7.f8717n = r2
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p177x2.ViewOnTouchListenerC2141h.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}

package androidx.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.o */
/* loaded from: classes.dex */
public final class C0382o extends AbstractC0377m0 {

    /* renamed from: C */
    public static final int[] f2078C = {R.attr.state_pressed};

    /* renamed from: D */
    public static final int[] f2079D = new int[0];

    /* renamed from: A */
    public int f2080A;

    /* renamed from: B */
    public final RunnableC0370k f2081B;

    /* renamed from: a */
    public final int f2082a;

    /* renamed from: b */
    public final int f2083b;

    /* renamed from: c */
    public final StateListDrawable f2084c;

    /* renamed from: d */
    public final Drawable f2085d;

    /* renamed from: e */
    public final int f2086e;

    /* renamed from: f */
    public final int f2087f;

    /* renamed from: g */
    public final StateListDrawable f2088g;

    /* renamed from: h */
    public final Drawable f2089h;

    /* renamed from: i */
    public final int f2090i;

    /* renamed from: j */
    public final int f2091j;

    /* renamed from: k */
    public int f2092k;

    /* renamed from: l */
    public int f2093l;

    /* renamed from: m */
    public float f2094m;

    /* renamed from: n */
    public int f2095n;

    /* renamed from: o */
    public int f2096o;

    /* renamed from: p */
    public float f2097p;

    /* renamed from: s */
    public final RecyclerView f2100s;

    /* renamed from: z */
    public final ValueAnimator f2107z;

    /* renamed from: q */
    public int f2098q = 0;

    /* renamed from: r */
    public int f2099r = 0;

    /* renamed from: t */
    public boolean f2101t = false;

    /* renamed from: u */
    public boolean f2102u = false;

    /* renamed from: v */
    public int f2103v = 0;

    /* renamed from: w */
    public int f2104w = 0;

    /* renamed from: x */
    public final int[] f2105x = new int[2];

    /* renamed from: y */
    public final int[] f2106y = new int[2];

    public C0382o(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i7, int i8, int i9) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f2107z = valueAnimatorOfFloat;
        this.f2080A = 0;
        RunnableC0370k runnableC0370k = new RunnableC0370k(0, this);
        this.f2081B = runnableC0370k;
        C0373l c0373l = new C0373l(this);
        this.f2084c = stateListDrawable;
        this.f2085d = drawable;
        this.f2088g = stateListDrawable2;
        this.f2089h = drawable2;
        this.f2086e = Math.max(i7, stateListDrawable.getIntrinsicWidth());
        this.f2087f = Math.max(i7, drawable.getIntrinsicWidth());
        this.f2090i = Math.max(i7, stateListDrawable2.getIntrinsicWidth());
        this.f2091j = Math.max(i7, drawable2.getIntrinsicWidth());
        this.f2082a = i8;
        this.f2083b = i9;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new C0376m(0 == true ? 1 : 0, this));
        valueAnimatorOfFloat.addUpdateListener(new C0379n(this));
        RecyclerView recyclerView2 = this.f2100s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f1893p;
            AbstractC0386p0 abstractC0386p0 = recyclerView2.f1891o;
            if (abstractC0386p0 != null) {
                abstractC0386p0.mo1121c("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m1156O();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f2100s;
            recyclerView3.f1895q.remove(this);
            if (recyclerView3.f1897r == this) {
                recyclerView3.f1897r = null;
            }
            ArrayList arrayList2 = this.f2100s.f1882j0;
            if (arrayList2 != null) {
                arrayList2.remove(c0373l);
            }
            this.f2100s.removeCallbacks(runnableC0370k);
        }
        this.f2100s = recyclerView;
        recyclerView.m1175g(this);
        this.f2100s.f1895q.add(this);
        this.f2100s.m1176h(c0373l);
    }

    /* renamed from: e */
    public static int m1331e(float f7, float f8, int[] iArr, int i7, int i8, int i9) {
        int i10 = iArr[1] - iArr[0];
        if (i10 != 0) {
            int i11 = i7 - i9;
            int i12 = (int) (((f8 - f7) / i10) * i11);
            int i13 = i8 + i12;
            if (i13 < i11 && i13 >= 0) {
                return i12;
            }
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.AbstractC0377m0
    /* renamed from: b */
    public final void mo1315b(Canvas canvas, RecyclerView recyclerView) {
        int i7 = this.f2098q;
        RecyclerView recyclerView2 = this.f2100s;
        if (i7 != recyclerView2.getWidth() || this.f2099r != recyclerView2.getHeight()) {
            this.f2098q = recyclerView2.getWidth();
            this.f2099r = recyclerView2.getHeight();
            m1334f(0);
            return;
        }
        if (this.f2080A != 0) {
            if (this.f2101t) {
                int i8 = this.f2098q;
                int i9 = this.f2086e;
                int i10 = i8 - i9;
                int i11 = this.f2093l;
                int i12 = this.f2092k;
                int i13 = i11 - (i12 / 2);
                StateListDrawable stateListDrawable = this.f2084c;
                stateListDrawable.setBounds(0, 0, i9, i12);
                int i14 = this.f2087f;
                int i15 = this.f2099r;
                Drawable drawable = this.f2085d;
                drawable.setBounds(0, 0, i14, i15);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                if (AbstractC1893i0.m4298d(recyclerView2) == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i9, i13);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-i9, -i13);
                } else {
                    canvas.translate(i10, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i13);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i10, -i13);
                }
            }
            if (this.f2102u) {
                int i16 = this.f2099r;
                int i17 = this.f2090i;
                int i18 = i16 - i17;
                int i19 = this.f2096o;
                int i20 = this.f2095n;
                int i21 = i19 - (i20 / 2);
                StateListDrawable stateListDrawable2 = this.f2088g;
                stateListDrawable2.setBounds(0, 0, i20, i17);
                int i22 = this.f2098q;
                int i23 = this.f2091j;
                Drawable drawable2 = this.f2089h;
                drawable2.setBounds(0, 0, i22, i23);
                canvas.translate(0.0f, i18);
                drawable2.draw(canvas);
                canvas.translate(i21, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i21, -i18);
            }
        }
    }

    /* renamed from: c */
    public final boolean m1332c(float f7, float f8) {
        if (f8 < this.f2099r - this.f2090i) {
            return false;
        }
        int i7 = this.f2096o;
        int i8 = this.f2095n;
        return f7 >= ((float) (i7 - (i8 / 2))) && f7 <= ((float) ((i8 / 2) + i7));
    }

    /* renamed from: d */
    public final boolean m1333d(float f7, float f8) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4298d = AbstractC1893i0.m4298d(this.f2100s);
        int i7 = this.f2086e;
        if (iM4298d == 1) {
            if (f7 > i7 / 2) {
                return false;
            }
        } else if (f7 < this.f2098q - i7) {
            return false;
        }
        int i8 = this.f2093l;
        int i9 = this.f2092k / 2;
        return f8 >= ((float) (i8 - i9)) && f8 <= ((float) (i9 + i8));
    }

    /* renamed from: f */
    public final void m1334f(int i7) {
        RunnableC0370k runnableC0370k = this.f2081B;
        StateListDrawable stateListDrawable = this.f2084c;
        if (i7 == 2 && this.f2103v != 2) {
            stateListDrawable.setState(f2078C);
            this.f2100s.removeCallbacks(runnableC0370k);
        }
        if (i7 == 0) {
            this.f2100s.invalidate();
        } else {
            m1335g();
        }
        if (this.f2103v == 2 && i7 != 2) {
            stateListDrawable.setState(f2079D);
            this.f2100s.removeCallbacks(runnableC0370k);
            this.f2100s.postDelayed(runnableC0370k, 1200);
        } else if (i7 == 1) {
            this.f2100s.removeCallbacks(runnableC0370k);
            this.f2100s.postDelayed(runnableC0370k, 1500);
        }
        this.f2103v = i7;
    }

    /* renamed from: g */
    public final void m1335g() {
        int i7 = this.f2080A;
        ValueAnimator valueAnimator = this.f2107z;
        if (i7 != 0) {
            if (i7 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f2080A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}

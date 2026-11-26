package androidx.drawerlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.activity.RunnableC0064d;
import androidx.emoji2.text.C0241u;
import androidx.recyclerview.widget.C0357f1;
import com.google.android.material.datepicker.C0583g;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p013b3.C0505d;
import p019c3.AbstractC0554a;
import p028d3.C0721c;
import p028d3.C0722d;
import p028d3.C0723e;
import p028d3.InterfaceC0720b;
import p028d3.ViewOnApplyWindowInsetsListenerC0719a;
import p075j2.AbstractC1119b;
import p090l2.C1353c;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p153t4.C1960c;
import p158u2.C1988h;
import p160u4.C2016j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class DrawerLayout extends ViewGroup {

    /* renamed from: N */
    public static final int[] f1351N = {R.attr.colorPrimaryDark};

    /* renamed from: O */
    public static final int[] f1352O = {R.attr.layout_gravity};

    /* renamed from: P */
    public static final boolean f1353P;

    /* renamed from: Q */
    public static final boolean f1354Q;

    /* renamed from: R */
    public static final boolean f1355R;

    /* renamed from: A */
    public Drawable f1356A;

    /* renamed from: B */
    public CharSequence f1357B;

    /* renamed from: C */
    public CharSequence f1358C;

    /* renamed from: D */
    public Object f1359D;

    /* renamed from: E */
    public boolean f1360E;

    /* renamed from: F */
    public Drawable f1361F;

    /* renamed from: G */
    public Drawable f1362G;

    /* renamed from: H */
    public Drawable f1363H;

    /* renamed from: I */
    public Drawable f1364I;

    /* renamed from: J */
    public final ArrayList f1365J;

    /* renamed from: K */
    public Rect f1366K;

    /* renamed from: L */
    public Matrix f1367L;

    /* renamed from: M */
    public final C0001a f1368M;

    /* renamed from: c */
    public final C0583g f1369c;

    /* renamed from: d */
    public float f1370d;

    /* renamed from: e */
    public final int f1371e;

    /* renamed from: f */
    public int f1372f;

    /* renamed from: g */
    public float f1373g;

    /* renamed from: h */
    public final Paint f1374h;

    /* renamed from: i */
    public final C0505d f1375i;

    /* renamed from: j */
    public final C0505d f1376j;

    /* renamed from: k */
    public final C0723e f1377k;

    /* renamed from: l */
    public final C0723e f1378l;

    /* renamed from: m */
    public int f1379m;

    /* renamed from: n */
    public boolean f1380n;

    /* renamed from: o */
    public boolean f1381o;

    /* renamed from: p */
    public int f1382p;

    /* renamed from: q */
    public int f1383q;

    /* renamed from: r */
    public int f1384r;

    /* renamed from: s */
    public int f1385s;

    /* renamed from: t */
    public boolean f1386t;

    /* renamed from: u */
    public InterfaceC0720b f1387u;

    /* renamed from: v */
    public ArrayList f1388v;

    /* renamed from: w */
    public float f1389w;

    /* renamed from: x */
    public float f1390x;

    /* renamed from: y */
    public Drawable f1391y;

    /* renamed from: z */
    public Drawable f1392z;

    static {
        int i7 = Build.VERSION.SDK_INT;
        f1353P = true;
        f1354Q = true;
        f1355R = i7 >= 29;
    }

    public DrawerLayout(Context context) {
        this(context, null);
    }

    /* renamed from: h */
    public static boolean m780h(View view) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return (AbstractC1889h0.m4272c(view) == 4 || AbstractC1889h0.m4272c(view) == 2) ? false : true;
    }

    /* renamed from: i */
    public static boolean m781i(View view) {
        return ((C0721c) view.getLayoutParams()).f4616a == 0;
    }

    /* renamed from: j */
    public static boolean m782j(View view) {
        if (m783k(view)) {
            return (((C0721c) view.getLayoutParams()).f4619d & 1) == 1;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer");
    }

    /* renamed from: k */
    public static boolean m783k(View view) {
        int i7 = ((C0721c) view.getLayoutParams()).f4616a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(view));
        return ((absoluteGravity & 3) == 0 && (absoluteGravity & 5) == 0) ? false : true;
    }

    /* renamed from: a */
    public final boolean m784a(int i7, View view) {
        return (m790g(view) & i7) == i7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i7, int i8) {
        ArrayList arrayList2;
        if (getDescendantFocusability() == 393216) {
            return;
        }
        int childCount = getChildCount();
        int i9 = 0;
        boolean z6 = false;
        while (true) {
            arrayList2 = this.f1365J;
            if (i9 >= childCount) {
                break;
            }
            View childAt = getChildAt(i9);
            if (!m783k(childAt)) {
                arrayList2.add(childAt);
            } else if (m782j(childAt)) {
                childAt.addFocusables(arrayList, i7, i8);
                z6 = true;
            }
            i9++;
        }
        if (!z6) {
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) arrayList2.get(i10);
                if (view.getVisibility() == 0) {
                    view.addFocusables(arrayList, i7, i8);
                }
            }
        }
        arrayList2.clear();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i7, ViewGroup.LayoutParams layoutParams) {
        View childAt;
        super.addView(view, i7, layoutParams);
        int childCount = getChildCount();
        int i8 = 0;
        while (true) {
            if (i8 >= childCount) {
                childAt = null;
                break;
            }
            childAt = getChildAt(i8);
            if ((((C0721c) childAt.getLayoutParams()).f4619d & 1) == 1) {
                break;
            } else {
                i8++;
            }
        }
        if (childAt != null || m783k(view)) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4288s(view, 4);
        } else {
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4288s(view, 1);
        }
        if (f1353P) {
            return;
        }
        AbstractC1945z0.m4474p(view, this.f1369c);
    }

    /* renamed from: b */
    public final void m785b(View view, boolean z6) {
        if (!m783k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0721c c0721c = (C0721c) view.getLayoutParams();
        if (this.f1381o) {
            c0721c.f4617b = 0.0f;
            c0721c.f4619d = 0;
        } else if (z6) {
            c0721c.f4619d |= 4;
            if (m784a(3, view)) {
                this.f1375i.m1727r(view, -view.getWidth(), view.getTop());
            } else {
                this.f1376j.m1727r(view, getWidth(), view.getTop());
            }
        } else {
            float f7 = ((C0721c) view.getLayoutParams()).f4617b;
            float width = view.getWidth();
            int i7 = ((int) (width * 0.0f)) - ((int) (f7 * width));
            if (!m784a(3, view)) {
                i7 = -i7;
            }
            view.offsetLeftAndRight(i7);
            m793n(view, 0.0f);
            m796q(0, view);
            view.setVisibility(4);
        }
        invalidate();
    }

    /* renamed from: c */
    public final void m786c(boolean z6) {
        int childCount = getChildCount();
        boolean zM1727r = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            C0721c c0721c = (C0721c) childAt.getLayoutParams();
            if (m783k(childAt) && (!z6 || c0721c.f4618c)) {
                zM1727r |= m784a(3, childAt) ? this.f1375i.m1727r(childAt, -childAt.getWidth(), childAt.getTop()) : this.f1376j.m1727r(childAt, getWidth(), childAt.getTop());
                c0721c.f4618c = false;
            }
        }
        C0723e c0723e = this.f1377k;
        c0723e.f4628n.removeCallbacks(c0723e.f4627m);
        C0723e c0723e2 = this.f1378l;
        c0723e2.f4628n.removeCallbacks(c0723e2.f4627m);
        if (zM1727r) {
            invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0721c) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final void computeScroll() {
        int childCount = getChildCount();
        float fMax = 0.0f;
        for (int i7 = 0; i7 < childCount; i7++) {
            fMax = Math.max(fMax, ((C0721c) getChildAt(i7).getLayoutParams()).f4617b);
        }
        this.f1373g = fMax;
        boolean zM1716g = this.f1375i.m1716g();
        boolean zM1716g2 = this.f1376j.m1716g();
        if (zM1716g || zM1716g2) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    /* renamed from: d */
    public final View m787d(int i7) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(this)) & 7;
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if ((m790g(childAt) & 7) == absoluteGravity) {
                return childAt;
            }
        }
        return null;
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        boolean zDispatchGenericMotionEvent;
        if ((motionEvent.getSource() & 2) == 0 || motionEvent.getAction() == 10 || this.f1373g <= 0.0f) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        int childCount = getChildCount();
        if (childCount == 0) {
            return false;
        }
        float x5 = motionEvent.getX();
        float y6 = motionEvent.getY();
        for (int i7 = childCount - 1; i7 >= 0; i7--) {
            View childAt = getChildAt(i7);
            if (this.f1366K == null) {
                this.f1366K = new Rect();
            }
            childAt.getHitRect(this.f1366K);
            if (this.f1366K.contains((int) x5, (int) y6) && !m781i(childAt)) {
                if (childAt.getMatrix().isIdentity()) {
                    float scrollX = getScrollX() - childAt.getLeft();
                    float scrollY = getScrollY() - childAt.getTop();
                    motionEvent.offsetLocation(scrollX, scrollY);
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEvent);
                    motionEvent.offsetLocation(-scrollX, -scrollY);
                } else {
                    float scrollX2 = getScrollX() - childAt.getLeft();
                    float scrollY2 = getScrollY() - childAt.getTop();
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(scrollX2, scrollY2);
                    Matrix matrix = childAt.getMatrix();
                    if (!matrix.isIdentity()) {
                        if (this.f1367L == null) {
                            this.f1367L = new Matrix();
                        }
                        matrix.invert(this.f1367L);
                        motionEventObtain.transform(this.f1367L);
                    }
                    zDispatchGenericMotionEvent = childAt.dispatchGenericMotionEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                if (zDispatchGenericMotionEvent) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j7) {
        Drawable background;
        int height = getHeight();
        boolean zM781i = m781i(view);
        int width = getWidth();
        int iSave = canvas.save();
        int i7 = 0;
        if (zM781i) {
            int childCount = getChildCount();
            int i8 = 0;
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = getChildAt(i9);
                if (childAt != view && childAt.getVisibility() == 0 && (background = childAt.getBackground()) != null && background.getOpacity() == -1 && m783k(childAt) && childAt.getHeight() >= height) {
                    if (m784a(3, childAt)) {
                        int right = childAt.getRight();
                        if (right > i8) {
                            i8 = right;
                        }
                    } else {
                        int left = childAt.getLeft();
                        if (left < width) {
                            width = left;
                        }
                    }
                }
            }
            canvas.clipRect(i8, 0, width, getHeight());
            i7 = i8;
        }
        boolean zDrawChild = super.drawChild(canvas, view, j7);
        canvas.restoreToCount(iSave);
        float f7 = this.f1373g;
        if (f7 > 0.0f && zM781i) {
            int i10 = this.f1372f;
            Paint paint = this.f1374h;
            paint.setColor((i10 & 16777215) | (((int) ((((-16777216) & i10) >>> 24) * f7)) << 24));
            canvas.drawRect(i7, 0.0f, width, getHeight(), paint);
            return zDrawChild;
        }
        if (this.f1392z != null && m784a(3, view)) {
            int intrinsicWidth = this.f1392z.getIntrinsicWidth();
            int right2 = view.getRight();
            float fMax = Math.max(0.0f, Math.min(right2 / this.f1375i.f2852o, 1.0f));
            this.f1392z.setBounds(right2, view.getTop(), intrinsicWidth + right2, view.getBottom());
            this.f1392z.setAlpha((int) (fMax * 255.0f));
            this.f1392z.draw(canvas);
            return zDrawChild;
        }
        if (this.f1356A != null && m784a(5, view)) {
            int intrinsicWidth2 = this.f1356A.getIntrinsicWidth();
            int left2 = view.getLeft();
            float fMax2 = Math.max(0.0f, Math.min((getWidth() - left2) / this.f1376j.f2852o, 1.0f));
            this.f1356A.setBounds(left2 - intrinsicWidth2, view.getTop(), left2, view.getBottom());
            this.f1356A.setAlpha((int) (fMax2 * 255.0f));
            this.f1356A.draw(canvas);
        }
        return zDrawChild;
    }

    /* renamed from: e */
    public final View m788e() {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (m783k(childAt)) {
                if (!m783k(childAt)) {
                    throw new IllegalArgumentException("View " + childAt + " is not a drawer");
                }
                if (((C0721c) childAt.getLayoutParams()).f4617b > 0.0f) {
                    return childAt;
                }
            }
        }
        return null;
    }

    /* renamed from: f */
    public final int m789f(View view) {
        if (!m783k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a drawer");
        }
        int i7 = ((C0721c) view.getLayoutParams()).f4616a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4298d = AbstractC1893i0.m4298d(this);
        if (i7 == 3) {
            int i8 = this.f1382p;
            if (i8 != 3) {
                return i8;
            }
            int i9 = iM4298d == 0 ? this.f1384r : this.f1385s;
            if (i9 != 3) {
                return i9;
            }
            return 0;
        }
        if (i7 == 5) {
            int i10 = this.f1383q;
            if (i10 != 3) {
                return i10;
            }
            int i11 = iM4298d == 0 ? this.f1385s : this.f1384r;
            if (i11 != 3) {
                return i11;
            }
            return 0;
        }
        if (i7 == 8388611) {
            int i12 = this.f1384r;
            if (i12 != 3) {
                return i12;
            }
            int i13 = iM4298d == 0 ? this.f1382p : this.f1383q;
            if (i13 != 3) {
                return i13;
            }
            return 0;
        }
        if (i7 != 8388613) {
            return 0;
        }
        int i14 = this.f1385s;
        if (i14 != 3) {
            return i14;
        }
        int i15 = iM4298d == 0 ? this.f1383q : this.f1382p;
        if (i15 != 3) {
            return i15;
        }
        return 0;
    }

    /* renamed from: g */
    public final int m790g(View view) {
        int i7 = ((C0721c) view.getLayoutParams()).f4616a;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(this));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        C0721c c0721c = new C0721c(-1, -1);
        c0721c.f4616a = 0;
        return c0721c;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0721c) {
            C0721c c0721c = (C0721c) layoutParams;
            C0721c c0721c2 = new C0721c(c0721c);
            c0721c2.f4616a = 0;
            c0721c2.f4616a = c0721c.f4616a;
            return c0721c2;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            C0721c c0721c3 = new C0721c((ViewGroup.MarginLayoutParams) layoutParams);
            c0721c3.f4616a = 0;
            return c0721c3;
        }
        C0721c c0721c4 = new C0721c(layoutParams);
        c0721c4.f4616a = 0;
        return c0721c4;
    }

    public float getDrawerElevation() {
        if (f1354Q) {
            return this.f1370d;
        }
        return 0.0f;
    }

    public Drawable getStatusBarBackgroundDrawable() {
        return this.f1391y;
    }

    /* renamed from: l */
    public final void m791l(View view) {
        if (!m783k(view)) {
            throw new IllegalArgumentException("View " + view + " is not a sliding drawer");
        }
        C0721c c0721c = (C0721c) view.getLayoutParams();
        if (this.f1381o) {
            c0721c.f4617b = 1.0f;
            c0721c.f4619d = 1;
            m795p(view, true);
            m794o(view);
        } else {
            c0721c.f4619d |= 2;
            if (m784a(3, view)) {
                this.f1375i.m1727r(view, 0, view.getTop());
            } else {
                this.f1376j.m1727r(view, getWidth() - view.getWidth(), view.getTop());
            }
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m792m() {
        /*
            r3 = this;
            boolean r0 = androidx.drawerlayout.widget.DrawerLayout.f1354Q
            if (r0 == 0) goto L5
            return
        L5:
            java.util.WeakHashMap r0 = p151t2.AbstractC1945z0.f7889a
            int r0 = p151t2.AbstractC1893i0.m4298d(r3)
            if (r0 != 0) goto L1d
            android.graphics.drawable.Drawable r1 = r3.f1361F
            if (r1 == 0) goto L2d
            boolean r2 = p098m2.AbstractC1427a.m3415d(r1)
            if (r2 == 0) goto L1a
            p098m2.AbstractC1429c.m3427b(r1, r0)
        L1a:
            android.graphics.drawable.Drawable r0 = r3.f1361F
            goto L2f
        L1d:
            android.graphics.drawable.Drawable r1 = r3.f1362G
            if (r1 == 0) goto L2d
            boolean r2 = p098m2.AbstractC1427a.m3415d(r1)
            if (r2 == 0) goto L2a
            p098m2.AbstractC1429c.m3427b(r1, r0)
        L2a:
            android.graphics.drawable.Drawable r0 = r3.f1362G
            goto L2f
        L2d:
            android.graphics.drawable.Drawable r0 = r3.f1363H
        L2f:
            r3.f1392z = r0
            int r0 = p151t2.AbstractC1893i0.m4298d(r3)
            if (r0 != 0) goto L47
            android.graphics.drawable.Drawable r1 = r3.f1362G
            if (r1 == 0) goto L57
            boolean r2 = p098m2.AbstractC1427a.m3415d(r1)
            if (r2 == 0) goto L44
            p098m2.AbstractC1429c.m3427b(r1, r0)
        L44:
            android.graphics.drawable.Drawable r0 = r3.f1362G
            goto L59
        L47:
            android.graphics.drawable.Drawable r1 = r3.f1361F
            if (r1 == 0) goto L57
            boolean r2 = p098m2.AbstractC1427a.m3415d(r1)
            if (r2 == 0) goto L54
            p098m2.AbstractC1429c.m3427b(r1, r0)
        L54:
            android.graphics.drawable.Drawable r0 = r3.f1361F
            goto L59
        L57:
            android.graphics.drawable.Drawable r0 = r3.f1364I
        L59:
            r3.f1356A = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.m792m():void");
    }

    /* renamed from: n */
    public final void m793n(View view, float f7) {
        C0721c c0721c = (C0721c) view.getLayoutParams();
        if (f7 == c0721c.f4617b) {
            return;
        }
        c0721c.f4617b = f7;
        ArrayList arrayList = this.f1388v;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((InterfaceC0720b) this.f1388v.get(size)).getClass();
            }
        }
    }

    /* renamed from: o */
    public final void m794o(View view) {
        C1988h c1988h = C1988h.f7985n;
        AbstractC1945z0.m4470l(c1988h.m4503a(), view);
        if (!m782j(view) || m789f(view) == 2) {
            return;
        }
        AbstractC1945z0.m4472n(view, c1988h, null, this.f1368M);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f1381o = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f1381o = true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1360E || this.f1391y == null) {
            return;
        }
        Object obj = this.f1359D;
        int systemWindowInsetTop = obj != null ? ((WindowInsets) obj).getSystemWindowInsetTop() : 0;
        if (systemWindowInsetTop > 0) {
            this.f1391y.setBounds(0, 0, getWidth(), systemWindowInsetTop);
            this.f1391y.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            int r0 = r9.getActionMasked()
            b3.d r1 = r8.f1375i
            boolean r2 = r1.m1726q(r9)
            b3.d r3 = r8.f1376j
            boolean r3 = r3.m1726q(r9)
            r2 = r2 | r3
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L65
            if (r0 == r3) goto L5e
            r9 = 2
            if (r0 == r9) goto L1e
            r9 = 3
            if (r0 == r9) goto L5e
            goto L63
        L1e:
            float[] r9 = r1.f2841d
            int r9 = r9.length
            r0 = r4
        L22:
            if (r0 >= r9) goto L63
            int r5 = r1.f2848k
            int r6 = r3 << r0
            r5 = r5 & r6
            if (r5 == 0) goto L5b
            float[] r5 = r1.f2843f
            r5 = r5[r0]
            float[] r6 = r1.f2841d
            r6 = r6[r0]
            float r5 = r5 - r6
            float[] r6 = r1.f2844g
            r6 = r6[r0]
            float[] r7 = r1.f2842e
            r7 = r7[r0]
            float r6 = r6 - r7
            float r5 = r5 * r5
            float r6 = r6 * r6
            float r6 = r6 + r5
            int r5 = r1.f2839b
            int r5 = r5 * r5
            float r5 = (float) r5
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto L5b
            d3.e r9 = r8.f1377k
            androidx.drawerlayout.widget.DrawerLayout r0 = r9.f4628n
            androidx.activity.k r9 = r9.f4627m
            r0.removeCallbacks(r9)
            d3.e r9 = r8.f1378l
            androidx.drawerlayout.widget.DrawerLayout r0 = r9.f4628n
            androidx.activity.k r9 = r9.f4627m
            r0.removeCallbacks(r9)
            goto L63
        L5b:
            int r0 = r0 + 1
            goto L22
        L5e:
            r8.m786c(r3)
            r8.f1386t = r4
        L63:
            r9 = r4
            goto L8b
        L65:
            float r0 = r9.getX()
            float r9 = r9.getY()
            r8.f1389w = r0
            r8.f1390x = r9
            float r5 = r8.f1373g
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto L88
            int r0 = (int) r0
            int r9 = (int) r9
            android.view.View r9 = r1.m1717h(r0, r9)
            if (r9 == 0) goto L88
            boolean r9 = m781i(r9)
            if (r9 == 0) goto L88
            r9 = r3
            goto L89
        L88:
            r9 = r4
        L89:
            r8.f1386t = r4
        L8b:
            if (r2 != 0) goto Lae
            if (r9 != 0) goto Lae
            int r9 = r8.getChildCount()
            r0 = r4
        L94:
            if (r0 >= r9) goto La8
            android.view.View r1 = r8.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            d3.c r1 = (p028d3.C0721c) r1
            boolean r1 = r1.f4618c
            if (r1 == 0) goto La5
            goto Lae
        La5:
            int r0 = r0 + 1
            goto L94
        La8:
            boolean r9 = r8.f1386t
            if (r9 == 0) goto Lad
            goto Lae
        Lad:
            return r4
        Lae:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (i7 != 4 || m788e() == null) {
            return super.onKeyDown(i7, keyEvent);
        }
        keyEvent.startTracking();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        if (i7 != 4) {
            return super.onKeyUp(i7, keyEvent);
        }
        View viewM788e = m788e();
        if (viewM788e != null && m789f(viewM788e) == 0) {
            m786c(false);
        }
        return viewM788e != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        WindowInsets rootWindowInsets;
        float f7;
        int i11;
        boolean z7 = true;
        this.f1380n = true;
        int i12 = i9 - i7;
        int childCount = getChildCount();
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0721c c0721c = (C0721c) childAt.getLayoutParams();
                if (m781i(childAt)) {
                    int i14 = ((ViewGroup.MarginLayoutParams) c0721c).leftMargin;
                    childAt.layout(i14, ((ViewGroup.MarginLayoutParams) c0721c).topMargin, childAt.getMeasuredWidth() + i14, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0721c).topMargin);
                } else {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (m784a(3, childAt)) {
                        float f8 = measuredWidth;
                        i11 = (-measuredWidth) + ((int) (c0721c.f4617b * f8));
                        f7 = (measuredWidth + i11) / f8;
                    } else {
                        float f9 = measuredWidth;
                        f7 = (i12 - r11) / f9;
                        i11 = i12 - ((int) (c0721c.f4617b * f9));
                    }
                    boolean z8 = f7 != c0721c.f4617b ? z7 : false;
                    int i15 = c0721c.f4616a & 112;
                    if (i15 == 16) {
                        int i16 = i10 - i8;
                        int i17 = (i16 - measuredHeight) / 2;
                        int i18 = ((ViewGroup.MarginLayoutParams) c0721c).topMargin;
                        if (i17 < i18) {
                            i17 = i18;
                        } else {
                            int i19 = i17 + measuredHeight;
                            int i20 = i16 - ((ViewGroup.MarginLayoutParams) c0721c).bottomMargin;
                            if (i19 > i20) {
                                i17 = i20 - measuredHeight;
                            }
                        }
                        childAt.layout(i11, i17, measuredWidth + i11, measuredHeight + i17);
                    } else if (i15 != 80) {
                        int i21 = ((ViewGroup.MarginLayoutParams) c0721c).topMargin;
                        childAt.layout(i11, i21, measuredWidth + i11, measuredHeight + i21);
                    } else {
                        int i22 = i10 - i8;
                        childAt.layout(i11, (i22 - ((ViewGroup.MarginLayoutParams) c0721c).bottomMargin) - childAt.getMeasuredHeight(), measuredWidth + i11, i22 - ((ViewGroup.MarginLayoutParams) c0721c).bottomMargin);
                    }
                    if (z8) {
                        m793n(childAt, f7);
                    }
                    int i23 = c0721c.f4617b > 0.0f ? 0 : 4;
                    if (childAt.getVisibility() != i23) {
                        childAt.setVisibility(i23);
                    }
                }
            }
            i13++;
            z7 = true;
        }
        if (f1355R && (rootWindowInsets = getRootWindowInsets()) != null) {
            C1353c c1353cMo4226i = C1879e2.m4254h(null, rootWindowInsets).f7805a.mo4226i();
            C0505d c0505d = this.f1375i;
            c0505d.f2852o = Math.max(c0505d.f2853p, c1353cMo4226i.f6529a);
            C0505d c0505d2 = this.f1376j;
            c0505d2.f2852o = Math.max(c0505d2.f2853p, c1353cMo4226i.f6531c);
        }
        this.f1380n = false;
        this.f1381o = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r18, int r19) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onMeasure(int, int):void");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        View viewM787d;
        if (!(parcelable instanceof C0722d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0722d c0722d = (C0722d) parcelable;
        super.onRestoreInstanceState(c0722d.f90c);
        int i7 = c0722d.f4620e;
        if (i7 != 0 && (viewM787d = m787d(i7)) != null) {
            m791l(viewM787d);
        }
        int i8 = c0722d.f4621f;
        if (i8 != 3) {
            setDrawerLockMode(i8, 3);
        }
        int i9 = c0722d.f4622g;
        if (i9 != 3) {
            setDrawerLockMode(i9, 5);
        }
        int i10 = c0722d.f4623h;
        if (i10 != 3) {
            setDrawerLockMode(i10, 8388611);
        }
        int i11 = c0722d.f4624i;
        if (i11 != 3) {
            setDrawerLockMode(i11, 8388613);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i7) {
        m792m();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0722d c0722d = new C0722d(super.onSaveInstanceState());
        c0722d.f4620e = 0;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            C0721c c0721c = (C0721c) getChildAt(i7).getLayoutParams();
            int i8 = c0721c.f4619d;
            boolean z6 = i8 == 1;
            boolean z7 = i8 == 2;
            if (z6 || z7) {
                c0722d.f4620e = c0721c.f4616a;
                break;
            }
        }
        c0722d.f4621f = this.f1382p;
        c0722d.f4622g = this.f1383q;
        c0722d.f4623h = this.f1384r;
        c0722d.f4624i = this.f1385s;
        return c0722d;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            b3.d r0 = r6.f1375i
            r0.m1719j(r7)
            b3.d r1 = r6.f1376j
            r1.m1719j(r7)
            int r1 = r7.getAction()
            r1 = r1 & 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L70
            if (r1 == r3) goto L20
            r7 = 3
            if (r1 == r7) goto L1a
            return r3
        L1a:
            r6.m786c(r3)
            r6.f1386t = r2
            return r3
        L20:
            float r1 = r7.getX()
            float r7 = r7.getY()
            int r4 = (int) r1
            int r5 = (int) r7
            android.view.View r4 = r0.m1717h(r4, r5)
            if (r4 == 0) goto L6b
            boolean r4 = m781i(r4)
            if (r4 == 0) goto L6b
            float r4 = r6.f1389w
            float r1 = r1 - r4
            float r4 = r6.f1390x
            float r7 = r7 - r4
            int r0 = r0.f2839b
            float r1 = r1 * r1
            float r7 = r7 * r7
            float r7 = r7 + r1
            int r0 = r0 * r0
            float r0 = (float) r0
            int r7 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r7 >= 0) goto L6b
            int r7 = r6.getChildCount()
            r0 = r2
        L4c:
            if (r0 >= r7) goto L61
            android.view.View r1 = r6.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r4 = r1.getLayoutParams()
            d3.c r4 = (p028d3.C0721c) r4
            int r4 = r4.f4619d
            r4 = r4 & r3
            if (r4 != r3) goto L5e
            goto L62
        L5e:
            int r0 = r0 + 1
            goto L4c
        L61:
            r1 = 0
        L62:
            if (r1 == 0) goto L6b
            int r7 = r6.m789f(r1)
            r0 = 2
            if (r7 != r0) goto L6c
        L6b:
            r2 = r3
        L6c:
            r6.m786c(r2)
            return r3
        L70:
            float r0 = r7.getX()
            float r7 = r7.getY()
            r6.f1389w = r0
            r6.f1390x = r7
            r6.f1386t = r2
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.drawerlayout.widget.DrawerLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m795p(View view, boolean z6) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if ((z6 || m783k(childAt)) && !(z6 && childAt == view)) {
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4288s(childAt, 4);
            } else {
                WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
                AbstractC1889h0.m4288s(childAt, 1);
            }
        }
    }

    /* renamed from: q */
    public final void m796q(int i7, View view) {
        int i8;
        View rootView;
        int i9 = this.f1375i.f2838a;
        int i10 = this.f1376j.f2838a;
        if (i9 == 1 || i10 == 1) {
            i8 = 1;
        } else {
            i8 = 2;
            if (i9 != 2 && i10 != 2) {
                i8 = 0;
            }
        }
        if (view != null && i7 == 0) {
            float f7 = ((C0721c) view.getLayoutParams()).f4617b;
            if (f7 == 0.0f) {
                C0721c c0721c = (C0721c) view.getLayoutParams();
                if ((c0721c.f4619d & 1) == 1) {
                    c0721c.f4619d = 0;
                    ArrayList arrayList = this.f1388v;
                    if (arrayList != null) {
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            NavigationView navigationView = ((C2016j) ((InterfaceC0720b) this.f1388v.get(size))).f8010a;
                            if (view == navigationView) {
                                C0241u c0241u = navigationView.f3663u;
                                C1960c c1960c = (C1960c) c0241u.f1449d;
                                if (c1960c != null) {
                                    c1960c.m4478c((FrameLayout) c0241u.f1451f);
                                }
                            }
                        }
                    }
                    m795p(view, false);
                    m794o(view);
                    if (hasWindowFocus() && (rootView = getRootView()) != null) {
                        rootView.sendAccessibilityEvent(32);
                    }
                }
            } else if (f7 == 1.0f) {
                C0721c c0721c2 = (C0721c) view.getLayoutParams();
                if ((c0721c2.f4619d & 1) == 0) {
                    c0721c2.f4619d = 1;
                    ArrayList arrayList2 = this.f1388v;
                    if (arrayList2 != null) {
                        for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                            NavigationView navigationView2 = ((C2016j) ((InterfaceC0720b) this.f1388v.get(size2))).f8010a;
                            if (view == navigationView2) {
                                C0241u c0241u2 = navigationView2.f3663u;
                                Objects.requireNonNull(c0241u2);
                                view.post(new RunnableC0064d(15, c0241u2));
                            }
                        }
                    }
                    m795p(view, true);
                    m794o(view);
                    if (hasWindowFocus()) {
                        sendAccessibilityEvent(32);
                    }
                }
            }
        }
        if (i8 != this.f1379m) {
            this.f1379m = i8;
            ArrayList arrayList3 = this.f1388v;
            if (arrayList3 != null) {
                for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                    ((InterfaceC0720b) this.f1388v.get(size3)).getClass();
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z6) {
        super.requestDisallowInterceptTouchEvent(z6);
        if (z6) {
            m786c(true);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1380n) {
            return;
        }
        super.requestLayout();
    }

    public void setChildInsets(Object obj, boolean z6) {
        this.f1359D = obj;
        this.f1360E = z6;
        setWillNotDraw(!z6 && getBackground() == null);
        requestLayout();
    }

    public void setDrawerElevation(float f7) {
        this.f1370d = f7;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (m783k(childAt)) {
                float f8 = this.f1370d;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1909n0.m4356s(childAt, f8);
            }
        }
    }

    @Deprecated
    public void setDrawerListener(InterfaceC0720b interfaceC0720b) {
        ArrayList arrayList;
        InterfaceC0720b interfaceC0720b2 = this.f1387u;
        if (interfaceC0720b2 != null && (arrayList = this.f1388v) != null) {
            arrayList.remove(interfaceC0720b2);
        }
        if (interfaceC0720b != null) {
            if (this.f1388v == null) {
                this.f1388v = new ArrayList();
            }
            this.f1388v.add(interfaceC0720b);
        }
        this.f1387u = interfaceC0720b;
    }

    public void setDrawerLockMode(int i7) {
        setDrawerLockMode(i7, 3);
        setDrawerLockMode(i7, 5);
    }

    public void setDrawerShadow(Drawable drawable, int i7) {
        if (f1354Q) {
            return;
        }
        if ((i7 & 8388611) == 8388611) {
            this.f1361F = drawable;
        } else if ((i7 & 8388613) == 8388613) {
            this.f1362G = drawable;
        } else if ((i7 & 3) == 3) {
            this.f1363H = drawable;
        } else if ((i7 & 5) != 5) {
            return;
        } else {
            this.f1364I = drawable;
        }
        m792m();
        invalidate();
    }

    public void setDrawerTitle(int i7, CharSequence charSequence) {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, AbstractC1893i0.m4298d(this));
        if (absoluteGravity == 3) {
            this.f1357B = charSequence;
        } else if (absoluteGravity == 5) {
            this.f1358C = charSequence;
        }
    }

    public void setScrimColor(int i7) {
        this.f1372f = i7;
        invalidate();
    }

    public void setStatusBarBackground(Drawable drawable) {
        this.f1391y = drawable;
        invalidate();
    }

    public void setStatusBarBackgroundColor(int i7) {
        this.f1391y = new ColorDrawable(i7);
        invalidate();
    }

    public DrawerLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.drawerLayoutStyle);
    }

    public DrawerLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f1369c = new C0583g(3);
        this.f1372f = -1728053248;
        this.f1374h = new Paint();
        this.f1381o = true;
        this.f1382p = 3;
        this.f1383q = 3;
        this.f1384r = 3;
        this.f1385s = 3;
        this.f1361F = null;
        this.f1362G = null;
        this.f1363H = null;
        this.f1364I = null;
        this.f1368M = new C0001a(7, this);
        setDescendantFocusability(262144);
        float f7 = getResources().getDisplayMetrics().density;
        this.f1371e = (int) ((64.0f * f7) + 0.5f);
        float f8 = f7 * 400.0f;
        C0723e c0723e = new C0723e(this, 3);
        this.f1377k = c0723e;
        C0723e c0723e2 = new C0723e(this, 5);
        this.f1378l = c0723e2;
        C0505d c0505d = new C0505d(getContext(), this, c0723e);
        c0505d.f2839b = (int) (c0505d.f2839b * 1.0f);
        this.f1375i = c0505d;
        c0505d.f2854q = 1;
        c0505d.f2851n = f8;
        c0723e.f4626l = c0505d;
        C0505d c0505d2 = new C0505d(getContext(), this, c0723e2);
        c0505d2.f2839b = (int) (1.0f * c0505d2.f2839b);
        this.f1376j = c0505d2;
        c0505d2.f2854q = 2;
        c0505d2.f2851n = f8;
        c0723e2.f4626l = c0505d2;
        setFocusableInTouchMode(true);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4288s(this, 1);
        AbstractC1945z0.m4474p(this, new C0357f1(this));
        setMotionEventSplittingEnabled(false);
        if (AbstractC1889h0.m4271b(this)) {
            setOnApplyWindowInsetsListener(new ViewOnApplyWindowInsetsListenerC0719a());
            setSystemUiVisibility(1280);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(f1351N);
            try {
                this.f1391y = typedArrayObtainStyledAttributes.getDrawable(0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC0554a.f3028a, i7, 0);
        try {
            if (typedArrayObtainStyledAttributes2.hasValue(0)) {
                this.f1370d = typedArrayObtainStyledAttributes2.getDimension(0, 0.0f);
            } else {
                this.f1370d = getResources().getDimension(com.sekolah.cbt.R.dimen.def_drawer_elevation);
            }
            typedArrayObtainStyledAttributes2.recycle();
            this.f1365J = new ArrayList();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th;
        }
    }

    public void setDrawerLockMode(int i7, int i8) {
        View viewM787d;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int absoluteGravity = Gravity.getAbsoluteGravity(i8, AbstractC1893i0.m4298d(this));
        if (i8 == 3) {
            this.f1382p = i7;
        } else if (i8 == 5) {
            this.f1383q = i7;
        } else if (i8 == 8388611) {
            this.f1384r = i7;
        } else if (i8 == 8388613) {
            this.f1385s = i7;
        }
        if (i7 != 0) {
            (absoluteGravity == 3 ? this.f1375i : this.f1376j).m1710a();
        }
        if (i7 != 1) {
            if (i7 == 2 && (viewM787d = m787d(absoluteGravity)) != null) {
                m791l(viewM787d);
                return;
            }
            return;
        }
        View viewM787d2 = m787d(absoluteGravity);
        if (viewM787d2 != null) {
            m785b(viewM787d2, true);
        }
    }

    public void setStatusBarBackground(int i7) {
        this.f1391y = i7 != 0 ? AbstractC1119b.m2974b(getContext(), i7) : null;
        invalidate();
    }

    public void setDrawerShadow(int i7, int i8) {
        setDrawerShadow(AbstractC1119b.m2974b(getContext(), i7), i8);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C0721c c0721c = new C0721c(context, attributeSet);
        c0721c.f4616a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f1352O);
        c0721c.f4616a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return c0721c;
    }

    public void setDrawerLockMode(int i7, View view) {
        if (m783k(view)) {
            setDrawerLockMode(i7, ((C0721c) view.getLayoutParams()).f4616a);
            return;
        }
        throw new IllegalArgumentException("View " + view + " is not a drawer with appropriate layout_gravity");
    }
}

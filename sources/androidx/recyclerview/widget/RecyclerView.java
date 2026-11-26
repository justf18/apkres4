package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p001a0.C0023w;
import p099m3.AbstractC1433a;
import p122p2.AbstractC1609l;
import p122p2.AbstractC1610m;
import p126q.C1663j;
import p126q.C1673t;
import p151t2.AbstractC1862a1;
import p151t2.AbstractC1870c1;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1918q0;
import p151t2.AbstractC1945z0;
import p151t2.C1926t;
import p151t2.InterfaceC1923s;
import p158u2.AbstractC1982b;
import p166v3.C2036g;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements InterfaceC1923s {

    /* renamed from: x0 */
    public static final int[] f1839x0 = {R.attr.nestedScrollingEnabled};

    /* renamed from: y0 */
    public static final Class[] f1840y0;

    /* renamed from: z0 */
    public static final InterpolatorC0350d0 f1841z0;

    /* renamed from: A */
    public boolean f1842A;

    /* renamed from: B */
    public final AccessibilityManager f1843B;

    /* renamed from: C */
    public ArrayList f1844C;

    /* renamed from: D */
    public boolean f1845D;

    /* renamed from: E */
    public boolean f1846E;

    /* renamed from: F */
    public int f1847F;

    /* renamed from: G */
    public int f1848G;

    /* renamed from: H */
    public C0368j0 f1849H;

    /* renamed from: I */
    public EdgeEffect f1850I;

    /* renamed from: J */
    public EdgeEffect f1851J;

    /* renamed from: K */
    public EdgeEffect f1852K;

    /* renamed from: L */
    public EdgeEffect f1853L;

    /* renamed from: M */
    public AbstractC0374l0 f1854M;

    /* renamed from: N */
    public int f1855N;

    /* renamed from: O */
    public int f1856O;

    /* renamed from: P */
    public VelocityTracker f1857P;

    /* renamed from: Q */
    public int f1858Q;

    /* renamed from: R */
    public int f1859R;

    /* renamed from: S */
    public int f1860S;

    /* renamed from: T */
    public int f1861T;

    /* renamed from: U */
    public int f1862U;

    /* renamed from: V */
    public AbstractC0390r0 f1863V;

    /* renamed from: W */
    public final int f1864W;

    /* renamed from: a0 */
    public final int f1865a0;

    /* renamed from: b0 */
    public final float f1866b0;

    /* renamed from: c */
    public final C0402x0 f1867c;

    /* renamed from: c0 */
    public final float f1868c0;

    /* renamed from: d */
    public final C0398v0 f1869d;

    /* renamed from: d0 */
    public boolean f1870d0;

    /* renamed from: e */
    public C0404y0 f1871e;

    /* renamed from: e0 */
    public final RunnableC0351d1 f1872e0;

    /* renamed from: f */
    public final C0343b f1873f;

    /* renamed from: f0 */
    public RunnableC0389r f1874f0;

    /* renamed from: g */
    public final C0241u f1875g;

    /* renamed from: g0 */
    public final C0023w f1876g0;

    /* renamed from: h */
    public final C0170o2 f1877h;

    /* renamed from: h0 */
    public final C0345b1 f1878h0;

    /* renamed from: i */
    public boolean f1879i;

    /* renamed from: i0 */
    public AbstractC0392s0 f1880i0;

    /* renamed from: j */
    public final RunnableC0347c0 f1881j;

    /* renamed from: j0 */
    public ArrayList f1882j0;

    /* renamed from: k */
    public final Rect f1883k;

    /* renamed from: k0 */
    public boolean f1884k0;

    /* renamed from: l */
    public final Rect f1885l;

    /* renamed from: l0 */
    public boolean f1886l0;

    /* renamed from: m */
    public final RectF f1887m;

    /* renamed from: m0 */
    public final C0353e0 f1888m0;

    /* renamed from: n */
    public AbstractC0356f0 f1889n;

    /* renamed from: n0 */
    public boolean f1890n0;

    /* renamed from: o */
    public AbstractC0386p0 f1891o;

    /* renamed from: o0 */
    public C0360g1 f1892o0;

    /* renamed from: p */
    public final ArrayList f1893p;

    /* renamed from: p0 */
    public final int[] f1894p0;

    /* renamed from: q */
    public final ArrayList f1895q;

    /* renamed from: q0 */
    public C1926t f1896q0;

    /* renamed from: r */
    public C0382o f1897r;

    /* renamed from: r0 */
    public final int[] f1898r0;

    /* renamed from: s */
    public boolean f1899s;

    /* renamed from: s0 */
    public final int[] f1900s0;

    /* renamed from: t */
    public boolean f1901t;

    /* renamed from: t0 */
    public final int[] f1902t0;

    /* renamed from: u */
    public boolean f1903u;

    /* renamed from: u0 */
    public final ArrayList f1904u0;

    /* renamed from: v */
    public int f1905v;

    /* renamed from: v0 */
    public final RunnableC0347c0 f1906v0;

    /* renamed from: w */
    public boolean f1907w;

    /* renamed from: w0 */
    public final C0353e0 f1908w0;

    /* renamed from: x */
    public boolean f1909x;

    /* renamed from: y */
    public boolean f1910y;

    /* renamed from: z */
    public int f1911z;

    static {
        Class cls = Integer.TYPE;
        f1840y0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f1841z0 = new InterpolatorC0350d0(0);
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    /* renamed from: E */
    public static RecyclerView m1137E(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            RecyclerView recyclerViewM1137E = m1137E(viewGroup.getChildAt(i7));
            if (recyclerViewM1137E != null) {
                return recyclerViewM1137E;
            }
        }
        return null;
    }

    /* renamed from: J */
    public static AbstractC0354e1 m1138J(View view) {
        if (view == null) {
            return null;
        }
        return ((C0388q0) view.getLayoutParams()).f2137a;
    }

    private C1926t getScrollingChildHelper() {
        if (this.f1896q0 == null) {
            this.f1896q0 = new C1926t(this);
        }
        return this.f1896q0;
    }

    /* renamed from: j */
    public static void m1143j(AbstractC0354e1 abstractC0354e1) {
        WeakReference<RecyclerView> weakReference = abstractC0354e1.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == abstractC0354e1.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            abstractC0354e1.mNestedRecyclerView = null;
        }
    }

    /* renamed from: A */
    public final void m1144A(C0345b1 c0345b1) {
        if (getScrollState() != 2) {
            c0345b1.getClass();
            return;
        }
        OverScroller overScroller = this.f1872e0.f1974e;
        overScroller.getFinalX();
        overScroller.getCurrX();
        c0345b1.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    /* renamed from: B */
    public final View m1145B(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1146C(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            java.util.ArrayList r1 = r11.f1895q
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        Lc:
            if (r4 >= r2) goto L64
            java.lang.Object r5 = r1.get(r4)
            androidx.recyclerview.widget.o r5 = (androidx.recyclerview.widget.C0382o) r5
            int r6 = r5.f2103v
            r7 = 1
            r8 = 2
            if (r6 != r7) goto L59
            float r6 = r12.getX()
            float r9 = r12.getY()
            boolean r6 = r5.m1333d(r6, r9)
            float r9 = r12.getX()
            float r10 = r12.getY()
            boolean r9 = r5.m1332c(r9, r10)
            int r10 = r12.getAction()
            if (r10 != 0) goto L61
            if (r6 != 0) goto L3c
            if (r9 == 0) goto L61
        L3c:
            if (r9 == 0) goto L49
            r5.f2104w = r7
            float r6 = r12.getX()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f2097p = r6
            goto L55
        L49:
            if (r6 == 0) goto L55
            r5.f2104w = r8
            float r6 = r12.getY()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f2094m = r6
        L55:
            r5.m1334f(r8)
            goto L5b
        L59:
            if (r6 != r8) goto L61
        L5b:
            r6 = 3
            if (r0 == r6) goto L61
            r11.f1897r = r5
            return r7
        L61:
            int r4 = r4 + 1
            goto Lc
        L64:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m1146C(android.view.MotionEvent):boolean");
    }

    /* renamed from: D */
    public final void m1147D(int[] iArr) {
        int iM887y = this.f1875g.m887y();
        if (iM887y == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i7 = Integer.MAX_VALUE;
        int i8 = Integer.MIN_VALUE;
        for (int i9 = 0; i9 < iM887y; i9++) {
            AbstractC0354e1 abstractC0354e1M1138J = m1138J(this.f1875g.m886x(i9));
            if (!abstractC0354e1M1138J.shouldIgnore()) {
                int layoutPosition = abstractC0354e1M1138J.getLayoutPosition();
                if (layoutPosition < i7) {
                    i7 = layoutPosition;
                }
                if (layoutPosition > i8) {
                    i8 = layoutPosition;
                }
            }
        }
        iArr[0] = i7;
        iArr[1] = i8;
    }

    /* renamed from: F */
    public final AbstractC0354e1 m1148F(int i7) {
        AbstractC0354e1 abstractC0354e1 = null;
        if (this.f1845D) {
            return null;
        }
        int iM854H = this.f1875g.m854H();
        for (int i8 = 0; i8 < iM854H; i8++) {
            AbstractC0354e1 abstractC0354e1M1138J = m1138J(this.f1875g.m853G(i8));
            if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.isRemoved() && m1149G(abstractC0354e1M1138J) == i7) {
                if (!((ArrayList) this.f1875g.f1451f).contains(abstractC0354e1M1138J.itemView)) {
                    return abstractC0354e1M1138J;
                }
                abstractC0354e1 = abstractC0354e1M1138J;
            }
        }
        return abstractC0354e1;
    }

    /* renamed from: G */
    public final int m1149G(AbstractC0354e1 abstractC0354e1) {
        if (abstractC0354e1.hasAnyOfTheFlags(524) || !abstractC0354e1.isBound()) {
            return -1;
        }
        int i7 = abstractC0354e1.mPosition;
        ArrayList arrayList = (ArrayList) this.f1873f.f1942c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0340a c0340a = (C0340a) arrayList.get(i8);
            int i9 = c0340a.f1934a;
            if (i9 != 1) {
                if (i9 == 2) {
                    int i10 = c0340a.f1935b;
                    if (i10 <= i7) {
                        int i11 = c0340a.f1937d;
                        if (i10 + i11 > i7) {
                            return -1;
                        }
                        i7 -= i11;
                    } else {
                        continue;
                    }
                } else if (i9 == 8) {
                    int i12 = c0340a.f1935b;
                    if (i12 == i7) {
                        i7 = c0340a.f1937d;
                    } else {
                        if (i12 < i7) {
                            i7--;
                        }
                        if (c0340a.f1937d <= i7) {
                            i7++;
                        }
                    }
                }
            } else if (c0340a.f1935b <= i7) {
                i7 += c0340a.f1937d;
            }
        }
        return i7;
    }

    /* renamed from: H */
    public final long m1150H(AbstractC0354e1 abstractC0354e1) {
        return this.f1889n.hasStableIds() ? abstractC0354e1.getItemId() : abstractC0354e1.mPosition;
    }

    /* renamed from: I */
    public final AbstractC0354e1 m1151I(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m1138J(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* renamed from: K */
    public final Rect m1152K(View view) {
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        boolean z6 = c0388q0.f2139c;
        Rect rect = c0388q0.f2138b;
        if (!z6 || (this.f1878h0.f1956g && (c0388q0.f2137a.isUpdated() || c0388q0.f2137a.isInvalid()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList arrayList = this.f1893p;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            Rect rect2 = this.f1883k;
            rect2.set(0, 0, 0, 0);
            ((AbstractC0377m0) arrayList.get(i7)).getClass();
            ((C0388q0) view.getLayoutParams()).f2137a.getLayoutPosition();
            rect2.set(0, 0, 0, 0);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c0388q0.f2139c = false;
        return rect;
    }

    /* renamed from: L */
    public final boolean m1153L() {
        return !this.f1903u || this.f1845D || this.f1873f.m1239j();
    }

    /* renamed from: M */
    public final boolean m1154M() {
        return this.f1847F > 0;
    }

    /* renamed from: N */
    public final void m1155N(int i7) {
        if (this.f1891o == null) {
            return;
        }
        setScrollState(2);
        this.f1891o.mo1133n0(i7);
        awakenScrollBars();
    }

    /* renamed from: O */
    public final void m1156O() {
        int iM854H = this.f1875g.m854H();
        for (int i7 = 0; i7 < iM854H; i7++) {
            ((C0388q0) this.f1875g.m853G(i7).getLayoutParams()).f2139c = true;
        }
        ArrayList arrayList = this.f1869d.f2175c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C0388q0 c0388q0 = (C0388q0) ((AbstractC0354e1) arrayList.get(i8)).itemView.getLayoutParams();
            if (c0388q0 != null) {
                c0388q0.f2139c = true;
            }
        }
    }

    /* renamed from: P */
    public final void m1157P(int i7, int i8, boolean z6) {
        int i9 = i7 + i8;
        int iM854H = this.f1875g.m854H();
        for (int i10 = 0; i10 < iM854H; i10++) {
            AbstractC0354e1 abstractC0354e1M1138J = m1138J(this.f1875g.m853G(i10));
            if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.shouldIgnore()) {
                int i11 = abstractC0354e1M1138J.mPosition;
                C0345b1 c0345b1 = this.f1878h0;
                if (i11 >= i9) {
                    abstractC0354e1M1138J.offsetPosition(-i8, z6);
                    c0345b1.f1955f = true;
                } else if (i11 >= i7) {
                    abstractC0354e1M1138J.flagRemovedAndOffsetPosition(i7 - 1, -i8, z6);
                    c0345b1.f1955f = true;
                }
            }
        }
        C0398v0 c0398v0 = this.f1869d;
        ArrayList arrayList = c0398v0.f2175c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList.get(size);
            if (abstractC0354e1 != null) {
                int i12 = abstractC0354e1.mPosition;
                if (i12 >= i9) {
                    abstractC0354e1.offsetPosition(-i8, z6);
                } else if (i12 >= i7) {
                    abstractC0354e1.addFlags(8);
                    c0398v0.m1384e(size);
                }
            }
        }
        requestLayout();
    }

    /* renamed from: Q */
    public final void m1158Q() {
        this.f1847F++;
    }

    /* renamed from: R */
    public final void m1159R(boolean z6) {
        int i7;
        AccessibilityManager accessibilityManager;
        int i8 = this.f1847F - 1;
        this.f1847F = i8;
        if (i8 < 1) {
            this.f1847F = 0;
            if (z6) {
                int i9 = this.f1911z;
                this.f1911z = 0;
                if (i9 != 0 && (accessibilityManager = this.f1843B) != null && accessibilityManager.isEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    AbstractC1982b.m4494b(accessibilityEventObtain, i9);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                ArrayList arrayList = this.f1904u0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList.get(size);
                    if (abstractC0354e1.itemView.getParent() == this && !abstractC0354e1.shouldIgnore() && (i7 = abstractC0354e1.mPendingAccessibilityState) != -1) {
                        View view = abstractC0354e1.itemView;
                        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                        AbstractC1889h0.m4288s(view, i7);
                        abstractC0354e1.mPendingAccessibilityState = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    /* renamed from: S */
    public final void m1160S(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f1856O) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.f1856O = motionEvent.getPointerId(i7);
            int x5 = (int) (motionEvent.getX(i7) + 0.5f);
            this.f1860S = x5;
            this.f1858Q = x5;
            int y6 = (int) (motionEvent.getY(i7) + 0.5f);
            this.f1861T = y6;
            this.f1859R = y6;
        }
    }

    /* renamed from: T */
    public final void m1161T() {
        if (this.f1890n0 || !this.f1899s) {
            return;
        }
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4282m(this, this.f1906v0);
        this.f1890n0 = true;
    }

    /* renamed from: U */
    public final void m1162U() {
        boolean z6;
        boolean z7 = false;
        if (this.f1845D) {
            C0343b c0343b = this.f1873f;
            c0343b.m1246q((ArrayList) c0343b.f1942c);
            c0343b.m1246q((ArrayList) c0343b.f1943d);
            c0343b.f1940a = 0;
            if (this.f1846E) {
                this.f1891o.mo1065W();
            }
        }
        if (this.f1854M == null || !this.f1891o.mo1093z0()) {
            this.f1873f.m1233d();
        } else {
            this.f1873f.m1245p();
        }
        boolean z8 = this.f1884k0 || this.f1886l0;
        boolean z9 = this.f1903u && this.f1854M != null && ((z6 = this.f1845D) || z8 || this.f1891o.f2122f) && (!z6 || this.f1889n.hasStableIds());
        C0345b1 c0345b1 = this.f1878h0;
        c0345b1.f1959j = z9;
        if (z9 && z8 && !this.f1845D && this.f1854M != null && this.f1891o.mo1093z0()) {
            z7 = true;
        }
        c0345b1.f1960k = z7;
    }

    /* renamed from: V */
    public final void m1163V(boolean z6) {
        this.f1846E = z6 | this.f1846E;
        this.f1845D = true;
        int iM854H = this.f1875g.m854H();
        for (int i7 = 0; i7 < iM854H; i7++) {
            AbstractC0354e1 abstractC0354e1M1138J = m1138J(this.f1875g.m853G(i7));
            if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.shouldIgnore()) {
                abstractC0354e1M1138J.addFlags(6);
            }
        }
        m1156O();
        C0398v0 c0398v0 = this.f1869d;
        ArrayList arrayList = c0398v0.f2175c;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC0354e1 abstractC0354e1 = (AbstractC0354e1) arrayList.get(i8);
            if (abstractC0354e1 != null) {
                abstractC0354e1.addFlags(6);
                abstractC0354e1.addChangePayload(null);
            }
        }
        AbstractC0356f0 abstractC0356f0 = c0398v0.f2180h.f1889n;
        if (abstractC0356f0 == null || !abstractC0356f0.hasStableIds()) {
            c0398v0.m1383d();
        }
    }

    /* renamed from: W */
    public final void m1164W(AbstractC0354e1 abstractC0354e1, C0371k0 c0371k0) {
        abstractC0354e1.setFlags(0, 8192);
        boolean z6 = this.f1878h0.f1957h;
        C0170o2 c0170o2 = this.f1877h;
        if (z6 && abstractC0354e1.isUpdated() && !abstractC0354e1.isRemoved() && !abstractC0354e1.shouldIgnore()) {
            ((C1663j) c0170o2.f863e).m3890e(m1150H(abstractC0354e1), abstractC0354e1);
        }
        C1673t c1673t = (C1673t) c0170o2.f862d;
        C0384o1 c0384o1M1336a = (C0384o1) c1673t.get(abstractC0354e1);
        if (c0384o1M1336a == null) {
            c0384o1M1336a = C0384o1.m1336a();
            c1673t.put(abstractC0354e1, c0384o1M1336a);
        }
        c0384o1M1336a.f2114b = c0371k0;
        c0384o1M1336a.f2113a |= 4;
    }

    /* renamed from: X */
    public final void m1165X(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f1883k;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C0388q0) {
            C0388q0 c0388q0 = (C0388q0) layoutParams;
            if (!c0388q0.f2139c) {
                Rect rect2 = c0388q0.f2138b;
                rect.left -= rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        this.f1891o.mo1358k0(this, view, this.f1883k, !this.f1903u, view2 == null);
    }

    /* renamed from: Y */
    public final void m1166Y() {
        VelocityTracker velocityTracker = this.f1857P;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        m1174f0(0);
        EdgeEffect edgeEffect = this.f1850I;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f1850I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f1851J;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f1851J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f1852K;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f1852K.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f1853L;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f1853L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0105  */
    /* renamed from: Z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m1167Z(int r18, int r19, android.view.MotionEvent r20) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m1167Z(int, int, android.view.MotionEvent):boolean");
    }

    /* renamed from: a0 */
    public final void m1168a0(int i7, int i8, int[] iArr) {
        AbstractC0354e1 abstractC0354e1;
        m1171d0();
        m1158Q();
        int i9 = AbstractC1610m.f7022a;
        AbstractC1609l.m3835a("RV Scroll");
        C0345b1 c0345b1 = this.f1878h0;
        m1144A(c0345b1);
        C0398v0 c0398v0 = this.f1869d;
        int iMo1082m0 = i7 != 0 ? this.f1891o.mo1082m0(i7, c0398v0, c0345b1) : 0;
        int iMo1087o0 = i8 != 0 ? this.f1891o.mo1087o0(i8, c0398v0, c0345b1) : 0;
        AbstractC1609l.m3836b();
        C0241u c0241u = this.f1875g;
        int iM887y = c0241u.m887y();
        for (int i10 = 0; i10 < iM887y; i10++) {
            View viewM886x = c0241u.m886x(i10);
            AbstractC0354e1 abstractC0354e1M1151I = m1151I(viewM886x);
            if (abstractC0354e1M1151I != null && (abstractC0354e1 = abstractC0354e1M1151I.mShadowingHolder) != null) {
                View view = abstractC0354e1.itemView;
                int left = viewM886x.getLeft();
                int top = viewM886x.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        m1159R(true);
        m1172e0(false);
        if (iArr != null) {
            iArr[0] = iMo1082m0;
            iArr[1] = iMo1087o0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i7, int i8) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null) {
            abstractC0386p0.getClass();
        }
        super.addFocusables(arrayList, i7, i8);
    }

    /* renamed from: b0 */
    public final void m1169b0(int i7) {
        C0403y c0403y;
        if (this.f1909x) {
            return;
        }
        setScrollState(0);
        RunnableC0351d1 runnableC0351d1 = this.f1872e0;
        runnableC0351d1.f1978i.removeCallbacks(runnableC0351d1);
        runnableC0351d1.f1974e.abortAnimation();
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && (c0403y = abstractC0386p0.f2121e) != null) {
            c0403y.m1396i();
        }
        AbstractC0386p0 abstractC0386p02 = this.f1891o;
        if (abstractC0386p02 == null) {
            return;
        }
        abstractC0386p02.mo1133n0(i7);
        awakenScrollBars();
    }

    /* renamed from: c0 */
    public final void m1170c0(int i7, int i8, boolean z6) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 == null || this.f1909x) {
            return;
        }
        if (!abstractC0386p0.mo1124d()) {
            i7 = 0;
        }
        if (!this.f1891o.mo1127e()) {
            i8 = 0;
        }
        if (i7 == 0 && i8 == 0) {
            return;
        }
        if (z6) {
            int i9 = i7 != 0 ? 1 : 0;
            if (i8 != 0) {
                i9 |= 2;
            }
            getScrollingChildHelper().m4429g(i9, 1);
        }
        this.f1872e0.m1270b(i7, i8, Integer.MIN_VALUE, null);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0388q0) && this.f1891o.mo1072f((C0388q0) layoutParams);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && abstractC0386p0.mo1124d()) {
            return this.f1891o.mo1131j(this.f1878h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && abstractC0386p0.mo1124d()) {
            return this.f1891o.mo1078k(this.f1878h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && abstractC0386p0.mo1124d()) {
            return this.f1891o.mo1080l(this.f1878h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && abstractC0386p0.mo1127e()) {
            return this.f1891o.mo1132m(this.f1878h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && abstractC0386p0.mo1127e()) {
            return this.f1891o.mo1084n(this.f1878h0);
        }
        return 0;
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && abstractC0386p0.mo1127e()) {
            return this.f1891o.mo1086o(this.f1878h0);
        }
        return 0;
    }

    /* renamed from: d0 */
    public final void m1171d0() {
        int i7 = this.f1905v + 1;
        this.f1905v = i7;
        if (i7 != 1 || this.f1909x) {
            return;
        }
        this.f1907w = false;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f7, float f8, boolean z6) {
        return getScrollingChildHelper().m4423a(f7, f8, z6);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f7, float f8) {
        return getScrollingChildHelper().m4424b(f7, f8);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i7, int i8, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m4425c(i7, i8, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i7, int i8, int i9, int i10, int[] iArr) {
        return getScrollingChildHelper().m4426d(i7, i8, i9, i10, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z6;
        super.draw(canvas);
        ArrayList arrayList = this.f1893p;
        int size = arrayList.size();
        boolean z7 = false;
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC0377m0) arrayList.get(i7)).mo1315b(canvas, this);
        }
        EdgeEffect edgeEffect = this.f1850I;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z6 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f1879i ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f1850I;
            z6 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f1851J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f1879i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f1851J;
            z6 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f1852K;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f1879i ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(-paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f1852K;
            z6 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f1853L;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f1879i) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f1853L;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z7 = true;
            }
            z6 |= z7;
            canvas.restoreToCount(iSave4);
        }
        if ((z6 || this.f1854M == null || arrayList.size() <= 0 || !this.f1854M.mo1305f()) ? z6 : true) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j7) {
        return super.drawChild(canvas, view, j7);
    }

    /* renamed from: e0 */
    public final void m1172e0(boolean z6) {
        if (this.f1905v < 1) {
            this.f1905v = 1;
        }
        if (!z6 && !this.f1909x) {
            this.f1907w = false;
        }
        if (this.f1905v == 1) {
            if (z6 && this.f1907w && !this.f1909x && this.f1891o != null && this.f1889n != null) {
                m1183p();
            }
            if (!this.f1909x) {
                this.f1907w = false;
            }
        }
        this.f1905v--;
    }

    /* renamed from: f */
    public final void m1173f(AbstractC0354e1 abstractC0354e1) {
        View view = abstractC0354e1.itemView;
        boolean z6 = view.getParent() == this;
        this.f1869d.m1389j(m1151I(view));
        if (abstractC0354e1.isTmpDetached()) {
            this.f1875g.m878o(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z6) {
            this.f1875g.m877n(view, -1, true);
            return;
        }
        C0241u c0241u = this.f1875g;
        int iIndexOfChild = ((C0353e0) c0241u.f1449d).f1984a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            ((C0346c) c0241u.f1450e).m1268h(iIndexOfChild);
            c0241u.m857K(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* renamed from: f0 */
    public final void m1174f0(int i7) {
        getScrollingChildHelper().m4430h(i7);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0198 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc A[ADDED_TO_REGION] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View focusSearch(android.view.View r17, int r18) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    /* renamed from: g */
    public final void m1175g(AbstractC0377m0 abstractC0377m0) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null) {
            abstractC0386p0.mo1121c("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList = this.f1893p;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(abstractC0377m0);
        m1156O();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null) {
            return abstractC0386p0.mo1088r();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m1193z());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null) {
            return abstractC0386p0.mo1090s(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m1193z());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC0356f0 getAdapter() {
        return this.f1889n;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 == null) {
            return super.getBaseline();
        }
        abstractC0386p0.getClass();
        return -1;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i7, int i8) {
        return super.getChildDrawingOrder(i7, i8);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f1879i;
    }

    public C0360g1 getCompatAccessibilityDelegate() {
        return this.f1892o0;
    }

    public C0368j0 getEdgeEffectFactory() {
        return this.f1849H;
    }

    public AbstractC0374l0 getItemAnimator() {
        return this.f1854M;
    }

    public int getItemDecorationCount() {
        return this.f1893p.size();
    }

    public AbstractC0386p0 getLayoutManager() {
        return this.f1891o;
    }

    public int getMaxFlingVelocity() {
        return this.f1865a0;
    }

    public int getMinFlingVelocity() {
        return this.f1864W;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public AbstractC0390r0 getOnFlingListener() {
        return this.f1863V;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f1870d0;
    }

    public C0396u0 getRecycledViewPool() {
        return this.f1869d.m1382c();
    }

    public int getScrollState() {
        return this.f1855N;
    }

    /* renamed from: h */
    public final void m1176h(AbstractC0392s0 abstractC0392s0) {
        if (this.f1882j0 == null) {
            this.f1882j0 = new ArrayList();
        }
        this.f1882j0.add(abstractC0392s0);
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m4428f(0);
    }

    /* renamed from: i */
    public final void m1177i(String str) {
        if (m1154M()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m1193z());
        }
        if (this.f1848G > 0) {
            new IllegalStateException(HttpUrl.FRAGMENT_ENCODE_SET + m1193z());
        }
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.f1899s;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f1909x;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f7865d;
    }

    /* renamed from: k */
    public final void m1178k() {
        int iM854H = this.f1875g.m854H();
        for (int i7 = 0; i7 < iM854H; i7++) {
            AbstractC0354e1 abstractC0354e1M1138J = m1138J(this.f1875g.m853G(i7));
            if (!abstractC0354e1M1138J.shouldIgnore()) {
                abstractC0354e1M1138J.clearOldPosition();
            }
        }
        C0398v0 c0398v0 = this.f1869d;
        ArrayList arrayList = c0398v0.f2173a;
        ArrayList arrayList2 = c0398v0.f2175c;
        int size = arrayList2.size();
        for (int i8 = 0; i8 < size; i8++) {
            ((AbstractC0354e1) arrayList2.get(i8)).clearOldPosition();
        }
        int size2 = arrayList.size();
        for (int i9 = 0; i9 < size2; i9++) {
            ((AbstractC0354e1) arrayList.get(i9)).clearOldPosition();
        }
        ArrayList arrayList3 = c0398v0.f2174b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i10 = 0; i10 < size3; i10++) {
                ((AbstractC0354e1) c0398v0.f2174b.get(i10)).clearOldPosition();
            }
        }
    }

    /* renamed from: l */
    public final void m1179l(int i7, int i8) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f1850I;
        if (edgeEffect == null || edgeEffect.isFinished() || i7 <= 0) {
            zIsFinished = false;
        } else {
            this.f1850I.onRelease();
            zIsFinished = this.f1850I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f1852K;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i7 < 0) {
            this.f1852K.onRelease();
            zIsFinished |= this.f1852K.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f1851J;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i8 > 0) {
            this.f1851J.onRelease();
            zIsFinished |= this.f1851J.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f1853L;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i8 < 0) {
            this.f1853L.onRelease();
            zIsFinished |= this.f1853L.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    /* renamed from: m */
    public final void m1180m() {
        if (!this.f1903u || this.f1845D) {
            int i7 = AbstractC1610m.f7022a;
            AbstractC1609l.m3835a("RV FullInvalidate");
            m1183p();
            AbstractC1609l.m3836b();
            return;
        }
        C0343b c0343b = this.f1873f;
        if (c0343b.m1239j()) {
            int i8 = c0343b.f1940a;
            if ((i8 & 4) == 0 || (i8 & 11) != 0) {
                if (c0343b.m1239j()) {
                    int i9 = AbstractC1610m.f7022a;
                    AbstractC1609l.m3835a("RV FullInvalidate");
                    m1183p();
                    AbstractC1609l.m3836b();
                    return;
                }
                return;
            }
            int i10 = AbstractC1610m.f7022a;
            AbstractC1609l.m3835a("RV PartialInvalidate");
            m1171d0();
            m1158Q();
            c0343b.m1245p();
            if (!this.f1907w) {
                C0241u c0241u = this.f1875g;
                int iM887y = c0241u.m887y();
                int i11 = 0;
                while (true) {
                    if (i11 < iM887y) {
                        AbstractC0354e1 abstractC0354e1M1138J = m1138J(c0241u.m886x(i11));
                        if (abstractC0354e1M1138J != null && !abstractC0354e1M1138J.shouldIgnore() && abstractC0354e1M1138J.isUpdated()) {
                            m1183p();
                            break;
                        }
                        i11++;
                    } else {
                        c0343b.m1232c();
                        break;
                    }
                }
            }
            m1172e0(true);
            m1159R(true);
            AbstractC1609l.m3836b();
        }
    }

    /* renamed from: n */
    public final void m1181n(int i7, int i8) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        setMeasuredDimension(AbstractC0386p0.m1341g(i7, paddingRight, AbstractC1889h0.m4274e(this)), AbstractC0386p0.m1341g(i8, getPaddingBottom() + getPaddingTop(), AbstractC1889h0.m4273d(this)));
    }

    /* renamed from: o */
    public final void m1182o(View view) {
        AbstractC0354e1 abstractC0354e1M1138J = m1138J(view);
        AbstractC0356f0 abstractC0356f0 = this.f1889n;
        if (abstractC0356f0 != null && abstractC0354e1M1138J != null) {
            abstractC0356f0.onViewDetachedFromWindow(abstractC0354e1M1138J);
        }
        ArrayList arrayList = this.f1844C;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C2036g) this.f1844C.get(size)).getClass();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.f1847F = r0
            r1 = 1
            r5.f1899s = r1
            boolean r2 = r5.f1903u
            if (r2 == 0) goto L15
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L15
            r2 = r1
            goto L16
        L15:
            r2 = r0
        L16:
            r5.f1903u = r2
            androidx.recyclerview.widget.p0 r2 = r5.f1891o
            if (r2 == 0) goto L21
            r2.f2123g = r1
            r2.mo1349O(r5)
        L21:
            r5.f1890n0 = r0
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.RunnableC0389r.f2141g
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.r r1 = (androidx.recyclerview.widget.RunnableC0389r) r1
            r5.f1874f0 = r1
            if (r1 != 0) goto L6b
            androidx.recyclerview.widget.r r1 = new androidx.recyclerview.widget.r
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f2143c = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f2146f = r2
            r5.f1874f0 = r1
            java.util.WeakHashMap r1 = p151t2.AbstractC1945z0.f7889a
            android.view.Display r1 = p151t2.AbstractC1893i0.m4296b(r5)
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L5d
            if (r1 == 0) goto L5d
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L5d
            goto L5f
        L5d:
            r1 = 1114636288(0x42700000, float:60.0)
        L5f:
            androidx.recyclerview.widget.r r2 = r5.f1874f0
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f2145e = r3
            r0.set(r2)
        L6b:
            androidx.recyclerview.widget.r r0 = r5.f1874f0
            java.util.ArrayList r0 = r0.f2143c
            r0.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C0403y c0403y;
        super.onDetachedFromWindow();
        AbstractC0374l0 abstractC0374l0 = this.f1854M;
        if (abstractC0374l0 != null) {
            abstractC0374l0.mo1304e();
        }
        setScrollState(0);
        RunnableC0351d1 runnableC0351d1 = this.f1872e0;
        runnableC0351d1.f1978i.removeCallbacks(runnableC0351d1);
        runnableC0351d1.f1974e.abortAnimation();
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null && (c0403y = abstractC0386p0.f2121e) != null) {
            c0403y.m1396i();
        }
        this.f1899s = false;
        AbstractC0386p0 abstractC0386p02 = this.f1891o;
        if (abstractC0386p02 != null) {
            abstractC0386p02.f2123g = false;
            abstractC0386p02.mo1108P(this);
        }
        this.f1904u0.clear();
        removeCallbacks(this.f1906v0);
        this.f1877h.getClass();
        while (C0384o1.f2112d.mo4192a() != null) {
        }
        RunnableC0389r runnableC0389r = this.f1874f0;
        if (runnableC0389r != null) {
            runnableC0389r.f2143c.remove(this);
            this.f1874f0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList arrayList = this.f1893p;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((AbstractC0377m0) arrayList.get(i7)).mo1314a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onGenericMotionEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            androidx.recyclerview.widget.p0 r0 = r5.f1891o
            r1 = 0
            if (r0 != 0) goto L7
            goto L79
        L7:
            boolean r0 = r5.f1909x
            if (r0 == 0) goto Ld
            goto L79
        Ld:
            int r0 = r6.getAction()
            r2 = 8
            if (r0 != r2) goto L79
            int r0 = r6.getSource()
            r0 = r0 & 2
            r2 = 0
            if (r0 == 0) goto L40
            androidx.recyclerview.widget.p0 r0 = r5.f1891o
            boolean r0 = r0.mo1127e()
            if (r0 == 0) goto L2e
            r0 = 9
            float r0 = r6.getAxisValue(r0)
            float r0 = -r0
            goto L2f
        L2e:
            r0 = r2
        L2f:
            androidx.recyclerview.widget.p0 r3 = r5.f1891o
            boolean r3 = r3.mo1124d()
            if (r3 == 0) goto L3e
            r3 = 10
            float r3 = r6.getAxisValue(r3)
            goto L66
        L3e:
            r3 = r2
            goto L66
        L40:
            int r0 = r6.getSource()
            r3 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r3
            if (r0 == 0) goto L64
            r0 = 26
            float r0 = r6.getAxisValue(r0)
            androidx.recyclerview.widget.p0 r3 = r5.f1891o
            boolean r3 = r3.mo1127e()
            if (r3 == 0) goto L59
            float r0 = -r0
            goto L3e
        L59:
            androidx.recyclerview.widget.p0 r3 = r5.f1891o
            boolean r3 = r3.mo1124d()
            if (r3 == 0) goto L64
            r3 = r0
            r0 = r2
            goto L66
        L64:
            r0 = r2
            r3 = r0
        L66:
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L6e
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 == 0) goto L79
        L6e:
            float r2 = r5.f1866b0
            float r3 = r3 * r2
            int r2 = (int) r3
            float r3 = r5.f1868c0
            float r0 = r0 * r3
            int r0 = (int) r0
            r5.m1167Z(r2, r0, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z6;
        if (!this.f1909x) {
            this.f1897r = null;
            if (m1146C(motionEvent)) {
                m1166Y();
                setScrollState(0);
                return true;
            }
            AbstractC0386p0 abstractC0386p0 = this.f1891o;
            if (abstractC0386p0 != null) {
                boolean zMo1124d = abstractC0386p0.mo1124d();
                boolean zMo1127e = this.f1891o.mo1127e();
                if (this.f1857P == null) {
                    this.f1857P = VelocityTracker.obtain();
                }
                this.f1857P.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.f1910y) {
                        this.f1910y = false;
                    }
                    this.f1856O = motionEvent.getPointerId(0);
                    int x5 = (int) (motionEvent.getX() + 0.5f);
                    this.f1860S = x5;
                    this.f1858Q = x5;
                    int y6 = (int) (motionEvent.getY() + 0.5f);
                    this.f1861T = y6;
                    this.f1859R = y6;
                    if (this.f1855N == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        m1174f0(1);
                    }
                    int[] iArr = this.f1900s0;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i7 = zMo1124d;
                    if (zMo1127e) {
                        i7 = (zMo1124d ? 1 : 0) | 2;
                    }
                    getScrollingChildHelper().m4429g(i7, 0);
                } else if (actionMasked == 1) {
                    this.f1857P.clear();
                    m1174f0(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f1856O);
                    if (iFindPointerIndex >= 0) {
                        int x6 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y7 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        if (this.f1855N != 1) {
                            int i8 = x6 - this.f1858Q;
                            int i9 = y7 - this.f1859R;
                            if (zMo1124d == 0 || Math.abs(i8) <= this.f1862U) {
                                z6 = false;
                            } else {
                                this.f1860S = x6;
                                z6 = true;
                            }
                            if (zMo1127e && Math.abs(i9) > this.f1862U) {
                                this.f1861T = y7;
                                z6 = true;
                            }
                            if (z6) {
                                setScrollState(1);
                            }
                        }
                    }
                } else if (actionMasked == 3) {
                    m1166Y();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.f1856O = motionEvent.getPointerId(actionIndex);
                    int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.f1860S = x7;
                    this.f1858Q = x7;
                    int y8 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.f1861T = y8;
                    this.f1859R = y8;
                } else if (actionMasked == 6) {
                    m1160S(motionEvent);
                }
                if (this.f1855N == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        int i11 = AbstractC1610m.f7022a;
        AbstractC1609l.m3835a("RV OnLayout");
        m1183p();
        AbstractC1609l.m3836b();
        this.f1903u = true;
    }

    @Override // android.view.View
    public final void onMeasure(int i7, int i8) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 == null) {
            m1181n(i7, i8);
            return;
        }
        boolean zMo1102J = abstractC0386p0.mo1102J();
        C0345b1 c0345b1 = this.f1878h0;
        if (zMo1102J) {
            int mode = View.MeasureSpec.getMode(i7);
            int mode2 = View.MeasureSpec.getMode(i8);
            this.f1891o.f2118b.m1181n(i7, i8);
            if ((mode == 1073741824 && mode2 == 1073741824) || this.f1889n == null) {
                return;
            }
            if (c0345b1.f1953d == 1) {
                m1184q();
            }
            this.f1891o.m1362q0(i7, i8);
            c0345b1.f1958i = true;
            m1185r();
            this.f1891o.m1363s0(i7, i8);
            if (this.f1891o.mo1135v0()) {
                this.f1891o.m1362q0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                c0345b1.f1958i = true;
                m1185r();
                this.f1891o.m1363s0(i7, i8);
                return;
            }
            return;
        }
        if (this.f1901t) {
            this.f1891o.f2118b.m1181n(i7, i8);
            return;
        }
        if (this.f1842A) {
            m1171d0();
            m1158Q();
            m1162U();
            m1159R(true);
            if (c0345b1.f1960k) {
                c0345b1.f1956g = true;
            } else {
                this.f1873f.m1233d();
                c0345b1.f1956g = false;
            }
            this.f1842A = false;
            m1172e0(false);
        } else if (c0345b1.f1960k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC0356f0 abstractC0356f0 = this.f1889n;
        if (abstractC0356f0 != null) {
            c0345b1.f1954e = abstractC0356f0.getItemCount();
        } else {
            c0345b1.f1954e = 0;
        }
        m1171d0();
        this.f1891o.f2118b.m1181n(i7, i8);
        m1172e0(false);
        c0345b1.f1956g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i7, Rect rect) {
        if (m1154M()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i7, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0404y0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0404y0 c0404y0 = (C0404y0) parcelable;
        this.f1871e = c0404y0;
        super.onRestoreInstanceState(c0404y0.f90c);
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 == null || (parcelable2 = this.f1871e.f2212e) == null) {
            return;
        }
        abstractC0386p0.mo1122c0(parcelable2);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        C0404y0 c0404y0 = new C0404y0(super.onSaveInstanceState());
        C0404y0 c0404y02 = this.f1871e;
        if (c0404y02 != null) {
            c0404y0.f2212e = c0404y02.f2212e;
            return c0404y0;
        }
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null) {
            c0404y0.f2212e = abstractC0386p0.mo1125d0();
            return c0404y0;
        }
        c0404y0.f2212e = null;
        return c0404y0;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i8, int i9, int i10) {
        super.onSizeChanged(i7, i8, i9, i10);
        if (i7 == i9 && i8 == i10) {
            return;
        }
        this.f1853L = null;
        this.f1851J = null;
        this.f1852K = null;
        this.f1850I = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01df A[PHI: r1
  0x01df: PHI (r1v52 int) = (r1v37 int), (r1v56 int) binds: [B:88:0x01c8, B:92:0x01db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e2  */
    /* JADX WARN: Type inference failed for: r9v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r31) {
        /*
            Method dump skipped, instructions count: 1162
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:155:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x037f  */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [int] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1183p() {
        /*
            Method dump skipped, instructions count: 999
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.m1183p():void");
    }

    /* renamed from: q */
    public final void m1184q() {
        C0384o1 c0384o1;
        View viewM1145B;
        C0345b1 c0345b1 = this.f1878h0;
        c0345b1.m1259a(1);
        m1144A(c0345b1);
        c0345b1.f1958i = false;
        m1171d0();
        C0170o2 c0170o2 = this.f1877h;
        C1673t c1673t = (C1673t) c0170o2.f862d;
        C1673t c1673t2 = (C1673t) c0170o2.f862d;
        c1673t.clear();
        C1663j c1663j = (C1663j) c0170o2.f863e;
        c1663j.m3886a();
        m1158Q();
        m1162U();
        AbstractC0354e1 abstractC0354e1M1151I = null;
        View focusedChild = (this.f1870d0 && hasFocus() && this.f1889n != null) ? getFocusedChild() : null;
        if (focusedChild != null && (viewM1145B = m1145B(focusedChild)) != null) {
            abstractC0354e1M1151I = m1151I(viewM1145B);
        }
        if (abstractC0354e1M1151I == null) {
            c0345b1.f1962m = -1L;
            c0345b1.f1961l = -1;
            c0345b1.f1963n = -1;
        } else {
            c0345b1.f1962m = this.f1889n.hasStableIds() ? abstractC0354e1M1151I.getItemId() : -1L;
            c0345b1.f1961l = this.f1845D ? -1 : abstractC0354e1M1151I.isRemoved() ? abstractC0354e1M1151I.mOldPosition : abstractC0354e1M1151I.getAdapterPosition();
            View focusedChild2 = abstractC0354e1M1151I.itemView;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            c0345b1.f1963n = id;
        }
        c0345b1.f1957h = c0345b1.f1959j && this.f1886l0;
        this.f1886l0 = false;
        this.f1884k0 = false;
        c0345b1.f1956g = c0345b1.f1960k;
        c0345b1.f1954e = this.f1889n.getItemCount();
        m1147D(this.f1894p0);
        if (c0345b1.f1959j) {
            int iM887y = this.f1875g.m887y();
            for (int i7 = 0; i7 < iM887y; i7++) {
                AbstractC0354e1 abstractC0354e1M1138J = m1138J(this.f1875g.m886x(i7));
                if (!abstractC0354e1M1138J.shouldIgnore() && (!abstractC0354e1M1138J.isInvalid() || this.f1889n.hasStableIds())) {
                    AbstractC0374l0 abstractC0374l0 = this.f1854M;
                    AbstractC0374l0.m1312b(abstractC0354e1M1138J);
                    abstractC0354e1M1138J.getUnmodifiedPayloads();
                    abstractC0374l0.getClass();
                    C0371k0 c0371k0 = new C0371k0();
                    c0371k0.m1311a(abstractC0354e1M1138J);
                    C0384o1 c0384o1M1336a = (C0384o1) c1673t2.get(abstractC0354e1M1138J);
                    if (c0384o1M1336a == null) {
                        c0384o1M1336a = C0384o1.m1336a();
                        c1673t2.put(abstractC0354e1M1138J, c0384o1M1336a);
                    }
                    c0384o1M1336a.f2114b = c0371k0;
                    c0384o1M1336a.f2113a |= 4;
                    if (c0345b1.f1957h && abstractC0354e1M1138J.isUpdated() && !abstractC0354e1M1138J.isRemoved() && !abstractC0354e1M1138J.shouldIgnore() && !abstractC0354e1M1138J.isInvalid()) {
                        c1663j.m3890e(m1150H(abstractC0354e1M1138J), abstractC0354e1M1138J);
                    }
                }
            }
        }
        if (c0345b1.f1960k) {
            int iM854H = this.f1875g.m854H();
            for (int i8 = 0; i8 < iM854H; i8++) {
                AbstractC0354e1 abstractC0354e1M1138J2 = m1138J(this.f1875g.m853G(i8));
                if (!abstractC0354e1M1138J2.shouldIgnore()) {
                    abstractC0354e1M1138J2.saveOldPosition();
                }
            }
            boolean z6 = c0345b1.f1955f;
            c0345b1.f1955f = false;
            this.f1891o.mo1069a0(this.f1869d, c0345b1);
            c0345b1.f1955f = z6;
            for (int i9 = 0; i9 < this.f1875g.m887y(); i9++) {
                AbstractC0354e1 abstractC0354e1M1138J3 = m1138J(this.f1875g.m886x(i9));
                if (!abstractC0354e1M1138J3.shouldIgnore() && ((c0384o1 = (C0384o1) c1673t2.get(abstractC0354e1M1138J3)) == null || (c0384o1.f2113a & 4) == 0)) {
                    AbstractC0374l0.m1312b(abstractC0354e1M1138J3);
                    boolean zHasAnyOfTheFlags = abstractC0354e1M1138J3.hasAnyOfTheFlags(8192);
                    AbstractC0374l0 abstractC0374l02 = this.f1854M;
                    abstractC0354e1M1138J3.getUnmodifiedPayloads();
                    abstractC0374l02.getClass();
                    C0371k0 c0371k02 = new C0371k0();
                    c0371k02.m1311a(abstractC0354e1M1138J3);
                    if (zHasAnyOfTheFlags) {
                        m1164W(abstractC0354e1M1138J3, c0371k02);
                    } else {
                        C0384o1 c0384o1M1336a2 = (C0384o1) c1673t2.get(abstractC0354e1M1138J3);
                        if (c0384o1M1336a2 == null) {
                            c0384o1M1336a2 = C0384o1.m1336a();
                            c1673t2.put(abstractC0354e1M1138J3, c0384o1M1336a2);
                        }
                        c0384o1M1336a2.f2113a |= 2;
                        c0384o1M1336a2.f2114b = c0371k02;
                    }
                }
            }
            m1178k();
        } else {
            m1178k();
        }
        m1159R(true);
        m1172e0(false);
        c0345b1.f1953d = 2;
    }

    /* renamed from: r */
    public final void m1185r() {
        m1171d0();
        m1158Q();
        C0345b1 c0345b1 = this.f1878h0;
        c0345b1.m1259a(6);
        this.f1873f.m1233d();
        c0345b1.f1954e = this.f1889n.getItemCount();
        c0345b1.f1952c = 0;
        c0345b1.f1956g = false;
        this.f1891o.mo1069a0(this.f1869d, c0345b1);
        c0345b1.f1955f = false;
        this.f1871e = null;
        c0345b1.f1959j = c0345b1.f1959j && this.f1854M != null;
        c0345b1.f1953d = 4;
        m1159R(true);
        m1172e0(false);
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z6) {
        AbstractC0354e1 abstractC0354e1M1138J = m1138J(view);
        if (abstractC0354e1M1138J != null) {
            if (abstractC0354e1M1138J.isTmpDetached()) {
                abstractC0354e1M1138J.clearTmpDetachFlag();
            } else if (!abstractC0354e1M1138J.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC0354e1M1138J + m1193z());
            }
        }
        view.clearAnimation();
        m1182o(view);
        super.removeDetachedView(view, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        C0403y c0403y = this.f1891o.f2121e;
        if ((c0403y == null || !c0403y.f2201e) && !m1154M() && view2 != null) {
            m1165X(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        return this.f1891o.mo1358k0(this, view, rect, z6, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z6) {
        ArrayList arrayList = this.f1895q;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            ((C0382o) arrayList.get(i7)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z6);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f1905v != 0 || this.f1909x) {
            this.f1907w = true;
        } else {
            super.requestLayout();
        }
    }

    /* renamed from: s */
    public final boolean m1186s(int i7, int i8, int i9, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m4425c(i7, i8, i9, iArr, iArr2);
    }

    @Override // android.view.View
    public final void scrollBy(int i7, int i8) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 == null || this.f1909x) {
            return;
        }
        boolean zMo1124d = abstractC0386p0.mo1124d();
        boolean zMo1127e = this.f1891o.mo1127e();
        if (zMo1124d || zMo1127e) {
            if (!zMo1124d) {
                i7 = 0;
            }
            if (!zMo1127e) {
                i8 = 0;
            }
            m1167Z(i7, i8, null);
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!m1154M()) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        } else {
            int iM4493a = accessibilityEvent != null ? AbstractC1982b.m4493a(accessibilityEvent) : 0;
            this.f1911z |= iM4493a != 0 ? iM4493a : 0;
        }
    }

    public void setAccessibilityDelegateCompat(C0360g1 c0360g1) {
        this.f1892o0 = c0360g1;
        AbstractC1945z0.m4474p(this, c0360g1);
    }

    public void setAdapter(AbstractC0356f0 abstractC0356f0) {
        setLayoutFrozen(false);
        AbstractC0356f0 abstractC0356f02 = this.f1889n;
        C0402x0 c0402x0 = this.f1867c;
        if (abstractC0356f02 != null) {
            abstractC0356f02.unregisterAdapterDataObserver(c0402x0);
            this.f1889n.onDetachedFromRecyclerView(this);
        }
        AbstractC0374l0 abstractC0374l0 = this.f1854M;
        if (abstractC0374l0 != null) {
            abstractC0374l0.mo1304e();
        }
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        C0398v0 c0398v0 = this.f1869d;
        if (abstractC0386p0 != null) {
            abstractC0386p0.m1354g0(c0398v0);
            this.f1891o.m1355h0(c0398v0);
        }
        c0398v0.f2173a.clear();
        c0398v0.m1383d();
        C0343b c0343b = this.f1873f;
        c0343b.m1246q((ArrayList) c0343b.f1942c);
        c0343b.m1246q((ArrayList) c0343b.f1943d);
        c0343b.f1940a = 0;
        AbstractC0356f0 abstractC0356f03 = this.f1889n;
        this.f1889n = abstractC0356f0;
        if (abstractC0356f0 != null) {
            abstractC0356f0.registerAdapterDataObserver(c0402x0);
            abstractC0356f0.onAttachedToRecyclerView(this);
        }
        AbstractC0356f0 abstractC0356f04 = this.f1889n;
        c0398v0.f2173a.clear();
        c0398v0.m1383d();
        C0396u0 c0396u0M1382c = c0398v0.m1382c();
        if (abstractC0356f03 != null) {
            c0396u0M1382c.f2168b--;
        }
        if (c0396u0M1382c.f2168b == 0) {
            SparseArray sparseArray = c0396u0M1382c.f2167a;
            for (int i7 = 0; i7 < sparseArray.size(); i7++) {
                ((C0394t0) sparseArray.valueAt(i7)).f2158a.clear();
            }
        }
        if (abstractC0356f04 != null) {
            c0396u0M1382c.f2168b++;
        }
        this.f1878h0.f1955f = true;
        m1163V(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC0365i0 interfaceC0365i0) {
        if (interfaceC0365i0 == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z6) {
        if (z6 != this.f1879i) {
            this.f1853L = null;
            this.f1851J = null;
            this.f1852K = null;
            this.f1850I = null;
        }
        this.f1879i = z6;
        super.setClipToPadding(z6);
        if (this.f1903u) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C0368j0 c0368j0) {
        c0368j0.getClass();
        this.f1849H = c0368j0;
        this.f1853L = null;
        this.f1851J = null;
        this.f1852K = null;
        this.f1850I = null;
    }

    public void setHasFixedSize(boolean z6) {
        this.f1901t = z6;
    }

    public void setItemAnimator(AbstractC0374l0 abstractC0374l0) {
        AbstractC0374l0 abstractC0374l02 = this.f1854M;
        if (abstractC0374l02 != null) {
            abstractC0374l02.mo1304e();
            this.f1854M.f2044a = null;
        }
        this.f1854M = abstractC0374l0;
        if (abstractC0374l0 != null) {
            abstractC0374l0.f2044a = this.f1888m0;
        }
    }

    public void setItemViewCacheSize(int i7) {
        C0398v0 c0398v0 = this.f1869d;
        c0398v0.f2177e = i7;
        c0398v0.m1390k();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z6) {
        suppressLayout(z6);
    }

    public void setLayoutManager(AbstractC0386p0 abstractC0386p0) {
        C0403y c0403y;
        if (abstractC0386p0 == this.f1891o) {
            return;
        }
        setScrollState(0);
        RunnableC0351d1 runnableC0351d1 = this.f1872e0;
        runnableC0351d1.f1978i.removeCallbacks(runnableC0351d1);
        runnableC0351d1.f1974e.abortAnimation();
        AbstractC0386p0 abstractC0386p02 = this.f1891o;
        if (abstractC0386p02 != null && (c0403y = abstractC0386p02.f2121e) != null) {
            c0403y.m1396i();
        }
        AbstractC0386p0 abstractC0386p03 = this.f1891o;
        C0398v0 c0398v0 = this.f1869d;
        if (abstractC0386p03 != null) {
            AbstractC0374l0 abstractC0374l0 = this.f1854M;
            if (abstractC0374l0 != null) {
                abstractC0374l0.mo1304e();
            }
            this.f1891o.m1354g0(c0398v0);
            this.f1891o.m1355h0(c0398v0);
            c0398v0.f2173a.clear();
            c0398v0.m1383d();
            if (this.f1899s) {
                AbstractC0386p0 abstractC0386p04 = this.f1891o;
                abstractC0386p04.f2123g = false;
                abstractC0386p04.mo1108P(this);
            }
            this.f1891o.m1364t0(null);
            this.f1891o = null;
        } else {
            c0398v0.f2173a.clear();
            c0398v0.m1383d();
        }
        C0241u c0241u = this.f1875g;
        RecyclerView recyclerView = ((C0353e0) c0241u.f1449d).f1984a;
        ((C0346c) c0241u.f1450e).m1267g();
        ArrayList arrayList = (ArrayList) c0241u.f1451f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            AbstractC0354e1 abstractC0354e1M1138J = m1138J((View) arrayList.get(size));
            if (abstractC0354e1M1138J != null) {
                abstractC0354e1M1138J.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
        }
        int childCount = recyclerView.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = recyclerView.getChildAt(i7);
            recyclerView.m1182o(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.f1891o = abstractC0386p0;
        if (abstractC0386p0 != null) {
            if (abstractC0386p0.f2118b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC0386p0 + " is already attached to a RecyclerView:" + abstractC0386p0.f2118b.m1193z());
            }
            abstractC0386p0.m1364t0(this);
            if (this.f1899s) {
                AbstractC0386p0 abstractC0386p05 = this.f1891o;
                abstractC0386p05.f2123g = true;
                abstractC0386p05.mo1349O(this);
            }
        }
        c0398v0.m1390k();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z6) {
        C1926t scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f7865d) {
            ViewGroup viewGroup = scrollingChildHelper.f7864c;
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1909n0.m4363z(viewGroup);
        }
        scrollingChildHelper.f7865d = z6;
    }

    public void setOnFlingListener(AbstractC0390r0 abstractC0390r0) {
        this.f1863V = abstractC0390r0;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC0392s0 abstractC0392s0) {
        this.f1880i0 = abstractC0392s0;
    }

    public void setPreserveFocusAfterLayout(boolean z6) {
        this.f1870d0 = z6;
    }

    public void setRecycledViewPool(C0396u0 c0396u0) {
        C0398v0 c0398v0 = this.f1869d;
        if (c0398v0.f2179g != null) {
            r1.f2168b--;
        }
        c0398v0.f2179g = c0396u0;
        if (c0396u0 == null || c0398v0.f2180h.getAdapter() == null) {
            return;
        }
        c0398v0.f2179g.f2168b++;
    }

    public void setScrollState(int i7) {
        C0403y c0403y;
        if (i7 == this.f1855N) {
            return;
        }
        this.f1855N = i7;
        if (i7 != 2) {
            RunnableC0351d1 runnableC0351d1 = this.f1872e0;
            runnableC0351d1.f1978i.removeCallbacks(runnableC0351d1);
            runnableC0351d1.f1974e.abortAnimation();
            AbstractC0386p0 abstractC0386p0 = this.f1891o;
            if (abstractC0386p0 != null && (c0403y = abstractC0386p0.f2121e) != null) {
                c0403y.m1396i();
            }
        }
        AbstractC0386p0 abstractC0386p02 = this.f1891o;
        if (abstractC0386p02 != null) {
            abstractC0386p02.mo1223e0(i7);
        }
        AbstractC0392s0 abstractC0392s0 = this.f1880i0;
        if (abstractC0392s0 != null) {
            abstractC0392s0.mo1298a(this, i7);
        }
        ArrayList arrayList = this.f1882j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC0392s0) this.f1882j0.get(size)).mo1298a(this, i7);
            }
        }
    }

    public void setScrollingTouchSlop(int i7) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i7 != 1) {
            this.f1862U = viewConfiguration.getScaledTouchSlop();
        } else {
            this.f1862U = viewConfiguration.getScaledPagingTouchSlop();
        }
    }

    public void setViewCacheExtension(AbstractC0348c1 abstractC0348c1) {
        this.f1869d.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i7) {
        return getScrollingChildHelper().m4429g(i7, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().m4430h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z6) {
        C0403y c0403y;
        if (z6 != this.f1909x) {
            m1177i("Do not suppressLayout in layout or scroll");
            if (!z6) {
                this.f1909x = false;
                if (this.f1907w && this.f1891o != null && this.f1889n != null) {
                    requestLayout();
                }
                this.f1907w = false;
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
            this.f1909x = true;
            this.f1910y = true;
            setScrollState(0);
            RunnableC0351d1 runnableC0351d1 = this.f1872e0;
            runnableC0351d1.f1978i.removeCallbacks(runnableC0351d1);
            runnableC0351d1.f1974e.abortAnimation();
            AbstractC0386p0 abstractC0386p0 = this.f1891o;
            if (abstractC0386p0 == null || (c0403y = abstractC0386p0.f2121e) == null) {
                return;
            }
            c0403y.m1396i();
        }
    }

    /* renamed from: t */
    public final void m1187t(int i7, int i8, int i9, int i10, int[] iArr, int i11, int[] iArr2) {
        getScrollingChildHelper().m4426d(i7, i8, i9, i10, iArr, i11, iArr2);
    }

    /* renamed from: u */
    public final void m1188u(int i7, int i8) {
        this.f1848G++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i7, scrollY - i8);
        AbstractC0392s0 abstractC0392s0 = this.f1880i0;
        if (abstractC0392s0 != null) {
            abstractC0392s0.mo1299b(this, i7, i8);
        }
        ArrayList arrayList = this.f1882j0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((AbstractC0392s0) this.f1882j0.get(size)).mo1299b(this, i7, i8);
            }
        }
        this.f1848G--;
    }

    /* renamed from: v */
    public final void m1189v() {
        if (this.f1853L != null) {
            return;
        }
        this.f1849H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1853L = edgeEffect;
        if (this.f1879i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: w */
    public final void m1190w() {
        if (this.f1850I != null) {
            return;
        }
        this.f1849H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1850I = edgeEffect;
        if (this.f1879i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: x */
    public final void m1191x() {
        if (this.f1852K != null) {
            return;
        }
        this.f1849H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1852K = edgeEffect;
        if (this.f1879i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* renamed from: y */
    public final void m1192y() {
        if (this.f1851J != null) {
            return;
        }
        this.f1849H.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.f1851J = edgeEffect;
        if (this.f1879i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* renamed from: z */
    public final String m1193z() {
        return " " + super.toString() + ", adapter:" + this.f1889n + ", layout:" + this.f1891o + ", context:" + getContext();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.sekolah.cbt.R.attr.recyclerViewStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    public RecyclerView(Context context, AttributeSet attributeSet, int i7) throws NoSuchMethodException, SecurityException {
        float fM4235a;
        float fM4235a2;
        int i8;
        char c7;
        TypedArray typedArray;
        boolean z6;
        char c8;
        AttributeSet attributeSet2;
        int i9;
        ClassLoader classLoader;
        Constructor constructor;
        super(context, attributeSet, i7);
        this.f1867c = new C0402x0(this);
        this.f1869d = new C0398v0(this);
        this.f1877h = new C0170o2(7);
        this.f1881j = new RunnableC0347c0(this, 0);
        this.f1883k = new Rect();
        this.f1885l = new Rect();
        this.f1887m = new RectF();
        this.f1893p = new ArrayList();
        this.f1895q = new ArrayList();
        this.f1905v = 0;
        this.f1845D = false;
        this.f1846E = false;
        this.f1847F = 0;
        this.f1848G = 0;
        this.f1849H = new C0368j0();
        C0367j c0367j = new C0367j();
        Object[] objArr = null;
        c0367j.f2044a = null;
        c0367j.f2045b = new ArrayList();
        c0367j.f2046c = 120L;
        c0367j.f2047d = 120L;
        c0367j.f2048e = 250L;
        c0367j.f2049f = 250L;
        c0367j.f2022g = true;
        c0367j.f2023h = new ArrayList();
        c0367j.f2024i = new ArrayList();
        c0367j.f2025j = new ArrayList();
        c0367j.f2026k = new ArrayList();
        c0367j.f2027l = new ArrayList();
        c0367j.f2028m = new ArrayList();
        c0367j.f2029n = new ArrayList();
        c0367j.f2030o = new ArrayList();
        c0367j.f2031p = new ArrayList();
        c0367j.f2032q = new ArrayList();
        c0367j.f2033r = new ArrayList();
        this.f1854M = c0367j;
        this.f1855N = 0;
        this.f1856O = -1;
        this.f1866b0 = Float.MIN_VALUE;
        this.f1868c0 = Float.MIN_VALUE;
        this.f1870d0 = true;
        this.f1872e0 = new RunnableC0351d1(this);
        this.f1876g0 = new C0023w();
        C0345b1 c0345b1 = new C0345b1();
        c0345b1.f1950a = -1;
        c0345b1.f1951b = 0;
        c0345b1.f1952c = 0;
        c0345b1.f1953d = 1;
        c0345b1.f1954e = 0;
        c0345b1.f1955f = false;
        c0345b1.f1956g = false;
        c0345b1.f1957h = false;
        c0345b1.f1958i = false;
        c0345b1.f1959j = false;
        c0345b1.f1960k = false;
        this.f1878h0 = c0345b1;
        this.f1884k0 = false;
        this.f1886l0 = false;
        C0353e0 c0353e0 = new C0353e0(this);
        this.f1888m0 = c0353e0;
        this.f1890n0 = false;
        this.f1894p0 = new int[2];
        this.f1898r0 = new int[2];
        this.f1900s0 = new int[2];
        this.f1902t0 = new int[2];
        this.f1904u0 = new ArrayList();
        this.f1906v0 = new RunnableC0347c0(this, 1);
        this.f1908w0 = new C0353e0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f1862U = viewConfiguration.getScaledTouchSlop();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            Method method = AbstractC1870c1.f7800a;
            fM4235a = AbstractC1862a1.m4212a(viewConfiguration);
        } else {
            fM4235a = AbstractC1870c1.m4235a(viewConfiguration, context);
        }
        this.f1866b0 = fM4235a;
        if (i10 >= 26) {
            fM4235a2 = AbstractC1862a1.m4213b(viewConfiguration);
        } else {
            fM4235a2 = AbstractC1870c1.m4235a(viewConfiguration, context);
        }
        this.f1868c0 = fM4235a2;
        this.f1864W = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f1865a0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f1854M.f2044a = c0353e0;
        this.f1873f = new C0343b(new C0353e0(this));
        this.f1875g = new C0241u(new C0353e0(this));
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if ((i10 >= 26 ? AbstractC1918q0.m4395c(this) : 0) == 0 && i10 >= 26) {
            AbstractC1918q0.m4405m(this, 8);
        }
        if (AbstractC1889h0.m4272c(this) == 0) {
            AbstractC1889h0.m4288s(this, 1);
        }
        this.f1843B = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C0360g1(this));
        int[] iArr = AbstractC1433a.f6707a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        if (i10 >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArrayObtainStyledAttributes, i7, 0);
        }
        String string = typedArrayObtainStyledAttributes.getString(8);
        if (typedArrayObtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f1879i = typedArrayObtainStyledAttributes.getBoolean(1, true);
        if (typedArrayObtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(6);
            Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                c8 = 2;
                i8 = i7;
                z6 = 1;
                c7 = 3;
                i9 = 4;
                typedArray = typedArrayObtainStyledAttributes;
                attributeSet2 = attributeSet;
                new C0382o(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.sekolah.cbt.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.sekolah.cbt.R.dimen.fastscroll_margin));
            } else {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m1193z());
            }
        } else {
            i8 = i7;
            c7 = 3;
            typedArray = typedArrayObtainStyledAttributes;
            z6 = 1;
            c8 = 2;
            attributeSet2 = attributeSet;
            i9 = 4;
        }
        typedArray.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(AbstractC0386p0.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(f1840y0);
                        Object[] objArr2 = new Object[i9];
                        objArr2[0] = context;
                        objArr2[z6] = attributeSet2;
                        objArr2[c8] = Integer.valueOf(i8);
                        objArr2[c7] = 0;
                        objArr = objArr2;
                    } catch (NoSuchMethodException e7) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e8) {
                            e8.initCause(e7);
                            throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Error creating LayoutManager " + str, e8);
                        }
                    }
                    constructor.setAccessible(z6);
                    setLayoutManager((AbstractC0386p0) constructor.newInstance(objArr));
                } catch (ClassCastException e9) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Class is not a LayoutManager " + str, e9);
                } catch (ClassNotFoundException e10) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Unable to find LayoutManager " + str, e10);
                } catch (IllegalAccessException e11) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Cannot access non-public constructor " + str, e11);
                } catch (InstantiationException e12) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e12);
                } catch (InvocationTargetException e13) {
                    throw new IllegalStateException(attributeSet2.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e13);
                }
            }
        }
        int i11 = Build.VERSION.SDK_INT;
        int[] iArr2 = f1839x0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet2, iArr2, i8, 0);
        if (i11 >= 29) {
            saveAttributeDataForStyleable(context, iArr2, attributeSet2, typedArrayObtainStyledAttributes2, i8, 0);
        }
        boolean z7 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z7);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC0386p0 abstractC0386p0 = this.f1891o;
        if (abstractC0386p0 != null) {
            return abstractC0386p0.mo1091t(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m1193z());
    }

    public void setRecyclerListener(InterfaceC0400w0 interfaceC0400w0) {
    }

    @Override // android.view.View
    public final void scrollTo(int i7, int i8) {
    }
}

package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.compose.p008ui.platform.C0170o2;
import androidx.emoji2.text.C0241u;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p001a0.C0023w;
import p016c.C0546a;
import p099m3.AbstractC1433a;
import p126q.C1673t;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1945z0;
import p158u2.C1993m;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.recyclerview.widget.p0 */
/* loaded from: classes.dex */
public abstract class AbstractC0386p0 {

    /* renamed from: a */
    public C0241u f2117a;

    /* renamed from: b */
    public RecyclerView f2118b;

    /* renamed from: c */
    public final C0170o2 f2119c;

    /* renamed from: d */
    public final C0170o2 f2120d;

    /* renamed from: e */
    public C0403y f2121e;

    /* renamed from: f */
    public boolean f2122f;

    /* renamed from: g */
    public boolean f2123g;

    /* renamed from: h */
    public final boolean f2124h;

    /* renamed from: i */
    public final boolean f2125i;

    /* renamed from: j */
    public int f2126j;

    /* renamed from: k */
    public boolean f2127k;

    /* renamed from: l */
    public int f2128l;

    /* renamed from: m */
    public int f2129m;

    /* renamed from: n */
    public int f2130n;

    /* renamed from: o */
    public int f2131o;

    public AbstractC0386p0() {
        C0380n0 c0380n0 = new C0380n0(0, this);
        C0380n0 c0380n02 = new C0380n0(1, this);
        this.f2119c = new C0170o2(c0380n0);
        this.f2120d = new C0170o2(c0380n02);
        this.f2122f = false;
        this.f2123g = false;
        this.f2124h = true;
        this.f2125i = true;
    }

    /* renamed from: F */
    public static int m1337F(View view) {
        return ((C0388q0) view.getLayoutParams()).f2137a.getLayoutPosition();
    }

    /* renamed from: G */
    public static C0383o0 m1338G(Context context, AttributeSet attributeSet, int i7, int i8) {
        C0383o0 c0383o0 = new C0383o0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1433a.f6707a, i7, i8);
        c0383o0.f2108a = typedArrayObtainStyledAttributes.getInt(0, 1);
        c0383o0.f2109b = typedArrayObtainStyledAttributes.getInt(10, 1);
        c0383o0.f2110c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        c0383o0.f2111d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return c0383o0;
    }

    /* renamed from: K */
    public static boolean m1339K(int i7, int i8, int i9) {
        int mode = View.MeasureSpec.getMode(i8);
        int size = View.MeasureSpec.getSize(i8);
        if (i9 > 0 && i7 != i9) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i7;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i7;
        }
        return true;
    }

    /* renamed from: L */
    public static void m1340L(View view, int i7, int i8, int i9, int i10) {
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        Rect rect = c0388q0.f2138b;
        view.layout(i7 + rect.left + ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin, i8 + rect.top + ((ViewGroup.MarginLayoutParams) c0388q0).topMargin, (i9 - rect.right) - ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin, (i10 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c0388q0).bottomMargin);
    }

    /* renamed from: g */
    public static int m1341g(int i7, int i8, int i9) {
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i8, i9) : size : Math.min(size, Math.max(i8, i9));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0022  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m1342w(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L1d
            if (r7 < 0) goto L12
        L10:
            r5 = r3
            goto L30
        L12:
            if (r7 != r1) goto L1a
            if (r5 == r2) goto L22
            if (r5 == 0) goto L1a
            if (r5 == r3) goto L22
        L1a:
            r5 = r6
            r7 = r5
            goto L30
        L1d:
            if (r7 < 0) goto L20
            goto L10
        L20:
            if (r7 != r1) goto L24
        L22:
            r7 = r4
            goto L30
        L24:
            if (r7 != r0) goto L1a
            if (r5 == r2) goto L2e
            if (r5 != r3) goto L2b
            goto L2e
        L2b:
            r7 = r4
            r5 = r6
            goto L30
        L2e:
            r7 = r4
            r5 = r2
        L30:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC0386p0.m1342w(int, int, int, int, boolean):int");
    }

    /* renamed from: A */
    public final int m1343A() {
        RecyclerView recyclerView = this.f2118b;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        return AbstractC1893i0.m4298d(recyclerView);
    }

    /* renamed from: B */
    public final int m1344B() {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* renamed from: C */
    public final int m1345C() {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* renamed from: D */
    public final int m1346D() {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* renamed from: E */
    public final int m1347E() {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* renamed from: H */
    public int mo1058H(C0398v0 c0398v0, C0345b1 c0345b1) {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView == null || recyclerView.f1889n == null || !mo1127e()) {
            return 1;
        }
        return this.f2118b.f1889n.getItemCount();
    }

    /* renamed from: I */
    public final void m1348I(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((C0388q0) view.getLayoutParams()).f2138b;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.f2118b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.f2118b.f1887m;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* renamed from: J */
    public boolean mo1102J() {
        return false;
    }

    /* renamed from: M */
    public void mo1207M(int i7) {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            int iM887y = recyclerView.f1875g.m887y();
            for (int i8 = 0; i8 < iM887y; i8++) {
                recyclerView.f1875g.m886x(i8).offsetLeftAndRight(i7);
            }
        }
    }

    /* renamed from: N */
    public void mo1209N(int i7) {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            int iM887y = recyclerView.f1875g.m887y();
            for (int i8 = 0; i8 < iM887y; i8++) {
                recyclerView.f1875g.m886x(i8).offsetTopAndBottom(i7);
            }
        }
    }

    /* renamed from: P */
    public abstract void mo1108P(RecyclerView recyclerView);

    /* renamed from: Q */
    public abstract View mo1060Q(View view, int i7, C0398v0 c0398v0, C0345b1 c0345b1);

    /* renamed from: R */
    public void mo1111R(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.f2118b;
        C0398v0 c0398v0 = recyclerView.f1869d;
        C0345b1 c0345b1 = recyclerView.f1878h0;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z6 = true;
        if (!recyclerView.canScrollVertically(1) && !this.f2118b.canScrollVertically(-1) && !this.f2118b.canScrollHorizontally(-1) && !this.f2118b.canScrollHorizontally(1)) {
            z6 = false;
        }
        accessibilityEvent.setScrollable(z6);
        AbstractC0356f0 abstractC0356f0 = this.f2118b.f1889n;
        if (abstractC0356f0 != null) {
            accessibilityEvent.setItemCount(abstractC0356f0.getItemCount());
        }
    }

    /* renamed from: S */
    public void mo1350S(C0398v0 c0398v0, C0345b1 c0345b1, C1994n c1994n) {
        if (this.f2118b.canScrollVertically(-1) || this.f2118b.canScrollHorizontally(-1)) {
            c1994n.m4533a(8192);
            c1994n.m4545n(true);
        }
        if (this.f2118b.canScrollVertically(1) || this.f2118b.canScrollHorizontally(1)) {
            c1994n.m4533a(4096);
            c1994n.m4545n(true);
        }
        c1994n.m4541j(C0546a.m1788a(mo1058H(c0398v0, c0345b1), mo1092x(c0398v0, c0345b1), 0));
    }

    /* renamed from: T */
    public final void m1351T(View view, C1994n c1994n) {
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        if (abstractC0354e1M1138J == null || abstractC0354e1M1138J.isRemoved()) {
            return;
        }
        C0241u c0241u = this.f2117a;
        if (((ArrayList) c0241u.f1451f).contains(abstractC0354e1M1138J.itemView)) {
            return;
        }
        RecyclerView recyclerView = this.f2118b;
        mo1061U(recyclerView.f1869d, recyclerView.f1878h0, view, c1994n);
    }

    /* renamed from: U */
    public void mo1061U(C0398v0 c0398v0, C0345b1 c0345b1, View view, C1994n c1994n) {
        c1994n.m4542k(C1993m.m4531a(mo1127e() ? m1337F(view) : 0, 1, mo1124d() ? m1337F(view) : 0, 1, false, false));
    }

    /* renamed from: a0 */
    public abstract void mo1069a0(C0398v0 c0398v0, C0345b1 c0345b1);

    /* renamed from: b */
    public final void m1352b(View view, int i7, boolean z6) {
        AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
        if (z6 || abstractC0354e1M1138J.isRemoved()) {
            C1673t c1673t = (C1673t) this.f2118b.f1877h.f862d;
            C0384o1 c0384o1M1336a = (C0384o1) c1673t.get(abstractC0354e1M1138J);
            if (c0384o1M1336a == null) {
                c0384o1M1336a = C0384o1.m1336a();
                c1673t.put(abstractC0354e1M1138J, c0384o1M1336a);
            }
            c0384o1M1336a.f2113a |= 1;
        } else {
            this.f2118b.f1877h.m589U(abstractC0354e1M1138J);
        }
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        if (abstractC0354e1M1138J.wasReturnedFromScrap() || abstractC0354e1M1138J.isScrap()) {
            if (abstractC0354e1M1138J.isScrap()) {
                abstractC0354e1M1138J.unScrap();
            } else {
                abstractC0354e1M1138J.clearReturnedFromScrapFlag();
            }
            this.f2117a.m878o(view, i7, view.getLayoutParams(), false);
        } else {
            if (view.getParent() == this.f2118b) {
                C0241u c0241u = this.f2117a;
                C0346c c0346c = (C0346c) c0241u.f1450e;
                int iIndexOfChild = ((C0353e0) c0241u.f1449d).f1984a.indexOfChild(view);
                int iM1262b = (iIndexOfChild == -1 || c0346c.m1264d(iIndexOfChild)) ? -1 : iIndexOfChild - c0346c.m1262b(iIndexOfChild);
                if (i7 == -1) {
                    i7 = this.f2117a.m887y();
                }
                if (iM1262b == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f2118b.indexOfChild(view) + this.f2118b.m1193z());
                }
                if (iM1262b != i7) {
                    AbstractC0386p0 abstractC0386p0 = this.f2118b.f1891o;
                    View viewM1365u = abstractC0386p0.m1365u(iM1262b);
                    if (viewM1365u == null) {
                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iM1262b + abstractC0386p0.f2118b.toString());
                    }
                    abstractC0386p0.m1365u(iM1262b);
                    abstractC0386p0.f2117a.m880r(iM1262b);
                    C0388q0 c0388q02 = (C0388q0) viewM1365u.getLayoutParams();
                    AbstractC0354e1 abstractC0354e1M1138J2 = RecyclerView.m1138J(viewM1365u);
                    if (abstractC0354e1M1138J2.isRemoved()) {
                        C1673t c1673t2 = (C1673t) abstractC0386p0.f2118b.f1877h.f862d;
                        C0384o1 c0384o1M1336a2 = (C0384o1) c1673t2.get(abstractC0354e1M1138J2);
                        if (c0384o1M1336a2 == null) {
                            c0384o1M1336a2 = C0384o1.m1336a();
                            c1673t2.put(abstractC0354e1M1138J2, c0384o1M1336a2);
                        }
                        c0384o1M1336a2.f2113a = 1 | c0384o1M1336a2.f2113a;
                    } else {
                        abstractC0386p0.f2118b.f1877h.m589U(abstractC0354e1M1138J2);
                    }
                    abstractC0386p0.f2117a.m878o(viewM1365u, i7, c0388q02, abstractC0354e1M1138J2.isRemoved());
                }
            } else {
                this.f2117a.m877n(view, i7, false);
                c0388q0.f2139c = true;
                C0403y c0403y = this.f2121e;
                if (c0403y != null && c0403y.f2201e) {
                    c0403y.f2198b.getClass();
                    AbstractC0354e1 abstractC0354e1M1138J3 = RecyclerView.m1138J(view);
                    if ((abstractC0354e1M1138J3 != null ? abstractC0354e1M1138J3.getLayoutPosition() : -1) == c0403y.f2197a) {
                        c0403y.f2202f = view;
                    }
                }
            }
        }
        if (c0388q0.f2140d) {
            abstractC0354e1M1138J.itemView.invalidate();
            c0388q0.f2140d = false;
        }
    }

    /* renamed from: b0 */
    public abstract void mo1070b0(C0345b1 c0345b1);

    /* renamed from: c */
    public void mo1121c(String str) {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            recyclerView.m1177i(str);
        }
    }

    /* renamed from: d */
    public abstract boolean mo1124d();

    /* renamed from: d0 */
    public Parcelable mo1125d0() {
        return null;
    }

    /* renamed from: e */
    public abstract boolean mo1127e();

    /* renamed from: f */
    public boolean mo1072f(C0388q0 c0388q0) {
        return c0388q0 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[PHI: r2
  0x003f: PHI (r2v8 int) = (r2v4 int), (r2v12 int) binds: [B:23:0x005b, B:15:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: f0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1353f0(androidx.recyclerview.widget.C0398v0 r2, androidx.recyclerview.widget.C0345b1 r3, int r4, android.os.Bundle r5) {
        /*
            r1 = this;
            androidx.recyclerview.widget.RecyclerView r2 = r1.f2118b
            r3 = 0
            if (r2 != 0) goto L7
            goto L6d
        L7:
            r5 = 4096(0x1000, float:5.74E-42)
            r0 = 1
            if (r4 == r5) goto L41
            r5 = 8192(0x2000, float:1.148E-41)
            if (r4 == r5) goto L13
            r2 = r3
            r4 = r2
            goto L69
        L13:
            r4 = -1
            boolean r2 = r2.canScrollVertically(r4)
            if (r2 == 0) goto L28
            int r2 = r1.f2131o
            int r5 = r1.m1347E()
            int r2 = r2 - r5
            int r5 = r1.m1344B()
            int r2 = r2 - r5
            int r2 = -r2
            goto L29
        L28:
            r2 = r3
        L29:
            androidx.recyclerview.widget.RecyclerView r5 = r1.f2118b
            boolean r4 = r5.canScrollHorizontally(r4)
            if (r4 == 0) goto L3f
            int r4 = r1.f2130n
            int r5 = r1.m1345C()
            int r4 = r4 - r5
            int r5 = r1.m1346D()
            int r4 = r4 - r5
            int r4 = -r4
            goto L69
        L3f:
            r4 = r3
            goto L69
        L41:
            boolean r2 = r2.canScrollVertically(r0)
            if (r2 == 0) goto L54
            int r2 = r1.f2131o
            int r4 = r1.m1347E()
            int r2 = r2 - r4
            int r4 = r1.m1344B()
            int r2 = r2 - r4
            goto L55
        L54:
            r2 = r3
        L55:
            androidx.recyclerview.widget.RecyclerView r4 = r1.f2118b
            boolean r4 = r4.canScrollHorizontally(r0)
            if (r4 == 0) goto L3f
            int r4 = r1.f2130n
            int r5 = r1.m1345C()
            int r4 = r4 - r5
            int r5 = r1.m1346D()
            int r4 = r4 - r5
        L69:
            if (r2 != 0) goto L6e
            if (r4 != 0) goto L6e
        L6d:
            return r3
        L6e:
            androidx.recyclerview.widget.RecyclerView r3 = r1.f2118b
            r3.m1170c0(r4, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC0386p0.mo1353f0(androidx.recyclerview.widget.v0, androidx.recyclerview.widget.b1, int, android.os.Bundle):boolean");
    }

    /* renamed from: g0 */
    public final void m1354g0(C0398v0 c0398v0) {
        for (int iM1367v = m1367v() - 1; iM1367v >= 0; iM1367v--) {
            if (!RecyclerView.m1138J(m1365u(iM1367v)).shouldIgnore()) {
                View viewM1365u = m1365u(iM1367v);
                m1357j0(iM1367v);
                c0398v0.m1385f(viewM1365u);
            }
        }
    }

    /* renamed from: h0 */
    public final void m1355h0(C0398v0 c0398v0) {
        ArrayList arrayList = c0398v0.f2173a;
        int size = arrayList.size();
        for (int i7 = size - 1; i7 >= 0; i7--) {
            View view = ((AbstractC0354e1) arrayList.get(i7)).itemView;
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(view);
            if (!abstractC0354e1M1138J.shouldIgnore()) {
                abstractC0354e1M1138J.setIsRecyclable(false);
                if (abstractC0354e1M1138J.isTmpDetached()) {
                    this.f2118b.removeDetachedView(view, false);
                }
                AbstractC0374l0 abstractC0374l0 = this.f2118b.f1854M;
                if (abstractC0374l0 != null) {
                    abstractC0374l0.mo1303d(abstractC0354e1M1138J);
                }
                abstractC0354e1M1138J.setIsRecyclable(true);
                AbstractC0354e1 abstractC0354e1M1138J2 = RecyclerView.m1138J(view);
                abstractC0354e1M1138J2.mScrapContainer = null;
                abstractC0354e1M1138J2.mInChangeScrap = false;
                abstractC0354e1M1138J2.clearReturnedFromScrapFlag();
                c0398v0.m1386g(abstractC0354e1M1138J2);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = c0398v0.f2174b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.f2118b.invalidate();
        }
    }

    /* renamed from: i0 */
    public final void m1356i0(View view, C0398v0 c0398v0) {
        C0241u c0241u = this.f2117a;
        C0353e0 c0353e0 = (C0353e0) c0241u.f1449d;
        int iIndexOfChild = c0353e0.f1984a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            if (((C0346c) c0241u.f1450e).m1266f(iIndexOfChild)) {
                c0241u.m866V(view);
            }
            c0353e0.m1278h(iIndexOfChild);
        }
        c0398v0.m1385f(view);
    }

    /* renamed from: j */
    public abstract int mo1131j(C0345b1 c0345b1);

    /* renamed from: j0 */
    public final void m1357j0(int i7) {
        if (m1365u(i7) != null) {
            C0241u c0241u = this.f2117a;
            int iM851E = c0241u.m851E(i7);
            C0353e0 c0353e0 = (C0353e0) c0241u.f1449d;
            View childAt = c0353e0.f1984a.getChildAt(iM851E);
            if (childAt == null) {
                return;
            }
            if (((C0346c) c0241u.f1450e).m1266f(iM851E)) {
                c0241u.m866V(childAt);
            }
            c0353e0.m1278h(iM851E);
        }
    }

    /* renamed from: k */
    public abstract int mo1078k(C0345b1 c0345b1);

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ae  */
    /* renamed from: k0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo1358k0(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.m1345C()
            int r1 = r8.m1347E()
            int r2 = r8.f2130n
            int r3 = r8.m1346D()
            int r2 = r2 - r3
            int r3 = r8.f2131o
            int r4 = r8.m1344B()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.m1343A()
            r7 = 1
            if (r3 != r7) goto L5c
            if (r2 == 0) goto L57
            goto L64
        L57:
            int r2 = java.lang.Math.max(r6, r10)
            goto L64
        L5c:
            if (r6 == 0) goto L5f
            goto L63
        L5f:
            int r6 = java.lang.Math.min(r4, r2)
        L63:
            r2 = r6
        L64:
            if (r1 == 0) goto L67
            goto L6b
        L67:
            int r1 = java.lang.Math.min(r5, r11)
        L6b:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto Lae
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L7c
            goto Lb3
        L7c:
            int r1 = r8.m1345C()
            int r2 = r8.m1347E()
            int r3 = r8.f2130n
            int r4 = r8.m1346D()
            int r3 = r3 - r4
            int r4 = r8.f2131o
            int r5 = r8.m1344B()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.f2118b
            android.graphics.Rect r5 = r5.f1883k
            r8.mo1369y(r13, r5)
            int r13 = r5.left
            int r13 = r13 - r11
            if (r13 >= r3) goto Lb3
            int r13 = r5.right
            int r13 = r13 - r11
            if (r13 <= r1) goto Lb3
            int r13 = r5.top
            int r13 = r13 - r10
            if (r13 >= r4) goto Lb3
            int r13 = r5.bottom
            int r13 = r13 - r10
            if (r13 > r2) goto Lae
            goto Lb3
        Lae:
            if (r11 != 0) goto Lb4
            if (r10 == 0) goto Lb3
            goto Lb4
        Lb3:
            return r0
        Lb4:
            if (r12 == 0) goto Lba
            r9.scrollBy(r11, r10)
            return r7
        Lba:
            r9.m1170c0(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.AbstractC0386p0.mo1358k0(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    /* renamed from: l */
    public abstract int mo1080l(C0345b1 c0345b1);

    /* renamed from: l0 */
    public final void m1359l0() {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* renamed from: m */
    public abstract int mo1132m(C0345b1 c0345b1);

    /* renamed from: m0 */
    public abstract int mo1082m0(int i7, C0398v0 c0398v0, C0345b1 c0345b1);

    /* renamed from: n */
    public abstract int mo1084n(C0345b1 c0345b1);

    /* renamed from: n0 */
    public abstract void mo1133n0(int i7);

    /* renamed from: o */
    public abstract int mo1086o(C0345b1 c0345b1);

    /* renamed from: o0 */
    public abstract int mo1087o0(int i7, C0398v0 c0398v0, C0345b1 c0345b1);

    /* renamed from: p */
    public final void m1360p(C0398v0 c0398v0) {
        for (int iM1367v = m1367v() - 1; iM1367v >= 0; iM1367v--) {
            View viewM1365u = m1365u(iM1367v);
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(viewM1365u);
            if (!abstractC0354e1M1138J.shouldIgnore()) {
                if (!abstractC0354e1M1138J.isInvalid() || abstractC0354e1M1138J.isRemoved() || this.f2118b.f1889n.hasStableIds()) {
                    m1365u(iM1367v);
                    this.f2117a.m880r(iM1367v);
                    c0398v0.m1387h(viewM1365u);
                    this.f2118b.f1877h.m589U(abstractC0354e1M1138J);
                } else {
                    m1357j0(iM1367v);
                    c0398v0.m1386g(abstractC0354e1M1138J);
                }
            }
        }
    }

    /* renamed from: p0 */
    public final void m1361p0(RecyclerView recyclerView) {
        m1362q0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* renamed from: q */
    public View mo1134q(int i7) {
        int iM1367v = m1367v();
        for (int i8 = 0; i8 < iM1367v; i8++) {
            View viewM1365u = m1365u(i8);
            AbstractC0354e1 abstractC0354e1M1138J = RecyclerView.m1138J(viewM1365u);
            if (abstractC0354e1M1138J != null && abstractC0354e1M1138J.getLayoutPosition() == i7 && !abstractC0354e1M1138J.shouldIgnore() && (this.f2118b.f1878h0.f1956g || !abstractC0354e1M1138J.isRemoved())) {
                return viewM1365u;
            }
        }
        return null;
    }

    /* renamed from: q0 */
    public final void m1362q0(int i7, int i8) {
        this.f2130n = View.MeasureSpec.getSize(i7);
        int mode = View.MeasureSpec.getMode(i7);
        this.f2128l = mode;
        if (mode == 0) {
            int[] iArr = RecyclerView.f1839x0;
        }
        this.f2131o = View.MeasureSpec.getSize(i8);
        int mode2 = View.MeasureSpec.getMode(i8);
        this.f2129m = mode2;
        if (mode2 == 0) {
            int[] iArr2 = RecyclerView.f1839x0;
        }
    }

    /* renamed from: r */
    public abstract C0388q0 mo1088r();

    /* renamed from: r0 */
    public void mo1089r0(Rect rect, int i7, int i8) {
        int iM1346D = m1346D() + m1345C() + rect.width();
        int iM1344B = m1344B() + m1347E() + rect.height();
        RecyclerView recyclerView = this.f2118b;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        this.f2118b.setMeasuredDimension(m1341g(i7, iM1346D, AbstractC1889h0.m4274e(recyclerView)), m1341g(i8, iM1344B, AbstractC1889h0.m4273d(this.f2118b)));
    }

    /* renamed from: s */
    public C0388q0 mo1090s(Context context, AttributeSet attributeSet) {
        return new C0388q0(context, attributeSet);
    }

    /* renamed from: s0 */
    public final void m1363s0(int i7, int i8) {
        int iM1367v = m1367v();
        if (iM1367v == 0) {
            this.f2118b.m1181n(i7, i8);
            return;
        }
        int i9 = Integer.MIN_VALUE;
        int i10 = Integer.MAX_VALUE;
        int i11 = Integer.MIN_VALUE;
        int i12 = Integer.MAX_VALUE;
        for (int i13 = 0; i13 < iM1367v; i13++) {
            View viewM1365u = m1365u(i13);
            Rect rect = this.f2118b.f1883k;
            mo1369y(viewM1365u, rect);
            int i14 = rect.left;
            if (i14 < i12) {
                i12 = i14;
            }
            int i15 = rect.right;
            if (i15 > i9) {
                i9 = i15;
            }
            int i16 = rect.top;
            if (i16 < i10) {
                i10 = i16;
            }
            int i17 = rect.bottom;
            if (i17 > i11) {
                i11 = i17;
            }
        }
        this.f2118b.f1883k.set(i12, i10, i9, i11);
        mo1089r0(this.f2118b.f1883k, i7, i8);
    }

    /* renamed from: t */
    public C0388q0 mo1091t(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0388q0 ? new C0388q0((C0388q0) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0388q0((ViewGroup.MarginLayoutParams) layoutParams) : new C0388q0(layoutParams);
    }

    /* renamed from: t0 */
    public final void m1364t0(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.f2118b = null;
            this.f2117a = null;
            this.f2130n = 0;
            this.f2131o = 0;
        } else {
            this.f2118b = recyclerView;
            this.f2117a = recyclerView.f1875g;
            this.f2130n = recyclerView.getWidth();
            this.f2131o = recyclerView.getHeight();
        }
        this.f2128l = 1073741824;
        this.f2129m = 1073741824;
    }

    /* renamed from: u */
    public final View m1365u(int i7) {
        C0241u c0241u = this.f2117a;
        if (c0241u != null) {
            return c0241u.m886x(i7);
        }
        return null;
    }

    /* renamed from: u0 */
    public final boolean m1366u0(View view, int i7, int i8, C0388q0 c0388q0) {
        return (!view.isLayoutRequested() && this.f2124h && m1339K(view.getWidth(), i7, ((ViewGroup.MarginLayoutParams) c0388q0).width) && m1339K(view.getHeight(), i8, ((ViewGroup.MarginLayoutParams) c0388q0).height)) ? false : true;
    }

    /* renamed from: v */
    public final int m1367v() {
        C0241u c0241u = this.f2117a;
        if (c0241u != null) {
            return c0241u.m887y();
        }
        return 0;
    }

    /* renamed from: v0 */
    public boolean mo1135v0() {
        return false;
    }

    /* renamed from: w0 */
    public final boolean m1368w0(View view, int i7, int i8, C0388q0 c0388q0) {
        return (this.f2124h && m1339K(view.getMeasuredWidth(), i7, ((ViewGroup.MarginLayoutParams) c0388q0).width) && m1339K(view.getMeasuredHeight(), i8, ((ViewGroup.MarginLayoutParams) c0388q0).height)) ? false : true;
    }

    /* renamed from: x */
    public int mo1092x(C0398v0 c0398v0, C0345b1 c0345b1) {
        RecyclerView recyclerView = this.f2118b;
        if (recyclerView == null || recyclerView.f1889n == null || !mo1124d()) {
            return 1;
        }
        return this.f2118b.f1889n.getItemCount();
    }

    /* renamed from: x0 */
    public abstract void mo1136x0(RecyclerView recyclerView, int i7);

    /* renamed from: y */
    public void mo1369y(View view, Rect rect) {
        int[] iArr = RecyclerView.f1839x0;
        C0388q0 c0388q0 = (C0388q0) view.getLayoutParams();
        Rect rect2 = c0388q0.f2138b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c0388q0).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c0388q0).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c0388q0).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c0388q0).bottomMargin);
    }

    /* renamed from: y0 */
    public final void m1370y0(C0403y c0403y) {
        C0403y c0403y2 = this.f2121e;
        if (c0403y2 != null && c0403y != c0403y2 && c0403y2.f2201e) {
            c0403y2.m1396i();
        }
        this.f2121e = c0403y;
        RecyclerView recyclerView = this.f2118b;
        RunnableC0351d1 runnableC0351d1 = recyclerView.f1872e0;
        runnableC0351d1.f1978i.removeCallbacks(runnableC0351d1);
        runnableC0351d1.f1974e.abortAnimation();
        c0403y.f2198b = recyclerView;
        c0403y.f2199c = this;
        int i7 = c0403y.f2197a;
        if (i7 == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        recyclerView.f1878h0.f1950a = i7;
        c0403y.f2201e = true;
        c0403y.f2200d = true;
        c0403y.f2202f = recyclerView.f1891o.mo1134q(i7);
        c0403y.f2198b.f1872e0.m1269a();
    }

    /* renamed from: z */
    public final int m1371z() {
        RecyclerView recyclerView = this.f2118b;
        AbstractC0356f0 adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    /* renamed from: z0 */
    public boolean mo1093z0() {
        return false;
    }

    /* renamed from: W */
    public void mo1065W() {
    }

    /* renamed from: O */
    public void mo1349O(RecyclerView recyclerView) {
    }

    /* renamed from: c0 */
    public void mo1122c0(Parcelable parcelable) {
    }

    /* renamed from: e0 */
    public void mo1223e0(int i7) {
    }

    /* renamed from: V */
    public void mo1063V(int i7, int i8) {
    }

    /* renamed from: X */
    public void mo1066X(int i7, int i8) {
    }

    /* renamed from: Y */
    public void mo1067Y(int i7, int i8) {
    }

    /* renamed from: Z */
    public void mo1068Z(int i7, int i8) {
    }

    /* renamed from: i */
    public void mo1130i(int i7, C0023w c0023w) {
    }

    /* renamed from: h */
    public void mo1129h(int i7, int i8, C0345b1 c0345b1, C0023w c0023w) {
    }
}

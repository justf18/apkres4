package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.emoji2.text.C0245y;
import androidx.recyclerview.widget.C0371k0;
import androidx.recyclerview.widget.C0385p;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;
import p001a0.C0001a;
import p035e2.AbstractC0740a;
import p043f2.AbstractC0818b;
import p043f2.AbstractC0824h;
import p043f2.C0821e;
import p043f2.C0823g;
import p043f2.InterfaceC0817a;
import p043f2.InterfaceC0819c;
import p043f2.ViewGroupOnHierarchyChangeListenerC0820d;
import p043f2.ViewTreeObserverOnPreDrawListenerC0822f;
import p075j2.AbstractC1119b;
import p098m2.AbstractC1429c;
import p126q.C1673t;
import p144s2.C1843d;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1893i0;
import p151t2.AbstractC1903l0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1879e2;
import p151t2.InterfaceC1929u;
import p151t2.InterfaceC1932v;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements InterfaceC1929u, InterfaceC1932v {

    /* renamed from: v */
    public static final String f1271v;

    /* renamed from: w */
    public static final Class[] f1272w;

    /* renamed from: x */
    public static final ThreadLocal f1273x;

    /* renamed from: y */
    public static final C0385p f1274y;

    /* renamed from: z */
    public static final C1843d f1275z;

    /* renamed from: c */
    public final ArrayList f1276c;

    /* renamed from: d */
    public final C0245y f1277d;

    /* renamed from: e */
    public final ArrayList f1278e;

    /* renamed from: f */
    public final ArrayList f1279f;

    /* renamed from: g */
    public final int[] f1280g;

    /* renamed from: h */
    public final int[] f1281h;

    /* renamed from: i */
    public boolean f1282i;

    /* renamed from: j */
    public boolean f1283j;

    /* renamed from: k */
    public final int[] f1284k;

    /* renamed from: l */
    public View f1285l;

    /* renamed from: m */
    public View f1286m;

    /* renamed from: n */
    public ViewTreeObserverOnPreDrawListenerC0822f f1287n;

    /* renamed from: o */
    public boolean f1288o;

    /* renamed from: p */
    public C1879e2 f1289p;

    /* renamed from: q */
    public boolean f1290q;

    /* renamed from: r */
    public Drawable f1291r;

    /* renamed from: s */
    public ViewGroup.OnHierarchyChangeListener f1292s;

    /* renamed from: t */
    public C0001a f1293t;

    /* renamed from: u */
    public final C0371k0 f1294u;

    static {
        Package r02 = CoordinatorLayout.class.getPackage();
        f1271v = r02 != null ? r02.getName() : null;
        f1274y = new C0385p(1);
        f1272w = new Class[]{Context.class, AttributeSet.class};
        f1273x = new ThreadLocal();
        f1275z = new C1843d(12);
    }

    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    /* renamed from: A */
    public static void m741A(int i7, View view) {
        C0821e c0821e = (C0821e) view.getLayoutParams();
        int i8 = c0821e.f5145j;
        if (i8 != i7) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            view.offsetTopAndBottom(i7 - i8);
            c0821e.f5145j = i7;
        }
    }

    /* renamed from: k */
    public static Rect m742k() {
        Rect rect = (Rect) f1275z.mo4192a();
        return rect == null ? new Rect() : rect;
    }

    /* renamed from: q */
    public static void m743q(int i7, Rect rect, Rect rect2, C0821e c0821e, int i8, int i9) {
        int i10 = c0821e.f5138c;
        if (i10 == 0) {
            i10 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, i7);
        int i11 = c0821e.f5139d;
        if ((i11 & 7) == 0) {
            i11 |= 8388611;
        }
        if ((i11 & 112) == 0) {
            i11 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i11, i7);
        int i12 = absoluteGravity & 7;
        int i13 = absoluteGravity & 112;
        int i14 = absoluteGravity2 & 7;
        int i15 = absoluteGravity2 & 112;
        int iWidth = i14 != 1 ? i14 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i15 != 16 ? i15 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i12 == 1) {
            iWidth -= i8 / 2;
        } else if (i12 != 5) {
            iWidth -= i8;
        }
        if (i13 == 16) {
            iHeight -= i9 / 2;
        } else if (i13 != 80) {
            iHeight -= i9;
        }
        rect2.set(iWidth, iHeight, i8 + iWidth, i9 + iHeight);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public static C0821e m744r(View view) {
        C0821e c0821e = (C0821e) view.getLayoutParams();
        if (!c0821e.f5137b) {
            if (view instanceof InterfaceC0817a) {
                AbstractC0818b behavior = ((InterfaceC0817a) view).getBehavior();
                AbstractC0818b abstractC0818b = c0821e.f5136a;
                if (abstractC0818b != behavior) {
                    if (abstractC0818b != null) {
                        abstractC0818b.mo1875j();
                    }
                    c0821e.f5136a = behavior;
                    c0821e.f5137b = true;
                    if (behavior != null) {
                        behavior.mo1874g(c0821e);
                    }
                }
                c0821e.f5137b = true;
                return c0821e;
            }
            InterfaceC0819c interfaceC0819c = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                interfaceC0819c = (InterfaceC0819c) superclass.getAnnotation(InterfaceC0819c.class);
                if (interfaceC0819c != null) {
                    break;
                }
            }
            if (interfaceC0819c != null) {
                try {
                    AbstractC0818b abstractC0818b2 = (AbstractC0818b) interfaceC0819c.value().getDeclaredConstructor(null).newInstance(null);
                    AbstractC0818b abstractC0818b3 = c0821e.f5136a;
                    if (abstractC0818b3 != abstractC0818b2) {
                        if (abstractC0818b3 != null) {
                            abstractC0818b3.mo1875j();
                        }
                        c0821e.f5136a = abstractC0818b2;
                        c0821e.f5137b = true;
                        if (abstractC0818b2 != null) {
                            abstractC0818b2.mo1874g(c0821e);
                        }
                    }
                } catch (Exception unused) {
                    interfaceC0819c.value().getClass();
                }
            }
            c0821e.f5137b = true;
        }
        return c0821e;
    }

    /* renamed from: z */
    public static void m745z(int i7, View view) {
        C0821e c0821e = (C0821e) view.getLayoutParams();
        int i8 = c0821e.f5144i;
        if (i8 != i7) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            view.offsetLeftAndRight(i7 - i8);
            c0821e.f5144i = i7;
        }
    }

    /* renamed from: B */
    public final void m746B() {
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (!AbstractC1889h0.m4271b(this)) {
            AbstractC1909n0.m4358u(this, null);
            return;
        }
        if (this.f1293t == null) {
            this.f1293t = new C0001a(11, this);
        }
        AbstractC1909n0.m4358u(this, this.f1293t);
        setSystemUiVisibility(1280);
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: a */
    public final void mo200a(View view, View view2, int i7, int i8) {
        C0371k0 c0371k0 = this.f1294u;
        if (i8 == 1) {
            c0371k0.f2038b = i7;
        } else {
            c0371k0.f2037a = i7;
        }
        this.f1286m = view2;
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            ((C0821e) getChildAt(i9).getLayoutParams()).getClass();
        }
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: b */
    public final void mo201b(View view, int i7, int i8, int[] iArr, int i9) {
        AbstractC0818b abstractC0818b;
        int childCount = getChildCount();
        boolean z6 = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                C0821e c0821e = (C0821e) childAt.getLayoutParams();
                if (c0821e.m2437a(i9) && (abstractC0818b = c0821e.f5136a) != null) {
                    int[] iArr2 = this.f1280g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0818b.mo1813o(this, childAt, view, i7, i8, iArr2, i9);
                    iMax = i7 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i8 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z6 = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z6) {
            m753t(1);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C0821e) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j7) {
        AbstractC0818b abstractC0818b = ((C0821e) view.getLayoutParams()).f5136a;
        if (abstractC0818b != null) {
            abstractC0818b.getClass();
        }
        return super.drawChild(canvas, view, j7);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f1291r;
        if ((drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState)) {
            invalidate();
        }
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: g */
    public final void mo205g(int i7, View view) {
        C0371k0 c0371k0 = this.f1294u;
        if (i7 == 1) {
            c0371k0.f2038b = 0;
        } else {
            c0371k0.f2037a = 0;
        }
        int childCount = getChildCount();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            C0821e c0821e = (C0821e) childAt.getLayoutParams();
            if (c0821e.m2437a(i7)) {
                AbstractC0818b abstractC0818b = c0821e.f5136a;
                if (abstractC0818b != null) {
                    abstractC0818b.mo1818u(this, childAt, view, i7);
                }
                if (i7 == 0) {
                    c0821e.f5148m = false;
                } else if (i7 == 1) {
                    c0821e.f5149n = false;
                }
                c0821e.f5150o = false;
            }
        }
        this.f1286m = null;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0821e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0821e(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        m757x();
        return Collections.unmodifiableList(this.f1276c);
    }

    public final C1879e2 getLastWindowInsets() {
        return this.f1289p;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0371k0 c0371k0 = this.f1294u;
        return c0371k0.f2038b | c0371k0.f2037a;
    }

    public Drawable getStatusBarBackground() {
        return this.f1291r;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    @Override // p151t2.InterfaceC1932v
    /* renamed from: h */
    public final void mo206h(View view, int i7, int i8, int i9, int i10, int i11, int[] iArr) {
        AbstractC0818b abstractC0818b;
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        boolean z6 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                C0821e c0821e = (C0821e) childAt.getLayoutParams();
                if (c0821e.m2437a(i11) && (abstractC0818b = c0821e.f5136a) != null) {
                    int[] iArr2 = this.f1280g;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    abstractC0818b.mo1814p(this, childAt, i8, i9, i10, iArr2);
                    iMax = i9 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i10 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z6 = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z6) {
            m753t(1);
        }
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: i */
    public final void mo207i(View view, int i7, int i8, int i9, int i10, int i11) {
        mo206h(view, i7, i8, i9, i10, 0, this.f1281h);
    }

    @Override // p151t2.InterfaceC1929u
    /* renamed from: j */
    public final boolean mo208j(View view, View view2, int i7, int i8) {
        int childCount = getChildCount();
        boolean z6 = false;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                C0821e c0821e = (C0821e) childAt.getLayoutParams();
                AbstractC0818b abstractC0818b = c0821e.f5136a;
                if (abstractC0818b != null) {
                    boolean zMo1817t = abstractC0818b.mo1817t(this, childAt, view, view2, i7, i8);
                    z6 |= zMo1817t;
                    if (i8 == 0) {
                        c0821e.f5148m = zMo1817t;
                    } else if (i8 == 1) {
                        c0821e.f5149n = zMo1817t;
                    }
                } else if (i8 == 0) {
                    c0821e.f5148m = false;
                } else if (i8 == 1) {
                    c0821e.f5149n = false;
                }
            }
        }
        return z6;
    }

    /* renamed from: l */
    public final void m747l(C0821e c0821e, Rect rect, int i7, int i8) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) c0821e).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i7) - ((ViewGroup.MarginLayoutParams) c0821e).rightMargin));
        int iMax2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0821e).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i8) - ((ViewGroup.MarginLayoutParams) c0821e).bottomMargin));
        rect.set(iMax, iMax2, i7 + iMax, i8 + iMax2);
    }

    /* renamed from: m */
    public final void m748m(View view) {
        List list = (List) ((C1673t) this.f1277d.f1464d).get(view);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            View view2 = (View) list.get(i7);
            AbstractC0818b abstractC0818b = ((C0821e) view2.getLayoutParams()).f5136a;
            if (abstractC0818b != null) {
                abstractC0818b.mo1823h(this, view2, view);
            }
        }
    }

    /* renamed from: n */
    public final void m749n(View view, Rect rect, boolean z6) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z6) {
            m751p(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: o */
    public final ArrayList m750o(View view) {
        C1673t c1673t = (C1673t) this.f1277d.f1464d;
        int i7 = c1673t.f7234e;
        ArrayList arrayList = null;
        for (int i8 = 0; i8 < i7; i8++) {
            ArrayList arrayList2 = (ArrayList) c1673t.m3940i(i8);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(c1673t.m3937f(i8));
            }
        }
        ArrayList arrayList3 = this.f1279f;
        arrayList3.clear();
        if (arrayList != null) {
            arrayList3.addAll(arrayList);
        }
        return arrayList3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i7 = 0;
        m758y(false);
        if (this.f1288o) {
            if (this.f1287n == null) {
                this.f1287n = new ViewTreeObserverOnPreDrawListenerC0822f(i7, this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.f1287n);
        }
        if (this.f1289p == null) {
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            if (AbstractC1889h0.m4271b(this)) {
                AbstractC1903l0.m4323c(this);
            }
        }
        this.f1283j = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m758y(false);
        if (this.f1288o && this.f1287n != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f1287n);
        }
        View view = this.f1286m;
        if (view != null) {
            mo205g(0, view);
        }
        this.f1283j = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f1290q || this.f1291r == null) {
            return;
        }
        C1879e2 c1879e2 = this.f1289p;
        int iM4258d = c1879e2 != null ? c1879e2.m4258d() : 0;
        if (iM4258d > 0) {
            this.f1291r.setBounds(0, 0, getWidth(), iM4258d);
            this.f1291r.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m758y(true);
        }
        boolean zM756w = m756w(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zM756w;
        }
        m758y(true);
        return zM756w;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z6, int i7, int i8, int i9, int i10) {
        AbstractC0818b abstractC0818b;
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        int iM4298d = AbstractC1893i0.m4298d(this);
        ArrayList arrayList = this.f1276c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) arrayList.get(i11);
            if (view.getVisibility() != 8 && ((abstractC0818b = ((C0821e) view.getLayoutParams()).f5136a) == null || !abstractC0818b.mo1811l(this, view, iM4298d))) {
                m754u(iM4298d, view);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0126 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a1  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMeasure(int r26, int r27) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f7, float f8, boolean z6) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                C0821e c0821e = (C0821e) childAt.getLayoutParams();
                if (c0821e.m2437a(0)) {
                    AbstractC0818b abstractC0818b = c0821e.f5136a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f7, float f8) {
        AbstractC0818b abstractC0818b;
        int childCount = getChildCount();
        boolean zMo1876n = false;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                C0821e c0821e = (C0821e) childAt.getLayoutParams();
                if (c0821e.m2437a(0) && (abstractC0818b = c0821e.f5136a) != null) {
                    zMo1876n |= abstractC0818b.mo1876n(view);
                }
            }
        }
        return zMo1876n;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i7, int i8, int[] iArr) {
        mo201b(view, i7, i8, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i7, int i8, int i9, int i10) {
        mo207i(view, i7, i8, i9, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i7) {
        mo200a(view, view2, i7, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof C0823g)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C0823g c0823g = (C0823g) parcelable;
        super.onRestoreInstanceState(c0823g.f90c);
        SparseArray sparseArray = c0823g.f5154e;
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            AbstractC0818b abstractC0818b = m744r(childAt).f5136a;
            if (id != -1 && abstractC0818b != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                abstractC0818b.mo1815r(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableMo1816s;
        C0823g c0823g = new C0823g(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            AbstractC0818b abstractC0818b = ((C0821e) childAt.getLayoutParams()).f5136a;
            if (id != -1 && abstractC0818b != null && (parcelableMo1816s = abstractC0818b.mo1816s(childAt)) != null) {
                sparseArray.append(id, parcelableMo1816s);
            }
        }
        c0823g.f5154e = sparseArray;
        return c0823g;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i7) {
        return mo208j(view, view2, i7, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        mo205g(0, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015 A[PHI: r3
  0x0015: PHI (r3v4 boolean) = (r3v2 boolean), (r3v5 boolean) binds: [B:10:0x0022, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r1.getActionMasked()
            android.view.View r3 = r0.f1285l
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L17
            boolean r3 = r0.m756w(r1, r4)
            if (r3 == 0) goto L15
            goto L18
        L15:
            r6 = r5
            goto L2a
        L17:
            r3 = r5
        L18:
            android.view.View r6 = r0.f1285l
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            f2.e r6 = (p043f2.C0821e) r6
            f2.b r6 = r6.f5136a
            if (r6 == 0) goto L15
            android.view.View r7 = r0.f1285l
            boolean r6 = r6.mo1834v(r0, r7, r1)
        L2a:
            android.view.View r7 = r0.f1285l
            r8 = 0
            if (r7 != 0) goto L35
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L48
        L35:
            if (r3 == 0) goto L48
            long r9 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r11 = r9
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L48:
            if (r8 == 0) goto L4d
            r8.recycle()
        L4d:
            if (r2 == r4) goto L54
            r1 = 3
            if (r2 != r1) goto L53
            goto L54
        L53:
            return r6
        L54:
            r0.m758y(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* renamed from: p */
    public final void m751p(View view, Rect rect) {
        ThreadLocal threadLocal = AbstractC0824h.f5155a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = AbstractC0824h.f5155a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        AbstractC0824h.m2438a(this, view, matrix);
        ThreadLocal threadLocal3 = AbstractC0824h.f5156b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z6) {
        AbstractC0818b abstractC0818b = ((C0821e) view.getLayoutParams()).f5136a;
        if (abstractC0818b == null || !abstractC0818b.mo1825q(this, view, rect, z6)) {
            return super.requestChildRectangleOnScreen(view, rect, z6);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z6) {
        super.requestDisallowInterceptTouchEvent(z6);
        if (!z6 || this.f1282i) {
            return;
        }
        m758y(false);
        this.f1282i = true;
    }

    /* renamed from: s */
    public final boolean m752s(View view, int i7, int i8) {
        C1843d c1843d = f1275z;
        Rect rectM742k = m742k();
        m751p(view, rectM742k);
        try {
            return rectM742k.contains(i7, i8);
        } finally {
            rectM742k.setEmpty();
            c1843d.mo4194c(rectM742k);
        }
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z6) {
        super.setFitsSystemWindows(z6);
        m746B();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f1292s = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        Drawable drawable2 = this.f1291r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f1291r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f1291r.setState(getDrawableState());
                }
                Drawable drawable3 = this.f1291r;
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1429c.m3427b(drawable3, AbstractC1893i0.m4298d(this));
                this.f1291r.setVisible(getVisibility() == 0, false);
                this.f1291r.setCallback(this);
            }
            WeakHashMap weakHashMap2 = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4280k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i7) {
        setStatusBarBackground(new ColorDrawable(i7));
    }

    public void setStatusBarBackgroundResource(int i7) {
        setStatusBarBackground(i7 != 0 ? AbstractC1119b.m2974b(getContext(), i7) : null);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z6 = i7 == 0;
        Drawable drawable = this.f1291r;
        if (drawable == null || drawable.isVisible() == z6) {
            return;
        }
        this.f1291r.setVisible(z6, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00de  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m753t(int r23) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m753t(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m754u(int r13, android.view.View r14) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m754u(int, android.view.View):void");
    }

    /* renamed from: v */
    public final void m755v(int i7, int i8, int i9, View view) {
        measureChildWithMargins(view, i7, i8, i9, 0);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f1291r;
    }

    /* renamed from: w */
    public final boolean m756w(MotionEvent motionEvent, int i7) {
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f1278e;
        arrayList.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            arrayList.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i8) : i8));
        }
        C0385p c0385p = f1274y;
        if (c0385p != null) {
            Collections.sort(arrayList, c0385p);
        }
        int size = arrayList.size();
        MotionEvent motionEventObtain = null;
        boolean zMo1833k = false;
        for (int i9 = 0; i9 < size; i9++) {
            View view = (View) arrayList.get(i9);
            AbstractC0818b abstractC0818b = ((C0821e) view.getLayoutParams()).f5136a;
            if (zMo1833k && actionMasked != 0) {
                if (abstractC0818b != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i7 == 0) {
                        abstractC0818b.mo1833k(this, view, motionEventObtain);
                    } else if (i7 == 1) {
                        abstractC0818b.mo1834v(this, view, motionEventObtain);
                    }
                }
            } else if (!zMo1833k && abstractC0818b != null) {
                if (i7 == 0) {
                    zMo1833k = abstractC0818b.mo1833k(this, view, motionEvent);
                } else if (i7 == 1) {
                    zMo1833k = abstractC0818b.mo1834v(this, view, motionEvent);
                }
                if (zMo1833k) {
                    this.f1285l = view;
                }
            }
        }
        arrayList.clear();
        return zMo1833k;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0106  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m757x() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.m757x():void");
    }

    /* renamed from: y */
    public final void m758y(boolean z6) {
        int childCount = getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            AbstractC0818b abstractC0818b = ((C0821e) childAt.getLayoutParams()).f5136a;
            if (abstractC0818b != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z6) {
                    abstractC0818b.mo1833k(this, childAt, motionEventObtain);
                } else {
                    abstractC0818b.mo1834v(this, childAt, motionEventObtain);
                }
                motionEventObtain.recycle();
            }
        }
        for (int i8 = 0; i8 < childCount; i8++) {
            ((C0821e) getChildAt(i8).getLayoutParams()).getClass();
        }
        this.f1285l = null;
        this.f1282i = false;
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0821e ? new C0821e((C0821e) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0821e((ViewGroup.MarginLayoutParams) layoutParams) : new C0821e(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes;
        CoordinatorLayout coordinatorLayout;
        Context context2;
        super(context, attributeSet, i7);
        this.f1276c = new ArrayList();
        this.f1277d = new C0245y(1);
        this.f1278e = new ArrayList();
        this.f1279f = new ArrayList();
        this.f1280g = new int[2];
        this.f1281h = new int[2];
        this.f1294u = new C0371k0();
        int[] iArr = AbstractC0740a.f4748a;
        if (i7 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, R.style.Widget_Support_CoordinatorLayout);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (Build.VERSION.SDK_INT < 29) {
            coordinatorLayout = this;
            context2 = context;
        } else if (i7 != 0) {
            coordinatorLayout = this;
            context2 = context;
            coordinatorLayout.saveAttributeDataForStyleable(context2, iArr, attributeSet, typedArray, i7, 0);
        } else {
            saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, 0, R.style.Widget_Support_CoordinatorLayout);
            coordinatorLayout = this;
            context2 = context;
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            coordinatorLayout.f1284k = intArray;
            float f7 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i8 = 0; i8 < length; i8++) {
                coordinatorLayout.f1284k[i8] = (int) (r11[i8] * f7);
            }
        }
        coordinatorLayout.f1291r = typedArray.getDrawable(1);
        typedArray.recycle();
        m746B();
        super.setOnHierarchyChangeListener(new ViewGroupOnHierarchyChangeListenerC0820d(this));
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        if (AbstractC1889h0.m4272c(this) == 0) {
            AbstractC1889h0.m4288s(this, 1);
        }
    }
}
